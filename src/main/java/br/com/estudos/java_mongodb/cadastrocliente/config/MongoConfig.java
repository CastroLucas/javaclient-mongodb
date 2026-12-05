package br.com.estudos.java_mongodb.cadastrocliente.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    // Puxa o valor do yaml; se falhar, usa o valor padrão após os dois pontos (:)
    @Value("${spring.data.mongodb.uri:mongodb://localhost:27017/br_clientes_db}")
    private String mongoUri;

    @Override
    protected String getDatabaseName() {
        return "br_clientes_db";
    }

    @Override
    public MongoClient mongoClient() {
        ConnectionString connectionString = new ConnectionString(mongoUri);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connectionString)
                .build();

        return MongoClients.create(settings);
    }
}