package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzio implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48296EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48297hKqkFVOX;

    public zzio(zzjc zzjcVar, zzr zzrVar) {
        this.f48297hKqkFVOX = zzrVar;
        Objects.requireNonNull(zzjcVar);
        this.f48296EcrQTnpuWeUz = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjc zzjcVar = this.f48296EcrQTnpuWeUz;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzpf zzpfVarM45170zyhKqkFV = zzjcVar.m45170zyhKqkFV();
        zzpfVarM45170zyhKqkFV.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        zzpfVarM45170zyhKqkFV.m45504EcrQTnpuWeUzy();
        zzr zzrVar = this.f48297hKqkFVOX;
        Preconditions.m28491qkFVOXoBRSAaY(zzrVar.f48888hKqkFVOX);
        zzpfVarM45170zyhKqkFV.m45463kFVOXoB(zzrVar);
        zzpfVarM45170zyhKqkFV.m45480TnpuWeUzyhK(zzrVar);
    }
}
