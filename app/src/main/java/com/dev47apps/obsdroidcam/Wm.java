package com.dev47apps.obsdroidcam;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Wm extends Vm implements ListIterator {
    public Wm(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m19289ixm().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m19289ixm().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo18760EcrQTnpuWeUzy(m19289ixm().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m19289ixm().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ListIterator m19289ixm() {
        return (ListIterator) this.f18056hKqkFVOX;
    }
}
