<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.RCReportVb"%>
<%@page import="com.vision.vb.CatalogVb"%>
<%@page import="com.vision.vb.VisionUsersVb"%>
<%@page import="com.vision.vb.RCReportFieldsVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%/* JSP Variables Initialisation */
  	String strResult       = "";
  	ArrayList<RCReportVb> arrListMain     = null;
  	long intMaker           = 0;
  	int intRecCount        = 0;
  	int Ctr                = 0;
  	String strSeverity = "";
  	int pageSize = 20;
  	VisionUsersVb visionUsersVb = new VisionUsersVb();
	int intDisplaySize     = 20;
	CatalogVb vObjMain = new CatalogVb();
	RCReportVb vObjMain1 = new RCReportVb();
	ExceptionCode exceptionCode = null;
	if(session.getAttribute("userDetails")!=null)
		visionUsersVb = (VisionUsersVb)session.getAttribute("userDetails");
	if(request.getAttribute("ExceptionCode")!=null){
		exceptionCode = (ExceptionCode)request.getAttribute("ExceptionCode");
		strResult = exceptionCode.getErrorMsg();
		strResult = strResult.replace("'", "");
		strResult = strResult.replace('"', ' ');
		strResult = strResult.replaceAll("  ", "");
		strResult = strResult.trim();		
		if(exceptionCode.getErrorCode() == 1){
			strSeverity = "S";
		}else{
			strSeverity = "F";
			if(strResult.indexOf("]; ORA-")>0)
				strResult = strResult.substring(0, strResult.indexOf("]; ORA-"));			
		}
		vObjMain=(CatalogVb)exceptionCode.getOtherInfo();
		if(exceptionCode.getResponse()!=null){
			arrListMain = (ArrayList)exceptionCode.getResponse();
			intRecCount = arrListMain.size();
		}
	}
 	long totalRows = vObjMain.getTotalRows();
 	intMaker = visionUsersVb.getVisionId();
 	int index = (vObjMain.getInternalStatus()==0 ? 1: vObjMain.getInternalStatus());
 	String displayMessage = (((index-1) * pageSize) +1)   + " to " + ((index * pageSize) > vObjMain.getTotalRows() ? vObjMain.getTotalRows() : (index * pageSize)) + " of " + vObjMain.getTotalRows();
%>

<script>

function navPage(d){
	var index = parseInt(document.getElementById("txtInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	refreshDataProvider(index);	
}
var input = document.getElementById("txtSearch");
input.addEventListener("keypress", function(event) {
  if (event.keyCode === 13) {
   event.preventDefault();
	 searchQueriesInBoth(1);
  }
});
function refreshDataProvider(start){
	document.getElementById("txtCurrentPage").value = start;
	document.getElementById("txtInternalStatus").value = start;

    if(ajx_req1){
	  	ajx_req1.abort();
   	}
 	var queryString = '';
 	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
   	var catalogueId=document.getElementById('catalogueId').value;
   	var trows=document.getElementById("txtTotalRows").value;
	queryString=queryString+'&catalogueId='+catalogueId;
	queryString=queryString+'&userId='+userId;
	queryString=queryString+'&totalRows='+trows;
	queryString=queryString+'&currentPage='+start;
	queryString=queryString+'&internalStatus='+start;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
	var cat="";
    $('.aligncatalogleft > #aligncataloglefttab > #gridtableID > tbody > tr').each(function () {
        if($(this).css("background-color") == "rgb(128, 204, 254)")
        {
      	 cat=$(this).text();
        }
    }); 
	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'queryPopupcatalog.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
	     		showProgressBar();
	     		$('#dialog').css('z-index','1006');
	     		$('#dialog').css('left','35%');
	     		document.getElementById('lightcontent').style.display='none';
	     		document.getElementById('fadecontent').style.display='none';
	  	  },complete: function (){
		        hideProgressBar();
		    	document.getElementById('lightcontent').style.display='block';
		    	document.getElementById('fadecontent').style.display='block';	
	 	  },success: function(output) {
		 	 if(output!=""){
			 	 $('#lightcontent').html(output);
			 	 $('#lightcontent > #frm_winpopup1 > .wowwindow-controlbar > .wowwindow-title').text(cat);
		      }else{
		 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
 			}
	  });
}

