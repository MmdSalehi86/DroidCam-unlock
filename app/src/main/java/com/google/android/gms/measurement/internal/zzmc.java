package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzmc implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ boolean f48574VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zznk f48575RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzr f48576EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48577hKqkFVOX;

    public zzmc(zznk zznkVar, AtomicReference atomicReference, zzr zzrVar, boolean z) {
        this.f48577hKqkFVOX = atomicReference;
        this.f48576EcrQTnpuWeUz = zzrVar;
        this.f48574VOXoBRSAa = z;
        Objects.requireNonNull(zznkVar);
        this.f48575RSAaY = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f48577hKqkFVOX;
        synchronized (atomicReference2) {
            try {
                try {
                    zznk zznkVar = this.f48575RSAaY;
                    zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                    if (zzgaVarM45321OXoBRS == null) {
                        zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to get all user properties; not connected to service");
                        atomicReference2.notify();
                        return;
                    }
                    zzr zzrVar = this.f48576EcrQTnpuWeUz;
                    Preconditions.m28484qkFVOXoB(zzrVar);
                    atomicReference2.set(zzgaVarM45321OXoBRS.mo44856AaYbLdHgwGPDjtfZs(zzrVar, this.f48574VOXoBRSAa));
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    atomicReference = this.f48577hKqkFVOX;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    this.f48575RSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get all user properties; remote exception", e);
                    atomicReference = this.f48577hKqkFVOX;
                }
            } catch (Throwable th) {
                this.f48577hKqkFVOX.notify();
                throw th;
            }
        }
    }
}
