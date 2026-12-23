package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzep extends zzds implements RandomAccess, zzfl {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final double[] f47072RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47073VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public double[] f47074EcrQTnpuWeUz;

    static {
        double[] dArr = new double[0];
        f47072RSAaY = dArr;
        new zzep(dArr, 0, false);
    }

    public zzep() {
        this(f47072RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m44179DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47073VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44181qkFVOXoB(i));
        }
        int i3 = i + 1;
        double[] dArr = this.f47074EcrQTnpuWeUz;
        int length = dArr.length;
        if (i2 < length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[m44179DjtfZs(length)];
            System.arraycopy(this.f47074EcrQTnpuWeUz, 0, dArr2, 0, i);
            System.arraycopy(this.f47074EcrQTnpuWeUz, i, dArr2, i3, this.f47073VOXoBRSAa - i);
            this.f47074EcrQTnpuWeUz = dArr2;
        }
        this.f47074EcrQTnpuWeUz[i] = dDoubleValue;
        this.f47073VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m44070ixm();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzep)) {
            return super.addAll(collection);
        }
        zzep zzepVar = (zzep) collection;
        int i = zzepVar.f47073VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f47073VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f47074EcrQTnpuWeUz;
        if (i3 > dArr.length) {
            this.f47074EcrQTnpuWeUz = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(zzepVar.f47074EcrQTnpuWeUz, 0, this.f47074EcrQTnpuWeUz, this.f47073VOXoBRSAa, zzepVar.f47073VOXoBRSAa);
        this.f47073VOXoBRSAa = i3;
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
        if (!(obj instanceof zzep)) {
            return super.equals(obj);
        }
        zzep zzepVar = (zzep) obj;
        if (this.f47073VOXoBRSAa != zzepVar.f47073VOXoBRSAa) {
            return false;
        }
        double[] dArr = zzepVar.f47074EcrQTnpuWeUz;
        for (int i = 0; i < this.f47073VOXoBRSAa; i++) {
            if (Double.doubleToLongBits(this.f47074EcrQTnpuWeUz[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m44182zyhKq(i);
        return Double.valueOf(this.f47074EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f47073VOXoBRSAa; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f47074EcrQTnpuWeUz[i2]);
            Charset charset = zzfm.f47150zyhKqkFVOX;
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
        int i = this.f47073VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f47074EcrQTnpuWeUz[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m44070ixm();
        m44182zyhKq(i);
        double[] dArr = this.f47074EcrQTnpuWeUz;
        double d = dArr[i];
        int i2 = this.f47073VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f47073VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m44070ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f47074EcrQTnpuWeUz;
        System.arraycopy(dArr, i2, dArr, i, this.f47073VOXoBRSAa - i2);
        this.f47073VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m44070ixm();
        m44182zyhKq(i);
        double[] dArr = this.f47074EcrQTnpuWeUz;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47073VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final double m44180RSAaYb(int i) {
        m44182zyhKq(i);
        return this.f47074EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47073VOXoBRSAa) {
            return new zzep(i == 0 ? f47072RSAaY : Arrays.copyOf(this.f47074EcrQTnpuWeUz, i), this.f47073VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m44181qkFVOXoB(int i) {
        return "Index:" + i + ", Size:" + this.f47073VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m44182zyhKq(int i) {
        if (i < 0 || i >= this.f47073VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44181qkFVOXoB(i));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m44183jtfZsNJMlC(double d) {
        m44070ixm();
        int i = this.f47073VOXoBRSAa;
        int length = this.f47074EcrQTnpuWeUz.length;
        if (i == length) {
            double[] dArr = new double[m44179DjtfZs(length)];
            System.arraycopy(this.f47074EcrQTnpuWeUz, 0, dArr, 0, this.f47073VOXoBRSAa);
            this.f47074EcrQTnpuWeUz = dArr;
        }
        double[] dArr2 = this.f47074EcrQTnpuWeUz;
        int i2 = this.f47073VOXoBRSAa;
        this.f47073VOXoBRSAa = i2 + 1;
        dArr2[i2] = d;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44184qkFVOXoBRSAaY(int i) {
        int length = this.f47074EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f47074EcrQTnpuWeUz = new double[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m44179DjtfZs(length);
        }
        this.f47074EcrQTnpuWeUz = Arrays.copyOf(this.f47074EcrQTnpuWeUz, length);
    }

    public zzep(double[] dArr, int i, boolean z) {
        super(z);
        this.f47074EcrQTnpuWeUz = dArr;
        this.f47073VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m44183jtfZsNJMlC(((Double) obj).doubleValue());
        return true;
    }
}
