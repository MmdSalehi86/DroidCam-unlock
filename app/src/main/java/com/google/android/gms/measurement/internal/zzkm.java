package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkm implements zzpn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzli f48438zyhKqkFVOX;

    public zzkm(zzli zzliVar) {
        Objects.requireNonNull(zzliVar);
        this.f48438zyhKqkFVOX = zzliVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzpn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo45210zyhKqkFVOX(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f48438zyhKqkFVOX.m45226EcrQTnpuWeU("auto", "_err", bundle);
        } else {
            this.f48438zyhKqkFVOX.m45242sNJMlCixm("auto", "_err", bundle, str);
        }
    }
}
