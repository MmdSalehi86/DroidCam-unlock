package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcmg f32170EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcme f32171zyhKqkFVOX;

    public zzcmf(zzcmg zzcmgVar, zzcme zzcmeVar) {
        this.f32171zyhKqkFVOX = zzcmeVar;
        this.f32170EcrQTnpuWeUzy = zzcmgVar;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Click string is empty, not proceeding.");
            return "";
        }
        zzcmg zzcmgVar = this.f32170EcrQTnpuWeUzy;
        zzbap zzbapVarMo32696sNJMlCixm = ((zzcmn) zzcmgVar).mo32696sNJMlCixm();
        if (zzbapVarMo32696sNJMlCixm == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Signal utils is empty, ignoring.");
            return "";
        }
        zzbak zzbakVarM30683EcrQTnpuWeUzy = zzbapVarMo32696sNJMlCixm.m30683EcrQTnpuWeUzy();
        if (zzbakVarM30683EcrQTnpuWeUzy == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Signals object is empty, ignoring.");
            return "";
        }
        if (zzcmgVar.getContext() != null) {
            return zzbakVarM30683EcrQTnpuWeUzy.mo27373jtfZsNJMlC(zzcmgVar.getContext(), str, ((zzcmp) zzcmgVar).mo32711ixm(), zzcmgVar.mo32494puWeUzyhK());
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        zzcmg zzcmgVar = this.f32170EcrQTnpuWeUzy;
        zzbap zzbapVarMo32696sNJMlCixm = ((zzcmn) zzcmgVar).mo32696sNJMlCixm();
        if (zzbapVarMo32696sNJMlCixm == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Signal utils is empty, ignoring.");
            return "";
        }
        zzbak zzbakVarM30683EcrQTnpuWeUzy = zzbapVarMo32696sNJMlCixm.m30683EcrQTnpuWeUzy();
        if (zzbakVarM30683EcrQTnpuWeUzy == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Signals object is empty, ignoring.");
            return "";
        }
        if (zzcmgVar.getContext() != null) {
            return zzbakVarM30683EcrQTnpuWeUzy.mo27360DjtfZs(zzcmgVar.getContext(), ((zzcmp) zzcmgVar).mo32711ixm(), zzcmgVar.mo32494puWeUzyhK());
        }
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignalsJson() {
        zzcmg zzcmgVar = this.f32170EcrQTnpuWeUzy;
        zzbiq.m31383zyhKqkFVOX(zzcmgVar.getContext());
        String viewSignals = getViewSignals();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29960KqkFVOXoB)).booleanValue()) {
            return viewSignals;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ms", viewSignals);
            zzcms zzcmsVarMo32722tfZsNJMlCixm = ((zzcku) zzcmgVar).mo32722tfZsNJMlCixm();
            zzdbn zzdbnVarMo32783VOXoBRSAaYb = zzcmsVarMo32722tfZsNJMlCixm != null ? zzcmsVarMo32722tfZsNJMlCixm.mo32783VOXoBRSAaYb() : null;
            if (zzdbnVarMo32783VOXoBRSAaYb != null) {
                long jM33539zyhKqkFVOX = zzdbnVarMo32783VOXoBRSAaYb.m33539zyhKqkFVOX();
                if (jM33539zyhKqkFVOX > 0) {
                    jSONObject.put("plcmtid", jM33539zyhKqkFVOX);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Error constructing JSON.", e);
            return "";
        }
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (!TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32168hKqkFVOX.m32832zyhKqkFVOX(str);
                }
            });
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL is empty, ignoring message");
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m32832zyhKqkFVOX(String str) {
        this.f32171zyhKqkFVOX.mo32831zyhKqkFVOX(Uri.parse(str));
    }
}
