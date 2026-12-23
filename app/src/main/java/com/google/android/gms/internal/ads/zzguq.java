package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzguq implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f41790VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41791RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Collection f41792EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41793hKqkFVOX;

    public zzguq(zzgvc zzgvcVar) {
        Objects.requireNonNull(zzgvcVar);
        this.f41791RSAaY = zzgvcVar;
        this.f41793hKqkFVOX = zzgvcVar.m37460OXoBRSAaYbL().entrySet().iterator();
        this.f41792EcrQTnpuWeUz = null;
        this.f41790VOXoBRSAa = zzgxd.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41793hKqkFVOX.hasNext() || this.f41790VOXoBRSAa.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41790VOXoBRSAa.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f41793hKqkFVOX.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f41792EcrQTnpuWeUz = collection;
            this.f41790VOXoBRSAa = collection.iterator();
        }
        return this.f41790VOXoBRSAa.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f41790VOXoBRSAa.remove();
        Collection collection = this.f41792EcrQTnpuWeUz;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f41793hKqkFVOX.remove();
        }
        zzgvc zzgvcVar = this.f41791RSAaY;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - 1);
    }
}
