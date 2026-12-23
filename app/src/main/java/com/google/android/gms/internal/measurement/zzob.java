package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzob implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f46694VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzod f46695RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f46696EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f46697hKqkFVOX;

    public /* synthetic */ zzob(zzod zzodVar, byte[] bArr) {
        Objects.requireNonNull(zzodVar);
        this.f46695RSAaY = zzodVar;
        this.f46697hKqkFVOX = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f46697hKqkFVOX + 1;
        zzod zzodVar = this.f46695RSAaY;
        if (i >= zzodVar.m43562fZsNJMl()) {
            return !zzodVar.m43569YbLdHgwGPDjtfZsN().isEmpty() && m43559EcrQTnpuWeUzy().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f46696EcrQTnpuWeUz = true;
        int i = this.f46697hKqkFVOX + 1;
        this.f46697hKqkFVOX = i;
        zzod zzodVar = this.f46695RSAaY;
        return i < zzodVar.m43562fZsNJMl() ? (zzoa) zzodVar.m43564lCixm()[i] : (Map.Entry) m43559EcrQTnpuWeUzy().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f46696EcrQTnpuWeUz) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f46696EcrQTnpuWeUz = false;
        zzod zzodVar = this.f46695RSAaY;
        zzodVar.m43568puWeUzyhK();
        int i = this.f46697hKqkFVOX;
        if (i >= zzodVar.m43562fZsNJMl()) {
            m43559EcrQTnpuWeUzy().remove();
        } else {
            this.f46697hKqkFVOX = i - 1;
            zzodVar.m43572qkFVOXoBRSAaY(i);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Iterator m43559EcrQTnpuWeUzy() {
        if (this.f46694VOXoBRSAa == null) {
            this.f46694VOXoBRSAa = this.f46695RSAaY.m43569YbLdHgwGPDjtfZsN().entrySet().iterator();
        }
        return this.f46694VOXoBRSAa;
    }
}
