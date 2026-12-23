package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzfh extends zzds implements RandomAccess, zzfk {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f47145RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzfh f47146LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47147VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f47148EcrQTnpuWeUz;

    static {
        int[] iArr = new int[0];
        f47145RSAaY = iArr;
        f47146LdHgwGPDjtfZsNJM = new zzfh(iArr, 0, false);
    }

    public zzfh() {
        this(f47145RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m44250qkFVOXoB(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzfh m44251jtfZsNJMlC() {
        return f47146LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47147VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44255zyhKq(i));
        }
        int i3 = i + 1;
        int[] iArr = this.f47148EcrQTnpuWeUz;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[m44250qkFVOXoB(length)];
            System.arraycopy(this.f47148EcrQTnpuWeUz, 0, iArr2, 0, i);
            System.arraycopy(this.f47148EcrQTnpuWeUz, i, iArr2, i3, this.f47147VOXoBRSAa - i);
            this.f47148EcrQTnpuWeUz = iArr2;
        }
        this.f47148EcrQTnpuWeUz[i] = iIntValue;
        this.f47147VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m44070ixm();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzfh)) {
            return super.addAll(collection);
        }
        zzfh zzfhVar = (zzfh) collection;
        int i = zzfhVar.f47147VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f47147VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f47148EcrQTnpuWeUz;
        if (i3 > iArr.length) {
            this.f47148EcrQTnpuWeUz = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(zzfhVar.f47148EcrQTnpuWeUz, 0, this.f47148EcrQTnpuWeUz, this.f47147VOXoBRSAa, zzfhVar.f47147VOXoBRSAa);
        this.f47147VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfh)) {
            return super.equals(obj);
        }
        zzfh zzfhVar = (zzfh) obj;
        if (this.f47147VOXoBRSAa != zzfhVar.f47147VOXoBRSAa) {
            return false;
        }
        int[] iArr = zzfhVar.f47148EcrQTnpuWeUz;
        for (int i = 0; i < this.f47147VOXoBRSAa; i++) {
            if (this.f47148EcrQTnpuWeUz[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m44254RSAaYbLdHgwGP(i);
        return Integer.valueOf(this.f47148EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f47147VOXoBRSAa; i2++) {
            i = (i * 31) + this.f47148EcrQTnpuWeUz[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f47147VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f47148EcrQTnpuWeUz[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m44070ixm();
        m44254RSAaYbLdHgwGP(i);
        int[] iArr = this.f47148EcrQTnpuWeUz;
        int i2 = iArr[i];
        int i3 = this.f47147VOXoBRSAa;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f47147VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m44070ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f47148EcrQTnpuWeUz;
        System.arraycopy(iArr, i2, iArr, i, this.f47147VOXoBRSAa - i2);
        this.f47147VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m44070ixm();
        m44254RSAaYbLdHgwGP(i);
        int[] iArr = this.f47148EcrQTnpuWeUz;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47147VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m44252DjtfZs(int i) {
        int length = this.f47148EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f47148EcrQTnpuWeUz = new int[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m44250qkFVOXoB(length);
        }
        this.f47148EcrQTnpuWeUz = Arrays.copyOf(this.f47148EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m44253RSAaYb(int i) {
        m44254RSAaYbLdHgwGP(i);
        return this.f47148EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47147VOXoBRSAa) {
            return new zzfh(i == 0 ? f47145RSAaY : Arrays.copyOf(this.f47148EcrQTnpuWeUz, i), this.f47147VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m44254RSAaYbLdHgwGP(int i) {
        if (i < 0 || i >= this.f47147VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44255zyhKq(i));
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m44255zyhKq(int i) {
        return "Index:" + i + ", Size:" + this.f47147VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44256qkFVOXoBRSAaY(int i) {
        m44070ixm();
        int i2 = this.f47147VOXoBRSAa;
        int length = this.f47148EcrQTnpuWeUz.length;
        if (i2 == length) {
            int[] iArr = new int[m44250qkFVOXoB(length)];
            System.arraycopy(this.f47148EcrQTnpuWeUz, 0, iArr, 0, this.f47147VOXoBRSAa);
            this.f47148EcrQTnpuWeUz = iArr;
        }
        int[] iArr2 = this.f47148EcrQTnpuWeUz;
        int i3 = this.f47147VOXoBRSAa;
        this.f47147VOXoBRSAa = i3 + 1;
        iArr2[i3] = i;
    }

    public zzfh(int[] iArr, int i, boolean z) {
        super(z);
        this.f47148EcrQTnpuWeUz = iArr;
        this.f47147VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m44256qkFVOXoBRSAaY(((Integer) obj).intValue());
        return true;
    }
}
