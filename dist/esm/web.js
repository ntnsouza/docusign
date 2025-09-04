import { WebPlugin } from '@capacitor/core';
export class DocumentScannerWeb extends WebPlugin {
    async scanDocument(options) {
        console.log('scanDocument', options);
        throw this.unimplemented('Not implemented on web.');
    }
}
