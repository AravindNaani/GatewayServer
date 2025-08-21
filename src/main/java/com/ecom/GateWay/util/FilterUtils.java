package com.ecom.GateWay.util;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import java.util.List;

@Component
public class FilterUtils {

    public static final String TRACE_ID = "X-Trace-Id";

    public String getTraceId(HttpHeaders headers) {
        if (headers.get(TRACE_ID) != null) {
            List<String> headersList = headers.get(TRACE_ID);
            return headersList.stream().findFirst().get();
        } else {
            return null;
        }
    }

    public ServerWebExchange setRequestHeader(ServerWebExchange exchange, String headerName, String headerValue) {
        return exchange.mutate()
                .request(exchange.getRequest().mutate().header(headerName, headerValue).build()).build();
    }
}
