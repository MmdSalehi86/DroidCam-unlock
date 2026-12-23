package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbhk implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbhl f29351EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f29352hKqkFVOX;

    public zzbhk(zzbhl zzbhlVar, zzcfw zzcfwVar) {
        this.f29352hKqkFVOX = zzcfwVar;
        Objects.requireNonNull(zzbhlVar);
        this.f29351EcrQTnpuWeUz = zzbhlVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        synchronized (this.f29351EcrQTnpuWeUz.m31065jtfZsNJMlC()) {
            this.f29352hKqkFVOX.m32325ixm(new RuntimeException("Connection failed."));
        }
    }
}
