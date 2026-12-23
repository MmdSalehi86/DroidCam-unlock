package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfg implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzfh f24123hKqkFVOX;

    public zzfg(zzfh zzfhVar) {
        Objects.requireNonNull(zzfhVar);
        this.f24123hKqkFVOX = zzfhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfh zzfhVar = this.f24123hKqkFVOX;
        if (zzfhVar.m26839gwGPDjtfZsNJMl() != null) {
            try {
                zzfhVar.m26839gwGPDjtfZsNJMl().mo26578x6428a58a(1);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
