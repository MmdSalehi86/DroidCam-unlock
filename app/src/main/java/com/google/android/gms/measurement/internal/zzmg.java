package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmg implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48585EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48586hKqkFVOX;

    public zzmg(zznk zznkVar, zzr zzrVar) {
        this.f48586hKqkFVOX = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48585EcrQTnpuWeUz = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48585EcrQTnpuWeUz;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            zzr zzrVar = this.f48586hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar);
            zzgaVarM45321OXoBRS.mo44862Cixm(zzrVar);
        } catch (RemoteException e) {
            this.f48585EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to reset data on the service: remote exception", e);
        }
        this.f48585EcrQTnpuWeUz.m45327XoBRSAaYbLdHgw();
    }
}
