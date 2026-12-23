package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfae implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Bundle f38681zyhKqkFVOX;

    public zzfae(Bundle bundle) {
        this.f38681zyhKqkFVOX = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, "device");
        bundleM35740zyhKqkFVOX.putBundle("android_mem_info", this.f38681zyhKqkFVOX);
        bundle.putBundle("device", bundleM35740zyhKqkFVOX);
    }
}
