package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgva extends zzguy implements ListIterator {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgvb f41811RSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgva(zzgvb zzgvbVar) {
        super(zzgvbVar);
        Objects.requireNonNull(zzgvbVar);
        this.f41811RSAaY = zzgvbVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        zzgvb zzgvbVar = this.f41811RSAaY;
        boolean zIsEmpty = zzgvbVar.isEmpty();
        m37435EcrQTnpuWeUzy();
        ((ListIterator) this.f41805hKqkFVOX).add(obj);
        zzgvc zzgvcVar = zzgvbVar.f41812jtfZsNJMlC;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + 1);
        if (zIsEmpty) {
            zzgvbVar.m37437RSAaYb();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        m37435EcrQTnpuWeUzy();
        return ((ListIterator) this.f41805hKqkFVOX).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        m37435EcrQTnpuWeUzy();
        return ((ListIterator) this.f41805hKqkFVOX).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m37435EcrQTnpuWeUzy();
        return ((ListIterator) this.f41805hKqkFVOX).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        m37435EcrQTnpuWeUzy();
        return ((ListIterator) this.f41805hKqkFVOX).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m37435EcrQTnpuWeUzy();
        ((ListIterator) this.f41805hKqkFVOX).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgva(zzgvb zzgvbVar, int i) {
        super(zzgvbVar, ((List) zzgvbVar.f41808EcrQTnpuWeUz).listIterator(i));
        Objects.requireNonNull(zzgvbVar);
        this.f41811RSAaY = zzgvbVar;
    }
}
