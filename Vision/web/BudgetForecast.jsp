<%@page import="javax.swing.text.Document"%>
<%@page import="com.vision.util.ValidationUtil"%>
<%@include file="taglib_includes.jsp" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="com.vision.wb.BudgetForecastWb"%>
<%@page import="com.vision.util.SpringBeanFinder"%>
<%@page import="com.vision.vb.BudgetForecastVb"%>
<%@page import="com.vision.exception.ExceptionCode"%>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<script src="js/jquery-ui.js"></script>
<script src="js/jquery.fancytree-all.js"></script>
<link href="css/ui.fancytree.css" rel="stylesheet"></link>
<script type="text/javascript" src="js/jquery.dataTables.js"></script>
<%	
    /* JSP Variables Initialisation */
  	String actionType = "Clear";
  	String strMakerName       = "";
  	String strResult = "";
  	String strSeverity = "S";
	String strVerifierName    = "";
	ExceptionCode exceptionCode = null;
	BudgetForecastVb budgetForecastVb = null;
	ArrayList budgetForecastAC = null;
	StringBuffer htmlData = new StringBuffer();
    htmlData.append("[");
	int idex = 1 ;
	HttpSession httpses = request.getSession();
	if(httpses.getAttribute("pageLoadValues") != null){
		List list = (ArrayList)httpses.getAttribute("pageLoadValues");
		if (list != null && list.size()>0){
		    budgetForecastAC = (ArrayList) list.get(0);
		}		
	}
	if("Clear".equalsIgnoreCase(actionType)){
		budgetForecastVb = new BudgetForecastVb();
	}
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
		budgetForecastVb = (BudgetForecastVb)exceptionCode.getOtherInfo();
		actionType = exceptionCode.getActionType();
	}
%>
<%!   
 private StringBuffer constructTreeData(List<BudgetForecastVb> vObjects, StringBuffer htmlData, int idex){
	 int parentcnt = 1;
	 for (int Ctr = 0; Ctr < vObjects.size(); Ctr++){
	  BudgetForecastVb dataObject = (BudgetForecastVb) vObjects.get(Ctr);
	     if (dataObject.getChildren() != null && dataObject.getChildren().size() > 0){
	     	   htmlData.append("{"+"title"+"").append(":\""+dataObject.getField2()+"\",").append(""+"folder"+":").append("false").append(",\""+"getPlanningOuc"+"\":").append("\""+dataObject.getField3()+"\"").append(",\""+"getextraClasses"+"\":").append("\"\"").append(",\""+"id"+"\":").append("\"parent\"").append(",\""+"extraClasses"+"\":").append("\"\"");;
			   htmlData.append(",");
			   htmlData.append("\n");
			   htmlData.append("children"+":").append("[");
			   htmlData.append("\n");
			   constructTreeData(dataObject.getChildren(),htmlData, idex++);
			   htmlData.append("]}");
		     if(Ctr != vObjects.size()-1){
		    	   htmlData.append(",");
		     }
	     }else{
		     	 String sts="";
		     	 String imgSrc="";
		     	 String extraClasses="";

		     	if("40".equalsIgnoreCase(dataObject.getOucStatus())){
					sts = "Approved and Locked";
					imgSrc = "images/inComplete.gif";
					extraClasses= "inComplete"; 
				}else if("20".equalsIgnoreCase(dataObject.getOucStatus())){
					sts = "Work in Progress";
					imgSrc = "images/inProgress.png";
					extraClasses= "inProgress"; 
				}else if("30".equalsIgnoreCase(dataObject.getOucStatus())){
					sts = "Submitted for Approval";
					imgSrc = "images/subforApproval.png";
					extraClasses= "subforApproval"; 
				}else{
					sts = "Not Started";
					imgSrc = "images/notStarted.png";
					extraClasses= "notStarted"; 
				}
			      String alloucTypes  = "";
		     	  String[] OucFieldValDetails = new String[100];
		            alloucTypes=dataObject.getField1();
		            OucFieldValDetails = alloucTypes.split(" -");
		            String oucVal=OucFieldValDetails[0];
				   
		 		htmlData.append("{"+"title"+"").append(":\""+dataObject.getField2()+"\",").append("\""+"folder"+"\":").append("false").append(",\""+"getVisionOUC"+"\":").append("\""+dataObject.getField1()+"\"").append(",\""+"getDateModified"+"\":").append("\""+dataObject.getPlanDateLastModified()+"\"").append(",\""+"getVerifier"+"\":").append("\""+dataObject.getPlanningVerifier()+"\"").append(",\""+"getPlanningOuc"+"\":").append("\""+dataObject.getField3()+"\"").append(",\""+"getMaker"+"\":").append("\""+dataObject.getPlanningMaker()+"\"").append(",\""+"getextraClasses"+"\":").append("\""+dataObject.getOucStatus()+"\"").append(",\""+"getStatus"+"\":").append("\""+sts+"\"").append(",\""+"extraClasses"+"\":").append("\""+extraClasses+"\"");
		      	htmlData.append("}");
		      if(Ctr != vObjects.size()-1 ){htmlData.append(",");}
		      	parentcnt++;
		     }
	  idex++;
	 }
 return htmlData;
}
%>
<script>

