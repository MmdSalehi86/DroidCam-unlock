package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzguy implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzguz f41803VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Collection f41804EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41805hKqkFVOX;

    public zzguy(zzguz zzguzVar) {
        Objects.requireNonNull(zzguzVar);
        this.f41803VOXoBRSAa = zzguzVar;
        Collection collection = zzguzVar.f41808EcrQTnpuWeUz;
        this.f41804EcrQTnpuWeUz = collection;
        this.f41805hKqkFVOX = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m37435EcrQTnpuWeUzy();
        return this.f41805hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        m37435EcrQTnpuWeUzy();
        return this.f41805hKqkFVOX.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f41805hKqkFVOX.remove();
        zzguz zzguzVar = this.f41803VOXoBRSAa;
        zzgvc zzgvcVar = zzguzVar.f41809LdHgwGPDjtfZsNJM;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - 1);
        zzguzVar.m37436EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37435EcrQTnpuWeUzy() {
        zzguz zzguzVar = this.f41803VOXoBRSAa;
        zzguzVar.m37438ixm();
        if (zzguzVar.f41808EcrQTnpuWeUz != this.f41804EcrQTnpuWeUz) {
            throw new ConcurrentModificationException();
        }
    }

    public zzguy(zzguz zzguzVar, Iterator it) {
        Objects.requireNonNull(zzguzVar);
        this.f41803VOXoBRSAa = zzguzVar;
        this.f41804EcrQTnpuWeUz = zzguzVar.f41808EcrQTnpuWeUz;
        this.f41805hKqkFVOX = it;
    }
}
