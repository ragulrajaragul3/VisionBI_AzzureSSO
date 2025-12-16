package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.FinMthMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.CommonVb;
import com.vision.vb.CurrenciesVb;
import com.vision.vb.FinAdjDetailsVb;
import com.vision.vb.FinAdjHeadersVb;
import com.vision.vb.FinAdjOffsetsVb;
import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.FinMthBalancesVb;
import com.vision.vb.FinMthMappingsVb;
import com.vision.vb.GLCodesVb;
import com.vision.vb.KpiRatingTemplateVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.PoolRatesVb;
import com.vision.wb.FinAdjHeadersWb;
import com.vision.wb.FinAdjPostingsWb;
import com.vision.wb.FinAdjPostingsViewWb;

public class FinAdjHeaderController extends MultiActionController {
	private FinAdjHeadersWb finAdjHeadersWb;
	private FinAdjPostingsWb finAdjPostingsWb;
	private FinAdjPostingsViewWb finAdjPostingsViewWb;

	public FinAdjPostingsWb getFinAdjPostingsWb() {
		return finAdjPostingsWb;
	}

	public void setFinAdjPostingsWb(FinAdjPostingsWb finAdjPostingsWb) {
		this.finAdjPostingsWb = finAdjPostingsWb;
	}

	public FinAdjHeadersWb getFinAdjHeadersWb() {
		return finAdjHeadersWb;
	}

	public void setFinAdjHeadersWb(FinAdjHeadersWb finAdjHeadersWb) {
		this.finAdjHeadersWb = finAdjHeadersWb;
	}

	public FinAdjPostingsViewWb getFinAdjPostingsViewWb() {
		return finAdjPostingsViewWb;
	}

	public void setFinAdjPostingsViewWb(
			FinAdjPostingsViewWb finAdjPostingsViewWb) {
		this.finAdjPostingsViewWb = finAdjPostingsViewWb;
	}

	List<FinAdjDetailsVb> finAdjDetailsList = new ArrayList<FinAdjDetailsVb>();

