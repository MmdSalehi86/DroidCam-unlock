package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzme extends zzgf {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48579EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48580hKqkFVOX;

    public zzme(zznk zznkVar, AtomicReference atomicReference) {
        this.f48580hKqkFVOX = atomicReference;
        Objects.requireNonNull(zznkVar);
        this.f48579EcrQTnpuWeUz = zznkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgg
    /* JADX INFO: renamed from: ᓋNⵌJぽÀᯜðⱢMᆽéᦪúዘlቋþ㰮ùₜòᐋÿốC㤈µ */
    public final void mo44874NJMlC(zzop zzopVar) {
        AtomicReference atomicReference = this.f48580hKqkFVOX;
        synchronized (atomicReference) {
            this.f48579EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Got upload batches from service. count", Integer.valueOf(zzopVar.f48745hKqkFVOX.size()));
            atomicReference.set(zzopVar);
            atomicReference.notifyAll();
        }
    }
}
