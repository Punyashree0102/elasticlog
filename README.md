# elasticlog

This repository my project "Centralized Logging Solution for Microservices with Elastic stack".

**Step 1:** https://artifacts.elastic.co/downloads/elasticsearch/elasticsearch-8.14.1-windows-x86_64.zip 
https://artifacts.elastic.co/downloads/logstash/logstash-8.14.1-windows-x86_64.zip
https://artifacts.elastic.co/downloads/kibana/kibana-8.14.1-windows-x86_64.zip
blob:https://web.whatsapp.com/e3510ed8-5e56-4b38-83ef-25227fd65a49
https://artifacts.elastic.co/downloads/beats/elastic-agent/elastic-agent-8.14.2-windows-x86_64.zip
Download the elastic search, logstash, kibana, spring boot app and elastic agentfrom the above link and install it.From the folder elastic search, navigate to -> bin -> run powershell terminal and give the below command
.\elasticsearch.bat 
Then check the localhost:9200 for this details – you can see the json output.

**Step 2:** Now run the logstash and kibana by following the same procedure as of elastic search.
In powershell: 
.\logstash.bat
.\kibana.bat

**Step 3:** Next step is to do configuration of log file inside the logstash file and add the configurations in the name logstash-springbootapplicationlog.conf
Then download and install Filebeat from the below link  and then open the filebeat.example 
https://www.elastic.co/downloads/beats/filebeat
Add the path in the configuration file. For example:
paths:
    -D:\ElasticLog\tools\logs\*.log

**Step 4:** Once the configurations are, we need to save the file and then run the spring boot application to collect logs.
Now copy the rest api : /logapi
And access the host : localhost:8081/logapi

**Step 5:** Now, logs have been collected. The log files are collected in C:\Tools\logs

**Step 6:** Once the logs have been collected we need to run Filebeat from the mentioned location with the command 
C:\Program Files\Elastic\Beats\8.14.1\filebeat>filebeat.exe -e -c filebeat.yml

**Step 7:** To display the log file in Kibana using Spring boot: Select upload file - the log file generated from spring boot application will be indexed here in Kibana dashboard and will it be displayed. Here you can see the documentation, graphical represtation and health of the logs generated from the various microservices.
