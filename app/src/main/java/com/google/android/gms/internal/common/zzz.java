package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzz extends zzal {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f45417EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f45418hKqkFVOX;

    public zzz(int i, int i2) {
        zzr.m41481ixm(i2, i, "index");
        this.f45418hKqkFVOX = i;
        this.f45417EcrQTnpuWeUz = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f45417EcrQTnpuWeUz < this.f45418hKqkFVOX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f45417EcrQTnpuWeUz > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f45417EcrQTnpuWeUz;
        this.f45417EcrQTnpuWeUz = i + 1;
        return mo41448EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f45417EcrQTnpuWeUz;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f45417EcrQTnpuWeUz - 1;
        this.f45417EcrQTnpuWeUz = i;
        return mo41448EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f45417EcrQTnpuWeUz - 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo41448EcrQTnpuWeUzy(int i);
}
