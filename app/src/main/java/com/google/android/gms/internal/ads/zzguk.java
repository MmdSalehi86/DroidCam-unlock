package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzguk extends zzgza {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f41782EcrQTnpuWeUz = 2;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object f41783hKqkFVOX;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzgtj.m37382lCixm(this.f41782EcrQTnpuWeUz != 4);
        int i = this.f41782EcrQTnpuWeUz;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            return true;
        }
        if (i2 != 2) {
            this.f41782EcrQTnpuWeUz = 4;
            this.f41783hKqkFVOX = mo37420EcrQTnpuWeUzy();
            if (this.f41782EcrQTnpuWeUz != 3) {
                this.f41782EcrQTnpuWeUz = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f41782EcrQTnpuWeUz = 2;
        Object obj = this.f41783hKqkFVOX;
        this.f41783hKqkFVOX = null;
        return obj;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract Object mo37420EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object m37421ixm() {
        this.f41782EcrQTnpuWeUz = 3;
        return null;
    }
}
