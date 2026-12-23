package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzax implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzay f47720EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzjf f47721hKqkFVOX;

    public zzax(zzay zzayVar, zzjf zzjfVar) {
        this.f47721hKqkFVOX = zzjfVar;
        Objects.requireNonNull(zzayVar);
        this.f47720EcrQTnpuWeUz = zzayVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjf zzjfVar = this.f47721hKqkFVOX;
        zzjfVar.mo45146ixm();
        if (zzae.m44659zyhKqkFVOX()) {
            zzjfVar.mo45126EcrQTnpuWeUzy().m45109ixm(this);
            return;
        }
        zzay zzayVar = this.f47720EcrQTnpuWeUz;
        boolean zM44791ixm = zzayVar.m44791ixm();
        zzayVar.m44794oBRSAaY(0L);
        if (zM44791ixm) {
            zzayVar.mo44792zyhKqkFVOX();
        }
    }
}
