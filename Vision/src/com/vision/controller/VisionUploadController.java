package com.vision.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FileInfoVb;
import com.vision.vb.VisionUploadVb;
import com.vision.wb.VisionUploadWb;

public class VisionUploadController extends MultiActionController {
	private VisionUploadWb visionUploadWb;

	public ModelAndView redirect(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionUpload");
			ArrayList arrayList = getVisionUploadWb().getPageLoadValues();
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
			logger.error("Exception in redirect method.", e);
			return modelAndView;
		}
	}

	public ModelAndView clear(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try {
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionUpload");
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			request.getSession().setAttribute("childPageLoadValues", "");
			binder.bind(request);
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception in redirect method.", e);
			return modelAndView;
		}
	}

	public ModelAndView listFilesFromFtpServer(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList arrayList = new ArrayList<Object>();
		try {
			ExceptionCode exceptionCode = new ExceptionCode();
			modelAndView = new ModelAndView("VisionFileDownload");
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);
			String groupBy = "Date";
			if ("T".equalsIgnoreCase(fileInfoVb.getGroupBy())) {
				groupBy = "Table";
			} else if ("B".equalsIgnoreCase(fileInfoVb.getGroupBy())) {
				groupBy = "Build";
			}
			if (fileInfoVb.getDownloadType() == 2) {
				exceptionCode = getVisionUploadWb().listFilesFromFtpServer(fileInfoVb.getDownloadType(), groupBy);
			} else {
				exceptionCode = getVisionUploadWb().listTableUploadLogs(fileInfoVb.getDownloadType(), groupBy);
			}
			arrayList.add(fileInfoVb);
			arrayList.add(exceptionCode);
			request.getSession().setAttribute("childPageLoadValues", arrayList);
			return modelAndView;
		} catch (Exception e) {
			request.getSession().removeAttribute("childPageLoadValues");
			RuntimeCustomException ex = (RuntimeCustomException) e;
			ExceptionCode exceptionCode1 = new ExceptionCode();
			exceptionCode1 = ex.getCode();
			exceptionCode1.setErrorMsg(exceptionCode1.getErrorMsg().replaceAll("\n", ""));
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			e.printStackTrace();
			return modelAndView;
		}
	}

	public void downloadFilesFromFtp(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			modelAndView = new ModelAndView("VisionFileDownload");
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);
			String files = "";
			if (ValidationUtil.isValid(request.getParameter("txtSelecteFiles")))
				files = request.getParameter("txtSelecteFiles");
			exceptionCode = getVisionUploadWb().fileDownloadNew(fileInfoVb.getDownloadType(), files, "", "", "", "", "",
					null);
			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else if (exceptionCode.getErrorCode() == 3) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}

	public void downloadBuildLogFileFromFtp(HttpServletRequest request, HttpServletResponse response) {
		try {
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);
			String files = "";
			String strBuildNumber = "";
			String strBuild = "";
			if (ValidationUtil.isValid(request.getParameter("txtSelecteFiles")))
				files = request.getParameter("txtSelecteFiles");
			if (ValidationUtil.isValid(request.getParameter("txtBuildNumber")))
				strBuildNumber = request.getParameter("txtBuildNumber");
			if (ValidationUtil.isValid(request.getParameter("txtBuild")))
				strBuild = request.getParameter("txtBuild");

			if (ValidationUtil.isValid(request.getParameter("txtBuildNoLog")))
				strBuildNumber = request.getParameter("txtBuildNoLog");
			if (ValidationUtil.isValid(request.getParameter("txtBuildNameLog")))
				strBuild = request.getParameter("txtBuildNameLog");
			ExceptionCode exceptionCode = getVisionUploadWb().fileDownload(3, files, strBuildNumber, strBuild);
			if (exceptionCode.getErrorCode() == 1) {
				response.setStatus(HttpServletResponse.SC_OK);
			} else {
				response.setStatus(5);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}

	public ModelAndView visionUpload(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList arrayList = new ArrayList<Object>();
		try {
			modelAndView = new ModelAndView("VisionFileUpload");
			return modelAndView;
		} catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

	public ModelAndView uploadFilesToFtp(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try {
			modelAndView = new ModelAndView("VisionFileUpload");
			boolean isMultipart = ServletFileUpload.isMultipartContent(request);
			if (!isMultipart) {
				exceptionCode = CommonUtils.getResultObject("Vision Upload", Constants.FILE_UPLOAD_REMOTE_ERROR,
						"Upload", "");
				;
				modelAndView.addObject("ExceptionCode", exceptionCode);
				return modelAndView;
			}
			MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
			Iterator fileNames = multipartRequest.getFileNames();
			while (fileNames.hasNext()) {
				String fileName = (String) fileNames.next();
				// System.out.println("***** fileName = " + fileName);
				MultipartFile file = multipartRequest.getFile(fileName);
				// System.out.println("***** file size : " + file.getSize());
				// System.out.println("***** Original Filename : " +
				// file.getOriginalFilename());
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(file.getOriginalFilename());
				fileInfoVb.setData(file.getBytes());
				if (ValidationUtil.isValid(fileInfoVb.getName())) {
					exceptionCode = getVisionUploadWb().doUpload(fileInfoVb.getName(), fileInfoVb.getData());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
						modelAndView.addObject("ExceptionCode", exceptionCode);
					}
				}
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		} catch (Exception e) {
			RuntimeCustomException ex = (RuntimeCustomException) e;
			modelAndView.addObject("ExceptionCode", ex.getCode());
			e.printStackTrace();
			return modelAndView;
		}
	}

	/*
	 * public ModelAndView uploadFilesToFtp(HttpServletRequest
	 * request,HttpServletResponse response){ ModelAndView modelAndView = null;
	 * try{ modelAndView = new ModelAndView("VisionFileUpload"); boolean
	 * isMultipart = ServletFileUpload.isMultipartContent(request);
	 * ArrayList<VisionUploadVb> lUploadFiles = new ArrayList<VisionUploadVb>();
	 * if (!isMultipart) { return modelAndView; }else{ FileItemFactory factory =
	 * new DiskFileItemFactory(); ServletFileUpload upload = new
	 * ServletFileUpload(factory); List items = null; items =
	 * upload.parseRequest(request); Iterator itr = items.iterator(); while
	 * (itr.hasNext()) { FileItem item = (FileItem) itr.next();
	 * System.out.println("***** fileName = " + item.getFieldName());
	 * System.out.println("***** Original Filename : " + item.getSize()); }
	 * 
	 * } return modelAndView; }catch (Exception e) { e.printStackTrace(); return
	 * modelAndView; } }
	 */
	public VisionUploadWb getVisionUploadWb() {
		return visionUploadWb;
	}

	public void setVisionUploadWb(VisionUploadWb visionUploadWb) {
		this.visionUploadWb = visionUploadWb;
	}

	public ModelAndView add(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<VisionUploadVb> accountBucketsList = new ArrayList<VisionUploadVb>();
		try {
			modelAndView = new ModelAndView("VisionUpload");
			VisionUploadVb visionUploadVb = new VisionUploadVb();
			ServletRequestDataBinder binder = createBinder(request, visionUploadVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, visionUploadVb);
			exceptionCode.setOtherInfo(visionUploadVb);
			ExceptionCode exceptionCode1 = getVisionUploadWb().insertRecord(exceptionCode, accountBucketsList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
			return modelAndView;
		} catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView queryResults(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		try {
			modelAndView = new ModelAndView("VisionUpload");
			VisionUploadVb visionUploadVb = new VisionUploadVb();
			ServletRequestDataBinder binder = createBinder(request, visionUploadVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUploadWb().getQueryResults(visionUploadVb);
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

	public List<VisionUploadVb> genrateLiist(HttpServletRequest request, VisionUploadVb vObjMain) {
		List<VisionUploadVb> list = new ArrayList<VisionUploadVb>();
		VisionUploadVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for (int i = 0; i < recordCount; i++) {
			vObject = new VisionUploadVb();
			if (request.getParameter("lstVisionUploadStatus" + i) != null)
				if (!"-1".equalsIgnoreCase(request.getParameter("lstVisionUploadStatus" + i)))
					vObject.setUploadStatus(Integer.parseInt(request.getParameter("lstVisionUploadStatus" + i)));

			if (request.getParameter("txtTableSequence" + i) != null)
				vObject.setUploadSequence(request.getParameter("txtTableSequence" + i));

			if (request.getParameter("txtTableName" + i) != null)
				vObject.setTableName(request.getParameter("txtTableName" + i).trim());

			if (request.getParameter("txtFileName" + i) != null)
				vObject.setFileName(request.getParameter("txtFileName" + i));

			if (request.getParameter("htxtDateCreated" + i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated" + i));

			if (request.getParameter("chk" + i) != null) {
				if ("on".equalsIgnoreCase(request.getParameter("chk" + i))) {
					vObject.setChecked(true);
				}
			}
			if (request.getParameter("htxtUploadDate" + i) != null)
				vObject.setUploadDate(request.getParameter("htxtUploadDate" + i));

			if (request.getParameter("htxtnewflag" + i) != null) {
				if ("true".equalsIgnoreCase(request.getParameter("htxtnewflag" + i))) {
					vObject.setNewRecord(true);
				}
			}
			if (request.getParameter("htxtMaker" + i) != null)
				if (!"".equalsIgnoreCase(request.getParameter("htxtMaker" + i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker" + i)));

			if (request.getParameter("htxtVerifier" + i) != null)
				if (!"".equalsIgnoreCase(request.getParameter("htxtVerifier" + i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier" + i)));
			vObject.setVerificationRequired(false);
			list.add(vObject);
		}
		return list;
	}

	public void downloadAdfLogFileFromFtp(HttpServletRequest request, HttpServletResponse response) {
		try {
			FileInfoVb fileInfoVb = new FileInfoVb();
			ServletRequestDataBinder binder = createBinder(request, fileInfoVb);
			binder.bind(request);
			String files = "";
			String strAdfNumber = "";
			String strAdfFrequency = "";
			String strAdfNode = "";// Node from which the logs will be
									// displayed.

			if (ValidationUtil.isValid(request.getParameter("txtBuildNoLog")))
				strAdfNumber = request.getParameter("txtBuildNoLog");
			strAdfNode = getVisionUploadWb().getVisionUploadDao().getNodeWithAdfNumber(strAdfNumber);
			ExceptionCode exceptionCode = getVisionUploadWb().fileDownloadForAdf(3, files, strAdfNumber, strAdfNode);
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
			e.printStackTrace();
			return;
		}
	}

}