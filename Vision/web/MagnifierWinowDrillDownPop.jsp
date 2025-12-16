<%@page import="com.vision.vb.MagnifierResultVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true"
	import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script src="js/jquery-ui.js"></script>
<%
	/* JSP Variables Initialisation */
	String strResult = "";
	ArrayList arrListMain = null;
	ArrayList queryResult = null;
	long intMaker = 0;
	int intApproveEnabling = 0;
	int intRecCount = 0;
	int Ctr = 0;
	int pageSize = 20;
	String strArrFlag[] = null;
	String strLastMove = "NEXT";
	int intDisplaySize = 20;
	int intPreviousCount = 0;
	int intNextCount = 0;
	MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
	ArrayList arrListMenuGroup = null;
	ExceptionCode exceptionCode = null;
	if (request.getAttribute("ExceptionCode") != null) {
		exceptionCode = (ExceptionCode) request.getAttribute("ExceptionCode");
		magnifierResultVb = (MagnifierResultVb) exceptionCode.getOtherInfo();
		arrListMain = (ArrayList) exceptionCode.getResponse();
		if(arrListMain != null)
			intRecCount = arrListMain.size();
	}
	if(magnifierResultVb == null)
		magnifierResultVb = new MagnifierResultVb();
	long totalRows = magnifierResultVb.getTotalRows();
	int index = (magnifierResultVb.getInternalStatus() == 0 ? 1
			: magnifierResultVb.getInternalStatus());
	int displayMessage = (((index - 1) * pageSize) + 1);
	long dispMsgTot = ((index * pageSize) > magnifierResultVb
			.getTotalRows() ? magnifierResultVb.getTotalRows()
			: (index * pageSize));
	long rowsCount = magnifierResultVb.getTotalRows();
