package com.dev47apps.obsdroidcam;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DjtfZsNJMl extends Qo {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f21714EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f21715hKqkFVOX;

    public DjtfZsNJMl(int i, int i2) {
        AbstractC0342Vc.m19209DjtfZs(i2, i);
        this.f21715hKqkFVOX = i;
        this.f21714EcrQTnpuWeUz = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21714EcrQTnpuWeUz < this.f21715hKqkFVOX;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21714EcrQTnpuWeUz > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f21714EcrQTnpuWeUz;
        this.f21714EcrQTnpuWeUz = i + 1;
        return mo22178EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21714EcrQTnpuWeUz;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f21714EcrQTnpuWeUz - 1;
        this.f21714EcrQTnpuWeUz = i;
        return mo22178EcrQTnpuWeUzy(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21714EcrQTnpuWeUz - 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo22178EcrQTnpuWeUzy(int i);
}
