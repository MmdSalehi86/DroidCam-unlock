package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class zzod extends AbstractMap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Map f46699VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f46700RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f46701EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public volatile zzoc f46702LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Map f46703jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Object[] f46704hKqkFVOX;

    private zzod() {
        Map map = Collections.EMPTY_MAP;
        this.f46699VOXoBRSAa = map;
        this.f46703jtfZsNJMlC = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m43568puWeUzyhK();
        if (this.f46701EcrQTnpuWeUz != 0) {
            this.f46704hKqkFVOX = null;
            this.f46701EcrQTnpuWeUz = 0;
        }
        if (this.f46699VOXoBRSAa.isEmpty()) {
            return;
        }
        this.f46699VOXoBRSAa.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m43570zyhKq(comparable) >= 0 || this.f46699VOXoBRSAa.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f46702LdHgwGPDjtfZsNJM == null) {
            this.f46702LdHgwGPDjtfZsNJM = new zzoc(this, null);
        }
        return this.f46702LdHgwGPDjtfZsNJM;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzod)) {
            return super.equals(obj);
        }
        zzod zzodVar = (zzod) obj;
        int size = size();
        if (size != zzodVar.size()) {
            return false;
        }
        int i = this.f46701EcrQTnpuWeUz;
        if (i != zzodVar.f46701EcrQTnpuWeUz) {
            return entrySet().equals(zzodVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!m43561RSAaYb(i2).equals(zzodVar.m43561RSAaYb(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.f46699VOXoBRSAa.equals(zzodVar.f46699VOXoBRSAa);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM43570zyhKq = m43570zyhKq(comparable);
        return iM43570zyhKq >= 0 ? ((zzoa) this.f46704hKqkFVOX[iM43570zyhKq]).getValue() : this.f46699VOXoBRSAa.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.f46701EcrQTnpuWeUz;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.f46704hKqkFVOX[i2].hashCode();
        }
        return this.f46699VOXoBRSAa.size() > 0 ? iHashCode + this.f46699VOXoBRSAa.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m43568puWeUzyhK();
        Comparable comparable = (Comparable) obj;
        int iM43570zyhKq = m43570zyhKq(comparable);
        if (iM43570zyhKq >= 0) {
            return m43572qkFVOXoBRSAaY(iM43570zyhKq);
        }
        if (this.f46699VOXoBRSAa.isEmpty()) {
            return null;
        }
        return this.f46699VOXoBRSAa.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f46701EcrQTnpuWeUz + this.f46699VOXoBRSAa.size();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m43560EcrQTnpuWeUzy() {
        return this.f46700RSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map.Entry m43561RSAaYb(int i) {
        if (i < this.f46701EcrQTnpuWeUz) {
            return (zzoa) this.f46704hKqkFVOX[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ int m43562fZsNJMl() {
        return this.f46701EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final SortedMap m43563EcrQTnpuWeU() {
        m43568puWeUzyhK();
        if (this.f46699VOXoBRSAa.isEmpty() && !(this.f46699VOXoBRSAa instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f46699VOXoBRSAa = treeMap;
            this.f46703jtfZsNJMlC = treeMap.descendingMap();
        }
        return (SortedMap) this.f46699VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ Object[] m43564lCixm() {
        return this.f46704hKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m43568puWeUzyhK() {
        if (this.f46700RSAaY) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Object m43572qkFVOXoBRSAaY(int i) {
        m43568puWeUzyhK();
        Object value = ((zzoa) this.f46704hKqkFVOX[i]).getValue();
        Object[] objArr = this.f46704hKqkFVOX;
        System.arraycopy(objArr, i + 1, objArr, i, (this.f46701EcrQTnpuWeUz - i) - 1);
        this.f46701EcrQTnpuWeUz--;
        if (!this.f46699VOXoBRSAa.isEmpty()) {
            Iterator it = m43563EcrQTnpuWeU().entrySet().iterator();
            Object[] objArr2 = this.f46704hKqkFVOX;
            int i2 = this.f46701EcrQTnpuWeUz;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzoa(this, (Comparable) entry.getKey(), entry.getValue());
            this.f46701EcrQTnpuWeUz++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m43567ixm() {
        return this.f46701EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo43555zyhKqkFVOX() {
        if (this.f46700RSAaY) {
            return;
        }
        this.f46699VOXoBRSAa = this.f46699VOXoBRSAa.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f46699VOXoBRSAa);
        this.f46703jtfZsNJMlC = this.f46703jtfZsNJMlC.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f46703jtfZsNJMlC);
        this.f46700RSAaY = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ Map m43569YbLdHgwGPDjtfZsN() {
        return this.f46699VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m43570zyhKq(Comparable comparable) {
        int i = this.f46701EcrQTnpuWeUz;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((zzoa) this.f46704hKqkFVOX[i2]).m43558RSAaYb());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((zzoa) this.f46704hKqkFVOX[i4]).m43558RSAaYb());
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
        m43568puWeUzyhK();
        int iM43570zyhKq = m43570zyhKq(comparable);
        if (iM43570zyhKq >= 0) {
            return ((zzoa) this.f46704hKqkFVOX[iM43570zyhKq]).setValue(obj);
        }
        m43568puWeUzyhK();
        if (this.f46704hKqkFVOX == null) {
            this.f46704hKqkFVOX = new Object[16];
        }
        int i = -(iM43570zyhKq + 1);
        if (i >= 16) {
            return m43563EcrQTnpuWeU().put(comparable, obj);
        }
        if (this.f46701EcrQTnpuWeUz == 16) {
            zzoa zzoaVar = (zzoa) this.f46704hKqkFVOX[15];
            this.f46701EcrQTnpuWeUz = 15;
            m43563EcrQTnpuWeU().put(zzoaVar.m43558RSAaYb(), zzoaVar.getValue());
        }
        Object[] objArr = this.f46704hKqkFVOX;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.f46704hKqkFVOX[i] = new zzoa(this, comparable, obj);
        this.f46701EcrQTnpuWeUz++;
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Iterable m43573oBRSAaY() {
        return this.f46699VOXoBRSAa.isEmpty() ? Collections.EMPTY_SET : this.f46699VOXoBRSAa.entrySet();
    }

    public /* synthetic */ zzod(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f46699VOXoBRSAa = map;
        this.f46703jtfZsNJMlC = map;
    }
}
