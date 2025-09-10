FROM openjdk:11
WORKDIR /thisapp
COPY ./target/*.jar app.jar
ENV JAVA_TOOL_OPTIONS="-Xms256M -Xmx256M -XX:+UseG1GC -XX:MaxGCPauseMillis=100 -XX:G1HeapRegionSize=1M -XX:ReservedCodeCacheSize=96M -Xlog:gc*:file=gc.log:time:filecount=5,filesize=10M"
ENV MYSQL_HOST="192.168.10.31"
ENV MYSQL_PORT="3306"
EXPOSE 8080
CMD sh -c "java $JAVA_OPTS -jar app.jar"