package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f34692EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f34693zyhKqkFVOX;

    public zzcrr(Map map, Map map2) {
        this.f34693zyhKqkFVOX = map;
        this.f34692EcrQTnpuWeUzy = map2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m33160zyhKqkFVOX(zzfkq zzfkqVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        for (zzfko zzfkoVar : zzfkqVar.f39408EcrQTnpuWeUzy.f39406ixm) {
            Map map = this.f34693zyhKqkFVOX;
            String str = zzfkoVar.f39403zyhKqkFVOX;
            if (!map.containsKey(str) || (jSONObject2 = zzfkoVar.f39402EcrQTnpuWeUzy) == null) {
                Map map2 = this.f34692EcrQTnpuWeUzy;
                if (map2.containsKey(str) && (jSONObject = zzfkoVar.f39402EcrQTnpuWeUzy) != null) {
                    zzcrt zzcrtVar = (zzcrt) map2.get(str);
                    HashMap map3 = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject.optString(next);
                        if (strOptString != null) {
                            map3.put(next, strOptString);
                        }
                    }
                    zzcrtVar.mo33163zyhKqkFVOX(map3);
                }
            } else {
                ((zzcru) map.get(str)).mo33164sNJMlCixm(jSONObject2);
            }
        }
    }
}
