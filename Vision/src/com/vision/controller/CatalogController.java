package com.vision.controller;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.CatalogDao;
import com.vision.dao.CatalogScheduleReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CatalogVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.RCReportVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VcForQueryReportVb;
import com.vision.vb.VcForQueryVb;
import com.vision.wb.CatalogWb;
import com.vision.wb.MagnifierWb;

public class CatalogController extends MultiActionController{
	
	private CatalogWb catalogWb;
	private CatalogDao catalogDao;
	private MagnifierWb magnifierWb;
	private CatalogScheduleReportDao catalogScheduleReportDao;
	
	public CatalogDao getCatalogDao() {
		return catalogDao;
	}

	public void setCatalogDao(CatalogDao catalogDao) {
		this.catalogDao = catalogDao;
	}

	public CatalogWb getCatalogWb() {
		return catalogWb;
	}

	public void setCatalogWb(CatalogWb catalogWb) {
		this.catalogWb = catalogWb;
	}

	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}

	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("Catalog");
			ArrayList arrayList = getCatalogWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			
			ArrayList arrayList1 = (ArrayList) getCatalogWb().getCatalogDisplayPageLoadValues();
			session.setAttribute("catalogDisplayPageLoadValues", arrayList1);
			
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

	public ModelAndView catalogReport(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("CatalogDisplay");
			CatalogVb catalogVb=new CatalogVb();
			ServletRequestDataBinder binder = createBinder(request, catalogVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCatalogWb().getCatalogForEdit(catalogVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<RCReportFieldsVb> genrateLiist(HttpServletRequest request, List<RCReportFieldsVb> rCReportFieldsVb){
		List<RCReportFieldsVb> list = new ArrayList<RCReportFieldsVb>();
		RCReportFieldsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		if(recordCount>0){
			String[] tmpAlias = request.getParameterValues("tmpAlias[]");
			String[] tmpCatalogId = request.getParameterValues("tmpCatalogId[]");
			String[] tmpColDisplayType = request.getParameterValues("tmpColDisplayType[]");
			String[] tmpColName = request.getParameterValues("tmpColName[]");
			String[] tmpColType = request.getParameterValues("tmpColType[]");
			String[] tmpJoinCondition = request.getParameterValues("tmpJoinCondition[]");
			String[] tmpConditionOperator = request.getParameterValues("tmpConditionOperator[]");
			String[] tmpValue1 = request.getParameterValues("tmpValue1[]");
			String[] tmpValue2 = request.getParameterValues("tmpValue2[]");
			String[] tmpDisplayFlag = request.getParameterValues("tmpDisplayFlag[]");
			String[] tmpFormatType = request.getParameterValues("tmpFormatType[]");
			String[] tmpGroupBy = request.getParameterValues("tmpGroupBy[]");
			String[] tmpTableId = request.getParameterValues("tmpTableId[]");
			String[] tmpSortType = request.getParameterValues("tmpSortType[]");
			String[] tmpOperator = request.getParameterValues("tmpOperator[]");
			
			for(int i=0; i<recordCount ;i++){
				vObject = new RCReportFieldsVb();
				if(!"1".equalsIgnoreCase(tmpDisplayFlag[i])){
					tmpDisplayFlag[i]="N";
					vObject.setDisplayFlag(tmpDisplayFlag[i]);
				}
				if("1".equalsIgnoreCase(tmpGroupBy[i])){
					tmpGroupBy[i]="Y";
					vObject.setGroupBy(tmpGroupBy[i]);
				}
				if("null".equalsIgnoreCase(tmpJoinCondition[i])){
					tmpJoinCondition[i]=null;
					vObject.setJoinCondition(tmpJoinCondition[i]);
				}
				if("".equalsIgnoreCase(tmpFormatType[i]) || "null".equalsIgnoreCase(tmpFormatType[i])){
					tmpFormatType[i]="-1";
				}
				if("-1".equalsIgnoreCase(tmpConditionOperator[i])){
					tmpConditionOperator[i]="";
				}
				if("-1".equalsIgnoreCase(tmpSortType[i])){
					tmpSortType[i]="";
				}
				
				vObject.setAlias(tmpAlias[i]);
				vObject.setCatalogId(tmpCatalogId[i]);
				vObject.setColDisplayType(tmpColDisplayType[i]);
				vObject.setColName(tmpColName[i]);
				vObject.setColType(tmpColType[i]);
				vObject.setJoinCondition(tmpJoinCondition[i]);
				vObject.setOperator(tmpConditionOperator[i]);
				vObject.setValue1(tmpValue1[i]);
				vObject.setValue2(tmpValue2[i]);
				vObject.setFormatType(Integer.parseInt(tmpFormatType[i]));
				vObject.setTabelId(tmpTableId[i]);
				vObject.setSortType(tmpSortType[i]);
				vObject.setConditionOperator(tmpOperator[i]);
				list.add(vObject);
			}
		}
			return list;
	}
				
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogPromptDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(rcReportVb.getCatalogueId())){
				modelAndView.addObject("promptsReportPageLoadValues", "Error");
				return modelAndView;
			}else{
				modelAndView.addObject("promptsReportPageLoadValues", "");
			}
			List<RCReportFieldsVb> rCReportFieldsVb = null;
			rCReportFieldsVb = genrateLiist(request, rCReportFieldsVb);
			rcReportVb.setReportFields(rCReportFieldsVb);
			List<PromptIdsVb> prompts = new ArrayList<PromptIdsVb>();
			String[] colTypebasket=null;
			ExceptionCode exceptionCode = getCatalogWb().getCatalogReportData(rcReportVb, prompts,"add",colTypebasket);
			exceptionCode.setActionType("SaveReport");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			List<RCReportFieldsVb> rCReportFieldsVb = null;
			rCReportFieldsVb = genrateLiist(request, rCReportFieldsVb);
			rcReportVb.setReportFields(rCReportFieldsVb);
			CatalogVb catalogVb=new CatalogVb();
			ServletRequestDataBinder binder1 = createBinder(request, catalogVb);
			binder1.bind(request);
			ExceptionCode exceptionCode = getCatalogWb().saveReport(rcReportVb);
			exceptionCode.setActionType("SaveReport");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView execute(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			List<RCReportFieldsVb> rCReportFieldsVb = null;
			rCReportFieldsVb = genrateLiistShareRepFields(request,rCReportFieldsVb,"execute");
			rcReportVb.setReportFields(rCReportFieldsVb);
			List<PromptIdsVb> prompts = new ArrayList<PromptIdsVb>();
			
			int countRepColType =0;
			if(request.getParameterValues("countRepColType")!=null){
				countRepColType = Integer.parseInt(request.getParameter("countRepColType"));
			}
			String[] colTypebasket=null;
			if(countRepColType >0){
				 colTypebasket=new String[countRepColType];
				if(request.getParameterValues("colTypebasket[]")!=null){
					colTypebasket = request.getParameterValues("colTypebasket[]");
				}
			}
			ExceptionCode exceptionCode = getCatalogWb().getCatalogReportData(rcReportVb, prompts,"execute",colTypebasket);
			HttpSession session = request.getSession();
			if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION)
				session.setAttribute("pageLoadValues", exceptionCode);
			exceptionCode.setActionType("ExecuteReport");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogLoadPop");
			CatalogVb catalogVb=new CatalogVb();
			ServletRequestDataBinder binder = createBinder(request, catalogVb);
			binder.bind(request);
			String searchValue="";
			if(request.getParameterValues("searchValue")!=null){
				 searchValue = request.getParameter("searchValue").toString();
			}
			catalogVb.setVerifierName(searchValue);
			ExceptionCode exceptionCode = getCatalogWb().getReportsForCatalog(catalogVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogDeletePop");
			CatalogVb catalogVb=new CatalogVb();
			ServletRequestDataBinder binder = createBinder(request, catalogVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCatalogWb().getReportsForCatalog(catalogVb);
			exceptionCode.setErrorMsg("");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogDeletePop");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			CatalogVb catalogVb=new CatalogVb();
			ServletRequestDataBinder binder1 = createBinder(request, catalogVb);
			binder1.bind(request);
			ExceptionCode exceptionCode1 = getCatalogWb().deleteReport(rcReportVb);
			ExceptionCode exceptionCode = getCatalogWb().getReportsForCatalog(catalogVb);
			exceptionCode.setErrorMsg(exceptionCode1.getErrorMsg());
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView user(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("CatalogSharePop");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(magnifierResultVb.getQuery().contains("LIKE ___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("LIKE ___", "LIKE '%"));
			}
			if(magnifierResultVb.getQuery().contains("LIKE") && magnifierResultVb.getQuery().contains("---!")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---!", "%'"));	
			}
			if(magnifierResultVb.getQuery().contains("___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'"));
			}
			if(magnifierResultVb.getQuery().contains("---")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---", "'"));
			}
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView share(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CatalogSharePop");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			List<RCReportFieldsVb> rCReportFieldsVb = null;
			rCReportFieldsVb = genrateLiistShareRepFields(request, rCReportFieldsVb, "share");
			rcReportVb.setReportFields(rCReportFieldsVb);
			ExceptionCode exceptionCode = getCatalogWb().shareReport(rcReportVb, genrateLiistShare(request));
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public void getCsvListExport(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null; 
		try{
			modelAndView = new ModelAndView("CatalogDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder1 = createBinder(request, reportsWriterVb);
			binder1.bind(request);

			HttpSession session = request.getSession();
			if(session.getAttribute("pageLoadValues")!=null)
				exceptionCode = (ExceptionCode)session.getAttribute("pageLoadValues");
			
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCode.getRequest();
			rcReportVb = (RCReportVb)exceptionCode.getOtherInfo();
			if(ValidationUtil.isValid(reportsWriterVb.getReportId())){
				rcReportVb.setReportId(reportsWriterVb.getReportId());
				int currentUserId = SessionContextHolder.getContext().getVisionId();
				rcReportVb.setReportName(reportsWriterVb.getReportId()+"_"+currentUserId);
			}
			
			ExceptionCode exceptionCodeTemp = getCatalogWb().exportListDataToCSV(columnHeaders, rcReportVb);
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch (Exception e) {
			return;
		}
	}
	
	public void getXlsListExport(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null; 
		try{
			
			modelAndView = new ModelAndView("CatalogDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder1 = createBinder(request, reportsWriterVb);
			binder1.bind(request);
			
			HttpSession session = request.getSession();
			if(session.getAttribute("pageLoadValues")!=null)
				exceptionCode = (ExceptionCode)session.getAttribute("pageLoadValues");
			
			List<ColumnHeadersVb> columnHeaders = (List<ColumnHeadersVb>) exceptionCode.getRequest();
			rcReportVb = (RCReportVb)exceptionCode.getOtherInfo();
			String data=null;
			if(ValidationUtil.isValid(reportsWriterVb.getReportId())){
				rcReportVb.setReportId(reportsWriterVb.getReportId());
				int currentUserId = SessionContextHolder.getContext().getVisionId();
				rcReportVb.setReportName(reportsWriterVb.getReportId()+"_"+currentUserId);
			}
	
			ExceptionCode exceptionCodeTemp = getCatalogWb().listExportToXls(data,columnHeaders, rcReportVb);
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch (Exception e) {
			response.setStatus(404);
			return;
		}
	}
	
	public List<String> genrateLiistShare(HttpServletRequest request){
		List<String> list = new ArrayList<String>();
		CatalogVb vObject;

		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CatalogVb();
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
					if(request.getParameter("txtUserId"+i) != null){
						list.add(request.getParameter("txtUserId"+i));
					}
				}
			}
		}
		return list;
	}
	
	public List<RCReportFieldsVb> genrateLiistShareRepFields(HttpServletRequest request, List<RCReportFieldsVb> rCReportFieldsVb,String action){
		List<RCReportFieldsVb> list = new ArrayList<RCReportFieldsVb>();
		RCReportFieldsVb vObject;
		
		int recordCount = Integer.parseInt(request.getParameter("countRepFields"));
		if(recordCount>0){
	
			String[] tmpColName=new String[recordCount];
			if( request.getParameterValues("reptmpColName[]")!=null){
				 tmpColName = request.getParameterValues("reptmpColName[]");
			}
			String[] tmpreportId=new String[recordCount];
			if( request.getParameterValues("reptmpreportId[]")!=null){
				 tmpreportId = request.getParameterValues("reptmpreportId[]");
			}
			String[] reptmpCatalogId=new String[recordCount];
			if( request.getParameterValues("reptmpCatalogId[]")!=null){
				 reptmpCatalogId = request.getParameterValues("reptmpCatalogId[]");
			}
			String[] reptmpuserId=new String[recordCount];
			if( request.getParameterValues("reptmpuserId[]")!=null){
				reptmpuserId = request.getParameterValues("reptmpuserId[]");
			}
			String[] reptmpSortType=new String[recordCount];
			if( request.getParameterValues("reptmpSortType[]")!=null){
				reptmpSortType = request.getParameterValues("reptmpSortType[]");
			}	
			String[] reptmpDisplayFlag=new String[recordCount];
			if( request.getParameterValues("reptmpDisplayFlag[]")!=null){
				reptmpDisplayFlag = request.getParameterValues("reptmpDisplayFlag[]");
			}
			String[] reptmpGroupBy=new String[recordCount];
			if( request.getParameterValues("reptmpGroupBy[]")!=null){
				 reptmpGroupBy = request.getParameterValues("reptmpGroupBy[]");
			}
			String[] reptmpColDisplayType=new String[recordCount];
			if( request.getParameterValues("reptmpColDisplayType[]")!=null){
				reptmpColDisplayType = request.getParameterValues("reptmpColDisplayType[]");
			}
			String[] reptmptableId=new String[recordCount];
			if( request.getParameterValues("reptmptableId[]")!=null){
				reptmptableId = request.getParameterValues("reptmptableId[]");
			}
			String[] reptmpcolId=new String[recordCount];
			if( request.getParameterValues("reptmpcolId[]")!=null){
				reptmpcolId = request.getParameterValues("reptmpcolId[]");
			}
			String[] reptmpalias=new String[recordCount];
			if( request.getParameterValues("reptmpalias[]")!=null){
				reptmpalias = request.getParameterValues("reptmpalias[]");
			}
			String[] reptmpvalue1=new String[recordCount];
			if( request.getParameterValues("reptmpvalue1[]")!=null){
				reptmpvalue1 = request.getParameterValues("reptmpvalue1[]");
			}
			String[] reptmpvalue2=new String[recordCount];
			if( request.getParameterValues("reptmpvalue2[]")!=null){
				reptmpvalue2 = request.getParameterValues("reptmpvalue2[]");
			}
			String[] reptmpoperator=new String[recordCount];
			if( request.getParameterValues("reptmpoperator[]")!=null){
				reptmpoperator = request.getParameterValues("reptmpoperator[]");
			}
			String[] reptmpconoperator=new String[recordCount];
			if( request.getParameterValues("reptmpconoperator[]")!=null){
				reptmpconoperator = request.getParameterValues("reptmpconoperator[]");
			}
			String[] reptmpagfun=new String[recordCount];
			if( request.getParameterValues("reptmpagfun[]")!=null){
				reptmpagfun = request.getParameterValues("reptmpagfun[]");
			}
			String[] tmpColType=new String[recordCount];
			if( request.getParameterValues("reptmpcolType[]")!=null){
				tmpColType = request.getParameterValues("reptmpcolType[]");
			}
			String[] tmpJoinCondition=new String[recordCount];
			if( request.getParameterValues("reptmpjoinCnd[]")!=null){
				tmpJoinCondition = request.getParameterValues("reptmpjoinCnd[]");
			}
			String[] tmpFormatType=new String[recordCount];
			if( request.getParameterValues("reptmpforType[]")!=null){
				tmpFormatType = request.getParameterValues("reptmpforType[]");
			}

			for(int i=0; i<recordCount ;i++){
				vObject = new RCReportFieldsVb();
				if(tmpColName.length == recordCount && tmpColName[i] != null){
					vObject.setColName(tmpColName[i]);
				}
				if(tmpreportId.length == recordCount && tmpreportId[i] != null){
					vObject.setReportId(tmpreportId[i]);
				}
				if(reptmpCatalogId.length == recordCount && reptmpCatalogId[i] != null){
					vObject.setCatalogId(reptmpCatalogId[i]);
				}
				if(reptmpuserId.length == recordCount && reptmpuserId[i] != null){
					vObject.setUserId(reptmpuserId[i]);
				}
				if(reptmpSortType.length == recordCount && reptmpSortType[i] != null){
					vObject.setSortType(reptmpSortType[i]);
				}
				if(reptmpDisplayFlag.length == recordCount && reptmpDisplayFlag[i] != null){
					vObject.setDisplayFlag(reptmpDisplayFlag[i]);
				}
				if(reptmpGroupBy.length == recordCount && reptmpGroupBy[i] != null){
					vObject.setGroupBy(reptmpGroupBy[i]);
				}
				if(reptmpColDisplayType.length == recordCount && reptmpColDisplayType[i] != null){
					vObject.setColDisplayType(reptmpColDisplayType[i]);
				}
				if(reptmptableId.length == recordCount && reptmptableId[i] != null){
					vObject.setTabelId(reptmptableId[i]);
				}
				if(reptmpcolId.length == recordCount && reptmpcolId[i] != null){
					vObject.setColId(reptmpcolId[i]);
				}
				if(reptmpalias.length == recordCount && reptmpalias[i] != null){
					vObject.setAlias(reptmpalias[i]);
				}
				if(reptmpvalue1.length == recordCount && reptmpvalue1[i] != null){
					vObject.setValue1(reptmpvalue1[i]);
				}
				if(reptmpvalue2.length == recordCount && reptmpvalue2[i] != null){
					vObject.setValue2(reptmpvalue2[i]);
				}
				if(reptmpoperator.length == recordCount && reptmpoperator[i] != null){
					vObject.setOperator(reptmpoperator[i]);
				}
				if(reptmpconoperator.length == recordCount && reptmpconoperator[i] != null){
					vObject.setConditionOperator(reptmpconoperator[i]);
				}
				if(reptmpagfun.length == recordCount && reptmpagfun[i] != null){
					vObject.setAggFunction(reptmpagfun[i]);
				}
				if(tmpColType.length == recordCount && tmpColType[i] != null){
					vObject.setColType(tmpColType[i]);
				}
				if(tmpJoinCondition.length == recordCount && tmpJoinCondition[i] != null){
					vObject.setJoinCondition(tmpJoinCondition[i]);
				}
				if(tmpFormatType.length == recordCount && tmpFormatType[i] != null){
					vObject.setFormatType(Integer.parseInt(tmpFormatType[i]));
				}
				if("null".equalsIgnoreCase(tmpJoinCondition[i])){
					tmpJoinCondition[i]=null;
					vObject.setJoinCondition(tmpJoinCondition[i]);
				}
				/*if("share".equalsIgnoreCase(action)){
					if(request.getParameter("chk"+i)!=null){
						if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
							vObject.setChecked(true);
							list.add(vObject);
						}
					}
				}else{
					list.add(vObject);
				}*/
				list.add(vObject);
			}
		}
			return list;
	}
	
	public ModelAndView edit(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String strResult = "";
		try{
			modelAndView = new ModelAndView("CatalogDisplay");
			RCReportVb rcReportVb=new RCReportVb();
			ServletRequestDataBinder binder = createBinder(request, rcReportVb);
			binder.bind(request);
			List<PromptIdsVb> rCReportFieldsVb = null;
			String[] colTypebasket=null;
			ExceptionCode exceptionCode = getCatalogWb().getCatalogReportData(rcReportVb, rCReportFieldsVb,"edit",colTypebasket);
			exceptionCode.setActionType("EditReport");
			strResult = exceptionCode.getErrorMsg();
			strResult = strResult.replace("'", "");
			strResult = strResult.replace('"', ' ');
			strResult = strResult.replaceAll("  ", "");
			strResult = strResult.trim();
			if(exceptionCode.getErrorCode() == 1){
				exceptionCode.setErrorMsg("");
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView getCatalogSchedule(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  ExceptionCode exceptionCode = null;
		  ArrayList<Integer> arrayList =new ArrayList<Integer>();
		  try{
			  int burstCnt =0;
			  int rsScheduleCnt = 0;
			  HttpSession session = request.getSession();
			   modelAndView = new ModelAndView("CatalogSchedulePop");
			   ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			   ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			   binder.bind(request);
			   exceptionCode = getCatalogWb().getCatalogScheduleListResults(scheduleReportVb);
//			   burstCnt =getScheduleReportWb().getburstCount(scheduleReportVb);
//			   rsScheduleCnt =getScheduleReportWb().getRsCount(scheduleReportVb);
			   List<ScheduleReportVb> seqNumberlst = getCatalogScheduleReportDao().getCatLogScheduleList(scheduleReportVb);
			   if(seqNumberlst !=null && seqNumberlst.size()>0)
				   rsScheduleCnt = seqNumberlst.size();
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

	public ModelAndView getCataogSchduleReportSuccess(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try{
			modelAndView = new ModelAndView("CatalogSchedulePop");
			ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			ServletRequestDataBinder binder = createBinder(request, scheduleReportVb);
			binder.bind(request);
			if("Y".equalsIgnoreCase(scheduleReportVb.getNewFlag())){
				if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
					scheduleReportVb.setEmailTo("");
				}else{
					scheduleReportVb.setBurstId("");
				}	
					exceptionCode = getCatalogScheduleReportDao().doInsertCatalogApprRecord(scheduleReportVb);
			}else{
				 if("Y".equalsIgnoreCase(scheduleReportVb.getBurstFlag())){
					 scheduleReportVb.setEmailTo(""); 
				 }else{
					 scheduleReportVb.setBurstId("");
				 }
				 exceptionCode = getCatalogScheduleReportDao().doUodateCatalogApprRecord(scheduleReportVb);
			}
			List<ScheduleReportVb> seqNumberlst = getCatalogScheduleReportDao().getCatLogScheduleList(scheduleReportVb);
			exceptionCode.setRequest(seqNumberlst);
			modelAndView.addObject("ScheduleReportException", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView getVcMagnifierPop(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		CatalogVb vcForQueryVb =new CatalogVb();
		ArrayList<Object> hashValue = new ArrayList<Object>();
		ArrayList<Object> hashListValue = new ArrayList<Object>();
		HttpSession session = request.getSession();
		try{
			modelAndView = new ModelAndView("VcMultiSelectMag");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, vcForQueryVb);
			binder1.bind(request);
			String CurrentMagnifier =request.getParameter("txtMagArg");
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
				magnifierResultVb.setNumberOfCols(2);
			}
			String curMag =request.getParameter("curMag");
			if(ValidationUtil.isValid(curMag)){
				exceptionCode.setActionType(curMag);
			}else{
				exceptionCode.setActionType(CurrentMagnifier);
			}
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				if(magnifierResultVb.getQuery().contains("LIKE ___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("LIKE ___", "LIKE UPPER('%"));
				}
				if(magnifierResultVb.getQuery().contains("LIKE") && magnifierResultVb.getQuery().contains("---!")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---!", "%')"));	
				}
				if(magnifierResultVb.getQuery().contains("___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'"));
				}
				if(magnifierResultVb.getQuery().contains("---")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---", "'"));
				}
			}
			
			String search  = "order by";
			if ( magnifierResultVb.getQuery().toUpperCase().indexOf(search.toUpperCase()) != -1 ) {
			} else {
				magnifierResultVb.setQuery("SELECT ID, DESCRIPTION FROM ("+magnifierResultVb.getQuery()+" ) T ORDER BY ID");
			}
				//List<MagnifierResultVb> queryList = getMagnifierWb().VcGetMultiSelectQuery(vcForQueryVb,magnifierResultVb,dbScript,hashArr,hashValArr);
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			//exceptionCode = getCatalogWb().getCatalogMagListResults(magnifierResultVb);
			
				magnifierResultVb.setQuery(magnifierResultVb.getQuery());
			
			String txtMagnifierCurrentPage =request.getParameter("txtMagnifierCurrentPage");
			if(ValidationUtil.isValid(txtMagnifierCurrentPage)){
				magnifierResultVb.setCurrentPage(Integer.parseInt(txtMagnifierCurrentPage));
			}
			String txtMagnifierInternalStatus =request.getParameter("txtMagnifierInternalStatus");
			if(ValidationUtil.isValid(txtMagnifierInternalStatus)){
				magnifierResultVb.setInternalStatus(Integer.parseInt(txtMagnifierInternalStatus));
			}
			
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			//magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setResponse(queryList);
			exceptionCode.setOtherInfo(magnifierResultVb);
			//exceptionCode.setActionType(CurrentMagnifier);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView getVcDropDown(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		VcForQueryVb vcForQueryVb =new VcForQueryVb();
		ArrayList<Object> hashValue = new ArrayList<Object>();
		ArrayList<Object> hashListValue = new ArrayList<Object>();
		HttpSession session = request.getSession(); 
		try{
			modelAndView = new ModelAndView("VcDropDown");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, vcForQueryVb);
			binder1.bind(request);
			String CurrentMagnifier =request.getParameter("txtMagArg");
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
				session.setAttribute("MagnifierVb", magnifierResultVb);
			}
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
				magnifierResultVb.setNumberOfCols(2);
			}
			String search  = "order by";
			if ( magnifierResultVb.getQuery().toUpperCase().indexOf(search.toUpperCase()) != -1 ) {
			} else {
				magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" ORDER BY ID");
			}
				//List<MagnifierResultVb> queryList = getMagnifierWb().VcGetMultiSelectQuery(vcForQueryVb,magnifierResultVb,dbScript,hashArr,hashValArr);
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			//exceptionCode = getCatalogWb().getCatalogMagListResults(magnifierResultVb);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setActionType(CurrentMagnifier);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		
			//List<MagnifierResultVb> queryList = getCatalogWb().getMagQueryPopupResults(magnifierResultVb);
			
//				String decodedHashScript ="";
//				
//				if(request.getParameter("hashScriptFormation") !=null){
//					decodedHashScript =URLDecoder.decode(request.getParameter("hashScriptFormation"),"UTF-8");
//				}
//				
//				if(request.getParameterValues("hashArr[]") == null && request.getParameterValues("hashValArr[]") == null){
//					List<VcForQueryVb> hashlist =getVcForQueryWb().getVcForQueryDao().getVcQueryId(magnifierResultVb);
//					if(hashlist.size() > 0 &&  hashlist !=null){
//						vcForQueryVb =(VcForQueryVb)hashlist.get(0);
//					}
//					exceptionCode = getVcForQueryWb().formHashList(vcForQueryVb);				
//					int result =(Integer)exceptionCode.getResponse();
//					if(result !=0){
//						if(ValidationUtil.isValid(request.getParameter("hashDropScript"))){
//							ArrayList<Object> hashScpt =new ArrayList<Object>();
//							 Pattern patternReplace = Pattern.compile("\\{(.*?):#");
//							 Matcher matcherReplace = patternReplace.matcher(request.getParameter("hashDropScript"));
//							 while (matcherReplace.find()){
//								 hashScpt.add(matcherReplace.group(1).toString());
//							 }
//							 hashListValue.add(hashScpt);
//							 for(Object hasObj :hashScpt){
//								 hashValue.add(getVcForQueryWb().getVcForQueryDao().getScriptValue(request.getParameter("hashDropScript"),hasObj.toString())); 
//							 }
//							 hashListValue.add(hashValue);
//						}
//						modelAndView = new ModelAndView("VcDropQueriesHashPop");
//						modelAndView.addObject("ExcCodeForDropHashList", exceptionCode);
//						modelAndView.addObject("HashListDropvalue", hashListValue);
//						return  modelAndView;
//					}	
//				}
//				// logic multipleSelect magnifier  //
//				magnifierResultVb =(MagnifierResultVb) session.getAttribute("MagnifierVb");
//				magnifierResultVb.setColumnSeven(decodedHashScript);
//				session.removeAttribute("MagnifierVb");
//				String dbScript = getVcForQueryWb().getDbScript(vcForQueryVb.getDatabaseConnectivityDetails());
//				String[] hashArr = request.getParameterValues("hashArr[]");
//				String[] hashValArr = request.getParameterValues("hashValArr[]");
//				 
//						
//				List<MagnifierResultVb> queryList = getMagnifierWb().VcGetMultiSelectQuery(vcForQueryVb,magnifierResultVb,dbScript,hashArr,hashValArr);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView getHashList(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VcForQueryExeHashPop");
			VcForQueryReportVb vcForQueryReportVb=new VcForQueryReportVb();
			ServletRequestDataBinder binder = createBinder(request, vcForQueryReportVb);
			binder.bind(request);
			String executionType = request.getParameter("executionType");
			//exceptionCode = getVcForQueryWb().formHashListForExecutionQuery(vcForQueryReportVb);
			modelAndView.addObject("ExcCodeForHashList", exceptionCode);
			modelAndView.addObject("CatalogExecutionType", executionType);
			return modelAndView;
		}catch(Exception e){
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView returnJoinCondition(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VcForQueryDisplay");
			VcForQueryReportVb vcForQueryReportVb=new VcForQueryReportVb();
			ServletRequestDataBinder binder = createBinder(request, vcForQueryReportVb);
			binder.bind(request);
			String[] uniqueTableIdArray = request.getParameterValues("uniqueTableIdArr[]");
//			vcForQueryReportVb.setBaseTableId(getVcForQueryWb().getVcForQueryDao().returnBaseTableId(vcForQueryReportVb.getCatalogueId()));
//			ExceptionCode exceptionCode = getVcForQueryWb().returnJoinCondition(vcForQueryReportVb, uniqueTableIdArray);
//			exceptionCode.setActionType("SqlJoinFormation");
//			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;	
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public CatalogScheduleReportDao getCatalogScheduleReportDao() {
		return catalogScheduleReportDao;
	}

	public void setCatalogScheduleReportDao(CatalogScheduleReportDao catalogScheduleReportDao) {
		this.catalogScheduleReportDao = catalogScheduleReportDao;
	}
}