package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.WidgetConfigurationVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.VisionUsersVb;
import com.vision.vb.WidgetConfigurationVb;
import com.vision.wb.WidgetConfigurationWb;

public class WidgetConfigurationController extends MultiActionController{
	public WidgetConfigurationWb widgetConfigurationWb;
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<ReportStgVb> arrayList = new ArrayList<ReportStgVb>(0);
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("WidgetConfiguration");
			VisionUsersVb context = (VisionUsersVb) session.getAttribute("userDetails");
			if(context != null && "Y".equalsIgnoreCase(context.getEnableWidgets())){
				arrayList = getWidgetConfigurationWb().getAllWidgets();
			}			
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e){
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetConfiguration");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("WidgetConfigurationPop1");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
			List<WidgetConfigurationVb> queryList = getWidgetConfigurationWb().getQueryPopupResults(widgetConfigurationVb);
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
			modelAndView = new ModelAndView("WidgetConfiguration");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getWidgetConfigurationWb().getQueryResults(widgetConfigurationVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			WidgetConfigurationVb dObj = (WidgetConfigurationVb)exceptionCode.getOtherInfo();
			generateWidgetsData((ArrayList)exceptionCode.getResponse(), dObj);
			exceptionCode.setOtherInfo(dObj);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public void generateWidgetsData(ArrayList<WidgetConfigurationVb> widgetsList, WidgetConfigurationVb dObj){
		String widgets1Data = "";
		String widgets2Data = "";
		String widgets3Data = "";
		String widgets4Data = "";
		String widgets5Data = "";
		for(WidgetConfigurationVb vObject : widgetsList){
			if(vObject.getSequenceNo() == 1){
				widgets1Data = vObject.getReportId()+","+widgets1Data;
			}else if(vObject.getSequenceNo() == 2){
				widgets2Data = vObject.getReportId()+","+widgets2Data;
			}else if(vObject.getSequenceNo() == 3){
				widgets3Data = vObject.getReportId()+","+widgets3Data;
			}else if(vObject.getSequenceNo() == 4){
				widgets4Data = vObject.getReportId()+","+widgets4Data;
			}else{
				widgets5Data = vObject.getReportId()+","+widgets5Data;
			}
		}
		if(ValidationUtil.isValid(widgets1Data)){
			dObj.setPanel1Widgets(widgets1Data.substring(0, widgets1Data.length()-1));
		}else{
			dObj.setPanel1Widgets("");
		}
		if(ValidationUtil.isValid(widgets2Data))
			dObj.setPanel2Widgets(widgets2Data.substring(0, widgets2Data.length()-1));
		else
			dObj.setPanel2Widgets("");
		if(ValidationUtil.isValid(widgets3Data))
			dObj.setPanel3Widgets(widgets3Data.substring(0, widgets3Data.length()-1));
		else
			dObj.setPanel3Widgets("");
		if(ValidationUtil.isValid(widgets4Data))
			dObj.setPanel4Widgets(widgets4Data.substring(0, widgets4Data.length()-1));
		else
			dObj.setPanel4Widgets("");
		if(ValidationUtil.isValid(widgets5Data))
			dObj.setPanel5Widgets(widgets5Data.substring(0, widgets5Data.length()-1));
		else
			dObj.setPanel5Widgets("");
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode1 = new ExceptionCode();
		ArrayList<WidgetConfigurationVb> widgetsList = new ArrayList<WidgetConfigurationVb>();
		try{
			modelAndView = new ModelAndView("WidgetConfiguration");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
			exceptionCode1.setOtherInfo(widgetConfigurationVb);
			widgetsList = (ArrayList<WidgetConfigurationVb>) genrateLiist(request, widgetConfigurationVb);
			ExceptionCode exceptionCode = getWidgetConfigurationWb().insertRecord(exceptionCode1, widgetsList);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode1 = new ExceptionCode();
		ArrayList<WidgetConfigurationVb> widgetsList = new ArrayList<WidgetConfigurationVb>();
		try{
			modelAndView = new ModelAndView("WidgetConfiguration");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
			exceptionCode1.setOtherInfo(widgetConfigurationVb);
			widgetsList = (ArrayList<WidgetConfigurationVb>) genrateLiist(request, widgetConfigurationVb);
			ExceptionCode exceptionCode = getWidgetConfigurationWb().modifyRecord(exceptionCode1, widgetsList);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode1 = new ExceptionCode();
		ArrayList<WidgetConfigurationVb> widgetsList = new ArrayList<WidgetConfigurationVb>();
		try{
			modelAndView = new ModelAndView("WidgetConfiguration");
			WidgetConfigurationVb widgetConfigurationVb=new WidgetConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, widgetConfigurationVb);
			binder.bind(request);
			exceptionCode1.setOtherInfo(widgetConfigurationVb);
			widgetsList = (ArrayList<WidgetConfigurationVb>) genrateLiist(request, widgetConfigurationVb);
			ExceptionCode exceptionCode = getWidgetConfigurationWb().deleteRecord(exceptionCode1, widgetsList);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<WidgetConfigurationVb> genrateLiist(HttpServletRequest request, WidgetConfigurationVb vObjMain){
		List<WidgetConfigurationVb> list = new ArrayList<WidgetConfigurationVb>();
		WidgetConfigurationVb vObject;
		String widgetBox1 = "";
		int index = 1;
		if(request.getParameter("panel1Widgets") != null)
			widgetBox1 = request.getParameter("panel1Widgets").trim();
		if(ValidationUtil.isValid(widgetBox1)){
			for (String retval: widgetBox1.split(",")){
				vObject = new WidgetConfigurationVb();
				vObject.setVisionId(vObjMain.getVisionId());
				vObject.setSequenceNo(1);
				vObject.setSubSequenceNo(index);
				vObject.setReportId(retval);
				vObject.setRecordIndicator(0);
				vObject.setUserPrefReportStatus(0);
				vObject.setChecked(true);
				list.add(vObject);
		        index++;
		    }
		}
		index = 1;
		if(request.getParameter("panel2Widgets") != null)
			widgetBox1 = request.getParameter("panel2Widgets").trim();
		if(ValidationUtil.isValid(widgetBox1)){
			for (String retval: widgetBox1.split(",")){
				vObject = new WidgetConfigurationVb();
				vObject.setVisionId(vObjMain.getVisionId());
				vObject.setSequenceNo(2);
				vObject.setSubSequenceNo(index);
				vObject.setReportId(retval);
				vObject.setRecordIndicator(0);
				vObject.setUserPrefReportStatus(0);
				vObject.setChecked(true);
				list.add(vObject);
		        index++;
		    }
		}
		index = 1;
		if(request.getParameter("panel3Widgets") != null)
			widgetBox1 = request.getParameter("panel3Widgets").trim();
		if(ValidationUtil.isValid(widgetBox1)){
			for (String retval: widgetBox1.split(",")){
				vObject = new WidgetConfigurationVb();
				vObject.setVisionId(vObjMain.getVisionId());
				vObject.setSequenceNo(3);
				vObject.setSubSequenceNo(index);
				vObject.setReportId(retval);
				vObject.setRecordIndicator(0);
				vObject.setUserPrefReportStatus(0);
				vObject.setChecked(true);
				list.add(vObject);
		        index++;
		    }
		}
		index = 1;
		if(request.getParameter("panel4Widgets") != null)
			widgetBox1 = request.getParameter("panel4Widgets").trim();
		if(ValidationUtil.isValid(widgetBox1)){
			for (String retval: widgetBox1.split(",")){
				vObject = new WidgetConfigurationVb();
				vObject.setVisionId(vObjMain.getVisionId());
				vObject.setSequenceNo(4);
				vObject.setSubSequenceNo(index);
				vObject.setReportId(retval);
				vObject.setRecordIndicator(0);
				vObject.setUserPrefReportStatus(0);
				vObject.setChecked(true);
				list.add(vObject);
		        index++;
		    }
		}
		index = 1;
		if(request.getParameter("panel5Widgets") != null)
			widgetBox1 = request.getParameter("panel5Widgets").trim();
		if(ValidationUtil.isValid(widgetBox1)){
			for (String retval: widgetBox1.split(",")){
				vObject = new WidgetConfigurationVb();
				vObject.setVisionId(vObjMain.getVisionId());
				vObject.setSequenceNo(5);
				vObject.setSubSequenceNo(index);
				vObject.setReportId(retval);
				vObject.setRecordIndicator(0);
				vObject.setUserPrefReportStatus(0);
				vObject.setChecked(true);
				list.add(vObject);
		        index++;
		    }
		}
		return list;
	}
	public WidgetConfigurationWb getWidgetConfigurationWb() {
		return widgetConfigurationWb;
	}

	public void setWidgetConfigurationWb(WidgetConfigurationWb widgetConfigurationWb) {
		this.widgetConfigurationWb = widgetConfigurationWb;
	}
}