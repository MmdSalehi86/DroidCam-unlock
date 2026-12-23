package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1136r extends AbstractC1946sNJMlCixm implements InterfaceC0755id, J.qkFVOXoBRSAaY, RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final C1136r f19933RSAaY = new C1136r(new int[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f19934VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f19935EcrQTnpuWeUz;

    public C1136r(int[] iArr, int i, boolean z) {
        super(z);
        this.f19935EcrQTnpuWeUz = iArr;
        this.f19934VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static C1136r m21280qkFVOXoB() {
        return f19933RSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m21281zyhKq(int i) {
        if (i < 0 || i >= this.f19934VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m21282zyhKqkFVOX(i));
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private String m21282zyhKqkFVOX(int i) {
        return "Index:" + i + ", Size:" + this.f19934VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m24209ixm();
        J.m17741zyhKqkFVOX(collection);
        if (!(collection instanceof C1136r)) {
            return super.addAll(collection);
        }
        C1136r c1136r = (C1136r) collection;
        int i = c1136r.f19934VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f19934VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f19935EcrQTnpuWeUz;
        if (i3 > iArr.length) {
            this.f19935EcrQTnpuWeUz = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(c1136r.f19935EcrQTnpuWeUz, 0, this.f19935EcrQTnpuWeUz, this.f19934VOXoBRSAa, c1136r.f19934VOXoBRSAa);
        this.f19934VOXoBRSAa = i3;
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
        if (!(obj instanceof C1136r)) {
            return super.equals(obj);
        }
        C1136r c1136r = (C1136r) obj;
        if (this.f19934VOXoBRSAa != c1136r.f19934VOXoBRSAa) {
            return false;
        }
        int[] iArr = c1136r.f19935EcrQTnpuWeUz;
        for (int i = 0; i < this.f19934VOXoBRSAa; i++) {
            if (this.f19935EcrQTnpuWeUz[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f19934VOXoBRSAa; i2++) {
            i = (i * 31) + this.f19935EcrQTnpuWeUz[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f19935EcrQTnpuWeUz[i] == iIntValue) {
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
        int[] iArr = this.f19935EcrQTnpuWeUz;
        System.arraycopy(iArr, i2, iArr, i, this.f19934VOXoBRSAa - i2);
        this.f19934VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f19934VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m21283DjtfZs(int i, int i2) {
        int i3;
        m24209ixm();
        if (i < 0 || i > (i3 = this.f19934VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m21282zyhKqkFVOX(i));
        }
        int[] iArr = this.f19935EcrQTnpuWeUz;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f19935EcrQTnpuWeUz, i, iArr2, i + 1, this.f19934VOXoBRSAa - i);
            this.f19935EcrQTnpuWeUz = iArr2;
        }
        this.f19935EcrQTnpuWeUz[i] = i2;
        this.f19934VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Integer num) {
        m21283DjtfZs(i, num.intValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m21285EcrQTnpuWeU(int i) {
        m21281zyhKq(i);
        return this.f19935EcrQTnpuWeUz[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer set(int i, Integer num) {
        return Integer.valueOf(m21288ixm(i, num.intValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer get(int i) {
        return Integer.valueOf(m21285EcrQTnpuWeU(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int m21288ixm(int i, int i2) {
        m24209ixm();
        m21281zyhKq(i);
        int[] iArr = this.f19935EcrQTnpuWeUz;
        int i3 = iArr[i];
        iArr[i] = i2;
        return i3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m21290qkFVOXoBRSAaY(num.intValue());
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m21290qkFVOXoBRSAaY(int i) {
        m24209ixm();
        int i2 = this.f19934VOXoBRSAa;
        int[] iArr = this.f19935EcrQTnpuWeUz;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f19935EcrQTnpuWeUz = iArr2;
        }
        int[] iArr3 = this.f19935EcrQTnpuWeUz;
        int i3 = this.f19934VOXoBRSAa;
        this.f19934VOXoBRSAa = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer remove(int i) {
        m24209ixm();
        m21281zyhKq(i);
        int[] iArr = this.f19935EcrQTnpuWeUz;
        int i2 = iArr[i];
        int i3 = this.f19934VOXoBRSAa;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f19934VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public J.qkFVOXoBRSAaY mo17745oBRSAaY(int i) {
        if (i >= this.f19934VOXoBRSAa) {
            return new C1136r(Arrays.copyOf(this.f19935EcrQTnpuWeUz, i), this.f19934VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }
}
