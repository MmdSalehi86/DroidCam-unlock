package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class zzign extends AbstractMap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Map f43567VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f43568RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f43569EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public volatile zzigm f43570LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Map f43571jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object[] f43572hKqkFVOX;

    private zzign() {
        Map map = Collections.EMPTY_MAP;
        this.f43567VOXoBRSAa = map;
        this.f43571jtfZsNJMlC = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m39810puWeUzyhK();
        if (this.f43569EcrQTnpuWeUz != 0) {
            this.f43572hKqkFVOX = null;
            this.f43569EcrQTnpuWeUz = 0;
        }
        if (this.f43567VOXoBRSAa.isEmpty()) {
            return;
        }
        this.f43567VOXoBRSAa.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m39812zyhKq(comparable) >= 0 || this.f43567VOXoBRSAa.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f43570LdHgwGPDjtfZsNJM == null) {
            this.f43570LdHgwGPDjtfZsNJM = new zzigm(this, null);
        }
        return this.f43570LdHgwGPDjtfZsNJM;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzign)) {
            return super.equals(obj);
        }
        zzign zzignVar = (zzign) obj;
        int size = size();
        if (size != zzignVar.size()) {
            return false;
        }
        int i = this.f43569EcrQTnpuWeUz;
        if (i != zzignVar.f43569EcrQTnpuWeUz) {
            return entrySet().equals(zzignVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!m39803RSAaYb(i2).equals(zzignVar.m39803RSAaYb(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.f43567VOXoBRSAa.equals(zzignVar.f43567VOXoBRSAa);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM39812zyhKq = m39812zyhKq(comparable);
        return iM39812zyhKq >= 0 ? ((zzigk) this.f43572hKqkFVOX[iM39812zyhKq]).getValue() : this.f43567VOXoBRSAa.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f43569EcrQTnpuWeUz;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f43572hKqkFVOX[i2].hashCode();
        }
        return this.f43567VOXoBRSAa.size() > 0 ? iHashCode + this.f43567VOXoBRSAa.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m39810puWeUzyhK();
        Comparable comparable = (Comparable) obj;
        int iM39812zyhKq = m39812zyhKq(comparable);
        if (iM39812zyhKq >= 0) {
            return m39814qkFVOXoBRSAaY(iM39812zyhKq);
        }
        if (this.f43567VOXoBRSAa.isEmpty()) {
            return null;
        }
        return this.f43567VOXoBRSAa.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f43569EcrQTnpuWeUz + this.f43567VOXoBRSAa.size();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m39802EcrQTnpuWeUzy() {
        return this.f43568RSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map.Entry m39803RSAaYb(int i) {
        if (i < this.f43569EcrQTnpuWeUz) {
            return (zzigk) this.f43572hKqkFVOX[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ int m39804fZsNJMl() {
        return this.f43569EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final SortedMap m39805EcrQTnpuWeU() {
        m39810puWeUzyhK();
        if (this.f43567VOXoBRSAa.isEmpty() && !(this.f43567VOXoBRSAa instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f43567VOXoBRSAa = treeMap;
            this.f43571jtfZsNJMlC = treeMap.descendingMap();
        }
        return (SortedMap) this.f43567VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ Object[] m39806lCixm() {
        return this.f43572hKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m39810puWeUzyhK() {
        if (this.f43568RSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object m39814qkFVOXoBRSAaY(int i) {
        m39810puWeUzyhK();
        Object value = ((zzigk) this.f43572hKqkFVOX[i]).getValue();
        Object[] objArr = this.f43572hKqkFVOX;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f43569EcrQTnpuWeUz - i) - 1);
        this.f43569EcrQTnpuWeUz--;
        if (!this.f43567VOXoBRSAa.isEmpty()) {
            Iterator it = m39805EcrQTnpuWeU().entrySet().iterator();
            Object[] objArr2 = this.f43572hKqkFVOX;
            int i2 = this.f43569EcrQTnpuWeUz;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzigk(this, (Comparable) entry.getKey(), entry.getValue());
            this.f43569EcrQTnpuWeUz++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m39809ixm() {
        return this.f43569EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo39798zyhKqkFVOX() {
        if (this.f43568RSAaY) {
            return;
        }
        this.f43567VOXoBRSAa = this.f43567VOXoBRSAa.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f43567VOXoBRSAa);
        this.f43571jtfZsNJMlC = this.f43571jtfZsNJMlC.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f43571jtfZsNJMlC);
        this.f43568RSAaY = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ Map m39811YbLdHgwGPDjtfZsN() {
        return this.f43567VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m39812zyhKq(Comparable comparable) {
        int i = this.f43569EcrQTnpuWeUz;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((zzigk) this.f43572hKqkFVOX[i2]).m39800RSAaYb());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((zzigk) this.f43572hKqkFVOX[i4]).m39800RSAaYb());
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

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m39810puWeUzyhK();
        int iM39812zyhKq = m39812zyhKq(comparable);
        if (iM39812zyhKq >= 0) {
            return ((zzigk) this.f43572hKqkFVOX[iM39812zyhKq]).setValue(obj);
        }
        m39810puWeUzyhK();
        if (this.f43572hKqkFVOX == null) {
            this.f43572hKqkFVOX = new Object[16];
        }
        int i = -(iM39812zyhKq + 1);
        if (i >= 16) {
            return m39805EcrQTnpuWeU().put(comparable, obj);
        }
        if (this.f43569EcrQTnpuWeUz == 16) {
            zzigk zzigkVar = (zzigk) this.f43572hKqkFVOX[15];
            this.f43569EcrQTnpuWeUz = 15;
            m39805EcrQTnpuWeU().put(zzigkVar.m39800RSAaYb(), zzigkVar.getValue());
        }
        Object[] objArr = this.f43572hKqkFVOX;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f43572hKqkFVOX[i] = new zzigk(this, comparable, obj);
        this.f43569EcrQTnpuWeUz++;
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Iterable m39815oBRSAaY() {
        return this.f43567VOXoBRSAa.isEmpty() ? Collections.EMPTY_SET : this.f43567VOXoBRSAa.entrySet();
    }

    public /* synthetic */ zzign(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f43567VOXoBRSAa = map;
        this.f43571jtfZsNJMlC = map;
    }
}
