package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.TemplateNameGBMDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.CompareResultsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TemplateNameGBMVb;
import com.vision.vb.TemplateNameVb;
import com.vision.vb.TenorBucketsVb;
import com.vision.wb.TemplateNameGBMWb;

public class TemplateNameGBMController extends MultiActionController {
	
	private TemplateNameGBMWb templateNameGBMWb;
	private TemplateNameGBMDao templateNameGBMDao; 
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().insertRecord(templateNameGBMVb);
			exceptionCode.setActionType("Add");
			if(exceptionCode.getErrorCode() == 1){
				List collTemp = getTemplateNameGBMDao().getStakeHolderData(templateNameGBMVb.getProgram());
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
		try{
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().modifyRecord(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("txtProgramPop") != null)
				templateNameGBMVb.setProgram(request.getParameter("txtProgramPop"));
			if(request.getParameter("lstExecutionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("lstExecutionSequence"));
			ExceptionCode exceptionCode = getTemplateNameGBMWb().deleteRecord(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().reject(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().approve(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<TemplateNameGBMVb> queryList = getTemplateNameGBMWb().getQueryPopupResults(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().getQueryResults(templateNameGBMVb);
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
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTemplateNameGBMWb().reviewRecord(templateNameGBMVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNamesPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().bulkReject(genrateLiist(request, templateNameGBMVb), templateNameGBMVb);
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
		try{
			modelAndView = new ModelAndView("TemplateNamesPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().bulkApprove(genrateLiist(request, templateNameGBMVb), templateNameGBMVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			ArrayList arrayList = getTemplateNameGBMWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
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
			ExceptionCode exceptionCode = getTemplateNameGBMWb().getTemplateNamesPopUp(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			HttpSession session = request.getSession();
			session.removeAttribute("pageLoadValuesForProgram");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			templateNameGBMVb.setCountry("GH");
			templateNameGBMVb.setLeBook("01");
			if(request.getParameter("txtProgram") != null)
				templateNameGBMVb.setProgram(request.getParameter("txtProgram"));
			int programCount = getTemplateNameGBMDao().checkProgramExistance(templateNameGBMVb.getProgram());
			if(programCount == 0){
				templateNameGBMVb.setProgramCheck(false);
			}
			templateNameGBMVb.setExecutionSequence(getTemplateNameGBMDao().getMinExecutionSequence(templateNameGBMVb));
			ExceptionCode exceptionCode = getTemplateNameGBMWb().getTemplateNamesProgram(templateNameGBMVb);
			ArrayList arrayList = getTemplateNameGBMWb().getPageLoadValuesForProgram(templateNameGBMVb);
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
	public ModelAndView programScreenESChangePop(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			HttpSession session = request.getSession();
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(request.getParameter("txtProgramPop") != null)
				templateNameGBMVb.setProgram(request.getParameter("txtProgramPop"));
			if(request.getParameter("txtLeBook") != null)
				templateNameGBMVb.setLeBook(request.getParameter("txtLeBook"));
			if(request.getParameter("txtCountry") != null)
				templateNameGBMVb.setCountry(request.getParameter("txtCountry"));
			if(request.getParameter("lstExecutionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("lstExecutionSequence"));
			if(request.getParameter("lstExecutionSequence") != null)
				templateNameGBMVb.setExecutionSequence(request.getParameter("lstExecutionSequence"));
				//String country = getTemplateNameGBMWb().getTemplateNameGBMDao().getCountry(templateNameGBMVb.getLeBook());
				//templateNameGBMVb.setCountry(country);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().getTemplateNamesProgram(templateNameGBMVb);
			/*ArrayList arrayList1 = getTemplateNameGBMWb().getExecutionSequence(templateNameGBMVb);*/
			ArrayList arrayList = getTemplateNameGBMWb().getPageLoadValuesForProgram(templateNameGBMVb);
			session.setAttribute("pageLoadValuesForProgram", arrayList);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			exceptionCode.setActionType("Clear");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("pageLoadValuesForProgram", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView addNewVersion(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().getTemplateNameGBMDao().insertRecordIntoAD(templateNameGBMVb,"");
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
			modelAndView = new ModelAndView("TemplateNamesGBMReviewPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<TemplateNameGBMVb> reviewList = getTemplateNameGBMWb().getTemplateNameGBMDao().getReviewPopupResults(templateNameGBMVb);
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
			modelAndView = new ModelAndView("TemplateNamesProgramPopUp");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameGBMWb().modifyRecordAD(templateNameGBMVb);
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
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("CompareReviewPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(ValidationUtil.isValid(request.getParameter("verNo1")))
				ver1 = request.getParameter("verNo1");
			if(ValidationUtil.isValid(request.getParameter("verNo2"))){
				ver2 = request.getParameter("verNo2");
				templateNameGBMVb.setCurrentVersion(Integer.parseInt(ver2));
			}else{
				templateNameGBMVb.setCurrentVersion(9999);
			}	
			templateNameGBMVb.setVersionNo(Integer.parseInt(ver1));
			List<CompareResultsVb> compareList = getTemplateNameGBMWb().compareRecord(templateNameGBMVb,ver1,ver2);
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
			modelAndView = new ModelAndView("CompareExeSeqPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<CompareResultsVb> compareList = getTemplateNameGBMWb().compareExeSeq(templateNameGBMVb);
			exceptionCode.setResponse(compareList);
			exceptionCode.setOtherInfo(templateNameGBMVb);
			modelAndView.addObject("arryExeSeqList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView compareDML(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		int DML = 0;
		try{
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("CompareDMLPop");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			if(ValidationUtil.isValid(request.getParameter("DML")))
				DML = Integer.parseInt(request.getParameter("DML"));
			List<CompareResultsVb> compareDMLList = getTemplateNameGBMWb().compareDML(templateNameGBMVb,DML);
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
			modelAndView = new ModelAndView("CommentsReviewPop1");
			TemplateNameGBMVb templateNameGBMVb=new TemplateNameGBMVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameGBMVb);
			binder.bind(request);
			List<TemplateNameGBMVb> reviewList = getTemplateNameGBMWb().getTemplateNameGBMDao().getCommentsReviewPopupResults(templateNameGBMVb);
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
}