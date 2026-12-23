package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzsf implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f45914VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzsi f45915RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f45916EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f45917hKqkFVOX;

    public /* synthetic */ zzsf(zzsi zzsiVar, zzsh zzshVar) {
        Objects.requireNonNull(zzsiVar);
        this.f45915RSAaY = zzsiVar;
        this.f45917hKqkFVOX = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f45917hKqkFVOX + 1;
        zzsi zzsiVar = this.f45915RSAaY;
        if (i >= zzsiVar.f45921EcrQTnpuWeUz) {
            return !zzsiVar.f45919VOXoBRSAa.isEmpty() && m42067EcrQTnpuWeUzy().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f45916EcrQTnpuWeUz = true;
        int i = this.f45917hKqkFVOX + 1;
        this.f45917hKqkFVOX = i;
        zzsi zzsiVar = this.f45915RSAaY;
        return i < zzsiVar.f45921EcrQTnpuWeUz ? (zzse) zzsiVar.f45924hKqkFVOX[i] : (Map.Entry) m42067EcrQTnpuWeUzy().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f45916EcrQTnpuWeUz) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f45916EcrQTnpuWeUz = false;
        zzsi zzsiVar = this.f45915RSAaY;
        zzsiVar.m42075EcrQTnpuWeU();
        int i = this.f45917hKqkFVOX;
        if (i >= zzsiVar.f45921EcrQTnpuWeUz) {
            m42067EcrQTnpuWeUzy().remove();
        } else {
            this.f45917hKqkFVOX = i - 1;
            zzsiVar.m42079zyhKq(i);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Iterator m42067EcrQTnpuWeUzy() {
        if (this.f45914VOXoBRSAa == null) {
            this.f45914VOXoBRSAa = this.f45915RSAaY.f45919VOXoBRSAa.entrySet().iterator();
        }
        return this.f45914VOXoBRSAa;
    }
}
