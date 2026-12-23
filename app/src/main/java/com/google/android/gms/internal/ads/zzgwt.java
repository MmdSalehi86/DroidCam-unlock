package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgwt extends zzgwi {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final transient zzgwu f41883EcrQTnpuWeUz;

    public zzgwt(zzgwu zzgwuVar) {
        this.f41883EcrQTnpuWeUz = zzgwuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwi, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f41883EcrQTnpuWeUz.mo37464puWeUzyhK(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwi, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzgwr(this.f41883EcrQTnpuWeUz);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f41883EcrQTnpuWeUz.f41885LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzgza iterator() {
        return new zzgwr(this.f41883EcrQTnpuWeUz);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final int mo37544zyhKq(Object[] objArr, int i) {
        zzgzb zzgzbVarListIterator = ((zzgwm) this.f41883EcrQTnpuWeUz.f41884RSAaY.values()).listIterator(0);
        while (zzgzbVarListIterator.hasNext()) {
            i = ((zzgwi) zzgzbVarListIterator.next()).mo37544zyhKq(objArr, i);
        }
        return i;
    }
}
