package com.vision.download;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

public class JSPRenderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		HttpServletResponseWrapper responseWrapper = getResponseWraper(response);
	    request.getRequestDispatcher((String) request.getAttribute("JSP_NAME")).include(request, responseWrapper);
	    String content = responseWrapper.toString();
	}
	private HttpServletResponseWrapper getResponseWraper(HttpServletResponse response){
		 HttpServletResponseWrapper responseWrapper = new HttpServletResponseWrapper(response) {
	            private final StringWriter sw = new StringWriter();

	            @Override
	            public PrintWriter getWriter() throws IOException {
	                return new PrintWriter(sw);
	            }

	            @Override
	            public String toString() {
	                return sw.toString();
	            }
	        };
	      return responseWrapper;
	}
}
