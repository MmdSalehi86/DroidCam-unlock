package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2861jk extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(network, "network");
        ConcurrentHashMap concurrentHashMap = AbstractC2887kk.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "access$getTAG$p(...)");
        super.onAvailable(network);
        ((Kc) AbstractC2757fj.e.getValue()).b(new N2(10, 4, "available"));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(network, "network");
        ConcurrentHashMap concurrentHashMap = AbstractC2887kk.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "access$getTAG$p(...)");
        super.onLost(network);
        ((Kc) AbstractC2757fj.e.getValue()).b(new N2(10, 4, "lost"));
    }
}
