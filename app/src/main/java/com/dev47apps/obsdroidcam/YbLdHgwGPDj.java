package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᤚãᗬæሪYፓÐ㔑b㞈ÓችLタdᡥH㨲ìリg㻠wᓤáႥG㬜PᘸDኳj㻯Ç, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class YbLdHgwGPDj implements Iterator, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f21403EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object[] f21404hKqkFVOX;

    public YbLdHgwGPDj(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        this.f21404hKqkFVOX = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21403EcrQTnpuWeUz < this.f21404hKqkFVOX.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f21404hKqkFVOX;
            int i = this.f21403EcrQTnpuWeUz;
            this.f21403EcrQTnpuWeUz = i + 1;
            return objArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f21403EcrQTnpuWeUz--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
