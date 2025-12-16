<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<table border="0" width="200" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgSave" >
      	<a href="#" style="width: 35px" class="button save" id="buttonSave" title="<message:message code="save" />" onclick="fnValidateSelection()"><message:message code="save" /></a>
      </div>
    </td>
    <td style="width:10%"></td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgClose" >
       <a href="#" style="width: 35px" class="button reject" title="<message:message code="close" />" onclick="fnClose()"><message:message code="close" /></a>
      </div>
    </td>
</tr>
</table>
<script>
if(isDbpScreen && (actionType != '' && actionType != 'clear')){
	document.getElementById('imgSave').style.display = "none";
}
</script>
