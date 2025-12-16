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
import com.vision.util.Constants;
import com.vision.vb.DBPAccountsDlyVb;
import com.vision.wb.DBPAccountsDlyWb;

public class DBPAccountsDlyController extends MultiActionController{
	private DBPAccountsDlyWb dbpAccountsDlyWb;

	public DBPAccountsDlyWb getDbpAccountsDlyWb() {
		return dbpAccountsDlyWb;
	}

	public void setDbpAccountsDlyWb(DBPAccountsDlyWb dbpAccountsDlyWb) {
		this.dbpAccountsDlyWb = dbpAccountsDlyWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccountsDly");
			ArrayList arrayList = getDbpAccountsDlyWb().getPageLoadValues();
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
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccountsDlyPop1");
			DBPAccountsDlyVb finDlyTransCountVb=new DBPAccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<DBPAccountsDlyVb> queryList = getDbpAccountsDlyWb().getQueryPopupResults(finDlyTransCountVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DBPAccountsDly");
			DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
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
			modelAndView = new ModelAndView("DBPAccountsDly");
			DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpAccountsDlyWb().getQueryResults(dbpAccountsDlyVb);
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccountsDlyDetails");
			DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
			ArrayList arrayList = getDbpAccountsDlyWb().getDetailsPageLoadValues(dbpAccountsDlyVb);
			ExceptionCode exceptionCode = getDbpAccountsDlyWb().getQueryResultsForAccountsDly(dbpAccountsDlyVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsDlyVb> dbpAccountsDlyList = new ArrayList<DBPAccountsDlyVb>();
		DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
		try{
			modelAndView = new ModelAndView("DBPAccountsDlyDetails");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
			dbpAccountsDlyList = genrateLiist(request, dbpAccountsDlyVb);
			exceptionCode.setOtherInfo(dbpAccountsDlyVb);
			ExceptionCode exceptionCode1 = getDbpAccountsDlyWb().modifyRecord(exceptionCode, dbpAccountsDlyList);
			exceptionCode1.setOtherInfo(dbpAccountsDlyVb);
			exceptionCode1.setResponse(dbpAccountsDlyList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setOtherInfo(dbpAccountsDlyVb);
			exceptionCode.setResponse(dbpAccountsDlyList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}
	public ModelAndView modifyMain(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsDlyVb> dbpAccountsDlyList = new ArrayList<DBPAccountsDlyVb>();
		try{
			modelAndView = new ModelAndView("DBPAccountsDly");
			DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
			dbpAccountsDlyList = genrateLiistMain(request, dbpAccountsDlyVb);
			exceptionCode.setOtherInfo(dbpAccountsDlyVb);
			exceptionCode.setResponse(dbpAccountsDlyList);
			ExceptionCode exceptionCode1 = getDbpAccountsDlyWb().modifyRecord(exceptionCode, dbpAccountsDlyList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpAccountsDlyVb);
			exceptionCode1.setResponse(dbpAccountsDlyList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpAccountsDlyList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	public ModelAndView modifyAll(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsDlyVb> dbpAccountsDlyList = new ArrayList<DBPAccountsDlyVb>();
		try{
			modelAndView = new ModelAndView("DBPAccountsDly");
			DBPAccountsDlyVb dbpAccountsDlyVb =new DBPAccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsDlyVb);
			binder.bind(request);
			dbpAccountsDlyList = genrateLiistMain(request, dbpAccountsDlyVb);
			exceptionCode.setOtherInfo(dbpAccountsDlyVb);
			ExceptionCode exceptionCode1 = getDbpAccountsDlyWb().modifyRecordAll(exceptionCode, dbpAccountsDlyList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpAccountsDlyVb);
			exceptionCode1.setResponse(dbpAccountsDlyList);			
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpAccountsDlyList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	
	
	public List<DBPAccountsDlyVb> genrateLiist(HttpServletRequest request, DBPAccountsDlyVb vObjMain){
		List<DBPAccountsDlyVb> list = new ArrayList<DBPAccountsDlyVb>();
		DBPAccountsDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffsetDeatils"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPAccountsDlyVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setAccountNo(vObjMain.getAccountNo());
			if(request.getParameter("txtErrorCode"+i) != null)
				vObject.setErrorCode(request.getParameter("txtErrorCode"+i));
			
			if(request.getParameter("txtCorrectValueDetails"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValueDetails"+i).trim());

			if(request.getParameter("txtOriginalValueDetails"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValueDetails"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstDbpAccountDlyStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstDbpAccountDlyStatus"+i).trim());
			
			if(request.getParameter("chkDetails"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkDetails"+i))){
					vObject.setChecked(true);
				}
			}	
			list.add(vObject);
		}
		return list;
	}
	public List<DBPAccountsDlyVb> genrateLiistMain(HttpServletRequest request, DBPAccountsDlyVb vObjMain){
		List<DBPAccountsDlyVb> list = new ArrayList<DBPAccountsDlyVb>();
		DBPAccountsDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPAccountsDlyVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setAccountNo(vObjMain.getAccountNo());
			vObject.setErrorCode(vObjMain.getErrorCode());
			if(request.getParameter("txtAccountNo"+i) != null)
				vObject.setAccountNo(request.getParameter("txtAccountNo"+i).trim());			
			
			if(request.getParameter("txtAccountName"+i) != null)
				vObject.setAccountName(request.getParameter("txtAccountName"+i).trim());
			
			if(request.getParameter("txtOriginalDescription"+i) != null)
				vObject.setOriginalvalueDescription(request.getParameter("txtOriginalDescription"+i).trim());			
			
			if(request.getParameter("txtCorrectValue"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValue"+i).trim());

			if(request.getParameter("txtOriginalValue"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValue"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstAccountStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstAccountStatus"+i).trim());
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}			
			list.add(vObject);
		}
		return list;
	}	
	
}
