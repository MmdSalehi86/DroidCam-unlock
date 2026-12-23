package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzmh implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zznk f48587VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzr f48588EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48589hKqkFVOX;

    public zzmh(zznk zznkVar, AtomicReference atomicReference, zzr zzrVar) {
        this.f48589hKqkFVOX = atomicReference;
        this.f48588EcrQTnpuWeUz = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48587VOXoBRSAa = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f48589hKqkFVOX;
        synchronized (atomicReference2) {
            try {
                try {
                    zznk zznkVar = this.f48587VOXoBRSAa;
                    zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
                    if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45047sNJMlCixm().m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
                        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                        if (zzgaVarM45321OXoBRS != null) {
                            zzr zzrVar = this.f48588EcrQTnpuWeUz;
                            Preconditions.m28484qkFVOXoB(zzrVar);
                            atomicReference2.set(zzgaVarM45321OXoBRS.mo44849x8c2bc7ca(zzrVar));
                            String str = (String) atomicReference2.get();
                            if (str != null) {
                                zznkVar.f48345zyhKqkFVOX.m45136RSAaY().m45236zyhKqkFVO(str);
                                zzibVar.m45154AaYbLdHgwGPDjtfZ().f48165puWeUzyhK.m45041EcrQTnpuWeUzy(str);
                            }
                            zznkVar.m45327XoBRSAaYbLdHgw();
                            atomicReference = this.f48589hKqkFVOX;
                            atomicReference.notify();
                            return;
                        }
                        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to get app instance id");
                    } else {
                        zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Analytics storage consent denied; will not get app instance id");
                        zznkVar.f48345zyhKqkFVOX.m45136RSAaY().m45236zyhKqkFVO(null);
                        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48165puWeUzyhK.m45041EcrQTnpuWeUzy(null);
                        atomicReference2.set(null);
                    }
                    atomicReference2.notify();
                } catch (RemoteException e) {
                    this.f48587VOXoBRSAa.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get app instance id", e);
                    atomicReference = this.f48589hKqkFVOX;
                }
            } catch (Throwable th) {
                this.f48589hKqkFVOX.notify();
                throw th;
            }
        }
    }
}
