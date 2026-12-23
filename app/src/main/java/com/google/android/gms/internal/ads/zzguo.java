package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzguo implements Iterator {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgup f41785VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Collection f41786EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41787hKqkFVOX;

    public zzguo(zzgup zzgupVar) {
        Objects.requireNonNull(zzgupVar);
        this.f41785VOXoBRSAa = zzgupVar;
        this.f41787hKqkFVOX = zzgupVar.f41788RSAaY.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41787hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f41787hKqkFVOX.next();
        this.f41786EcrQTnpuWeUz = (Collection) entry.getValue();
        return this.f41785VOXoBRSAa.m37426ixm(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzgtj.m37380fZsNJMl(this.f41786EcrQTnpuWeUz != null, "no calls to next() since the last call to remove()");
        this.f41787hKqkFVOX.remove();
        int size = this.f41786EcrQTnpuWeUz.size();
        zzgvc zzgvcVar = this.f41785VOXoBRSAa.f41789LdHgwGPDjtfZsNJM;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - size);
        this.f41786EcrQTnpuWeUz.clear();
        this.f41786EcrQTnpuWeUz = null;
    }
}
