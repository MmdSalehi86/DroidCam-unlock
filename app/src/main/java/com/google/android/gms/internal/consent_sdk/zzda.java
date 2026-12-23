package com.google.android.gms.internal.consent_sdk;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public final class zzda {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Boolean f45634zyhKqkFVOX;

    private zzda() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m41598zyhKqkFVOX(WebView webView, String str) {
        boolean zBooleanValue;
        synchronized (zzda.class) {
            if (f45634zyhKqkFVOX == null) {
                try {
                    webView.evaluateJavascript("(function(){})()", null);
                    f45634zyhKqkFVOX = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    f45634zyhKqkFVOX = Boolean.FALSE;
                }
                zBooleanValue = f45634zyhKqkFVOX.booleanValue();
            } else {
                zBooleanValue = f45634zyhKqkFVOX.booleanValue();
            }
            throw th;
        }
        if (zBooleanValue) {
            webView.evaluateJavascript(str, null);
        } else {
            webView.loadUrl("javascript:".concat(str));
        }
    }
}