	public ModelAndView add(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,
					finAdjHeadersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().insertRecord(
					finAdjHeadersVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView modify(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			finAdjDetailsList = generateDetailsList(request, finAdjHeadersVb);
			finAdjHeadersVb.setFinAdjDetailsList(finAdjDetailsList);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().modifyRecord(finAdjHeadersVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView delete(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().deleteHeaderRecord(finAdjHeadersVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView deleteDetailPosting(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			finAdjHeadersVb.setFinAdjDetailsList(generateDetailsList(request, finAdjHeadersVb));
			ExceptionCode exceptionCode = getFinAdjHeadersWb().deleteDetailPostingRecord(finAdjHeadersVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView deleteHeaderDetailPosting(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			finAdjHeadersVb.setFinAdjDetailsList(generateDetailsList(request, finAdjHeadersVb));
			ExceptionCode exceptionCode = getFinAdjHeadersWb().deleteHeaderDetailPostingRecord(finAdjHeadersVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeadersPop1");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,
					finAdjHeadersVb);
			binder.bind(request);
			session.setAttribute("sesCountry", finAdjHeadersVb.getCountry());
			session.setAttribute("sesLeBook", finAdjHeadersVb.getLeBook());
			session.setAttribute("sesYearMonth", finAdjHeadersVb.getYearMonth());
			session.setAttribute("sesAdjSource",finAdjHeadersVb.getAdjSource());
			session.setAttribute("sesAdjRef",finAdjHeadersVb.getAdjReference());
			List<FinAdjHeadersVb> queryList = getFinAdjHeadersWb()
					.getQueryPopupResults(finAdjHeadersVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", "" + length);
			modelAndView.addObject("queryPopupList", queryList);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView queryResults(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(finAdjHeadersVb.getCountry())){
				if(ValidationUtil.isValid(session.getAttribute("sesCountry")))
					finAdjHeadersVb.setCountry((String)session.getAttribute("sesCountry"));
				if(ValidationUtil.isValid(session.getAttribute("sesLeBook")))
					finAdjHeadersVb.setLeBook((String)session.getAttribute("sesLeBook"));
				if(ValidationUtil.isValid(session.getAttribute("sesYearMonth")))
					finAdjHeadersVb.setYearMonth((String)session.getAttribute("sesYearMonth"));
				if(ValidationUtil.isValid(session.getAttribute("sesAdjSource")))
					finAdjHeadersVb.setAdjSource((String)session.getAttribute("sesAdjSource"));
				if(ValidationUtil.isValid(session.getAttribute("sesAdjRef")))	
					finAdjHeadersVb.setAdjReference((String)session.getAttribute("sesAdjRef"));
			}
			ExceptionCode exceptionCode = getFinAdjHeadersWb().getQueryResults(finAdjHeadersVb);
			session.setAttribute("updatePosting", exceptionCode);
			if (request.getSession().getAttribute("QueryPopupResult") != null)
				request.getSession().setAttribute("QueryPopupResult",
						request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);

			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView queryViewPopup(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {

			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeadersViewPop1");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			FinAdjDetailsVb finAdjDetailsVb = new FinAdjDetailsVb();
			ServletRequestDataBinder binder1 = createBinder(request,finAdjDetailsVb);
			binder1.bind(request);
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp = getFinAdjPostingsViewWb().getQueryResults(
					finAdjPostingsVb);
			exceptionCodeTemp.setRequest(finAdjPostingsVb.getCurrentPage());
			exceptionCodeTemp.setResponse(finAdjDetailsVb);
			modelAndView.addObject("ExceptionCode", exceptionCodeTemp);

			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	//When Click on Update Posting Button 
	public ModelAndView isUpdatePosting(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			String actionTypeTmp =  "Clear"; 
			FinAdjHeadersVb sessionHeader = new FinAdjHeadersVb();
			sessionHeader = null;
			ExceptionCode exceptionCode1 = new ExceptionCode();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjHeadersVb);
			binder.bind(request);
			/*exceptionCode1 = (ExceptionCode) session.getAttribute("updatePosting");*/
			exceptionCode1 = getFinAdjHeadersWb().getQueryResults(finAdjHeadersVb);
			if(exceptionCode1 != null && exceptionCode1.getErrorCode() != 41){
				sessionHeader = (FinAdjHeadersVb)exceptionCode1.getOtherInfo();
				/*sessionHeader.setFinAdjDetailsList((List<FinAdjDetailsVb>)exceptionCode1.getResponse());*/
				actionTypeTmp = "QueryResults";
			}
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setResponse(sessionHeader);
			if(exceptionCodeTemp.getResponse() != null){
				finAdjHeadersVb.setNewRecordFlag("N"); 
			}
			exceptionCodeTemp.setRequest(finAdjHeadersVb);
			exceptionCodeTemp.setErrorMsg(actionTypeTmp);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().isUpdateRequired(exceptionCodeTemp);
			exceptionCode.setResponse("FinAdjPostings");
			if(exceptionCode.getErrorCode() == 1){
				exceptionCode.setActionType("Add Posting");
			}else{
				exceptionCode.setActionType(exceptionCode.getErrorMsg());
			}
			modelAndView.addObject("UpdatePostingExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	//Fin Adj Postings Window Open
	public ModelAndView queryUpdatePosting(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			ArrayList list = getFinAdjPostingsWb().getPageLoadValues(finAdjPostingsVb);
			list.add(finAdjPostingsVb);
			session.setAttribute("pageLoadValuesPosting", list);
			ArrayList list1 = getFinAdjPostingsWb().getPeriodControlData(finAdjPostingsVb.getYearMonth());
			session.setAttribute("pageLoadValuesPeriodControlData", list1);
			return modelAndView; 
		} catch (Exception e) {
			return modelAndView;
		}
	}
	/*While Click on Search in Fin Adj Postings Window*/ 
	public ModelAndView search(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			ArrayList arrLocal = new ArrayList();	
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjPostingsSearch");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			ArrayList recType = getFinAdjPostingsWb().getPageLoadValues(finAdjPostingsVb);
			arrLocal.add(recType);
			arrLocal.add(finAdjPostingsVb);
			modelAndView.addObject("pageLoadValuesSearch", arrLocal);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	/*While Click on Retrieve in Fin Adj Postings Window*/
	public ModelAndView retrieve(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			ArrayList arrLocal = new ArrayList();	
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjPostingsRetrieve");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			ArrayList recType = getFinAdjPostingsWb().getPageLoadValues(finAdjPostingsVb);
			arrLocal.add(recType);
			arrLocal.add(finAdjPostingsVb);
			modelAndView.addObject("pageLoadValuesRetrve", arrLocal);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaders");
			ArrayList arrayList = getFinAdjHeadersWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			if (request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup",
						request.getParameter("selectedMenuGroup"));

			if (request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu",
						request.getParameter("selectedChildMenu"));

			if (request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName",
						request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			session.getAttribute("updatePosting");
			session.removeAttribute("updatePosting");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView clear(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,
					finAdjHeadersVb);
			binder.bind(request);
			session.removeAttribute("updatePosting");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView loadSelectLang(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request,
					finAdjHeadersVb);
			binder.bind(request);
			modelAndView = new ModelAndView("FinAdjHeaders");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	//While Click on Query in Fin Adj Postings-Search
	public ModelAndView postingSearch(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			String strMapSearch = "NO";
			String offsetRecordType = "";
			modelAndView = new ModelAndView("FinAdjPostingsSearch");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,
					finAdjPostingsVb);
			binder.bind(request);
			if(request.getParameter("offsetrecordType") != null){
				offsetRecordType = request.getParameter("offsetrecordType");
			}
			FinMthMappingsVb finMthMappingsVb = new FinMthMappingsVb();
			ServletRequestDataBinder binder1 = createBinder(request,finMthMappingsVb);
			binder1.bind(request);
			if(ValidationUtil.isValid(finMthMappingsVb.getFrlLineBs())){
				strMapSearch = "YES";
			}
			FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
			finMthBalancesVb.setCurrentPage(finAdjPostingsVb.getCurrentPage());
			finAdjPostingsVb.setFinMthMappings(finMthMappingsVb);
			finAdjPostingsVb.setFinMthBalances(finMthBalancesVb);
			finAdjPostingsVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getQueryResults(finAdjPostingsVb, offsetRecordType,strMapSearch);
			exceptionCode.setActionType("QueryResultsSearch");
			exceptionCode.setRequest(finMthMappingsVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	//While Click on Query in Fin Adj Postings-Retrieve
	public ModelAndView postingRetrive(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjPostingsRetrieve");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			finAdjPostingsVb.setMaxRecords(20);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getQueryRetrieveResults(finAdjPostingsVb, "");
			exceptionCode.setOtherInfo(finAdjPostingsVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView savePostingRecord(HttpServletRequest request,
			HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb vObjAdj = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,vObjAdj);
			binder.bind(request);
			List listBalances = null;
			if(session.getAttribute("finAdjBalance")!=null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalance");
			}
			if(session.getAttribute("finAdjBalanceRetrieve") != null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalanceRetrieve");
			}
			FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
			ServletRequestDataBinder binder1 = createBinder(request,finAdjHeadersVb);
			binder1.bind(request);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().saveRecord(vObjAdj);
			exceptionCode.setActionType("Save");
			exceptionCode.setResponse(listBalances);
			exceptionCode.setRequest(vObjAdj);
			if(exceptionCode.getOtherInfo()==null){
				exceptionCode.setOtherInfo(finAdjHeadersVb);
			}
			modelAndView.addObject("ExceptionCodeSave", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	//While Selecting the Record in Fin Adj Posting Search PopUp.
	public ModelAndView selectedSearch(HttpServletRequest request,
			HttpServletResponse response) {
			ModelAndView modelAndView = null;
		try {
			String completeSequenceFM="";
			ExceptionCode exceptionCode = new ExceptionCode();
			FinAdjPostingsVb finAdjVb = new FinAdjPostingsVb();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			String moveOperation =request.getParameter("txtMoveOperation");
			if(!ValidationUtil.isValid(moveOperation)){
				moveOperation = "main";
				completeSequenceFM =generateSequencefm(request,finAdjPostingsVb);
				String clickSeqFM = request.getParameter("currentSeqFMSearch");
				finAdjPostingsVb.setSequenceFm(clickSeqFM);
			}else{
				completeSequenceFM = request.getParameter("htxtCompleteSequenceFm");
				finAdjVb.setCountry(finAdjPostingsVb.getCountry());
				finAdjVb.setLeBook(finAdjPostingsVb.getLeBook());
				finAdjVb.setSequenceFm(finAdjPostingsVb.getSequenceFm());
				finAdjVb.setAdjSource(finAdjPostingsVb.getAdjSource());
				finAdjVb.setAdjReference(finAdjPostingsVb.getAdjReference());
				finAdjVb.setAdjId(finAdjPostingsVb.getAdjId());
				finAdjVb.setYearMonth(finAdjPostingsVb.getYearMonth());
				
			}
			FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
			finAdjPostingsVb.setFinMthBalances(finMthBalancesVb);
			finAdjVb.setFinMthBalances(finMthBalancesVb);
			if(moveOperation.equalsIgnoreCase("main")){
				exceptionCode = getFinAdjPostingsWb().getSearchPostings(finAdjPostingsVb,completeSequenceFM,moveOperation);	
			}else{
				exceptionCode = getFinAdjPostingsWb().getSearchPostings(finAdjVb,completeSequenceFM,moveOperation);
			}
			
			exceptionCode.setActionType("Search");
			exceptionCode.setRequest(completeSequenceFM);
			exceptionCode.setOtherInfo(finAdjPostingsVb);
			modelAndView.addObject("ExceptionCodeSearch", exceptionCode);
			session.removeAttribute("finAdjBalanceRetrieve");
			session.setAttribute("finAdjBalance", exceptionCode.getResponse());
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	public String generateSequencefm(HttpServletRequest request,FinAdjPostingsVb vObjMain){
		String sequenceFm = "";
		StringBuffer sequenceFmColl = new StringBuffer();
		List<AccountOfficersVb> list = new ArrayList<AccountOfficersVb>();
		FinAdjPostingsVb vObject;
		String htxtSequenceFm = "";
		sequenceFmColl.append(htxtSequenceFm);
		int recordCount = Integer.parseInt(request.getParameter("txtRecCount"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FinAdjPostingsVb();
			if(request.getParameter("txtSequenceFmlst"+i) != null)
				vObject.setSequenceFm(request.getParameter("txtSequenceFmlst"+i));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					sequenceFm = vObject.getSequenceFm();
					sequenceFmColl.append(sequenceFm);
					sequenceFmColl.append("|");
					sequenceFm  = sequenceFmColl.toString();
				}
			}
		}
		return sequenceFm;
	}
	public ModelAndView validateHeaders(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			int detCount = 0;
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb=new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjHeadersVb);
			binder.bind(request);
			finAdjDetailsList = generateDetailsList(request, finAdjHeadersVb);
			if(finAdjDetailsList != null){
				detCount = finAdjDetailsList.size();
			}
			finAdjHeadersVb.setFinAdjDetailsList(finAdjDetailsList);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().validate(finAdjHeadersVb);
			exceptionCode.setActionType("Validate");
			FinAdjHeadersVb finAdjTmpVb = (FinAdjHeadersVb)exceptionCode.getOtherInfo();
			finAdjTmpVb.setFinAdjDetailsList(finAdjDetailsList);
			finAdjTmpVb.setTotalRows(detCount);
			exceptionCode.setOtherInfo(finAdjTmpVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView authorizeHeaders(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjHeaders");
			FinAdjHeadersVb finAdjHeadersVb=new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjHeadersVb);
			binder.bind(request);
			finAdjDetailsList = generateDetailsList(request, finAdjHeadersVb);
			finAdjHeadersVb.setFinAdjDetailsList(finAdjDetailsList);
			ExceptionCode exceptionCode = getFinAdjHeadersWb().approve(finAdjHeadersVb);
			exceptionCode.setActionType("Authorize");
			exceptionCode.setOtherInfo(finAdjHeadersVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<FinAdjDetailsVb> generateDetailsList(HttpServletRequest request, FinAdjHeadersVb vObjMain){
		List<FinAdjDetailsVb> list = new ArrayList<FinAdjDetailsVb>();
		FinAdjDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FinAdjDetailsVb();
			vObject.setYearMonth(vObjMain.getYearMonth());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setAdjSource(vObjMain.getAdjSource());
			vObject.setAdjReference(vObjMain.getAdjReference());
			vObject.setMaker(vObjMain.getMaker());
			vObject.setVerifier(vObjMain.getVerifier());
			if(request.getParameter("txtFinAdjDetailsStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("txtFinAdjDetailsStatus"+i)))
					vObject.setFinAdjDetailsStatus(Integer.parseInt(request.getParameter("txtFinAdjDetailsStatus"+i)));

			if(request.getParameter("txtAdjId"+i) != null)
					vObject.setAdjId(Integer.parseInt(request.getParameter("txtAdjId"+i)));
			
			if(request.getParameter("txtPostedDate"+i) != null)
				vObject.setPostedDate(request.getParameter("txtPostedDate"+i));
			
			if(request.getParameter("txtValidationDate"+i) != null)
				vObject.setValidationDate(request.getParameter("txtValidationDate"+i));
			
			if(request.getParameter("postingCount"+i) != null)
				vObject.setPostingsCount(Integer.parseInt(request.getParameter("postingCount"+i)));

			if(request.getParameter("txtBatchTotalAmount"+i) != null)
				vObject.setBatchTotalAmount(request.getParameter("txtBatchTotalAmount"+i));

			if(request.getParameter("lstoverrideImbalance"+i) != null)
				vObject.setOverrideImbalance(request.getParameter("lstoverrideImbalance"+i));
			
			if(ValidationUtil.isValid(vObject.getPostedDate())){
				vObject.setPostedDate("");
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView deletePostings(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjVb);
			binder.bind(request);
			String htxtConfirmSeqFm="";
			htxtConfirmSeqFm = finAdjVb.getSequenceFm();
			ExceptionCode exceptionCode = getFinAdjPostingsWb().deleteRecord(finAdjVb,htxtConfirmSeqFm);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCodeDelete", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//While Selecting Record in Retrieve Pop Up
	public ModelAndView selectedRetrieve(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			FinAdjPostingsVb finAdjVb = new FinAdjPostingsVb();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			String completeSequenceFMRetrieve="";
			FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request,finAdjPostingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = new ExceptionCode();
			String moveOperation =request.getParameter("txtMoveOperation");
			if(!ValidationUtil.isValid(moveOperation)){
				moveOperation = "main";
				completeSequenceFMRetrieve =generateSequencefmRetrieve(request,finAdjPostingsVb);
				String clickSeqFM = request.getParameter("currentSeqFM");
				finAdjPostingsVb.setSequenceFm(clickSeqFM);
				String selectedSequenceFA = request.getParameter("currentSeqFA");
				finAdjPostingsVb.setSequenceFa(selectedSequenceFA);
			}else{
				completeSequenceFMRetrieve = request.getParameter("htxtCompleteSequenceFm");
				finAdjVb.setCountry(finAdjPostingsVb.getCountry());
				finAdjVb.setLeBook(finAdjPostingsVb.getLeBook());
				finAdjVb.setSequenceFm(finAdjPostingsVb.getSequenceFm());
				finAdjVb.setAdjSource(finAdjPostingsVb.getAdjSource());
				finAdjVb.setAdjReference(finAdjPostingsVb.getAdjReference());
				finAdjVb.setAdjId(finAdjPostingsVb.getAdjId());
				finAdjVb.setYearMonth(finAdjPostingsVb.getYearMonth());
				finAdjVb.setSequenceFa(finAdjPostingsVb.getSequenceFa());
			}
			FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
			finAdjPostingsVb.setFinMthBalances(finMthBalancesVb);
			finAdjVb.setFinMthBalances(finMthBalancesVb);
			if(moveOperation.equalsIgnoreCase("main")){
				exceptionCode = getFinAdjPostingsWb().getRetrievePostings(finAdjPostingsVb,completeSequenceFMRetrieve,moveOperation);
			}else{
				exceptionCode = getFinAdjPostingsWb().getRetrievePostings(finAdjVb,completeSequenceFMRetrieve,moveOperation);
			}
			exceptionCode.setActionType("Retrieve");
			exceptionCode.setOtherInfo(finAdjPostingsVb);
			exceptionCode.setRequest(completeSequenceFMRetrieve);
			session.removeAttribute("finAdjBalance");
			session.setAttribute("finAdjBalanceRetrieve", exceptionCode.getResponse());
			modelAndView.addObject("ExceptionCodeRetrieve", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}
	public String generateSequencefmRetrieve(HttpServletRequest request,FinAdjPostingsVb vObjMain){
		String sequenceFa = "";
		StringBuffer sequenceFaColl = new StringBuffer();
		FinAdjPostingsVb vObject;
		String htxtSequenceFa = "";
		sequenceFaColl.append(htxtSequenceFa);
		int recordCount = Integer.parseInt(request.getParameter("txtRecCount"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FinAdjPostingsVb();
			if(request.getParameter("txtSequenceFaRet"+i) != null)
				vObject.setSequenceFa(request.getParameter("txtSequenceFaRet"+i));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					sequenceFa = vObject.getSequenceFa();
					sequenceFaColl.append(sequenceFa);
					sequenceFaColl.append("|");
					sequenceFa  = sequenceFaColl.toString();
				}
			}
		}
		return sequenceFa;
	}
	public ModelAndView finDlyHeaderError(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderValidationError");
			FinAdjHeadersVb finAdjHeadersVb=new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjHeadersVb);
			binder.bind(request);
			List<FinAdjHeadersVb> queryList = getFinAdjHeadersWb().getErrorPageLoadValues(finAdjHeadersVb);
			int length = queryList.size();
			modelAndView.addObject("finDlyHeaderErrorList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView applyAllPostings(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjPostingsVb);
			binder.bind(request);
			String completeSequenceFM = request.getParameter("htxtCompleteSequenceFm");
			ExceptionCode exceptionCode = getFinAdjPostingsWb().applyAllRecord(finAdjPostingsVb,completeSequenceFM);
			exceptionCode.setResponse(finAdjPostingsVb);
			modelAndView.addObject("QueryResultsApplyAll", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView dbIntBasis(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			ArrayList arrList = new ArrayList();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjPostingsVb);
			binder.bind(request);
			CurrenciesVb currenciesVb = new CurrenciesVb();
			ServletRequestDataBinder binder1 = createBinder(request, currenciesVb);
			binder1.bind(request);
			String currency = request.getParameter("txtCurrenciesTmp");
			currenciesVb.setCurrency(currency);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getDBIntBasis(currenciesVb);
			String completeSequenceFMRetrieve = request.getParameter("htxtCompleteSequenceFm");
			arrList.add(finAdjPostingsVb);
			arrList.add(completeSequenceFMRetrieve);
			exceptionCode.setRequest(arrList);
			List listBalances = null;
			if(session.getAttribute("finAdjBalance")!=null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalance");
			}
			if(session.getAttribute("finAdjBalanceRetrieve") != null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalanceRetrieve");
			}
			exceptionCode.setResponse(listBalances);
			modelAndView.addObject("dbIntBasisResultHandler", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bsglReserveCode(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ArrayList arrList = new ArrayList();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjPostingsVb);
			binder.bind(request);
			GLCodesVb glCodesVb = new GLCodesVb();
			ServletRequestDataBinder binder1 = createBinder(request, glCodesVb);
			binder1.bind(request);
			String bsgl = request.getParameter("txtBsglTmp");
			glCodesVb.setVisionGl(bsgl);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getBSGLReserveCode(glCodesVb);
			String completeSequenceFMRetrieve = request.getParameter("htxtCompleteSequenceFm");
			arrList.add(finAdjPostingsVb);
			arrList.add(completeSequenceFMRetrieve);
			exceptionCode.setRequest(arrList);
			List listBalances = null;
			if(session.getAttribute("finAdjBalance")!=null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalance");
			}
			if(session.getAttribute("finAdjBalanceRetrieve") != null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalanceRetrieve");
			}
			exceptionCode.setResponse(listBalances);
			modelAndView.addObject("bsglReserveCodeResultHandler", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView drCrPoolRate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ArrayList arrList = new ArrayList();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjPostingsVb);
			binder.bind(request);
			PoolRatesVb poolRatesVb = new PoolRatesVb();
			ServletRequestDataBinder binder1 = createBinder(request, poolRatesVb);
			binder1.bind(request);
			String poolCode = request.getParameter("txtPoolCodeTmp");
			poolRatesVb.setPoolCode(poolCode);
			poolRatesVb.setYear(request.getParameter("txtPoolCodeYear"));
			poolRatesVb.setMonth(request.getParameter("txtPoolCodeMonth"));
			poolRatesVb.setRecordIndicator(0);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getDrCrPoolRate(poolRatesVb);
			String completeSequenceFMRetrieve = request.getParameter("htxtCompleteSequenceFm");
			arrList.add(finAdjPostingsVb);
			arrList.add(completeSequenceFMRetrieve);
			exceptionCode.setRequest(arrList);
			List listBalances = null;
			if(session.getAttribute("finAdjBalance")!=null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalance");
			}
			if(session.getAttribute("finAdjBalanceRetrieve") != null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalanceRetrieve");
			}
			exceptionCode.setResponse(listBalances);
			modelAndView.addObject("drCrPoolRateResultHandler", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bsglDrCrPoolRate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ArrayList arrList = new ArrayList();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjHeaderUpdatePostingPop");
			FinAdjPostingsVb finAdjPostingsVb=new FinAdjPostingsVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjPostingsVb);
			binder.bind(request);
			PoolRatesVb poolRatesVb = new PoolRatesVb();
			ServletRequestDataBinder binder1 = createBinder(request, poolRatesVb);
			binder1.bind(request);
			String poolCode = request.getParameter("txtPoolCodeTmp");
			poolRatesVb.setPoolCode(poolCode);
			poolRatesVb.setYear(request.getParameter("txtPoolCodeYear"));
			poolRatesVb.setMonth(request.getParameter("txtPoolCodeMonth"));
			poolRatesVb.setRecordIndicator(0);
			ExceptionCode exceptionCode = getFinAdjPostingsWb().getBSGLDrCRPoolRate(poolRatesVb);
			String completeSequenceFMRetrieve = request.getParameter("htxtCompleteSequenceFm");
			arrList.add(finAdjPostingsVb);
			arrList.add(completeSequenceFMRetrieve);
			exceptionCode.setRequest(arrList);
			List listBalances = null;
			if(session.getAttribute("finAdjBalance")!=null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalance");
			}
			if(session.getAttribute("finAdjBalanceRetrieve") != null){
				listBalances = (ArrayList)session.getAttribute("finAdjBalanceRetrieve");
			}
			exceptionCode.setResponse(listBalances);
			modelAndView.addObject("bsglDrCrQueryResultsResultHandler", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView finAdjErrors(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinAdjErrors");
			FinAdjHeadersVb finAdjHeadersVb=new FinAdjHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finAdjHeadersVb);
			binder.bind(request);
			List<FinAdjHeadersVb> queryList = getFinAdjHeadersWb().getFinAdjHeaderErrorPageLoadValues(finAdjHeadersVb);
			int length = queryList.size();
			modelAndView.addObject("finAdjHeaderErrorList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
