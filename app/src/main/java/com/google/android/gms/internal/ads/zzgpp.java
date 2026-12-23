package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgpp extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzgpr f41560zyhKqkFVOX;

    public zzgpp(zzgpr zzgprVar) {
        Objects.requireNonNull(zzgprVar);
        this.f41560zyhKqkFVOX = zzgprVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        zzgpr zzgprVar = this.f41560zyhKqkFVOX;
        synchronized (zzgprVar) {
            zzgprVar.m37227jtfZsNJMlC(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        zzgpr zzgprVar = this.f41560zyhKqkFVOX;
        synchronized (zzgprVar) {
            zzgprVar.m37227jtfZsNJMlC(null);
        }
    }
}
