package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgvp implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f41827VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgvt f41828RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f41829EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f41830hKqkFVOX;

    public /* synthetic */ zzgvp(zzgvt zzgvtVar, byte[] bArr) {
        Objects.requireNonNull(zzgvtVar);
        this.f41828RSAaY = zzgvtVar;
        this.f41830hKqkFVOX = zzgvtVar.m37481sNJMlCixm();
        this.f41829EcrQTnpuWeUz = zzgvtVar.m37477lCixm();
        this.f41827VOXoBRSAa = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41829EcrQTnpuWeUz >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        m37470ixm();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f41829EcrQTnpuWeUz;
        this.f41827VOXoBRSAa = i;
        Object objMo37469EcrQTnpuWeUzy = mo37469EcrQTnpuWeUzy(i);
        this.f41829EcrQTnpuWeUz = this.f41828RSAaY.m37475fZsNJMl(this.f41829EcrQTnpuWeUz);
        return objMo37469EcrQTnpuWeUzy;
    }

    @Override // java.util.Iterator
    public final void remove() {
        m37470ixm();
        zzgtj.m37380fZsNJMl(this.f41827VOXoBRSAa >= 0, "no calls to next() since the last call to remove()");
        this.f41830hKqkFVOX += 32;
        int i = this.f41827VOXoBRSAa;
        zzgvt zzgvtVar = this.f41828RSAaY;
        zzgvtVar.remove(zzgvtVar.m37482DjtfZsNJMl(i));
        this.f41829EcrQTnpuWeUz--;
        this.f41827VOXoBRSAa = -1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo37469EcrQTnpuWeUzy(int i);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m37470ixm() {
        if (this.f41828RSAaY.m37481sNJMlCixm() != this.f41830hKqkFVOX) {
            throw new ConcurrentModificationException();
        }
    }
}
