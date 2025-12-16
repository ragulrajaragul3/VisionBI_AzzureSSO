<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ page errorPage="error.jsp" session="true" import="com.*, java.util.*, java.text.*"%>
<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
	<tiles:insertAttribute name="header" />
		<div id="accord">
			<tiles:insertAttribute name="menu" />
		</div>
		<div id="center">
			<tiles:insertAttribute name="body"/>
		</div>
		<div id="footer">
			<div id="north" style="display:none;">
				 <div id="navcontainer">
				 	 <table style="margin: 0 auto;" cellpadding="" cellspacing="">
				 		<tr>
							<td style="padding-right: 35px;display:none;" id="imgAdd"><a href="#" title="<message:message code="add" />" class="button add" onclick="fnAdd()"><message:message code="add" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgClear"><a href="#" title="<message:message code="clear" />" class="button clear" onclick="fnClear()"><message:message code="clear" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgCopy"><a href="#" title="<message:message code="copy" />" class="button copy" onclick="fnCopy()"><message:message code="copy" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgQuery"><a href="#" title="<message:message code="query" />" class="button query" onclick="fnQuery();fnPopDrag();"><message:message code="query" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgMod"><a href="#" title="<message:message code="modify" />" class="button modify" onclick="fnModify()"><message:message code="modify" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgDel"><a href="#" title="<message:message code="delete" />" class="button delete" onclick="fnDelete()"><message:message code="delete" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgApproverec"><a href="#" title="<message:message code="approve" />" class="button approve" onclick="fnApprove()"><message:message code="approve" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgRejectrec"><a href="#" title="<message:message code="reject" />" class="button reject" onclick="fnReject()"><message:message code="reject" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgViewApproved"><a href="#" title="<message:message code="review" />" class="button review" onclick="fnReview();fnRevDrag();"><message:message code="review" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgValidate"><a href="#" title="<message:message code="validate" />" class="button validate" onclick="validate()"><message:message code="validate" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgAuthorize"><a href="#" title="<message:message code="authorize" />" class="button  approve" onclick="fnApproveAuth()"><message:message code="authorize" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgMove"><a href="#" title="<message:message code="move" />" class="button copy" onclick="fnMove()"><message:message code="move" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgSave"><a href="#" title="<message:message code="save" />" class="button save" onclick="fnSave()"><message:message code="save" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgSubmit"><a href="#" title="<message:message code="submit" />" class="button save" onclick="fnSubmit()"><message:message code="submit" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgUpload"><a href="#" title="<message:message code="upload" />" class="button upload" onclick="fnUpload()"><message:message code="upload" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgDownload"><a href="#" title="<message:message code="download" />" class="button download" onclick="fnDownload()"><message:message code="download" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgTerminate"><a href="#" title="<message:message code="terminate" />" class="button save" onclick="fnTerminate()"><message:message code="terminate" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgReInitiate"><a href="#" title="<message:message code="reInitiate" />" class="button save" onclick="fnReInitiate()"><message:message code="reInitiate" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgErrorLog"><a href="#" title="<message:message code="errorLog" />" class="button query" onclick="fnErrorLog()"><message:message code="errorLog" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgReviewClose"><a href="#" title="<message:message code="reviewClose" />" class="button query" onclick="fnReviewClose()"><message:message code="reviewClose" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgSurveyClose"><a href="#" title="<message:message code="surveyClose" />" class="button approve" onclick="fnSurveyClose()"><message:message code="surveyClose" /></a></td>
							
							<td style="padding-right: 35px;display:none;" id="imgStartCron"><a href="#" title="<message:message code="startCron" />" class="button upload" onclick="startCron()"><message:message code="startCron" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgStopCron"><a href="#" title="<message:message code="stopCron" />" class="button save" onclick="stopCron()"><message:message code="stopCron" /></a></td>
							<td style="padding-right: 35px;display:none;" id="imgRefresh"><a href="#" title="<message:message code="refresh" />" class="button clear" onclick="fnRefresh()"><message:message code="refresh" /></a></td>
							<td style="padding-right: 35px;display:inline-block;" id="imgAddVersion"><a href="#" title="<message:message code="addVersion" />" class="button add" onclick="fnAddVersion()"><message:message code="addVersion" /></a></td>
							<td style="padding-right: 35px;display:inline-block;" id="imgCommentReview"><a href="#" title="Comment Review" class="button review" onclick="fnCommentReview()">Comment Review</a></td>
							
						</tr>
					</table>
				 </div> 
			</div>
			<tiles:insertAttribute name="footer"/>
		</div>
</body>
</html> 