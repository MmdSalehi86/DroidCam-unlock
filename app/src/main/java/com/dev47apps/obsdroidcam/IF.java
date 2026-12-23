package com.dev47apps.obsdroidcam;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.android.billingclient.api.qkFVOXoBRSAaY;
import com.google.android.gms.internal.play_billing.zzat;
import com.google.android.gms.internal.play_billing.zzc;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class IF implements ServiceConnection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ qkFVOXoBRSAaY f17017hKqkFVOX;

    public /* synthetic */ IF(qkFVOXoBRSAaY qkfvoxobrsaay, JF jf) {
        Objects.requireNonNull(qkfvoxobrsaay);
        this.f17017hKqkFVOX = qkfvoxobrsaay;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzc.m43989DjtfZs("BillingClientTesting", "Billing Override Service connected.");
        qkFVOXoBRSAaY qkfvoxobrsaay = this.f17017hKqkFVOX;
        qkfvoxobrsaay.f16328YbLdHgw = zzat.m43933AaYbLdH(iBinder);
        qkfvoxobrsaay.f16327OXoBRSAa = 2;
        qkfvoxobrsaay.m16341XoBRSAaYbLdH(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzc.m43995qkFVOXoB(IYMZFCeqcg.IfuThQod, "Billing Override Service disconnected.");
        qkFVOXoBRSAaY qkfvoxobrsaay = this.f17017hKqkFVOX;
        qkfvoxobrsaay.f16328YbLdHgw = null;
        qkfvoxobrsaay.f16327OXoBRSAa = 0;
    }
}
