package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzidl extends zzicm implements RandomAccess, zzieh, zzify {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final double[] f43375RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzidl f43376LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43377VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public double[] f43378EcrQTnpuWeUz;

    static {
        double[] dArr = new double[0];
        f43375RSAaY = dArr;
        f43376LdHgwGPDjtfZsNJM = new zzidl(dArr, 0, false);
    }

    public zzidl() {
        this(f43375RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m39535DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43377VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39539zyhKq(i));
        }
        int i3 = i + 1;
        double[] dArr = this.f43378EcrQTnpuWeUz;
        int length = dArr.length;
        if (i2 < length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[m39535DjtfZs(length)];
            System.arraycopy(this.f43378EcrQTnpuWeUz, 0, dArr2, 0, i);
            System.arraycopy(this.f43378EcrQTnpuWeUz, i, dArr2, i3, this.f43377VOXoBRSAa - i);
            this.f43378EcrQTnpuWeUz = dArr2;
        }
        this.f43378EcrQTnpuWeUz[i] = dDoubleValue;
        this.f43377VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m39293ixm();
        collection.getClass();
        if (!(collection instanceof zzidl)) {
            return super.addAll(collection);
        }
        zzidl zzidlVar = (zzidl) collection;
        int i = zzidlVar.f43377VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f43377VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f43378EcrQTnpuWeUz;
        if (i3 > dArr.length) {
            this.f43378EcrQTnpuWeUz = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(zzidlVar.f43378EcrQTnpuWeUz, 0, this.f43378EcrQTnpuWeUz, this.f43377VOXoBRSAa, zzidlVar.f43377VOXoBRSAa);
        this.f43377VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidl)) {
            return super.equals(obj);
        }
        zzidl zzidlVar = (zzidl) obj;
        if (this.f43377VOXoBRSAa != zzidlVar.f43377VOXoBRSAa) {
            return false;
        }
        double[] dArr = zzidlVar.f43378EcrQTnpuWeUz;
        for (int i = 0; i < this.f43377VOXoBRSAa; i++) {
            if (Double.doubleToLongBits(this.f43378EcrQTnpuWeUz[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m39538qkFVOXoB(i);
        return Double.valueOf(this.f43378EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f43377VOXoBRSAa; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f43378EcrQTnpuWeUz[i2]);
            byte[] bArr = zzier.f43471zyhKqkFVOX;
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
        int i = this.f43377VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f43378EcrQTnpuWeUz[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m39293ixm();
        m39538qkFVOXoB(i);
        double[] dArr = this.f43378EcrQTnpuWeUz;
        double d = dArr[i];
        int i2 = this.f43377VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f43377VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m39293ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f43378EcrQTnpuWeUz;
        System.arraycopy(dArr, i2, dArr, i, this.f43377VOXoBRSAa - i2);
        this.f43377VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        m39293ixm();
        m39538qkFVOXoB(i);
        double[] dArr = this.f43378EcrQTnpuWeUz;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43377VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzieh mo39315YbLdHgw(int i) {
        if (i >= this.f43377VOXoBRSAa) {
            return new zzidl(i == 0 ? f43375RSAaY : Arrays.copyOf(this.f43378EcrQTnpuWeUz, i), this.f43377VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m39537LdHgwGPDjtfZ(int i) {
        int length = this.f43378EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f43378EcrQTnpuWeUz = new double[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m39535DjtfZs(length);
        }
        this.f43378EcrQTnpuWeUz = Arrays.copyOf(this.f43378EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m39538qkFVOXoB(int i) {
        if (i < 0 || i >= this.f43377VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39539zyhKq(i));
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m39539zyhKq(int i) {
        int i2 = this.f43377VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final double m39540jtfZsNJMlC(int i) {
        m39538qkFVOXoB(i);
        return this.f43378EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39541qkFVOXoBRSAaY(double d) {
        m39293ixm();
        int i = this.f43377VOXoBRSAa;
        int length = this.f43378EcrQTnpuWeUz.length;
        if (i == length) {
            double[] dArr = new double[m39535DjtfZs(length)];
            System.arraycopy(this.f43378EcrQTnpuWeUz, 0, dArr, 0, this.f43377VOXoBRSAa);
            this.f43378EcrQTnpuWeUz = dArr;
        }
        double[] dArr2 = this.f43378EcrQTnpuWeUz;
        int i2 = this.f43377VOXoBRSAa;
        this.f43377VOXoBRSAa = i2 + 1;
        dArr2[i2] = d;
    }

    public zzidl(double[] dArr, int i, boolean z) {
        super(z);
        this.f43378EcrQTnpuWeUz = dArr;
        this.f43377VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m39541qkFVOXoBRSAaY(((Double) obj).doubleValue());
        return true;
    }
}
