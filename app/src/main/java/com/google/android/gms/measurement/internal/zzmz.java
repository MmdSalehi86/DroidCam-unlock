package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmz implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzne f48642EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzga f48643hKqkFVOX;

    public zzmz(zzne zzneVar, zzga zzgaVar) {
        this.f48643hKqkFVOX = zzgaVar;
        Objects.requireNonNull(zzneVar);
        this.f48642EcrQTnpuWeUz = zzneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzne zzneVar = this.f48642EcrQTnpuWeUz;
        synchronized (zzneVar) {
            try {
                zzneVar.m45308RSAaYb(false);
                zznk zznkVar = zzneVar.f48651VOXoBRSAa;
                if (!zznkVar.m45358Cixm()) {
                    zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Connected to remote service");
                    zznkVar.m45343EcrQTnpuWeUz(this.f48643hKqkFVOX);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zznk zznkVar2 = this.f48642EcrQTnpuWeUz.f48651VOXoBRSAa;
        if (zznkVar2.m45355VOXoBRSAaYb() != null) {
            zznkVar2.m45355VOXoBRSAaYb().shutdownNow();
            zznkVar2.m45340sNJMlCixm(null);
        }
    }
}
