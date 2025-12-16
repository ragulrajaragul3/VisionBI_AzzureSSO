package com.vision.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.CommonDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.MenuVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.VisionUsersVb;
import com.vision.wb.WidgetWb;

public class WelcomeController extends MultiActionController{
	
	private WidgetWb widgetWb;
	
	private CommonDao commonDao;
	
	
	public CommonDao getCommonDao() {
		return commonDao;
	}

	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}

	public WidgetWb getWidgetWb() {
		return widgetWb;
	}

	public void setWidgetWb(WidgetWb widgetWb) {
		this.widgetWb = widgetWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response, CommonVb commonVb)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			if(commonVb == null || commonVb.getLocale() == null ){
				commonVb = new CommonVb();
				commonVb.setLocale("en_US");
				request.getSession().setAttribute("locale", "en_US");
				SessionContextHolder.getContext().setLocale("en_US");
			}else{
				request.getSession().setAttribute("locale", commonVb.getLocale());
				SessionContextHolder.getContext().setLocale(commonVb.getLocale());
			}
			session.setAttribute("SessionTime", getCommonDao().findVisionVariableValue("SESSION_TIMEOUT"));
			request.getSession().removeAttribute("QueryPopupResult");
			request.getSession().removeAttribute("selectedMenuGroup");
			request.getSession().removeAttribute("selectedChildMenu");
			request.getSession().removeAttribute("selectedScreenName");
			request.getSession().removeAttribute("userPrefWidgets");
			request.getSession().removeAttribute("userPrefWidgetsData");
			request.getSession().removeAttribute("pageLoadValues");
			request.setCharacterEncoding("UTF-8");
			modelAndView = new ModelAndView("welcome");
			
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	public ModelAndView loadWidgetData(HttpServletRequest request,HttpServletResponse response, CommonVb commonVb)  {
		ModelAndView modelAndView = null;
		List<ReportStgVb> arrayList = new ArrayList<ReportStgVb>(0);
		List<ReportStgVb> userWidgets = new ArrayList<ReportStgVb>(0);
		String OUC="zzzz";
		try{
			
			HttpSession session = request.getSession();
			VisionUsersVb context = (VisionUsersVb) session.getAttribute("userDetails");
			if(context != null && "Y".equalsIgnoreCase(context.getEnableWidgets())){
				arrayList = getWidgetWb().getAllWidgets();
				userWidgets = getWidgetWb().getUserWidgets();
			}
			if(context != null && "Y".equalsIgnoreCase(context.getUpdateRestriction())){
				OUC = context.getOucAttribute();
			}
			session.setAttribute("pageLoadValues", arrayList);
			session.setAttribute("userPrefWidgets", userWidgets);
			
			String defaultCCountryLeBook = (String)session.getAttribute("DEFAULT_CTRY_LEBOOK");
			String defaultlegalVehicle = (String)session.getAttribute("DEFAULT_LEGAL_VECHICLE");
			if(ValidationUtil.isValid(defaultCCountryLeBook)){
				session.setAttribute("dateFmtM_YYYYMM", getCommonDao().getyearMonthForTop10Deals(defaultCCountryLeBook));
				session.setAttribute("dateFmtM_MONYYYY", getCommonDao().getVisionCurrentYearMonth());
				session.setAttribute("dateFmtD_DDMONYYYY", getCommonDao().getVisionBusinessDate(defaultCCountryLeBook));
				session.setAttribute("dateFmtD_MONYYYY", getCommonDao().getVisionBusinessDayForExpAnalysis(defaultCCountryLeBook));
			}
			if(userWidgets != null && !userWidgets.isEmpty()){
				//Fetch Data for the Widgets
				Map<String, Object> result = new HashMap<String, Object>();
				Map<String,Object> widgetDataList = getWidgetWb().getWidgetData(userWidgets,defaultlegalVehicle+"-"+defaultCCountryLeBook+"-"+OUC, request);
				for(ReportStgVb reportStgVb:userWidgets){
					if("G".equalsIgnoreCase(reportStgVb.getDataColumn12()) || "L".equalsIgnoreCase(reportStgVb.getDataColumn12())){
						if(!"NONE".equalsIgnoreCase(reportStgVb.getDataColumn3())){
							HttpServletResponseWrapper responseWrapper = getResponseWraper(response);
							request.setAttribute("pageLoadValues", widgetDataList.get(reportStgVb.getDataColumn1()));
						    request.getRequestDispatcher("Widget"+reportStgVb.getDataColumn14()+".jsp").include(request, responseWrapper);
						    String content = responseWrapper.toString();
						    result.put(reportStgVb.getDataColumn1(), content.trim());
						}else if("G".equalsIgnoreCase(reportStgVb.getDataColumn12())){
							HttpServletResponseWrapper responseWrapper = getResponseWraper(response);
							ExceptionCode exceptionCode = (ExceptionCode) widgetDataList.get(reportStgVb.getDataColumn1());
							request.setAttribute("VcGridReportDisplay", widgetDataList.get(reportStgVb.getDataColumn1()));
							if("SpanningOutPut".equalsIgnoreCase(exceptionCode.getActionType()))
									request.getRequestDispatcher("WidgetVcGridWithSpan.jsp").include(request, responseWrapper);
							else
								request.getRequestDispatcher("WidgetVcGridWithOutSpan.jsp").include(request, responseWrapper);
						    String content = responseWrapper.toString();
						    result.put(reportStgVb.getDataColumn1(), content.trim());
						}else{
							HttpServletResponseWrapper responseWrapper = getResponseWraper(response);
							request.setAttribute("VcListReportDisplay", widgetDataList.get(reportStgVb.getDataColumn1()));
						    request.getRequestDispatcher("WidgetVcList.jsp").include(request, responseWrapper);
						    String content = responseWrapper.toString();
						    result.put(reportStgVb.getDataColumn1(), content.trim());
						}
					}else{
						result.put(reportStgVb.getDataColumn1(), widgetDataList.get(reportStgVb.getDataColumn1()));
					}
				}
			     session.setAttribute("userPrefWidgetsData", result);
			}
			modelAndView = new ModelAndView("welcome");
			return modelAndView;

		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private HttpServletResponseWrapper getResponseWraper(HttpServletResponse response){
		HttpServletResponseWrapper responseWrapper = new HttpServletResponseWrapper(response) {
			private final StringWriter sw = new StringWriter();
			@Override
			public PrintWriter getWriter() throws IOException {
				return new PrintWriter(sw);
			}
			@Override
			public String toString() {
				return sw.toString();
			}
		};
	    return responseWrapper;
	}
	public void insertScreenClickAudit(HttpServletRequest request,HttpServletResponse response){
		try{
			MenuVb vObject = new MenuVb();
			ServletRequestDataBinder binder = createBinder(request, vObject);
			binder.bind(request);
			int count = getCommonDao().doScreenClickAudit(vObject,request);
			if(count>0){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(Constants.SUCCESSFUL_OPERATION);
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
}