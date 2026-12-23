package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzbm extends zzch {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f46957EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f46958hKqkFVOX;

    public zzbm(int i, int i2) {
        zzbf.m43940EcrQTnpuWeUzy(i2, i, "index");
        this.f46958hKqkFVOX = i;
        this.f46957EcrQTnpuWeUz = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f46957EcrQTnpuWeUz < this.f46958hKqkFVOX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f46957EcrQTnpuWeUz > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f46957EcrQTnpuWeUz;
        this.f46957EcrQTnpuWeUz = i + 1;
        return mo43959EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f46957EcrQTnpuWeUz;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f46957EcrQTnpuWeUz - 1;
        this.f46957EcrQTnpuWeUz = i;
        return mo43959EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f46957EcrQTnpuWeUz - 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract Object mo43959EcrQTnpuWeUzy(int i);
}
