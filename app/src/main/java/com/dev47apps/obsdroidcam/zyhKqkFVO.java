package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᔅÈᴲÉすÚᅰzᕭûᅌyᣮÅᦱÃ㮗Äᜠï㱿Ý㘈h㺒ô㮖KᙕÏ㵷Âẽq㦊Í㽆k㧌F㟑V㮧çギOῶÕ, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class zyhKqkFVO implements Iterator, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f20880EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f20881hKqkFVOX;

    public zyhKqkFVO(Iterator it) {
        N.m18278jtfZsNJMlC(it, "iterator");
        this.f20881hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20881hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C1776ZsNJMlCixm next() {
        int i = this.f20880EcrQTnpuWeUz;
        this.f20880EcrQTnpuWeUz = i + 1;
        if (i < 0) {
            AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
        }
        return new C1776ZsNJMlCixm(i, this.f20881hKqkFVOX.next());
    }
}
