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
import com.vision.vb.MrlToleranceVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MrlToleranceWb;

public class MrlToleranceController extends MultiActionController{
	private MrlToleranceWb mrlToleranceWb;
	List<MrlToleranceVb> mrlToleranceList = new ArrayList<MrlToleranceVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			mrlToleranceList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getMrlToleranceWb().insertRecord(exceptionCode, mrlToleranceList);
			exceptionCode1.setActionType("Add");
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
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			mrlToleranceList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getMrlToleranceWb().modifyRecord(exceptionCode, mrlToleranceList);
			exceptionCode1.setActionType("Modify");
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
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			mrlToleranceList = genrateList(request, mrlToleranceVb);
			exceptionCode.setOtherInfo(mrlToleranceVb);
			ExceptionCode exceptionCode1 = getMrlToleranceWb().deleteRecord(exceptionCode, mrlToleranceList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			mrlToleranceList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getMrlToleranceWb().bulkReject(mrlToleranceList, mrlToleranceVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			mrlToleranceList = genrateList(request, mrlToleranceVb);
			ExceptionCode exceptionCode = getMrlToleranceWb().bulkApprove(mrlToleranceList, mrlToleranceVb);
			exceptionCode.setActionType("Approve");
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
			modelAndView = new ModelAndView("MrlTolerancePop1");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<MrlToleranceVb> queryList = getMrlToleranceWb().getQueryPopupResults(mrlToleranceVb);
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
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mrlToleranceVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mrlToleranceVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mrlToleranceVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getMrlToleranceWb().getQueryResults(mrlToleranceVb);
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
			modelAndView = new ModelAndView("MrlTolerance");
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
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
			MrlToleranceVb mrlToleranceVb=new MrlToleranceVb();
			ServletRequestDataBinder binder = createBinder(request, mrlToleranceVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlToleranceWb().reviewRecord(mrlToleranceVb);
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
			modelAndView = new ModelAndView("MrlTolerance");
			ArrayList arrayList = getMrlToleranceWb().getPageLoadValues();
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
	public List<MrlToleranceVb> genrateList(HttpServletRequest request, MrlToleranceVb vObjMain){
		List<MrlToleranceVb> list = new ArrayList<MrlToleranceVb>();
		MrlToleranceVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MrlToleranceVb();
			vObject.setMrlAttribute(vObjMain.getMrlAttribute());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMrlToleranceStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlToleranceStatus"+i)))
					vObject.setMrlTolStatus(Integer.parseInt(request.getParameter("lstMrlToleranceStatus"+i)));

			if(request.getParameter("lstBalType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBalType"+i)))
					vObject.setBalType(Integer.parseInt(request.getParameter("lstBalType"+i)));
			
			if(request.getParameter("txtTolerance"+i) != null){
				vObject.setTolerance(request.getParameter("txtTolerance"+i));
				vObject.setTolerance(vObject.getTolerance().replaceAll(",", ""));
			}
			
			if(request.getParameter("txtTolerancePercent"+i) != null){
				vObject.setTolerancePercent(request.getParameter("txtTolerancePercent"+i));
				vObject.setTolerancePercent(vObject.getTolerancePercent().replaceAll(",", ""));
			}
			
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
	public MrlToleranceWb getMrlToleranceWb() {
		return mrlToleranceWb;
	}
	public void setMrlToleranceWb(MrlToleranceWb mrlToleranceWb) {
		this.mrlToleranceWb = mrlToleranceWb;
	}

}
