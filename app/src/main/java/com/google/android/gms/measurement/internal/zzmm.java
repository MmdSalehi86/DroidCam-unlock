package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmm implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48598EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzlt f48599hKqkFVOX;

    public zzmm(zznk zznkVar, zzlt zzltVar) {
        this.f48599hKqkFVOX = zzltVar;
        Objects.requireNonNull(zznkVar);
        this.f48598EcrQTnpuWeUz = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48598EcrQTnpuWeUz;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to send current screen to service");
            return;
        }
        try {
            zzlt zzltVar = this.f48599hKqkFVOX;
            if (zzltVar == null) {
                zzgaVarM45321OXoBRS.mo44843oBRSAaYb(0L, null, null, zznkVar.f48345zyhKqkFVOX.mo45158oBRSAaY().getPackageName());
            } else {
                zzgaVarM45321OXoBRS.mo44843oBRSAaYb(zzltVar.f48533ixm, zzltVar.f48534zyhKqkFVOX, zzltVar.f48531EcrQTnpuWeUzy, zznkVar.f48345zyhKqkFVOX.mo45158oBRSAaY().getPackageName());
            }
            zznkVar.m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48598EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send current screen to the service", e);
        }
    }
}
