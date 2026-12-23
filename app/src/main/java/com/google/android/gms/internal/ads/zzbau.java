package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbau extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbav f28975zyhKqkFVOX;

    public zzbau(zzbav zzbavVar) {
        Objects.requireNonNull(zzbavVar);
        this.f28975zyhKqkFVOX = zzbavVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        synchronized (zzbav.class) {
            this.f28975zyhKqkFVOX.m30692RSAaYb(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        synchronized (zzbav.class) {
            this.f28975zyhKqkFVOX.m30692RSAaYb(null);
        }
    }
}
