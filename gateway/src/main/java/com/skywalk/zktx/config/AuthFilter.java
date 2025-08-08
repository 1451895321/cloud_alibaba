//package com.skywalk.zktx.config;
//
//import com.alibaba.fastjson2.JSON;
//import com.alibaba.fastjson2.JSONObject;
//import com.skywalk.zktx.entity.ContextUser;
//import com.skywalk.zktx.entity.PermissionCheckDTO;
//import com.skywalk.zktx.entity.ResponseResult;
//import com.skywalk.zktx.feign.AuthFeignClient;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//@Component
//public class AuthFilter implements GlobalFilter, Ordered {
//
//    @Autowired
//    private  AuthFeignClient authFeignClient;
//
//
//    // Knife4j 相关路径
//    private static final String[] KNIFE4J_PATHS = {
//            "/doc.html",
//            "/webjars/**",
//            "/swagger-resources/**",
//            "/v3/api-docs/**",
//            "/v3/api-docs",
//            "/favicon.ico"
//    };
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//        String path = request.getPath().value();
//        String method = request.getMethod().name();
//
//        // 检查是否是 Knife4j 相关路径
//        for (String knife4jPath : KNIFE4J_PATHS) {
//            if (path.startsWith(knife4jPath) || path.matches(knife4jPath.replace("**", ".*"))) {
//                return chain.filter(exchange);
//            }
//        }
//
//        // 放行登录、注册等公开接口
//        if (path.startsWith("/auth/login") || path.startsWith("/auth/register")) {
//            return chain.filter(exchange);
//        }
//
//        // 获取token
//        String token = request.getHeaders().getFirst("Authorization");
//        if (StringUtils.isBlank(token)) {
//            return unauthorizedResponse(exchange, "缺少token");
//        }
//
//        // 验证token
//        ResponseResult<Boolean> validateResult = authFeignClient.validateToken(token);
//        if (!validateResult.isSuccess() || !validateResult.getData()) {
//            return unauthorizedResponse(exchange, "token无效或已过期");
//        }
//
//        // 检查权限
//        PermissionCheckDTO checkDTO = new PermissionCheckDTO();
//        checkDTO.setUrl(path);
//        checkDTO.setMethod(method);
//        ResponseResult<Boolean> permissionResult = authFeignClient.checkPermission(token, checkDTO);
//        if (!permissionResult.isSuccess() || !permissionResult.getData()) {
//            return unauthorizedResponse(exchange, "无访问权限");
//        }
//
//        // 将用户信息传递给下游服务
//        ServerHttpRequest newRequest = request.mutate()
//                .header("X-User-Info", extractUserInfoFromToken(token))
//                .build();
//
//        return chain.filter(exchange.mutate().request(newRequest).build());
//    }
//
//    private String extractUserInfoFromToken(String token) {
//        // 解析token获取用户信息，实际实现可能需要调用auth服务
//        ResponseResult<ContextUser> permissionResult = authFeignClient.getUserDetails(token);
//        return JSONObject.toJSONString(permissionResult.getData());
//    }
//
//    private Mono<Void> unauthorizedResponse(ServerWebExchange exchange, String message) {
//        ServerHttpResponse response = exchange.getResponse();
//        response.setStatusCode(HttpStatus.UNAUTHORIZED);
//        response.getHeaders().add("Content-Type", "application/json");
//
//        ResponseResult<?> result = ResponseResult.fail(message);
//        DataBuffer buffer = response.bufferFactory().wrap(JSON.toJSONBytes(result));
//        return response.writeWith(Mono.just(buffer));
//    }
//
//    @Override
//    public int getOrder() {
//        return Ordered.HIGHEST_PRECEDENCE;
//    }
//}