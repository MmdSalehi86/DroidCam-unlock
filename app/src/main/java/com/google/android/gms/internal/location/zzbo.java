package com.google.android.gms.internal.location;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzbo<E> extends zzbv<E> {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f46061EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f46062hKqkFVOX;

    public zzbo(int i, int i2) {
        zzbm.m42230EcrQTnpuWeUzy(i2, i, "index");
        this.f46062hKqkFVOX = i;
        this.f46061EcrQTnpuWeUz = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f46061EcrQTnpuWeUz < this.f46062hKqkFVOX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f46061EcrQTnpuWeUz > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f46061EcrQTnpuWeUz;
        this.f46061EcrQTnpuWeUz = i + 1;
        return mo42235EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f46061EcrQTnpuWeUz;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f46061EcrQTnpuWeUz - 1;
        this.f46061EcrQTnpuWeUz = i;
        return mo42235EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f46061EcrQTnpuWeUz - 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract Object mo42235EcrQTnpuWeUzy(int i);
}
