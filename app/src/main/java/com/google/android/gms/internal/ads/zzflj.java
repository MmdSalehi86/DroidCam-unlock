package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzflj {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzbpq m35730EcrQTnpuWeUzy(final zzekg zzekgVar, final zzfsc zzfscVar) {
        return new zzbpq() { // from class: com.google.android.gms.internal.ads.zzflh
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                zzckl zzcklVar = (zzckl) obj;
                String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL missing from httpTrack GMSG.");
                    return;
                }
                zzfkf zzfkfVarMo32669eUzyhK = zzcklVar.mo32669eUzyhK();
                if (zzfkfVarMo32669eUzyhK != null && !zzfkfVarMo32669eUzyhK.f39314kFVOXoBRSAaY) {
                    zzfscVar.m36125EcrQTnpuWeUzy(str, zzfkfVarMo32669eUzyhK.f39357Cixm, null, null);
                    return;
                }
                zzfki zzfkiVarMo32698YbLdHgwGPDjtfZsN = ((zzcmb) zzcklVar).mo32698YbLdHgwGPDjtfZsN();
                if (zzfkiVarMo32698YbLdHgwGPDjtfZsN != null) {
                    zzekgVar.m34870lCixm(new zzeki(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX(), zzfkiVarMo32698YbLdHgwGPDjtfZsN.f39375EcrQTnpuWeUzy, str, 2));
                } else {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
                }
            }
        };
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzbpq m35731zyhKqkFVOX(final zzekg zzekgVar, final zzfsc zzfscVar, final zzctj zzctjVar, final zzdky zzdkyVar) {
        return new zzbpq() { // from class: com.google.android.gms.internal.ads.zzfli
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                zzcku zzckuVar = (zzcku) obj;
                zzbpp.m31641ixm(map, zzdkyVar);
                String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("URL missing from click GMSG.");
                } else {
                    zzekg zzekgVar2 = zzekgVar;
                    zzfsc zzfscVar2 = zzfscVar;
                    zzhbw.m37812OXoBRSAaYbL(zzbpp.m31642zyhKqkFVOX(zzckuVar, str), new zzflg(zzckuVar, zzctjVar, zzfscVar2, zzekgVar2), zzcfr.f31541zyhKqkFVOX);
                }
            }
        };
    }
}
