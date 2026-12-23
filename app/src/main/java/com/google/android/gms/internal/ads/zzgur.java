package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgur implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgus f41794VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Iterator f41795EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Map.Entry f41796hKqkFVOX;

    public zzgur(zzgus zzgusVar, Iterator it) {
        this.f41795EcrQTnpuWeUz = it;
        Objects.requireNonNull(zzgusVar);
        this.f41794VOXoBRSAa = zzgusVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41795EcrQTnpuWeUz.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f41795EcrQTnpuWeUz.next();
        this.f41796hKqkFVOX = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzgtj.m37380fZsNJMl(this.f41796hKqkFVOX != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f41796hKqkFVOX.getValue();
        this.f41795EcrQTnpuWeUz.remove();
        int size = collection.size();
        zzgvc zzgvcVar = this.f41794VOXoBRSAa.f41797EcrQTnpuWeUz;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - size);
        collection.clear();
        this.f41796hKqkFVOX = null;
    }
}
