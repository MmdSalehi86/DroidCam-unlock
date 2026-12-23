package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzry extends zzpb implements RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object[] f45900RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzry f45901LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45902VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f45903EcrQTnpuWeUz;

    static {
        Object[] objArr = new Object[0];
        f45900RSAaY = objArr;
        f45901LdHgwGPDjtfZsNJM = new zzry(objArr, 0, false);
    }

    public zzry() {
        this(f45900RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzry m42027RSAaYb() {
        return f45901LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m42028EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private final String m42029jtfZsNJMlC(int i) {
        return "Index:" + i + ", Size:" + this.f45902VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final void m42030qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f45902VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m42029jtfZsNJMlC(i));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45902VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m42029jtfZsNJMlC(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.f45903EcrQTnpuWeUz;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[m42028EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45903EcrQTnpuWeUz, 0, objArr2, 0, i);
            System.arraycopy(this.f45903EcrQTnpuWeUz, i, objArr2, i3, this.f45902VOXoBRSAa - i);
            this.f45903EcrQTnpuWeUz = objArr2;
        }
        this.f45903EcrQTnpuWeUz[i] = obj;
        this.f45902VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m42030qkFVOXoBRSAaY(i);
        return this.f45903EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m41799ixm();
        m42030qkFVOXoBRSAaY(i);
        Object[] objArr = this.f45903EcrQTnpuWeUz;
        Object obj = objArr[i];
        int i2 = this.f45902VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f45902VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m41799ixm();
        m42030qkFVOXoBRSAaY(i);
        Object[] objArr = this.f45903EcrQTnpuWeUz;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45902VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45902VOXoBRSAa) {
            return new zzry(i == 0 ? f45900RSAaY : Arrays.copyOf(this.f45903EcrQTnpuWeUz, i), this.f45902VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    public zzry(Object[] objArr, int i, boolean z) {
        super(z);
        this.f45903EcrQTnpuWeUz = objArr;
        this.f45902VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m41799ixm();
        int i = this.f45902VOXoBRSAa;
        int length = this.f45903EcrQTnpuWeUz.length;
        if (i == length) {
            this.f45903EcrQTnpuWeUz = Arrays.copyOf(this.f45903EcrQTnpuWeUz, m42028EcrQTnpuWeUz(length));
        }
        Object[] objArr = this.f45903EcrQTnpuWeUz;
        int i2 = this.f45902VOXoBRSAa;
        this.f45902VOXoBRSAa = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
