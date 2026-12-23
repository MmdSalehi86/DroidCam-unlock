package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzlx extends zzkt implements RandomAccess, zzmk, zzns {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final float[] f46614RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46615VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float[] f46616EcrQTnpuWeUz;

    static {
        float[] fArr = new float[0];
        f46614RSAaY = fArr;
        new zzlx(fArr, 0, false);
    }

    public zzlx() {
        this(f46614RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    private final String m43377RSAaYbLdHgwGP(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46615VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private static int m43378qkFVOXoB(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final void m43379zyhKq(int i) {
        if (i < 0 || i >= this.f46615VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43377RSAaYbLdHgwGP(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46615VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43377RSAaYbLdHgwGP(i));
        }
        int i3 = i + 1;
        float[] fArr = this.f46616EcrQTnpuWeUz;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[m43378qkFVOXoB(length)];
            System.arraycopy(this.f46616EcrQTnpuWeUz, 0, fArr2, 0, i);
            System.arraycopy(this.f46616EcrQTnpuWeUz, i, fArr2, i3, this.f46615VOXoBRSAa - i);
            this.f46616EcrQTnpuWeUz = fArr2;
        }
        this.f46616EcrQTnpuWeUz[i] = fFloatValue;
        this.f46615VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m43232ixm();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzlx)) {
            return super.addAll(collection);
        }
        zzlx zzlxVar = (zzlx) collection;
        int i = zzlxVar.f46615VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f46615VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f46616EcrQTnpuWeUz;
        if (i3 > fArr.length) {
            this.f46616EcrQTnpuWeUz = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(zzlxVar.f46616EcrQTnpuWeUz, 0, this.f46616EcrQTnpuWeUz, this.f46615VOXoBRSAa, zzlxVar.f46615VOXoBRSAa);
        this.f46615VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzlx)) {
            return super.equals(obj);
        }
        zzlx zzlxVar = (zzlx) obj;
        if (this.f46615VOXoBRSAa != zzlxVar.f46615VOXoBRSAa) {
            return false;
        }
        float[] fArr = zzlxVar.f46616EcrQTnpuWeUz;
        for (int i = 0; i < this.f46615VOXoBRSAa; i++) {
            if (Float.floatToIntBits(this.f46616EcrQTnpuWeUz[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m43379zyhKq(i);
        return Float.valueOf(this.f46616EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f46615VOXoBRSAa; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f46616EcrQTnpuWeUz[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f46615VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f46616EcrQTnpuWeUz[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m43232ixm();
        m43379zyhKq(i);
        float[] fArr = this.f46616EcrQTnpuWeUz;
        float f = fArr[i];
        int i2 = this.f46615VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f46615VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m43232ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f46616EcrQTnpuWeUz;
        System.arraycopy(fArr, i2, fArr, i, this.f46615VOXoBRSAa - i2);
        this.f46615VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m43232ixm();
        m43379zyhKq(i);
        float[] fArr = this.f46616EcrQTnpuWeUz;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46615VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m43380DjtfZs(int i) {
        int length = this.f46616EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f46616EcrQTnpuWeUz = new float[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m43378qkFVOXoB(length);
        }
        this.f46616EcrQTnpuWeUz = Arrays.copyOf(this.f46616EcrQTnpuWeUz, length);
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzmk mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46615VOXoBRSAa) {
            return new zzlx(i == 0 ? f46614RSAaY : Arrays.copyOf(this.f46616EcrQTnpuWeUz, i), this.f46615VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float m43382jtfZsNJMlC(int i) {
        m43379zyhKq(i);
        return this.f46616EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m43383qkFVOXoBRSAaY(float f) {
        m43232ixm();
        int i = this.f46615VOXoBRSAa;
        int length = this.f46616EcrQTnpuWeUz.length;
        if (i == length) {
            float[] fArr = new float[m43378qkFVOXoB(length)];
            System.arraycopy(this.f46616EcrQTnpuWeUz, 0, fArr, 0, this.f46615VOXoBRSAa);
            this.f46616EcrQTnpuWeUz = fArr;
        }
        float[] fArr2 = this.f46616EcrQTnpuWeUz;
        int i2 = this.f46615VOXoBRSAa;
        this.f46615VOXoBRSAa = i2 + 1;
        fArr2[i2] = f;
    }

    public zzlx(float[] fArr, int i, boolean z) {
        super(z);
        this.f46616EcrQTnpuWeUz = fArr;
        this.f46615VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m43383qkFVOXoBRSAaY(((Float) obj).floatValue());
        return true;
    }
}
