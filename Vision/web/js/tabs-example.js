/*
 * Ext JS Library 2.0.2
 * Copyright(c) 2006-2008, Ext JS, LLC.
 * licensing@extjs.com
 * 
 * http://extjs.com/license
 */

Ext.onReady(function(){
    // basic tabs 1, built from existing content
	 var tabs = new Ext.TabPanel({
	        renderTo: 'tabs1',
	        width:'100%',
	        activeTab: 0,
	        margin:'10 0 0 10',
	        frame:true,
	        defaults:{autoHeight: true},
	        items:[
	            {contentEl:'moveFunction', title: 'Move Function'},
	            {contentEl:'deleteFunction', title: 'Delete Function'},
	            {contentEl:'copyFunction', title: 'Copy Function'}
	        ]
	    });
});