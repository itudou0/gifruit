package com.weyon.web.controller.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.weyon.common.core.controller.BaseController;
import com.weyon.common.core.domain.AjaxResult;
import com.weyon.common.core.domain.model.RegisterBody;
import com.weyon.common.utils.StringUtils;
import com.weyon.framework.web.service.SysRegisterService;
import com.weyon.system.service.SysConfigService;

/**
 * 注册验证
 * 
 * @author weyon
 */
@RestController
public class SysRegisterController extends BaseController{
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private SysConfigService configService;

    @PostMapping("/register")
    public AjaxResult register(@RequestBody RegisterBody user){
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser")))){
            return error("当前系统没有开启注册功能！");
        }
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}
