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

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.TemplateDesignDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.TemplateNameVb;
import com.vision.vb.TenorBucketsVb;
import com.vision.wb.MagnifierWb;
import com.vision.wb.TemplateDesignWb;
import com.vision.wb.TemplateNameWb;

public class TemplateDesignController extends MultiActionController {

	private TemplateDesignWb templateDesignWb;
	private TemplateDesignDao templateDesignDao;
	// private TableColumnsWb tableColumnsWb;
	private MagnifierWb magnifierWb;

	public TemplateDesignWb getTemplateDesignWb() {
		return templateDesignWb;
	}

	public void setTemplateDesignWb(TemplateDesignWb templateDesignWb) {
		this.templateDesignWb = templateDesignWb;
	}

	public TemplateDesignDao getTemplateDesignDao() {
		return templateDesignDao;
	}

	public void setTemplateDesignDao(TemplateDesignDao templateDesignDao) {
		this.templateDesignDao = templateDesignDao;
	}

	@SuppressWarnings({ "null", "unchecked", "rawtypes" })
	public ModelAndView redirect(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("GenricBuildsMapping");
			ArrayList arrayList = new ArrayList();
			List<TemplateNameVb> currVersionListPop = null;
			//List<TemplateNameVb> currVersionListPop = getTemplateDesignWb().getTemplateDesignDao().getCurrVersionListForMainScreen();
			//String currVersion=getTemplateDesignWb().getTemplateDesignDao().getcurrMainScreen();
			String currVersion= "";
			arrayList.add(currVersionListPop); 
			arrayList.add(currVersion); 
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
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TemplateNameVb> templateDesignList = new ArrayList<TemplateNameVb>();
		try{
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb(); 
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			String currVersionNo ="";
			String templateName="";
			List<TemplateNameVb> templateNameList = new ArrayList<TemplateNameVb>();
			if (request.getParameter("templateName") != null)
			{
				templateName =request.getParameter("templateName");
			} 
			templateNameVb.setTemplateName(templateName);
			if (request.getParameter("txtCurrVersionNo") != null)
			{
				currVersionNo =request.getParameter("txtCurrVersionNo");
			} 
			templateNameVb.setCurrVersionNo(currVersionNo);
			templateDesignList = genrateLiiist(request, templateNameVb);
			exceptionCode.setOtherInfo(templateNameVb);
		//	ExceptionCode exceptionCode1 = getTemplateDesignWb().insertRecord(exceptionCode, templateDesignList);
			//exceptionCode = getTemplateDesignDao().updateCurrVersionToADD(templateDesignList);			
			templateNameList = genrateListForPopup(request, templateNameVb);
			//exceptionCode = getTemplateDesignWb().addRecordpopupAD(exceptionCode, templateDesignList, templateNameVb,templateNameList);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("GenricBuildsMappingPop1");
			TemplateNameVb templateNameVb=new TemplateNameVb();
			String currVersionNo="";
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if(request.getParameter("popcurrentPage")!=null)
				templateNameVb.setCurrentPage(Integer.parseInt(request.getParameter("popcurrentPage")));
			
			if(request.getParameter("popinternalStatus")!=null)
				templateNameVb.setInternalStatus(Integer.parseInt(request.getParameter("popinternalStatus")));
			
			if(request.getParameter("poptotalRows")!=null)
				templateNameVb.setTotalRows(Integer.parseInt(request.getParameter("poptotalRows")));

			if (request.getParameter("currVersionNo") != null)
			{
				currVersionNo =request.getParameter("currVersionNo");
			}
			if(!ValidationUtil.isValid(currVersionNo)){
				templateNameVb.setCurrVersionNo(null);
			}
			List<TemplateNameVb> queryList = getTemplateDesignWb().getQueryPopupResults(templateNameVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ArrayList<TemplateNameVb> arrListMain     = new ArrayList<TemplateNameVb>();
		int intRecCount=0;
		String query = "QueryResults";
		try {
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if (request.getParameter("txtTemplateName") != null)
				templateNameVb.setTemplateName(request.getParameter("txtTemplateName"));
			if (request.getParameter("txtCurrVersionNo") != null)
				templateNameVb.setCurrVersionNo(request.getParameter("txtCurrVersionNo"));
			List<TemplateNameVb> currVersionListPop = getTemplateDesignWb().getTemplateDesignDao()
					.getCurrVersionListForPopUp(templateNameVb);
			List<TemplateNameVb> currVersionList = getTemplateDesignWb().getTemplateDesignDao()
					.getCurrVersionList(templateNameVb);
			ExceptionCode exceptionCode = getTemplateDesignWb().getTemplateNamesPopUp(templateNameVb);
			/*arrListMain = (ArrayList)exceptionCode.getResponse();
			if(arrListMain!=null){
				intRecCount = arrListMain.size(); 
			}
			templateNameVb.setTotalRows(intRecCount);
			exceptionCode.setOtherInfo(templateNameVb);*/
		 
			if (request.getSession().getAttribute("QueryPopupResult") != null)
				request.getSession().setAttribute("QueryPopupResult",
						request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add(currVersionListPop);
			currVersionListPop.addAll(currVersionList);
			modelAndView.addObject("queryTemplateScreenPopupList", arrListLocal);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in redirect method.", e);
			return modelAndView;
		}

	}

	public ModelAndView templateNameScreenPop(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		try {
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if (request.getParameter("txtTemplateName") != null)
				templateNameVb.setTemplateName(request.getParameter("txtTemplateName"));
			if (request.getParameter("txtCurrVersionNo") != null)
				templateNameVb.setCurrVersionNo(request.getParameter("txtCurrVersionNo"));
			List<TemplateNameVb> currVersionListPop = getTemplateDesignWb().getTemplateDesignDao()
					.getCurrVersionListForPopUp(templateNameVb);
			List<TemplateNameVb> currVersionList = getTemplateDesignWb().getTemplateDesignDao()
					.getCurrVersionList(templateNameVb);
			ExceptionCode exceptionCode = getTemplateDesignWb().getTemplateNamesPopUp(templateNameVb);
			if (request.getSession().getAttribute("QueryPopupResult") != null)
				request.getSession().setAttribute("QueryPopupResult",
						request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add(currVersionListPop);
			currVersionListPop.addAll(currVersionList);
			modelAndView.addObject("queryTemplateScreenPopupList", arrListLocal);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView currVersionChange(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		String main=null;
		String curr=null;
		try {
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if(request.getParameter("templateName") != null)
				templateNameVb.setTemplateName(request.getParameter("templateName"));
		    if(request.getParameter("currVersionNo") != null)
		    	templateNameVb.setCurrVersionNo(request.getParameter("currVersionNo"));
		    
//		    List<TemplateNameVb> currVersionList = getTemplateDesignWb().getTemplateDesignDao().getCurrVersionList(templateNameVb);
			if(request.getParameter("mainVersionNo").equalsIgnoreCase(request.getParameter("currVersionNo"))){
				List<TemplateNameVb> currVersionListPop = getTemplateDesignWb().getTemplateDesignDao()
						.getCurrVersionListForPopUp(templateNameVb);
				List<TemplateNameVb> currVersionList = getTemplateDesignWb().getTemplateDesignDao()
						.getCurrVersionList(templateNameVb);
				ExceptionCode exceptionCode = getTemplateDesignWb().getTemplateNamesPopUp(templateNameVb);
				arrListLocal.add(query);
				arrListLocal.add(exceptionCode);
				arrListLocal.add(currVersionListPop);
				currVersionListPop.addAll(currVersionList);
				modelAndView.addObject("queryTemplateScreenPopupList", arrListLocal);
			} else {
				List<TemplateNameVb> currVersionListPop = getTemplateDesignWb().getTemplateDesignDao()
						.getCurrVersionListForPopUp(templateNameVb);
				List<TemplateNameVb> currVersionList = getTemplateDesignWb().getTemplateDesignDao()
						.getCurrVersionList(templateNameVb);
				ExceptionCode exceptionCode = getTemplateDesignWb().getTemplateNamesCurrentVersionPopUp(templateNameVb);
				arrListLocal.add(query);
				arrListLocal.add(exceptionCode);
				arrListLocal.add(currVersionListPop);
				currVersionListPop.addAll(currVersionList);
				modelAndView.addObject("templateScreenPopupVersionList", arrListLocal);
			}
			if (request.getSession().getAttribute("QueryPopupResult") != null)
				request.getSession().setAttribute("QueryPopupResult",
						request.getSession().getAttribute("QueryPopupResult"));
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView modify(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TemplateNameVb> templateNameList = new ArrayList<TemplateNameVb>();
		List<TemplateNameVb> oldData = new ArrayList<TemplateNameVb>();
		try {
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if (request.getParameter("currVersionNo") != null)
				templateNameVb.setCurrVersionNo(request.getParameter("currVersionNo"));
			exceptionCode.setOtherInfo(templateNameVb);
			templateNameList = genrateListForPopup(request, templateNameVb);
			ExceptionCode templateNameListOld = getTemplateDesignWb().getTemplateNamesPopUp(templateNameVb);
			oldData = (List<TemplateNameVb>) templateNameListOld.getResponse();
			for (int i = 0; i <= oldData.size() - 1; i++) {
				oldData.get(i).setCurrVersionNo(templateNameVb.getCurrVersionNo());
			}
			exceptionCode = getTemplateDesignWb().modifyRecordpopupAD(exceptionCode, oldData, templateNameVb,
					templateNameList);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("VersionArrayList", exceptionCode.getRequest());
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView delete(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TemplateNameVb> templateNameList = new ArrayList<TemplateNameVb>();
		List<TemplateNameVb> oldData = new ArrayList<TemplateNameVb>();
		try {
			modelAndView = new ModelAndView("GenricBuildsMapping");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			if (request.getParameter("currVersionNo") != null)
				templateNameVb.setCurrVersionNo(request.getParameter("currVersionNo"));
			exceptionCode.setOtherInfo(templateNameVb);
			templateNameList = genrateListForPopup(request, templateNameVb);
			ExceptionCode templateNameListOld = getTemplateDesignWb().getTemplateNamesPopUp(templateNameVb);
			oldData = (List<TemplateNameVb>) templateNameListOld.getResponse();
			for (int i = 0; i <= oldData.size() - 1; i++) {
				oldData.get(i).setCurrVersionNo(templateNameVb.getCurrVersionNo());
			}
			exceptionCode = getTemplateDesignWb().modifyRecordpopupAD(exceptionCode, oldData, templateNameVb,
					templateNameList);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("VersionArrayList", exceptionCode.getRequest());
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public List<TemplateNameVb> genrateListForPopup(HttpServletRequest request, TemplateNameVb templateNameVb) {
		List<TemplateNameVb> list = new ArrayList<TemplateNameVb>();
		TemplateNameVb vObject;
		// int recordCount =
		// Integer.parseInt(request.getParameter("txtRecodCount"));
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for (int i = 0; i <= recordCount - 1; i++) {
			vObject = new TemplateNameVb();
			vObject.setTemplateName(templateNameVb.getTemplateName());
			vObject.setCurrVersionNo(templateNameVb.getCurrVersionNo());
			if (ValidationUtil.isValid(request.getParameter("chk" + i))) {
				if ("on".equalsIgnoreCase(request.getParameter("chk" + i))) {
					vObject.setChecked(true);
				}
			}
			if (ValidationUtil.isValid(request.getParameter("columnName" + i)))
				vObject.setColumnName(request.getParameter("columnName" + i));
			if (ValidationUtil.isValid(request.getParameter("columnDescription" + i)))
				vObject.setColumnDescription(request.getParameter("columnDescription" + i));
			if (ValidationUtil.isValid(request.getParameter("columnId" + i)))
				vObject.setColumnId(request.getParameter("columnId" + i));
			if (ValidationUtil.isValid(request.getParameter("dataType" + i)))
				vObject.setDataType(request.getParameter("dataType" + i));
			if (ValidationUtil.isValid(request.getParameter("charUsed" + i)))
				vObject.setCharUsed(request.getParameter("charUsed" + i));
			if (ValidationUtil.isValid(request.getParameter("dataLength" + i)))
				vObject.setDataLength(request.getParameter("dataLength" + i));
			if (ValidationUtil.isValid(request.getParameter("dataScaling" + i)))
				vObject.setDataScaling(request.getParameter("dataScaling" + i));
			if (ValidationUtil.isValid(request.getParameter("txtGuideLines" + i)))
				vObject.setGuidelines(request.getParameter("txtGuideLines" + i));
			if (ValidationUtil.isValid(request.getParameter("dataIndex" + i)))
				vObject.setDataIndex(request.getParameter("dataIndex" + i));
			if (ValidationUtil.isValid(request.getParameter("mandatoryFlag" + i)))
				vObject.setMandatoryFlag(Integer.parseInt(request.getParameter("mandatoryFlag" + i)));
			if (ValidationUtil.isValid(request.getParameter("defaultValues" + i)))
				vObject.setDefaultValues(request.getParameter("defaultValues" + i));
			if (ValidationUtil.isValid(request.getParameter("dataSample" + i)))
				vObject.setDataSample(request.getParameter("dataSample" + i));
			if (ValidationUtil.isValid(request.getParameter("effectiveDate" + i)))
				vObject.setEffectiveDate(request.getParameter("effectiveDate" + i));
			if (ValidationUtil.isValid(request.getParameter("lstTemplateDesignStatus" + i)))
				if (!"-1".equalsIgnoreCase(request.getParameter("lstTemplateDesignStatus" + i)))
					vObject.setTemplateDesignStatus(
							Integer.parseInt(request.getParameter("lstTemplateDesignStatus" + i)));

			if (ValidationUtil.isValid(request.getParameter("htxtInternalStaus" + i)))
				vObject.setInternalStatus(Integer.parseInt(request.getParameter("htxtInternalStaus" + i)));
			if (ValidationUtil.isValid(request.getParameter("htxtnewflag" + i))) {
				if ("true".equalsIgnoreCase(request.getParameter("htxtnewflag" + i)))
					vObject.setNewRecord(true);
			}
			list.add(vObject);
		}
		return list;
	}

	public ModelAndView guidelineQueryPopup(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("TemplateNameGuidelineMagDynamic");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			if (request.getParameter("tableName") != null)
				templateNameVb.setRefTable(request.getParameter("tableName"));
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			List queryList = getTemplateDesignWb().getColumnNames(templateNameVb);
			exceptionCode.setOtherInfo(templateNameVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView guidelineDescQueryPopup(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("TemplateNameGuidelineMagDynamicDesc");
			TemplateNameVb templateNameVb = new TemplateNameVb();
			if (request.getParameter("tableName") != null)
				templateNameVb.setRefTable(request.getParameter("tableName"));
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			List queryList = getTemplateDesignWb().getColumnNames(templateNameVb);
			exceptionCode.setOtherInfo(templateNameVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public List<PromptIdsVb> genrateLiist(HttpServletRequest request, String makerName) {
		List<PromptIdsVb> list = new ArrayList<PromptIdsVb>();
		PromptIdsVb vObject;
		for (int i = 1; i <= 1; i++) {
			vObject = new PromptIdsVb();
			if (request.getParameter("currVersionNo") != null) {
				vObject.setPromptType("TEXT");
				vObject.setPromptString("Version No");
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(request.getParameter("currVersionNo"));
			}
			list.add(vObject);
			vObject = new PromptIdsVb();
			if (request.getParameter("templateName") != null) {
				vObject.setPromptType("TEXT");
				vObject.setPromptString("Template Name");
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(request.getParameter("templateName"));
			}
			list.add(vObject);
			vObject = new PromptIdsVb();
			if (request.getParameter("templateName") != null) {
				vObject.setMakerName(makerName);
				vObject.setPromptType("TEXT");
				vObject.setPromptString("Maker Name");
				vObject.setSelectedValue1(new PromptTreeVb());
				vObject.getSelectedValue1().setField1(makerName);
			}
			list.add(vObject);

		}
		return list;
	}

	public void downLoadTemplateDesignFile(HttpServletRequest request, HttpServletResponse response) {
		String tableName = "";
		try {
			TemplateNameVb templateNameVb = new TemplateNameVb();
			ServletRequestDataBinder binder = createBinder(request, templateNameVb);
			binder.bind(request);
			getTemplateDesignWb().getTemplateDesignDao().fetchMakerVerifierNames(templateNameVb);
			List<PromptIdsVb> prompts = genrateLiist(request, templateNameVb.getMakerName());
			if (request.getParameter("txtCurrVersionNo") != null)
				templateNameVb.setCurrVersionNo(request.getParameter("txtCurrVersionNo"));
			if (request.getParameter("mainVersionNo").equalsIgnoreCase(request.getParameter("currVersionNo"))) {
				tableName = "TEMPLATE_DESIGN";
			} else {
				tableName = "TEMPLATE_DESIGN_AD";
			}
			ExceptionCode exceptionCode = getTemplateDesignWb().downloadTemplateDesignFile(templateNameVb,
					SessionContextHolder.getContext().getVisionId(), prompts, tableName);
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
			logger.info("Export Exception " + e.getMessage());
			e.printStackTrace();
			return;
		}
	}

	public List<TemplateNameVb> genrateLiiist(HttpServletRequest request, TemplateNameVb vObjMain){
		List<TemplateNameVb> list = new ArrayList<TemplateNameVb>();
		TemplateNameVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new TemplateNameVb();
			if(request.getParameter("columnName"+i) != null)
				vObject.setColumnName(request.getParameter("columnName"+i));
			
			if(request.getParameter("txtCurrVersionNo") != null)
				vObject.setCurrVersionNo(request.getParameter("txtCurrVersionNo"));
			
			if(request.getParameter("columnDescription"+i) != null)
				vObject.setColumnDescription(request.getParameter("columnDescription"+i));
			
			if(request.getParameter("columnId"+i) != null)
				vObject.setColumnId(request.getParameter("columnId"+i).trim());			
			
			if(request.getParameter("dataType"+i) != null)
				vObject.setDataType(request.getParameter("dataType"+i).trim());	
			
			if(request.getParameter("charUsed"+i) != null)
				vObject.setCharUsed(request.getParameter("charUsed"+i).trim());	
			
			if(request.getParameter("dataLength"+i) != null)
				vObject.setDataLength(request.getParameter("dataLength"+i).trim());
			
			if(request.getParameter("dataScaling"+i) != null)
				vObject.setDataScaling(request.getParameter("dataScaling"+i).trim());
			
			if(request.getParameter("dataIndex"+i) != null)
				vObject.setDataIndex(request.getParameter("dataIndex"+i).trim());
			
			if(request.getParameter("guidelines"+i) != null)
				vObject.setGuidelines(request.getParameter("guidelines"+i).trim());
			
			if(request.getParameter("templateName") != null)
				vObject.setTemplateName(request.getParameter("templateName").trim());
		
/* 		if(request.getParameter("txtGuideLines"+i) != null)
					vObject.setGuidelines(request.getParameter("txtGuideLines"+i).trim());
		*/
			if(request.getParameter("mandatoryFlag"+i) != null)
				vObject.setMandatoryFlag(Integer.parseInt(request.getParameter("mandatoryFlag"+i).trim()));
			
			if(request.getParameter("defaultValues"+i) != null)
				vObject.setDefaultValues(request.getParameter("defaultValues"+i).trim());
			
			if(request.getParameter("dataSample"+i) != null)
				vObject.setDataSample(request.getParameter("dataSample"+i).trim());
			
			if(request.getParameter("effectiveDate"+i) != null)
				vObject.setEffectiveDate(request.getParameter("effectiveDate"+i).trim());
			
			if(request.getParameter("lstTemplateDesignStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTemplateDesignStatus"+i)))
					vObject.setTemplateDesignStatus(Integer.parseInt(request.getParameter("lstTemplateDesignStatus"+i)));
			
		
			/*if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));*/
			list.add(vObject);
		}
		return list;
	}
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}

	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
}