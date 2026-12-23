package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgv implements BaseGmsClient.BaseConnectionCallbacks {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbgx f29317hKqkFVOX;

    public zzbgv(zzbgx zzbgxVar) {
        Objects.requireNonNull(zzbgxVar);
        this.f29317hKqkFVOX = zzbgxVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzbgx zzbgxVar = this.f29317hKqkFVOX;
        synchronized (zzbgxVar.m31042puWeUzyhK()) {
            try {
                if (zzbgxVar.m31040lCixm() != null) {
                    zzbgxVar.m31044YbLdHgwGPDjtfZsN(zzbgxVar.m31040lCixm().m31056oBRSAaYb());
                }
            } catch (DeadObjectException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to obtain a cache service instance.", e);
                this.f29317hKqkFVOX.m31046qkFVOXoBRSAaY();
            }
            this.f29317hKqkFVOX.m31042puWeUzyhK().notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        zzbgx zzbgxVar = this.f29317hKqkFVOX;
        synchronized (zzbgxVar.m31042puWeUzyhK()) {
            zzbgxVar.m31044YbLdHgwGPDjtfZsN(null);
            zzbgxVar.m31042puWeUzyhK().notifyAll();
        }
    }
}
