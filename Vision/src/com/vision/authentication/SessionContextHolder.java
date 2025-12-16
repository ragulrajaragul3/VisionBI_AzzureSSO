package com.vision.authentication;

import java.util.HashMap;

import javax.servlet.http.HttpSession;


import jcifs.util.Base64;

import com.vision.vb.VisionUsersVb;


public class SessionContextHolder {
	private static HashMap<String, LocalSession> sessionHolder = new HashMap<String, LocalSession>();
	private static InheritableThreadLocalSecurityContextHolder strategy = new InheritableThreadLocalSecurityContextHolder();
	public synchronized static void addOrUpdate(String sessionId, HttpSession session){
		if(sessionHolder.containsKey(sessionId)){
			LocalSession localSession = sessionHolder.get(sessionId);
			localSession.setLastAccessedTime(session.getLastAccessedTime());
		}else{
			LocalSession localSession = new LocalSession(sessionId, session);
			sessionHolder.put(sessionId, localSession);
		}
	}
	public synchronized static boolean isSessionExpired(String sessionId){
		if(sessionHolder.containsKey(sessionId)){
			LocalSession localSession = sessionHolder.get(sessionId);
			return localSession.isSessionExpired();
		}
		return true;
	}
	public synchronized static VisionUsersVb getUserDetails(String sessionId){
		if(sessionHolder.containsKey(sessionId)){
			LocalSession localSession = sessionHolder.get(sessionId);
			return localSession.getUserDetails();
		}else{
			return null;
		}
	}
	public synchronized static void expireSession(String sessionId){
		if(sessionHolder.containsKey(sessionId)){
			sessionHolder.remove(sessionId);
		}
	}
	public synchronized static void expireAllSessions(){
		if(sessionHolder != null && !sessionHolder.isEmpty()){
			sessionHolder.clear();
		}
		if(strategy != null){
			strategy = null;
		}
	}
	public synchronized static String encodedSessionId(String sessionId){
		if(sessionHolder.containsKey(sessionId)){
			LocalSession localSession = sessionHolder.get(sessionId);
			return localSession.encode();
		}
		return null;
	}
	public static void setContext(VisionUsersVb context) {
		strategy.setContext(context);
	}
	public static VisionUsersVb getContext() {
		return strategy.getContext();
	}
}

class LocalSession {
	private String id;
	private long lastAccessedTime;
	private long maxInactiveInterval;
	private VisionUsersVb userDetails;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public long getLastAccessedTime() {
		return lastAccessedTime;
	}
	public void setLastAccessedTime(long lastAccessedTime) {
		this.lastAccessedTime = lastAccessedTime;
	}
	public VisionUsersVb getUserDetails() {
		return userDetails;
	}
	public void setUserDetails(VisionUsersVb userDetails) {
		this.userDetails = userDetails;
	}
	public long getMaxInactiveInterval() {
		return maxInactiveInterval;
	}
	public void setMaxInactiveInterval(long maxInactiveInterval) {
		this.maxInactiveInterval = maxInactiveInterval;
	}
	public String encode(){
		return Base64.encode(getId().getBytes());
	}
	public LocalSession(String sessionId, HttpSession session){
		this.id = sessionId;
		this.lastAccessedTime = session.getLastAccessedTime();
		this.userDetails = (VisionUsersVb) session.getAttribute("userDetails");
		this.maxInactiveInterval = session.getMaxInactiveInterval();
	}
	public boolean isSessionExpired(){
		return (maxInactiveInterval * 60 * 1000) < (System.currentTimeMillis() - lastAccessedTime );
	}
}
class InheritableThreadLocalSecurityContextHolder {
	//~ Static fields/initializers
	private static ThreadLocal<VisionUsersVb> contextHolder = new InheritableThreadLocal<VisionUsersVb>();
	//~ Methods
	
	public void clearContext() {
		contextHolder.set(null);
	}
	public VisionUsersVb getContext() {
		if (contextHolder.get() == null) {
			return null;
		}
		return (VisionUsersVb) contextHolder.get();
	}
	public void setContext(VisionUsersVb context) {
		contextHolder.set(context);
	}
}

