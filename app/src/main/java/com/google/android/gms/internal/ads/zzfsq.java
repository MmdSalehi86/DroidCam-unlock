package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfsq extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfss f39868zyhKqkFVOX;

    public zzfsq(zzfss zzfssVar) {
        Objects.requireNonNull(zzfssVar);
        this.f39868zyhKqkFVOX = zzfssVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f39868zyhKqkFVOX.m36170YbLdHgwGPDjtfZsN(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.f39868zyhKqkFVOX.m36170YbLdHgwGPDjtfZsN(false);
    }
}
