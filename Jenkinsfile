pipelie{
	agent any
	
	parameters{
		string(name:'BROWSER',defaultValue: 'Chrome')
		string(name: 'BASE_URL',defaultValue: 'https://opensource-demo.orangehrmlive.com')
		string(name: 'USERNAME',defaultValue: 'Admin')
		string(name:'PASS', deafultValue: 'admin123')
	}
	
	tools{
		jdk 'JDK11'
		maven 'Maven3'
	}
	
	stages{
		stage('Checkout Code'){
			steps {
				git branch: 'main',
				url: 
			}
		}
		
		stage('Run Selenium Tests'){
			steps{
				sh '''
				mvn clean test \
				 -DBROWSER=$BROWSER \
				 -DBASE_URL=$BASE_URL \
				 -DUSERNAME=$USERNAME \
				 -DPASSWORD=$PASSWORD
				 '''
			}
		}
	}
	
	post {
		always{
			archiveArtifacts 'test-output/**'
		}
	}
}