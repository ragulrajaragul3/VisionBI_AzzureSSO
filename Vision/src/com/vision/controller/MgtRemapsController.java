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
import com.vision.vb.MgtRemapsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MgtRemapsWb;

public class MgtRemapsController extends MultiActionController{
	private MgtRemapsWb mgtRemapsWb;
	
	public MgtRemapsWb getMgtRemapsWb() {
		return mgtRemapsWb;
	}
	public void setMgtRemapsWb(MgtRemapsWb mgtRemapsWb) {
		this.mgtRemapsWb = mgtRemapsWb;
	}
	List<MgtRemapsVb> mgtRemapsList = new ArrayList<MgtRemapsVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			mgtRemapsList = genrateLiist(request, mgtRemapsVb);
			exceptionCode.setOtherInfo(mgtRemapsVb);
			ExceptionCode exceptionCode1 = getMgtRemapsWb().insertRecord(exceptionCode, mgtRemapsList);
			exceptionCode1.setActionType("Add");
			exceptionCode1.setResponse(mgtRemapsList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			mgtRemapsList = genrateLiist(request, mgtRemapsVb);
			exceptionCode.setOtherInfo(mgtRemapsVb);
			ExceptionCode exceptionCode1 = getMgtRemapsWb().modifyRecord(exceptionCode, mgtRemapsList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setResponse(mgtRemapsList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			mgtRemapsList = genrateLiist(request, mgtRemapsVb);
			exceptionCode.setOtherInfo(mgtRemapsVb);
			ExceptionCode exceptionCode1 = getMgtRemapsWb().deleteRecord(exceptionCode, mgtRemapsList);
			exceptionCode1.setActionType("Delete");
			exceptionCode1.setResponse(mgtRemapsList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			mgtRemapsList = genrateLiist(request, mgtRemapsVb);
			ExceptionCode exceptionCode = getMgtRemapsWb().bulkReject(mgtRemapsList, mgtRemapsVb);
			exceptionCode.setActionType("Reject");
			exceptionCode.setResponse(mgtRemapsList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			mgtRemapsList = genrateLiist(request, mgtRemapsVb);
			ExceptionCode exceptionCode = getMgtRemapsWb().bulkApprove(mgtRemapsList, mgtRemapsVb);
			exceptionCode.setActionType("Approve");
			exceptionCode.setResponse(mgtRemapsList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			modelAndView = new ModelAndView("MgtRemapsPop1");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			List<MgtRemapsVb> queryList = getMgtRemapsWb().getQueryPopupResults(mgtRemapsVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mgtRemapsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mgtRemapsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mgtRemapsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getMgtRemapsWb().getQueryResults(mgtRemapsVb);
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("MgtRemaps");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MgtRemapsVb mgtRemapsVb=new MgtRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtRemapsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtRemapsWb().reviewRecord(mgtRemapsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MgtRemaps");
			ArrayList arrayList = getMgtRemapsWb().getPageLoadValues();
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
	public List<MgtRemapsVb> genrateLiist(HttpServletRequest request, MgtRemapsVb vObjMain){
		List<MgtRemapsVb> list = new ArrayList<MgtRemapsVb>();
		MgtRemapsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MgtRemapsVb();
			vObject.setYear(vObjMain.getYear());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

				if(request.getParameter("txtOldMgtReference"+i) != null)
				vObject.setOldMgtReference(request.getParameter("txtOldMgtReference"+i));
			
			if(request.getParameter("txtNewMgtReference"+i) != null)
				vObject.setNewMgtReference(request.getParameter("txtNewMgtReference"+i));
			
			if(request.getParameter("lstPostedFlag"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstPostedFlag"+i)))
					vObject.setPostedFlag(request.getParameter("lstPostedFlag"+i));
			
			if(request.getParameter("txtPostedDate"+i) != null)
				vObject.setPostedDate(request.getParameter("txtPostedDate"+i));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
}
