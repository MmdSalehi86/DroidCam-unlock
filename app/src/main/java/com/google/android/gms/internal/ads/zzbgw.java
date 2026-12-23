package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbgw implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbgx f29318hKqkFVOX;

    public zzbgw(zzbgx zzbgxVar) {
        Objects.requireNonNull(zzbgxVar);
        this.f29318hKqkFVOX = zzbgxVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        zzbgx zzbgxVar = this.f29318hKqkFVOX;
        synchronized (zzbgxVar.m31042puWeUzyhK()) {
            try {
                zzbgxVar.m31044YbLdHgwGPDjtfZsN(null);
                if (zzbgxVar.m31040lCixm() != null) {
                    zzbgxVar.m31039fZsNJMl(null);
                }
                zzbgxVar.m31042puWeUzyhK().notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
