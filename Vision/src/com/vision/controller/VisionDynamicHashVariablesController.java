
package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.VisionDynamicHashVariablesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Crypto;
import com.vision.util.ValidationUtil;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionDynamicHashVariablesVb;
import com.vision.wb.VisionDynamicHashVariablesWb;


public class VisionDynamicHashVariablesController extends MultiActionController {
	private VisionDynamicHashVariablesWb visionDynamicHashVariablesWb; 
	private VisionDynamicHashVariablesDao visionDynamicHashVariablesDao;
	
	
	
	public VisionDynamicHashVariablesDao getVisionDynamicHashVariablesDao() {
		return visionDynamicHashVariablesDao;
	}
	public void setVisionDynamicHashVariablesDao(
			VisionDynamicHashVariablesDao visionDynamicHashVariablesDao) {
		this.visionDynamicHashVariablesDao = visionDynamicHashVariablesDao;
	}
	public VisionDynamicHashVariablesWb getVisionDynamicHashVariablesWb() {
		return visionDynamicHashVariablesWb;
	}
	public void setVisionDynamicHashVariablesWb(
			VisionDynamicHashVariablesWb visionDynamicHashVariablesWb) {
		this.visionDynamicHashVariablesWb = visionDynamicHashVariablesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().insertRecord(visionDynamicHashVariablesVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().modifyRecord(visionDynamicHashVariablesVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().deleteRecord(visionDynamicHashVariablesVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().reject(visionDynamicHashVariablesVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().approve(visionDynamicHashVariablesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionDynamicHashVariablesPop1");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			List<VisionDynamicHashVariablesVb> queryList = getVisionDynamicHashVariablesWb().getQueryPopupResults(visionDynamicHashVariablesVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().getQueryResults(visionDynamicHashVariablesVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionDynamicHashVariablesWb().reviewRecord(visionDynamicHashVariablesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionDynamicHashVariablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariablesPop1");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().bulkReject(genrateLiist(request), visionDynamicHashVariablesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionDynamicHashVariablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionDynamicHashVariablesPop1");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionDynamicHashVariablesWb().bulkApprove(genrateLiist(request), visionDynamicHashVariablesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<VisionDynamicHashVariablesVb> genrateLiist(HttpServletRequest request){
		List<VisionDynamicHashVariablesVb> list = new ArrayList<VisionDynamicHashVariablesVb>();
		VisionDynamicHashVariablesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new VisionDynamicHashVariablesVb();
			if(request.getParameter("txtVariableName"+i) != null)
				vObject.setVariableName(request.getParameter("txtVariableName"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			ArrayList arrayList = getVisionDynamicHashVariablesWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("VisionDynamicHashVariables");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public ModelAndView addModvalidate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="Validate";
			try{
				HttpSession session = request.getSession();
				modelAndView = new ModelAndView("DynamicHashVariablesValidate");
				VisionDynamicHashVariablesVb visionDynamicHashVariablesVb=new VisionDynamicHashVariablesVb();
				ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
				binder.bind(request);
				String paramDbType = request.getParameter("txtVariableScript");
				String paramServiceName = null;
				String paramSID = null;
				String paramDbUser = null;
				String paramDbPwd = null;
				String databaseIp = null;
				String paramDbPort = null;
				String paramDbLink = null;
				String paramDbSchema = null;
				String paramDbInst = null;
				String suffix= null;
				String prefix=  null;
				String dbName=null;
				String serverIP=  null;
				String serverHostName= null;
				String serverUser=null;
				String serverPwd=  null;
				String serverPort=null;
				String dbScript = visionDynamicHashVariablesVb.getVariableScript();
				if(!visionDynamicHashVariablesVb.getVariableScript().equalsIgnoreCase("")&&!visionDynamicHashVariablesVb.getVariableScript().equalsIgnoreCase(null)){
					paramDbType=getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DATABASE_TYPE");
					databaseIp=getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_IP");
					if(ValidationUtil.isValid(databaseIp) && "ENCRYPT".equalsIgnoreCase(CommonUtils.encryptCheck(dbScript, "DB_IP"))){
						databaseIp = Crypto.decrypt(databaseIp, "DB_IP");
					}
					paramServiceName=getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVICE_NAME");
					paramSID = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SID");
					paramDbUser = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "USER");
					if(ValidationUtil.isValid(paramDbUser) && "ENCRYPT".equalsIgnoreCase(CommonUtils.encryptCheck(dbScript, "USER"))){
						paramDbUser = Crypto.decrypt(paramDbUser, "USER");
					}
					paramDbPwd = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "PWD");
					if(ValidationUtil.isValid(paramDbPwd) && "ENCRYPT".equalsIgnoreCase(CommonUtils.encryptCheck(dbScript, "PWD"))){
						paramDbPwd = Crypto.decrypt(paramDbPwd, "PWD");
					}
					paramDbPort = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_PORT");
					if(ValidationUtil.isValid(paramDbPort) && "ENCRYPT".equalsIgnoreCase(CommonUtils.encryptCheck(dbScript, "DB_PORT"))){
						paramDbPort = Crypto.decrypt(paramDbPort, "DB_PORT");
					}
					paramDbLink = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_LINK");
                    paramDbSchema = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_SCHEMA");
                    paramDbInst = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_INSTANCE");
                    suffix = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SUFFIX");
                    prefix = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "PREFIX");
                    dbName = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "DB_NAME");
                    serverIP = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVER_IP");
                    serverHostName = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVER_HOSTNAME");
                    serverUser = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVER_USER");
                    serverPwd = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVER_PWD");
                    serverPort = getVisionDynamicHashVariablesDao().getVisionBusinessDate(visionDynamicHashVariablesVb.getVariableScript(), "SERVER_PORT");

				}
				visionDynamicHashVariablesVb.setDatabaseType(paramDbType);
				visionDynamicHashVariablesVb.setDatabaseIp(databaseIp);
				visionDynamicHashVariablesVb.setServiceName(paramServiceName);
				visionDynamicHashVariablesVb.setSid(paramSID);
				visionDynamicHashVariablesVb.setUser(paramDbUser);
				visionDynamicHashVariablesVb.setPwd(paramDbPwd);
				visionDynamicHashVariablesVb.setDbPort(paramDbPort);
				visionDynamicHashVariablesVb.setDbLink(paramDbLink);
				visionDynamicHashVariablesVb.setSchema(paramDbSchema);
				visionDynamicHashVariablesVb.setDbInstance(paramDbInst);
				visionDynamicHashVariablesVb.setSuffix(suffix);
				visionDynamicHashVariablesVb.setPrefix(prefix);
				visionDynamicHashVariablesVb.setDbName(dbName);
				visionDynamicHashVariablesVb.setServerIP(serverIP);
				visionDynamicHashVariablesVb.setServerHostName(serverHostName);
				visionDynamicHashVariablesVb.setServerUser(serverUser);
				visionDynamicHashVariablesVb.setServerPwd(serverPwd);
				visionDynamicHashVariablesVb.setServerPort(serverPort);
				arrListLocal.add(visionDynamicHashVariablesVb);
				modelAndView.addObject("childqueryPop", arrListLocal);
			  return modelAndView;
			}catch (Exception e) {
				return modelAndView;
			}
	}
	public ModelAndView encryptVariableScript(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		VisionDynamicHashVariablesVb visionDynamicHashVariablesVb = new VisionDynamicHashVariablesVb();
		StringBuilder scriptFormation = new StringBuilder();
		String encryptedvalue = "";
		String scriptedValue=null;
		try {
			modelAndView = new ModelAndView("DynamicHashVariablesValidate");
			ServletRequestDataBinder binder = createBinder(request, visionDynamicHashVariablesVb);
			binder.bind(request);
			String dbScript = visionDynamicHashVariablesVb.getVariableScript();
			
			if(ValidationUtil.isValid(visionDynamicHashVariablesVb.getDatabaseType())){
				scriptFormation.append("{DATABASE_TYPE:#CONSTANT$@!" + visionDynamicHashVariablesVb.getDatabaseType() + "#}");
			}
			if(ValidationUtil.isValid(visionDynamicHashVariablesVb.getDatabaseIp())){
				encryptedvalue = Crypto.encrypt(visionDynamicHashVariablesVb.getDatabaseIp(),"DB_IP");
				scriptFormation.append("{" + "DB_IP" + ":#ENCRYPT$@!" + encryptedvalue + "#}");
			}
			if(ValidationUtil.isValid(visionDynamicHashVariablesVb.getDbPort())){
				encryptedvalue = Crypto.encrypt(visionDynamicHashVariablesVb.getDbPort(),"DB_PORT");
				scriptFormation.append("{" + "DB_PORT" + ":#ENCRYPT$@!" + encryptedvalue + "#}");
			}
			
			if(ValidationUtil.isValid(visionDynamicHashVariablesVb.getUser())){
				encryptedvalue = Crypto.encrypt(visionDynamicHashVariablesVb.getUser(),"USER");
				scriptFormation.append("{" + "USER" + ":#ENCRYPT$@!" + encryptedvalue + "#}");
			}
			if(ValidationUtil.isValid(visionDynamicHashVariablesVb.getPwd())){
				encryptedvalue = Crypto.encrypt(visionDynamicHashVariablesVb.getPwd(),"PWD");
				scriptFormation.append("{" + "PWD" + ":#ENCRYPT$@!" + encryptedvalue + "#}");
			}
			scriptFormation.append("{" + "SERVICE_NAME" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getVariableName() + "#}");			
			scriptFormation.append("{" + "SID" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getSid() + "#}");			
			scriptFormation.append("{" + "DB_SCHEMA" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getSchema() + "#}");			
			scriptFormation.append("{" + "DB_LINK" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getDbLink() + "#}");			
			scriptFormation.append("{" + "SUFFIX" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getSuffix() + "#}");			
			scriptFormation.append("{" + "PREFIX" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getPrefix() + "#}");			
			scriptFormation.append("{" + "DB_INSTANCE" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getDbInstance() + "#}");			
			scriptFormation.append("{" + "DB_NAME" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getDbName() + "#}");		
			scriptFormation.append("{" + "SERVER_IP" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getServerIP() + "#}");			
			scriptFormation.append("{" + "SERVER_HOSTNAME" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getServerHostName() + "#}");			
			scriptFormation.append("{" + "SERVER_USER" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getServerUser() + "#}");			
			scriptFormation.append("{" + "SERVER_PWD" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getServerPwd() + "#}");			
			scriptFormation.append("{" + "SERVER_PORT" + ":#CONSTANT$@!"+ visionDynamicHashVariablesVb.getServerPort() + "#}");	
			String jdbcUrl = getVisionDynamicHashVariablesWb().createDbUrl(visionDynamicHashVariablesVb);
			scriptFormation.append("{" + "DB_URL" + ":#CONSTANT$@!"+ jdbcUrl + "#}");	
			scriptedValue = String.valueOf(scriptFormation);
			modelAndView.addObject("scriptedValue", scriptedValue);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
}
