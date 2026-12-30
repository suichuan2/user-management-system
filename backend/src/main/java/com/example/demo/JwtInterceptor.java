package com.example.demo;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserMapper userMapper;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 放行跨域预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        // 1. 从请求头中获取 Token（通常前端会在 Header 里加一个 Authorization 字段）
        String token = request.getHeader("Authorization");

        // 2. 如果没带 Token，直接拦截
        if (token == null || token.isEmpty()) {
            response.setStatus(401); // 401 代表未授权
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"msg\":\"请先登录！没有Token不能访问！\"}");
            return false; // false 表示拦截，不放行
        }

        // 3. 如果带了 Token，尝试解析验证
        try {
            // 有些前端会默认加个 "Bearer " 前缀，我们这里把它去掉
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            Claims claims = jwtUtil.parseToken(token);
            // 验证通过，把用户名存到 request 里，方便后面 Controller 可能会用到
            request.setAttribute("username", claims.getSubject());
            // 4. 权限校验：普通用户不能 GET /users
            String uri = request.getRequestURI();
            if (uri.startsWith("/users") && "GET".equalsIgnoreCase(request.getMethod())) {
                User dbUser = userMapper.selectOne(
                        new QueryWrapper<User>().eq("username", claims.getSubject())
                );
                if (dbUser == null || !"admin".equals(dbUser.getRole())) {
                    response.setStatus(403);
                    response.setContentType("application/json;charset=utf-8");
                    response.getWriter().write("{\"msg\":\"无权限获取用户列表\"}");
                    return false;
                }
            }
            return true; // true 表示放行

        } catch (Exception e) {
            // Token 被篡改、过期或格式不对
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"msg\":\"Token 无效或已过期，请重新登录！\"}");
            return false;
        }
    }
}

