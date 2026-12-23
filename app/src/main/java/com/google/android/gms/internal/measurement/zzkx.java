package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzkx extends zzkt implements RandomAccess, zzmg, zzns {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean[] f46525RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46526VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean[] f46527EcrQTnpuWeUz;

    static {
        boolean[] zArr = new boolean[0];
        f46525RSAaY = zArr;
        new zzkx(zArr, 0, false);
    }

    public zzkx() {
        this(f46525RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m43252DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    private final void m43253LdHgwGPDjtfZ(int i) {
        if (i < 0 || i >= this.f46526VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43256qkFVOXoB(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46526VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43256qkFVOXoB(i));
        }
        int i3 = i + 1;
        boolean[] zArr = this.f46527EcrQTnpuWeUz;
        int length = zArr.length;
        if (i2 < length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[m43252DjtfZs(length)];
            System.arraycopy(this.f46527EcrQTnpuWeUz, 0, zArr2, 0, i);
            System.arraycopy(this.f46527EcrQTnpuWeUz, i, zArr2, i3, this.f46526VOXoBRSAa - i);
            this.f46527EcrQTnpuWeUz = zArr2;
        }
        this.f46527EcrQTnpuWeUz[i] = zBooleanValue;
        this.f46526VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m43232ixm();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzkx)) {
            return super.addAll(collection);
        }
        zzkx zzkxVar = (zzkx) collection;
        int i = zzkxVar.f46526VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f46526VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f46527EcrQTnpuWeUz;
        if (i3 > zArr.length) {
            this.f46527EcrQTnpuWeUz = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(zzkxVar.f46527EcrQTnpuWeUz, 0, this.f46527EcrQTnpuWeUz, this.f46526VOXoBRSAa, zzkxVar.f46526VOXoBRSAa);
        this.f46526VOXoBRSAa = i3;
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
        if (!(obj instanceof zzkx)) {
            return super.equals(obj);
        }
        zzkx zzkxVar = (zzkx) obj;
        if (this.f46526VOXoBRSAa != zzkxVar.f46526VOXoBRSAa) {
            return false;
        }
        boolean[] zArr = zzkxVar.f46527EcrQTnpuWeUz;
        for (int i = 0; i < this.f46526VOXoBRSAa; i++) {
            if (this.f46527EcrQTnpuWeUz[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m43253LdHgwGPDjtfZ(i);
        return Boolean.valueOf(this.f46527EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM43431EcrQTnpuWeUzy = 1;
        for (int i = 0; i < this.f46526VOXoBRSAa; i++) {
            iM43431EcrQTnpuWeUzy = (iM43431EcrQTnpuWeUzy * 31) + zzmo.m43431EcrQTnpuWeUzy(this.f46527EcrQTnpuWeUz[i]);
        }
        return iM43431EcrQTnpuWeUzy;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f46526VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f46527EcrQTnpuWeUz[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m43232ixm();
        m43253LdHgwGPDjtfZ(i);
        boolean[] zArr = this.f46527EcrQTnpuWeUz;
        boolean z = zArr[i];
        int i2 = this.f46526VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f46526VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m43232ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f46527EcrQTnpuWeUz;
        System.arraycopy(zArr, i2, zArr, i, this.f46526VOXoBRSAa - i2);
        this.f46526VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m43232ixm();
        m43253LdHgwGPDjtfZ(i);
        boolean[] zArr = this.f46527EcrQTnpuWeUz;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46526VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzmg mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46526VOXoBRSAa) {
            return new zzkx(i == 0 ? f46525RSAaY : Arrays.copyOf(this.f46527EcrQTnpuWeUz, i), this.f46526VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m43256qkFVOXoB(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46526VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m43257jtfZsNJMlC(int i) {
        m43253LdHgwGPDjtfZ(i);
        return this.f46527EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m43258qkFVOXoBRSAaY(boolean z) {
        m43232ixm();
        int i = this.f46526VOXoBRSAa;
        int length = this.f46527EcrQTnpuWeUz.length;
        if (i == length) {
            boolean[] zArr = new boolean[m43252DjtfZs(length)];
            System.arraycopy(this.f46527EcrQTnpuWeUz, 0, zArr, 0, this.f46526VOXoBRSAa);
            this.f46527EcrQTnpuWeUz = zArr;
        }
        boolean[] zArr2 = this.f46527EcrQTnpuWeUz;
        int i2 = this.f46526VOXoBRSAa;
        this.f46526VOXoBRSAa = i2 + 1;
        zArr2[i2] = z;
    }

    public zzkx(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f46527EcrQTnpuWeUz = zArr;
        this.f46526VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m43258qkFVOXoBRSAaY(((Boolean) obj).booleanValue());
        return true;
    }
}
