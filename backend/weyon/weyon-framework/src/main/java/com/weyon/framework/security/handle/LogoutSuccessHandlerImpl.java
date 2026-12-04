package com.weyon.framework.security.handle;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import com.alibaba.fastjson2.JSON;
import com.weyon.common.constant.Constants;
import com.weyon.common.core.domain.AjaxResult;
import com.weyon.common.core.domain.model.LoginUser;
import com.weyon.common.utils.MessageUtils;
import com.weyon.common.utils.ServletUtils;
import com.weyon.common.utils.StringUtils;
import com.weyon.framework.manager.AsyncManager;
import com.weyon.framework.manager.factory.AsyncFactory;
import com.weyon.framework.web.service.TokenService;

/**
 * 自定义退出处理类 返回成功
 * 
 * @author weyon
 */
@Configuration
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler{
    @Autowired
    private TokenService tokenService;

    /**
     * 退出处理
     * 
     * @return
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException{
        LoginUser loginUser = tokenService.getLoginUser(request);
        if (StringUtils.isNotNull(loginUser)){
            String userName = loginUser.getUsername();
            // 删除用户缓存记录
            tokenService.delLoginUser(loginUser.getToken());
            // 记录用户退出日志
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(userName, Constants.LOGOUT, MessageUtils.message("user.logout.success")));
        }
        ServletUtils.renderString(response, JSON.toJSONString(AjaxResult.success(MessageUtils.message("user.logout.success"))));
    }
}
