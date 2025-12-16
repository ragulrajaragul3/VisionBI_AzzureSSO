package com.vision.controller;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.DataAcquisitionDynamicDao;
import com.vision.dao.ReportWriterDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.CreateCsv;
import com.vision.util.Crypto;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.CustomersDlyVb;
import com.vision.vb.DataAcquisitionDynamicVb;
import com.vision.vb.FileInfoVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VcReportGenerationVb;
import com.vision.vb.VisionUsersVb;
import com.vision.wb.DashboardWb;
import com.vision.wb.DataAcquisitionDynamicWb;
import com.vision.wb.ReportWriterWb;
import com.vision.wb.ScheduleReportWb;

public class ReportWriterController extends MultiActionController {
	private ReportWriterWb reportWriterWb;
	private DashboardWb dashboardWb;
	private ReportWriterDao reportWriterDao;
	private ScheduleReportWb scheduleReportWb;
	private DataAcquisitionDynamicWb dataAcquisitionDynamicWb;
	private DataAcquisitionDynamicDao dataAcquisitionDynamicDao;

	public DataAcquisitionDynamicWb getDataAcquisitionDynamicWb() {
		return dataAcquisitionDynamicWb;
	}

	public void setDataAcquisitionDynamicWb(DataAcquisitionDynamicWb dataAcquisitionDynamicWb) {
		this.dataAcquisitionDynamicWb = dataAcquisitionDynamicWb;
	}

	public DataAcquisitionDynamicDao getDataAcquisitionDynamicDao() {
		return dataAcquisitionDynamicDao;
	}

	public void setDataAcquisitionDynamicDao(DataAcquisitionDynamicDao dataAcquisitionDynamicDao) {
		this.dataAcquisitionDynamicDao = dataAcquisitionDynamicDao;
	}

	public ScheduleReportWb getScheduleReportWb() {
		return scheduleReportWb;
	}

	public void setScheduleReportWb(ScheduleReportWb scheduleReportWb) {
		this.scheduleReportWb = scheduleReportWb;
	}

	public DashboardWb getDashboardWb() {
		return dashboardWb;
	}

	public void setDashboardWb(DashboardWb dashboardWb) {
		this.dashboardWb = dashboardWb;
	}

	public ReportWriterWb getReportWriterWb() {
		return reportWriterWb;
	}

	public void setReportWriterWb(ReportWriterWb reportWriterWb) {
		this.reportWriterWb = reportWriterWb;
	}

	public ReportWriterDao getReportWriterDao() {
		return reportWriterDao;
	}

	public void setReportWriterDao(ReportWriterDao reportWriterDao) {
		this.reportWriterDao = reportWriterDao;
	}

	public ModelAndView redirect(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ReportWriter");
			ArrayList arrayList = getReportWriterWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);

