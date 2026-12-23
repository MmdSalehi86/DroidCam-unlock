package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zabt implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zabu f25485EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ ConnectionResult f25486hKqkFVOX;

    public zabt(zabu zabuVar, ConnectionResult connectionResult) {
        this.f25485EcrQTnpuWeUz = zabuVar;
        this.f25486hKqkFVOX = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabu zabuVar = this.f25485EcrQTnpuWeUz;
        zabq zabqVar = (zabq) zabuVar.f25491jtfZsNJMlC.f25285EcrQTnpuWeU.get(zabuVar.f25487EcrQTnpuWeUzy);
        if (zabqVar == null) {
            return;
        }
        if (!this.f25486hKqkFVOX.m27824sNJMlC()) {
            zabqVar.m28229lCixm(this.f25486hKqkFVOX, null);
            return;
        }
        this.f25485EcrQTnpuWeUz.f25492oBRSAaY = true;
        if (this.f25485EcrQTnpuWeUz.f25490zyhKqkFVOX.mo27898ixm()) {
            this.f25485EcrQTnpuWeUz.m28266lCixm();
            return;
        }
        try {
            zabu zabuVar2 = this.f25485EcrQTnpuWeUz;
            zabuVar2.f25490zyhKqkFVOX.mo27893RSAaYb(null, zabuVar2.f25490zyhKqkFVOX.mo27899ixm());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.f25485EcrQTnpuWeUz.f25490zyhKqkFVOX.mo27907oBRSAaY("Failed to get service from broker.");
            zabqVar.m28229lCixm(new ConnectionResult(10), null);
        }
    }
}
