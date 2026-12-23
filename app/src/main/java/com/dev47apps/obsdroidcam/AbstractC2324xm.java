package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2324xm implements Iterator, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f23075EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f23076hKqkFVOX;

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.f23076hKqkFVOX;
        if (i == 0) {
            return m25533jtfZsNJMlC();
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.f23076hKqkFVOX;
        if (i == 1) {
            this.f23076hKqkFVOX = 0;
            return this.f23075EcrQTnpuWeUz;
        }
        if (i == 2 || !m25533jtfZsNJMlC()) {
            throw new NoSuchElementException();
        }
        this.f23076hKqkFVOX = 0;
        return this.f23075EcrQTnpuWeUz;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract void mo22956EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m25531RSAaYb(Object obj) {
        this.f23075EcrQTnpuWeUz = obj;
        this.f23076hKqkFVOX = 1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m25532ixm() {
        this.f23076hKqkFVOX = 2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m25533jtfZsNJMlC() {
        this.f23076hKqkFVOX = 3;
        mo22956EcrQTnpuWeUzy();
        return this.f23076hKqkFVOX == 1;
    }
}
