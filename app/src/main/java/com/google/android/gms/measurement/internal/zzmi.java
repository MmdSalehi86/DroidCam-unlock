package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmi implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zznk f48590VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48591EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48592hKqkFVOX;

    public zzmi(zznk zznkVar, zzr zzrVar, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48592hKqkFVOX = zzrVar;
        this.f48591EcrQTnpuWeUz = zzcuVar;
        Objects.requireNonNull(zznkVar);
        this.f48590VOXoBRSAa = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.zzcu zzcuVar;
        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM;
        String strMo44849x8c2bc7ca = null;
        try {
            try {
                zznk zznkVar = this.f48590VOXoBRSAa;
                zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
                if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45047sNJMlCixm().m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
                    zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                    if (zzgaVarM45321OXoBRS != null) {
                        zzr zzrVar = this.f48592hKqkFVOX;
                        Preconditions.m28484qkFVOXoB(zzrVar);
                        strMo44849x8c2bc7ca = zzgaVarM45321OXoBRS.mo44849x8c2bc7ca(zzrVar);
                        if (strMo44849x8c2bc7ca != null) {
                            zznkVar.f48345zyhKqkFVOX.m45136RSAaY().m45236zyhKqkFVO(strMo44849x8c2bc7ca);
                            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48165puWeUzyhK.m45041EcrQTnpuWeUzy(strMo44849x8c2bc7ca);
                        }
                        zznkVar.m45327XoBRSAaYbLdHgw();
                        zznk zznkVar2 = this.f48590VOXoBRSAa;
                        zzcuVar = this.f48591EcrQTnpuWeUz;
                        zzpoVarM45152LdHgwGPDjtfZsNJM = zznkVar2.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM();
                        zzpoVarM45152LdHgwGPDjtfZsNJM.m45601vIEcrQTnpuWeU(zzcuVar, strMo44849x8c2bc7ca);
                    }
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to get app instance id");
                } else {
                    zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Analytics storage consent denied; will not get app instance id");
                    zznkVar.f48345zyhKqkFVOX.m45136RSAaY().m45236zyhKqkFVO(null);
                    zzibVar.m45154AaYbLdHgwGPDjtfZ().f48165puWeUzyhK.m45041EcrQTnpuWeUzy(null);
                }
                zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar.m45152LdHgwGPDjtfZsNJM();
                zzcuVar = this.f48591EcrQTnpuWeUz;
            } catch (RemoteException e) {
                this.f48590VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get app instance id", e);
            }
            zzpoVarM45152LdHgwGPDjtfZsNJM.m45601vIEcrQTnpuWeU(zzcuVar, strMo44849x8c2bc7ca);
        } catch (Throwable th) {
            zznk zznkVar3 = this.f48590VOXoBRSAa;
            zznkVar3.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45601vIEcrQTnpuWeU(this.f48591EcrQTnpuWeUz, null);
            throw th;
        }
    }
}
