package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.sdk.AppLovinEventParameters;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqj implements zzbpq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbqi f30790zyhKqkFVOX;

    public zzbqj(zzbqi zzbqiVar) {
        this.f30790zyhKqkFVOX = zzbqiVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m31674EcrQTnpuWeUzy(zzcku zzckuVar, zzbqi zzbqiVar) {
        zzckuVar.mo32714HgwGPDjtfZsNJMl("/reward", new zzbqj(zzbqiVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        String str = (String) map.get("action");
        if (!"grant".equals(str)) {
            if ("video_start".equals(str)) {
                this.f30790zyhKqkFVOX.mo31673zyhKqkFVOX();
                return;
            } else {
                if (FVRkcAUBdBL.AgwlSMNkwdDpf.equals(str)) {
                    this.f30790zyhKqkFVOX.zzc();
                    return;
                }
                return;
            }
        }
        zzccb zzccbVar = null;
        try {
            int i = Integer.parseInt((String) map.get(AppLovinEventParameters.REVENUE_AMOUNT));
            String str2 = (String) map.get("type");
            if (!TextUtils.isEmpty(str2)) {
                zzccbVar = new zzccb(str2, i);
            }
        } catch (NumberFormatException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Unable to parse reward amount.", e);
        }
        this.f30790zyhKqkFVOX.mo31672Cixm(zzccbVar);
    }
}
