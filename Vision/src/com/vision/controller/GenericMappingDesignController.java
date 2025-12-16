package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.GenericMappingDesignDao;
import com.vision.dao.TemplateNameGBMDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.CompareResultsVb;
import com.vision.vb.TemplateNameGBMVb;
import com.vision.wb.GenericMappingDesignWb;
import com.vision.wb.TemplateNameGBMWb;

public class GenericMappingDesignController extends MultiActionController {
	
	private TemplateNameGBMWb templateNameGBMWb;
	private TemplateNameGBMDao templateNameGBMDao; 
	private GenericMappingDesignWb genericMappingDesignWb;
	private GenericMappingDesignDao genericMappingDesignDao;
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("txtExecutionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("txtExecutionSequence"));
			if(request.getParameter("executionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("executionSequence"));
			
			if(request.getParameter("mainQuery").equalsIgnoreCase(""))
				templateNameGBMVb.setMainQuery("NULL");
			
			if(request.getParameter("dml").equalsIgnoreCase("1"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag1(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag1(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus1(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml1(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("2"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag2(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag2(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus2(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml2(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("3"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag3(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag3(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus3(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml3(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("4"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag4(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag4(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus4(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml4(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("5"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag5(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag5(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus5(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml5(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("6"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag6(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag6(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus6(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml6(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("7"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag7(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag7(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus7(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml7(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("8"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag8(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag8(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus8(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml8(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("9"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag9(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag9(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus9(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml9(request.getParameter("dmlNew"));
			}
			if(request.getParameter("dml").equalsIgnoreCase("10"))
			{
				if(request.getParameter("fatalFlag") != null)
					templateNameGBMVb.setFatalFlag10(request.getParameter("fatalFlag"));
				if(request.getParameter("logTextFlag") != null)
					templateNameGBMVb.setLogTextFlag10(request.getParameter("logTextFlag"));
				if(request.getParameter("dmlStatus") != null)
					templateNameGBMVb.setDmlStatus10(request.getParameter("dmlStatus"));
				if(request.getParameter("dmlNew") != null)
					templateNameGBMVb.setDml10(request.getParameter("dmlNew"));
			}
			ExceptionCode exceptionCode = getGenericMappingDesignWb().insertRecord(templateNameGBMVb);
			exceptionCode.setActionType("Add");
			if(exceptionCode.getErrorCode() == 1){
				List collTemp = getGenericMappingDesignDao().getStakeHolderData(templateNameGBMVb.getProgram());
				exceptionCode.setRequest(collTemp);
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String executionSequence ="";
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			templateNameGBMVb.setVerificationRequired(false);
			if(request.getParameter("txtExecutionSequence") != null)
				executionSequence=request.getParameter("txtExecutionSequence");
					templateNameGBMVb.setExecutionSequence(request.getParameter("txtExecutionSequence"));
					System.out.println("txtExecutionSequence:"+executionSequence);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().modifyRecord(templateNameGBMVb);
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
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("ProgramPop") != null)
				templateNameGBMVb.setProgram(request.getParameter("ProgramPop"));
			if(request.getParameter("txtExecutionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("txtExecutionSequence"));
			templateNameGBMVb.setVerificationRequired(false);
			templateNameGBMVb.setStaticDelete(false);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().deleteRecord(templateNameGBMVb);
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
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().reject(templateNameGBMVb);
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
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().approve(templateNameGBMVb);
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
			modelAndView = new ModelAndView("GenericMappingDesignPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("popcurrentPage")!=null)
				templateNameGBMVb.setCurrentPage(Integer.parseInt(request.getParameter("popcurrentPage")));
			
			if(request.getParameter("popinternalStatus")!=null)
				templateNameGBMVb.setInternalStatus(Integer.parseInt(request.getParameter("popinternalStatus")));
			
			if(request.getParameter("poptotalRows")!=null)
				templateNameGBMVb.setTotalRows(Integer.parseInt(request.getParameter("poptotalRows")));
			List<TemplateNameGBMVb> queryList = getGenericMappingDesignWb().getQueryPopupResults(templateNameGBMVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		String program="";
		String country="";
		String leBook="";
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			HttpSession session = request.getSession();
			session.removeAttribute("pageLoadValuesForProgram");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("program") != null)
				program=request.getParameter("program");
				templateNameGBMVb.setProgram(request.getParameter("program"));
				System.out.println("program:"+program);
			if(request.getParameter("country") != null)
					country=request.getParameter("country");
					templateNameGBMVb.setCountry(request.getParameter("country"));
					System.out.println("country:"+country);
			if(request.getParameter("leBook") != null)
				leBook=request.getParameter("leBook");
					templateNameGBMVb.setLeBook(request.getParameter("leBook"));
					System.out.println("leBook:"+leBook);
			int programCount = getGenericMappingDesignDao().checkProgramExistance(program);
			if(programCount == 0){
				templateNameGBMVb.setProgramCheck(false);
			}
			templateNameGBMVb.setExecutionSequence(getGenericMappingDesignDao().getMinExecutionSequence(templateNameGBMVb));	
			ExceptionCode exceptionCode = getGenericMappingDesignWb().getTemplateNamesProgram(templateNameGBMVb);
			/*ArrayList arrayList = getGenericMappingDesignWb().getPageLoadValuesForProgram(templateNameGBMVb);
			session.setAttribute("pageLoadValuesForProgram", arrayList);*/
			
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
//			arrListLocal.add(query);
			exceptionCode.setActionType(query);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("pageLoadValuesForProgram", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	/*public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getGenericMappingDesignWb().reviewRecord(templateNameGBMVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}*/	
	/*public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNamesPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().bulkReject(genrateLiist(request, templateNameGBMVb), templateNameGBMVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}*/
	/*public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNamesPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().bulkApprove(genrateLiist(request, templateNameGBMVb), templateNameGBMVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}*/
	public List<TemplateNameGBMVb> genrateLiist(HttpServletRequest request, TemplateNameGBMVb templateNameGBMVb){
		List<TemplateNameGBMVb> list = new ArrayList<TemplateNameGBMVb>();
		TemplateNameGBMVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("maxRecords"));
		for(int i = 0; i<=recordCount; i++){
			vObject = new TemplateNameGBMVb();
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("versionNo"+i) != null)
				vObject.setVersionNo(Integer.parseInt(request.getParameter("txtVersionNo"+i)));
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("GenericMappingDesign");
			ArrayList arrayList = getGenericMappingDesignWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			modelAndView = new ModelAndView("GenericMappingDesign");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public ModelAndView templateNameScreenPop(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("TemplateNameScreenPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("txtTemplateName") != null)
				templateNameGBMVb.setTemplateName(request.getParameter("txtTemplateName"));
			ExceptionCode exceptionCode = getGenericMappingDesignWb().getTemplateNamesPopUp(templateNameGBMVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("queryTemplateScreenPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView programScreenPop(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			HttpSession session = request.getSession();
			session.removeAttribute("pageLoadValuesForProgram");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("txtProgram") != null)
				templateNameGBMVb.setProgram(request.getParameter("txtProgram"));
			int programCount = getGenericMappingDesignDao().checkProgramExistance(templateNameGBMVb.getProgram());
			if(programCount == 0){
				templateNameGBMVb.setProgramCheck(false);
			}
			templateNameGBMVb.setExecutionSequence(getGenericMappingDesignDao().getMinExecutionSequence(templateNameGBMVb));
			ExceptionCode exceptionCode = getGenericMappingDesignWb().getTemplateNamesProgram(templateNameGBMVb);
			ArrayList arrayList = getGenericMappingDesignWb().getPageLoadValuesForProgram(templateNameGBMVb);
			session.setAttribute("pageLoadValuesForProgram", arrayList);
			
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			exceptionCode.setActionType("Query");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("pageLoadValuesForProgram", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView programScreenESChangePopNew(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		String program="";
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			HttpSession session = request.getSession();
			session.removeAttribute("pageLoadValuesForProgram");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("program") != null)
				program=request.getParameter("program");
				templateNameGBMVb.setProgram(request.getParameter("program"));
				System.out.println("program:"+program);
			int programCount = getGenericMappingDesignDao().checkProgramExistance(program);
			if(programCount == 0){
				templateNameGBMVb.setProgramCheck(false);
			}
			ExceptionCode exceptionCode = getGenericMappingDesignWb().getTemplateNamesProgram(templateNameGBMVb);
			/*ArrayList arrayList = getGenericMappingDesignWb().getPageLoadValuesForProgram(templateNameGBMVb);
			session.setAttribute("pageLoadValuesForProgram", arrayList);*/
			
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
//			arrListLocal.add(query);
			exceptionCode.setActionType(query);
			modelAndView.addObject("ExceptionCode", exceptionCode);
//			modelAndView.addObject("pageLoadValuesForProgram", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView addNewVersion(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().getGenericMappingDesignDao().insertRecordIntoAD(templateNameGBMVb,"");
			exceptionCode.setActionType("AddVersion");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewPop(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("GenericMappingDesignReviewPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<TemplateNameGBMVb> reviewList = getGenericMappingDesignWb().getGenericMappingDesignDao().getReviewPopupResults(templateNameGBMVb);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			exceptionCode.setResponse(reviewList);
			modelAndView.addObject("reviewPopupList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reflectAsMain(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GenericMappingDesign");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGenericMappingDesignWb().modifyRecordAD(templateNameGBMVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView compareVersions(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String ver1 = null;
		String ver2 = null;
		String country="";
		String leBook="";
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("GenericMappingDesignCompareReviewPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("country") != null)
				country=request.getParameter("country");
			templateNameGBMVb.setCountry(country);
			if(request.getParameter("lebook") != null)
				leBook=request.getParameter("lebook");
			templateNameGBMVb.setLeBook(leBook);
			if(ValidationUtil.isValid(request.getParameter("verNo1")))
				ver1 = request.getParameter("verNo1");
			if(ValidationUtil.isValid(request.getParameter("verNo2"))){
				ver2 = request.getParameter("verNo2");
				templateNameGBMVb.setCurrentVersion(Integer.parseInt(ver2));
			}else{
				templateNameGBMVb.setCurrentVersion(9999);
			}	
			templateNameGBMVb.setVersionNo(Integer.parseInt(ver1));
			List<CompareResultsVb> compareList = getGenericMappingDesignWb().compareRecord(templateNameGBMVb,ver1,ver2);
			exceptionCode.setResponse(compareList);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			modelAndView.addObject("arryReviewList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView compareExecutionSequences(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			String leBook="";
			//modelAndView = new ModelAndView("GenericBuildMappingCompareExeSeqPop");
			modelAndView = new ModelAndView("GenericMappingDesignCompareExeSeqPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("lebook") != null)
				leBook=request.getParameter("lebook");
					templateNameGBMVb.setLeBook(request.getParameter("lebook"));
					System.out.println("lebook:"+leBook); 
			List<CompareResultsVb> compareList = getGenericMappingDesignWb().compareExeSeq(templateNameGBMVb);
			exceptionCode.setResponse(compareList);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			modelAndView.addObject("arryExeSeqList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView gmdCompareDML(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		int DML = 0;
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			//modelAndView = new ModelAndView("GenericBuildMappingCompareDMLPop");
			modelAndView = new ModelAndView("GenericMappingDesignCompareDMLPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			String executionSequence="";
			String leBook="";
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("lebook") != null)
				leBook=request.getParameter("lebook");
					templateNameGBMVb.setLeBook(request.getParameter("lebook"));
					System.out.println("lebook:"+leBook); 
			if(request.getParameter("executionSequence") != null)
				executionSequence=request.getParameter("executionSequence");
					templateNameGBMVb.setExecutionSequence(request.getParameter("executionSequence"));
					System.out.println("executionSequence:"+executionSequence); 
			if(ValidationUtil.isValid(request.getParameter("DML")))
				DML = Integer.parseInt(request.getParameter("DML"));
			List<CompareResultsVb> compareDMLList = getGenericMappingDesignWb().compareDML(templateNameGBMVb,DML);
			exceptionCode.setResponse(compareDMLList);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			modelAndView.addObject("arryDMLList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView commentReviewPop(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("GenericMappingDesignCommentsReviewPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			String program="";
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("program") != null)
				program=request.getParameter("program");
			System.out.println("program:"+program);
			templateNameGBMVb.setProgram(program);
			List<TemplateNameGBMVb> reviewList = getGenericMappingDesignWb().getGenericMappingDesignDao().getCommentsReviewPopupResults(templateNameGBMVb);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			exceptionCode.setResponse(reviewList);
			modelAndView.addObject("commentReviewPopupList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public TemplateNameGBMWb getTemplateNameGBMWb() {
		return templateNameGBMWb;
	}
	public void setTemplateNameGBMWb(TemplateNameGBMWb templateNameGBMWb) {
		this.templateNameGBMWb = templateNameGBMWb;
	}
	public TemplateNameGBMDao getTemplateNameGBMDao() {
		return templateNameGBMDao;
	}
	public void setTemplateNameGBMDao(TemplateNameGBMDao templateNameGBMDao) {
		this.templateNameGBMDao = templateNameGBMDao;
	}
	
	public GenericMappingDesignDao getGenericMappingDesignDao() {
		return genericMappingDesignDao;
	}
	public void setGenericMappingDesignDao(GenericMappingDesignDao genericMappingDesignDao) {
		this.genericMappingDesignDao = genericMappingDesignDao;
	}
	public GenericMappingDesignWb getGenericMappingDesignWb() {
		return genericMappingDesignWb;
	}
	public void setGenericMappingDesignWb(GenericMappingDesignWb genericMappingDesignWb) {
		this.genericMappingDesignWb = genericMappingDesignWb;
	}
}