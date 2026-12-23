package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.inmobi.media.C2653bi;

/* JADX INFO: renamed from: com.inmobi.media.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2653bi extends WebChromeClient {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C2653bi(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public static final void a(JsResult jsResult, DialogInterface dialogInterface, int i) {
        jsResult.confirm();
    }

    public static final void b(JsResult jsResult, DialogInterface dialogInterface, int i) {
        jsResult.confirm();
    }

    public static final void c(JsResult jsResult, DialogInterface dialogInterface, int i) {
        jsResult.cancel();
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        if (defaultVideoPoster != null) {
            return defaultVideoPoster;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(consoleMessage, "cm");
        String str = consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId();
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 == null) {
            return true;
        }
        String str2 = GestureDetectorOnGestureListenerC3222xi.i1;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$cp(...)");
        ((C3239y9) interfaceC3213x9).c(str2, "Console message:" + str);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "origin");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(callback, "callback");
        if (this.a.u.get() != null) {
            new AlertDialog.Builder((Context) this.a.u.get()).setTitle("Location Permission").setMessage("Allow location access").setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.au
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C2653bi.a(callback, str, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.bu
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C2653bi.b(callback, str, dialogInterface, i);
                }
            }).create().show();
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jsResult, "result");
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str3 = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "jsAlert called with: " + str2 + str);
        }
        if (!this.a.a(jsResult)) {
            return true;
        }
        Activity fullScreenActivity = this.a.getFullScreenActivity();
        if (fullScreenActivity != null) {
            new AlertDialog.Builder(fullScreenActivity).setMessage(str2).setTitle(str).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.cu
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C2653bi.a(jsResult, dialogInterface, i);
                }
            }).setCancelable(false).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jsResult, "result");
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str3 = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str3, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str3, "jsConfirm called with: " + str2 + str);
        }
        if (!this.a.a(jsResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            new AlertDialog.Builder(this.a.getFullScreenActivity()).setMessage(str2).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.du
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C2653bi.b(jsResult, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.eu
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C2653bi.c(jsResult, dialogInterface, i);
                }
            }).create().show();
            return true;
        }
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webView, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "defaultValue");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jsPromptResult, "result");
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str4 = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str4, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str4, "jsPrompt called with: " + str2 + str);
        }
        if (!this.a.a(jsPromptResult)) {
            return true;
        }
        if (this.a.getFullScreenActivity() != null) {
            return false;
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.a.i;
        if (interfaceC3213x9 != null) {
            String str = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).c(str, "webview progress changed - " + i);
        }
        super.onProgressChanged(webView, i);
    }

    public static final void a(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        callback.invoke(str, true, false);
    }

    public static final void b(GeolocationPermissions.Callback callback, String str, DialogInterface dialogInterface, int i) {
        callback.invoke(str, false, false);
    }
}
