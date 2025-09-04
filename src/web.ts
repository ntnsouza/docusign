import { WebPlugin } from '@capacitor/core';

import type { DocumentScannerPlugin, ScanDocumentOptions, ScanDocumentResult } from './definitions';

export class DocumentScannerWeb extends WebPlugin implements DocumentScannerPlugin {
  async scanDocument(options?: ScanDocumentOptions): Promise<ScanDocumentResult> {
    console.log('scanDocument', options);
    throw this.unimplemented('Not implemented on web.');
  }
}