function displayPopDetails(repID){

	loadPop=true;
	$('#dialog1 > #uniqueOverlay').remove();
	var editQueryType=document.getElementById('editQueryType'+repID+'').value;
		document.getElementById('editrepId').value=repID;
	if(editQueryType!="A"){
		$('#gridtableID1 > tbody').html('');
		var reptmpColName =new Array();
		var reptmpreportId =new Array();
		var reptmpCatalogId =new Array();
		var reptmpuserId =new Array();
		var reptmpSortType =new Array();
		var reptmpDisplayFlag =new Array();
		var reptmpGroupBy =new Array();
		var reptmpColDisplayType =new Array();
	
		var reptmptableId =new Array();
		var reptmpcolId =new Array();
		var reptmpalias =new Array();
		var reptmpvalue1 =new Array();
		var reptmpvalue2 =new Array();
		var reptmpoperator =new Array();
		var reptmpconoperator =new Array();
		var reptmpagfun =new Array();
	
		var reptmpcolType =new Array();
		var reptmpforType =new Array();
		var reptmpjoinCnd =new Array();
		var reptmpsortorder =new Array();
		var reptmptablename =new Array();
		
		var reptmpMagEnableFlag =new Array();
		var reptmpMagType =new Array();
		var reptmpMagDefault =new Array();
		var reptmpMagQueryId =new Array();
		var reptmpMagIncludeGroupCol =new Array();

		var countRepFields=document.getElementById('popnumberOfRepFields'+repID+'').value;
		
		for(var i = 0; i < countRepFields; i++) {
			var Reptmp =new Object();
			reptmpColName[i] = document.getElementById('popdata-repf-colName'+i+repID+'').value;
			reptmpCatalogId[i] = document.getElementById('popdata-repf-catId'+i+repID+'').value;
			reptmpuserId[i] = document.getElementById('popdata-repf-userId'+i+repID+'').value;
			reptmpSortType[i] = document.getElementById('popdata-repf-SortType'+i+repID+'').value;
			reptmpDisplayFlag[i] = document.getElementById('popdata-repf-DisplayFlag'+i+repID+'').value;
			reptmpGroupBy[i] = document.getElementById('popdata-repf-GroupBy'+i+repID+'').value;
			reptmpColDisplayType[i] = document.getElementById('popdata-repf-ColDisplayType'+i+repID+'').value;
			reptmptableId[i] = document.getElementById('popdata-repf-tableId'+i+repID+'').value;
			reptmpcolId[i] = document.getElementById('popdata-repf-colId'+i+repID+'').value;
			reptmpalias[i] = document.getElementById('popdata-repf-alias'+i+repID+'').value;
			if(reptmpalias[i]=="" || reptmpalias[i]==null){
				reptmpalias[i]="";
			}
			reptmpvalue1[i] = document.getElementById('popdata-repf-value1'+i+repID+'').value;
			reptmpvalue2[i] = document.getElementById('popdata-repf-value2'+i+repID+'').value;
			reptmpoperator[i] = document.getElementById('popdata-repf-operator'+i+repID+'').value;
			reptmpconoperator[i] = document.getElementById('popdata-repf-conoperator'+i+repID+'').value;
			reptmpagfun[i] = document.getElementById('popdata-repf-agfun'+i+repID+'').value;
			reptmpcolType[i] = document.getElementById('popdata-repf-colType'+i+repID+'').value;
			reptmpforType[i] = document.getElementById('popdata-repf-forType'+i+repID+'').value;
			reptmpjoinCnd[i] = document.getElementById('popdata-repf-joinCnd'+i+repID+'').value;
			reptmpsortorder[i] = document.getElementById('popdata-repf-sortorder'+i+repID+'').value;
			reptmptablename[i] = document.getElementById('popdata-repf-tablename'+i+repID+'').value;

			reptmpMagEnableFlag[i] = document.getElementById('popdata-repf-magEnableFlag'+i+repID+'').value;
			reptmpMagType[i] = document.getElementById('popdata-repf-magType'+i+repID+'').value;
			reptmpMagDefault[i] = document.getElementById('popdata-repf-magDefault'+i+repID+'').value;
			reptmpMagQueryId[i] = document.getElementById('popdata-repf-magQueryId'+i+repID+'').value;
			reptmpMagIncludeGroupCol[i] = document.getElementById('popdata-repf-magIncludeGroupCol'+i+repID+'').value;

			var basetablealias="";
			var basetablename="";
		     $('.resize > #gridtableID1').attr("class","gridView");

			var treelength=$('#tree > ul:eq(0) > li').length;
			for(var idx=0; idx<treelength; idx++){
				var databasetableid=$('#tree > ul:eq(0) > li:eq('+idx+')').attr('data-basetableid');
				if(databasetableid=== undefined || reptmptableId[i]=== undefined){
				}else{
					if(databasetableid==reptmptableId[i]){
						basetablealias=$('#tree > ul:eq(0) > li:eq('+idx+')').attr('data-basetablealias');
						basetablename=$('#tree > ul:eq(0) > li:eq('+idx+')').attr('data-basetablename');
					}
				}
			}
					   			
			 var disp="";
			 if(reptmpDisplayFlag[i]=="Y"){ 
				 disp="checked"; 
			 }
			 var group="";
			 if(reptmpGroupBy[i]=="Y"){ 
				 group="checked"; 
			 }
			 var Dsort="";
			 var Asort="";
			 
			 if(reptmpSortType[i]=="D"){ 
				 Dsort="Selected"; 
			 }else if(reptmpSortType[i]=="A"){
				 Asort="Selected";
			 } 
			 var rowCount=$('#gridtableID1 > tbody > tr').length;
			 var cl="row1";
	    	 if(rowCount>0){
				cl=$('#gridtableID1 > tbody > tr:last').attr('id');
				if(cl=="row2" && cl!=""){
					cl="row1";
				}else{
					cl="row2";
				}
			}
				if(reptmpcolType[i]=="D"){
					var data1='<tr id='+cl+' class='+i+'><td style="text-align: left !important;padding-left: 5px;padding-right: 5px;"  data-magenableflag='+reptmpMagEnableFlag[i]+' data-magtype='+reptmpMagType[i]+' data-magdefault='+reptmpMagDefault[i]+' data-magincludegroupcol ="'+reptmpMagIncludeGroupCol[i]+'"  data-joincondition="'+reptmpjoinCnd[i]+'" data-formattype='+reptmpforType[i]+' data-tablealias='+basetablealias+' data-tablename='+basetablename+' data-tableid='+reptmptableId[i]+' data-coltype='+reptmpcolType[i]+' data-colname='+reptmpColName[i]+' data-coldisplaytype='+reptmpColDisplayType[i]+' data-alias='+reptmpalias[i]+'>'+reptmpColName[i]+'</td><td align="left" ><input type="text" maxlength="30"   size="100" style="border: medium none ! important; width:93%; text-align: left;background:none;" data-value="'+reptmpalias[i]+'" value="'+reptmpalias[i]+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" '+disp+' onClick="fnDisplayFlag(this,'+i+');"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this,'+i+');"><option value="-1"></option><option value="A" '+Asort+'>Ascending</option><option value="D" '+Dsort+'>Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" data-select='+i+' disabled="disabled" onChange="fnSelectCriteria(this,'+i+');"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option> <option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text" maxlength="4000" size="100" style="visibility: hidden;width:130px !important;margin-top: 2px;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field" criteria><img src="images/nav_screen_23.png" id="vcMagnifier" class="magimg" style ="display: none" onclick="fnVcMagQuery(this,'+i+','+First+');"><input type="hidden" class="x-form-text x-form-field" id="criteria1HiddenScript"></td><td align="center"><input type="text" maxlength="4000" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"><img src="images/nav_screen_23.png" id="vcMagnifier1" class="magimg" style ="display: none" onclick="fnVcMagQuery(this,'+i+','+Second+');"></td><td align="center" ><input type="checkbox" disabled id="groupBy" name="groupBy" '+group+' class="checkbox" onClick="fnGroupBy(this,'+i+');"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
				}else{
					var data1='<tr id='+cl+' class='+i+'><td style="text-align: left !important;padding-left: 5px;padding-right: 5px;"  data-magenableflag='+reptmpMagEnableFlag[i]+' data-magtype='+reptmpMagType[i]+' data-magdefault='+reptmpMagDefault[i]+'  data-magincludegroupcol ="'+reptmpMagIncludeGroupCol[i]+'" data-joincondition="'+reptmpjoinCnd[i]+'" data-formattype='+reptmpforType[i]+' data-tablealias='+basetablealias+' data-tablename='+basetablename+' data-tableid='+reptmptableId[i]+' data-coltype='+reptmpcolType[i]+' data-colname='+reptmpColName[i]+' data-coldisplaytype='+reptmpColDisplayType[i]+' data-alias='+reptmpalias[i]+'>'+reptmpColName[i]+'</td><td align="left" ><input type="text" maxlength="30"   size="100" style="border: medium none ! important; width:93%; text-align: left;background:none;" data-value="'+reptmpalias[i]+'" value="'+reptmpalias[i]+'" id="alias" name="alias" class="x-form-text x-form-field"></td><td align="center" id="ch"><input type="checkbox" id="chk" name="displayFlag" class="checkbox" '+disp+' onClick="fnDisplayFlag(this,'+i+');"></td><td align="center" ><select size="1"  id="sortType" name="sortType" onChange="fnSortType(this,'+i+');"><option value="-1"></option><option value="A" '+Asort+'>Ascending</option><option value="D" '+Dsort+'>Descending</option></select></td><td align="center"><select size="1" style="float:left;margin-left: 2px;width: 96%;" id="criteria" name="criteria" data-select='+i+' onChange="fnSelectCriteria(this,'+i+');"> <option value="-1"></option> <option value="=">=</option><option value=">">></option><option value="<="><=</option><option value="<"><</option><option value=">=">>=</option><option value="!=">!=</option><option value="like">like</option> <option value="not like">not like</option><option value="in">in</option><option value="not in">not in</option><option value="between">between</option><option value="is not null">is not null</option><option value="is null">is null</option><option value="SUM">SUM</option><option value="AVG">AVG</option><option value="MIN">MIN</option><option value="MAX">MAX</option><option value="COUNT">COUNT</option></select></td><td><input type="text" maxlength="4000" size="100" style="visibility: hidden;width:130px !important;margin-top: 2px;" value="" id="criteria1" name="criteria1" class="x-form-text x-form-field" criteria><img src="images/nav_screen_23.png" id="vcMagnifier" class="magimg" style ="display: none" onclick="fnVcMagQuery(this,'+i+','+First+');"><input type="hidden" class="x-form-text x-form-field" id="criteria1HiddenScript"></td><td align="center"><input type="text" maxlength="4000" size="100" style="visibility: hidden;width:130px !important;" value="" id="criteria2" name="criteria2" class="x-form-text x-form-field"><img src="images/nav_screen_23.png" id="vcMagnifier1" class="magimg" style ="display: none" onclick="fnVcMagQuery(this,'+i+','+Second+');"></td><td align="center" ><input type="checkbox" disabled id="groupBy" name="groupBy" '+group+' class="checkbox" onClick="fnGroupBy(this,'+i+');"></td><td align="center" id="join"></td><td align="center" ><img title="Remove" style="cursor:pointer;" src="images/icon_delete.png"/></td></tr>';
				}
	   		$('#gridtableID1 > tbody:last').append(data1);
			$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val(reptmpoperator[i]).prop('selected', true);

			$('#gridtableID1 > tbody > tr.'+i+' > td:eq(0)').attr('data-magqueryid',reptmpMagQueryId[i]);
			$('#gridtableID1 > tbody > tr.'+i+' > td:eq(0)').attr('data-alias',reptmpalias[i]);

			 var criteria=reptmpoperator[i];
			 var trID=cl;
			 	if(reptmpconoperator[i]=="A"){
	   		 		$('#gridtableID1 > tbody > tr.'+i+' > td#join').html('<select name="join'+i+'" id="join'+i+'" style="min-width:50px !important;margin-left:2px;margin-left:2px;" onChange="fnJoin(this,'+i+');"><option value="A" selected="selected">AND</option><option value="O">OR</option></select>');
	   			}else if(reptmpconoperator[i]=="O"){
	   				$('#gridtableID1 > tbody > tr.'+i+' > td#join').html('<select name="join'+i+'" id="join'+i+'" style="min-width:50px !important;margin-left:2px;margin-left:2px;" onChange="fnJoin(this,'+i+');"><option value="A">AND</option><option value="O" selected="selected">OR</option></select>');
	   			}
			  }	
			   //if(rowCount>0){
			   		$('#gridtableID1 > tbody > tr').each(function(i){
			   		  //	$(this).attr('class',i);
		   		  	
			   		    if($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="-1"){
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('visibility','hidden');
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').css('visibility','hidden');
						}
						if(($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="SUM") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="AVG") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="MIN") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="MAX") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="COUNT")) {
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('visibility','hidden');
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').css('visibility','hidden');
							}
						if( ($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="is not null") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="is null")) {
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('visibility','hidden');
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').css('visibility','hidden');
								if (reptmpMagEnableFlag == "Y" && reptmpMagType == 2) {
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #vcMagnifier')
											.css('display', 'inline-block');
									$(
											'#gridtableID1 > tbody > tr.' + i
													+ ' > td > #vcMagnifier1').css('display',
											'none');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('visibility', 'visible');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('width', '110px');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.css('visibility', 'hidden');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('background-color', '#FFF');
									$(
											'#gridtableID1 > tbody > tr.' + i
													+ ' > td > img#vcMagnifier1').css('display',
											'none');
								} else {
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #vcMagnifier')
											.css('display', 'none');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('background-color', '#FFF');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.css('visibility', 'hidden');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.attr('data-value', '');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('width', '130px');
									if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 2) {
										fnVcDropDownQuery(this, i, 'First',reptmpvalue1[i],reptmpvalue2[i]);
										
										$(
												'#gridtableID1 > tbody > tr.' + i
														+ ' > td > #vcDropDownSecond' + i
														+ '_chosen').css('display', 'none');
									}
								}
							
								
						}

						if( ($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="=") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()==">") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="<=") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="<") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()==">=") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="!=") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="in") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="not in") ||
							($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="like")) {
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').val(reptmpvalue1[i]);
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').attr('data-value',reptmpvalue1[i]);
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('visibility','visible');
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').css('visibility','hidden');
								$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('width','130px');
								
								if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 2) {
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #vcMagnifier')
											.css('display', 'inline-block');
									$(
											'#gridtableID1 > tbody > tr.' + i
													+ ' > td > #vcMagnifier1').css('display',
											'none');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('width', '110px');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.css('visibility', 'hidden');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('background-color', '#FFF');
									$(
											'#gridtableID1 > tbody > tr.' + i
													+ ' > td > img#vcMagnifier1').css('display',
											'none');
								} else {
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #vcMagnifier')
											.css('display', 'none');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('background-color', '#FFF');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.css('visibility', 'hidden');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
											.attr('data-value', '');
									$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
											.css('width', '130px');

									if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 1) {
										
										fnVcDropDownQuery(this, i, 'First',reptmpvalue1[i],reptmpvalue2[i]);
										
										$(
												'#gridtableID1 > tbody > tr.' + i
														+ ' > td > #vcDropDownSecond' + i
														+ '_chosen').css('display', 'none');
										
									}
								}

						}
						if($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="between"){
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').val(reptmpvalue1[i]);
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').attr('data-value',reptmpvalue1[i]);
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').val(reptmpvalue2[i]);
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').attr('data-value',reptmpvalue2[i]);
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('visibility','visible');
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria2').css('visibility','visible');
							$('#gridtableID1 > tbody > tr.'+i+' > td > #criteria1').css('width','130px');
							
							if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 2) {
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #vcMagnifier')
										.css('display', 'inline-block');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
										.css('width', '110px');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
										.css('background-color', '#FFF');
							} else {
								$(
										'#gridtableID1 > tbody > tr.' + i
												+ ' > td >  #vcMagnifier').css('display',
										'none');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
										.css('background-color', '#FFF');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
										.css('width', '130px');
							}
							if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 2) {
								$(
										'#gridtableID1 > tbody > tr.' + i
												+ ' > td >  #vcMagnifier1').css('display',
										'inline-block');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
										.css('width', '110px');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
										.css('background-color', '#FFF');
							} else {
								$(
										'#gridtableID1 > tbody > tr.' + i
												+ ' > td >  #vcMagnifier1').css('display',
										'none');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria2')
										.css('background-color', '#FFF');
								$('#gridtableID1 > tbody > tr.' + i + ' > td > #criteria1')
										.attr('width', '130px');
								if (reptmpMagEnableFlag[i] == "Y" && reptmpMagType[i] == 1) {
									 fnVcDropDownQuery(this, i, 'First',reptmpvalue1[i],reptmpvalue2[i]);
									
									$('#gridtableID1 > tbody > tr.' + i
													+ ' > td > #vcDropDownSecond' + i
													+ '_chosen').css('display', 'block');
									
									
									
									$('#gridtableID1 > tbody > tr.' + i	+ ' > td > #vcDropDownSecond' + i+'').val(reptmpvalue2[i]);
									$('#gridtableID1 > tbody > tr.' + i	+ ' > td > #vcDropDownSecond' + i+'').trigger("liszt:updated"); 
									
								}
							}

						}
				
						$('#gridtableID1 > tbody > tr').find('td:last > img').each(function(i){
				   		  	$(this).attr('onClick','fnRemove(this,'+i+')');
				   		});
			   	   	var maxSet=0;
			   		if(($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="=") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()==">") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="<=") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="<") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()==">=") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="!=") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="in") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="not in") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="like") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="between") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="is not null") ||
			   				($('#gridtableID1 > tbody > tr.'+i+' > td > #criteria').val()=="is null")){
	
			   			if(reptmpconoperator[i]=="A"){
		   	   		 		$('#gridtableID1 > tbody > tr.'+i+' > td#join').html('<select name="join'+i+'" id="join'+i+'" style="min-width:50px !important;margin-left:2px;margin-left:2px;" onChange="fnJoin(this,'+i+');"><option value="A" selected="selected">AND</option><option value="O">OR</option></select>');
			   			}else if(reptmpconoperator[i]=="O"){
			   				$('#gridtableID1 > tbody > tr.'+i+' > td#join').html('<select name="join'+i+'" id="join'+i+'" style="min-width:50px !important;margin-left:2px;margin-left:2px;" onChange="fnJoin(this,'+i+');"><option value="A">AND</option><option value="O" selected="selected">OR</option></select>');
			   			}
			   		}
					

			   });
	//}	  		
			if(editQueryType!="A"){
				/*  table = $('.resize > #gridtableID1').dataTable( {
		     		"scrollX": "100%",
			         "scrollY":""+($(".resize").height() - 40)+"px",
		             "scrollCollapse": true,
		             "paging": false,
		             "searching": false,
		     		 "info": false,
		     		 "ordering": false,
		             "destroy": true
			 		 }); */
			} 
		}
		 $('#navcontainer ul  li#imgCatLoad a').attr('disabled','disabled');
	     $('#navcontainer ul  li#imgCatLoad a').css('color', '#CCC');
	     $('#navcontainer ul  li#imgCatLoad a').css('opacity', '0.4');
	     $('#navcontainer ul  li#imgCatLoad a').removeAttr('onClick');

	     $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('disabled');
	     $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#FFF');
	     $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '');
	     $('#navcontainer ul  li#imgCatShowQuery a').attr('onClick', 'fnCatShowQuery()');
	  
	     $('#navcontainer ul  li#imgCatExecute a').removeAttr('disabled');
	     $('#navcontainer ul  li#imgCatExecute a').css('color', '#FFF');
	     $('#navcontainer ul  li#imgCatExecute a').css('opacity', '');
	     $('#navcontainer ul  li#imgCatExecute a').attr('onClick', 'fnCatExecute()');
	
	     $('#navcontainer ul  li#imgCatSave a').removeAttr('disabled');
	     $('#navcontainer ul  li#imgCatSave a').css('color', '#FFF');
	     $('#navcontainer ul  li#imgCatSave a').css('opacity', '');
	     $('#navcontainer ul  li#imgCatSave a').attr('onClick', 'fnSaveReport("SaveReport")');
	     
	     $('#navcontainer ul  li#imgCatDiscard a').attr('disabled','disabled');
	     $('#navcontainer ul  li#imgCatDiscard a').css('color', '#CCC');
	     $('#navcontainer ul  li#imgCatDiscard a').css('opacity', '0.4');
	     $('#navcontainer ul  li#imgCatDiscard a').removeAttr('onClick');

	     $('#navcontainer ul  li#imgCatClear a').removeAttr('disabled');
	     $('#navcontainer ul  li#imgCatClear a').css('color', '#FFF');
	     $('#navcontainer ul  li#imgCatClear a').css('opacity', '');
	     $('#navcontainer ul  li#imgCatClear a').attr('onClick', 'fnCatClear()');

