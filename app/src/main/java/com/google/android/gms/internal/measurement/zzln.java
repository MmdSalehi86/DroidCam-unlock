package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzln extends zzkt implements RandomAccess, zzmh, zzns {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final double[] f46547RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46548VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public double[] f46549EcrQTnpuWeUz;

    static {
        double[] dArr = new double[0];
        f46547RSAaY = dArr;
        new zzln(dArr, 0, false);
    }

    public zzln() {
        this(f46547RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m43347qkFVOXoB(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46548VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43350RSAaYbLdHgwGP(i));
        }
        int i3 = i + 1;
        double[] dArr = this.f46549EcrQTnpuWeUz;
        int length = dArr.length;
        if (i2 < length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[m43347qkFVOXoB(length)];
            System.arraycopy(this.f46549EcrQTnpuWeUz, 0, dArr2, 0, i);
            System.arraycopy(this.f46549EcrQTnpuWeUz, i, dArr2, i3, this.f46548VOXoBRSAa - i);
            this.f46549EcrQTnpuWeUz = dArr2;
        }
        this.f46549EcrQTnpuWeUz[i] = dDoubleValue;
        this.f46548VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m43232ixm();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzln)) {
            return super.addAll(collection);
        }
        zzln zzlnVar = (zzln) collection;
        int i = zzlnVar.f46548VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f46548VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f46549EcrQTnpuWeUz;
        if (i3 > dArr.length) {
            this.f46549EcrQTnpuWeUz = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(zzlnVar.f46549EcrQTnpuWeUz, 0, this.f46549EcrQTnpuWeUz, this.f46548VOXoBRSAa, zzlnVar.f46548VOXoBRSAa);
        this.f46548VOXoBRSAa = i3;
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
        if (!(obj instanceof zzln)) {
            return super.equals(obj);
        }
        zzln zzlnVar = (zzln) obj;
        if (this.f46548VOXoBRSAa != zzlnVar.f46548VOXoBRSAa) {
            return false;
        }
        double[] dArr = zzlnVar.f46549EcrQTnpuWeUz;
        for (int i = 0; i < this.f46548VOXoBRSAa; i++) {
            if (Double.doubleToLongBits(this.f46549EcrQTnpuWeUz[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m43351zyhKq(i);
        return Double.valueOf(this.f46549EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f46548VOXoBRSAa; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f46549EcrQTnpuWeUz[i2]);
            Charset charset = zzmo.f46626zyhKqkFVOX;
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
        int i = this.f46548VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f46549EcrQTnpuWeUz[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m43232ixm();
        m43351zyhKq(i);
        double[] dArr = this.f46549EcrQTnpuWeUz;
        double d = dArr[i];
        int i2 = this.f46548VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f46548VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m43232ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f46549EcrQTnpuWeUz;
        System.arraycopy(dArr, i2, dArr, i, this.f46548VOXoBRSAa - i2);
        this.f46548VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m43232ixm();
        m43351zyhKq(i);
        double[] dArr = this.f46549EcrQTnpuWeUz;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46548VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m43348DjtfZs(int i) {
        int length = this.f46549EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f46549EcrQTnpuWeUz = new double[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m43347qkFVOXoB(length);
        }
        this.f46549EcrQTnpuWeUz = Arrays.copyOf(this.f46549EcrQTnpuWeUz, length);
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzmh mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46548VOXoBRSAa) {
            return new zzln(i == 0 ? f46547RSAaY : Arrays.copyOf(this.f46549EcrQTnpuWeUz, i), this.f46548VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final String m43350RSAaYbLdHgwGP(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46548VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m43351zyhKq(int i) {
        if (i < 0 || i >= this.f46548VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43350RSAaYbLdHgwGP(i));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final double m43352jtfZsNJMlC(int i) {
        m43351zyhKq(i);
        return this.f46549EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m43353qkFVOXoBRSAaY(double d) {
        m43232ixm();
        int i = this.f46548VOXoBRSAa;
        int length = this.f46549EcrQTnpuWeUz.length;
        if (i == length) {
            double[] dArr = new double[m43347qkFVOXoB(length)];
            System.arraycopy(this.f46549EcrQTnpuWeUz, 0, dArr, 0, this.f46548VOXoBRSAa);
            this.f46549EcrQTnpuWeUz = dArr;
        }
        double[] dArr2 = this.f46549EcrQTnpuWeUz;
        int i2 = this.f46548VOXoBRSAa;
        this.f46548VOXoBRSAa = i2 + 1;
        dArr2[i2] = d;
    }

    public zzln(double[] dArr, int i, boolean z) {
        super(z);
        this.f46549EcrQTnpuWeUz = dArr;
        this.f46548VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m43353qkFVOXoBRSAaY(((Double) obj).doubleValue());
        return true;
    }
}
