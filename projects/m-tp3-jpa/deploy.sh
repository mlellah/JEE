#!/bin/sh
mvn clean package -q && \
docker cp target/boutique-api.war wildfly_jee:/opt/jboss/wildfly/standalone/deployments/ && \
sleep 5 && docker logs --tail 15 wildfly_jee