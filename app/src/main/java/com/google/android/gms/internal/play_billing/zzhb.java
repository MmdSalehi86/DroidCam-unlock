package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class zzhb extends AbstractMap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Map f47222VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f47223RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f47224EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public volatile zzgz f47225LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Map f47226jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object[] f47227hKqkFVOX;

    private zzhb() {
        Map map = Collections.EMPTY_MAP;
        this.f47222VOXoBRSAa = map;
        this.f47226jtfZsNJMlC = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m44385EcrQTnpuWeU();
        if (this.f47224EcrQTnpuWeUz != 0) {
            this.f47227hKqkFVOX = null;
            this.f47224EcrQTnpuWeUz = 0;
        }
        if (this.f47222VOXoBRSAa.isEmpty()) {
            return;
        }
        this.f47222VOXoBRSAa.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m44387qkFVOXoB(comparable) >= 0 || this.f47222VOXoBRSAa.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f47225LdHgwGPDjtfZsNJM == null) {
            this.f47225LdHgwGPDjtfZsNJM = new zzgz(this, null);
        }
        return this.f47225LdHgwGPDjtfZsNJM;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhb)) {
            return super.equals(obj);
        }
        zzhb zzhbVar = (zzhb) obj;
        int size = size();
        if (size != zzhbVar.size()) {
            return false;
        }
        int i = this.f47224EcrQTnpuWeUz;
        if (i != zzhbVar.f47224EcrQTnpuWeUz) {
            return entrySet().equals(zzhbVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!m44391qkFVOXoBRSAaY(i2).equals(zzhbVar.m44391qkFVOXoBRSAaY(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.f47222VOXoBRSAa.equals(zzhbVar.f47222VOXoBRSAa);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM44387qkFVOXoB = m44387qkFVOXoB(comparable);
        return iM44387qkFVOXoB >= 0 ? ((zzgx) this.f47227hKqkFVOX[iM44387qkFVOXoB]).getValue() : this.f47222VOXoBRSAa.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f47224EcrQTnpuWeUz;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f47227hKqkFVOX[i2].hashCode();
        }
        return this.f47222VOXoBRSAa.size() > 0 ? iHashCode + this.f47222VOXoBRSAa.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m44385EcrQTnpuWeU();
        Comparable comparable = (Comparable) obj;
        int iM44387qkFVOXoB = m44387qkFVOXoB(comparable);
        if (iM44387qkFVOXoB >= 0) {
            return m44389zyhKq(iM44387qkFVOXoB);
        }
        if (this.f47222VOXoBRSAa.isEmpty()) {
            return null;
        }
        return this.f47222VOXoBRSAa.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f47224EcrQTnpuWeUz + this.f47222VOXoBRSAa.size();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Iterable m44383RSAaYb() {
        return this.f47222VOXoBRSAa.isEmpty() ? Collections.EMPTY_SET : this.f47222VOXoBRSAa.entrySet();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m44384fZsNJMl() {
        return this.f47223RSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m44385EcrQTnpuWeU() {
        if (this.f47223RSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final SortedMap m44386RSAaYbLdHgwGP() {
        m44385EcrQTnpuWeU();
        if (this.f47222VOXoBRSAa.isEmpty() && !(this.f47222VOXoBRSAa instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f47222VOXoBRSAa = treeMap;
            this.f47226jtfZsNJMlC = treeMap.descendingMap();
        }
        return (SortedMap) this.f47222VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m44387qkFVOXoB(Comparable comparable) {
        int i = this.f47224EcrQTnpuWeUz;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((zzgx) this.f47227hKqkFVOX[i2]).m44376RSAaYb());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((zzgx) this.f47227hKqkFVOX[i4]).m44376RSAaYb());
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
    public final int m44388ixm() {
        return this.f47224EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo44374zyhKqkFVOX() {
        if (this.f47223RSAaY) {
            return;
        }
        this.f47222VOXoBRSAa = this.f47222VOXoBRSAa.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f47222VOXoBRSAa);
        this.f47226jtfZsNJMlC = this.f47226jtfZsNJMlC.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f47226jtfZsNJMlC);
        this.f47223RSAaY = true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Object m44389zyhKq(int i) {
        m44385EcrQTnpuWeU();
        Object value = ((zzgx) this.f47227hKqkFVOX[i]).getValue();
        Object[] objArr = this.f47227hKqkFVOX;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f47224EcrQTnpuWeUz - i) - 1);
        this.f47224EcrQTnpuWeUz--;
        if (!this.f47222VOXoBRSAa.isEmpty()) {
            Iterator it = m44386RSAaYbLdHgwGP().entrySet().iterator();
            Object[] objArr2 = this.f47227hKqkFVOX;
            int i2 = this.f47224EcrQTnpuWeUz;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzgx(this, (Comparable) entry.getKey(), entry.getValue());
            this.f47224EcrQTnpuWeUz++;
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m44385EcrQTnpuWeU();
        int iM44387qkFVOXoB = m44387qkFVOXoB(comparable);
        if (iM44387qkFVOXoB >= 0) {
            return ((zzgx) this.f47227hKqkFVOX[iM44387qkFVOXoB]).setValue(obj);
        }
        m44385EcrQTnpuWeU();
        if (this.f47227hKqkFVOX == null) {
            this.f47227hKqkFVOX = new Object[16];
        }
        int i = -(iM44387qkFVOXoB + 1);
        if (i >= 16) {
            return m44386RSAaYbLdHgwGP().put(comparable, obj);
        }
        if (this.f47224EcrQTnpuWeUz == 16) {
            zzgx zzgxVar = (zzgx) this.f47227hKqkFVOX[15];
            this.f47224EcrQTnpuWeUz = 15;
            m44386RSAaYbLdHgwGP().put(zzgxVar.m44376RSAaYb(), zzgxVar.getValue());
        }
        Object[] objArr = this.f47227hKqkFVOX;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f47227hKqkFVOX[i] = new zzgx(this, comparable, obj);
        this.f47224EcrQTnpuWeUz++;
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map.Entry m44391qkFVOXoBRSAaY(int i) {
        if (i < this.f47224EcrQTnpuWeUz) {
            return (zzgx) this.f47227hKqkFVOX[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public /* synthetic */ zzhb(zzha zzhaVar) {
        Map map = Collections.EMPTY_MAP;
        this.f47222VOXoBRSAa = map;
        this.f47226jtfZsNJMlC = map;
    }
}
