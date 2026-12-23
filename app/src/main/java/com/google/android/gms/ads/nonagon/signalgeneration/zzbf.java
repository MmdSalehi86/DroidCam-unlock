package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.google.android.gms.internal.ads.zzbka;
import com.google.android.gms.internal.ads.zzbkv;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbf extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ TaggingLibraryJsInterface f24928EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ String f24929zyhKqkFVOX;

    public zzbf(TaggingLibraryJsInterface taggingLibraryJsInterface, String str) {
        this.f24929zyhKqkFVOX = str;
        Objects.requireNonNull(taggingLibraryJsInterface);
        this.f24928EcrQTnpuWeUzy = taggingLibraryJsInterface;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo27686zyhKqkFVOX(String str) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
        String strConcat = ((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue() ? ",\"as\":".concat(this.f24928EcrQTnpuWeUzy.m27615oBRSAaY().m27616EcrQTnpuWeUzy().toString()) : "";
        String str2 = this.f24929zyhKqkFVOX;
        Locale locale = Locale.getDefault();
        zzbka zzbkaVar = zzbkv.f30582oBRSAaY;
        final String str3 = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str, Long.valueOf(((Boolean) zzbkaVar.m31482oBRSAaY()).booleanValue() ? ((Long) zzbkv.f30578puWeUzyhK.m31482oBRSAaY()).longValue() : 0L), strConcat);
        if (((Boolean) zzbkaVar.m31482oBRSAaY()).booleanValue()) {
            try {
                this.f24928EcrQTnpuWeUzy.m27611RSAaYb().execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24925hKqkFVOX.f24928EcrQTnpuWeUzy.m27612ixm().evaluateJavascript(str3, null);
                    }
                });
            } catch (RuntimeException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "TaggingLibraryJsInterface.getQueryInfo.onFailure");
            }
        } else {
            this.f24928EcrQTnpuWeUzy.m27612ixm().evaluateJavascript(str3, null);
        }
        if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue() && ((Boolean) zzbkv.f30576RSAaYb.m31482oBRSAaY()).booleanValue()) {
            this.f24928EcrQTnpuWeUzy.m27614jtfZsNJMlC().m27689ixm();
        }
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo27685EcrQTnpuWeUzy(QueryInfo queryInfo) {
        String strConcat;
        final String str;
        long jLongValue;
        String strM27763EcrQTnpuWeUzy = queryInfo.m27763EcrQTnpuWeUzy();
        long jLongValue2 = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("paw_id", this.f24929zyhKqkFVOX);
            if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue()) {
                jSONObject.put("as", this.f24928EcrQTnpuWeUzy.m27615oBRSAaY().m27616EcrQTnpuWeUzy());
            }
            String str2 = NIUmUeJA.yPYGUQSyYAobRO;
            if (((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue()) {
                jLongValue = ((Long) zzbkv.f30578puWeUzyhK.m31482oBRSAaY()).longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.put(str2, jLongValue);
            jSONObject.put("signal", strM27763EcrQTnpuWeUzy);
            str = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
        } catch (JSONException unused) {
            if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue()) {
                strConcat = ",\"as\":".concat(this.f24928EcrQTnpuWeUzy.m27615oBRSAaY().m27616EcrQTnpuWeUzy().toString());
            } else {
                strConcat = "";
            }
            String str3 = this.f24929zyhKqkFVOX;
            Locale locale = Locale.getDefault();
            String strM27763EcrQTnpuWeUzy2 = queryInfo.m27763EcrQTnpuWeUzy();
            if (((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue()) {
                jLongValue2 = ((Long) zzbkv.f30578puWeUzyhK.m31482oBRSAaY()).longValue();
            }
            str = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str3, strM27763EcrQTnpuWeUzy2, Long.valueOf(jLongValue2), strConcat);
        }
        if (((Boolean) zzbkv.f30582oBRSAaY.m31482oBRSAaY()).booleanValue()) {
            try {
                this.f24928EcrQTnpuWeUzy.m27611RSAaYb().execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbe
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24927hKqkFVOX.f24928EcrQTnpuWeUzy.m27612ixm().evaluateJavascript(str, null);
                    }
                });
            } catch (RuntimeException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "TaggingLibraryJsInterface.getQueryInfo.onSuccess");
            }
        } else {
            this.f24928EcrQTnpuWeUzy.m27612ixm().evaluateJavascript(str, null);
        }
        if (((Boolean) zzbkv.f30577ixm.m31482oBRSAaY()).booleanValue() && ((Boolean) zzbkv.f30576RSAaYb.m31482oBRSAaY()).booleanValue()) {
            this.f24928EcrQTnpuWeUzy.m27614jtfZsNJMlC().m27689ixm();
        }
    }
}
