package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewq implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f38469EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final double f38470zyhKqkFVOX;

    public zzewq(double d, boolean z) {
        this.f38470zyhKqkFVOX = d;
        this.f38469EcrQTnpuWeUzy = z;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, "device");
        bundle.putBundle("device", bundleM35740zyhKqkFVOX);
        Bundle bundleM35740zyhKqkFVOX2 = zzfln.m35740zyhKqkFVOX(bundleM35740zyhKqkFVOX, "battery");
        bundleM35740zyhKqkFVOX.putBundle("battery", bundleM35740zyhKqkFVOX2);
        bundleM35740zyhKqkFVOX2.putBoolean("is_charging", this.f38469EcrQTnpuWeUzy);
        bundleM35740zyhKqkFVOX2.putDouble("battery_level", this.f38470zyhKqkFVOX);
    }
}
