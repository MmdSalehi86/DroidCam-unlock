package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzre extends zzpb implements RandomAccess, zzqr {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final long[] f45869RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45870VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long[] f45871EcrQTnpuWeUz;

    static {
        long[] jArr = new long[0];
        f45869RSAaY = jArr;
        new zzre(jArr, 0, false);
    }

    public zzre() {
        this(f45869RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m41970EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private final String m41971jtfZsNJMlC(int i) {
        return "Index:" + i + ", Size:" + this.f45870VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final void m41972qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f45870VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m41971jtfZsNJMlC(i));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45870VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m41971jtfZsNJMlC(i));
        }
        int i3 = i + 1;
        long[] jArr = this.f45871EcrQTnpuWeUz;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[m41970EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45871EcrQTnpuWeUz, 0, jArr2, 0, i);
            System.arraycopy(this.f45871EcrQTnpuWeUz, i, jArr2, i3, this.f45870VOXoBRSAa - i);
            this.f45871EcrQTnpuWeUz = jArr2;
        }
        this.f45871EcrQTnpuWeUz[i] = jLongValue;
        this.f45870VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m41799ixm();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzre)) {
            return super.addAll(collection);
        }
        zzre zzreVar = (zzre) collection;
        int i = zzreVar.f45870VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f45870VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f45871EcrQTnpuWeUz;
        if (i3 > jArr.length) {
            this.f45871EcrQTnpuWeUz = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(zzreVar.f45871EcrQTnpuWeUz, 0, this.f45871EcrQTnpuWeUz, this.f45870VOXoBRSAa, zzreVar.f45870VOXoBRSAa);
        this.f45870VOXoBRSAa = i3;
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
        if (!(obj instanceof zzre)) {
            return super.equals(obj);
        }
        zzre zzreVar = (zzre) obj;
        if (this.f45870VOXoBRSAa != zzreVar.f45870VOXoBRSAa) {
            return false;
        }
        long[] jArr = zzreVar.f45871EcrQTnpuWeUz;
        for (int i = 0; i < this.f45870VOXoBRSAa; i++) {
            if (this.f45871EcrQTnpuWeUz[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m41972qkFVOXoBRSAaY(i);
        return Long.valueOf(this.f45871EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f45870VOXoBRSAa; i2++) {
            long j = this.f45871EcrQTnpuWeUz[i2];
            Charset charset = zzqs.f45848zyhKqkFVOX;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f45870VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f45871EcrQTnpuWeUz[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m41799ixm();
        m41972qkFVOXoBRSAaY(i);
        long[] jArr = this.f45871EcrQTnpuWeUz;
        long j = jArr[i];
        int i2 = this.f45870VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f45870VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m41799ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f45871EcrQTnpuWeUz;
        System.arraycopy(jArr, i2, jArr, i, this.f45870VOXoBRSAa - i2);
        this.f45870VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m41799ixm();
        m41972qkFVOXoBRSAaY(i);
        long[] jArr = this.f45871EcrQTnpuWeUz;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45870VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m41973RSAaYb(int i) {
        m41972qkFVOXoBRSAaY(i);
        return this.f45871EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45870VOXoBRSAa) {
            return new zzre(i == 0 ? f45869RSAaY : Arrays.copyOf(this.f45871EcrQTnpuWeUz, i), this.f45870VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    public zzre(long[] jArr, int i, boolean z) {
        super(z);
        this.f45871EcrQTnpuWeUz = jArr;
        this.f45870VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m41799ixm();
        int i = this.f45870VOXoBRSAa;
        int length = this.f45871EcrQTnpuWeUz.length;
        if (i == length) {
            long[] jArr = new long[m41970EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45871EcrQTnpuWeUz, 0, jArr, 0, this.f45870VOXoBRSAa);
            this.f45871EcrQTnpuWeUz = jArr;
        }
        long[] jArr2 = this.f45871EcrQTnpuWeUz;
        int i2 = this.f45870VOXoBRSAa;
        this.f45870VOXoBRSAa = i2 + 1;
        jArr2[i2] = jLongValue;
        return true;
    }
}
