package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmj implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zznk f48593EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48594hKqkFVOX;

    public zzmj(zznk zznkVar, zzr zzrVar, boolean z) {
        this.f48594hKqkFVOX = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48593EcrQTnpuWeUz = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48593EcrQTnpuWeUz;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Discarding data. Failed to send app launch");
            return;
        }
        try {
            zzr zzrVar = this.f48594hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar);
            zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
            zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
            zzfw zzfwVar = zzfx.f47900lCixm;
            if (zzalVarM45141sNJMlCixm.m44673EcrQTnpuWeU(null, zzfwVar)) {
                zznkVar.m45317(zzgaVarM45321OXoBRS, null, zzrVar);
            }
            zzgaVarM45321OXoBRS.mo44860x9615f975(zzrVar);
            zznkVar.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44894xm();
            zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfwVar);
            zznkVar.m45317(zzgaVarM45321OXoBRS, null, zzrVar);
            zznkVar.m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48593EcrQTnpuWeUz.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send app launch to the service", e);
        }
    }
}
