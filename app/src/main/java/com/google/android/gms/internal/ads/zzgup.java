package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class zzgup extends zzgxs {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient Map f41788RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41789LdHgwGPDjtfZsNJM;

    public zzgup(zzgvc zzgvcVar, Map map) {
        Objects.requireNonNull(zzgvcVar);
        this.f41789LdHgwGPDjtfZsNJM = zzgvcVar;
        this.f41788RSAaY = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzgvc zzgvcVar = this.f41789LdHgwGPDjtfZsNJM;
        if (this.f41788RSAaY == zzgvcVar.m37460OXoBRSAaYbL()) {
            zzgvcVar.mo37449RSAaYb();
        } else {
            zzgxf.m37611EcrQTnpuWeUzy(new zzguo(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f41788RSAaY;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f41788RSAaY.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        Collection collection = (Collection) zzgxt.m37618zyhKqkFVOX(this.f41788RSAaY, obj);
        if (collection == null) {
            return null;
        }
        return this.f41789LdHgwGPDjtfZsNJM.mo37424YbLdHgwGPDjtfZsN(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f41788RSAaY.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzgxs, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f41789LdHgwGPDjtfZsNJM.m37462lCixm();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f41788RSAaY.remove(obj);
        if (collection == null) {
            return null;
        }
        zzgvc zzgvcVar = this.f41789LdHgwGPDjtfZsNJM;
        Collection collectionMo37422DjtfZs = zzgvcVar.mo37422DjtfZs();
        collectionMo37422DjtfZs.addAll(collection);
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - collection.size());
        collection.clear();
        return collectionMo37422DjtfZs;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f41788RSAaY.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f41788RSAaY.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map.Entry m37426ixm(Map.Entry entry) {
        Object key = entry.getKey();
        return new AbstractMap.SimpleImmutableEntry(key, this.f41789LdHgwGPDjtfZsNJM.mo37424YbLdHgwGPDjtfZsN(key, (Collection) entry.getValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzgxs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Set mo37427zyhKqkFVOX() {
        return new zzgun(this);
    }
}
