package net.zoungrana.analyticsservice.streams;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.zoungrana.analyticsservice.entities.OrderAnalytics;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.time.Duration;
import java.time.Instant;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class OrderAnalyticsStream {

    @Bean
    public KStream<String, OrderAnalytics> orderAnalyticsTopology(StreamsBuilder builder) {
        JsonSerde<OrderCreatedEventMessage> orderEventSerde = new JsonSerde<>(OrderCreatedEventMessage.class);
        orderEventSerde.ignoreTypeHeaders();
        JsonSerde<OrderAnalytics> analyticsSerde = new JsonSerde<>(OrderAnalytics.class);

        KStream<String, OrderCreatedEventMessage> orderStream = builder.stream("order-events",
                Consumed.with(Serdes.String(), orderEventSerde));

        KTable<Windowed<String>, OrderAnalytics> analyticsTable = orderStream
                .groupByKey()
                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                .aggregate(
                        () -> new OrderAnalytics(Instant.now(), Instant.now(), 0L, 0.0),
                        (key, orderEvent, analytics) -> {
                            analytics.setNbCommandes(analytics.getNbCommandes() + 1);
                            analytics.setTotalCommandes(analytics.getTotalCommandes() + calculateOrderTotal(orderEvent));
                            analytics.setWindowEnd(Instant.now());
                            return analytics;
                        },
                        Materialized.with(Serdes.String(), analyticsSerde)
                );

        KStream<Windowed<String>, OrderAnalytics> windowedAnalytics = analyticsTable.toStream()
                .peek((windowedKey, analytics) -> {
                    log.info("Analytics window: {} - {}, Orders: {}, Total: {}",
                            windowedKey.window().startTime(),
                            windowedKey.window().endTime(),
                            analytics.getNbCommandes(),
                            analytics.getTotalCommandes());
                });

        KStream<String, OrderAnalytics> analytics = windowedAnalytics
                .selectKey((windowedKey, value) -> windowedKey.key());
        analytics.to("order-analytics", Produced.with(Serdes.String(), analyticsSerde));

        return analytics;
    }

    private double calculateOrderTotal(OrderCreatedEventMessage event) {
        if (event.getOrderLines() == null) return 0.0;
        return event.getOrderLines().stream()
                .mapToDouble(line -> line.getQuantite() * line.getPrixUnitaire() * (1 - line.getRemise() / 100))
                .sum();
    }
}
