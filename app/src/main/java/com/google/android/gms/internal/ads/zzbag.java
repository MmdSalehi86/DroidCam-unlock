package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbag implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbah f28906hKqkFVOX;

    public zzbag(zzbah zzbahVar) {
        Objects.requireNonNull(zzbahVar);
        this.f28906hKqkFVOX = zzbahVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbah zzbahVar = this.f28906hKqkFVOX;
        synchronized (zzbahVar.m30656EcrQTnpuWeU()) {
            if (zzbahVar.m30663zyhKqkFVOX()) {
                return;
            }
            zzbahVar.m30662OXoBRSAaYbL(true);
            try {
                zzbahVar.m30661zyhKq();
            } catch (Exception e) {
                this.f28906hKqkFVOX.m30657RSAaYbLdHgwGP().mo36490ixm(2023, -1L, e);
            }
            zzbah zzbahVar2 = this.f28906hKqkFVOX;
            synchronized (zzbahVar2.m30656EcrQTnpuWeU()) {
                zzbahVar2.m30662OXoBRSAaYbL(false);
            }
        }
    }
}
