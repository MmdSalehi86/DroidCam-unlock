package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfah implements zzfci {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfke f38683zyhKqkFVOX;

    public zzfah(zzfke zzfkeVar) {
        this.f38683zyhKqkFVOX = zzfkeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfke zzfkeVar = this.f38683zyhKqkFVOX;
        if (zzfkeVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29668ixm)).booleanValue()) {
                return;
            }
            bundle.putBoolean("render_in_browser", zzfkeVar.m35595EcrQTnpuWeUzy());
            bundle.putBoolean("disable_ml", zzfkeVar.m35597ixm());
        }
    }
}
