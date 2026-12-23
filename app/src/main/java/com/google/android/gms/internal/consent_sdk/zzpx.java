package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzpx extends zzpb implements RandomAccess, zzqr {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final double[] f45773RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45774VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public double[] f45775EcrQTnpuWeUz;

    static {
        double[] dArr = new double[0];
        f45773RSAaY = dArr;
        new zzpx(dArr, 0, false);
    }

    public zzpx() {
        this(f45773RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m41892EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private final String m41893jtfZsNJMlC(int i) {
        return "Index:" + i + ", Size:" + this.f45774VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final void m41894qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f45774VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m41893jtfZsNJMlC(i));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45774VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m41893jtfZsNJMlC(i));
        }
        int i3 = i + 1;
        double[] dArr = this.f45775EcrQTnpuWeUz;
        int length = dArr.length;
        if (i2 < length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[m41892EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45775EcrQTnpuWeUz, 0, dArr2, 0, i);
            System.arraycopy(this.f45775EcrQTnpuWeUz, i, dArr2, i3, this.f45774VOXoBRSAa - i);
            this.f45775EcrQTnpuWeUz = dArr2;
        }
        this.f45775EcrQTnpuWeUz[i] = dDoubleValue;
        this.f45774VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m41799ixm();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzpx)) {
            return super.addAll(collection);
        }
        zzpx zzpxVar = (zzpx) collection;
        int i = zzpxVar.f45774VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f45774VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f45775EcrQTnpuWeUz;
        if (i3 > dArr.length) {
            this.f45775EcrQTnpuWeUz = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(zzpxVar.f45775EcrQTnpuWeUz, 0, this.f45775EcrQTnpuWeUz, this.f45774VOXoBRSAa, zzpxVar.f45774VOXoBRSAa);
        this.f45774VOXoBRSAa = i3;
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
        if (!(obj instanceof zzpx)) {
            return super.equals(obj);
        }
        zzpx zzpxVar = (zzpx) obj;
        if (this.f45774VOXoBRSAa != zzpxVar.f45774VOXoBRSAa) {
            return false;
        }
        double[] dArr = zzpxVar.f45775EcrQTnpuWeUz;
        for (int i = 0; i < this.f45774VOXoBRSAa; i++) {
            if (Double.doubleToLongBits(this.f45775EcrQTnpuWeUz[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m41894qkFVOXoBRSAaY(i);
        return Double.valueOf(this.f45775EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f45774VOXoBRSAa; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f45775EcrQTnpuWeUz[i2]);
            Charset charset = zzqs.f45848zyhKqkFVOX;
            i = (i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.f45774VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f45775EcrQTnpuWeUz[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m41799ixm();
        m41894qkFVOXoBRSAaY(i);
        double[] dArr = this.f45775EcrQTnpuWeUz;
        double d = dArr[i];
        int i2 = this.f45774VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f45774VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m41799ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f45775EcrQTnpuWeUz;
        System.arraycopy(dArr, i2, dArr, i, this.f45774VOXoBRSAa - i2);
        this.f45774VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m41799ixm();
        m41894qkFVOXoBRSAaY(i);
        double[] dArr = this.f45775EcrQTnpuWeUz;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45774VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final double m41895RSAaYb(int i) {
        m41894qkFVOXoBRSAaY(i);
        return this.f45775EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45774VOXoBRSAa) {
            return new zzpx(i == 0 ? f45773RSAaY : Arrays.copyOf(this.f45775EcrQTnpuWeUz, i), this.f45774VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    public zzpx(double[] dArr, int i, boolean z) {
        super(z);
        this.f45775EcrQTnpuWeUz = dArr;
        this.f45774VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m41799ixm();
        int i = this.f45774VOXoBRSAa;
        int length = this.f45775EcrQTnpuWeUz.length;
        if (i == length) {
            double[] dArr = new double[m41892EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45775EcrQTnpuWeUz, 0, dArr, 0, this.f45774VOXoBRSAa);
            this.f45775EcrQTnpuWeUz = dArr;
        }
        double[] dArr2 = this.f45775EcrQTnpuWeUz;
        int i2 = this.f45774VOXoBRSAa;
        this.f45774VOXoBRSAa = i2 + 1;
        dArr2[i2] = dDoubleValue;
        return true;
    }
}
