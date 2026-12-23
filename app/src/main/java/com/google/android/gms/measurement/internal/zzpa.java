package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzpa implements zzpn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzpf f48768zyhKqkFVOX;

    public zzpa(zzpf zzpfVar) {
        Objects.requireNonNull(zzpfVar);
        this.f48768zyhKqkFVOX = zzpfVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzpn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo45210zyhKqkFVOX(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f48768zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzoz(this, str, str2, bundle));
            return;
        }
        zzpf zzpfVar = this.f48768zyhKqkFVOX;
        if (zzpfVar.m45448yhKqkFVOXoB() != null) {
            zzpfVar.m45448yhKqkFVOXoB().mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("AppId not known when logging event", str2);
        }
    }
}
