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
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationKeyChangesVb;
import com.vision.vb.AllocationKeysVb;
import com.vision.vb.AllocationVariableKeysVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationKeysWb;

public class AllocationKeysController extends MultiActionController{
	private AllocationKeysWb allocationKeysWb;
	
	public ModelAndView allocationKeys(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListKeys.add(new AllocationKeysVb());
			arrayListKeyChnages.add(new AllocationKeyChangesVb());
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			ExceptionCode exceptionCode = getAllocationKeysWb().getQueryResults(allocationControlsVb);
			session.setAttribute("AllKeysTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in queryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView queryAllocationKeysChanges(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		AllocationKeysVb allocationKeysVb= new AllocationKeysVb();
		AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeysVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, allocationKeyChangesVb);
			binder2.bind(request);
			arrayListKeys.add(allocationKeysVb);
			arrayListKeyChnages.add(allocationKeyChangesVb);
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			ExceptionCode exceptionCode = getAllocationKeysWb().getQueryResultsForChanges(allocationControlsVb);
			session.setAttribute("AllKeysTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in queryResults method.", e);			
			return modelAndView;
		}
	}	
	public ModelAndView keysPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		ArrayList sessionListData = null;
		AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListKeys.add(new AllocationKeysVb());
			ServletRequestDataBinder binder2 = createBinder(request, allocationKeyChangesVb);
			binder2.bind(request);			
			arrayListKeyChnages.add(allocationKeyChangesVb);

			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			
			arrayListKeys = (ArrayList<AllocationKeysVb>) creatKeysListData(request, allocationControlsVb);
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllKeysTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllKeysTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationVarKeyLineList((List<AllocationVariableKeysVb>) sessionListData.get(1));
			}
			exceptionCodeTemp.setRequest(arrayListKeys);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationKeysWb().getKeyPaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllKeysTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in oucPgnQueryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView keysChangPgnQueryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		ArrayList sessionListData = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			arrayListKeys.add(new AllocationKeysVb());
			
			AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListKeyChnages.add(allocationKeyChangesVb);
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			
			arrayListKeyChnages = (ArrayList<AllocationKeyChangesVb>) creatKeyChangesListData(request, allocationKeyChangesVb);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			
			ExceptionCode exceptionCodeTemp = new ExceptionCode();
			exceptionCodeTemp.setOtherInfo(allocationControlsVb);
			if(session.getAttribute("AllKeysTabsQueryResult")!=null){
				sessionListData = (ArrayList)session.getAttribute("AllKeysTabsQueryResult");
				exceptionCodeTemp.setResponse(sessionListData);
				allocationControlsVb.setAllocationKeyList((List<AllocationKeysVb>) sessionListData.get(0));
			}
			exceptionCodeTemp.setRequest(arrayListKeyChnages);
			setPaginationValues(request, allocationControlsVb);
			ExceptionCode exceptionCode = getAllocationKeysWb().getkeyChangePaginationQueryResults(exceptionCodeTemp);
			session.setAttribute("AllKeysTabsQueryResult", exceptionCode.getResponse());
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in oucPgnQueryResults method.", e);			
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		try{
			ArrayList<AlphaSubTabVb> alphaSubTabList = (ArrayList<AlphaSubTabVb>) getAllocationKeysWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			
			AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListKeys = (ArrayList<AllocationKeysVb>) creatKeysListData(request, allocationControlsVb);
			arrayListKeyChnages = (ArrayList<AllocationKeyChangesVb>) creatKeyChangesListData(request, allocationKeyChangesVb);
			
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			setPaginationValues(request, allocationControlsVb);
			exceptionCode = getAllocationKeysWb().modifyRecord(allocationControlsVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<AllocationKeysVb> arrayListKeys = new ArrayList<AllocationKeysVb>();
		ArrayList<AllocationKeyChangesVb> arrayListKeyChnages = new ArrayList<AllocationKeyChangesVb>();
		try{
			modelAndView = new ModelAndView("AllocationKeysMain");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);

			AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
			ServletRequestDataBinder binder1 = createBinder(request, allocationKeyChangesVb);
			binder1.bind(request);
			
			arrayListKeys = (ArrayList<AllocationKeysVb>) creatKeysListData(request, allocationControlsVb);
			arrayListKeyChnages = (ArrayList<AllocationKeyChangesVb>) creatKeyChangesListData(request, allocationKeyChangesVb);
			allocationControlsVb.setAllocationKeyList(arrayListKeys);
			allocationControlsVb.setAllocationKeyChangesList(arrayListKeyChnages);
			setPaginationValues(request, allocationControlsVb);			
			exceptionCode = getAllocationKeysWb().deleteRecord(allocationControlsVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationControlsVb allocationControlsVb = new AllocationControlsVb();
			ServletRequestDataBinder binder = createBinder(request, allocationControlsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationKeysWb().reviewRecord(allocationControlsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewKeys(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationKeysVb allocationKeysVb = new AllocationKeysVb();
			ServletRequestDataBinder binder = createBinder(request, allocationKeysVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationKeysWb().reviewRecordKey(allocationKeysVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reviewKeysChange(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			AllocationKeyChangesVb allocationProdcutsVb = new AllocationKeyChangesVb();
			ServletRequestDataBinder binder = createBinder(request, allocationProdcutsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationKeysWb().reviewRecordKeyChange(allocationProdcutsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	private void setPaginationValues(HttpServletRequest request, AllocationControlsVb allocationControlsVb){
		AllocationKeysVb keysPngVb =  allocationControlsVb.getAllocationKeyList().get(0);
		AllocationKeyChangesVb keyChangePngVb =  allocationControlsVb.getAllocationKeyChangesList().get(0);
		
		if(request.getParameter("KeysInternalStatus")!=null)
			keysPngVb.setInternalStatus(Integer.parseInt(request.getParameter("KeysInternalStatus")));
		
		if(request.getParameter("KeysCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("KeysCurrentPage"))!=0)
				keysPngVb.setCurrentPage(Integer.parseInt(request.getParameter("KeysCurrentPage")));
		
		if(request.getParameter("KeysTotalRows") != null)
			keysPngVb.setTotalRows(Long.parseLong(request.getParameter("KeysTotalRows")));

		if(request.getParameter("KeysChngInternalStatus")!=null)
			keyChangePngVb.setInternalStatus(Integer.parseInt(request.getParameter("KeysChngInternalStatus")));
		
		if(request.getParameter("KeysChngCurrentPage") != null)
			if(Integer.parseInt(request.getParameter("KeysChngCurrentPage"))!=0)
				keyChangePngVb.setCurrentPage(Integer.parseInt(request.getParameter("KeysChngCurrentPage")));
		
		if(request.getParameter("KeysChngTotalRows") != null)
			keyChangePngVb.setTotalRows(Long.parseLong(request.getParameter("KeysChngTotalRows")));
		
	}
	public List<AllocationKeysVb> creatKeysListData(HttpServletRequest request, AllocationControlsVb vObjMain){
		List<AllocationKeysVb> list = new ArrayList<AllocationKeysVb>();
		AllocationKeysVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationKeys"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationKeysVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setKeyId(vObjMain.getKeyId());
			if(request.getParameter("lstKeyRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstKeyRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstKeyRecordIndicator"+i)));

			if(request.getParameter("lstAllocationKeyStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationKeyStatus"+i)))
					vObject.setAllocationKeysStatus(Integer.parseInt(request.getParameter("lstAllocationKeyStatus"+i)));

			if(request.getParameter("txtKeySequence"+i) != null)
				vObject.setKeySequence(request.getParameter("txtKeySequence"+i));
			
			if(request.getParameter("txtApporationValue"+i) != null)
				vObject.setApportionValue(request.getParameter("txtApporationValue"+i));			
			
			if(request.getParameter("lstReceiveSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstReceiveSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstReceiveSbu"+i));

			if(request.getParameter("txtReceiveOuc"+i) != null)
				vObject.setReceiveOuc(request.getParameter("txtReceiveOuc"+i));

			if(request.getParameter("txtReceiveProduct"+i) != null)
				vObject.setReceiveProduct(request.getParameter("txtReceiveProduct"+i));
			
			if(request.getParameter("htxtKeyDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtKeyDateCreated"+i));
			
			if(request.getParameter("chkKeys"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkKeys"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtKeyNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtKeyNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtKeyMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtKeyMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtKeyVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtKeyVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<AllocationKeyChangesVb> creatKeyChangesListData(HttpServletRequest request, AllocationKeyChangesVb vObjMain){
		List<AllocationKeyChangesVb> list = new ArrayList<AllocationKeyChangesVb>();
		AllocationKeyChangesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtAllocationKeysChng"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationKeyChangesVb();
			vObject.setYear(vObjMain.getYear());
			vObject.setKeyId(vObjMain.getKeyId());
			vObject.setStartMonth(vObjMain.getStartMonth());
			vObject.setDataSource(vObjMain.getDataSource());
			if(request.getParameter("lstKeyChngRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstKeyChngRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstKeyChngRecordIndicator"+i)));

			if(request.getParameter("lstAllocationKeyChngStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationKeyChngStatus"+i)))
					vObject.setKeyChangesStatus(Integer.parseInt(request.getParameter("lstAllocationKeyChngStatus"+i)));

			if(request.getParameter("txtKeyChngSequence"+i) != null)
				vObject.setKeySequence(request.getParameter("txtKeyChngSequence"+i));
			
			if(request.getParameter("txtChngApporationValue"+i) != null)
				vObject.setApportionValue(request.getParameter("txtChngApporationValue"+i));			
			
			if(request.getParameter("lstChngReceiveSbu"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstChngReceiveSbu"+i)))
					vObject.setVisionSbu(request.getParameter("lstChngReceiveSbu"+i));

			if(request.getParameter("txtChngReceiveOuc"+i) != null)
				vObject.setReceiveOuc(request.getParameter("txtChngReceiveOuc"+i));

			if(request.getParameter("txtChngReceiveProduct"+i) != null)
				vObject.setReceiveProduct(request.getParameter("txtChngReceiveProduct"+i));
			
			if(request.getParameter("htxtKeyChngDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtKeyChngDateCreated"+i));
			
			if(request.getParameter("chkKeysChng"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkKeysChng"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtKeyChngNewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtKeyChngNewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(ValidationUtil.isValid(request.getParameter("htxtKeyChngMaker"+i)))
				vObject.setMaker(Long.parseLong(request.getParameter("htxtKeyChngMaker"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("htxtKeyChngVerifier"+i)))
				vObject.setVerifier(Long.parseLong(request.getParameter("htxtKeyChngVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public AllocationKeysWb getAllocationKeysWb() {
		return allocationKeysWb;
	}
	public void setAllocationKeysWb(AllocationKeysWb allocationKeysWb) {
		this.allocationKeysWb = allocationKeysWb;
	}	
}
