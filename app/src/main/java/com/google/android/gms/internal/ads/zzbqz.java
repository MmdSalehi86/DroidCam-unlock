package com.google.android.gms.internal.ads;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.h5.H5AdsRequestHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqz extends zzbqm {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final /* synthetic */ int f30798RSAaYb = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final H5AdsRequestHandler f30799EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WebView f30800ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public WebViewClient f30801zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzbqm, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        if (m31685EcrQTnpuWeUzy(webView) && !this.f30799EcrQTnpuWeUzy.m26510zyhKqkFVOX(str)) {
            super.onLoadResource(webView, str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqm, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (!m31685EcrQTnpuWeUzy(this.f30800ixm)) {
            return false;
        }
        if (this.f30799EcrQTnpuWeUzy.m26510zyhKqkFVOX(webResourceRequest.getUrl().toString())) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31685EcrQTnpuWeUzy(WebView webView) {
        if (this.f30800ixm.equals(webView)) {
            return true;
        }
        com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbqm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final WebViewClient mo26511zyhKqkFVOX() {
        return this.f30801zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbqm, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!m31685EcrQTnpuWeUzy(webView)) {
            return false;
        }
        if (this.f30799EcrQTnpuWeUzy.m26510zyhKqkFVOX(str)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
