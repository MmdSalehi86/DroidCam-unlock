package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Object f25634VOXoBRSAa;

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Cannot advance the iterator beyond " + this.f25610EcrQTnpuWeUz);
        }
        int i = this.f25610EcrQTnpuWeUz + 1;
        this.f25610EcrQTnpuWeUz = i;
        if (i == 0) {
            Object objM28484qkFVOXoB = Preconditions.m28484qkFVOXoB(this.f25611hKqkFVOX.get(0));
            this.f25634VOXoBRSAa = objM28484qkFVOXoB;
            if (!(objM28484qkFVOXoB instanceof DataBufferRef)) {
                throw new IllegalStateException("DataBuffer reference of type " + String.valueOf(objM28484qkFVOXoB.getClass()) + " is not movable");
            }
        } else {
            ((DataBufferRef) Preconditions.m28484qkFVOXoB(this.f25634VOXoBRSAa)).m28335zyhKqkFVOX(this.f25610EcrQTnpuWeUz);
        }
        return this.f25634VOXoBRSAa;
    }
}
