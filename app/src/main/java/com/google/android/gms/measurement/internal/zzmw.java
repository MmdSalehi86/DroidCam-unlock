package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzmw implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48632VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48633RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48634EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ boolean f48635LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zznk f48636jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48637hKqkFVOX;

    public zzmw(zznk zznkVar, AtomicReference atomicReference, String str, String str2, String str3, zzr zzrVar, boolean z) {
        this.f48637hKqkFVOX = atomicReference;
        this.f48634EcrQTnpuWeUz = str2;
        this.f48632VOXoBRSAa = str3;
        this.f48633RSAaY = zzrVar;
        this.f48635LdHgwGPDjtfZsNJM = z;
        Objects.requireNonNull(zznkVar);
        this.f48636jtfZsNJMlC = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f48637hKqkFVOX;
        synchronized (atomicReference2) {
            try {
                try {
                    zznk zznkVar = this.f48636jtfZsNJMlC;
                    zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                    if (zzgaVarM45321OXoBRS == null) {
                        zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(legacy) Failed to get user properties; not connected to service", null, this.f48634EcrQTnpuWeUz, this.f48632VOXoBRSAa);
                        atomicReference2.set(Collections.EMPTY_LIST);
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        zzr zzrVar = this.f48633RSAaY;
                        Preconditions.m28484qkFVOXoB(zzrVar);
                        atomicReference2.set(zzgaVarM45321OXoBRS.mo44841vIEcrQTnpu(this.f48634EcrQTnpuWeUz, this.f48632VOXoBRSAa, this.f48635LdHgwGPDjtfZsNJM, zzrVar));
                    } else {
                        atomicReference2.set(zzgaVarM45321OXoBRS.mo44852xb182ba07(null, this.f48634EcrQTnpuWeUz, this.f48632VOXoBRSAa, this.f48635LdHgwGPDjtfZsNJM));
                    }
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    atomicReference = this.f48637hKqkFVOX;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    this.f48636jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(legacy) Failed to get user properties; remote exception", null, this.f48634EcrQTnpuWeUz, e);
                    this.f48637hKqkFVOX.set(Collections.EMPTY_LIST);
                    atomicReference = this.f48637hKqkFVOX;
                }
            } catch (Throwable th) {
                this.f48637hKqkFVOX.notify();
                throw th;
            }
        }
    }
}
