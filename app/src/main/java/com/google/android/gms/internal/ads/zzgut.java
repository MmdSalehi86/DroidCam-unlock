package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzgut extends zzguw implements NavigableMap {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41798lCixm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgut(zzgvc zzgvcVar, NavigableMap navigableMap) {
        super(zzgvcVar, navigableMap);
        Objects.requireNonNull(zzgvcVar);
        this.f41798lCixm = zzgvcVar;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry entryCeilingEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return m37426ixm(entryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41788RSAaY)).ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new zzgut(this.f41798lCixm, ((NavigableMap) ((SortedMap) this.f41788RSAaY)).descendingMap());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry entryFirstEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).firstEntry();
        if (entryFirstEntry == null) {
            return null;
        }
        return m37426ixm(entryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry entryFloorEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return m37426ixm(entryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41788RSAaY)).floorKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzguw, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry entryHigherEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return m37426ixm(entryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41788RSAaY)).higherKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzguw, com.google.android.gms.internal.ads.zzgup, com.google.android.gms.internal.ads.zzgxs, java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry entryLastEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).lastEntry();
        if (entryLastEntry == null) {
            return null;
        }
        return m37426ixm(entryLastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry entryLowerEntry = ((NavigableMap) ((SortedMap) this.f41788RSAaY)).lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return m37426ixm(entryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41788RSAaY)).lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return m37432qkFVOXoBRSAaY(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return m37432qkFVOXoBRSAaY(descendingMap().entrySet().iterator());
    }

    @Override // com.google.android.gms.internal.ads.zzguw, java.util.SortedMap, java.util.NavigableMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzguw, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // com.google.android.gms.internal.ads.zzguw
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final NavigableSet mo37429RSAaYb() {
        return new zzguu(this.f41798lCixm, (NavigableMap) ((SortedMap) this.f41788RSAaY));
    }

    @Override // com.google.android.gms.internal.ads.zzguw
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ SortedMap mo37431jtfZsNJMlC() {
        return (NavigableMap) ((SortedMap) this.f41788RSAaY);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map.Entry m37432qkFVOXoBRSAaY(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        zzgvc zzgvcVar = this.f41798lCixm;
        Collection collectionMo37422DjtfZs = zzgvcVar.mo37422DjtfZs();
        collectionMo37422DjtfZs.addAll((Collection) entry.getValue());
        it.remove();
        return new AbstractMap.SimpleImmutableEntry(entry.getKey(), zzgvcVar.mo37423fZsNJMl(collectionMo37422DjtfZs));
    }

    @Override // com.google.android.gms.internal.ads.zzguw
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return new zzgut(this.f41798lCixm, ((NavigableMap) ((SortedMap) this.f41788RSAaY)).headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new zzgut(this.f41798lCixm, ((NavigableMap) ((SortedMap) this.f41788RSAaY)).subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return new zzgut(this.f41798lCixm, ((NavigableMap) ((SortedMap) this.f41788RSAaY)).tailMap(obj, z));
    }
}
