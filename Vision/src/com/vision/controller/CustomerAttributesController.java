
		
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
		import com.vision.vb.CustomerAttributeLevelsVb;
		import com.vision.vb.CustomerAttributesVb;
		import com.vision.vb.ReviewResultVb;
		import com.vision.wb.CustomerAttributeLevelsWb;

		public class CustomerAttributesController extends MultiActionController{
			private CustomerAttributeLevelsWb customerAttributeLevelsWb; 
			public CustomerAttributeLevelsWb getCustomerAttributeLevelsWb() {
				return customerAttributeLevelsWb;
			}
			public void setCustomerAttributeLevelsWb(
					CustomerAttributeLevelsWb customerAttributeLevelsWb) {
				this.customerAttributeLevelsWb = customerAttributeLevelsWb;
			}
			//List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
			
			public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
				ModelAndView modelAndView = null;
				ExceptionCode exceptionCode = new ExceptionCode();
				List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
				try{
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					customerAttributeLevelList = genrateLiist(request, customerAttributeLevelsVb);
					customerAttributeLevelsVb.setCustomerAttributesList(customerAttributeLevelList);
					exceptionCode = getCustomerAttributeLevelsWb().insertRecord(customerAttributeLevelsVb);
					exceptionCode.setActionType("Add");
					modelAndView.addObject("ExceptionCode", exceptionCode);
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}	
			public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
				ModelAndView modelAndView = null;
				ExceptionCode exceptionCode = new ExceptionCode();
				try{
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					customerAttributeLevelList = genrateLiist(request, customerAttributeLevelsVb);
					customerAttributeLevelsVb.setCustomerAttributesList(customerAttributeLevelList);
					
					exceptionCode = getCustomerAttributeLevelsWb().modifyRecord(customerAttributeLevelsVb);
					if(exceptionCode.getResponse() == null){
						exceptionCode.setResponse(customerAttributeLevelList);
					}
					exceptionCode.setErrorMsg(exceptionCode.getErrorMsg()); 
					exceptionCode.setActionType("Modify");
					modelAndView.addObject("ExceptionCode", exceptionCode);
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}
			public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
				ModelAndView modelAndView = null;
				ExceptionCode exceptionCode = new ExceptionCode();
				List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
				try{
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					customerAttributeLevelList = genrateLiist(request, customerAttributeLevelsVb);
					customerAttributeLevelsVb.setCustomerAttributesList(customerAttributeLevelList);
					exceptionCode = getCustomerAttributeLevelsWb().deleteRecord(customerAttributeLevelsVb);
					exceptionCode.setActionType("Delete");
					modelAndView.addObject("ExceptionCode", exceptionCode);
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}	
			public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
				ModelAndView modelAndView = null;
				List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
				try{
					
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					customerAttributeLevelList = genrateLiist(request, customerAttributeLevelsVb);
					customerAttributeLevelsVb.setCustomerAttributesList(customerAttributeLevelList);
					ExceptionCode exceptionCode = getCustomerAttributeLevelsWb().reject(customerAttributeLevelsVb);
					exceptionCode.setActionType("Reject");
					modelAndView.addObject("ExceptionCode", exceptionCode);
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}
			public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
				ModelAndView modelAndView = null;
				List<CustomerAttributesVb> customerAttributeLevelList = new ArrayList<CustomerAttributesVb>();
				try{
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					customerAttributeLevelList = genrateLiist(request, customerAttributeLevelsVb);
					customerAttributeLevelsVb.setCustomerAttributesList(customerAttributeLevelList);
					ExceptionCode exceptionCode = getCustomerAttributeLevelsWb().approve(customerAttributeLevelsVb);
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
					modelAndView = new ModelAndView("CustomerAttributeLevelPop1");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					CustomerAttributesVb customerAttributesVb = new CustomerAttributesVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					ServletRequestDataBinder binder1 = createBinder(request, customerAttributesVb);
					binder1.bind(request);
					if(request.getParameter("attrRecordIndicator")!=null)
						customerAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
					ArrayList<CustomerAttributesVb> list = new ArrayList<CustomerAttributesVb>();
					list.add(customerAttributesVb);
					customerAttributeLevelsVb.setCustomerAttributesList(list);
					List<CustomerAttributeLevelsVb> queryList = getCustomerAttributeLevelsWb().getQueryPopupResults(customerAttributeLevelsVb);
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
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					if(request.getParameter("MainPageInternalStatus")!=null)
						customerAttributeLevelsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
					if(request.getParameter("MainPageCurrentPage") != null){
						if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
							customerAttributeLevelsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
					}
					if(request.getParameter("MainPageTotalRows") != null)
						customerAttributeLevelsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
					
					CustomerAttributesVb customerAttributesVb=new CustomerAttributesVb();
					ServletRequestDataBinder binder1 = createBinder(request, customerAttributesVb);
					binder1.bind(request);
					ArrayList<CustomerAttributesVb> list = new ArrayList<CustomerAttributesVb>();
					
					if(request.getParameter("attrRecordIndicator")!=null)
						customerAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
					
					list.add(customerAttributesVb);			
					customerAttributeLevelsVb.setCustomerAttributesList(list);
					ExceptionCode exceptionCode = getCustomerAttributeLevelsWb().getQueryResults(customerAttributeLevelsVb);
					request.getSession().setAttribute("ChildObject", customerAttributesVb);
						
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
					modelAndView = new ModelAndView("CustomerAttributes");
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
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
					CustomerAttributeLevelsVb customerAttributeLevelsVb=new CustomerAttributeLevelsVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributeLevelsVb);
					binder.bind(request);
					List<ReviewResultVb> reviewList = getCustomerAttributeLevelsWb().reviewRecord(customerAttributeLevelsVb);
					modelAndView.addObject("arryReviewList", reviewList);
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}
			public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
				ModelAndView modelAndView = null;
				try{
					modelAndView = new ModelAndView("ReviewPop");
					CustomerAttributesVb customerAttributesVb=new CustomerAttributesVb();
					ServletRequestDataBinder binder = createBinder(request, customerAttributesVb);
					binder.bind(request);
					List<ReviewResultVb> reviewList = getCustomerAttributeLevelsWb().reviewForRecordCustomerAttribute(customerAttributesVb);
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
					modelAndView = new ModelAndView("CustomerAttributes");
					ArrayList arrayList = getCustomerAttributeLevelsWb().getPageLoadValues();
					session.setAttribute("pageLoadValues", arrayList);			
					
					if(request.getParameter("selectedMenuGroup") != null)
						session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
					
					if(request.getParameter("selectedChildMenu") != null)
						session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
					
					if(request.getParameter("selectedScreenName") != null)
						session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
					request.getSession().removeAttribute("QueryPopupResult");
					request.getSession().removeAttribute("ChildObject");
				  return modelAndView;
				}catch (Exception e) {
					return modelAndView;
				}
			}	
			public List<CustomerAttributesVb> genrateLiist(HttpServletRequest request, CustomerAttributeLevelsVb vObjMain){
				List<CustomerAttributesVb> list = new ArrayList<CustomerAttributesVb>();
				CustomerAttributesVb vObject;
				int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
				for(int i = 0; i<recordCount; i++){
					vObject = new CustomerAttributesVb();
					vObject.setCustomerAttributeLevel(vObjMain.getCustomerAttributeLevel());
					vObject.setCustomerAttributeLevelDesc(vObjMain.getCustomerAttributeLevelDesc());
					vObject.setMaker(vObjMain.getMaker());
					vObject.setVerifier(vObjMain.getVerifier());
					vObject.setMakerName(vObjMain.getMakerName());
					vObject.setVerifierName(vObjMain.getVerifierName());
					vObject.setDateCreation(vObjMain.getDateCreation());
					vObject.setDateLastModified(vObjMain.getDateLastModified());
					if(request.getParameter("lstRecordIndicator"+i) != null)
						if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
							vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

					if(request.getParameter("lstCustomerAttributeStatus"+i) != null)
						if(!"-1".equalsIgnoreCase(request.getParameter("lstCustomerAttributeStatus"+i)))
							vObject.setCustomerAttrStatus(Integer.parseInt(request.getParameter("lstCustomerAttributeStatus"+i)));
					
					if(request.getParameter("txtCustomerAttribute"+i) != null)
						vObject.setCustomerAttribute(request.getParameter("txtCustomerAttribute"+i));
					
					if(request.getParameter("txtCustomerAttrDescription"+i) != null)
						vObject.setCustomerAttrDescription(request.getParameter("txtCustomerAttrDescription"+i));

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

