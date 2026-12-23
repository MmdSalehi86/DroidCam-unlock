package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzkq implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48445EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48446hKqkFVOX;

    public zzkq(zzli zzliVar, AtomicReference atomicReference) {
        this.f48446hKqkFVOX = atomicReference;
        Objects.requireNonNull(zzliVar);
        this.f48445EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f48446hKqkFVOX;
        synchronized (atomicReference) {
            try {
                try {
                    zzli zzliVar = this.f48445EcrQTnpuWeUz;
                    atomicReference.set(Double.valueOf(zzliVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44680ZsNJMlCixm(zzliVar.f48345zyhKqkFVOX.m45142OXoBRSAa().m44884zyhKqkFVOX(), zzfx.f47967zyhK)));
                    this.f48446hKqkFVOX.notify();
                } catch (Throwable th) {
                    this.f48446hKqkFVOX.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
