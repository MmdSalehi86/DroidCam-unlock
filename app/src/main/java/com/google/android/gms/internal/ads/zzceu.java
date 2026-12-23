package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzceu implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f31447EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f31448hKqkFVOX;

    public zzceu(zzcev zzcevVar, Context context, zzcfw zzcfwVar) {
        this.f31448hKqkFVOX = context;
        this.f31447EcrQTnpuWeUz = zzcfwVar;
        Objects.requireNonNull(zzcevVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f31447EcrQTnpuWeUz.m32324EcrQTnpuWeUzy(AdvertisingIdClient.getAdvertisingIdInfo(this.f31448hKqkFVOX));
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e) {
            this.f31447EcrQTnpuWeUz.m32325ixm(e);
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Exception while getting advertising Id info", e);
        }
    }
}
