package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
class zzguw extends zzgup implements SortedMap {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41800zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public SortedSet f41801jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzguw(zzgvc zzgvcVar, SortedMap sortedMap) {
        super(zzgvcVar, sortedMap);
        Objects.requireNonNull(zzgvcVar);
        this.f41800zyhKqkFVO = zzgvcVar;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return mo37431jtfZsNJMlC().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return mo37431jtfZsNJMlC().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new zzguw(this.f41800zyhKqkFVO, mo37431jtfZsNJMlC().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return mo37431jtfZsNJMlC().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new zzguw(this.f41800zyhKqkFVO, mo37431jtfZsNJMlC().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new zzguw(this.f41800zyhKqkFVO, mo37431jtfZsNJMlC().tailMap(obj));
    }

    @Override // com.google.android.gms.internal.ads.zzgxs
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public SortedSet mo37429RSAaYb() {
        return new zzgux(this.f41800zyhKqkFVO, mo37431jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public SortedMap mo37431jtfZsNJMlC() {
        return (SortedMap) this.f41788RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzgup, com.google.android.gms.internal.ads.zzgxs, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f41801jtfZsNJMlC;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetMo37429RSAaYb = mo37429RSAaYb();
        this.f41801jtfZsNJMlC = sortedSetMo37429RSAaYb;
        return sortedSetMo37429RSAaYb;
    }
}
