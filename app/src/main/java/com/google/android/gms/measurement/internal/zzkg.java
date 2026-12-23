package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzkg implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48421EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ long f48422hKqkFVOX;

    public zzkg(zzli zzliVar, long j) {
        this.f48422hKqkFVOX = j;
        Objects.requireNonNull(zzliVar);
        this.f48421EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48421EcrQTnpuWeUz;
        zzliVar.mo44836puWeUzyhK();
        zzliVar.m44865fZsNJMl();
        zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Resetting analytics data (FE)");
        zzib zzibVar2 = zzliVar.f48345zyhKqkFVOX;
        zzob zzobVarM45147EcrQTnpuWeUz = zzibVar2.m45147EcrQTnpuWeUz();
        zzobVarM45147EcrQTnpuWeUz.mo44836puWeUzyhK();
        zzobVarM45147EcrQTnpuWeUz.f48717jtfZsNJMlC.m45380ixm();
        zzibVar2.m45142OXoBRSAa().m44875EcrQTnpuWeU();
        boolean z = !zzliVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY();
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48169jtfZsNJMlC.m45035EcrQTnpuWeUzy(this.f48422hKqkFVOX);
        zzib zzibVar3 = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX;
        if (!TextUtils.isEmpty(zzibVar3.m45154AaYbLdHgwGPDjtfZ().f48158sNJMlCixm.m45042zyhKqkFVOX())) {
            zzhgVarM45154AaYbLdHgwGPDjtfZ.f48158sNJMlCixm.m45041EcrQTnpuWeUzy(null);
        }
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48173zyhKqkFVOX.m45035EcrQTnpuWeUzy(0L);
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48172OXoBRSAaYbL.m45035EcrQTnpuWeUzy(0L);
        if (!zzibVar3.m45141sNJMlCixm().m44683OXoBRSAa()) {
            zzhgVarM45154AaYbLdHgwGPDjtfZ.m45056hKqkFVOX(z);
        }
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48168AaYbLdHgwGPDjtfZ.m45041EcrQTnpuWeUzy(null);
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48175hKqkFVOX.m45035EcrQTnpuWeUzy(0L);
        zzhgVarM45154AaYbLdHgwGPDjtfZ.f48164EcrQTnpuWeUz.m45033EcrQTnpuWeUzy(null);
        zzibVar2.m45137XoBRSAaYbLdHgw().m45319EcrQTnpuWeU();
        zzibVar2.m45147EcrQTnpuWeUz().f48719oBRSAaY.m45384zyhKqkFVOX();
        zzliVar.f48491DjtfZsNJMl = z;
        zzibVar2.m45137XoBRSAaYbLdHgw().m45354zyhKqkFVOX(new AtomicReference());
    }
}
