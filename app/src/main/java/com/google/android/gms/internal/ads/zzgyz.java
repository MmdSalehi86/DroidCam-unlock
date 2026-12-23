package com.google.android.gms.internal.ads;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgyz extends zzgyy implements ListIterator {
    public zzgyz(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f41949hKqkFVOX).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f41949hKqkFVOX).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo37613EcrQTnpuWeUzy(((ListIterator) this.f41949hKqkFVOX).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f41949hKqkFVOX).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