$( "#lightcontentSelection" ).draggable({
	    containment: "body",
	    cursor: "move",
	    handle:".wowwindow-controlbar"
});


<%StringBuffer result= constructTreeData(budgetForecastAC, htmlData, idex); 
 result = result.append("];");
%>
var treeData=<%=result%>;
screenVerificationReqd = '<%=budgetForecastVb.isVerificationRequired()%>';
isNoOpsProfile = true;

$(document).ready(function() {
	
	 $("#tree").fancytree({
		  selectMode: 3,
		  icons: false, // Display node icons.
		  source:treeData,
		  generateIds: true, 
		  activate: function(event, data) {
	          var node = $("#tree").fancytree("getActiveNode");
	 	      if(data.node.hasChildren()==true){
	 	    	   $(buildScheduleDetailsDataT).each(function () {
					  $(this).dataTable().fnClearTable();
					  $(this).dataTable().fnDestroy();
					});
			          if(stringHasValue(node.title)){
			        	  document.getElementById('getBottomContent').innerHTML="";
			          }
			            var d = node.toDict(true, function(dict){
				            var selNode=dict.title;
				            var selNodeID=dict.key;
				          if(dict.extraClasses=="null" || dict.extraClasses===undefined || dict.extraClasses=="" || dict.extraClasses=="undefined"){
				          }else{
					            var extraClasses ="";
						     	if(dict.data.getextraClasses=="40"){
									sts = "Approved and Locked";
									imgSrc = "images/inComplete.gif";
								}else if(dict.data.getextraClasses=="20"){
									sts = "Work in Progress";
									imgSrc = "images/inProgress.png";
								}else if(dict.data.getextraClasses=="30"){
									sts = "Submitted for Approval";
									imgSrc = "images/subforApproval.png";
								}else{
									sts = "Not Started";
									imgSrc = "images/notStarted.png";
								}
					 			var verf=dict.data.getVerifier;
					 			if(verf==0)
					 				verf='';
					 			var makr=dict.data.getMaker;
					 			if(makr==0)
					 				makr='';
					            $('#getBottomContent').append("<tr class='"+dict.data.getVisionOUC+"' data-planningOUC='"+dict.data.getPlanningOuc+"' data-visionOUC='"+dict.data.getVisionOUC+"' id='' data-key="+selNodeID+" onClick='fnVisionPlanningPop(this,"+dict.data.getextraClasses+")'><td id='"+dict.data.getVisionOUC+"' nowrap>"+selNode+"</td><td id='"+dict.data.getextraClasses+"' nowrap><img src='"+imgSrc+"'/>"+sts+"</td><td style='text-align:center;' id='makr"+dict.data.getextraClasses+"' nowrap>"+makr+"</td><td style='text-align:center;' id='verf"+dict.data.getextraClasses+"' nowrap>"+verf+"</td><td nowrap>"+dict.data.getDateModified+"</td></tr>");
				             }
				            delete dict.key;
			          });
	        			    CLIPBOARD = d;
	          
		 	  /*Status For Parent*/
		 	     var myArray = new Array();
	    	     var sts="";
	    	     var imgSrc="";
	    	     var extraClasses="";
	    	     $('#getBottomContent > tr').each(function(){
	        	     myArray.push($(this).find('td:eq(1)').attr('id'));
	    	     });
	    	    var max_of_array = Math.max.apply(Math, myArray);
	    	    var min_of_array = Math.min.apply(Math, myArray);
	    	    
	    	    
	    	 	if(min_of_array=="40"){
					sts = "Approved and Locked";
					imgSrc = "images/inComplete.gif";
					extraClasses= "inComplete"; 
	    	 	}else if(min_of_array=="20"){
					sts = "Work in Progress";
					imgSrc = "images/inProgress.png";
					extraClasses= "inProgress"; 
	    	 	}else if(min_of_array=="30"){
					sts = "Submitted for Approval";
					imgSrc = "images/subforApproval.png";
					extraClasses= "subforApproval"; 
				}else{
					sts = "Not Started";
					imgSrc = "images/notStarted.png";
					extraClasses= "notStarted"; 
				}
		 	      $('#getHeadContent > tr').each(function(){
        	    	 myArray.push($(this).find('td:eq(1)').html('<img src="'+imgSrc+'"/>'+sts+''));
    	     	  });
  	     	  	  $('#getBottomContent > tr').each(function(i){
	       	    	 myArray.push($(this).attr('id',i));
	       	      }); 
	   	     	
		    	  /*Date Modified For Parent*/
		    		  var t=fnFindMaxDate();
		    	  	  $('#getHeadContent > tr').each(function(){
			    	  	 if(max_of_array!=0)
		       	    	 myArray.push($(this).find('td:eq(3)').html(''+max_of_array+''));
		   	     	  });
					  $('#getHeadContent > tr > td:eq(4)').html(t);
		    	  	  $('#getBottomContent > tr').each(function(){
		    	  		if($(this).find('td:eq(4)').html()==t){
		  				 	 $('#getHeadContent > tr > td:eq(2)').html($(this).find('td:eq(2)').html());
		  				 	 $('#getHeadContent > tr > td:eq(3)').html($(this).find('td:eq(3)').html());
		    	  		}
		    	  	  });
	   	     	  
				  $( "#gridtableID > tbody > tr:odd" ).attr( "id", "row2" );
				  $( "#gridtableID > tbody > tr:even" ).attr( "id", "row1" );
					
					var catalogright=0;
					if($('.aligncatalogright').length>0){
						catalogright=$('.aligncatalogright').height();
					}
					var topPaneH=catalogright*(20/100);
						$('#TopPane').attr('height',topPaneH);
						
					var BotPaneH=catalogright*(82/100);
						$('#BottomPane').attr('height',BotPaneH);
					  	
					var dataH=BotPaneH;
					
					 buildScheduleDetailsDataT=$('#BottomPane > #gridtableID').dataTable( {
							"scrollY":""+dataH+"px",
					 		"scrollCollapse": true,
					 		"paging": false,
					 		"searching": false,
					 		"info": false,
					 		"ordering": false,
					 		"destroy": false
						 });
	            }else{

	            	 var node = $("#tree").fancytree("getActiveNode");
	                 if( !node ) return;
	                 var cl="";
	                 var d = node.toDict(true, function(dict){
				            var selNode=dict.title;
				            cl=dict.extraClasses;
			          });
	                 // Set node data and - optionally - replace children
	                 node.parent.fromDict({
	                  title: node.parent.title,
	                  extraClasses: cl
	                 });

	            }
		  },				  
	      focus: function(event, data) {
	    	  var tree = $("#tree").fancytree("getTree");
	 	          var tempstructure = [];
	 	          var chil = [];
	 	          if(data.node.getChildren()=="" || data.node.getChildren()=="null" || data.node.getChildren()==null || data.node.getChildren()===undefined){
		 	      }else{
				      $('#getHeadContent').html('<tr class="row2"><td style="width:30%;">'+data.node.title+'</td><td style="width:20%;"></td><td style="text-align:center;width:10%;"></td><td style="text-align:center;width:10%;"></td><td style="width:20%;"></td></tr>');
		 	      }
	 	         if(data.node.hasChildren()==true){
 		          		tempstructure= data.node.getChildren();
	        		  for(i=0, l=tempstructure.length; i<l; i++ ){
 	        		    node = tempstructure[i];
 	        		    node= node.title;
 	        		    chil.push(node);
	 			           if(document.getElementById('BottomPane').innerHTML==""){
	 			        	  $('#BottomPane').html('<table width="100%" border="0" class="display" id="gridtableID"><thead><tr><th class="ui-state-default" style="width: 36%" nowrap><message:message code="name" /></th><th class="ui-state-default" style="width: 25%" nowrap><message:message code="status" /></th><th class="ui-state-default" style="width: 7%" nowrap><message:message code="maker" /></th><th class="ui-state-default" style="width: 7%" nowrap><message:message code="verifier" /></th><th class="ui-state-default" style="width: 25%" nowrap><message:message code="dateModified" /></th></thead><tbody id="getBottomContent">');
	 			           }
 	        		}

	      		}
 	        }
	   });
});

