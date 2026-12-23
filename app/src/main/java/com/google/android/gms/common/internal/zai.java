package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;

/* JADX INFO: loaded from: classes2.dex */
final class zai implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ OnConnectionFailedListener f25807hKqkFVOX;

    public zai(OnConnectionFailedListener onConnectionFailedListener) {
        this.f25807hKqkFVOX = onConnectionFailedListener;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        this.f25807hKqkFVOX.mo20407Cixm(connectionResult);
    }
}
