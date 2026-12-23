package androidx.arch.core.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final HashMap f1833LdHgwGPDjtfZsNJM = new HashMap();

    public boolean contains(Object obj) {
        return this.f1833LdHgwGPDjtfZsNJM.containsKey(obj);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public SafeIterableMap.Entry mo1645RSAaYb(Object obj) {
        return (SafeIterableMap.Entry) this.f1833LdHgwGPDjtfZsNJM.get(obj);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Map.Entry m1646RSAaYbLdHgwGP(Object obj) {
        if (contains(obj)) {
            return ((SafeIterableMap.Entry) this.f1833LdHgwGPDjtfZsNJM.get(obj)).f1839RSAaY;
        }
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public Object mo1647qkFVOXoB(Object obj, Object obj2) {
        SafeIterableMap.Entry entryMo1645RSAaYb = mo1645RSAaYb(obj);
        if (entryMo1645RSAaYb != null) {
            return entryMo1645RSAaYb.f1840EcrQTnpuWeUz;
        }
        this.f1833LdHgwGPDjtfZsNJM.put(obj, m1649DjtfZs(obj, obj2));
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public Object mo1648zyhKq(Object obj) {
        Object objMo1648zyhKq = super.mo1648zyhKq(obj);
        this.f1833LdHgwGPDjtfZsNJM.remove(obj);
        return objMo1648zyhKq;
    }
}
