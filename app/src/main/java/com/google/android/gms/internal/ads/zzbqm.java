package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbqm extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return false;
        }
        return webViewClientMo26511zyhKqkFVOX.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onScaleChanged(webView, f, f2);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onTooManyRedirects(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return null;
        }
        return webViewClientMo26511zyhKqkFVOX.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return false;
        }
        return webViewClientMo26511zyhKqkFVOX.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return false;
        }
        return webViewClientMo26511zyhKqkFVOX.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract WebViewClient mo26511zyhKqkFVOX();

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return;
        }
        webViewClientMo26511zyhKqkFVOX.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return null;
        }
        return webViewClientMo26511zyhKqkFVOX.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewClient webViewClientMo26511zyhKqkFVOX = mo26511zyhKqkFVOX();
        if (webViewClientMo26511zyhKqkFVOX == null) {
            return false;
        }
        return webViewClientMo26511zyhKqkFVOX.shouldOverrideUrlLoading(webView, str);
    }
}
