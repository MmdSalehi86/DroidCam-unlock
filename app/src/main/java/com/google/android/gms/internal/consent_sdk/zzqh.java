package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzqh extends zzpb implements RandomAccess, zzqr {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final float[] f45837RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45838VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float[] f45839EcrQTnpuWeUz;

    static {
        float[] fArr = new float[0];
        f45837RSAaY = fArr;
        new zzqh(fArr, 0, false);
    }

    public zzqh() {
        this(f45837RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m41920EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private final String m41921jtfZsNJMlC(int i) {
        return "Index:" + i + ", Size:" + this.f45838VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final void m41922qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f45838VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m41921jtfZsNJMlC(i));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45838VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m41921jtfZsNJMlC(i));
        }
        int i3 = i + 1;
        float[] fArr = this.f45839EcrQTnpuWeUz;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[m41920EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45839EcrQTnpuWeUz, 0, fArr2, 0, i);
            System.arraycopy(this.f45839EcrQTnpuWeUz, i, fArr2, i3, this.f45838VOXoBRSAa - i);
            this.f45839EcrQTnpuWeUz = fArr2;
        }
        this.f45839EcrQTnpuWeUz[i] = fFloatValue;
        this.f45838VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m41799ixm();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzqh)) {
            return super.addAll(collection);
        }
        zzqh zzqhVar = (zzqh) collection;
        int i = zzqhVar.f45838VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f45838VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f45839EcrQTnpuWeUz;
        if (i3 > fArr.length) {
            this.f45839EcrQTnpuWeUz = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(zzqhVar.f45839EcrQTnpuWeUz, 0, this.f45839EcrQTnpuWeUz, this.f45838VOXoBRSAa, zzqhVar.f45838VOXoBRSAa);
        this.f45838VOXoBRSAa = i3;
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
        if (!(obj instanceof zzqh)) {
            return super.equals(obj);
        }
        zzqh zzqhVar = (zzqh) obj;
        if (this.f45838VOXoBRSAa != zzqhVar.f45838VOXoBRSAa) {
            return false;
        }
        float[] fArr = zzqhVar.f45839EcrQTnpuWeUz;
        for (int i = 0; i < this.f45838VOXoBRSAa; i++) {
            if (Float.floatToIntBits(this.f45839EcrQTnpuWeUz[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m41922qkFVOXoBRSAaY(i);
        return Float.valueOf(this.f45839EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f45838VOXoBRSAa; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f45839EcrQTnpuWeUz[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f45838VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f45839EcrQTnpuWeUz[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m41799ixm();
        m41922qkFVOXoBRSAaY(i);
        float[] fArr = this.f45839EcrQTnpuWeUz;
        float f = fArr[i];
        int i2 = this.f45838VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f45838VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m41799ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f45839EcrQTnpuWeUz;
        System.arraycopy(fArr, i2, fArr, i, this.f45838VOXoBRSAa - i2);
        this.f45838VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m41799ixm();
        m41922qkFVOXoBRSAaY(i);
        float[] fArr = this.f45839EcrQTnpuWeUz;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45838VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float m41923RSAaYb(int i) {
        m41922qkFVOXoBRSAaY(i);
        return this.f45839EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45838VOXoBRSAa) {
            return new zzqh(i == 0 ? f45837RSAaY : Arrays.copyOf(this.f45839EcrQTnpuWeUz, i), this.f45838VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    public zzqh(float[] fArr, int i, boolean z) {
        super(z);
        this.f45839EcrQTnpuWeUz = fArr;
        this.f45838VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m41799ixm();
        int i = this.f45838VOXoBRSAa;
        int length = this.f45839EcrQTnpuWeUz.length;
        if (i == length) {
            float[] fArr = new float[m41920EcrQTnpuWeUz(length)];
            System.arraycopy(this.f45839EcrQTnpuWeUz, 0, fArr, 0, this.f45838VOXoBRSAa);
            this.f45839EcrQTnpuWeUz = fArr;
        }
        float[] fArr2 = this.f45839EcrQTnpuWeUz;
        int i2 = this.f45838VOXoBRSAa;
        this.f45838VOXoBRSAa = i2 + 1;
        fArr2[i2] = fFloatValue;
        return true;
    }
}
