package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class zzfvd implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzfve f40080hKqkFVOX;

    public zzfvd(zzfve zzfveVar) {
        Objects.requireNonNull(zzfveVar);
        this.f40080hKqkFVOX = zzfveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfve zzfveVar = this.f40080hKqkFVOX;
        AtomicBoolean atomicBooleanM36345jtfZsNJMlC = zzfveVar.m36345jtfZsNJMlC();
        float fM36342ixm = zzfveVar.m36342ixm();
        atomicBooleanM36345jtfZsNJMlC.set(false);
        if (((Float) zzfveVar.m36347oBRSAaY().getAndSet(Float.valueOf(fM36342ixm))).floatValue() != fM36342ixm) {
            zzfveVar.m36341RSAaYb().post(new zzfvc(this, fM36342ixm));
        }
    }
}
