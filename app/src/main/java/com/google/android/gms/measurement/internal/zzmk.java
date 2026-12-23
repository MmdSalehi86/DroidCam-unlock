package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmk implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48595EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48596hKqkFVOX;

    public zzmk(zznk zznkVar, zzr zzrVar) {
        this.f48596hKqkFVOX = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48595EcrQTnpuWeUz = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48595EcrQTnpuWeUz;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Failed to send app backgrounded");
            return;
        }
        try {
            zzr zzrVar = this.f48596hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar);
            zzgaVarM45321OXoBRS.mo44857AaYbLdHg(zzrVar);
            zznkVar.m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48595EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send app backgrounded to the service", e);
        }
    }
}
