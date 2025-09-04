/*! Capacitor Document Scanner Plugin - v3.0.0 */
"use strict";var e=require("@capacitor/core");const n=e.registerPlugin("DocumentScanner",{web:()=>Promise.resolve().then(function(){return c}).then(e=>new e.DocumentScannerWeb)});class t extends e.WebPlugin{async scanDocument(e){throw console.log("scanDocument",e),this.unimplemented("Not implemented on web.")}}var c=Object.freeze({__proto__:null,DocumentScannerWeb:t});exports.DocumentScanner=n;
//# sourceMappingURL=plugin.cjs.js.map
