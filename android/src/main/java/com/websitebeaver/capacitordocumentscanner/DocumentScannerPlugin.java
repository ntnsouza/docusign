package com.websitebeaver.capacitordocumentscanner;

import androidx.activity.result.ActivityResult;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;
import com.websitebeaver.documentscanner.DocumentScanner;
import com.websitebeaver.documentscanner.constants.DocumentScannerExtra;
import java.util.ArrayList;

/**
 * This class is used to start a document scan. It accepts parameters used to customize
 * the document scan, and callback parameters.
 */
@CapacitorPlugin(
    name = "DocumentScanner",
    permissions = {
        @Permission(
            strings = { android.Manifest.permission.CAMERA },
            alias = "camera"
        ),
        @Permission(
            strings = {
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.READ_EXTERNAL_STORAGE
            },
            alias = "storage"
        ),
        @Permission(
            strings = { android.Manifest.permission.READ_MEDIA_IMAGES },
            alias = "readMediaImages"
        )
    }
)
public class DocumentScannerPlugin extends Plugin {

    /**
     * @property documentScanner the document scanner
     */
    DocumentScanner documentScanner;

    /**
     * start the document scanner and register callbacks
     *
     * @param call contains JS inputs and lets you return results
     */
    @PluginMethod
    public void scanDocument(PluginCall call) {
        // Always check and request camera permission
        if (getPermissionState("camera") != com.getcapacitor.PermissionState.GRANTED) {
            requestPermissionForAlias("camera", call, "handleCameraPermission");
            return;
        }

        // Check storage permissions based on Android version
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            // Android 13+ uses READ_MEDIA_IMAGES
            if (getPermissionState("readMediaImages") != com.getcapacitor.PermissionState.GRANTED) {
                requestPermissionForAlias("readMediaImages", call, "handleStoragePermission");
                return;
            }
        } else {
            // Older Android versions use WRITE_EXTERNAL_STORAGE
            if (getPermissionState("storage") != com.getcapacitor.PermissionState.GRANTED) {
                requestPermissionForAlias("storage", call, "handleStoragePermission");
                return;
            }
        }

        startDocumentScan(call);
    }

    @PermissionCallback
    private void handleCameraPermission(PluginCall call) {
        if (getPermissionState("camera") == com.getcapacitor.PermissionState.GRANTED) {
            // Camera permission granted, now check storage
            scanDocument(call);
        } else {
            call.reject("Camera permission is required to scan documents");
        }
    }

    @PermissionCallback
    private void handleStoragePermission(PluginCall call) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            if (getPermissionState("readMediaImages") == com.getcapacitor.PermissionState.GRANTED) {
                startDocumentScan(call);
            } else {
                call.reject("Media access permission is required to save scanned documents");
            }
        } else {
            if (getPermissionState("storage") == com.getcapacitor.PermissionState.GRANTED) {
                startDocumentScan(call);
            } else {
                call.reject("Storage permission is required to save scanned documents");
            }
        }
    }    private void startDocumentScan(PluginCall call) {
        JSObject response = new JSObject();

        // create a document scanner
        documentScanner = new DocumentScanner(
            getActivity(),
            (ArrayList<String> documentScanResults) -> {
                // document scan success
                response.put(
                    "scannedImages",
                    new JSArray(documentScanResults)
                );
                response.put("status", "success");
                call.resolve(response);
                return null;
            },
            (String errorMessage) -> {
                // document scan error
                call.reject(errorMessage);
                return null;
            },
            () -> {
                // when user cancels document scan
                response.put("status", "cancel");
                call.resolve(response);
                return null;
            },
            call.getString("responseType"),
            call.getBoolean(DocumentScannerExtra.EXTRA_LET_USER_ADJUST_CROP),
            call.getInt(DocumentScannerExtra.EXTRA_MAX_NUM_DOCUMENTS),
            call.getInt(DocumentScannerExtra.EXTRA_CROPPED_IMAGE_QUALITY)
        );

        // launch the document scanner
        startActivityForResult(
            call,
            documentScanner.createDocumentScanIntent(),
            "documentScanResult"
        );
    }

    @ActivityCallback
    private void documentScanResult(PluginCall call, ActivityResult result) {
        // trigger callbacks (success, cancel, error)
        documentScanner.handleDocumentScanIntentResult(result);
    }
}
