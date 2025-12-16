package com.vision.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.TemplateNameDao;
import com.vision.exception.ExceptionCode;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TemplateNameVb;
import com.vision.wb.MagnifierWb;
//import com.vision.wb.TableColumnsWb;
import com.vision.wb.TemplateNameWb;
public class TemplateNameController extends MultiActionController {

	private TemplateNameWb templateNameWb;
	private TemplateNameDao templateNameDao;
//	private TableColumnsWb tableColumnsWb;
	private MagnifierWb magnifierWb;
	
	public TemplateNameWb getTemplateNameWb() {
		return templateNameWb;
	}
	public void setTemplateNameWb(TemplateNameWb templateNameWb) {
		this.templateNameWb = templateNameWb;
	}
	public TemplateNameDao getTemplateNameDao() {
		return templateNameDao;
	}
	public void setTemplateNameDao(TemplateNameDao templateNameDao) {
		this.templateNameDao = templateNameDao;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
		    Date date = new Date();
		    String currentDate = dateFormat.format(date);
		    if (request.getParameter("txtEffectiveDate") == null){
				templateNameVb.setEffectiveDate(currentDate);
			}
		    templateNameVb.setCurrVersionNo("1");
			ExceptionCode exceptionCode = getTemplateNameWb().insertRecord(templateNameVb);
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().modifyRecord(templateNameVb);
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().deleteRecord(templateNameVb);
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().reject(templateNameVb);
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().approve(templateNameVb);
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
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			List<TemplateNameVb> queryList = getTemplateNameWb().getQueryPopupResults(templateNameVb);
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().getQueryResults(templateNameVb);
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
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTemplateNameWb().reviewRecord(templateNameVb);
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
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().bulkReject(genrateList(request), templateNameVb);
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
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTemplateNameWb().bulkApprove(genrateList(request), templateNameVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<TemplateNameVb> genrateList(HttpServletRequest request){
		List<TemplateNameVb> list = new ArrayList<TemplateNameVb>();
		TemplateNameVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new TemplateNameVb();
			if(request.getParameter("txtTemplateName"+i) != null)
				vObject.setTemplateName(request.getParameter("txtTemplateName"+i));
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
			modelAndView = new ModelAndView("TemplateNames");
			ArrayList arrayList = getTemplateNameWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TemplateNames");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			modelAndView = new ModelAndView("TemplateNames");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public List<TemplateNameVb> genrateListForPopup(HttpServletRequest request, TemplateNameVb templateNameVb){
		List<TemplateNameVb> list = new ArrayList<TemplateNameVb>();
		TemplateNameVb vObject;
		//int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i <= recordCount-1; i++){
			vObject = new TemplateNameVb();
			vObject.setTemplateName(templateNameVb.getTemplateName());
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}			
			if(request.getParameter("columnName"+i) != null)
				vObject.setColumnName(request.getParameter("columnName"+i));
			if(request.getParameter("columnDescription"+i) != null)
				vObject.setColumnDescription(request.getParameter("columnDescription"+i));
			if(request.getParameter("columnId"+i) != null)
				vObject.setColumnId(request.getParameter("columnId"+i));
			if(request.getParameter("dataType"+i) != null)
				vObject.setDataType(request.getParameter("dataType"+i));
			if(request.getParameter("charUsed"+i) != null)
				vObject.setCharUsed(request.getParameter("charUsed"+i));
			if(request.getParameter("dataLength"+i) != null)
				vObject.setDataLength(request.getParameter("dataLength"+i));
			if(request.getParameter("dataScaling"+i) != null)
				vObject.setDataScaling(request.getParameter("dataScaling"+i));
			if(request.getParameter("txtGuideLines"+i) != null)
				vObject.setGuidelines(request.getParameter("txtGuideLines"+i));
			if(request.getParameter("dataIndex"+i) != null)
				vObject.setDataIndex(request.getParameter("dataIndex"+i));
			if(request.getParameter("mandatoryFlag"+i) != null)
				vObject.setMandatoryFlag(Integer.parseInt(request.getParameter("mandatoryFlag"+i)));
			if(request.getParameter("defaultValues"+i) != null)
				vObject.setDefaultValues(request.getParameter("defaultValues"+i));
			if(request.getParameter("dataSample"+i) != null)
				vObject.setDataSample(request.getParameter("dataSample"+i));
			if(request.getParameter("effectiveDate"+i) != null)
				vObject.setEffectiveDate(request.getParameter("effectiveDate"+i));
			if(request.getParameter("lstTemplateDesignStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTemplateDesignStatus"+i)))
					vObject.setTemplateDesignStatus(Integer.parseInt(request.getParameter("lstTemplateDesignStatus"+i)));
			
			if(request.getParameter("htxtInternalStaus"+i) != null)
				vObject.setInternalStatus(Integer.parseInt(request.getParameter("htxtInternalStaus"+i)));
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			list.add(vObject);
		}
		return list;
	}
	/*public TableColumnsWb getTableColumnsWb() {
		return tableColumnsWb;
	}
	public void setTableColumnsWb(TableColumnsWb tableColumnsWb) {
		this.tableColumnsWb = tableColumnsWb;
	}*/
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}	
}