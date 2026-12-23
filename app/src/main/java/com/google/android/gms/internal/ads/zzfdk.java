package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdk implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f38919EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgcg f38920ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AdvertisingIdClient.Info f38921zyhKqkFVOX;

    public zzfdk(AdvertisingIdClient.Info info, String str, zzgcg zzgcgVar) {
        this.f38921zyhKqkFVOX = info;
        this.f38919EcrQTnpuWeUzy = str;
        this.f38920ixm = zzgcgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        try {
            JSONObject jSONObjectM27153puWeUzyhK = com.google.android.gms.ads.internal.util.zzbp.m27153puWeUzyhK((JSONObject) obj, "pii");
            AdvertisingIdClient.Info info = this.f38921zyhKqkFVOX;
            if (info == null || TextUtils.isEmpty(info.getId())) {
                String str = this.f38919EcrQTnpuWeUzy;
                if (str != null) {
                    jSONObjectM27153puWeUzyhK.put("pdid", str);
                    jSONObjectM27153puWeUzyhK.put("pdidtype", "ssaid");
                    return;
                }
                return;
            }
            jSONObjectM27153puWeUzyhK.put("rdid", info.getId());
            jSONObjectM27153puWeUzyhK.put("is_lat", info.isLimitAdTrackingEnabled());
            jSONObjectM27153puWeUzyhK.put("idtype", "adid");
            zzgcg zzgcgVar = this.f38920ixm;
            if (zzgcgVar.m36753ixm()) {
                jSONObjectM27153puWeUzyhK.put("paidv1_id_android_3p", zzgcgVar.m36754zyhKqkFVOX());
                jSONObjectM27153puWeUzyhK.put("paidv1_creation_time_android_3p", zzgcgVar.m36752EcrQTnpuWeUzy());
            }
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Failed putting Ad ID.", e);
        }
    }
}
