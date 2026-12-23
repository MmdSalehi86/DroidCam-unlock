package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbps implements zzbpq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbpt f30754zyhKqkFVOX;

    public zzbps(zzbpt zzbptVar) {
        this.f30754zyhKqkFVOX = zzbptVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcku zzckuVar = (zzcku) obj;
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        float f = 0.0f;
        try {
            if (map.get("blurRadius") != null) {
                f = Float.parseFloat((String) map.get("blurRadius"));
            }
        } catch (NumberFormatException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Fail to parse float", e);
        }
        zzbpt zzbptVar = this.f30754zyhKqkFVOX;
        zzbptVar.m31647zyhKqkFVOX(zEquals);
        zzbptVar.m31644EcrQTnpuWeUzy(zEquals2, f);
        zzckuVar.mo32706ZsNJMlCixm(zEquals);
    }
}
