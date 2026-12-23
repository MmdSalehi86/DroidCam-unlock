package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzmu implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48622VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48623RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48624EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zznk f48625LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48626hKqkFVOX;

    public zzmu(zznk zznkVar, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar) {
        this.f48626hKqkFVOX = atomicReference;
        this.f48624EcrQTnpuWeUz = str2;
        this.f48622VOXoBRSAa = str3;
        this.f48623RSAaY = zzrVar;
        Objects.requireNonNull(zznkVar);
        this.f48625LdHgwGPDjtfZsNJM = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f48626hKqkFVOX;
        synchronized (atomicReference2) {
            try {
                try {
                    zznk zznkVar = this.f48625LdHgwGPDjtfZsNJM;
                    zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                    if (zzgaVarM45321OXoBRS == null) {
                        zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(legacy) Failed to get conditional properties; not connected to service", null, this.f48624EcrQTnpuWeUz, this.f48622VOXoBRSAa);
                        atomicReference2.set(Collections.EMPTY_LIST);
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        zzr zzrVar = this.f48623RSAaY;
                        Preconditions.m28484qkFVOXoB(zzrVar);
                        atomicReference2.set(zzgaVarM45321OXoBRS.mo44861hKqkFVOX(this.f48624EcrQTnpuWeUz, this.f48622VOXoBRSAa, zzrVar));
                    } else {
                        atomicReference2.set(zzgaVarM45321OXoBRS.mo44842YbLdHgwGPDjt(null, this.f48624EcrQTnpuWeUz, this.f48622VOXoBRSAa));
                    }
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    atomicReference = this.f48626hKqkFVOX;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    this.f48625LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(legacy) Failed to get conditional properties; remote exception", null, this.f48624EcrQTnpuWeUz, e);
                    this.f48626hKqkFVOX.set(Collections.EMPTY_LIST);
                    atomicReference = this.f48626hKqkFVOX;
                }
            } catch (Throwable th) {
                this.f48626hKqkFVOX.notify();
                throw th;
            }
        }
    }
}
