package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepx implements zzelu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdxc f38008EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f38009zyhKqkFVOX = new HashMap();

    public zzepx(zzdxc zzdxcVar) {
        this.f38008EcrQTnpuWeUzy = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzelu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzelv mo34932zyhKqkFVOX(String str, JSONObject jSONObject) {
        zzelv zzelvVar;
        synchronized (this) {
            try {
                Map map = this.f38009zyhKqkFVOX;
                zzelvVar = (zzelv) map.get(str);
                if (zzelvVar == null) {
                    zzelvVar = new zzelv(this.f38008EcrQTnpuWeUzy.m34346zyhKqkFVOX(str, jSONObject), new zzeni(), str);
                    map.put(str, zzelvVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzelvVar;
    }
}
