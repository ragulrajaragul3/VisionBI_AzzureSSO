package com.vision.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.DataAcquisitionDynamicDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Crypto;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcquisitionDynamicVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DataAcquisitionDynamicWb;

public class DataAcquisitionDynamicController extends MultiActionController {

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

	public ModelAndView add(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> dataAcqList = new ArrayList<DataAcquisitionDynamicVb>();
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqList = genrateLiist(request, dataAcqdynaVb);
			exceptionCode.setOtherInfo(dataAcqdynaVb);
			ExceptionCode exceptionCode1 = getDataAcquisitionDynamicWb().insertRecord(exceptionCode, dataAcqList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView modify(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> dataAcqList = new ArrayList<DataAcquisitionDynamicVb>();
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqList = genrateLiist(request, dataAcqdynaVb);
			exceptionCode.setOtherInfo(dataAcqdynaVb);
			ExceptionCode exceptionCode1 = getDataAcquisitionDynamicWb().modifyRecord(exceptionCode, dataAcqList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView delete(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> dataAcqList = new ArrayList<DataAcquisitionDynamicVb>();
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqList = genrateLiist(request, dataAcqdynaVb);
			exceptionCode.setOtherInfo(dataAcqdynaVb);
			ExceptionCode exceptionCode1 = getDataAcquisitionDynamicWb().deleteRecord(exceptionCode, dataAcqList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView queryPopup(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionDynamicPop1");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			List<DataAcquisitionDynamicVb> queryList = getDataAcquisitionDynamicWb()
					.getQueryPopupResults(dataAcqdynaVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", "" + length);
			modelAndView.addObject("queryPopupList", queryList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView queryResults(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqdynaVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getDataAcquisitionDynamicWb().getQueryResults(dataAcqdynaVb);
			if (request.getSession().getAttribute("QueryPopupResult") != null)
				request.getSession().setAttribute("QueryPopupResult",
						request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView review(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("ReviewPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getDataAcquisitionDynamicWb().reviewRecord(dataAcqdynaVb);
			modelAndView.addObject("arryReviewList", reviewList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView bulkReject(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> dataAcqList = new ArrayList<DataAcquisitionDynamicVb>();
		try {

			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqList = genrateLiist(request, dataAcqdynaVb);
			ExceptionCode exceptionCode = getDataAcquisitionDynamicWb().bulkReject(dataAcqList, dataAcqdynaVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView bulkApprove(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> dataAcqList = new ArrayList<DataAcquisitionDynamicVb>();
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			dataAcqList = genrateLiist(request, dataAcqdynaVb);
			ExceptionCode exceptionCode = getDataAcquisitionDynamicWb().bulkApprove(dataAcqList, dataAcqdynaVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public List<DataAcquisitionDynamicVb> genrateLiist(HttpServletRequest request) {
		List<DataAcquisitionDynamicVb> list = new ArrayList<DataAcquisitionDynamicVb>();
		DataAcquisitionDynamicVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for (int i = 1; i < recordCount; i++) {
			vObject = new DataAcquisitionDynamicVb();
			if (request.getParameter("txtCountry" + i) != null)
				vObject.setCountry(request.getParameter("txtCountry" + i));
			if (request.getParameter("txtLeBook" + i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook" + i));
			if (request.getParameter("txtTemplateName" + i) != null)
				vObject.setTemplateName(request.getParameter("txtTemplateName" + i));
			if (request.getParameter("htxtRecordIndicator" + i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator" + i)));
			if (request.getParameter("chk" + i) != null) {
				if ("on".equalsIgnoreCase(request.getParameter("chk" + i))) {
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}

	public ModelAndView redirect(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			@SuppressWarnings("rawtypes")
			ArrayList arrayList = getDataAcquisitionDynamicWb().getPageLoadValues();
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

	public ModelAndView clear(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView loadSelectLang(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			modelAndView = new ModelAndView("DataAcquisitionDynamic");
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	@SuppressWarnings("unchecked")
	public ModelAndView connectivityPopUp(HttpServletRequest request, HttpServletResponse response) {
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
			modelAndView = new ModelAndView("DataAcqDynaConScriptPop");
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
			if (request.getParameter("conDet") != null) {
				ConDetName = request.getParameter("conDet").replaceAll("\\s+", "");

				if (!ConDetName.equalsIgnoreCase("") && !ConDetName.equalsIgnoreCase(null))
					if (ConnectivityFlag.equalsIgnoreCase("true")) {
						dataAcqdynaVb.setConnectivityType(paramConnectivityType);
					} else {
						ConDetails = getDataAcquisitionDynamicDao().getScriptValue(ConDetName);
						paramConnectivityType = getDataAcquisitionDynamicDao().getValue(ConDetails,
								"CONNECTIVITY_TYPE");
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

			session.setAttribute("QueryPopupConnectMacro", arrayList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView dbConnectivityTest(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		String enDburlPwd = "";
		String decodeDburl = "";
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcqDynaDbConScriptPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			session.removeAttribute("dbConnectivityCheck");
			session.removeAttribute("erroDesc");
			try {
				enDburlPwd = URLEncoder.encode(request.getParameter("dburl"), "UTF-8");
				decodeDburl = URLDecoder.decode(enDburlPwd, "UTF-8");
				decodeDburl = decodeDburl.replaceAll("%", "%25");
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
			if (decodeDburl != null) {
				dataAcqdynaVb.setPopDbLink(decodeDburl.replace("@-:@", "&"));
			}
			String tempRetVal = getDataAcquisitionDynamicWb().dbConTest(dataAcqdynaVb);
			if ("ORACLE".equalsIgnoreCase(dataAcqdynaVb.getPopDbConnectivityType()) && tempRetVal.contains("0:-:")) {
				tempRetVal = getDataAcquisitionDynamicWb().dbConReTest(dataAcqdynaVb);
			}
			String[] retValArr = tempRetVal.split(":-:");
			String retVal = retValArr[0];
			String ErroDesc = retValArr[1].replaceAll("\"", "");
			session.setAttribute("dbConnectivityCheck", retVal);
			session.setAttribute("erroDesc", ErroDesc);
			return modelAndView;
		} catch (Exception ex) {
			ex.printStackTrace();
			return modelAndView;
		}
	}

	@SuppressWarnings("unchecked")
	public ModelAndView dbConnectivityPopUp(HttpServletRequest request, HttpServletResponse response) {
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
			modelAndView = new ModelAndView("DataAcqDynaDbConScriptPop");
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
					if ((ValidationUtil.isValid(constCheck)) && (constCheck.equalsIgnoreCase("ENCRYPT"))) {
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

	@SuppressWarnings("unchecked")
	public ModelAndView dataAcqVarScriptAdd(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		List<DataAcquisitionDynamicVb> tagList = new ArrayList<DataAcquisitionDynamicVb>();
		try {
			// List ServerTag =null;
			String VarNewRec = "";
			String decodestring = "";
			String pwdDecode = "";
			String retVal = "";
			HttpSession session = request.getSession();
			ExceptionCode exceptionCode = new ExceptionCode();
			session.removeAttribute("dbConnectivityCheck");
			modelAndView = new ModelAndView("DataAcqDynaDbConScriptPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			if (request.getParameter("newRec") != null) {
				VarNewRec = request.getParameter("newRec");
				dataAcqdynaVb.setDbPopOperation(VarNewRec);
			}
			tagList = dbConnectgenrateLiist(request, dataAcqdynaVb);
			StringBuilder scriptFormation = new StringBuilder();
			if (!tagList.isEmpty() && tagList.size() > 0) {
				scriptFormation.append("{DATABASE_TYPE:#CONSTANT$@!" + dataAcqdynaVb.getPopDbConnectivityType() + "#}");
				for (DataAcquisitionDynamicVb encrptCheck : tagList) {
					if ("yes".equalsIgnoreCase(encrptCheck.getEncryption())) {
						String encryptedvalue = Crypto.encrypt(encrptCheck.getTagValue(), encrptCheck.getTagName());
						scriptFormation.append("{" + encrptCheck.getTagName() + ":#ENCRYPT$@!" + encryptedvalue + "#}");
					} else {
						scriptFormation.append(
								"{" + encrptCheck.getTagName() + ":#CONSTANT$@!" + encrptCheck.getTagValue() + "#}");
					}
				}
				scriptFormation.append("{DB_URL:#CONSTANT$@!" + dataAcqdynaVb.getPopDbLink() + "#}");
			}
			dataAcqdynaVb.setSourceScriptType(scriptFormation.toString());
			exceptionCode = getDataAcquisitionDynamicWb().doDbInsertUpdateToDynVarTable(dataAcqdynaVb);
			retVal = exceptionCode.getErrorMsg();
			session.setAttribute("dbConnectivityCheck", retVal);
			return modelAndView;
		} catch (Exception ex) {
			ex.printStackTrace();
			return modelAndView;
		}
	}

	@SuppressWarnings("unchecked")
	public ModelAndView dataAcqConVarScriptAdd(HttpServletRequest request, HttpServletResponse response) {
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

	public List<DataAcquisitionDynamicVb> genrateLiist(HttpServletRequest request, DataAcquisitionDynamicVb vObjMain) {
		List<DataAcquisitionDynamicVb> list = new ArrayList<DataAcquisitionDynamicVb>();
		DataAcquisitionDynamicVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for (int i = 0; i < recordCount; i++) {
			vObject = new DataAcquisitionDynamicVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			if (request.getParameter("txtTemplateName" + i) != null)
				vObject.setTemplateName(request.getParameter("txtTemplateName" + i));
			if (request.getParameter("txtTemplateDesc" + i) != null)
				vObject.setTemplateDesc(request.getParameter("txtTemplateDesc" + i));
			if (request.getParameter("chkmandatoryFlag" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("chkmandatoryFlag" + i)))
					vObject.setMandatoryFlag(request.getParameter("chkmandatoryFlag" + i));
			if (request.getParameter("txtFilePattern" + i) != null)
				vObject.setFilePattern(request.getParameter("txtFilePattern" + i));
			if (request.getParameter("txtExcelFilePattern" + i) != null)
				vObject.setExcelFilePattern(request.getParameter("txtExcelFilePattern" + i));
			if (request.getParameter("txtExcelTemplateId" + i) != null)
				vObject.setExcelTemplateId(request.getParameter("txtExcelTemplateId" + i));
			if (request.getParameter("lstAcquisitionProcessType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstAcquisitionProcessType" + i)))
					vObject.setAcquisitionProcessType(request.getParameter("lstAcquisitionProcessType" + i));
			if (request.getParameter("lstConnectivityType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstConnectivityType" + i)))
					vObject.setConnectivityType(request.getParameter("lstConnectivityType" + i));
			if (request.getParameter("txtConnectivityDetails" + i) != null)
				vObject.setConnectivityDetails(request.getParameter("txtConnectivityDetails" + i));
			if (request.getParameter("lstDatabaseType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstDatabaseType" + i)))
					vObject.setDatabaseType(request.getParameter("lstDatabaseType" + i));
			if (request.getParameter("txtDatabaseConnectivityDetails" + i) != null)
				vObject.setDatabaseConnectivityDetails(request.getParameter("txtDatabaseConnectivityDetails" + i));
			if (request.getParameter("txtServerFolderDetails" + i) != null)
				vObject.setServerFolderDetails(request.getParameter("txtServerFolderDetails" + i));
			if (request.getParameter("lstSourceScriptType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstSourceScriptType" + i)))
					vObject.setSourceScriptType(request.getParameter("lstSourceScriptType" + i));
			if (request.getParameter("txtSourceServerScript" + i) != null)
				vObject.setSourceServerScript(request.getParameter("txtSourceServerScript" + i));
			if (request.getParameter("lstTargetScriptType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstTargetScriptType" + i)))
					vObject.setTargetScriptType(request.getParameter("lstTargetScriptType" + i));
			if (request.getParameter("txtTargetServerScript" + i) != null)
				vObject.setTargetServerScript(request.getParameter("txtTargetServerScript" + i));
			if (request.getParameter("lstreadinessScriptType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstreadinessScriptType" + i)))
					vObject.setReadinessScriptType(request.getParameter("lstreadinessScriptType" + i));
			if (request.getParameter("txtAcquisitionReadinessScripts" + i) != null)
				vObject.setAcquisitionReadinessScripts(request.getParameter("txtAcquisitionReadinessScripts" + i));
			if (request.getParameter("lstPreactivityScriptType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstPreactivityScriptType" + i)))
					vObject.setPreactivityScriptType(request.getParameter("lstPreactivityScriptType" + i));
			if (request.getParameter("txtPreactivityScripts" + i) != null)
				vObject.setPreactivityScripts(request.getParameter("txtPreactivityScripts" + i));
			if (request.getParameter("lstIntegrityScriptType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstIntegrityScriptType" + i)))
					vObject.setIntegrityScriptType(request.getParameter("lstIntegrityScriptType" + i));
			if (request.getParameter("txtIntegrityScriptName" + i) != null)
				vObject.setIntegrityScriptName(request.getParameter("txtIntegrityScriptName" + i));
			if (request.getParameter("lstFrequencyProcess" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstFrequencyProcess" + i)))
					vObject.setFrequencyProcess(request.getParameter("lstFrequencyProcess" + i));
			if (ValidationUtil.isValid(request.getParameter("txtProcessSequence" + i))) {
				if (request.getParameter("txtProcessSequence" + i) != null)
					vObject.setProcessSequence(request.getParameter("txtProcessSequence" + i));
			} else {
				if (!ValidationUtil.isValid(request.getParameter("txtProcessSequence" + i))
						|| request.getParameter("txtProcessSequence" + i) == null)
					vObject.setProcessSequence("0");
			}
			if (request.getParameter("txtAdfstartDay" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("txtAdfstartDay" + i)))
					vObject.setAdfStartDay(request.getParameter("txtAdfstartDay" + i));
			if (request.getParameter("txtAdfStartTime" + i) != null)
				vObject.setAdfStartTime(request.getParameter("txtAdfStartTime" + i));
			if (request.getParameter("txtAdfEndday" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("txtAdfEndday" + i)))
					vObject.setAdfEndDay(request.getParameter("txtAdfEndday" + i));
			if (request.getParameter("txtAdfEndTime" + i) != null)
				vObject.setAdfEndTime(request.getParameter("txtAdfEndTime" + i));
			if (request.getParameter("chkaccessPermission" + i) != null)
				vObject.setAccessPermission(request.getParameter("chkaccessPermission" + i));
			if (request.getParameter("txtDateLastExtraction" + i) != null)
				vObject.setDateLastExtraction(request.getParameter("txtDateLastExtraction" + i));
			if (request.getParameter("chkdebugMode" + i) != null)
				vObject.setDebugMode(request.getParameter("chkdebugMode" + i));
			if (request.getParameter("lstRecordIndicator" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator" + i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator" + i)));
			if (request.getParameter("lstDataAcqStatus" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstDataAcqStatus" + i)))
					vObject.setDataAcqStatus(Integer.parseInt(request.getParameter("lstDataAcqStatus" + i)));
			if (request.getParameter("htxtMaker" + i) != null)
				if (!"".equalsIgnoreCase(request.getParameter("htxtMaker" + i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker" + i)));
			if (request.getParameter("htxtVerifier" + i) != null)
				if (!"".equalsIgnoreCase(request.getParameter("htxtVerifier" + i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier" + i)));
			if (request.getParameter("htxtDateCreated" + i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated" + i));
			if (request.getParameter("chk" + i) != null) {
				if ("on".equalsIgnoreCase(request.getParameter("chk" + i))) {
					vObject.setChecked(true);
				}
			}

			if (request.getParameter("lstRttNextIntervalType" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstRttNextIntervalType" + i)))
					vObject.setRttNextIntervalType(request.getParameter("lstRttNextIntervalType" + i));

			if (request.getParameter("txtMajorBuild" + i) != null)
				vObject.setMajorBuild(request.getParameter("txtMajorBuild" + i));

			if (request.getParameter("txtRttEveryXMins" + i) != null)
				vObject.setRttEveryXMins(request.getParameter("txtRttEveryXMins" + i));

			if (request.getParameter("txtBuildRunFlag" + i) != null) {
				if ("on".equalsIgnoreCase(request.getParameter("txtBuildRunFlag" + i))) {
					vObject.setBuildRunFlag("Y");
				}
			} else {
				vObject.setBuildRunFlag("N");
			}

			if (request.getParameter("htxtnewflag" + i) != null) {
				if ("true".equalsIgnoreCase(request.getParameter("htxtnewflag" + i)))
					vObject.setNewRecord(true);
			}
			if (request.getParameter("lstTemplateControlStatus" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstTemplateControlStatus" + i)))
					vObject.setTemplateControlStatus(request.getParameter("lstTemplateControlStatus" + i));
			if (request.getParameter("txtSubAdfNumber" + i) != null)
				vObject.setSubAdfNumber(request.getParameter("txtSubAdfNumber" + i));
			list.add(vObject);
		}
		return list;
	}

	public ModelAndView ScriptConnectivityPopUp(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			ArrayList arrayList = new ArrayList();
			String ScriptData = null;
			String Scriptdet = null;
			String ScriptMes = null;
			modelAndView = new ModelAndView("DataAcqDynamicScriptPop");
			DataAcquisitionDynamicVb dataAcqdynaVb = new DataAcquisitionDynamicVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcqdynaVb);
			binder.bind(request);
			if (request.getParameter("ScriptMes") != null) {
				ScriptMes = request.getParameter("ScriptMes");
			}
			if (request.getParameter("ScriptDet") != null) {
				Scriptdet = request.getParameter("ScriptDet");
			}
			try {
				ScriptData = getDataAcquisitionDynamicDao().getScriptQuery(Scriptdet);
				arrayList.add(ScriptData);
				arrayList.add(ScriptMes);
			} catch (Exception e) {
				arrayList.add("");
				arrayList.add(ScriptMes);
			}
			session.setAttribute("QueryPopupScriptMacro", arrayList);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public List<DataAcquisitionDynamicVb> dbConnectgenrateLiist(HttpServletRequest request,
			DataAcquisitionDynamicVb vObjMain) {
		List<DataAcquisitionDynamicVb> list = new ArrayList<DataAcquisitionDynamicVb>();
		DataAcquisitionDynamicVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtDBOffset"));
		for (int i = 0; i < recordCount; i++) {
			vObject = new DataAcquisitionDynamicVb();
			if (request.getParameter("dynamicTd" + i) != null)
				vObject.setTagValue(request.getParameter("dynamicTd" + i));

			if (request.getParameter("dynamicTag" + i) != null)
				vObject.setTagName(request.getParameter("dynamicTag" + i));

			if (request.getParameter("dynamicEncrypt" + i) != null)
				vObject.setEncryption(request.getParameter("dynamicEncrypt" + i));
			list.add(vObject);
		}
		return list;
	}
}