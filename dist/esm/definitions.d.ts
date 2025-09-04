export interface DocumentScannerPlugin {
    /**
     * Scan documents using the device camera
     */
    scanDocument(options?: ScanDocumentOptions): Promise<ScanDocumentResult>;
}
export interface ScanDocumentOptions {
    /**
     * Response type for the scanned images
     * @default 'imageFilePath'
     */
    responseType?: 'imageFilePath' | 'base64';
    /**
     * Allow user to adjust crop area
     * @default true
     */
    letUserAdjustCrop?: boolean;
    /**
     * Maximum number of documents to scan
     * @default 1
     */
    maxNumDocuments?: number;
    /**
     * Quality of the cropped image (0-100)
     * @default 100
     */
    croppedImageQuality?: number;
}
export interface ScanDocumentResult {
    /**
     * Status of the scan operation
     */
    status: 'success' | 'cancel';
    /**
     * Array of scanned image paths or base64 strings
     */
    scannedImages?: string[];
}
