package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzanf {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m29767zyhKqkFVOX(zzang zzangVar, zzank zzankVar, zzdt zzdtVar) {
        for (int i = 0; i < zzangVar.mo29770zyhKqkFVOX(); i++) {
            long jMo29768EcrQTnpuWeUzy = zzangVar.mo29768EcrQTnpuWeUzy(i);
            List listMo29769ixm = zzangVar.mo29769ixm(jMo29768EcrQTnpuWeUzy);
            if (!listMo29769ixm.isEmpty()) {
                if (i == zzangVar.mo29770zyhKqkFVOX() - 1) {
                    throw new IllegalStateException();
                }
                long jMo29768EcrQTnpuWeUzy2 = zzangVar.mo29768EcrQTnpuWeUzy(i + 1) - zzangVar.mo29768EcrQTnpuWeUzy(i);
                if (jMo29768EcrQTnpuWeUzy2 > 0) {
                    zzdtVar.mo29002RSAaYb(new zzand(listMo29769ixm, jMo29768EcrQTnpuWeUzy, jMo29768EcrQTnpuWeUzy2));
                }
            }
        }
    }
}
