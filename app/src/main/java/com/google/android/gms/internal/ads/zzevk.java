package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevk implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f38388EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f38389zyhKqkFVOX;

    public zzevk(String str, boolean z) {
        this.f38389zyhKqkFVOX = str;
        this.f38388EcrQTnpuWeUzy = z;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        String str = this.f38389zyhKqkFVOX;
        Bundle bundle = (Bundle) obj;
        if (str != null) {
            Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, "pii");
            bundleM35740zyhKqkFVOX.putString("afai", str);
            bundleM35740zyhKqkFVOX.putBoolean("is_afai_lat", this.f38388EcrQTnpuWeUzy);
        }
    }
}
