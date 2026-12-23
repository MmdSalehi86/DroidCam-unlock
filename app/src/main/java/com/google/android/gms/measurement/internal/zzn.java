package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzn implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ AppMeasurementDynamiteService f48644EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48645hKqkFVOX;

    public zzn(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48645hKqkFVOX = zzcuVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f48644EcrQTnpuWeUz = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f48644EcrQTnpuWeUz;
        appMeasurementDynamiteService.f47637hKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45622SAaYbLdH(this.f48645hKqkFVOX, appMeasurementDynamiteService.f47637hKqkFVOX.m45129RSAaYb());
    }
}
