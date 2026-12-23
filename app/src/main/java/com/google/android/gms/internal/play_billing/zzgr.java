package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzgr extends zzds implements RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object[] f47201RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzgr f47202LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47203VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f47204EcrQTnpuWeUz;

    static {
        Object[] objArr = new Object[0];
        f47201RSAaY = objArr;
        f47202LdHgwGPDjtfZsNJM = new zzgr(objArr, 0, false);
    }

    public zzgr() {
        this(f47201RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private final String m44335DjtfZs(int i) {
        return "Index:" + i + ", Size:" + this.f47203VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzgr m44336RSAaYb() {
        return f47202LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    private final void m44337LdHgwGPDjtfZ(int i) {
        if (i < 0 || i >= this.f47203VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44335DjtfZs(i));
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private static int m44338qkFVOXoBRSAaY(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47203VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44335DjtfZs(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.f47204EcrQTnpuWeUz;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[m44338qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f47204EcrQTnpuWeUz, 0, objArr2, 0, i);
            System.arraycopy(this.f47204EcrQTnpuWeUz, i, objArr2, i3, this.f47203VOXoBRSAa - i);
            this.f47204EcrQTnpuWeUz = objArr2;
        }
        this.f47204EcrQTnpuWeUz[i] = obj;
        this.f47203VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m44337LdHgwGPDjtfZ(i);
        return this.f47204EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m44070ixm();
        m44337LdHgwGPDjtfZ(i);
        Object[] objArr = this.f47204EcrQTnpuWeUz;
        Object obj = objArr[i];
        int i2 = this.f47203VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f47203VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m44070ixm();
        m44337LdHgwGPDjtfZ(i);
        Object[] objArr = this.f47204EcrQTnpuWeUz;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47203VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47203VOXoBRSAa) {
            return new zzgr(i == 0 ? f47201RSAaY : Arrays.copyOf(this.f47204EcrQTnpuWeUz, i), this.f47203VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m44339jtfZsNJMlC(int i) {
        int length = this.f47204EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f47204EcrQTnpuWeUz = new Object[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m44338qkFVOXoBRSAaY(length);
        }
        this.f47204EcrQTnpuWeUz = Arrays.copyOf(this.f47204EcrQTnpuWeUz, length);
    }

    public zzgr(Object[] objArr, int i, boolean z) {
        super(z);
        this.f47204EcrQTnpuWeUz = objArr;
        this.f47203VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m44070ixm();
        int i = this.f47203VOXoBRSAa;
        int length = this.f47204EcrQTnpuWeUz.length;
        if (i == length) {
            this.f47204EcrQTnpuWeUz = Arrays.copyOf(this.f47204EcrQTnpuWeUz, m44338qkFVOXoBRSAaY(length));
        }
        Object[] objArr = this.f47204EcrQTnpuWeUz;
        int i2 = this.f47203VOXoBRSAa;
        this.f47203VOXoBRSAa = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
