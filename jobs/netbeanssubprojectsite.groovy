#!groovy
/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */


def netbeansSubprojectSiteJob(Map m, Closure c = {}) {
    multibranchPipelineJob("NetBeans/netbeans-subproject-site-${m.name}") {
        description("Apache NetBeans maven ${m.name} site generation")
    
        displayName("netbeans-subproject-site-${m.name}")
        branchSources  {
            branchSource {
                source {
                    git {
                        remote ("https://github.com/apache/netbeans-${m.name}")
                        traits {
                            gitBranchDiscovery()
                            gitTagDiscovery()
                            headRegexFilter {
                                regex("(master|${m.tagname}-.*)")
                            }
                        }
                    }
                }
            }
        }
        factory {
            workflowBranchProjectFactory {
                // Relative location within the checkout of our Pipeline script.
                scriptPath("Jenkinsfilesite.groovy")
            }
        }
        orphanedItemStrategy {
            discardOldItems {
                numToKeep(4)
                daysToKeep(5)
            }
        }
        triggers {
            periodicFolderTrigger {
                interval("1d")
            }
        }
        c.delegate = delegate 
        c()
    }
     
}

netbeansSubprojectSiteJob(name:'parent',tagname:'netbeans-parent',xvfb:false) {
}
netbeansSubprojectSiteJob(name:'mavenutils-nbm-maven-plugin',tagname:'utilities-parent',xvfb:false) {
}
