<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<table border="0" width="350" align="center">
  <tr>
    <td id="tdApproverec" width="70">
      <div align="center" id="imgApproverec1" >
      	<a href="#" style="width: 90px !important;" class="button large approve" title="<message:message code="bulkApprove" />" onclick="fnBulkApprove()"><message:message code="bulkApprove" /></a>
      </div>
    </td>
    <td width="70" id="tdRejectrec" > 
      <div align="center" id="imgRejectrec1" >
       <a href="#" style="width: 90px !important;" class="button large reject" title="<message:message code="bulkReject" />" onclick="fnBulkReject()"><message:message code="bulkReject" /></a>
      </div>
    </td>
  </tr>
</table>