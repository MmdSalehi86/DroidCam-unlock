package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzez extends zzds implements RandomAccess, zzfl {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final float[] f47139RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47140VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float[] f47141EcrQTnpuWeUz;

    static {
        float[] fArr = new float[0];
        f47139RSAaY = fArr;
        new zzez(fArr, 0, false);
    }

    public zzez() {
        this(f47139RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static int m44207DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final String m44208qkFVOXoB(int i) {
        return "Index:" + i + ", Size:" + this.f47140VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final void m44209zyhKq(int i) {
        if (i < 0 || i >= this.f47140VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44208qkFVOXoB(i));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47140VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44208qkFVOXoB(i));
        }
        int i3 = i + 1;
        float[] fArr = this.f47141EcrQTnpuWeUz;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[m44207DjtfZs(length)];
            System.arraycopy(this.f47141EcrQTnpuWeUz, 0, fArr2, 0, i);
            System.arraycopy(this.f47141EcrQTnpuWeUz, i, fArr2, i3, this.f47140VOXoBRSAa - i);
            this.f47141EcrQTnpuWeUz = fArr2;
        }
        this.f47141EcrQTnpuWeUz[i] = fFloatValue;
        this.f47140VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m44070ixm();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzez)) {
            return super.addAll(collection);
        }
        zzez zzezVar = (zzez) collection;
        int i = zzezVar.f47140VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f47140VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f47141EcrQTnpuWeUz;
        if (i3 > fArr.length) {
            this.f47141EcrQTnpuWeUz = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(zzezVar.f47141EcrQTnpuWeUz, 0, this.f47141EcrQTnpuWeUz, this.f47140VOXoBRSAa, zzezVar.f47140VOXoBRSAa);
        this.f47140VOXoBRSAa = i3;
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
        if (!(obj instanceof zzez)) {
            return super.equals(obj);
        }
        zzez zzezVar = (zzez) obj;
        if (this.f47140VOXoBRSAa != zzezVar.f47140VOXoBRSAa) {
            return false;
        }
        float[] fArr = zzezVar.f47141EcrQTnpuWeUz;
        for (int i = 0; i < this.f47140VOXoBRSAa; i++) {
            if (Float.floatToIntBits(this.f47141EcrQTnpuWeUz[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m44209zyhKq(i);
        return Float.valueOf(this.f47141EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f47140VOXoBRSAa; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f47141EcrQTnpuWeUz[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f47140VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f47141EcrQTnpuWeUz[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m44070ixm();
        m44209zyhKq(i);
        float[] fArr = this.f47141EcrQTnpuWeUz;
        float f = fArr[i];
        int i2 = this.f47140VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f47140VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m44070ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f47141EcrQTnpuWeUz;
        System.arraycopy(fArr, i2, fArr, i, this.f47140VOXoBRSAa - i2);
        this.f47140VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m44070ixm();
        m44209zyhKq(i);
        float[] fArr = this.f47141EcrQTnpuWeUz;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47140VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float m44210RSAaYb(int i) {
        m44209zyhKq(i);
        return this.f47141EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47140VOXoBRSAa) {
            return new zzez(i == 0 ? f47139RSAaY : Arrays.copyOf(this.f47141EcrQTnpuWeUz, i), this.f47140VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m44211jtfZsNJMlC(float f) {
        m44070ixm();
        int i = this.f47140VOXoBRSAa;
        int length = this.f47141EcrQTnpuWeUz.length;
        if (i == length) {
            float[] fArr = new float[m44207DjtfZs(length)];
            System.arraycopy(this.f47141EcrQTnpuWeUz, 0, fArr, 0, this.f47140VOXoBRSAa);
            this.f47141EcrQTnpuWeUz = fArr;
        }
        float[] fArr2 = this.f47141EcrQTnpuWeUz;
        int i2 = this.f47140VOXoBRSAa;
        this.f47140VOXoBRSAa = i2 + 1;
        fArr2[i2] = f;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44212qkFVOXoBRSAaY(int i) {
        int length = this.f47141EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f47141EcrQTnpuWeUz = new float[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m44207DjtfZs(length);
        }
        this.f47141EcrQTnpuWeUz = Arrays.copyOf(this.f47141EcrQTnpuWeUz, length);
    }

    public zzez(float[] fArr, int i, boolean z) {
        super(z);
        this.f47141EcrQTnpuWeUz = fArr;
        this.f47140VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m44211jtfZsNJMlC(((Float) obj).floatValue());
        return true;
    }
}