//$("#column1-wrap > #column2 > div > #gridtableID1").attr( "disabled", "disabled").css( "background-color", "gray" );
	    // $("#column1-wrap > #column2 > div > #gridtableID1").find("input,checkbox,select,img").attr("disabled", "disabled");
	     $("#tree").fancytree({
			    disabled: false
		 });
	 	 $('#txtCustomeQuery').attr('disabled',false);
	 	
	 	if(editQueryType=="C"){
			 $('#navcontainer ul  li#imgCatDiscard a').removeAttr('disabled');
		     $('#navcontainer ul  li#imgCatDiscard a').css('color', '#FFF');
		     $('#navcontainer ul  li#imgCatDiscard a').css('opacity', '');
		     $('#navcontainer ul  li#imgCatDiscard a').attr('onClick', 'fnCatDiscard()');
	
		     $('#navcontainer ul  li#imgCatShowQuery a').attr('disabled','disabled');
		     $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#CCC');
		     $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '0.4');
		     $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('onClick');
		     
		     $('#navcontainer ul  li#imgCatEditQuery a').attr('disabled','disabled');
		     $('#navcontainer ul  li#imgCatEditQuery a').css('color', '#CCC');
		     $('#navcontainer ul  li#imgCatEditQuery a').css('opacity', '0.4');
		     $('#navcontainer ul  li#imgCatEditQuery a').removeAttr('onClick');
			    
		     $('#navcontainer ul  li#imgCatCopy a').removeAttr('disabled');
		     $('#navcontainer ul  li#imgCatCopy a').css('color', '#FFF');
		     $('#navcontainer ul  li#imgCatCopy a').css('opacity', '');
		     $('#navcontainer ul  li#imgCatCopy a').attr('onClick', 'fnCatCopy()');
			 $("#tree").fancytree({
				    disabled: true
			 });
	     	//$("#gridtableID1 *").attr("disabled","disabled");
			document.getElementById('txtCustomeQuery').value =document.getElementById('editRepQuery'+repID+'').value;
		 	$('#txtCustomeQuery').attr('disabled',false);
	    	document.getElementById('dialog1Pop').style.display='block';
	    	editText=true;
	    	
	 	} 
	 	if(editQueryType=="D"){
	 		 $('#navcontainer ul  li#imgCatCopy a').removeAttr('disabled');
		     $('#navcontainer ul  li#imgCatCopy a').css('color', '#FFF');
		     $('#navcontainer ul  li#imgCatCopy a').css('opacity', '');
		     $('#navcontainer ul  li#imgCatCopy a').attr('onClick', 'fnCatCopy()');
	 	}
	 	if(editQueryType=="A"){
		 	 $('#navcontainer ul  li#imgCatShowQuery a').attr('disabled','disabled');
		     $('#navcontainer ul  li#imgCatShowQuery a').css('color', '#CCC');
		     $('#navcontainer ul  li#imgCatShowQuery a').css('opacity', '0.4');
		     $('#navcontainer ul  li#imgCatShowQuery a').removeAttr('onClick');
		     
		     $('#navcontainer ul  li#imgCatEditQuery a').attr('disabled','disabled');
		     $('#navcontainer ul  li#imgCatEditQuery a').css('color', '#CCC');
		     $('#navcontainer ul  li#imgCatEditQuery a').css('opacity', '0.4');
		     $('#navcontainer ul  li#imgCatEditQuery a').removeAttr('onClick');
		 	
	 		 $("#tree").fancytree({
			    disabled: true
			 });
	 		 $("#gridtableID1 *").attr("disabled","disabled");
			 document.getElementById('txtCustomeQuery').value =document.getElementById('editRepQuery'+repID+'').value;
		 	 $('#txtCustomeQuery').attr('disabled',false);
	    	 document.getElementById('dialog1Pop').style.display='block';
	 	}
		var tblHeadHeight = $('.dataTables_scroll > .dataTables_scrollHead').height();
		var tblBodyHeight = $('.dataTables_scroll > .dataTables_scrollBody').height();
		var mainDivHeight = $('div.resize').height();
		var tblBodyHeightFinal = mainDivHeight - tblHeadHeight;
		$('.dataTables_scroll > .dataTables_scrollBody').css("min-height",tblBodyHeightFinal+"px");
		
	     document.getElementById('lightcontent').style.display='none';
		 document.getElementById('fadecontent').style.display='none';
			if(editQueryType!="A"){
		 		//oTable.fnDestroy();
			}
				 $("#gridtableID1 >  tbody tr:even").removeClass("odd");
				 $("#gridtableID1 >  tbody tr:odd").removeClass("odd");
				 $("#gridtableID1 >  tbody tr:even").removeClass("even");
				 $("#gridtableID1 >  tbody tr:odd").removeClass("even");
				 

		if(stringHasValue(repID)){
		   var datrepID= $("input[id*='popnumberOfRepFields']").attr('id');
		   var dt=datrepID.split("popnumberOfRepFields");
		   repID = dt[1];
		}
		var editRepDesc=document.getElementById('editRepDesc'+repID+'').value;
		var editRepQuery=document.getElementById('editRepQuery'+repID+'').value;
		var editRepId=repID;
		var editQueryType=document.getElementById('editQueryType'+repID+'').value;
		
		if(stringHasValue(editRepDesc) && stringHasValue(editRepDesc) && stringHasValue(editRepId) && stringHasValue(editQueryType)){
			$('#dialog1Pop1 > table > tbody > tr > td').find('input#reportName').val(editRepId);
			$('#dialog1Pop1 > table > tbody > tr > td').find('input#reportDescription').val(editRepDesc);
			loadQuery=editRepQuery;
		}
   /*  	resizeDatatable();
 */
}

