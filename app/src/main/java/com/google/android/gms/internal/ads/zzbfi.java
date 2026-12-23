package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbfi implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbfj f29232hKqkFVOX;

    public zzbfi(zzbfj zzbfjVar) {
        Objects.requireNonNull(zzbfjVar);
        this.f29232hKqkFVOX = zzbfjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbfj zzbfjVar = this.f29232hKqkFVOX;
        synchronized (zzbfjVar.m30981jtfZsNJMlC()) {
            if (zzbfjVar.m30982qkFVOXoBRSAaY().get() && zzbfjVar.m30978puWeUzyhK()) {
                zzbfjVar.m30982qkFVOXoBRSAaY().set(false);
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("App went background");
                Iterator it = zzbfjVar.m30976lCixm().iterator();
                while (it.hasNext()) {
                    try {
                        ((zzbfk) it.next()).mo26916AaYbLdH(false);
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                    }
                }
            } else {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("App is still foreground");
            }
        }
    }
}
