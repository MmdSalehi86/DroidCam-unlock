package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbrn implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f30819hKqkFVOX;

    public zzbrn(zzbro zzbroVar, zzcfw zzcfwVar) {
        this.f30819hKqkFVOX = zzcfwVar;
        Objects.requireNonNull(zzbroVar);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        this.f30819hKqkFVOX.m32325ixm(new RuntimeException("Connection failed."));
    }
}
