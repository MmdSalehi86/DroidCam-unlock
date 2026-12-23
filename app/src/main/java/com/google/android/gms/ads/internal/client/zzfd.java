package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfd implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzfe f24120hKqkFVOX;

    public zzfd(zzfe zzfeVar) {
        Objects.requireNonNull(zzfeVar);
        this.f24120hKqkFVOX = zzfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzff zzffVar = this.f24120hKqkFVOX.f24121hKqkFVOX;
        if (zzffVar.m26838gwGPDjtfZsNJMl() != null) {
            try {
                zzffVar.m26838gwGPDjtfZsNJMl().mo26578x6428a58a(1);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
