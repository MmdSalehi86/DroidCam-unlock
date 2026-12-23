package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzdq extends zzec {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f45646EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f45647hKqkFVOX;

    public zzdq(int i, int i2) {
        zzdj.m41603EcrQTnpuWeUzy(i2, i, "index");
        this.f45647hKqkFVOX = i;
        this.f45646EcrQTnpuWeUz = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f45646EcrQTnpuWeUz < this.f45647hKqkFVOX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f45646EcrQTnpuWeUz > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f45646EcrQTnpuWeUz;
        this.f45646EcrQTnpuWeUz = i + 1;
        return mo41614EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f45646EcrQTnpuWeUz;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f45646EcrQTnpuWeUz - 1;
        this.f45646EcrQTnpuWeUz = i;
        return mo41614EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f45646EcrQTnpuWeUz - 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract Object mo41614EcrQTnpuWeUzy(int i);
}
