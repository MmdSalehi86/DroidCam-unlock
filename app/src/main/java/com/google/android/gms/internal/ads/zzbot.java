package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbot implements zzbpq {
    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcku zzckuVar = (zzcku) obj;
        try {
            String str = (String) map.get("enabled");
            zzbpq zzbpqVar = zzbpp.f30741zyhKqkFVOX;
            if (!zzgss.m37362oBRSAaY("true", str) && !zzgss.m37362oBRSAaY("false", str)) {
                return;
            }
            zzgch.m36755zyhKqkFVOX(zzckuVar.getContext()).m36757RSAaYb(Boolean.parseBoolean(str));
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
