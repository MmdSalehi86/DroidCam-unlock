package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zznd implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzne f48649EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ ConnectionResult f48650hKqkFVOX;

    public zznd(zzne zzneVar, ConnectionResult connectionResult) {
        this.f48650hKqkFVOX = connectionResult;
        Objects.requireNonNull(zzneVar);
        this.f48649EcrQTnpuWeUz = zzneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48649EcrQTnpuWeUz.f48651VOXoBRSAa;
        zznkVar.m45318xb13f1487(null);
        if (this.f48650hKqkFVOX.m27821AaYbLdH() != 7777) {
            zznkVar.m45337OXoBRSAa();
            return;
        }
        if (zznkVar.m45355VOXoBRSAaYb() == null) {
            zznkVar.m45340sNJMlCixm(Executors.newScheduledThreadPool(1));
        }
        zznkVar.m45355VOXoBRSAaYb().schedule(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                final zznk zznkVar2 = this.f48647hKqkFVOX.f48649EcrQTnpuWeUz.f48651VOXoBRSAa;
                zznkVar2.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznc
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zznkVar2.m45334sNJMlCixm();
                    }
                });
            }
        }, ((Long) zzfx.f47893vIEcrQTnpuWeU.m44837EcrQTnpuWeUzy(null)).longValue(), TimeUnit.MILLISECONDS);
    }
}
