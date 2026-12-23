package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class P3 extends AbstractC1946sNJMlCixm implements InterfaceC0755id, J.puWeUzyhK, RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final P3 f17475RSAaY = new P3(new long[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f17476VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long[] f17477EcrQTnpuWeUz;

    public P3(long[] jArr, int i, boolean z) {
        super(z);
        this.f17477EcrQTnpuWeUz = jArr;
        this.f17476VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static P3 m18406qkFVOXoB() {
        return f17475RSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m18407zyhKq(int i) {
        if (i < 0 || i >= this.f17476VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m18408zyhKqkFVOX(i));
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private String m18408zyhKqkFVOX(int i) {
        return "Index:" + i + ", Size:" + this.f17476VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m24209ixm();
        J.m17741zyhKqkFVOX(collection);
        if (!(collection instanceof P3)) {
            return super.addAll(collection);
        }
        P3 p3 = (P3) collection;
        int i = p3.f17476VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f17476VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f17477EcrQTnpuWeUz;
        if (i3 > jArr.length) {
            this.f17477EcrQTnpuWeUz = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(p3.f17477EcrQTnpuWeUz, 0, this.f17477EcrQTnpuWeUz, this.f17476VOXoBRSAa, p3.f17476VOXoBRSAa);
        this.f17476VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P3)) {
            return super.equals(obj);
        }
        P3 p3 = (P3) obj;
        if (this.f17476VOXoBRSAa != p3.f17476VOXoBRSAa) {
            return false;
        }
        long[] jArr = p3.f17477EcrQTnpuWeUz;
        for (int i = 0; i < this.f17476VOXoBRSAa; i++) {
            if (this.f17477EcrQTnpuWeUz[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17742jtfZsNJMlC = 1;
        for (int i = 0; i < this.f17476VOXoBRSAa; i++) {
            iM17742jtfZsNJMlC = (iM17742jtfZsNJMlC * 31) + J.m17742jtfZsNJMlC(this.f17477EcrQTnpuWeUz[i]);
        }
        return iM17742jtfZsNJMlC;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f17477EcrQTnpuWeUz[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        m24209ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f17477EcrQTnpuWeUz;
        System.arraycopy(jArr, i2, jArr, i, this.f17476VOXoBRSAa - i2);
        this.f17476VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f17476VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m18409DjtfZs(long j) {
        m24209ixm();
        int i = this.f17476VOXoBRSAa;
        long[] jArr = this.f17477EcrQTnpuWeUz;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f17477EcrQTnpuWeUz = jArr2;
        }
        long[] jArr3 = this.f17477EcrQTnpuWeUz;
        int i2 = this.f17476VOXoBRSAa;
        this.f17476VOXoBRSAa = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Long l) {
        m18416qkFVOXoBRSAaY(i, l.longValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long m18411EcrQTnpuWeU(int i) {
        m18407zyhKq(i);
        return this.f17477EcrQTnpuWeUz[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Long set(int i, Long l) {
        return Long.valueOf(m18414ixm(i, l.longValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Long get(int i) {
        return Long.valueOf(m18411EcrQTnpuWeU(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long m18414ixm(int i, long j) {
        m24209ixm();
        m18407zyhKq(i);
        long[] jArr = this.f17477EcrQTnpuWeUz;
        long j2 = jArr[i];
        jArr[i] = j;
        return j2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Long l) {
        m18409DjtfZs(l.longValue());
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m18416qkFVOXoBRSAaY(int i, long j) {
        int i2;
        m24209ixm();
        if (i < 0 || i > (i2 = this.f17476VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m18408zyhKqkFVOX(i));
        }
        long[] jArr = this.f17477EcrQTnpuWeUz;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f17477EcrQTnpuWeUz, i, jArr2, i + 1, this.f17476VOXoBRSAa - i);
            this.f17477EcrQTnpuWeUz = jArr2;
        }
        this.f17477EcrQTnpuWeUz[i] = j;
        this.f17476VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Long remove(int i) {
        m24209ixm();
        m18407zyhKq(i);
        long[] jArr = this.f17477EcrQTnpuWeUz;
        long j = jArr[i];
        int i2 = this.f17476VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f17476VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public J.puWeUzyhK mo17745oBRSAaY(int i) {
        if (i >= this.f17476VOXoBRSAa) {
            return new P3(Arrays.copyOf(this.f17477EcrQTnpuWeUz, i), this.f17476VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }
}
