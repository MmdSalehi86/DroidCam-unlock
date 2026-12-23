package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzigl implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f43562VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzign f43563RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f43564EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f43565hKqkFVOX;

    public /* synthetic */ zzigl(zzign zzignVar, byte[] bArr) {
        Objects.requireNonNull(zzignVar);
        this.f43563RSAaY = zzignVar;
        this.f43565hKqkFVOX = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f43565hKqkFVOX + 1;
        zzign zzignVar = this.f43563RSAaY;
        if (i >= zzignVar.m39804fZsNJMl()) {
            return !zzignVar.m39811YbLdHgwGPDjtfZsN().isEmpty() && m39801EcrQTnpuWeUzy().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f43564EcrQTnpuWeUz = true;
        int i = this.f43565hKqkFVOX + 1;
        this.f43565hKqkFVOX = i;
        zzign zzignVar = this.f43563RSAaY;
        return i < zzignVar.m39804fZsNJMl() ? (zzigk) zzignVar.m39806lCixm()[i] : (Map.Entry) m39801EcrQTnpuWeUzy().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f43564EcrQTnpuWeUz) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f43564EcrQTnpuWeUz = false;
        zzign zzignVar = this.f43563RSAaY;
        zzignVar.m39810puWeUzyhK();
        int i = this.f43565hKqkFVOX;
        if (i >= zzignVar.m39804fZsNJMl()) {
            m39801EcrQTnpuWeUzy().remove();
        } else {
            this.f43565hKqkFVOX = i - 1;
            zzignVar.m39814qkFVOXoBRSAaY(i);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Iterator m39801EcrQTnpuWeUzy() {
        if (this.f43562VOXoBRSAa == null) {
            this.f43562VOXoBRSAa = this.f43563RSAaY.m39811YbLdHgwGPDjtfZsN().entrySet().iterator();
        }
        return this.f43562VOXoBRSAa;
    }
}
