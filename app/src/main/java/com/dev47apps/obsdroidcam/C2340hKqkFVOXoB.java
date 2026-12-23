package com.dev47apps.obsdroidcam;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㪃ï㑂ÝᄵhㄟôፘK㪜Ï㜚ÂⰗq㙢Í㾡kᝥF㛭V㦘ç㬸O㮺Õ㧸Ø㛾XᐓÞዩö㥿Ò㳂ä㥐o㡞Bᛕí㔣ü㸢ÎṒÔ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2340hKqkFVOXoB extends AbstractC1946sNJMlCixm implements InterfaceC0755id, J.zyhKqkFVOX, RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final C2340hKqkFVOXoB f23100RSAaY = new C2340hKqkFVOXoB(new boolean[0], 0, false);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f23101VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean[] f23102EcrQTnpuWeUz;

    public C2340hKqkFVOXoB(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f23102EcrQTnpuWeUz = zArr;
        this.f23101VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static C2340hKqkFVOXoB m25550qkFVOXoB() {
        return f23100RSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m24209ixm();
        J.m17741zyhKqkFVOX(collection);
        if (!(collection instanceof C2340hKqkFVOXoB)) {
            return super.addAll(collection);
        }
        C2340hKqkFVOXoB c2340hKqkFVOXoB = (C2340hKqkFVOXoB) collection;
        int i = c2340hKqkFVOXoB.f23101VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f23101VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        if (i3 > zArr.length) {
            this.f23102EcrQTnpuWeUz = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(c2340hKqkFVOXoB.f23102EcrQTnpuWeUz, 0, this.f23102EcrQTnpuWeUz, this.f23101VOXoBRSAa, c2340hKqkFVOXoB.f23101VOXoBRSAa);
        this.f23101VOXoBRSAa = i3;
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
        if (!(obj instanceof C2340hKqkFVOXoB)) {
            return super.equals(obj);
        }
        C2340hKqkFVOXoB c2340hKqkFVOXoB = (C2340hKqkFVOXoB) obj;
        if (this.f23101VOXoBRSAa != c2340hKqkFVOXoB.f23101VOXoBRSAa) {
            return false;
        }
        boolean[] zArr = c2340hKqkFVOXoB.f23102EcrQTnpuWeUz;
        for (int i = 0; i < this.f23101VOXoBRSAa; i++) {
            if (this.f23102EcrQTnpuWeUz[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM17739ixm = 1;
        for (int i = 0; i < this.f23101VOXoBRSAa; i++) {
            iM17739ixm = (iM17739ixm * 31) + J.m17739ixm(this.f23102EcrQTnpuWeUz[i]);
        }
        return iM17739ixm;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f23102EcrQTnpuWeUz[i] == zBooleanValue) {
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
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        System.arraycopy(zArr, i2, zArr, i, this.f23101VOXoBRSAa - i2);
        this.f23101VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f23101VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m25551DjtfZs(boolean z) {
        m24209ixm();
        int i = this.f23101VOXoBRSAa;
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f23102EcrQTnpuWeUz = zArr2;
        }
        boolean[] zArr3 = this.f23102EcrQTnpuWeUz;
        int i2 = this.f23101VOXoBRSAa;
        this.f23101VOXoBRSAa = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Boolean bool) {
        m25559qkFVOXoBRSAaY(i, bool.booleanValue());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m25553EcrQTnpuWeU(int i) {
        m25557zyhKq(i);
        return this.f23102EcrQTnpuWeUz[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Boolean set(int i, Boolean bool) {
        return Boolean.valueOf(m25556ixm(i, bool.booleanValue()));
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Boolean get(int i) {
        return Boolean.valueOf(m25553EcrQTnpuWeU(i));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m25556ixm(int i, boolean z) {
        m24209ixm();
        m25557zyhKq(i);
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        boolean z2 = zArr[i];
        zArr[i] = z;
        return z2;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m25557zyhKq(int i) {
        if (i < 0 || i >= this.f23101VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m25561zyhKqkFVOX(i));
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m25551DjtfZs(bool.booleanValue());
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m25559qkFVOXoBRSAaY(int i, boolean z) {
        int i2;
        m24209ixm();
        if (i < 0 || i > (i2 = this.f23101VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m25561zyhKqkFVOX(i));
        }
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f23102EcrQTnpuWeUz, i, zArr2, i + 1, this.f23101VOXoBRSAa - i);
            this.f23102EcrQTnpuWeUz = zArr2;
        }
        this.f23102EcrQTnpuWeUz[i] = z;
        this.f23101VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1946sNJMlCixm, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Boolean remove(int i) {
        m24209ixm();
        m25557zyhKq(i);
        boolean[] zArr = this.f23102EcrQTnpuWeUz;
        boolean z = zArr[i];
        int i2 = this.f23101VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f23101VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final String m25561zyhKqkFVOX(int i) {
        return "Index:" + i + ", Size:" + this.f23101VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.J.lCixm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public J.zyhKqkFVOX mo17745oBRSAaY(int i) {
        if (i >= this.f23101VOXoBRSAa) {
            return new C2340hKqkFVOXoB(Arrays.copyOf(this.f23102EcrQTnpuWeUz, i), this.f23101VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }
}
