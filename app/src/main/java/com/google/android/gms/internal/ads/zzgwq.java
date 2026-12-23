package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgwq extends zzgza {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f41875VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgwu f41876RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f41877EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41878hKqkFVOX;

    public zzgwq(zzgwu zzgwuVar) {
        Objects.requireNonNull(zzgwuVar);
        this.f41876RSAaY = zzgwuVar;
        this.f41878hKqkFVOX = zzgwuVar.f41884RSAaY.entrySet().mo37540DjtfZs().listIterator(0);
        this.f41877EcrQTnpuWeUz = null;
        this.f41875VOXoBRSAa = zzgxc.f41896RSAaY;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41875VOXoBRSAa.hasNext() || this.f41878hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f41875VOXoBRSAa.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f41878hKqkFVOX.next();
            this.f41877EcrQTnpuWeUz = entry.getKey();
            this.f41875VOXoBRSAa = ((zzgwi) entry.getValue()).iterator();
        }
        Object obj = this.f41877EcrQTnpuWeUz;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.f41875VOXoBRSAa.next());
    }
}
