package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WeakHashMap f1834VOXoBRSAa = new WeakHashMap();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f1835RSAaY = 0;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Entry f1836EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Entry f1837hKqkFVOX;

    public static class AscendingIterator<K, V> extends ListIterator<K, V> {
        public AscendingIterator(Entry entry, Entry entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Entry mo1653RSAaYb(Entry entry) {
            return entry.f1838VOXoBRSAa;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Entry mo1654ixm(Entry entry) {
            return entry.f1839RSAaY;
        }
    }

    public static class DescendingIterator<K, V> extends ListIterator<K, V> {
        public DescendingIterator(Entry entry, Entry entry2) {
            super(entry, entry2);
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public Entry mo1653RSAaYb(Entry entry) {
            return entry.f1839RSAaY;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public Entry mo1654ixm(Entry entry) {
            return entry.f1838VOXoBRSAa;
        }
    }

    public static class Entry<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public Entry f1838VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Entry f1839RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Object f1840EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Object f1841hKqkFVOX;

        public Entry(Object obj, Object obj2) {
            this.f1841hKqkFVOX = obj;
            this.f1840EcrQTnpuWeUz = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.f1841hKqkFVOX.equals(entry.f1841hKqkFVOX) && this.f1840EcrQTnpuWeUz.equals(entry.f1840EcrQTnpuWeUz);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f1841hKqkFVOX;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f1840EcrQTnpuWeUz;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f1841hKqkFVOX.hashCode() ^ this.f1840EcrQTnpuWeUz.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f1841hKqkFVOX + "=" + this.f1840EcrQTnpuWeUz;
        }
    }

    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f1843EcrQTnpuWeUz = true;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Entry f1844hKqkFVOX;

        public IteratorWithAdditions() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f1843EcrQTnpuWeUz) {
                return SafeIterableMap.this.f1837hKqkFVOX != null;
            }
            Entry entry = this.f1844hKqkFVOX;
            return (entry == null || entry.f1838VOXoBRSAa == null) ? false : true;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo1655EcrQTnpuWeUzy(Entry entry) {
            Entry entry2 = this.f1844hKqkFVOX;
            if (entry == entry2) {
                Entry entry3 = entry2.f1839RSAaY;
                this.f1844hKqkFVOX = entry3;
                this.f1843EcrQTnpuWeUz = entry3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f1843EcrQTnpuWeUz) {
                this.f1843EcrQTnpuWeUz = false;
                this.f1844hKqkFVOX = SafeIterableMap.this.f1837hKqkFVOX;
            } else {
                Entry entry = this.f1844hKqkFVOX;
                this.f1844hKqkFVOX = entry != null ? entry.f1838VOXoBRSAa : null;
            }
            return this.f1844hKqkFVOX;
        }
    }

    public static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Entry f1845EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Entry f1846hKqkFVOX;

        public ListIterator(Entry entry, Entry entry2) {
            this.f1846hKqkFVOX = entry2;
            this.f1845EcrQTnpuWeUz = entry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1845EcrQTnpuWeUz != null;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo1655EcrQTnpuWeUzy(Entry entry) {
            if (this.f1846hKqkFVOX == entry && entry == this.f1845EcrQTnpuWeUz) {
                this.f1845EcrQTnpuWeUz = null;
                this.f1846hKqkFVOX = null;
            }
            Entry entry2 = this.f1846hKqkFVOX;
            if (entry2 == entry) {
                this.f1846hKqkFVOX = mo1654ixm(entry2);
            }
            if (this.f1845EcrQTnpuWeUz == entry) {
                this.f1845EcrQTnpuWeUz = m1658qkFVOXoBRSAaY();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract Entry mo1653RSAaYb(Entry entry);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public abstract Entry mo1654ixm(Entry entry);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Entry entry = this.f1845EcrQTnpuWeUz;
            this.f1845EcrQTnpuWeUz = m1658qkFVOXoBRSAaY();
            return entry;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Entry m1658qkFVOXoBRSAaY() {
            Entry entry = this.f1845EcrQTnpuWeUz;
            Entry entry2 = this.f1846hKqkFVOX;
            if (entry == entry2 || entry2 == null) {
                return null;
            }
            return mo1653RSAaYb(entry);
        }
    }

    public static abstract class SupportRemove<K, V> {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract void mo1655EcrQTnpuWeUzy(Entry entry);
    }

    public Iterator descendingIterator() {
        DescendingIterator descendingIterator = new DescendingIterator(this.f1836EcrQTnpuWeUz, this.f1837hKqkFVOX);
        this.f1834VOXoBRSAa.put(descendingIterator, Boolean.FALSE);
        return descendingIterator;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap safeIterableMap = (SafeIterableMap) obj;
        if (size() != safeIterableMap.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = safeIterableMap.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        AscendingIterator ascendingIterator = new AscendingIterator(this.f1837hKqkFVOX, this.f1836EcrQTnpuWeUz);
        this.f1834VOXoBRSAa.put(ascendingIterator, Boolean.FALSE);
        return ascendingIterator;
    }

    public int size() {
        return this.f1835RSAaY;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Entry m1649DjtfZs(Object obj, Object obj2) {
        Entry entry = new Entry(obj, obj2);
        this.f1835RSAaY++;
        Entry entry2 = this.f1836EcrQTnpuWeUz;
        if (entry2 == null) {
            this.f1837hKqkFVOX = entry;
            this.f1836EcrQTnpuWeUz = entry;
            return entry;
        }
        entry2.f1838VOXoBRSAa = entry;
        entry.f1839RSAaY = entry2;
        this.f1836EcrQTnpuWeUz = entry;
        return entry;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public Entry mo1645RSAaYb(Object obj) {
        Entry entry = this.f1837hKqkFVOX;
        while (entry != null && !entry.f1841hKqkFVOX.equals(obj)) {
            entry = entry.f1838VOXoBRSAa;
        }
        return entry;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Object mo1647qkFVOXoB(Object obj, Object obj2) {
        Entry entryMo1645RSAaYb = mo1645RSAaYb(obj);
        if (entryMo1645RSAaYb != null) {
            return entryMo1645RSAaYb.f1840EcrQTnpuWeUz;
        }
        m1649DjtfZs(obj, obj2);
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Map.Entry m1650ixm() {
        return this.f1837hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public Object mo1648zyhKq(Object obj) {
        Entry entryMo1645RSAaYb = mo1645RSAaYb(obj);
        if (entryMo1645RSAaYb == null) {
            return null;
        }
        this.f1835RSAaY--;
        if (!this.f1834VOXoBRSAa.isEmpty()) {
            Iterator<K> it = this.f1834VOXoBRSAa.keySet().iterator();
            while (it.hasNext()) {
                ((SupportRemove) it.next()).mo1655EcrQTnpuWeUzy(entryMo1645RSAaYb);
            }
        }
        Entry entry = entryMo1645RSAaYb.f1839RSAaY;
        if (entry != null) {
            entry.f1838VOXoBRSAa = entryMo1645RSAaYb.f1838VOXoBRSAa;
        } else {
            this.f1837hKqkFVOX = entryMo1645RSAaYb.f1838VOXoBRSAa;
        }
        Entry entry2 = entryMo1645RSAaYb.f1838VOXoBRSAa;
        if (entry2 != null) {
            entry2.f1839RSAaY = entry;
        } else {
            this.f1836EcrQTnpuWeUz = entry;
        }
        entryMo1645RSAaYb.f1838VOXoBRSAa = null;
        entryMo1645RSAaYb.f1839RSAaY = null;
        return entryMo1645RSAaYb.f1840EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public IteratorWithAdditions m1651jtfZsNJMlC() {
        IteratorWithAdditions iteratorWithAdditions = new IteratorWithAdditions();
        this.f1834VOXoBRSAa.put(iteratorWithAdditions, Boolean.FALSE);
        return iteratorWithAdditions;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Map.Entry m1652qkFVOXoBRSAaY() {
        return this.f1836EcrQTnpuWeUz;
    }
}