$(function(){ // DOM READY shorthand

	$('#show_hide').click(function( e ){
        e.preventDefault();
       	if(document.getElementById('lightcontentreview')){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
        }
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
    });
});

$( "#lightcontent" ).draggable({
   	    containment: "body",
   	    cursor: "move",
   	    handle:".wowwindow-controlbar"
}); 
 
function Loadlightclose(){
	document.getElementById('lightcontent').style.display='none';
	document.getElementById('fadecontent').style.display='none';
	sessionStorage.setItem("popup",'');
	document.getElementById('lightcontent').innerHTML="";
	$('#dialog1 > #uniqueOverlay').remove();
}
function searchQueriesInBoth(clearValue){
	catCopy=false;
	$('#existsrepId').val('');
	$('#existsrepName').val('');
	fnPopDrag();
	var catalogueId = document.getElementById('catalogueId').value;
	document.getElementById('loadcatalogueId').value=catalogueId;
   	var cat="";
	var catalogueId = document.getElementById('catalogueId').value;
	
	var userInputValue="";
	var userInput=document.getElementById("txtSearch").value;
	
   	if(userInput=="" && clearValue==1){
  		$.msgBox({
  		    title:"Search User",
  		    content:"Please enter the value in SearchBox ",
  		    type:"error",
  		    afterClose: function() { document.getElementById('txtSearch').focus(); }
  		});
  		return;
  	 }
   	var queryString='';
	var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
	queryString=queryString+'catalogueId='+catalogueId;
	queryString=queryString+'&userId='+userId;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	
   	if(clearValue==0){
   		userInputValue="";
   		document.getElementById("txtSearch").value="";
   		queryString=queryString+'&searchValue='+userInputValue;
	}else{
		userInputValue = userInput;
		queryString=queryString+'&searchValue='+userInputValue;
	}
	
	if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU"); 
    ajx_req1 = $.ajax({
       url: 'queryPopupcatalog.html?',
		data: queryString,
       type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
       beforeSend: function (){
    		showProgressBar();
    		$('#dialog1').append('<div id="uniqueOverlay"></div>');
 	  },complete: function (output){
	    	document.getElementById('lightcontent').style.display='block';
	    	document.getElementById('fadecontent').style.display='block';	
	    	if(clearValue==0){
		   		document.getElementById("txtSearch").value="";
			}else{
				$('#txtSearch').val(userInput); 	
			}
		 	 hideProgressBar();
	  },success: function(output) {
			if(clearValue==0){
		   		document.getElementById("txtSearch").value="";
			}else{
				$('#txtSearch').val(userInput); 	
			}
		  	document.getElementById('lightcontent').style.display='block';
			document.getElementById('fadecontent').style.display='block';	
	 	 if(output!=""){
		 	 $('#lightcontent').html(output);
		 	 $('#lightcontent > #frm_winpopup1 > .wowwindow-controlbar > .wowwindow-title').text(cat);
	      }else{
	 		$('#lightcontent').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
	      }
		}
       });
}
</script>

