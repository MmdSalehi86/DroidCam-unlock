package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㜹í㿕ü㝣ÎᒠÔ㺚ýჴRᴂSḅAታÑ㓺a㖶ê㜬ã㞆æΊY㥷ÐⲂbㆿÓᮖL㭷d㙲H㩑ì㯥gᔦwᠰáᘰG㲜PᤝDᐶjⲍÇ㕪t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2204RSAaYbLdHgwGPDjt extends AbstractC1946sNJMlCixm implements InterfaceC0755id, RandomAccess, J.jtfZsNJMlC {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final C2204RSAaYbLdHgwGPDjt f22902RSAaY = new C2204RSAaYbLdHgwGPDjt(new float[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f22903VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float[] f22904EcrQTnpuWeUz;

    public C2204RSAaYbLdHgwGPDjt(float[] fArr, int i, boolean z) {
        super(z);
        this.f22904EcrQTnpuWeUz = fArr;
        this.f22903VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static C2204RSAaYbLdHgwGPDjt m25285qkFVOXoB() {
        return f22902RSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m25286zyhKq(int i) {
        if (i < 0 || i >= this.f22903VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m25287zyhKqkFVOX(i));
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private String m25287zyhKqkFVOX(int i) {
        return "Index:" + i + ", Size:" + this.f22903VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m24209ixm();
        J.m17741zyhKqkFVOX(collection);
        if (!(collection instanceof C2204RSAaYbLdHgwGPDjt)) {
            return super.addAll(collection);
        }
        C2204RSAaYbLdHgwGPDjt c2204RSAaYbLdHgwGPDjt = (C2204RSAaYbLdHgwGPDjt) collection;
        int i = c2204RSAaYbLdHgwGPDjt.f22903VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22903VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f22904EcrQTnpuWeUz;
        if (i3 > fArr.length) {
            this.f22904EcrQTnpuWeUz = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(c2204RSAaYbLdHgwGPDjt.f22904EcrQTnpuWeUz, 0, this.f22904EcrQTnpuWeUz, this.f22903VOXoBRSAa, c2204RSAaYbLdHgwGPDjt.f22903VOXoBRSAa);
        this.f22903VOXoBRSAa = i3;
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
        if (!(obj instanceof C2204RSAaYbLdHgwGPDjt)) {
            return super.equals(obj);
        }
        C2204RSAaYbLdHgwGPDjt c2204RSAaYbLdHgwGPDjt = (C2204RSAaYbLdHgwGPDjt) obj;
        if (this.f22903VOXoBRSAa != c2204RSAaYbLdHgwGPDjt.f22903VOXoBRSAa) {
            return false;
        }
        float[] fArr = c2204RSAaYbLdHgwGPDjt.f22904EcrQTnpuWeUz;
        for (int i = 0; i < this.f22903VOXoBRSAa; i++) {
            if (Float.floatToIntBits(this.f22904EcrQTnpuWeUz[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f22903VOXoBRSAa; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f22904EcrQTnpuWeUz[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f22904EcrQTnpuWeUz[i] == fFloatValue) {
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
        float[] fArr = this.f22904EcrQTnpuWeUz;
        System.arraycopy(fArr, i2, fArr, i, this.f22903VOXoBRSAa - i2);
        this.f22903VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f22903VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m25288DjtfZs(int i, float f) {
        int i2;
        m24209ixm();
        if (i < 0 || i > (i2 = this.f22903VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m25287zyhKqkFVOX(i));
        }
        float[] fArr = this.f22904EcrQTnpuWeUz;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f22904EcrQTnpuWeUz, i, fArr2, i + 1, this.f22903VOXoBRSAa - i);
            this.f22904EcrQTnpuWeUz = fArr2;
        }
        this.f22904EcrQTnpuWeUz[i] = f;
        this.f22903VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Float f) {
        m25288DjtfZs(i, f.floatValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float m25290EcrQTnpuWeU(int i) {
        m25286zyhKq(i);
        return this.f22904EcrQTnpuWeUz[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float set(int i, Float f) {
        return Float.valueOf(m25293ixm(i, f.floatValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float get(int i) {
        return Float.valueOf(m25290EcrQTnpuWeU(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float m25293ixm(int i, float f) {
        m24209ixm();
        m25286zyhKq(i);
        float[] fArr = this.f22904EcrQTnpuWeUz;
        float f2 = fArr[i];
        fArr[i] = f;
        return f2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Float f) {
        m25295qkFVOXoBRSAaY(f.floatValue());
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m25295qkFVOXoBRSAaY(float f) {
        m24209ixm();
        int i = this.f22903VOXoBRSAa;
        float[] fArr = this.f22904EcrQTnpuWeUz;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f22904EcrQTnpuWeUz = fArr2;
        }
        float[] fArr3 = this.f22904EcrQTnpuWeUz;
        int i2 = this.f22903VOXoBRSAa;
        this.f22903VOXoBRSAa = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Float remove(int i) {
        m24209ixm();
        m25286zyhKq(i);
        float[] fArr = this.f22904EcrQTnpuWeUz;
        float f = fArr[i];
        int i2 = this.f22903VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f22903VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public J.jtfZsNJMlC mo17745oBRSAaY(int i) {
        if (i >= this.f22903VOXoBRSAa) {
            return new C2204RSAaYbLdHgwGPDjt(Arrays.copyOf(this.f22904EcrQTnpuWeUz, i), this.f22903VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }
}
