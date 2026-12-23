package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㦕NᑑJ㓨ÀᑂðᯏM㮐éᓋúⵌlぽþᯜùⱢòᆽÿ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class NJMl extends AbstractC1946sNJMlCixm implements InterfaceC0755id, RandomAccess, J.EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final NJMl f23062RSAaY = new NJMl(new double[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f23063VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public double[] f23064EcrQTnpuWeUz;

    public NJMl(double[] dArr, int i, boolean z) {
        super(z);
        this.f23064EcrQTnpuWeUz = dArr;
        this.f23063VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static NJMl m25506qkFVOXoB() {
        return f23062RSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m25507zyhKq(int i) {
        if (i < 0 || i >= this.f23063VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m25508zyhKqkFVOX(i));
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private String m25508zyhKqkFVOX(int i) {
        return "Index:" + i + ", Size:" + this.f23063VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m24209ixm();
        J.m17741zyhKqkFVOX(collection);
        if (!(collection instanceof NJMl)) {
            return super.addAll(collection);
        }
        NJMl nJMl = (NJMl) collection;
        int i = nJMl.f23063VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f23063VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f23064EcrQTnpuWeUz;
        if (i3 > dArr.length) {
            this.f23064EcrQTnpuWeUz = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(nJMl.f23064EcrQTnpuWeUz, 0, this.f23064EcrQTnpuWeUz, this.f23063VOXoBRSAa, nJMl.f23063VOXoBRSAa);
        this.f23063VOXoBRSAa = i3;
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
        if (!(obj instanceof NJMl)) {
            return super.equals(obj);
        }
        NJMl nJMl = (NJMl) obj;
        if (this.f23063VOXoBRSAa != nJMl.f23063VOXoBRSAa) {
            return false;
        }
        double[] dArr = nJMl.f23064EcrQTnpuWeUz;
        for (int i = 0; i < this.f23063VOXoBRSAa; i++) {
            if (Double.doubleToLongBits(this.f23064EcrQTnpuWeUz[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17742jtfZsNJMlC = 1;
        for (int i = 0; i < this.f23063VOXoBRSAa; i++) {
            iM17742jtfZsNJMlC = (iM17742jtfZsNJMlC * 31) + J.m17742jtfZsNJMlC(Double.doubleToLongBits(this.f23064EcrQTnpuWeUz[i]));
        }
        return iM17742jtfZsNJMlC;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f23064EcrQTnpuWeUz[i] == dDoubleValue) {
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
        double[] dArr = this.f23064EcrQTnpuWeUz;
        System.arraycopy(dArr, i2, dArr, i, this.f23063VOXoBRSAa - i2);
        this.f23063VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f23063VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m25509DjtfZs(int i, double d) {
        int i2;
        m24209ixm();
        if (i < 0 || i > (i2 = this.f23063VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m25508zyhKqkFVOX(i));
        }
        double[] dArr = this.f23064EcrQTnpuWeUz;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f23064EcrQTnpuWeUz, i, dArr2, i + 1, this.f23063VOXoBRSAa - i);
            this.f23064EcrQTnpuWeUz = dArr2;
        }
        this.f23064EcrQTnpuWeUz[i] = d;
        this.f23063VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Double d) {
        m25509DjtfZs(i, d.doubleValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public double m25511EcrQTnpuWeU(int i) {
        m25507zyhKq(i);
        return this.f23064EcrQTnpuWeUz[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Double set(int i, Double d) {
        return Double.valueOf(m25514ixm(i, d.doubleValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Double get(int i) {
        return Double.valueOf(m25511EcrQTnpuWeU(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public double m25514ixm(int i, double d) {
        m24209ixm();
        m25507zyhKq(i);
        double[] dArr = this.f23064EcrQTnpuWeUz;
        double d2 = dArr[i];
        dArr[i] = d;
        return d2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Double d) {
        m25516qkFVOXoBRSAaY(d.doubleValue());
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m25516qkFVOXoBRSAaY(double d) {
        m24209ixm();
        int i = this.f23063VOXoBRSAa;
        double[] dArr = this.f23064EcrQTnpuWeUz;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f23064EcrQTnpuWeUz = dArr2;
        }
        double[] dArr3 = this.f23064EcrQTnpuWeUz;
        int i2 = this.f23063VOXoBRSAa;
        this.f23063VOXoBRSAa = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Double remove(int i) {
        m24209ixm();
        m25507zyhKq(i);
        double[] dArr = this.f23064EcrQTnpuWeUz;
        double d = dArr[i];
        int i2 = this.f23063VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f23063VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public J.EcrQTnpuWeUzy mo17745oBRSAaY(int i) {
        if (i >= this.f23063VOXoBRSAa) {
            return new NJMl(Arrays.copyOf(this.f23064EcrQTnpuWeUz, i), this.f23063VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }
}
