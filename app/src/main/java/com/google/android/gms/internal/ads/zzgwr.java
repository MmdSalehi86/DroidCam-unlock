package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgwr extends zzgza {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgwu f41879VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Iterator f41880EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41881hKqkFVOX;

    public zzgwr(zzgwu zzgwuVar) {
        Objects.requireNonNull(zzgwuVar);
        this.f41879VOXoBRSAa = zzgwuVar;
        this.f41881hKqkFVOX = ((zzgwm) zzgwuVar.f41884RSAaY.values()).listIterator(0);
        this.f41880EcrQTnpuWeUz = zzgxc.f41896RSAaY;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41880EcrQTnpuWeUz.hasNext() || this.f41881hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41880EcrQTnpuWeUz.hasNext()) {
            this.f41880EcrQTnpuWeUz = ((zzgwi) this.f41881hKqkFVOX.next()).iterator();
        }
        return this.f41880EcrQTnpuWeUz.next();
    }
}
