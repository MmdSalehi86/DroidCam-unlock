package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzib f48181zyhKqkFVOX;

    public zzhj(zzpf zzpfVar) {
        this.f48181zyhKqkFVOX = zzpfVar.m45503zyhK();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m45058zyhKqkFVOX() {
        try {
            zzib zzibVar = this.f48181zyhKqkFVOX;
            PackageManagerWrapper packageManagerWrapperM28797zyhKqkFVOX = Wrappers.m28797zyhKqkFVOX(zzibVar.mo45158oBRSAaY());
            if (packageManagerWrapperM28797zyhKqkFVOX != null) {
                return packageManagerWrapperM28797zyhKqkFVOX.m28794jtfZsNJMlC("com.android.vending", 128).versionCode >= 80837300;
            }
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            this.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
