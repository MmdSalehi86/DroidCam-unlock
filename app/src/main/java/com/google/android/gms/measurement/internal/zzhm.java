package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhm implements com.google.android.gms.internal.measurement.zzr {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzhs f48184zyhKqkFVOX;

    public zzhm(zzhs zzhsVar) {
        Objects.requireNonNull(zzhsVar);
        this.f48184zyhKqkFVOX = zzhsVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo43883zyhKqkFVOX(int i, String str, List list, boolean z, boolean z2) {
        zzgr zzgrVarM44927xm;
        int i2 = i - 1;
        if (i2 == 0) {
            zzgrVarM44927xm = this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm();
        } else if (i2 != 1) {
            if (i2 == 3) {
                zzgrVarM44927xm = this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm();
            } else if (i2 != 4) {
                zzgrVarM44927xm = this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44920lCixm();
            } else if (z) {
                zzgrVarM44927xm = this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44923DjtfZsNJMl();
            } else {
                zzgrVarM44927xm = !z2 ? this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm() : this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
            }
        } else if (z) {
            zzgrVarM44927xm = this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44918EcrQTnpuWeU();
        } else {
            zzgrVarM44927xm = !z2 ? this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX() : this.f48184zyhKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP();
        }
        int size = list.size();
        if (size == 1) {
            zzgrVarM44927xm.m44908EcrQTnpuWeUzy(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzgrVarM44927xm.m44910ixm(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzgrVarM44927xm.m44911zyhKqkFVOX(str);
        } else {
            zzgrVarM44927xm.m44909RSAaYb(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