function fnFindMaxDate(){
	var myDateModifiedArray = new Array();
	 $('#getBottomContent > tr').each(function(){
			myDateModifiedArray.push($(this).find('td:eq(4)').html());
	   });
	 	var max=findMaxDate(myDateModifiedArray);
	return max;
}
function findMaxDate(array) {
	var maxDate = array[0];
	for (var i= 0; i < array.length; i++) {
 		if (array[i] > maxDate) {
			maxDate = array[i];
		}
	}
	return dateConversion(maxDate);
}
function dateConversion(date) {
	var strDate = "";
	//strDate = date.substring(6,8)+'-'+date.substring(4,6)+'-'+date.substring(0,4)+' '+date.substring(8,10)+':'+date.substring(10,12)+':'+date.substring(12,14)
	strDate = date;
	return strDate;
}

function fnVisionPlanningPop(id,oucStatus){

	var planningOUC=$(id).attr('data-planningouc');
	var visionOUC=$(id).attr('data-visionouc');
	var visionOUCDesc =$('#'+visionOUC+'').html();

	$("#getBottomContent > tr").removeAttr('style');
	$("#getBottomContent > tr td a").css('color','#000');

   	$("#getBottomContent > tr."+visionOUC+"").css('background-color','#29abe1');
   	$("#getBottomContent > tr."+visionOUC+" a").css('color','#000');

	var queryString='';
	queryString=queryString+'planOuc='+planningOUC;
	queryString=queryString+'&field1='+visionOUC;
	queryString=queryString+'&oucStatus='+oucStatus;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    var flag="0";
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'budgetForecastPlanningModule.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	  beforeSend: function (){
	 			document.getElementById('lightcontentSelection').style.display='none';
	 			document.getElementById('fadecontentSelection').style.display='none';		
      		    showProgressBar();
   	 	  },complete: function (){
	            if (flag=="0"){
	            		document.getElementById('lightcontentSelection').style.display='block';
	    	        	document.getElementById('fadecontentSelection').style.display='block';		
	    			     $('body').append('<div id="commonOverlay"></div>'); 
	    			     var cenH=$('#center').parent().height();
	    			     var dataH=cenH  + (50);
	    			     $('.slidingDivSelection').css('height',dataH+"px");
	    			     $('.slidingDivSelection').css('width','auto');
	    			     document.getElementById('Ouc').value=planningOUC;
	    			     document.getElementById('oucStatus').value=oucStatus;
	    			     visionOUCDesc = visionOUCDesc.replace('amp;', '');
	    			     document.getElementById('planOucDesc').value=visionOUCDesc; 
	    			     addButtons('CLEAR',oucStatus);
						 for(var i=0;i<tabCount;i++){
							  var tabDID=i + 1;
							  var tempID=document.getElementById('tabtemplateId'+i).value;
				  			  tabGrid(tabDID,tempID);
						 }
						// tabs.setActiveTab(0);
						 for(var i=0;i<tabCount;i++){
		    			      if(oucStatus== "40" || oucStatus== "30"){
    			    			if($("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").length>0){
    			    				$("#tab"+tabID+" >  #gridtableID_wrapper > .DTFC_ScrollWrapper > .dataTables_scroll > .dataTables_scrollBody > #gridtableID > tbody > tr").find("input,checkbox,select,img").attr("disabled", true);
    			    			}
		    			      }
						 }
	    			     var config = {
    			    	      '.chosen-select'           : {},
    			    	      '.chosen-select-deselect'  : {allow_single_deselect:true},
    			    	      '.chosen-select-no-single' : {disable_search_threshold:10},
    			    	      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
    			    	      '.chosen-select-width'     : {width:"95%"}
    			    	    }
    			    	    for (var selector in config) {
    			    	      $(selector).chosen(config[selector]);
    			    	    }
	           	   }
	            hideProgressBar(); 
  	      },success: function(output) {
		 	 if(output!="" && output!="0"){
		 		  var el = document.createElement( 'div' );
             	  el.innerHTML = output;
              	  var suc = $(el).find('#strSResult').val();
              	  var fail = $(el).find('#strEResult').val();
	              if (stringHasValue(fail)){
		              flag="1";
	            	  showAlert("<message:message code='error' javaScriptEscape='true' />", fail, "error", '');
	    			  addButtons('ERROR',oucStatus);
	           	   }else{
		 			   $('#lightcontentSelection').html(output);
	              }
 			}
  	      }
	  });
}

