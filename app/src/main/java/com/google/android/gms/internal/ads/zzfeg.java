package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfeg implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f38951EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f38952zyhKqkFVOX;

    public zzfeg(String str, String str2) {
        this.f38952zyhKqkFVOX = str;
        this.f38951EcrQTnpuWeUzy = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        try {
            JSONObject jSONObjectM27153puWeUzyhK = com.google.android.gms.ads.internal.util.zzbp.m27153puWeUzyhK((JSONObject) obj, "pii");
            jSONObjectM27153puWeUzyhK.put("doritos", this.f38952zyhKqkFVOX);
            jSONObjectM27153puWeUzyhK.put("doritos_v2", this.f38951EcrQTnpuWeUzy);
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed putting doritos string.");
        }
    }
}