<FORM NAME="frm_winpopup1" METHOD="POST" id="frm_winpopup1">
<!-- Pagination Purpose -->
<input type="hidden" name="currentPage" id="txtCurrentPage" value="<%=vObjMain.getCurrentPage()%>"/>
<input type="hidden" name="totalRows" id="txtTotalRows" value="<%=vObjMain.getTotalRows()%>"/>
<input type="hidden" name="internalStatus" id="txtInternalStatus" value="<%=vObjMain.getInternalStatus()%>"/>
<input type="hidden" name="txtRecodCount" value="<%=totalRows%>"/>
<input type="hidden" name="txtRecodCount" value="<%=intRecCount%>"/>
<input type="hidden" name="txtsearchQuery" value="<%=vObjMain.getVerifierName()%>"/>

<div class="wowwindow-controlbar">
	<div class="close" title="<message:message code="close"/>" style="cursor:pointer;margin-top:5px;margin-bottom:5px;" onClick="Loadlightclose();"></div>
	<div class="wowwindow-title"></div>
 </div>
	<div class="slidingDiv" style="display: block;">
	 	<div id="searchDiv" style="margin-left :12px;">
			<span class="deleteicon">
			<input class=" x-form-text x-form-field" type="text" autocomplete="off" name="search"  style="width: 275px;text-transform: uppercase;margin-bottom:8px;" id="txtSearch" value="" >
			<span onclick="searchQueriesInBoth(0);input.value = ''; input.focus();" tile="Clear">x</span>  </span>
			<img src="./images/search.png" onclick="searchQueriesInBoth(1);" class="x-form-text x-form-field"  style="border:none !important;" id="searchButton" title="Click on search to find"/>
		</div>
		 <table class="display1" id="gridtableID" style="width:560px;table-layout: fixed; overflow: hidden;">
			 <colgroup>
		         <col width="100px">
		         <col width="460px">
	   		 </colgroup>
             <thead>
                <tr>
					<th class="ui-state-default" style="padding:0.4em !important;" nowrap><message:message code="reportName"/></th>
					<th class="ui-state-default" style="padding:0.4em !important;" nowrap><message:message code="description"/></th>
		        </tr>
             </thead>
	        <tbody>
			<%if (totalRows >= 1){
				for(Ctr=0; Ctr < arrListMain.size(); Ctr++){
			%>
		   <tr id='<%=Ctr %>n' <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
				<%vObjMain1 = (RCReportVb) arrListMain.get(Ctr);%>
				<input type="hidden" id="editRepId<%=vObjMain1.getReportId()%>" name="editRepId<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getReportId()%>"/>
				<input type="hidden" id="editRepDesc<%=vObjMain1.getReportId()%>" name="editRepDesc<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getReportDescription()%>"/>
				<input type="hidden" id="editRepQuery<%=vObjMain1.getReportId()%>" name="editRepQuery<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getQueryString()%>"/>
				<input type="hidden" id="editQueryType<%=vObjMain1.getReportId()%>" name="editQueryType<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getQueryType()%>"/>
				<td id="t">
					<a id="aID" title="<message:message code="loadReport"/>" onClick="displayPopDetails('<%=vObjMain1.getReportId()%>')" title="<%=vObjMain1.getReportName()%>" href="#"><%=vObjMain1.getReportName()%></a>
				</td>
				<td id="t">
					<a id="aID" title="<message:message code="loadReport"/>" onClick="displayPopDetails('<%=vObjMain1.getReportId()%>')" title="<%=vObjMain1.getReportDescription()%>" href="#"><%=vObjMain1.getReportDescription()%></a>
					<%if( vObjMain1.getReportFields()!=null && vObjMain1.getReportFields().size()>0){
						for(int idx=0; idx<vObjMain1.getReportFields().size(); idx++){
					%>
					<input type="hidden" id="popnumberOfRepFields<%=vObjMain1.getReportId()%>" name="popnumberOfRepFields<%=vObjMain1.getReportId()%>" value="<%=vObjMain1.getReportFields().size()%>"/>
					<input type="hidden" id="popdata-repf-colName<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-colName<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColName()%>"/>
					<input type="hidden" id="popdata-repf-reportId<%=idx%><%=vObjMain1.getReportId()%>"  name="popdata-repf-reportId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getReportId()%>"/>
					<input type="hidden" id="popdata-repf-catId<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-catId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getCatalogId()%>"/>
					<input type="hidden" id="popdata-repf-userId<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-userId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getUserId()%>"/>
					<input type="hidden" id="popdata-repf-SortType<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-SortType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getSortType()%>"/>
					<input type="hidden" id="popdata-repf-DisplayFlag<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-DisplayFlag<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getDisplayFlag()%>"/>
					<input type="hidden" id="popdata-repf-GroupBy<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-GroupBy<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getGroupBy()%>"/>
					<input type="hidden" id="popdata-repf-ColDisplayType<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-ColDisplayType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColDisplayType()%>"/>
					<input type="hidden" id="popdata-repf-tableId<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-tableId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getTabelId()%>"/>
					<input type="hidden" id="popdata-repf-colId<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-colId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColId()%>"/>
					<input type="hidden" id="popdata-repf-alias<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-alias<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getAlias()%>"/>
					<input type="hidden" id="popdata-repf-value1<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-value1<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getValue1()%>"/>
					<input type="hidden" id="popdata-repf-value2<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-value2<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getValue2()%>"/>
					<input type="hidden" id="popdata-repf-operator<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-operator<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getOperator()%>"/>
					<input type="hidden" id="popdata-repf-conoperator<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-conoperator<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getConditionOperator()%>"/>
					<input type="hidden" id="popdata-repf-agfun<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-agfun<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getAggFunction()%>"/>
					<input type="hidden" id="popdata-repf-colType<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-colType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getColType()%>"/>
					<input type="hidden" id="popdata-repf-forType<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-forType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getFormatType()%>"/>
					<input type="hidden" id="popdata-repf-joinCnd<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-joinCnd<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getJoinCondition()%>"/>
					<input type="hidden" id="popdata-repf-sortorder<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-sortorder<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getSortOrder()%>"/>
					<input type="hidden" id="popdata-repf-tablename<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-tablename<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getTabelName()%>"/>
					
					<input type="hidden" id="popdata-repf-magEnableFlag<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-magEnableFlag<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagEnableFlag()%>"/>
					<input type="hidden" id="popdata-repf-magType<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-magType<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagType()%>"/>
					<input type="hidden" id="popdata-repf-magDefault<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-magDefault<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagDefault()%>"/>
					<input type="hidden" id="popdata-repf-magQueryId<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-magQueryId<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getMagQuery()%>"/>
					<input type="hidden" id="popdata-repf-magIncludeGroupCol<%=idx%><%=vObjMain1.getReportId()%>" name="popdata-repf-magIncludeGroupCol<%=idx%><%=vObjMain1.getReportId()%>" value="<%=((RCReportFieldsVb)vObjMain1.getReportFields().get(idx)).getIncludeGroupCol()%>"/>
					
			<%}%>
			<%}else{ %>
				<input type="hidden" id="popnumberOfRepFields<%=vObjMain1.getReportId()%>" name="popnumberOfRepFields<%=vObjMain1.getReportId()%>" value="0"/>
			<%}%>
				</td>
			<%}%>
		</tr>
		<%}else{
			Ctr = Ctr+2;
		%>
		<tr style="height: 22px !important">
			<td width="100%" colspan=6 align=center style="color:red;text-align:center;"><message:message code="sorryNoRecordsFound" /></td>
		</tr>
	<%}%>

	<!-- For Grid -->
	<%if(intRecCount<20){
	 for(; Ctr<intDisplaySize; Ctr++){%>
	 	<tr <%if(Ctr%2 ==0){%> class="row2" <%}else{%> class="row1"<%}%>>
	   <td id="t">&nbsp;</td>
	   <td id="t">&nbsp;</td>
	  </tr>
	<%}
	 } %>