function addButtons(operation,oucStatus){

	var profileModify=pModify;
	var profileVerification=screenVerificationReqd;
	var maker=$('#makr'+oucStatus+'').html();
	var visionId=document.getElementById('loggeeduserid').value;
	
	if((operation == "CLEAR" || operation == "ERROR")&& oucStatus != "40")
	if(profileModify == "Y" && oucStatus < "30"){
		$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgSave').css('display','inline-block'); 
	}
		$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgClose').css('display','inline-block'); 
	
	if((operation == "CLEAR" || operation == "ERROR") && oucStatus != "40")	
		if(profileVerification == "true"){
			if(oucStatus == "30" && maker != parseInt(visionId)){
				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgApproverec').css('display','inline-block');
			}
			if(oucStatus == "20"){
				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgSubmit').css('display','inline-block'); 
			}
			if(oucStatus == "30"){
				$('.slidingDivSelection >  div > #btnSaveClose > tbody > tr > td#imgRejectrec').css('display','inline-block'); 
			}
		}
}
</script>

<div class="aligncatalogleft">
	<div id="tree">
	</div>
</div>

<div class="aligncatalogright">
	  <div id="MySplitter">
		    	<div id="TopPane">
		    		<table width="100%" class="display">
			    		<tr>
				    		<th class="ui-state-default"><message:message code="name" /></th>
				    		<th class="ui-state-default"><message:message code="status" /></th>
				    		<th class="ui-state-default"><message:message code="maker" /></th>
		    				<th class="ui-state-default"><message:message code="verifier" /></th>
		    				<th class="ui-state-default"><message:message code="dateModified" /></th>
		    			</tr>
		    		<tbody id="getHeadContent"></tbody>
		    		</table>
		    	</div>
		    <div id="BottomPane"></div>
		</div>
