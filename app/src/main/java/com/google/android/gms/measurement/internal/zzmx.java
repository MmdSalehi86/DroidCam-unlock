package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmx implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzne f48638EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzga f48639hKqkFVOX;

    public zzmx(zzne zzneVar, zzga zzgaVar) {
        this.f48639hKqkFVOX = zzgaVar;
        Objects.requireNonNull(zzneVar);
        this.f48638EcrQTnpuWeUz = zzneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzne zzneVar = this.f48638EcrQTnpuWeUz;
        synchronized (zzneVar) {
            try {
                zzneVar.m45308RSAaYb(false);
                zznk zznkVar = zzneVar.f48651VOXoBRSAa;
                if (!zznkVar.m45358Cixm()) {
                    zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Connected to service");
                    zznkVar.m45343EcrQTnpuWeUz(this.f48639hKqkFVOX);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
