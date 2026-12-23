package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzibu implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43255VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzibw f43256RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzibv f43257EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzibv f43258hKqkFVOX;

    public zzibu(zzibw zzibwVar) {
        Objects.requireNonNull(zzibwVar);
        this.f43256RSAaY = zzibwVar;
        this.f43258hKqkFVOX = zzibwVar.f43275jtfZsNJMlC.f43261RSAaY;
        this.f43257EcrQTnpuWeUz = null;
        this.f43255VOXoBRSAa = zzibwVar.f43274LdHgwGPDjtfZsNJM;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43258hKqkFVOX != this.f43256RSAaY.f43275jtfZsNJMlC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzibv zzibvVar = this.f43257EcrQTnpuWeUz;
        if (zzibvVar == null) {
            throw new IllegalStateException();
        }
        zzibw zzibwVar = this.f43256RSAaY;
        zzibwVar.m39214RSAaYb(zzibvVar, true);
        this.f43257EcrQTnpuWeUz = null;
        this.f43255VOXoBRSAa = zzibwVar.f43274LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzibv m39212EcrQTnpuWeUzy() {
        zzibw zzibwVar = this.f43256RSAaY;
        zzibv zzibvVar = this.f43258hKqkFVOX;
        if (zzibvVar == zzibwVar.f43275jtfZsNJMlC) {
            throw new NoSuchElementException();
        }
        if (zzibwVar.f43274LdHgwGPDjtfZsNJM != this.f43255VOXoBRSAa) {
            throw new ConcurrentModificationException();
        }
        this.f43258hKqkFVOX = zzibvVar.f43261RSAaY;
        this.f43257EcrQTnpuWeUz = zzibvVar;
        return zzibvVar;
    }
}