			if (request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));

			if (request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));

			if (request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView createPrompts(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("ReportPrompts");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			exceptionCode = getReportWriterWb().getQueryForPrompts(reportsWriterVb);
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			exceptionCode.setErrorMsg(e.toString());
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			return modelAndView;
		}
	}

	public ModelAndView createSchedulePrompts(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ReportSchedulePrompts");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportWriterWb().getQueryForSchedulePrompts(reportsWriterVb);
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	private void invokeMethod(String methodName, Object object, String value) {
		Class[] paramString = new Class[1];
		paramString[0] = String.class;
		try {
			Method m = ScheduleReportVb.class.getMethod(methodName, paramString);
			m.setAccessible(true);
			m.invoke(object, value);
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
	}

	public void setPromptValue(List<PromptIdsVb> promptIdsList, ScheduleReportVb scheduleReportVb) {
		for (int i = 0; i < promptIdsList.size(); i++) {
			PromptIdsVb promptIdsVbTemp12 = promptIdsList.get(i);
			if ("TREE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				invokeMethod("setPromptValue" + (i + 1), scheduleReportVb, promptTreeVb.getField1());
				invokeMethod("setPromptValue" + (i + 1) + "Desc", scheduleReportVb, promptTreeVb.getField2());
			} else if ("COMBO".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				if (!"- Select -".equalsIgnoreCase(promptTreeVb.getField2())) {
					invokeMethod("setPromptValue" + (i + 1), scheduleReportVb, promptTreeVb.getField1());
					invokeMethod("setPromptValue" + (i + 1) + "Desc", scheduleReportVb, promptTreeVb.getField2());
				}
			} else if ("RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb fromPromptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				PromptTreeVb toPromptTreeVb = promptIdsVbTemp12.getSelectedValue2();

				invokeMethod("setPromptValue" + (i + 1), scheduleReportVb, fromPromptTreeVb.getField1());
				invokeMethod("setPromptValue" + (i + 1) + "Desc", scheduleReportVb, fromPromptTreeVb.getField2());

				invokeMethod("setPromptValue" + (i + 2), scheduleReportVb, toPromptTreeVb.getField1());
				invokeMethod("setPromptValue" + (i + 2) + "Desc", scheduleReportVb, toPromptTreeVb.getField2());

			} else if ("TEXT".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())
					|| "LABEL".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				invokeMethod("setPromptValue" + (i + 1), scheduleReportVb, promptTreeVb.getField1());
				invokeMethod("setPromptValue" + (i + 1) + "Desc", scheduleReportVb, promptTreeVb.getField2());
			}
		}
	}

	public ModelAndView getListReportData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ListReport");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if (!ValidationUtil.isValid(reportsWriterVb.getReportId())) {
				modelAndView.addObject("promptsReportPageLoadValues", "Error");
				return modelAndView;
			} else {
				modelAndView.addObject("promptsReportPageLoadValues", "");
			}
			List<PromptIdsVb> prompts = genrateLiist(request);
			ExceptionCode exceptionCode = getReportWriterWb().getListReportData(reportsWriterVb, prompts);
			if (!reportsWriterVb.isNewHeaderMethod()) {
				modelAndView = new ModelAndView("ListReportOld");
			}
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			modelAndView.addObject("prompts", prompts);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView getReportData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ReportsDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if (!ValidationUtil.isValid(reportsWriterVb.getReportId())) {
				modelAndView.addObject("promptsReportPageLoadValues", "Error");
				return modelAndView;
			} else {
				modelAndView.addObject("promptsReportPageLoadValues", "");
			}
			List<PromptIdsVb> prompts = genrateLiist(request);
			ExceptionCode exceptionCode = getReportWriterWb().getReportData(reportsWriterVb, prompts);
			if (!reportsWriterVb.isNewHeaderMethod()) {
				modelAndView = new ModelAndView("ReportsDisplayOld");
			}
			HttpSession session = request.getSession();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION)
				session.setAttribute("pageLoadValues", exceptionCode);
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			modelAndView.addObject("prompts", prompts);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public void createCBKReport(HttpServletRequest request, HttpServletResponse response) {
		ExceptionCode exceptionCode = null;
		File lfile = null;
		try {
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			if (reportsWriterVb.getReportId().contains("VITN")) {
				lfile = getReportWriterWb().createTemplateFile(reportsWriterVb);
				return;
			}
			exceptionCode = getReportWriterWb().createCBKReport(reportsWriterVb, prompts);
			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write("" + exceptionCode.getRequest());
			response.getWriter().flush();
			response.getWriter().close();
			response.setContentLength(exceptionCode.getErrorMsg().getBytes().length);
			return;
		} catch (RuntimeCustomException re) {
			response.setStatus(404);
			try {
				response.getWriter().write(re.getCode().getErrorMsg());
				response.setContentLength(re.getCode().getErrorMsg().getBytes().length);
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			return;
		}
	}
	// XBRL - Bank One
	/*
	 * public void createXBLRReport(HttpServletRequest
	 * request,HttpServletResponse response){ ExceptionCode exceptionCode =
	 * null; try{ ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
	 * ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
	 * binder.bind(request); List<PromptIdsVb> prompts = genrateLiist(request);
	 * exceptionCode = getReportWriterWb().createXBLRReport(reportsWriterVb,
	 * prompts); if(exceptionCode.getErrorCode()==1){
	 * response.setStatus(HttpServletResponse.SC_OK); }else{
	 * response.setStatus(404); }
	 * response.getWriter().write((String)exceptionCode.getRequest());
	 * response.getWriter().flush(); response.getWriter().close(); return;
	 * }catch(RuntimeCustomException re){ response.setStatus(404); try {
	 * response.getWriter().write((String)exceptionCode.getRequest());
	 * response.getWriter().flush(); response.getWriter().close(); } catch
	 * (IOException e) { e.printStackTrace(); } }catch (Exception e) { return; }
	 * }
	 */

	public void getXlsListExport(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ListReport");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			ExceptionCode exceptionCode = getReportWriterWb().listExportToXls(prompts, reportsWriterVb);
			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	public void getCsvListExport(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ListReport");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			if (request.getParameter("csvSeparator") != null)
				reportsWriterVb.setCsvSeparator(request.getParameter("csvSeparator"));

			ExceptionCode exceptionCode = getReportWriterWb().exportListDataToCSV(reportsWriterVb, prompts,
					SessionContextHolder.getContext().getVisionId());
			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.setHeader("FILENAME", reportsWriterVb.getTemplateName());
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	public void getXlsReportsDisplayExport(HttpServletRequest request, HttpServletResponse response) {
		ExceptionCode exceptionCode = null;
		try {
			ModelAndView modelAndView = new ModelAndView("ReportsDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			String scalingFactor = reportsWriterVb.getScalingFactor();
			reportsWriterVb = getReportWriterWb().getReportDetail(reportsWriterVb);
			List<PromptIdsVb> prompts = genrateLiist(request);
			reportsWriterVb.setScalingFactor(scalingFactor);
			exceptionCode = getReportWriterWb().getReportData(reportsWriterVb, prompts);
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCode.getRequest();
			List<ReportStgVb> reportsStg = (List<ReportStgVb>) exceptionCode.getResponse();
			ExceptionCode exceptionCodeTemp = getReportWriterWb().exportToXls(columnHeaders, reportsStg,
					reportsWriterVb, prompts, SessionContextHolder.getContext().getVisionId());
			if (exceptionCodeTemp.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (RuntimeCustomException re) {
			response.setStatus(404);
			try {
				response.getWriter().write((String) exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			return;
		}
	}

	public void getCsvReportsDisplayExport(HttpServletRequest request, HttpServletResponse response) {
		try {
			ModelAndView modelAndView = new ModelAndView("ReportsDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			ExceptionCode exceptionCodeRes = getReportWriterWb().getReportData(reportsWriterVb, prompts);
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCodeRes.getRequest();
			List<ReportStgVb> reportsStg = (List<ReportStgVb>) exceptionCodeRes.getResponse();
			CreateCsv createCSV = new CreateCsv();
			ExceptionCode exceptionCodeTemp = null;
			if (reportsWriterVb.isNewHeaderMethod())
				exceptionCodeTemp = createCSV.exportDataToCSV(columnHeaders, reportsStg, reportsWriterVb,
						SessionContextHolder.getContext().getVisionId());
			else
				exceptionCodeTemp = createCSV.exportDataToCSVOld(columnHeaders, reportsStg, reportsWriterVb,
						SessionContextHolder.getContext().getVisionId());
			if (exceptionCodeTemp.getErrorCode() == 1) {

				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	public void getPDFReportsDisplayExport(HttpServletRequest request, HttpServletResponse response) {
		try {
			ModelAndView modelAndView = new ModelAndView("ReportsDisplay");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			String scalingFactor = reportsWriterVb.getScalingFactor();
			reportsWriterVb = getReportWriterWb().getReportDetail(reportsWriterVb);
			List<PromptIdsVb> prompts = genrateLiist(request);
			reportsWriterVb.setScalingFactor(scalingFactor);
			ExceptionCode exceptionCodeRes = getReportWriterWb().getReportData(reportsWriterVb, prompts);
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCodeRes.getRequest();
			List<ReportStgVb> reportsStg = (List<ReportStgVb>) exceptionCodeRes.getResponse();

			// set Width and height for the PDF values form the Report Suite
			// Table
			getReportWriterDao().setPdfWidhtAndHeight(reportsWriterVb);
			ExceptionCode exceptionCodeTemp = getReportWriterWb().exportToPdf(columnHeaders, reportsStg,
					reportsWriterVb, prompts);
			if (exceptionCodeTemp.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	public ModelAndView getDashboardData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession(); 
			modelAndView = new ModelAndView("Dashboard");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			ExceptionCode exceptionCode = getDashboardWb().getReportData(reportsWriterVb, prompts,"reportsuite");
			if("T".equalsIgnoreCase(reportsWriterVb.getReportType())){
				modelAndView = new ModelAndView("DashboardTabs");
//				ArrayList<Object> arrListProperty = (ArrayList<Object>) generateTabData(exceptionCode, prompts);
//				exceptionCode.setDesignInfo(arrListProperty);
			}
			modelAndView.addObject("DashboardPageLoadValues", exceptionCode);
			session.setAttribute("dashboardPageLoadValues", exceptionCode);
			session.setAttribute("tmpReportVb", reportsWriterVb);
			modelAndView.addObject("prompts", prompts);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

	public List<PromptIdsVb> genrateLiist(HttpServletRequest request) {
		List<PromptIdsVb> list = new ArrayList<PromptIdsVb>();
		PromptIdsVb vObject;
		HttpSession session = request.getSession();
		session.removeAttribute("TmpListDashBoard");
		int recordCount = request.getParameter("htxtoffset") == null ? 0
				: Integer.parseInt(request.getParameter("htxtoffset"));
		for (int i = 1; i <= recordCount; i++) {
			vObject = new PromptIdsVb();
			if (request.getParameter("promptId" + i) != null)
				vObject.setPromptId(request.getParameter("promptId" + i));
			vObject.setPromptType(request.getParameter("promptType" + i));
			vObject.setPromptString(request.getParameter("promptString" + i));
			if (request.getParameter("promptId" + i + ".selectedValue1.field1") != null) {
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(request.getParameter("promptId" + i + ".selectedValue1.field1"));
				if (request.getParameter("promptId" + i + ".selectedValue1.field2") != null) {
					vObject.getSelectedValue1()
							.setField2(request.getParameter("promptId" + i + ".selectedValue1.field2"));
				} else {
					vObject.getSelectedValue1().setField2(vObject.getSelectedValue1().getField1());
				}
			}
			if (request.getParameter("promptId" + i + ".selectedValue2.field1") != null) {
				vObject.setSelectedValue2(new PromptTreeVb());
				vObject.getSelectedValue2().setField1(request.getParameter("promptId" + i + ".selectedValue2.field1"));
				if (request.getParameter("promptId" + i + ".selectedValue2.field2") != null) {
					vObject.getSelectedValue2()
							.setField2(request.getParameter("promptId" + i + ".selectedValue2.field2"));
				} else {
					vObject.getSelectedValue2().setField2(vObject.getSelectedValue2().getField1());
				}
			}
			list.add(vObject);
		}
		if (request != null && ValidationUtil.isValid(request.getParameter("frlMemoMapSampleFrlLine"))) {
			vObject = new PromptIdsVb();
			vObject.setPromptId("frlMemoDefFrlLine");
			vObject.setPromptType("TEXT");
			vObject.setPromptString("FRL Line");
			vObject.setSelectedValue1(new PromptTreeVb());
			vObject.getSelectedValue1().setField1(request.getParameter("frlMemoMapSampleFrlLine"));
			list.add(vObject);
		}
		if (request != null && ValidationUtil.isValid(request.getParameter("frlMemoMapSampleBalType"))) {
			vObject = new PromptIdsVb();
			vObject.setPromptId("frlMemoDefBalType");
			vObject.setPromptType("TEXT");
			vObject.setPromptString("Bal Type");
			vObject.setSelectedValue1(new PromptTreeVb());
			vObject.getSelectedValue1().setField1(request.getParameter("frlMemoMapSampleBalType"));
			list.add(vObject);
		}
		session.setAttribute("TmpListDashBoard", list);
		return list;
	}

	public ModelAndView getComboPromptData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ComboPromptData");
			PromptIdsVb promptIdsVb = new PromptIdsVb();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			ServletRequestDataBinder binder = createBinder(request, promptIdsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, promptTreeVb);
			binder1.bind(request);
			ExceptionCode exceptionCode = getReportWriterWb().getComboPromptData(promptIdsVb, promptTreeVb);
			modelAndView.addObject("exceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	@SuppressWarnings("unchecked")
	public void getPDFDashboardExport(HttpServletRequest request, HttpServletResponse response) {
		ExceptionCode exceptionCode = null;
		try {
			HttpSession session = request.getSession();
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<String> imageDataList = new ArrayList<String>();
			imageDataList.clear();
			

			String stockID = request.getParameter("stockID");
			if ((!"".equalsIgnoreCase(stockID)) && (stockID != null)) {
				imageDataList.add(stockID);
			}
			/*String exportString0 = request.getParameter("JSONKey0");
			if ((!"".equalsIgnoreCase(exportString0)) && (exportString0 != null)) {
				String expoString0[] = exportString0.split(",");
				imageDataList.add(expoString0[1]);
			}
			String exportString1 = request.getParameter("JSONKey1");
			if ((!"".equalsIgnoreCase(exportString1)) && (exportString1 != null)) {
				String expoString1[] = exportString1.split(",");
				imageDataList.add(expoString1[1]);
			}
			String exportString2 = request.getParameter("JSONKey2");
			if ((!"".equalsIgnoreCase(exportString2)) && (exportString2 != null)) {
				String expoString2[] = exportString2.split(",");
				imageDataList.add(expoString2[1]);
			}
			String exportString3 = request.getParameter("JSONKey3");
			if ((!"".equalsIgnoreCase(exportString3)) && (exportString3 != null)) {
				String expoString3[] = exportString3.split(",");
				imageDataList.add(expoString3[1]);
			}
			String exportString4 = request.getParameter("JSONKey4");
			if ((!"".equalsIgnoreCase(exportString4)) && (exportString4 != null)) {
				String expoString4[] = exportString4.split(",");
				imageDataList.add(expoString4[1]);
			}*/
			int intWidth = 842;
			int intHeight = 595;
			String imgWidth = request.getParameter("imageWidth");
			if ((!"".equalsIgnoreCase(imgWidth)) && (imgWidth != null)) {
				intWidth = Integer.parseInt(imgWidth);
			}
			String imgHeight = request.getParameter("imageHeight");
			if ((!"".equalsIgnoreCase(imgHeight)) && (imgHeight != null)) {
				intHeight = Integer.parseInt(imgHeight);
			}
			List<PromptIdsVb> dashboardPrompts = (ArrayList<PromptIdsVb>) session.getAttribute("TmpListDashBoard");
			if (session.getAttribute("dashboardPageLoadValues") != null)
				exceptionCode = (ExceptionCode) session.getAttribute("dashboardPageLoadValues");
			if (ValidationUtil.isValid(session.getAttribute("tmpReportVb"))) {
				reportsWriterVb = (ReportsWriterVb) session.getAttribute("tmpReportVb");
			}

			// set Width and height for the PDF values form the Report Suite
			// Table
			getReportWriterDao().setPdfWidhtAndHeight(reportsWriterVb);
			reportsWriterVb.setPdfWidth(intWidth);
			reportsWriterVb.setPdfHeight(intHeight);
			System.out.println("intWidth :"+intWidth);
			System.out.println("intHeight :"+intHeight);
			
			ExceptionCode exceptionCodeTemp = getDashboardWb().exportDashboardToPdf(imageDataList, reportsWriterVb,
					dashboardPrompts);
			if (exceptionCodeTemp.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	/*public ModelAndView getReportSchedule(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<Integer> arrayList = new ArrayList<Integer>();
		try {
			int burstCnt = 0;
			int rsScheduleCnt = 0;
			List<VcReportGenerationVb> seqNumberlstForSelfBI = new ArrayList<VcReportGenerationVb>();
			List<ScheduleReportVb> seqNumberlst = new ArrayList<ScheduleReportVb>();
			List<VcReportGenerationVb> scheduledReportsLst = new ArrayList<VcReportGenerationVb>();
			VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
			List<Object[]> promptReturnLst = new ArrayList<>();
			HttpSession session = request.getSession();
			session.removeAttribute("ScheduleReportBurstFlagException");
			String selfBIScreen = "ScheduleSelfBI";
			ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			binder.bind(request);
			modelAndView = new ModelAndView("" + selfBIScreen);
			vcReportGenerationVb.setReportType(scheduleReportVb.getReportType());
			vcReportGenerationVb.setReportId(scheduleReportVb.getReportId());
			if (ValidationUtil.isValid(vcReportGenerationVb.getPromptHashVar())) {
				promptReturnLst = CommonUtils.parseScript(vcReportGenerationVb.getPromptHashVar());
			}
			scheduledReportsLst = getScheduleReportWb().getScheduleSequenceList(vcReportGenerationVb);
			vcReportGenerationVb.setNewFlag("Y");
			exceptionCode.setOtherInfo(vcReportGenerationVb);
			exceptionCode.setResponse(scheduledReportsLst);
			exceptionCode.setActionType("Clear");
			modelAndView.addObject("ScheduleReportException", exceptionCode);
			if ("V".equalsIgnoreCase(scheduleReportVb.getReportType()))
				modelAndView.addObject("SelfBIPromptScript", promptReturnLst);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}*/
	public ModelAndView getReportSchedule(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  ExceptionCode exceptionCode = null;
		  ArrayList<Integer> arrayList =new ArrayList<Integer>();
		  try{
			  int burstCnt =0;
			  int rsScheduleCnt = 0;
			  HttpSession session = request.getSession();
			   modelAndView = new ModelAndView("ScheduleReportPop");
			   ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			   ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			   binder.bind(request);
			   exceptionCode = getScheduleReportWb().getScheduleListValues(scheduleReportVb);
			   burstCnt =getScheduleReportWb().getburstCount(scheduleReportVb);
			   rsScheduleCnt =getScheduleReportWb().getRsCount(scheduleReportVb);
			   List<ScheduleReportVb> seqNumberlst = getScheduleReportWb().getSequenceList(scheduleReportVb);
			   arrayList.add(burstCnt);
			   arrayList.add(rsScheduleCnt);
			   exceptionCode.setRequest(seqNumberlst);
			   modelAndView.addObject("ScheduleReportException",exceptionCode);
			   session.setAttribute("ScheduleReportBurstFlagException",arrayList);
			   return modelAndView;
		  }catch (Exception e) {
			  return modelAndView;
		  }
	 }

	public ModelAndView getReportScheduleList(HttpServletRequest request, HttpServletResponse response) {
		  ModelAndView modelAndView = null;
		  ExceptionCode exceptionCode = null;
		  ArrayList<Integer> arrayList =new ArrayList<Integer>();
		  try{
			  int burstCnt =0;
			  int rsScheduleCnt = 0;
			  HttpSession session = request.getSession();
			   modelAndView = new ModelAndView("ScheduleReportPop");
			   ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			   ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			   binder.bind(request);
			   exceptionCode = getScheduleReportWb().getScheduleListValues(scheduleReportVb);
			   burstCnt =getScheduleReportWb().getburstCount(scheduleReportVb);
			   rsScheduleCnt =getScheduleReportWb().getRsCount(scheduleReportVb);
			   List<ScheduleReportVb> seqNumberlst = getScheduleReportWb().getSequenceList(scheduleReportVb);
			   arrayList.add(burstCnt);
			   arrayList.add(rsScheduleCnt);
			   exceptionCode.setRequest(seqNumberlst);
			   modelAndView.addObject("ScheduleReportException",exceptionCode);
			   session.setAttribute("ScheduleReportBurstFlagException",arrayList);
			   return modelAndView;
		  }catch (Exception e) {
			  return modelAndView;
		  }
	 }

	/*
	 * public ModelAndView getSchduleReportSuccess(HttpServletRequest
	 * request,HttpServletResponse response) { ModelAndView modelAndView = null;
	 * ExceptionCode exceptionCode = null; try{ modelAndView = new
	 * ModelAndView("ScheduleReportPop"); ScheduleReportVb scheduleReportVb =
	 * new ScheduleReportVb(); ServletRequestDataBinder binder =
	 * createBinder(request, scheduleReportVb); binder.bind(request);
	 * List<PromptIdsVb> prompts = genrateLiist(request);
	 * setPromptValue(prompts, scheduleReportVb);
	 * 
	 * if("Y".equalsIgnoreCase(scheduleReportVb.getNewFlag())){
	 * if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
	 * scheduleReportVb.setEmailTo(""); }else{ scheduleReportVb.setBurstId("");
	 * } exceptionCode = getScheduleReportWb().insertRecord(scheduleReportVb);
	 * }else{ if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
	 * scheduleReportVb.setEmailTo(""); }else{ scheduleReportVb.setBurstId("");
	 * } exceptionCode = getScheduleReportWb().modifyRecord(scheduleReportVb); }
	 * List<ScheduleReportVb> seqNumberlst =
	 * getScheduleReportWb().getSequenceList(scheduleReportVb);
	 * exceptionCode.setRequest(seqNumberlst);
	 * modelAndView.addObject("ScheduleReportException", exceptionCode); return
	 * modelAndView; }catch (Exception e) { return modelAndView; } }
	 */
	public ModelAndView getSchduleReportSuccess(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try{
			modelAndView = new ModelAndView("ScheduleReportPop");
			ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			setPromptValue(prompts, scheduleReportVb);
			
			if("Y".equalsIgnoreCase(scheduleReportVb.getNewFlag())){
				if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
					scheduleReportVb.setEmailTo("");
				}else{
					scheduleReportVb.setBurstId("");
				}	
					exceptionCode = getScheduleReportWb().insertRecord(scheduleReportVb);
			}else{
				 if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
					 scheduleReportVb.setEmailTo(""); 
				 }else{
					 scheduleReportVb.setBurstId("");
				 }
				 exceptionCode = getScheduleReportWb().modifyRecord(scheduleReportVb);
			}
			List<ScheduleReportVb> seqNumberlst = getScheduleReportWb().getSequenceList(scheduleReportVb);
			exceptionCode.setRequest(seqNumberlst);
			modelAndView.addObject("ScheduleReportException", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView getBusinessPromptData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("BusinessPromptData");
			String countryId = "";
			if (request.getParameter("countryId") != null)
				countryId = request.getParameter("countryId");

			String prmptBusinessDate = getReportWriterWb().getBusinessPromptData(countryId);
			modelAndView.addObject("prmptBusinessDate", prmptBusinessDate);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView getCascadePromptData(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try {
			modelAndView = new ModelAndView("CascadePromptData");
			PromptIdsVb promptIdsVb = new PromptIdsVb();
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			ReportsWriterVb vObj = new ReportsWriterVb();

			ServletRequestDataBinder binder = createBinder(request, promptIdsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, promptTreeVb);
			binder1.bind(request);

			int promptCnt = 0;
			String currentPromptId = "";
			String currentPosition = "";

			if (request.getParameterValues("currentId") != null) {
				currentPromptId = request.getParameter("currentId");
			}
			if (request.getParameterValues("currentPosition") != null) {
				currentPosition = request.getParameter("currentPosition");
			}
			String[] cascadepromptID = request.getParameterValues("cascadepromptID[]");
			String[] cascadepromptVal = request.getParameterValues("cascadepromptVal[]");
			String[] cascadepromptStatus = request.getParameterValues("cascadepromptStatus[]");
			String[] cascadepromptScript = request.getParameterValues("cascadepromptScript[]");
			String[] cascadepromptSortOrder = request.getParameterValues("cascadepromptSortOrder[]");
			String[] cascadepromptPlaceOrder = request.getParameterValues("cascadepromptPlaceOrder[]");

			promptCnt = cascadepromptID.length;

			List<Map<String, String>> myData = new ArrayList<Map<String, String>>();
			ArrayList populatePromptData = new ArrayList();
			for (int i = 0; i < promptCnt; i++) {
				String paramMap = "";
				if ("true".equalsIgnoreCase(cascadepromptStatus[i])) {
					boolean promptFlag = false;
					int checkConstantPrompt = 0;
					String columnName = "PROMPT_MACRO_MAPPINGS_" + cascadepromptPlaceOrder[i] + "";
					vObj.setTemplateName(columnName);
					vObj.setReportId(promptTreeVb.getReportId());
					String macro = getReportWriterDao().getDependentPrompt(vObj.getReportId(), vObj.getTemplateName());
					if (ValidationUtil.isValid(macro)) {
						macro = macro.trim();
					}
					String[] otherColValue = macro.split("\\#}");
					for (int h = 0; h < otherColValue.length; h++) {
						String source = otherColValue[h];
						if (ValidationUtil.isValid(source)) {
							String[] outPut = getReportWriterDao().getKeyValue(source);
							String cascade1Val = outPut[2];
							String cascade1Data = outPut[1];
							String formation = "";
							if ("PROMPTID".equalsIgnoreCase(cascade1Data)) {
								String cas[] = cascade1Val.split("_");
								int exVal = Integer.parseInt(cas[2]);
								if (ValidationUtil.isValid(cascadepromptVal[exVal - 1])
										&& !"-1".equalsIgnoreCase(cascadepromptVal[exVal - 1])) {
									formation = outPut[0] + "=>'" + cascadepromptVal[exVal - 1] + "'";
								} else {
									formation = outPut[0] + "=>''";
									promptFlag = true;
								}
								promptIdsVb.setPromptScript(cascadepromptScript[i]);
								promptIdsVb.setPromptId(cascadepromptID[i]);
								promptIdsVb.setSortStr(cascadepromptSortOrder[i]);
							} else {
								formation = outPut[0] + "=>'" + outPut[2] + "'";
								if (ValidationUtil.isValid(cascade1Data) && "CONSTANT".equalsIgnoreCase(cascade1Data)) {
									checkConstantPrompt = checkConstantPrompt + 1;
								}
							}
							if (ValidationUtil.isValid(paramMap)) {
								paramMap = paramMap + "," + formation;
							} else {
								paramMap = formation;
							}
						}
					}
					if (macro.contains("PROMPT_ID_" + currentPosition) && promptFlag == false) {
						if (checkConstantPrompt != otherColValue.length) {
							if (ValidationUtil.isValid(paramMap)) {
								populatePromptData.add(cascadepromptID[i]);
								vObj.setChecked(true);
								vObj.setFilterString(paramMap);
								List<PromptTreeVb> promptTree = getReportWriterDao().getCascadePromptData(promptIdsVb,
										promptTreeVb, vObj);
								if (promptTree != null && promptTree.size() > 0) {
									cascadepromptVal[i] = promptTree.get(0).getField1();
								}
								arrListLocal.add(promptTree);
							}
						}
					}
				}
			}

			exceptionCode.setResponse(arrListLocal);
			exceptionCode.setOtherInfo(populatePromptData);
			modelAndView.addObject("exceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			response.setStatus(404);
			try {
				response.getWriter().write((String) exceptionCode.getErrorMsg());
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			return modelAndView;
		}
	}

	public void getPdfListExport(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try {
			modelAndView = new ModelAndView("ListReport");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateLiist(request);
			exceptionCode = getReportWriterWb().getListReportDataToPdf(reportsWriterVb, prompts);
			PromptTreeVb promptTreeVb = new PromptTreeVb();
			for (int i = 0; i < prompts.size(); i++) {
				PromptIdsVb promptIdsVb = prompts.get(i);
				if (promptIdsVb.getPromptId().equalsIgnoreCase("PR059")) {
					promptTreeVb = promptIdsVb.getSelectedValue1();
					if (ValidationUtil.isValid(promptTreeVb.getField1())) {
						CustomersDlyVb customersDlyVb = new CustomersDlyVb();
						customersDlyVb.setCustomerId(promptTreeVb.getField1());
						String customerName = getReportWriterDao().getCustomerName(customersDlyVb);
						if (ValidationUtil.isValid(customerName)) {
							promptIdsVb.getSelectedValue1().setField1(promptTreeVb.getField1() + " - " + customerName);
							promptIdsVb.getSelectedValue1().setField2(promptTreeVb.getField2() + " - " + customerName);
						}
						break;
					}
				}
			}
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCode.getRequest();
			String reportsStg = (String) exceptionCode.getResponse();

			// set Width and height for the PDF values form the Report Suite
			// Table
			getReportWriterDao().setPdfWidhtAndHeight(reportsWriterVb);

			ExceptionCode exceptionCodeTemp = getReportWriterWb().exportListRepoprtDataToPdf(columnHeaders, reportsStg,
					reportsWriterVb, prompts);
			if (exceptionCodeTemp.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (RuntimeCustomException re) {
			response.setStatus(404);
			try {
				response.getWriter().write((String) exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			return;
		}
	}

	public void XLReportList(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try {
			modelAndView = new ModelAndView("VisionReportFileDownload");
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);

			request.setAttribute("htxtoffset", 1);
			List<PromptIdsVb> prompts = genrateLiist(request);

			String extension = "";
			String path = "";
			String server = "";
			String promptVal = "";
			String field1 = "";
			String field2 = "";

			String macro = getReportWriterDao().getDependentPrompt(request.getParameter("reportId"), "PARAMETER_1");
			if (ValidationUtil.isValid(macro)) {
				macro = macro.trim();
			} else {
				exceptionCode = CommonUtils.getResultObject("Report Suite - Maintenance Issue",
						Constants.NO_RECORDS_FOUND, "", "");
				exceptionCode.setRequest(exceptionCode.getErrorMsg());
				response.setStatus(404);
				response.getWriter().write((String) exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
				return;
			}

			String[] otherColValue = macro.split("\\#}");
			for (int h = 0; h < otherColValue.length; h++) {
				String source = otherColValue[h];
				if (ValidationUtil.isValid(source)) {
					String[] outPut = getReportWriterDao().getKeyValue(source);
					outPut[0] = outPut[0].toUpperCase();
					if ("EXTENSION".equalsIgnoreCase(outPut[0])) {
						extension = outPut[2].toUpperCase();
					} else if ("PATH".equalsIgnoreCase(outPut[0])) {
						path = outPut[2];
					} else if ("VISION_SERVER_NAME".equalsIgnoreCase(outPut[0])) {
						server = outPut[2].toUpperCase();
					} else if ("PROMPT_FILE_NAME_ID".equalsIgnoreCase(outPut[0])) {
						promptVal = outPut[2].toUpperCase();
						String getVal[] = promptVal.split("_");
						int t = Integer.parseInt(getVal[2]);
						field1 = prompts.get(t - 1).getSelectedValue1().getField1();
						field2 = prompts.get(t - 1).getSelectedValue1().getField2();
					}
				}
			}

			String[] otherField1Value = field1.split("\\$@!");

			exceptionCode = getReportWriterWb().listReportFilesFromFtpServer(otherField1Value[0], otherField1Value[1],
					extension, path, server, SessionContextHolder.getContext().getVisionId());

			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write((String) exceptionCode.getRequest());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (RuntimeCustomException re) {
			response.setStatus(404);
			try {
				response.getWriter().write((String) re.getCode().getErrorMsg());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			return;
		}
	}

	public List<PromptIdsVb> genrateListDashboardExport(HttpServletRequest request) {
		List<PromptIdsVb> list = new ArrayList<PromptIdsVb>();
		PromptIdsVb vObject = null;
		HttpSession session = request.getSession();
		session.removeAttribute("TmpListDashBoard");
		List<String> imageDataList = new ArrayList<String>();
		imageDataList.clear();
		int recordCount = request.getParameter("htxtoffset") == null ? 0
				: Integer.parseInt(request.getParameter("htxtoffset"));
		for (int i = 1; i <= recordCount; i++) {
			vObject = new PromptIdsVb();
			if (request.getParameter("promptId" + i) != null)
				vObject.setPromptId(request.getParameter("promptId" + i));
			vObject.setPromptType(request.getParameter("promptType" + i));
			vObject.setPromptString(request.getParameter("promptString" + i));
			if (request.getParameter("promptId" + i + ".selectedValue1.field1") != null) {
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(request.getParameter("promptId" + i + ".selectedValue1.field1"));
				if (request.getParameter("promptId" + i + ".selectedValue1.field2") != null) {
					vObject.getSelectedValue1()
							.setField2(request.getParameter("promptId" + i + ".selectedValue1.field2"));
				} else {
					vObject.getSelectedValue1().setField2(vObject.getSelectedValue1().getField1());
				}
			}
			if (request.getParameter("promptId" + i + ".selectedValue2.field1") != null) {
				vObject.setSelectedValue2(new PromptTreeVb());
				vObject.getSelectedValue2().setField1(request.getParameter("promptId" + i + ".selectedValue2.field1"));
				if (request.getParameter("promptId" + i + ".selectedValue2.field2") != null) {
					vObject.getSelectedValue2()
							.setField2(request.getParameter("promptId" + i + ".selectedValue2.field2"));
				} else {
					vObject.getSelectedValue2().setField2(vObject.getSelectedValue2().getField1());
				}
			}
			list.add(vObject);
		}
		session.setAttribute("TmpListDashBoard", list);
		return list;
	}

	public void getXlsReportsDashboardExport(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("Dashboard");
			ExceptionCode exceptionCode = null;
			ReportsWriterVb rowTempVb = null;
			List<ReportsWriterVb> dashBoardsDataList = null;
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateListDashboardExport(request);
			if (request.getParameter("chartImgList[]") != null)
				session.setAttribute("chartImgList[]", request.getParameter("chartImgList[]"));
			String[] chartImageData = request.getParameterValues("chartImgList[]");
			List<String> imgStringList = null;
			if (chartImageData != null) {
				imgStringList = new ArrayList<String>(Arrays.asList(chartImageData));
			}
			exceptionCode = (ExceptionCode) session.getAttribute("dashboardPageLoadValues");
			reportsWriterVb = (ReportsWriterVb) exceptionCode.getOtherInfo();
			ExceptionCode exceptionCode1 = getReportWriterWb().DasboardExportToXls(prompts, reportsWriterVb,
					exceptionCode, SessionContextHolder.getContext().getVisionId(), imgStringList);
			if (exceptionCode1.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode1.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	public void getXlsReportsDashboardExportTabs(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DashboardTabs");
			ExceptionCode exceptionCode = null;
			ReportsWriterVb rowTempVb = null;
			List<ReportsWriterVb> dashBoardsDataList = null;
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<PromptIdsVb> prompts = genrateListDashboardExport(request);
			if (request.getParameter("chartImgList[]") != null)
				session.setAttribute("chartImgList[]", request.getParameter("chartImgList[]"));
			String[] chartImageData = request.getParameterValues("chartImgList[]");
			List<String> imgStringList = null;
			if (chartImageData != null) {
				imgStringList = new ArrayList<String>(Arrays.asList(chartImageData));
			}
			exceptionCode = (ExceptionCode) session.getAttribute("dashboardPageLoadValues");
			reportsWriterVb = (ReportsWriterVb) exceptionCode.getOtherInfo();
			ExceptionCode exceptionCode1 = getReportWriterWb().DasboardExportToXlsTabs(prompts, reportsWriterVb,
					exceptionCode, SessionContextHolder.getContext().getVisionId(), imgStringList);
			if (exceptionCode1.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode1.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}

	@SuppressWarnings("unchecked")
	public void getSelfBIReportsExportTodPdf(HttpServletRequest request, HttpServletResponse response) {
		try {
			HttpSession session = request.getSession();
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if (request.getParameter("chartImgList[]") != null)
				session.setAttribute("chartImgList[]", request.getParameter("chartImgList[]"));
			String[] chartImageData = request.getParameterValues("chartImgList[]");
			List<String> imgStringList = new ArrayList<String>(Arrays.asList(chartImageData));
			List<PromptIdsVb> dashboardPrompts = new ArrayList<>();
			ExceptionCode exceptionCodeTemp = getReportWriterWb().exportDashboardToPdf(imgStringList, reportsWriterVb,
					dashboardPrompts);
			if (exceptionCodeTemp.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			return;
		}
	}

	public void getSelfBIReportsExportTodExcel(HttpServletRequest request, HttpServletResponse response) {
		try {
			HttpSession session = request.getSession();
			ExceptionCode exceptionCode = null;
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if (request.getParameter("chartImgList[]") != null)
				session.setAttribute("chartImgList[]", request.getParameter("chartImgList[]"));
			String[] chartImageData = request.getParameterValues("chartImgList[]");
			List<String> imgStringList = new ArrayList<String>(Arrays.asList(chartImageData));
			ExceptionCode exceptionCode1 = getReportWriterWb().imagesExportToXls(reportsWriterVb,
					SessionContextHolder.getContext().getVisionId(), imgStringList);
			if (exceptionCode1.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode1.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}

	public ModelAndView getVCReportGenerationWriter(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VCReportGenerationWriter");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);

			/*
			 * ArrayList arrayList = getReportWriterWb().getPageLoadValues();
			 * session.setAttribute("pageLoadValues", arrayList);
			 */
			session.setAttribute("pageLoadValues", reportsWriterVb);
			request.getSession().removeAttribute("QueryPopupResult");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	/*
	 * @SuppressWarnings("unchecked") public ModelAndView
	 * FTPCredentialPopUp(HttpServletRequest request, HttpServletResponse
	 * response) { ModelAndView modelAndView = null; try { HttpSession session =
	 * request.getSession(); session.removeAttribute("dbConnectivityCheck");
	 * 
	 * @SuppressWarnings("rawtypes") ArrayList arrayList = new ArrayList();
	 * modelAndView = new ModelAndView("ScheduleFTPCredentialPop");
	 * VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
	 * ServletRequestDataBinder binder = createBinder(request,
	 * vcReportGenerationVb); binder.bind(request); String newRec = "true";
	 * boolean checkExist =false; String hostName = ""; String PortNo = "";
	 * String userName = ""; String passWord = ""; String ftpPath = ""; String
	 * ftpVarName =
	 * ValidationUtil.isValid(vcReportGenerationVb.getFtpVarName())?
	 * vcReportGenerationVb.getFtpVarName():request.getParameter("ftpVarName");
	 * if (!ftpVarName.equalsIgnoreCase("")) checkExist =
	 * getReportWriterDao().checkExist(ftpVarName); if (checkExist) { newRec =
	 * "false"; } else { newRec = "true"; } if
	 * (newRec.equalsIgnoreCase("false")) { arrayList.add(ftpVarName); String
	 * FtpScript =
	 * getScheduleReportWb().getScheduleReportDao().getScriptValue(ftpVarName);
	 * hostName =
	 * getScheduleReportWb().getScheduleReportDao().getValue(FtpScript,
	 * "HOST_NAME"); PortNo =
	 * getScheduleReportWb().getScheduleReportDao().getValue(FtpScript, "PORT");
	 * userName =
	 * getScheduleReportWb().getScheduleReportDao().getValue(FtpScript,
	 * "USER_NAME"); passWord =
	 * getScheduleReportWb().getScheduleReportDao().getValue(FtpScript,
	 * "PASSWORD"); ftpPath =
	 * getScheduleReportWb().getScheduleReportDao().getValue(FtpScript,
	 * "FOLDER_PATH");
	 * 
	 * arrayList.add(hostName); arrayList.add(PortNo); arrayList.add(userName);
	 * arrayList.add(passWord); arrayList.add(ftpPath); arrayList.add(newRec); }
	 * session.setAttribute("FTPCredentialQueryPopupResult", arrayList); return
	 * modelAndView; } catch (Exception e) { e.printStackTrace(); return
	 * modelAndView; } }
	 */
	@SuppressWarnings("unchecked")
	public ModelAndView scheduleFtpVarScriptAdd(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			// List ServerTag =null;
			String retVal = "";
			String VarNewRec = "";
			String decodeConstring = "";
			String PwdConDecode = "";
			HttpSession session = request.getSession();
			session.removeAttribute("ConnectivityCheck");
			modelAndView = new ModelAndView("DataAcqDynaConScriptPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ExceptionCode exceptionCode = new ExceptionCode();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);

			// ServerTag=getDataAcquisitionDynamicDao().getServerTag(dataAcqdynaVb);
			if (request.getParameter("newRec") != null) {
				VarNewRec = request.getParameter("newRec");
				dataAcqdynaVb.setDbPopOperation(VarNewRec);
			}
			try {
				decodeConstring = URLEncoder.encode(request.getParameter("connectScript"), "UTF-8");
				PwdConDecode = URLDecoder.decode(decodeConstring, "UTF-8");
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
			if (PwdConDecode != null) {
				dataAcqdynaVb.setSourceScriptType(PwdConDecode);
			}
			exceptionCode = getDataAcquisitionDynamicWb().doDbInsertUpdateToDynVarTable(dataAcqdynaVb);
			retVal = exceptionCode.getErrorMsg();
			session.setAttribute("ConnectivityCheck", retVal);
			return modelAndView;
		} catch (Exception ex) {
			ex.printStackTrace();
			return modelAndView;
		}
	}

	/*public ModelAndView FTPConnectionTest(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		String hostName = "";
		String PortNo = "";
		String userName = "";
		String passWord = "";
		String ftpPath = "";
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ScheduleFTPCredentialPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			session.removeAttribute("FTPConnectivityCheck");
			session.removeAttribute("erroDesc");
			// String ftpVarName = request.getParameter("txtFTPDetail");
			if (request.getParameter("txtHostName") != null)
				hostName = request.getParameter("txtHostName");
			if (request.getParameter("txtPort") != null)
				PortNo = request.getParameter("txtPort");
			if (request.getParameter("txtuserName") != null)
				userName = request.getParameter("txtuserName");
			if (request.getParameter("txtPassWord") != null)
				passWord = request.getParameter("txtPassWord");
			if (request.getParameter("txtPassWord") != null)
				ftpPath = request.getParameter("txtFtpPath");

			String tempRetVal = getScheduleReportWb().getFTPConnectionTest(hostName, PortNo, userName, passWord,
					ftpPath);
			String[] retValArr = tempRetVal.split(":-:");
			String retVal = retValArr[0];
			String ErroDesc = retValArr[1].replaceAll("\"", "");
			session.setAttribute("FTPConnectivityCheck", retVal);
			session.setAttribute("erroDesc", ErroDesc);
			return modelAndView;
		} catch (Exception ex) {
			ex.printStackTrace();
			return modelAndView;
		}
	}*/

	public ModelAndView reportCategoryLink(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("ReportCategoryLink");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ArrayList reportCategorylst = getReportWriterWb().reportCategory(reportsWriterVb);
			exceptionCode.setOtherInfo(reportsWriterVb);
			exceptionCode.setResponse(reportCategorylst);
			modelAndView.addObject("loadValueReportCategory", exceptionCode);
			return modelAndView;
		} catch (Exception ex) {
			ex.printStackTrace();
			return modelAndView;
		}
	}

	@SuppressWarnings("unchecked")
	public ModelAndView FTPCredentialPopUp(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			session.removeAttribute("ConnectivityCheck");
			@SuppressWarnings("rawtypes")
			ArrayList arrayList = new ArrayList();
			@SuppressWarnings("rawtypes")
			List ServerData = null;
			String paramConnectivityType = "";
			String ConnectivityFlag = "";
			String newRec = "true";
			String checkExist = "";
			String ConDetails = "";
			String ConDetName = "";
			String selOption = "";
			modelAndView = new ModelAndView("ScheduleFTPCredentialPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);

			if (request.getParameter("flag") != null) {
				ConnectivityFlag = request.getParameter("flag");
			}
			if (request.getParameter("ConType") != null) {
				dataAcqdynaVb.setConnectivityType(request.getParameter("ConType"));
			}
			if (request.getParameter("ConType") != null) {
				paramConnectivityType = request.getParameter("ConType");
			}
			if (request.getParameter("conDet") != null)
				ConDetName = request.getParameter("conDet").replaceAll("\\s+", "");

			if (request.getParameter("connectivityOption") != null) {
				selOption = request.getParameter("connectivityOption");
			}
			if (!ConDetName.equalsIgnoreCase("") && !ConDetName.equalsIgnoreCase(null)) {
				if (ConnectivityFlag.equalsIgnoreCase("true")) {
					dataAcqdynaVb.setConnectivityType(paramConnectivityType);
				} else {
					ConDetails = getDataAcquisitionDynamicDao().getScriptValue(ConDetName);
					paramConnectivityType = getDataAcquisitionDynamicDao().getValue(ConDetails, "CONNECTIVITY_TYPE");
					dataAcqdynaVb.setConnectivityType(paramConnectivityType);
				}
			}
			if (!ConDetName.equalsIgnoreCase("") && !ConDetName.equalsIgnoreCase(null))
				checkExist = getDataAcquisitionDynamicDao().checkExist(ConDetName);
			if (checkExist.equalsIgnoreCase("") || checkExist.equalsIgnoreCase(null)) {
				newRec = "true";
			} else {
				newRec = "false";
			}
			@SuppressWarnings("rawtypes")
			List ConType = null;
			ConType = getDataAcquisitionDynamicDao().getType(1081);
			dataAcqdynaVb.setConnectionString(ConDetails);
			ServerData = getDataAcquisitionDynamicDao().getServerQuery(dataAcqdynaVb);

			arrayList.add(ServerData);
			arrayList.add(ConType);
			arrayList.add(paramConnectivityType);
			arrayList.add(ConDetName);
			arrayList.add(newRec);
			arrayList.add(selOption);
			session.setAttribute("QueryPopupConnectMacro", arrayList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	/*public ModelAndView multiSelectEmails(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("MWindowMultiSelectRSMail");
			HttpSession session = request.getSession();
			String selectedEmailIds = "";
			String emailSelectedPop = "";
			if (request.getParameter("emailSelected") != null) {
				selectedEmailIds = request.getParameter("emailSelected");
			}
			if (request.getParameter("emailSelectedPop") != null) {
				emailSelectedPop = request.getParameter("emailSelectedPop");
			}
			VisionUsersVb dObj = new VisionUsersVb();
			dObj.setVerificationRequired(false);
			dObj.setRecordIndicator(0);
			String filterEmail = "";
			if (ValidationUtil.isValid(request.getParameter("filterEmail"))) {
				filterEmail = request.getParameter("filterEmail");
			}
			ArrayList<VisionUsersVb> userEmaillst = (ArrayList<VisionUsersVb>) getScheduleReportWb()
					.getUserEmailList(filterEmail);
			exceptionCode.setRequest(selectedEmailIds);
			exceptionCode.setResponse(userEmaillst);
			exceptionCode.setOtherInfo(dObj);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}*/

	public ModelAndView scheduleNowEmailOption(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("scheduleNowEmailOption");
			HttpSession session = request.getSession();
			VcReportGenerationVb vObject = new VcReportGenerationVb();
			ServletRequestDataBinder binder = createBinder(request, vObject);
			binder.bind(request);
			exceptionCode.setRequest(vObject);
			exceptionCode.setActionType("Clear");
			session.setAttribute("ExceptionCodeScheduleNow", exceptionCode);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	/*public ModelAndView scheduleNow(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("scheduleNowEmailOption");
			HttpSession session = request.getSession();
			exceptionCode = (ExceptionCode) session.getAttribute("ExceptionCodeScheduleNow");
			VcReportGenerationVb vObject = (VcReportGenerationVb) exceptionCode.getRequest();
			if (ValidationUtil.isValid(request.getParameter("emailToAreaTxt")))
				vObject.setEmailTo(request.getParameter("emailToAreaTxt"));
			if (ValidationUtil.isValid(request.getParameter("emailCcAreaTxt")))
				vObject.setEmailCc(request.getParameter("emailCcAreaTxt"));
			if (ValidationUtil.isValid(request.getParameter("emailBccAreaTxt")))
				vObject.setEmailBcc(request.getParameter("emailBccAreaTxt"));
			exceptionCode = getScheduleReportWb().scheduleNow(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCodeInsert", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}*/

	@SuppressWarnings("unchecked")
	public ModelAndView dbConnectivityPopUpReport(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			session.removeAttribute("dbConnectivityCheck");
			@SuppressWarnings("rawtypes")
			ArrayList arrayList = new ArrayList();
			@SuppressWarnings("rawtypes")
			List<DataAcquisitionDynamicVb> DbData = new ArrayList<DataAcquisitionDynamicVb>();
			String paramDbConnectivityType = "";
			String dataBaseFlag = "";
			String dbUrl = "";
			modelAndView = new ModelAndView("ReadinessDBConnectivity");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			String newRec = "true";
			String checkExist = "";
			if (request.getParameter("flag") != null) {
				dataBaseFlag = request.getParameter("flag");
			}
			if (request.getParameter("DbConType") != null) {
				dataAcqdynaVb.setDatabaseType(request.getParameter("DbConType"));
			}
			if (request.getParameter("DbConType") != null) {
				paramDbConnectivityType = request.getParameter("DbConType");
			}
			String DbDetails = "";
			String DbDetName = "";
			if (request.getParameter("DbConDet") != null) {
				DbDetName = request.getParameter("DbConDet").replaceAll("\\s+", "");
				if (!DbDetName.equalsIgnoreCase("") && !DbDetName.equalsIgnoreCase(null))
					if (dataBaseFlag.equalsIgnoreCase("true")) {
						dataAcqdynaVb.setDatabaseType(paramDbConnectivityType);
					} else {
						DbDetails = getDataAcquisitionDynamicDao().getScriptValue(DbDetName);
						paramDbConnectivityType = getDataAcquisitionDynamicDao().getValue(DbDetails, "DATABASE_TYPE");
						dataAcqdynaVb.setDatabaseType(paramDbConnectivityType);
					}
			}
			if (!DbDetName.equalsIgnoreCase("") && !DbDetName.equalsIgnoreCase(null))
				checkExist = getDataAcquisitionDynamicDao().checkExist(DbDetName);
			if (checkExist.equalsIgnoreCase("") || checkExist.equalsIgnoreCase(null)) {
				newRec = "true";
			} else {
				newRec = "false";
			}
			if (newRec.equalsIgnoreCase("false")) {
				dbUrl = getDataAcquisitionDynamicDao().getValue(DbDetails, "DB_URL");
			}
			List DbType = null;
			DbType = getDataAcquisitionDynamicDao().getType(1082);
			dataAcqdynaVb.setConnectionString(DbDetails);
			DbData = getDataAcquisitionDynamicDao().getDataQuery(dataAcqdynaVb);
			for (DataAcquisitionDynamicVb data : DbData) {
				if ("YES".equalsIgnoreCase(data.getEncryption()) && ValidationUtil.isValid(data.getTagValue())) {
					String constCheck = CommonUtils.getConstant(DbDetails, data.getTagName().toUpperCase());
					if (constCheck.equalsIgnoreCase("ENCRYPT")) {
						String decryptedString = Crypto.decrypt(data.getTagValue(), data.getTagName().toUpperCase());
						data.setTagValue(decryptedString);
					}
				}
			}

			arrayList.add(DbData);
			arrayList.add(DbType);
			arrayList.add(paramDbConnectivityType);
			arrayList.add(DbDetName);
			arrayList.add(newRec);
			arrayList.add(dbUrl);
			session.setAttribute("QueryPopupResultMacro", arrayList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	private void invokeMethodNew(String methodName, Object object, String value) {
		Class[] paramString = new Class[1];
		paramString[0] = String.class;
		try {
			Method m = VcReportGenerationVb.class.getMethod(methodName, paramString);
			m.setAccessible(true);
			m.invoke(object, value);
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
	}

	public void setPromptValue(List<PromptIdsVb> promptIdsList, VcReportGenerationVb vcReportGenerationVb) {
		for (int i = 0; i < promptIdsList.size(); i++) {
			PromptIdsVb promptIdsVbTemp12 = promptIdsList.get(i);
			if ("TREE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				invokeMethodNew("setPromptValue" + (i + 1), vcReportGenerationVb, promptTreeVb.getField1());
				invokeMethodNew("setPromptValue" + (i + 1) + "Desc", vcReportGenerationVb, promptTreeVb.getField2());
			} else if ("COMBO".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				if (!"- Select -".equalsIgnoreCase(promptTreeVb.getField2())) {
					invokeMethodNew("setPromptValue" + (i + 1), vcReportGenerationVb, promptTreeVb.getField1());
					invokeMethodNew("setPromptValue" + (i + 1) + "Desc", vcReportGenerationVb,
							promptTreeVb.getField2());
				}
			} else if ("RANGE".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb fromPromptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				PromptTreeVb toPromptTreeVb = promptIdsVbTemp12.getSelectedValue2();

				invokeMethodNew("setPromptValue" + (i + 1), vcReportGenerationVb, fromPromptTreeVb.getField1());
				invokeMethodNew("setPromptValue" + (i + 1) + "Desc", vcReportGenerationVb,
						fromPromptTreeVb.getField2());

				invokeMethodNew("setPromptValue" + (i + 2), vcReportGenerationVb, toPromptTreeVb.getField1());
				invokeMethodNew("setPromptValue" + (i + 2) + "Desc", vcReportGenerationVb, toPromptTreeVb.getField2());

			} else if ("TEXT".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())
					|| "LABEL".equalsIgnoreCase(promptIdsVbTemp12.getPromptType())) {
				PromptTreeVb promptTreeVb = promptIdsVbTemp12.getSelectedValue1();
				invokeMethodNew("setPromptValue" + (i + 1), vcReportGenerationVb, promptTreeVb.getField1());
				invokeMethodNew("setPromptValue" + (i + 1) + "Desc", vcReportGenerationVb, promptTreeVb.getField2());
			}
		}
	}
}