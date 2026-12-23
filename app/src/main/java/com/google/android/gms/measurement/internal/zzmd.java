package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzmd extends zzgc {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48578hKqkFVOX;

    public zzmd(zznk zznkVar, AtomicReference atomicReference) {
        this.f48578hKqkFVOX = atomicReference;
        Objects.requireNonNull(zznkVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzgd
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final void mo44873RSAaYbLdHgwGPDjt(List list) {
        AtomicReference atomicReference = this.f48578hKqkFVOX;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