</tbody>
</table>
	<style type="text/css">
	/* input[type="text"][disabled]{
		background-color : #eee !important;
	} */
	input[name="criteria1"][disabled]{
			background-color : #eee !important;
	}
	input[name="criteria2"][disabled]{
			background-color : #eee !important;
	}
	.chosen-disabled .chosen-single span{
			background-color : #eee !important;	
	}
	.chosen-container-single .chosen-single span{
		background-color : #FFF;
	}
	</style>
 <% if (intRecCount > 1){%>
	<hr style="color:#2A3672;">
 	<table border="0" width="100%" cellspacing=0 style="font-family:Arial;font-weight:bold;font-size:12px;">
   	<tr class="row1">
    	<td width="90%" style="padding-left:10px;visibility: visible;color:#000;" >
     	<message:message code="displayingRecords" /> <%=displayMessage%>
    	</td>
    	<%if(index > 1){%>
    		<td width="100" class="rgt" style="visibility:visible;cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(-1)" src="images/prev_on.gif" title="<message:message code="clickToMovePrevious" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="rgt" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/prev_off.gif" title="" >
    		</td>
    	<%}if ((index * pageSize) < totalRows){%>
    		<td width="100" class="left" style="visibility:visible; cursor: pointer;" >
    		<img id = "imgprevious" onclick="navPage(1);" src="images/next_on.gif" 
    		title="<message:message code="clickToMoveNext" />" style="cursor:hand;">
    		</td>
    	<%}else{%>
    		<td width="100" class="left" style="visibility:visible;" >
    		<img id = "imgprevious" onclick="" src="images/next_off.gif" title="" >
    		</td>
    	<%}if (intRecCount > intDisplaySize)
    		intRecCount = intDisplaySize ;%>
   </tr>
 </table>
<%}%>
</div>
</FORM>
<style>
#searchDiv span.deleteicon {
                position: relative;
                display: inline-flex;
                align-items: center;
            }
           #searchDiv span.deleteicon span {
                position: absolute;
                display: block;
                right: 3px;
                width: 15px;
                height: 15px;
                border-radius: 50%;
                color: #fff;
                background-color: #CACACA;
                font: 13px monospace;
                text-align: center;
                line-height: 1em;
                cursor: pointer;
                margin-top:-7px;
            }
           #searchDiv span.deleteicon input {
                padding-right: 18px;
                box-sizing: border-box;
            }
</style>
