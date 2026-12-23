package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaie extends zzafk {
    public zzaie(final zzagl zzaglVar, int i, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzaglVar);
        zzafh zzafhVar = new zzafh() { // from class: com.google.android.gms.internal.ads.zzaic
            @Override // com.google.android.gms.internal.ads.zzafh
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ long mo29328zyhKqkFVOX(long j4) {
                return zzaglVar.m29429EcrQTnpuWeUzy(j4);
            }
        };
        zzaid zzaidVar = new zzaid(zzaglVar, i, null);
        long jM29432zyhKqkFVOX = zzaglVar.m29432zyhKqkFVOX();
        long j4 = zzaglVar.f26731fZsNJMl;
        int i2 = zzaglVar.f26730RSAaYb;
        if (i2 > 0) {
            j3 = ((((long) i2) + ((long) zzaglVar.f26733ixm)) / 2) + 1;
        } else {
            int i3 = zzaglVar.f26735zyhKqkFVOX;
            long j5 = 4096;
            if (i3 == zzaglVar.f26728EcrQTnpuWeUzy && i3 > 0) {
                j5 = i3;
            }
            j3 = 64 + (((j5 * ((long) zzaglVar.f26738qkFVOXoBRSAaY)) * ((long) zzaglVar.f26734puWeUzyhK)) / 8);
        }
        super(zzafhVar, zzaidVar, jM29432zyhKqkFVOX, 0L, j4, j, j2, j3, Math.max(6, zzaglVar.f26733ixm));
    }
}
