package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zaat implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zaaw f25386hKqkFVOX;

    public /* synthetic */ zaat(zaaw zaawVar, zaas zaasVar) {
        this.f25386hKqkFVOX = zaawVar;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        ((com.google.android.gms.signin.zae) Preconditions.m28484qkFVOXoB(this.f25386hKqkFVOX.f25402YbLdHgwGPDjtfZsN)).mo45675qkFVOXoB(new zaar(this.f25386hKqkFVOX));
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo20407Cixm(ConnectionResult connectionResult) {
        this.f25386hKqkFVOX.f25388EcrQTnpuWeUzy.lock();
        try {
            if (this.f25386hKqkFVOX.m28182EcrQTnpuWeU(connectionResult)) {
                this.f25386hKqkFVOX.m28187puWeUzyhK();
                this.f25386hKqkFVOX.m28185qkFVOXoB();
            } else {
                this.f25386hKqkFVOX.m28188YbLdHgwGPDjtfZsN(connectionResult);
            }
        } finally {
            this.f25386hKqkFVOX.f25388EcrQTnpuWeUzy.unlock();
        }
    }
}