</div>

<div id="lightcontentSelection" class="white_overlaycontentreviewselection" style="border:3px solid #34549A !important;left: 0% !important;top:-10% !important;width:100% !important;margin:auto !important;">
	<div class="wowwindow-controlbar">
		<div onclick="lightclosereview();" title="<message:message code="clickToClose"/>"
			style="cursor: pointer; background-position: 0px 0px !important; margin-top: 5px;"
			class="x-tool x-tool-toggle x-tool-collapse-west"></div>
		<span class="wowwindow-title"><message:message code="visionBudgetPlanningModule"/></span>
	</div>
	<div class="slidingDivSelection"
		style="display: block; height: 500px; width: 560px;padding-bottom:0px !important;">
	</div>
</div>
<div id="fadecontentSelection" class="black_overlaycontentselection"></div>

<style type="text/css">
.display th{
	border-left: 1px solid dfe8f6 !important;
    border-right: 1px solid #dfe8f6 !important;
 	border-top: none !important; 
    border-bottom: none !important;
}
#dialog_overlay{
   opacity: 0.5 !important;
}
div.msgBoxContainer{
	white-space:wrap !important;
}
#splitter{
    width: 100%; 
    background-color: #957030;
}
.splitter-north{
    background-color: #EED592;
}
.splitter-south{
    background-color: #CFAD70;
} 
span.fancytree-node.custom1 > span.fancytree-title {
  color: maroon;
  font-family: "Audiowide";
}
span.fancytree-node.notStarted > span.fancytree-icon {
  background-image: url("images/notStarted.png");
  background-position: 0 0;
}
span.fancytree-node.inProgress > span.fancytree-icon {
  background-image: url("images/inProgress.png");
  background-position: 0 0;
}
span.fancytree-node.subforApproval > span.fancytree-icon {
  background-image: url("images/subforApproval.png");
  background-position: 0 0;
}
span.fancytree-node.inComplete > span.fancytree-icon {
  background-image: url("images/inComplete.gif");
  background-position: 0 0;
}
span.fancytree-node.nonicon > span.fancytree-icon {
  background-image: none !important;
  background-position: 0 0;
}  
.notStarted{
    background-position: 0 0;
    background-image: url("images/notStarted.png");
    background-repeat: no-repeat;
}
.inProgress{
    background-position: 0 0;
    background-image: url("images/inProgress.png");
    background-repeat: no-repeat;      
}
.subforApproval{
    background-position: 0 0;
    background-image: url("images/subforApproval.png");
    background-repeat: no-repeat;
}
.inComplete{
    background-position: 0 0;
    background-image: url("images/inComplete.gif");
    background-repeat: no-repeat;
}
.nonicon{
  background-image: none !important;
}
.aligncatalogleft {
   background: repeating-linear-gradient(#e3f1f8, #e3f1f8 20px, white 20px, white 40px) repeat scroll 0 0 blue;
    border: 1px solid #005a89;
    bottom: 20px;
    float: left;
    left: 10px;
    position: absolute;
    top: 40px;
    width: 31.5%;
    overflow:auto;
}
.aligncatalogright {
   /* background: repeating-linear-gradient(#eeeeee, #eeeeee 22px, white 22px, white 44px) repeat scroll 0 0 rgba(0, 0, 0, 0);*/
    border: 1px solid #005a89;
    bottom: 20px;
    float: right;
    position: absolute;
    right: 10px;
    top: 40px;
    height:auto;
    width: 66%;
    overflow:auto;
}
.slidingDivSelection > #tableID {
    margin: auto;
    width: 90% !important;
}
table.fancytree-ext-table > tbody > tr#row1{
 	background: repeating-linear-gradient(#eeeeee, #eeeeee 24px, white 24px, white 48px) repeat scroll 0 0 rgba(0, 0, 0, 0);
 }
