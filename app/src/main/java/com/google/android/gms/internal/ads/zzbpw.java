package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpw implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f30760EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f30761zyhKqkFVOX;

    public zzbpw(Context context, Map map) {
        this.f30761zyhKqkFVOX = context;
        this.f30760EcrQTnpuWeUzy = map;
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcdz zzcdzVarM27394RSAaYb = com.google.android.gms.ads.internal.zzt.m27394RSAaYb();
        Context context = this.f30761zyhKqkFVOX;
        if (zzcdzVarM27394RSAaYb.m32206zyhKqkFVOX(context)) {
            String str = (String) map.get("eventName");
            String str2 = (String) map.get("eventId");
            int iHashCode = str.hashCode();
            if (iHashCode != 94399) {
                if (iHashCode != 94401) {
                    if (iHashCode == 94407 && str.equals("_ai")) {
                        com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32193DjtfZs(context, str2, (Map) this.f30760EcrQTnpuWeUzy.get("_ai"));
                        return;
                    }
                } else if (str.equals("_ac")) {
                    com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32207YbLdHgwGPDjtfZsN(context, str2, (Map) this.f30760EcrQTnpuWeUzy.get("_ac"));
                    return;
                }
            } else if (str.equals("_aa")) {
                com.google.android.gms.ads.internal.zzt.m27394RSAaYb().m32208zyhKq(context, str2);
                return;
            }
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("logScionEvent gmsg contained unsupported eventName");
        }
    }
}
