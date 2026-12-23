package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.webkit.Profile;
import androidx.webkit.ProfileStore;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Profile f32174zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32836EcrQTnpuWeUzy(zzcmx zzcmxVar) {
        ProfileStore profileStore;
        if (!WebViewFeature.m15540zyhKqkFVOX("MULTI_PROFILE")) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("WebViewFeature.MULTI_PROFILE is not supported");
            return;
        }
        try {
            profileStore = (ProfileStore) zzgar.m36653zyhKqkFVOX("androidx.webkit.ProfileStore", "getInstance", new zzgaq[0]);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e) {
            String strValueOf = String.valueOf(e.getMessage());
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Unable to get ProfileStore instance: ".concat(strValueOf));
            try {
                profileStore = (ProfileStore) zzgar.m36653zyhKqkFVOX("androidx.webkit.ProfileStore$-CC", "getInstance", new zzgaq[0]);
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Unable to get ProfileStore instance: ".concat(String.valueOf(e2.getMessage())));
                profileStore = null;
            }
        }
        if (profileStore != null) {
            this.f32174zyhKqkFVOX = profileStore.getOrCreateProfile("GMA_WEBVIEW_PROFILE");
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29980aYbLdHgwGPDjtfZ)).booleanValue()) {
                long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - zzcmxVar.f32180zyhKqkFVOX;
                zzdzk zzdzkVarM34439zyhKqkFVOX = zzcmxVar.f32179EcrQTnpuWeUzy.m32844RSAaYb().m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "webview_p_l");
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("webview_p_l", Long.toString(jMo28735EcrQTnpuWeUzy));
                zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
                return;
            }
            return;
        }
        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("WebViewCompat failure: No instance");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29980aYbLdHgwGPDjtfZ)).booleanValue()) {
            zzdzk zzdzkVarM34439zyhKqkFVOX2 = zzcmxVar.f32179EcrQTnpuWeUzy.m32844RSAaYb().m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX2.m34430ixm("action", "webview_p_f");
            zzdzkVarM34439zyhKqkFVOX2.m34430ixm("webview_p_f", "No instance");
            zzdzkVarM34439zyhKqkFVOX2.m34427RSAaYb();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32837zyhKqkFVOX(WebView webView) {
        if (this.f32174zyhKqkFVOX != null) {
            try {
                WebViewCompat.m15536zyhKq(webView, "GMA_WEBVIEW_PROFILE");
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("WebViewCompat Profile is defined");
            } catch (IllegalStateException e) {
                String strConcat = "WebViewCompat error: ".concat(e.toString());
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30367QTnpuWeU)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "WebViewCompat.setProfile");
                }
            }
        }
    }
}
