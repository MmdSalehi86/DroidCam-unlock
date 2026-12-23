package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfcr implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f38849EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f38850zyhKqkFVOX;

    public zzfcr(int i, int i2) {
        this.f38850zyhKqkFVOX = i;
        this.f38849EcrQTnpuWeUzy = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        int i;
        int i2 = this.f38850zyhKqkFVOX;
        Bundle bundle = (Bundle) obj;
        if (i2 == -1 || (i = this.f38849EcrQTnpuWeUzy) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i2);
        bundle.putInt("crashes_without_flags", i);
        com.google.android.gms.ads.internal.client.zzay zzayVar = com.google.android.gms.ads.internal.client.zzay.f24014qkFVOXoBRSAaY;
        if (com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31378ixm()) {
            bundle.putBoolean(xBrkh.ERvYDe, true);
        }
    }
}
