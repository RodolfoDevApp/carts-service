FROM eclipse-temurin:21-jre
WORKDIR /app

# Copiamos el jar ya construido del módulo API
COPY cart-api/target/cart-api-*.jar app.jar

# Puerto interno del cart-service (el mismo que tienes en application.properties)
EXPOSE 8083

ENTRYPOINT ["java","-jar","/app/app.jar"]