%>
<script>
if($('#commonOverlay').length=="0"){
	$('body').append('<div id="commonOverlay"></div>');
}
if(document.getElementById('lightcontent')){
    var c=$('#lightcontent').attr('class');
    if(c!='white_overlaycontent ui-draggable expand' && c!='white_overlaycontent ui-draggable expand1' && c!='white_overlaycontent expand' && c!='white_overlaycontent expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
        if(screen.height<=768){
        	$('.white_overlaycontent').toggleClass("expand1");
        }else{
        	$('.white_overlaycontent').toggleClass("expand");
        }
	}
} 
$( "#lightcontentreview" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});
if(document.getElementById('txtRecodCount').value>2){
	/* document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block'; */
	$('#lightcontentreview').show();
	$('#fadecontentreview').show();
}else{
	/* document.getElementById('lightcontentreview').style.display='block';
	document.getElementById('fadecontentreview').style.display='block'; */
	$('#lightcontentreview').show();
	$('#fadecontentreview').show();
}
fnRevDrag();
var targetField1 = "<%=magnifierResultVb.getTargetField1()%>";
var targetField2 = "<%=magnifierResultVb.getTargetField2()%>";
var targetFieldDesc = "<%=magnifierResultVb.getTargetFieldDesc()%>";
	function displayDetailsMagPop(value1, value2, value3, highid) {
		if (highid == "0") {
			if (targetField1 != "") {
				document.getElementById(targetField1).value = document.getElementById('autodisp1').value;
			}
			if(targetField2 == "Y"){
				fnValidatePromptDetails();
			}else{
				if (targetField2 != "") {
					document.getElementById(targetField2).value = document.getElementById('autodisp2').value;
				}
			}
			if (targetFieldDesc != "") {
				document.getElementById(targetFieldDesc).value = document.getElementById('autodisp3').value;
				$('#'+targetFieldDesc).trigger("liszt:updated");
			}
		} else {
			if (targetField1 != "") {
				document.getElementById(targetField1).value = document
						.getElementById(highid + 'par1').value;
				document.getElementById(targetField1).focus();
			}
			if(targetField2 == "Y"){
				fnValidatePromptDetails();
			}else{			
				if (targetField2 != "") {
					document.getElementById(targetField2).value = document.getElementById(highid + 'par2').value;
				}
			}
			if (targetFieldDesc != "") {
				document.getElementById(targetFieldDesc).value = document.getElementById(highid + 'par3').value;
			}
		}
		/* document.getElementById('lightcontentreview').style.display = 'none';
		document.getElementById('fadecontentreview').style.display = 'none'; */
		$('#lightcontentreview').hide();
    	$('#fadecontentreview').hide();
		if ($('#lightcontentreviewLevel > #uniqueOverlay')) {
			$('#lightcontentreviewLevel > #uniqueOverlay').remove();
		}
		if ($('#lightcontentReviewLabel > #uniqueOverlay')) {
			$('#lightcontentReviewLabel > #uniqueOverlay').remove();
		}
		if ($('#lightcontentSelection > #uniqueOverlay')) {
			$('#lightcontentSelection > #uniqueOverlay').remove();
		}
		if ($('#dialog1Pop > #commonOverlay')) {
			$('#dialog1Pop > #commonOverlay').remove();
		}
		if ($('#dialog1 > #commonOverlay')) {
			$('#dialog1 > #commonOverlay').remove();
		}
		if ($('#dialog2 > #uniqueOverlay')) {
			$('#dialog2 > #uniqueOverlay').remove();
		}
		if ($('body > #uniqueOverlay')) {
			$('body > #uniqueOverlay').remove();
		}
		
		getPromptDetails();
	}
	function navPageMag(d) {
		var index = parseInt(document
				.getElementById("txtMagnifierInternalStatus").value);
		if (index == 0)
			index = index + 1;
		index += d;
		refreshDataProvider2(index);
	}
	var ajx_req1;
	function refreshDataProvider2(start) {
		document.getElementById("txtMagnifierCurrentPage").value = start;
		document.getElementById("txtMagnifierInternalStatus").value = start;
		var mydata = $("form#mag_winpopup").serialize();

		if (ajx_req1) {
			ajx_req1.abort();
		}
		ajx_req1 = $
				.ajax({
					type : "POST",
					url : 'MagnifierWindowDrillDownProp.html',
					data : mydata,
					beforeSend : function() {
						showProgressBar();
					},
					complete : function() {
						hideProgressBar();
						var numberOfCol=document.getElementById('numberOfCols').value;
						if(numberOfCol==2 || numberOfCol==0){
			          		$('.slidingDiv1 > .display1').dataTable( {
			     		 		"scrollY":"450px",
			     		 		"scrollCollapse": true,
			     		 		"paging": false,
			     		 		"searching": false,
			     		 		"info": false,
			     		 		"ordering": false,
			     		 		"destroy": false,
			     		 		"bAutoWidth": false,
			    	            "columns": [
			    					{ width: '20%'},{ width: '80%' }
			                          ]
			     		 	  }); 
			          	}else if(numberOfCol==3){
			          		$('.slidingDiv1 > .display1').dataTable( {
			     		 		"scrollY":"450px",
			     		 		"scrollCollapse": true,
			     		 		"paging": false,
			     		 		"searching": false,
			     		 		"info": false,
			     		 		"ordering": false,
			     		 		"destroy": false,
			     		 		"bAutoWidth": false,
			    	            "columns": [
					    					{ width: '15%'},{width: '15%'},{ width: '70%' }
			                          ]
			     		 	  }); 
			          	}else{
			          		$('.slidingDiv1 > .display1').dataTable( {
			     		 		"scrollY":"450px",
			     		 		"scrollCollapse": true,
			     		 		"paging": false,
			     		 		"searching": false,
			     		 		"info": false,
			     		 		"ordering": false,
			     		 		"destroy": false,
			     		 		"bAutoWidth": false,
			    	            "columns": [
					    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
			                          ]
			     		 	  }); 
			          	}
						$('#lightcontentreview').show();
						$('#lightcontentreview').show();
					},
					success : function(response, textStatus, xhr) {
						 $('#lightcontentreview').html(response);
					},
					error : function(xhr, textStatus, errorThrown){
						$('#lightcontentreview').html(
							'<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
					}
				});
	}
</script>
<script>
var queryString='';
var width1 = '';
var width2 = '';
var width3 = '';
function fnMagnifierContent(numberOfCol){
	
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

     	$(".slidingDiv").slideToggle();
         $(this).toggleClass("expanded");

         
         if(screen.height<=768){
         	$('.white_overlaycontent').toggleClass("expand1");
         }else{
         	$('.white_overlaycontent').toggleClass("expand");
         }
         $('#lightcontent').removeAttr('style');
         $('#lightcontent').css('display','block');
         $('#lightcontent').css('cursor','move');
         $('#lightcontent').css('z-index','1002');
         var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
     }
		if(ajx_req1){
			ajx_req1.abort();
		}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindowDrillDownProp.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	/* document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none'; */
        	$('#lightcontentreview').hide();
        	$('#fadecontentreview').hide();
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
			if(numberOfCol==2 || numberOfCol==0){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
    					{ width: '20%'},{ width: '80%' }
                          ]
     		 	  }); 
          	}else if(numberOfCol==3){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '15%'},{width: '15%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else{
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
                          ]
     		 	  }); 
          	} 
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
        	if(errorMsg != 'Resend'){
	        	if(output!="" && output!="0"){
			 		$('#lightcontentreview').html(output);
		    	}else{
			 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
		    	}
        	}else{
        		fnMagnifierContent(numberOfCol);
        	}
		}
	  });
}
function fnSample(txtSearch,query,targetField1, targetField2, targetField3, header1, header3, header2, title, numberOfCol,desc){
	if(stringHasValue(document.getElementById(txtSearch).value)){
		var txttargetField1=document.getElementById(targetField1).value;
		var txttargetField2=document.getElementById(targetField2).value;
		var txttargetField3=document.getElementById(targetField3).value; 
		var txtheader1=document.getElementById(header1).value;
		var txtheader2=document.getElementById(header2).value;
		var txtheader3=document.getElementById(header3).value;
		var txtnumberOfCol=document.getElementById(numberOfCol).value;
		var txtTitle=document.getElementById(title).value;
		var txtDesc=document.getElementById(desc).value;
		if(stringHasValue(document.getElementById(txtSearch).value)){
			var txtSearchDesc = document.getElementById(txtSearch).value;
			var SampleQuery=document.getElementById(query).value;
			var addValue=txtDesc;
			if(SampleQuery.indexOf(" UNION ")!=-1){
				var UnionQuerySplit=SampleQuery.split("UNION");
				var localTest="AND UPPER("+addValue+") LIKE UPPER('%"
				if(UnionQuerySplit[0].indexOf(localTest)!=-1){
					var tem1=UnionQuerySplit[0].split(localTest);
					UnionQuerySplit[0]=tem1[0];
				}
				if(UnionQuerySplit[1].indexOf(localTest)!=-1){
					var tem1=UnionQuerySplit[1].split(localTest);
					UnionQuerySplit[1]=tem1[0];
				}
				 var CleanSearch = encodeURIComponent(txtSearchDesc);
				var EditedQuery=UnionQuerySplit[0]+" AND UPPER("+addValue+") LIKE UPPER(___"+CleanSearch+"---!) UNION "+UnionQuerySplit[1];
			}else {
				if(SampleQuery.indexOf("+")==-1){
					
				}else{
					SampleQuery=SampleQuery.replace("+","------");
				}
				var matchesCount = SampleQuery.split("'%").length - 1;
				var matCount = SampleQuery.split("%'").length - 1;
				for(var i=0;i<=matchesCount;i++){
					if(SampleQuery.indexOf("'%")==-1){
						
					}else{
						SampleQuery=SampleQuery.replace("'%"," ___");
					}
				}
				for(var i=0;i<=matCount;i++){
				if(SampleQuery.indexOf("%'")==-1){
						
				}else{
					SampleQuery=SampleQuery.replace("%'","---! ");
				}
				}
				if(SampleQuery.indexOf("AND 1=1")==-1){
					var matchesCount = SampleQuery.split("ORDER BY").length - 1;
					if(matchesCount==1){
						var QuerySplitOrder=SampleQuery.split("ORDER BY");
					    var CleanSearch = encodeURIComponent(txtSearchDesc); 
						var EditedQuery =QuerySplitOrder[0]+" AND 1=1 "+" AND UPPER("+addValue+") LIKE UPPER(___"+CleanSearch+"---!) "+" ORDER BY "+QuerySplitOrder[1];
					
						}else{
						    var CleanSearch = encodeURIComponent(txtSearchDesc);
							var EditedQuery="SELECT * FROM ("+SampleQuery+") t1"+" WHERE UPPER("+addValue+") LIKE UPPER(___"+CleanSearch+"---!)" ;
							
						}
				}else{
					var matchesCount = SampleQuery.split("ORDER BY").length - 1;
					if(matchesCount==1){
						var QuerySplitOrder=SampleQuery.split("AND 1=1");
						var QuerySplitOrderSec=SampleQuery.split("ORDER BY");
						var CleanSearch = encodeURIComponent(txtSearchDesc);
						var EditedQuery =QuerySplitOrder[0]+" AND 1=1 "+" AND UPPER("+addValue+") LIKE UPPER(___"+CleanSearch+"---!) "+" ORDER BY "+QuerySplitOrderSec[1];
						}else{
							 var CleanSearch = encodeURIComponent(txtSearchDesc);
							 var EditedQuery="SELECT * FROM ("+SampleQuery+") t1"+" WHERE UPPER("+addValue+") LIKE UPPER(___"+CleanSearch+"---!)" ;
						}
					}
		   }
		}
		fnQueryString(txttargetField1, txttargetField2, txttargetField3, txtheader1, txtheader3, txtheader2, txtTitle, EditedQuery, txtnumberOfCol,txtDesc);
	}else{
		$.msgBox({
		    title:"<message:message code='search' javaScriptEscape='true' />",
		    content:"<message:message code='alertDescription' javaScriptEscape='true' />",
		    type:"error",
		    afterClose: function() {document.getElementById(txtSearch).focus();}
		});
		return false;
	}
}

