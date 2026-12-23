package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgwc extends zzgwd implements Map {
    @Override // java.util.Map
    public final void clear() {
        mo37531zyhKqkFVOX().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return mo37531zyhKqkFVOX().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return mo37531zyhKqkFVOX().containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return mo37531zyhKqkFVOX().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return obj == this || mo37531zyhKqkFVOX().equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return mo37531zyhKqkFVOX().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return mo37531zyhKqkFVOX().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return mo37531zyhKqkFVOX().isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return mo37531zyhKqkFVOX().keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return mo37531zyhKqkFVOX().put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        mo37531zyhKqkFVOX().putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return mo37531zyhKqkFVOX().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return mo37531zyhKqkFVOX().size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return mo37531zyhKqkFVOX().values();
    }

    @Override // com.google.android.gms.internal.ads.zzgwd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* bridge */ /* synthetic */ Object mo36299RSAaYb() {
        throw null;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m37528DjtfZsNJMl(Object obj) {
        return zzgxt.m37617EcrQTnpuWeUzy(this, obj);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m37529ixm() {
        return zzgyw.m37640ixm(entrySet());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m37530OXoBRSAaYbL(Object obj) {
        zzgxo zzgxoVar = new zzgxo(entrySet().iterator());
        if (obj == null) {
            while (zzgxoVar.hasNext()) {
                if (zzgxoVar.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (zzgxoVar.hasNext()) {
            if (obj.equals(zzgxoVar.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public abstract Map mo37531zyhKqkFVOX();
}
