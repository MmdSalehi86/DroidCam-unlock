package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmq implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48610EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48611hKqkFVOX;

    public zzmq(zznk zznkVar, zzr zzrVar) {
        this.f48611hKqkFVOX = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48610EcrQTnpuWeUz = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48610EcrQTnpuWeUz;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to send measurementEnabled to service");
            return;
        }
        try {
            zzr zzrVar = this.f48611hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar);
            zzgaVarM45321OXoBRS.mo44859bLdHgwGPDjtf(zzrVar);
            zznkVar.m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48610EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send measurementEnabled to the service", e);
        }
    }
}
