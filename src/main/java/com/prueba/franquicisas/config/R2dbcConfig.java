package com.prueba.franquicisas.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.ReactiveAuditorAware;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.dialect.PostgresDialect;
import org.springframework.r2dbc.connection.R2dbcTransactionManager;
import org.springframework.transaction.ReactiveTransactionManager;
import reactor.core.publisher.Mono;

import java.util.List;

@Configuration
@EnableR2dbcAuditing
/** Configuración de R2DBC, transacciones reactivas y auditoría del sistema. */
public class R2dbcConfig {

    /**
     * Configura las conversiones personalizadas de R2DBC para PostgreSQL.
     *
     * @return conversiones configuradas
     */
    @Bean
    public R2dbcCustomConversions r2dbcCustomConversions() {
        return R2dbcCustomConversions.of(PostgresDialect.INSTANCE, List.of());
    }

    /**
     * Registra el administrador de transacciones reactivo.
     *
     * @param connectionFactory fábrica reactiva de conexiones
     * @return administrador de transacciones
     */
    @Bean
    public ReactiveTransactionManager transactionManager(ConnectionFactory connectionFactory) {
        return new R2dbcTransactionManager(connectionFactory);
    }

    /**
     * Define el usuario utilizado por la auditoría de R2DBC.
     *
     * @return proveedor reactivo del usuario actual
     */
    @Bean
    public ReactiveAuditorAware<String> auditorAware() {
        return () -> Mono.just("system");
    }

}
