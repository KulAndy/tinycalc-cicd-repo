
def owner = System.getenv('GITHUB_OWNER')
def repo = System.getenv('GITHUB_REPO')

if (!owner || !repo) {
    throw new IllegalStateException(
        'GITHUB_OWNER and GITHUB_REPO must be set'
    )
}

multibranchPipelineJob('tinycalc') {
    displayName('TinyCalc - Multibranch CI')

    description(
        'Automatycznie utworzony przez Jenkins Job DSL'
    )

    branchSources {
        branchSource {
            source {
                github {
                    id('tinycalc-github-source')
                    repoOwner(owner)
                    repository(repo)
                    credentialsId('github-token')

                    traits {
                        gitHubBranchDiscovery {
                            strategyId(1)
                        }

                        gitHubPullRequestDiscovery {
                            strategyId(1)
                        }
                    }
                }
            }
        }
    }

    factory {
        workflowBranchProjectFactory {
            scriptPath('Jenkinsfile')
        }
    }

    orphanedItemStrategy {
        discardOldItems {
            daysToKeep(30)
            numToKeep(20)
        }
    }

    triggers {
        periodic(5)
    }
}
