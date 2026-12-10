def call(String mvnaction) {
    
       if ("${mvnaction}" == "Clean")
                    {
                    sh "mvn clean"
                    }
              else if ("${mvnaction}" == "Compile")
                    {
                    sh "mvn clean compile"
                    }
               else if ("${mvnaction}" == "Test")
                    {
                    sh "mvn clean test"
                    }
                 else if ("${mvnaction}" == "Install")
                    {
                    sh "mvn clean install"
                    }
                else if ("${mvnaction}" == "Build")
                    {
                    sh "mvn clean package"
                    }
                else if ("${mvnaction}" == "Review")
                    {
                    sh "mvn pmd:pmd"
                    }

}
