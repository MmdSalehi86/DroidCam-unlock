package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcxd implements zzbeq {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AtomicReference f35090VOXoBRSAa = new AtomicReference();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Executor f35091EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcku f35092hKqkFVOX;

    public zzcxd(zzcku zzckuVar, Executor executor) {
        this.f35092hKqkFVOX = zzckuVar;
        this.f35091EcrQTnpuWeUz = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final synchronized void mo30929fZsNJMl(zzbep zzbepVar) {
        final zzcku zzckuVar = this.f35092hKqkFVOX;
        if (zzckuVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30268AaYbLd)).booleanValue()) {
                if (zzbepVar.f29171fZsNJMl) {
                    AtomicReference atomicReference = this.f35090VOXoBRSAa;
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.f35091EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcxc
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzckuVar.onResume();
                            }
                        });
                    }
                } else {
                    AtomicReference atomicReference2 = this.f35090VOXoBRSAa;
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference2.getAndSet(bool2))) {
                        this.f35091EcrQTnpuWeUz.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcxb
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzckuVar.onPause();
                            }
                        });
                    }
                }
            }
        }
    }
}