table.fancytree-ext-table > tbody > tr#row2{
 background: repeating-linear-gradient(#FFFFFF, #FFFFFF 24px, white 24px, white 48px) repeat scroll 0 0 rgba(0, 0, 0, 0);
}
#MySplitter {
	height: 100%;
	width: 100%;
}

#TopPane {
	overflow: auto;
}
/*
 * Bottom element of the splitter; the plugin changes the top
 * position and height of this element dynamically.
 */
#BottomPane {
	/*overflow: auto;*/
	border-top: 1px solid #000;
	height:auto;
	margin-top:10px;
	/* No margin or border allowed */
}
/* 
 * Splitter bar style; the .active class is added when the
 * mouse is over the splitter or the splitter is focused
 * via the keyboard taborder or an accessKey. 
 */
#MySplitter .hsplitbar {
	height: 6px;
	background: #cca url(hgrabber.gif) no-repeat center;
	/* No margin, border, or padding allowed */
}
#MySplitter .hsplitbar.active, #MySplitter .hsplitbar:hover {
	background: #e88 url(hgrabber.gif) no-repeat center;
}
#tableIDTop{
	font-weight: bold;
    height: auto;
    color:#000;
}
#tableIDTop tr th{
	font-weight: bold;
    height: auto;
    color:#000;
}
span.fancytree-active .fancytree-title{
	background: none !important;
	border: none !important;
}
span.fancytree-active{
	background: #29abe1 !important;
}
#gridtableID{
	color:#000 !important;
}
span.fancytree-node{
	width:auto !important;
}
.display > tbody > tr > td{
	padding-left:10px;
}
.row2, #row2{
	background-color: #e3f1f8;
}
#BottomPane{
    background: repeating-linear-gradient(#FFFFFF,#FFFFFF 25px,#EEEEEE 25px,#EEEEEE 50px);
}
</style>