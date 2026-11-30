import jenkins.model.Jenkins
import org.jenkinsci.plugins.workflow.cps.CpsFlowDefinition
import org.jenkinsci.plugins.workflow.job.WorkflowJob

def jenkins = Jenkins.get()
def jobName = 'build-and-deploy'

if (jenkins.getItem(jobName) == null) {
    def job = jenkins.createProject(WorkflowJob, jobName)
    job.setDefinition(new CpsFlowDefinition("node { dir('/workspace') { load 'Jenkinsfile' } }", true))
    job.save()
}
