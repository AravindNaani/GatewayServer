package com.ecom.GateWay.filters;

import com.ecom.GateWay.util.FilterUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Order(1)
@Component
public class RequestTraceFilter implements GlobalFilter {

    /**
     * This filter is used to trace requests in the gateway.
     * It can be used to log request details or perform other tracing operations.
     *
     * @param exchange the current server web exchange
     * @param chain the gateway filter chain
     * @return a Mono that indicates when the filter processing is complete
     */

    private static final Logger logger = LoggerFactory.getLogger(RequestTraceFilter.class);

    @Autowired
    private FilterUtils filterUtils;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders httpHeaders = exchange.getRequest().getHeaders();
        if(isTraceIdPresent(httpHeaders)){
            logger.debug("Trace ID found in request headers: {}", filterUtils.getTraceId(httpHeaders));
        }else {
            String traceId = generateTraceId();
            exchange = filterUtils.setRequestHeader(exchange, FilterUtils.TRACE_ID, traceId);
            logger.debug("Trace ID not found in request headers. Generating new Trace ID: {}", traceId);
        }
        return chain.filter(exchange);
    }

    private boolean isTraceIdPresent(HttpHeaders headers){
        if(filterUtils.getTraceId(headers) != null){
            return true;
        } else {
            return false;
        }
    }

    private String generateTraceId() {
        return UUID.randomUUID().toString();
    }
}
