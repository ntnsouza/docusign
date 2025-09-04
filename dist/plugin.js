/*! Capacitor Document Scanner Plugin - v3.0.0 */
var capacitorDocumentScanner=function(e,n){"use strict";const t=n.registerPlugin("DocumentScanner",{web:()=>Promise.resolve().then(function(){return o}).then(e=>new e.DocumentScannerWeb)});class c extends n.WebPlugin{async scanDocument(e){throw console.log("scanDocument",e),this.unimplemented("Not implemented on web.")}}var o=Object.freeze({__proto__:null,DocumentScannerWeb:c});return e.DocumentScanner=t,e}({},capacitorExports);
//# sourceMappingURL=plugin.js.map
