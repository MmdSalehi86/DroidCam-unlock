package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class zzsi extends AbstractMap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Map f45919VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f45920RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f45921EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public volatile zzsg f45922LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Map f45923jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object[] f45924hKqkFVOX;

    private zzsi() {
        Map map = Collections.EMPTY_MAP;
        this.f45919VOXoBRSAa = map;
        this.f45923jtfZsNJMlC = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m42075EcrQTnpuWeU();
        if (this.f45921EcrQTnpuWeUz != 0) {
            this.f45924hKqkFVOX = null;
            this.f45921EcrQTnpuWeUz = 0;
        }
        if (this.f45919VOXoBRSAa.isEmpty()) {
            return;
        }
        this.f45919VOXoBRSAa.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m42077qkFVOXoB(comparable) >= 0 || this.f45919VOXoBRSAa.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f45922LdHgwGPDjtfZsNJM == null) {
            this.f45922LdHgwGPDjtfZsNJM = new zzsg(this, null);
        }
        return this.f45922LdHgwGPDjtfZsNJM;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzsi)) {
            return super.equals(obj);
        }
        zzsi zzsiVar = (zzsi) obj;
        int size = size();
        if (size != zzsiVar.size()) {
            return false;
        }
        int i = this.f45921EcrQTnpuWeUz;
        if (i != zzsiVar.f45921EcrQTnpuWeUz) {
            return entrySet().equals(zzsiVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!m42081qkFVOXoBRSAaY(i2).equals(zzsiVar.m42081qkFVOXoBRSAaY(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.f45919VOXoBRSAa.equals(zzsiVar.f45919VOXoBRSAa);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM42077qkFVOXoB = m42077qkFVOXoB(comparable);
        return iM42077qkFVOXoB >= 0 ? ((zzse) this.f45924hKqkFVOX[iM42077qkFVOXoB]).getValue() : this.f45919VOXoBRSAa.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f45921EcrQTnpuWeUz;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f45924hKqkFVOX[i2].hashCode();
        }
        return this.f45919VOXoBRSAa.size() > 0 ? iHashCode + this.f45919VOXoBRSAa.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m42075EcrQTnpuWeU();
        Comparable comparable = (Comparable) obj;
        int iM42077qkFVOXoB = m42077qkFVOXoB(comparable);
        if (iM42077qkFVOXoB >= 0) {
            return m42079zyhKq(iM42077qkFVOXoB);
        }
        if (this.f45919VOXoBRSAa.isEmpty()) {
            return null;
        }
        return this.f45919VOXoBRSAa.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f45921EcrQTnpuWeUz + this.f45919VOXoBRSAa.size();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Iterable m42073RSAaYb() {
        return this.f45919VOXoBRSAa.isEmpty() ? Collections.EMPTY_SET : this.f45919VOXoBRSAa.entrySet();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m42074fZsNJMl() {
        return this.f45920RSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m42075EcrQTnpuWeU() {
        if (this.f45920RSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final SortedMap m42076RSAaYbLdHgwGP() {
        m42075EcrQTnpuWeU();
        if (this.f45919VOXoBRSAa.isEmpty() && !(this.f45919VOXoBRSAa instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f45919VOXoBRSAa = treeMap;
            this.f45923jtfZsNJMlC = treeMap.descendingMap();
        }
        return (SortedMap) this.f45919VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m42077qkFVOXoB(Comparable comparable) {
        int i = this.f45921EcrQTnpuWeUz;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((zzse) this.f45924hKqkFVOX[i2]).m42066RSAaYb());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((zzse) this.f45924hKqkFVOX[i4]).m42066RSAaYb());
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m42078ixm() {
        return this.f45921EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo42064zyhKqkFVOX() {
        if (this.f45920RSAaY) {
            return;
        }
        this.f45919VOXoBRSAa = this.f45919VOXoBRSAa.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f45919VOXoBRSAa);
        this.f45923jtfZsNJMlC = this.f45923jtfZsNJMlC.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f45923jtfZsNJMlC);
        this.f45920RSAaY = true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Object m42079zyhKq(int i) {
        m42075EcrQTnpuWeU();
        Object value = ((zzse) this.f45924hKqkFVOX[i]).getValue();
        Object[] objArr = this.f45924hKqkFVOX;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f45921EcrQTnpuWeUz - i) - 1);
        this.f45921EcrQTnpuWeUz--;
        if (!this.f45919VOXoBRSAa.isEmpty()) {
            Iterator it = m42076RSAaYbLdHgwGP().entrySet().iterator();
            Object[] objArr2 = this.f45924hKqkFVOX;
            int i2 = this.f45921EcrQTnpuWeUz;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzse(this, (Comparable) entry.getKey(), entry.getValue());
            this.f45921EcrQTnpuWeUz++;
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m42075EcrQTnpuWeU();
        int iM42077qkFVOXoB = m42077qkFVOXoB(comparable);
        if (iM42077qkFVOXoB >= 0) {
            return ((zzse) this.f45924hKqkFVOX[iM42077qkFVOXoB]).setValue(obj);
        }
        m42075EcrQTnpuWeU();
        if (this.f45924hKqkFVOX == null) {
            this.f45924hKqkFVOX = new Object[16];
        }
        int i = -(iM42077qkFVOXoB + 1);
        if (i >= 16) {
            return m42076RSAaYbLdHgwGP().put(comparable, obj);
        }
        if (this.f45921EcrQTnpuWeUz == 16) {
            zzse zzseVar = (zzse) this.f45924hKqkFVOX[15];
            this.f45921EcrQTnpuWeUz = 15;
            m42076RSAaYbLdHgwGP().put(zzseVar.m42066RSAaYb(), zzseVar.getValue());
        }
        Object[] objArr = this.f45924hKqkFVOX;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f45924hKqkFVOX[i] = new zzse(this, comparable, obj);
        this.f45921EcrQTnpuWeUz++;
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map.Entry m42081qkFVOXoBRSAaY(int i) {
        if (i < this.f45921EcrQTnpuWeUz) {
            return (zzse) this.f45924hKqkFVOX[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public /* synthetic */ zzsi(zzsh zzshVar) {
        Map map = Collections.EMPTY_MAP;
        this.f45919VOXoBRSAa = map;
        this.f45923jtfZsNJMlC = map;
    }
}
