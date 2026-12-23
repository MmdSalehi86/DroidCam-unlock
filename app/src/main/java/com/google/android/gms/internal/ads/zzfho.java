package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfho implements zzgta {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfhs f39134zyhKqkFVOX;

    public zzfho(zzfhs zzfhsVar) {
        Objects.requireNonNull(zzfhsVar);
        this.f39134zyhKqkFVOX = zzfhsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgta
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", (zzegr) obj);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to get a cache key, reverting to legacy flow.");
        zzfhs zzfhsVar = this.f39134zyhKqkFVOX;
        zzfhsVar.m35539RSAaYb(new zzfhq(null, zzfhsVar.m35538EcrQTnpuWeUzy(), null));
        return zzfhsVar.m35540ixm();
    }
}
