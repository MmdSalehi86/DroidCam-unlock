package com.dev47apps.obsdroidcam;

import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.internal.ads.zzbsn;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1287uF {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m21580RSAaYb(zzbsn zzbsnVar, String str, Map map) {
        try {
            zzbsnVar.mo31707zyhKqkFVOX(str, zzay.m26560zyhKqkFVOX().m27017sNJMlCixm(map));
        } catch (JSONException unused) {
            int i = zze.f24516EcrQTnpuWeUzy;
            zzo.m27058jtfZsNJMlC("Could not convert parameters to JSON.");
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m21581ixm(zzbsn zzbsnVar, String str, JSONObject jSONObject) {
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(string);
        sb.append(");");
        String string2 = sb.toString();
        int i = zze.f24516EcrQTnpuWeUzy;
        zzo.m27057zyhKqkFVOX("Dispatching AFMA event: ".concat(string2));
        zzbsnVar.mo31708EcrQTnpuWeUzy(sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m21582zyhKqkFVOX(zzbsn zzbsnVar, String str, JSONObject jSONObject) {
        zzbsnVar.mo31709qkFVOXoBRSAaY(str, jSONObject.toString());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m21579EcrQTnpuWeUzy(zzbsn zzbsnVar, String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length() + 2);
        sb.append(str);
        sb.append("(");
        sb.append(str2);
        sb.append(KLiisXuGtUW.hQLhcX);
        zzbsnVar.mo31708EcrQTnpuWeUzy(sb.toString());
    }
}
