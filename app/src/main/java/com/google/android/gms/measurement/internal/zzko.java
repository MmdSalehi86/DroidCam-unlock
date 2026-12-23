package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzko implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48441EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48442hKqkFVOX;

    public zzko(zzli zzliVar, AtomicReference atomicReference) {
        this.f48442hKqkFVOX = atomicReference;
        Objects.requireNonNull(zzliVar);
        this.f48441EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f48442hKqkFVOX;
        synchronized (atomicReference) {
            try {
                try {
                    zzli zzliVar = this.f48441EcrQTnpuWeUz;
                    atomicReference.set(Long.valueOf(zzliVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44695jtfZsNJMlC(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX(), zzfx.f47974MlCixm)));
                    this.f48442hKqkFVOX.notify();
                } catch (Throwable th) {
                    this.f48442hKqkFVOX.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
