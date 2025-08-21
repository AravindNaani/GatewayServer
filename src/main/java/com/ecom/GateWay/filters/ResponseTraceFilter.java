package com.ecom.GateWay.filters;

import com.ecom.GateWay.util.FilterUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

@Configuration
public class ResponseTraceFilter {

    private static final Logger logger = LoggerFactory.getLogger(ResponseTraceFilter.class);

    @Autowired
    private FilterUtils filterUtils;

    /**
     * This filter is used to add the Trace ID to the response headers.
     * It retrieves the Trace ID from the request headers and adds it to the response headers.
     *
     * @return a GlobalFilter that processes the response
     */

    @Bean
    public GlobalFilter postGlobalFilter() {
        return (exchange, chain) -> {
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                HttpHeaders headers = exchange.getRequest().getHeaders();
                String traceId = filterUtils.getTraceId(headers);
                logger.debug("Updated response with Trace ID: {}", traceId);
                exchange.getResponse().getHeaders().add(FilterUtils.TRACE_ID,traceId);
            }));
        };
    }
}

