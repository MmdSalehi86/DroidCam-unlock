package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzpd extends zzpb implements RandomAccess, zzqr {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean[] f45748RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45749VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean[] f45750EcrQTnpuWeUz;

    static {
        boolean[] zArr = new boolean[0];
        f45748RSAaY = zArr;
        new zzpd(zArr, 0, false);
    }

    public zzpd() {
        this(f45748RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static int m41800EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45749VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m41803jtfZsNJMlC(i));
        }
        int i3 = i + 1;
        boolean[] zArr = this.f45750EcrQTnpuWeUz;
        int length = zArr.length;
        if (i2 < length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[m41800EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45750EcrQTnpuWeUz, 0, zArr2, 0, i);
            System.arraycopy(this.f45750EcrQTnpuWeUz, i, zArr2, i3, this.f45749VOXoBRSAa - i);
            this.f45750EcrQTnpuWeUz = zArr2;
        }
        this.f45750EcrQTnpuWeUz[i] = zBooleanValue;
        this.f45749VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m41799ixm();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzpd)) {
            return super.addAll(collection);
        }
        zzpd zzpdVar = (zzpd) collection;
        int i = zzpdVar.f45749VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f45749VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f45750EcrQTnpuWeUz;
        if (i3 > zArr.length) {
            this.f45750EcrQTnpuWeUz = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(zzpdVar.f45750EcrQTnpuWeUz, 0, this.f45750EcrQTnpuWeUz, this.f45749VOXoBRSAa, zzpdVar.f45749VOXoBRSAa);
        this.f45749VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpd)) {
            return super.equals(obj);
        }
        zzpd zzpdVar = (zzpd) obj;
        if (this.f45749VOXoBRSAa != zzpdVar.f45749VOXoBRSAa) {
            return false;
        }
        boolean[] zArr = zzpdVar.f45750EcrQTnpuWeUz;
        for (int i = 0; i < this.f45749VOXoBRSAa; i++) {
            if (this.f45750EcrQTnpuWeUz[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m41804qkFVOXoBRSAaY(i);
        return Boolean.valueOf(this.f45750EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM41961zyhKqkFVOX = 1;
        for (int i = 0; i < this.f45749VOXoBRSAa; i++) {
            iM41961zyhKqkFVOX = (iM41961zyhKqkFVOX * 31) + zzqs.m41961zyhKqkFVOX(this.f45750EcrQTnpuWeUz[i]);
        }
        return iM41961zyhKqkFVOX;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f45749VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f45750EcrQTnpuWeUz[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m41799ixm();
        m41804qkFVOXoBRSAaY(i);
        boolean[] zArr = this.f45750EcrQTnpuWeUz;
        boolean z = zArr[i];
        int i2 = this.f45749VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f45749VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m41799ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f45750EcrQTnpuWeUz;
        System.arraycopy(zArr, i2, zArr, i, this.f45749VOXoBRSAa - i2);
        this.f45749VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m41799ixm();
        m41804qkFVOXoBRSAaY(i);
        boolean[] zArr = this.f45750EcrQTnpuWeUz;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45749VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m41801RSAaYb(int i) {
        m41804qkFVOXoBRSAaY(i);
        return this.f45750EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45749VOXoBRSAa) {
            return new zzpd(i == 0 ? f45748RSAaY : Arrays.copyOf(this.f45750EcrQTnpuWeUz, i), this.f45749VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m41803jtfZsNJMlC(int i) {
        return "Index:" + i + ", Size:" + this.f45749VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m41804qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f45749VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m41803jtfZsNJMlC(i));
        }
    }

    public zzpd(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f45750EcrQTnpuWeUz = zArr;
        this.f45749VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m41799ixm();
        int i = this.f45749VOXoBRSAa;
        int length = this.f45750EcrQTnpuWeUz.length;
        if (i == length) {
            boolean[] zArr = new boolean[m41800EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45750EcrQTnpuWeUz, 0, zArr, 0, this.f45749VOXoBRSAa);
            this.f45750EcrQTnpuWeUz = zArr;
        }
        boolean[] zArr2 = this.f45750EcrQTnpuWeUz;
        int i2 = this.f45749VOXoBRSAa;
        this.f45749VOXoBRSAa = i2 + 1;
        zArr2[i2] = zBooleanValue;
        return true;
    }
}
