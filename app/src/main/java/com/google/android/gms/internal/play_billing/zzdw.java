package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzdw extends zzds implements RandomAccess, zzfl {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean[] f47046RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47047VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean[] f47048EcrQTnpuWeUz;

    static {
        boolean[] zArr = new boolean[0];
        f47046RSAaY = zArr;
        new zzdw(zArr, 0, false);
    }

    public zzdw() {
        this(f47046RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m44087qkFVOXoBRSAaY(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47047VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44088DjtfZs(i));
        }
        int i3 = i + 1;
        boolean[] zArr = this.f47048EcrQTnpuWeUz;
        int length = zArr.length;
        if (i2 < length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[m44087qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f47048EcrQTnpuWeUz, 0, zArr2, 0, i);
            System.arraycopy(this.f47048EcrQTnpuWeUz, i, zArr2, i3, this.f47047VOXoBRSAa - i);
            this.f47048EcrQTnpuWeUz = zArr2;
        }
        this.f47048EcrQTnpuWeUz[i] = zBooleanValue;
        this.f47047VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m44070ixm();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzdw)) {
            return super.addAll(collection);
        }
        zzdw zzdwVar = (zzdw) collection;
        int i = zzdwVar.f47047VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f47047VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f47048EcrQTnpuWeUz;
        if (i3 > zArr.length) {
            this.f47048EcrQTnpuWeUz = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(zzdwVar.f47048EcrQTnpuWeUz, 0, this.f47048EcrQTnpuWeUz, this.f47047VOXoBRSAa, zzdwVar.f47047VOXoBRSAa);
        this.f47047VOXoBRSAa = i3;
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
        if (!(obj instanceof zzdw)) {
            return super.equals(obj);
        }
        zzdw zzdwVar = (zzdw) obj;
        if (this.f47047VOXoBRSAa != zzdwVar.f47047VOXoBRSAa) {
            return false;
        }
        boolean[] zArr = zzdwVar.f47048EcrQTnpuWeUz;
        for (int i = 0; i < this.f47047VOXoBRSAa; i++) {
            if (this.f47048EcrQTnpuWeUz[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m44091LdHgwGPDjtfZ(i);
        return Boolean.valueOf(this.f47048EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM44259zyhKqkFVOX = 1;
        for (int i = 0; i < this.f47047VOXoBRSAa; i++) {
            iM44259zyhKqkFVOX = (iM44259zyhKqkFVOX * 31) + zzfm.m44259zyhKqkFVOX(this.f47048EcrQTnpuWeUz[i]);
        }
        return iM44259zyhKqkFVOX;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f47047VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f47048EcrQTnpuWeUz[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m44070ixm();
        m44091LdHgwGPDjtfZ(i);
        boolean[] zArr = this.f47048EcrQTnpuWeUz;
        boolean z = zArr[i];
        int i2 = this.f47047VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f47047VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m44070ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f47048EcrQTnpuWeUz;
        System.arraycopy(zArr, i2, zArr, i, this.f47047VOXoBRSAa - i2);
        this.f47047VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m44070ixm();
        m44091LdHgwGPDjtfZ(i);
        boolean[] zArr = this.f47048EcrQTnpuWeUz;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47047VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m44088DjtfZs(int i) {
        return "Index:" + i + ", Size:" + this.f47047VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m44089RSAaYb(boolean z) {
        m44070ixm();
        int i = this.f47047VOXoBRSAa;
        int length = this.f47048EcrQTnpuWeUz.length;
        if (i == length) {
            boolean[] zArr = new boolean[m44087qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f47048EcrQTnpuWeUz, 0, zArr, 0, this.f47047VOXoBRSAa);
            this.f47048EcrQTnpuWeUz = zArr;
        }
        boolean[] zArr2 = this.f47048EcrQTnpuWeUz;
        int i2 = this.f47047VOXoBRSAa;
        this.f47047VOXoBRSAa = i2 + 1;
        zArr2[i2] = z;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47047VOXoBRSAa) {
            return new zzdw(i == 0 ? f47046RSAaY : Arrays.copyOf(this.f47048EcrQTnpuWeUz, i), this.f47047VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m44091LdHgwGPDjtfZ(int i) {
        if (i < 0 || i >= this.f47047VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44088DjtfZs(i));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m44092jtfZsNJMlC(int i) {
        m44091LdHgwGPDjtfZ(i);
        return this.f47048EcrQTnpuWeUz[i];
    }

    public zzdw(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f47048EcrQTnpuWeUz = zArr;
        this.f47047VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m44089RSAaYb(((Boolean) obj).booleanValue());
        return true;
    }
}
