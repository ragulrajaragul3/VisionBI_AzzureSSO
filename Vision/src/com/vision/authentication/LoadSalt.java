package com.vision.authentication;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.concurrent.TimeUnit;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.RandomStringUtils;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.vision.util.ValidationUtil;

public class LoadSalt implements Filter {
	private static int maxCatchSize;
	private static int catchExpireTime;
	
	public LoadSalt(){
		this.maxCatchSize = 5000;
		this.catchExpireTime = 30;
	}
	
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException {

        // Assume its HTTP
        HttpServletRequest httpReq = (HttpServletRequest) request;

        // Check the user session for the salt cache, if none is present we create one
        Cache<String, Boolean> csrfPreventionSaltCache = (Cache<String, Boolean>)
            httpReq.getSession().getAttribute("csrfPreventionSaltCache");

        if (csrfPreventionSaltCache == null){
            csrfPreventionSaltCache = CacheBuilder.newBuilder()
                .maximumSize(maxCatchSize)
                .expireAfterWrite(catchExpireTime, TimeUnit.MINUTES)
                .build();

            httpReq.getSession().setAttribute("csrfPreventionSaltCache", csrfPreventionSaltCache);
        }

        // Generate the salt and store it in the users cache
//    	random(int count, int start, int end, boolean letters, boolean numbers, char[] chars, Random random) 
        String salt = RandomStringUtils.random(20, 0, 0, true, true, null, new SecureRandom());
        csrfPreventionSaltCache.put(salt, Boolean.TRUE);

        // Add the salt to the current request so it can be used
        // by the page rendered in this request
        httpReq.setAttribute("csrfPreventionSalt", salt);

        chain.doFilter(request, response);
    }

    @Override
    public void init(FilterConfig config) throws ServletException {
    	try{
    		Enumeration e = config.getInitParameterNames();
            while (e.hasMoreElements()) {
                String name = (String)e.nextElement();
                if(ValidationUtil.isValid(config.getInitParameter(name))){
                	if("maxCatchSize".equalsIgnoreCase(name)){
                    	maxCatchSize=Integer.parseInt(config.getInitParameter(name));
                    }else if("catchExpireTime".equalsIgnoreCase(name)){
                    	catchExpireTime=Integer.parseInt(config.getInitParameter(name));
                    }
                }
            }
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    }

    @Override
    public void destroy() {
    }
}