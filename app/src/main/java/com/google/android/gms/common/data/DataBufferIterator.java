package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class DataBufferIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f25610EcrQTnpuWeUz = -1;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final DataBuffer f25611hKqkFVOX;

    public DataBufferIterator(DataBuffer dataBuffer) {
        this.f25611hKqkFVOX = (DataBuffer) Preconditions.m28484qkFVOXoB(dataBuffer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25610EcrQTnpuWeUz < this.f25611hKqkFVOX.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            DataBuffer dataBuffer = this.f25611hKqkFVOX;
            int i = this.f25610EcrQTnpuWeUz + 1;
            this.f25610EcrQTnpuWeUz = i;
            return dataBuffer.get(i);
        }
        throw new NoSuchElementException("Cannot advance the iterator beyond " + this.f25610EcrQTnpuWeUz);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
