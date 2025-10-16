

package com.ynu.common.systemlog;


import com.ynu.common.security.entity.SecuritySysUser;
import com.ynu.common.security.entity.SecurityUser;
import com.ynu.model.entity.SysLog;
import com.baomidou.mybatisplus.core.toolkit.SystemClock;
import com.ynu.service.SysLogService;
import jakarta.annotation.Resource;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;


@Aspect
@Component
public class SysLogAspect {
	@Resource
	private SysLogService sysLogService;
	private static Logger logger = LoggerFactory.getLogger(SysLogAspect.class);

	@Around("@annotation(sysLog)")
	public Object around(ProceedingJoinPoint joinPoint, com.ynu.common.systemlog.SysLog sysLog) throws Throwable {
		long beginTime = SystemClock.now();
		//执行方法
		Object result = joinPoint.proceed();
		//执行时长(毫秒)
		long time = SystemClock.now() - beginTime;


		SysLog sysLogEntity = new SysLog();
		if(sysLog != null){
			//注解上的描述
			sysLogEntity.setOperation(sysLog.value());
		}

		//请求的方法名
		String className = joinPoint.getTarget().getClass().getName();
		String methodName = joinPoint.getSignature().getName();
		sysLogEntity.setMethod(className + "." + methodName + "()");

		//请求的参数
		Object[] args = joinPoint.getArgs();
		String params = Json.toJsonString(args[0]);
		sysLogEntity.setParams(params);

		//设置IP地址
		sysLogEntity.setIp(IpHelper.getIpAddr());

		//用户名
		UserDetails userDetails= (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		if (userDetails instanceof SecurityUser){
			SecurityUser securityUser= (SecurityUser) userDetails;
			String username=securityUser.getUsername();
			sysLogEntity.setUsername(username);
		}
		else {
			SecuritySysUser securityUser= (SecuritySysUser) userDetails;
			String username=securityUser.getUsername();
			sysLogEntity.setUsername(username);
		}

		sysLogEntity.setTime(time);
		sysLogEntity.setCreateTime(LocalDateTime.now());
		//保存系统日志
		sysLogService.saveLog(sysLogEntity);


		return result;
	}

}