function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol,des){
	queryString = '';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>"
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	
	if(des != '')
		queryString=queryString+'&description='+des;	

	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnMagnifierContent(numberOfCol);
}
</script>
<FORM NAME="mag_winpopup" id="mag_winpopup" METHOD="POST">
	<!-- Pagination Perpose -->
	<input type="hidden" name="currentPage" id="txtMagnifierCurrentPage" value="<%=magnifierResultVb.getCurrentPage()%>" /> 
	<input type="hidden" name="totalRows" value="<%=magnifierResultVb.getTotalRows()%>" /> 
	<input type="hidden" name="internalStatus" id="txtMagnifierInternalStatus" value="<%=magnifierResultVb.getInternalStatus()%>" /> 
	<input type="hidden" name="txtRecodCount" id="txtRecodCount" value="<%=intRecCount%>" /> 
	<input type="hidden" name="query" id="query" value="<%=magnifierResultVb.getQuery()%>" /> 
	<input type="hidden" name="header1" id="header1" value="<%=magnifierResultVb.getHeader1()%>" /> 
	<input type="hidden" name="header2" id="header2" value="<%=magnifierResultVb.getHeader2()%>" /> 
	<input type="hidden" name="header3" id="header3" value="<%=magnifierResultVb.getHeader3()%>" /> 
	<input type="hidden" name="targetField1" id="targetField1" value="<%=magnifierResultVb.getTargetField1()%>" /> 
	<input type="hidden" name="targetField2" id="targetField2" value="<%=magnifierResultVb.getTargetField2()%>" /> 
	<input type="hidden" name="targetFieldDesc" id="targetFieldDesc" value="<%=magnifierResultVb.getTargetFieldDesc()%>" /> 
	<input type="hidden" name="numberOfCols" id="numberOfCols" value="<%=magnifierResultVb.getNumberOfCols()%>" /> 
	<input type="hidden" name="makerName" id="txtmakerName"value="<%=magnifierResultVb.getMakerName()%>" /> 
	<input type="hidden" name="coumnOneWidth" value="<%=magnifierResultVb.getCoumnOneWidth()%>" />
	<input type="hidden" name="coumnTowWidth" value="<%=magnifierResultVb.getCoumnTowWidth()%>" /> 
	<input type="hidden" name="coumnThreeWidth" value="<%=magnifierResultVb.getCoumnThreeWidth()%>" />
	<input	type="hidden" id="txtErrorMsg" value="<%=exceptionCode.getErrorMsg()%>" />
	<input	type="hidden" name="description" id="txtDescription" value="<%=magnifierResultVb.getDescription()%>" />
	<input type="hidden" name="csrfPreventionSalt" id="txtCsrfPreventionSalt" value="<c:out value='${csrfPreventionSalt}'/>"/>

	<div class="wowwindow-controlbar">
		<div class="close" style="cursor: pointer; margin-top: 5px;"
			onClick="lightclosereview();"></div>
		<span class="wowwindow-title"><%=magnifierResultVb.getMakerName()%></span>
	</div>
	<div class="slidingDiv1" style="display: block;padding-top:0px !important;">
		<table border="0"  id="tableID"  width="100%" cellpadding="0" cellspacing="1" style="padding-top: 0px;">
			<tr>
				<td nowrap id="tdID"><message:message code="search" /></td>
				<td id="tdID" nowrap>
					<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="search" style="width: 275px;text-transform: uppercase;" id="txtSearch" value="" />
					<img src="resources/themes/images/nav_screen_23.png" id="imgSearch" class="magimg" onclick="fnSample('txtSearch','query','targetField1', 'targetField2', 'targetFieldDesc', 'header1', 'header3', 'header2', 'txtmakerName', 'numberOfCols','txtDescription')" />
				</td>
			</tr>
		</table>
		<table class="display1" id="gridtableID2" style="margin-left:0px !important;margin-right:0px !important;">
			<thead>
				<%if (!"".equalsIgnoreCase(magnifierResultVb.getHeader1())) {%>
					<th class="ui-state-default" nowrap="nowrap"><%=magnifierResultVb.getHeader1()%></th>
				<%}if (!"".equalsIgnoreCase(magnifierResultVb.getHeader2())) {%>
					<th class="ui-state-default" nowrap="nowrap"><%=magnifierResultVb.getHeader2()%></th>
				<%}if (!"".equalsIgnoreCase(magnifierResultVb.getHeader3())) {%>
					<th class="ui-state-default" nowrap="nowrap"><%=magnifierResultVb.getHeader3()%></th>
				<%}%>
			</thead>
			<tbody>
				<%if (intRecCount == 2 && index == 1) {
					magnifierResultVb = (MagnifierResultVb) arrListMain.get(1);
				%>
				<input type="hidden" name="" id='autodisp1'	value="<%=magnifierResultVb.getColumnOne()%>" />
				<input type="hidden" name="" id='autodisp2'	value="<%=magnifierResultVb.getColumnTwo()%>" />
				<input type="hidden" name="" id='autodisp3'	value="<%=magnifierResultVb.getColumnThree()%>" />
				<script>
					displayDetailsMagPop('', '', '', 0);
					$('#commonOverlay').remove();
				</script>
				<%}else if (intRecCount > 1) {
					for (Ctr = 1; Ctr < arrListMain.size(); Ctr++) {
				%>
				<tr id='<%=Ctr%>n' <%if (Ctr % 2 == 0) {%> class="row2" <%} else {%> class="row1" <%}%>>
					<% MagnifierResultVb tempVobject = (MagnifierResultVb) arrListMain.get(Ctr);
						if (!"".equalsIgnoreCase(magnifierResultVb.getHeader1())) {
					%>
					<td id="t" nowrap="nowrap">&nbsp;<a
						href="javascript:displayDetailsMagPop('', '','','<%=Ctr%>n');"
						style="text-decoration: none; color: #000;"><%=tempVobject.getColumnOne()%>&nbsp;</a><input
						type="hidden" name="" id='<%=Ctr%>npar1'
						value="<%=tempVobject.getColumnOne()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar2'
						value="<%=tempVobject.getColumnTwo()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar3'
						value="<%=tempVobject.getColumnThree()%>" />
					</td>
					<%
						}
								if (!"".equalsIgnoreCase(magnifierResultVb.getHeader2())) {
					%>
					<td id="t" nowrap="nowrap">&nbsp;<a
						href="javascript:displayDetailsMagPop('', '','','<%=Ctr%>n');"
						style="text-decoration: none; color: #000;"><%=tempVobject.getColumnTwo()%>&nbsp;</a><input
						type="hidden" name="" id='<%=Ctr%>npar1'
						value="<%=tempVobject.getColumnOne()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar2'
						value="<%=tempVobject.getColumnTwo()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar3'
						value="<%=tempVobject.getColumnThree()%>" />
					</td>
					<%
						}
								if (!"".equalsIgnoreCase(magnifierResultVb.getHeader3())) {
					%>
					<td id="t" nowrap="nowrap">&nbsp;<a
						href="javascript:displayDetailsMagPop('', '','','<%=Ctr%>n');"
						style="text-decoration: none; color: #000;"><%=tempVobject.getColumnThree()%>&nbsp;</a><input
						type="hidden" name="" id='<%=Ctr%>npar1'
						value="<%=tempVobject.getColumnOne()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar2'
						value="<%=tempVobject.getColumnTwo()%>" /><input type="hidden"
						name="" id='<%=Ctr%>npar3'
						value="<%=tempVobject.getColumnThree()%>" />
					</td>
					<%
						}
					%>
					<%
						}
					%>
				</tr>
				<%
					} else {
						Ctr = Ctr + 2;
				%>
				<tr style="height: 22px !important">
					<td width="100%" <%if (magnifierResultVb.getNumberOfCols() > 2) {%>
						colspan=3 <%} else {%> colspan=2 <%}%> align=center
						style="color: red; text-align: center;"><message:message
							code="sorryNoRecordsFound" /></td>
				</tr>
				<%
					}
				%>


				<%
					if (intRecCount < 21) {
						//Ctr = Ctr+2;
						for (; Ctr <= intDisplaySize; Ctr++) {
				%>
				<tr <%if (Ctr % 2 == 0) {%> class="row2" <%} else {%> class="row1" <%}%>>
					<%
						if (!"".equalsIgnoreCase(magnifierResultVb.getHeader1())) {
					%>
					<td id="t">&nbsp;</td>
					<%
						}
								if (!"".equalsIgnoreCase(magnifierResultVb.getHeader2())) {
					%>
					<td id="t">&nbsp;</td>
					<%
						}
								if (!"".equalsIgnoreCase(magnifierResultVb.getHeader3())) {
					%>
					<td id="t">&nbsp;</td>
					<%
						}
					%>
				</tr>
				<%
					}
					}
				%>

			</tbody>
		</table>

		<%
			if (intRecCount > 1) {
		%>
		<hr style="color: #2A3672;">
		<table border="0" width="100%" cellspacing=0
			style="background: #ffffff; font-family: Arial; font-weight: bold; font-size: 12px;">
			<tr class="row1">
				<td width="90%" style="padding-left: 10px; visibility: visible">
					<message:message code="displayingRecords" /> <%=displayMessage%> <message:message
						code="to" /> <%=dispMsgTot%> <message:message code="of" /> <%=rowsCount%>
				</td>
				<%
					if (index > 1) {
				%>
				<td width="100" style="visibility: visible; cursor: pointer;">
					<img id="imgprevious" onclick="navPageMag(-1)"
					src="images/prev_on.gif" title="Click to Move Previous "
					style="cursor: hand;">
				</td>
				<%
					} else {
				%>
				<td width="100" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/prev_off.gif" title="">
				</td>
				<%
					}
						if ((index * pageSize) < totalRows) {
				%>
				<td width="100" class="left"
					style="visibility: visible; cursor: pointer;"><img
					id="imgprevious" onclick="navPageMag(1);" src="images/next_on.gif"
					title="Click to Move Next " style="cursor: hand;"></td>
				<%
					} else {
				%>
				<td width="100" class="left" style="visibility: visible;"><img
					id="imgprevious" onclick="" src="images/next_off.gif" title="">
				</td>
				<%
					}
						if (intRecCount > intDisplaySize)
							intRecCount = intDisplaySize;
				%>
			</tr>
		</table>
		<%
			}
		%>
	</div>
</FORM>
<style type="text/css">
.display1{
	border:1px solid #FFF !important;
} 
.display1 thead tr th{
	border-right:1px solid #FFF !important;
}
</style>
