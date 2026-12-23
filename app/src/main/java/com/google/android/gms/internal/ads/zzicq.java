package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzicq extends zzicm implements RandomAccess, zzieg, zzify {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final boolean[] f43321RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzicq f43322LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43323VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean[] f43324EcrQTnpuWeUz;

    static {
        boolean[] zArr = new boolean[0];
        f43321RSAaY = zArr;
        f43322LdHgwGPDjtfZsNJM = new zzicq(zArr, 0, false);
    }

    public zzicq() {
        this(f43321RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m39312DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final void m39313qkFVOXoB(int i) {
        if (i < 0 || i >= this.f43323VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39316zyhKq(i));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43323VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39316zyhKq(i));
        }
        int i3 = i + 1;
        boolean[] zArr = this.f43324EcrQTnpuWeUz;
        int length = zArr.length;
        if (i2 < length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[m39312DjtfZs(length)];
            System.arraycopy(this.f43324EcrQTnpuWeUz, 0, zArr2, 0, i);
            System.arraycopy(this.f43324EcrQTnpuWeUz, i, zArr2, i3, this.f43323VOXoBRSAa - i);
            this.f43324EcrQTnpuWeUz = zArr2;
        }
        this.f43324EcrQTnpuWeUz[i] = zBooleanValue;
        this.f43323VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m39293ixm();
        collection.getClass();
        if (!(collection instanceof zzicq)) {
            return super.addAll(collection);
        }
        zzicq zzicqVar = (zzicq) collection;
        int i = zzicqVar.f43323VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f43323VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f43324EcrQTnpuWeUz;
        if (i3 > zArr.length) {
            this.f43324EcrQTnpuWeUz = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(zzicqVar.f43324EcrQTnpuWeUz, 0, this.f43324EcrQTnpuWeUz, this.f43323VOXoBRSAa, zzicqVar.f43323VOXoBRSAa);
        this.f43323VOXoBRSAa = i3;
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
        if (!(obj instanceof zzicq)) {
            return super.equals(obj);
        }
        zzicq zzicqVar = (zzicq) obj;
        if (this.f43323VOXoBRSAa != zzicqVar.f43323VOXoBRSAa) {
            return false;
        }
        boolean[] zArr = zzicqVar.f43324EcrQTnpuWeUz;
        for (int i = 0; i < this.f43323VOXoBRSAa; i++) {
            if (this.f43324EcrQTnpuWeUz[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m39313qkFVOXoB(i);
        return Boolean.valueOf(this.f43324EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM39649zyhKqkFVOX = 1;
        for (int i = 0; i < this.f43323VOXoBRSAa; i++) {
            iM39649zyhKqkFVOX = (iM39649zyhKqkFVOX * 31) + zzier.m39649zyhKqkFVOX(this.f43324EcrQTnpuWeUz[i]);
        }
        return iM39649zyhKqkFVOX;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f43323VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f43324EcrQTnpuWeUz[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m39293ixm();
        m39313qkFVOXoB(i);
        boolean[] zArr = this.f43324EcrQTnpuWeUz;
        boolean z = zArr[i];
        int i2 = this.f43323VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f43323VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m39293ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f43324EcrQTnpuWeUz;
        System.arraycopy(zArr, i2, zArr, i, this.f43323VOXoBRSAa - i2);
        this.f43323VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m39293ixm();
        m39313qkFVOXoB(i);
        boolean[] zArr = this.f43324EcrQTnpuWeUz;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43323VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzieg mo39315YbLdHgw(int i) {
        if (i >= this.f43323VOXoBRSAa) {
            return new zzicq(i == 0 ? f43321RSAaY : Arrays.copyOf(this.f43324EcrQTnpuWeUz, i), this.f43323VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m39316zyhKq(int i) {
        int i2 = this.f43323VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m39317jtfZsNJMlC(int i) {
        m39313qkFVOXoB(i);
        return this.f43324EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39318qkFVOXoBRSAaY(boolean z) {
        m39293ixm();
        int i = this.f43323VOXoBRSAa;
        int length = this.f43324EcrQTnpuWeUz.length;
        if (i == length) {
            boolean[] zArr = new boolean[m39312DjtfZs(length)];
            System.arraycopy(this.f43324EcrQTnpuWeUz, 0, zArr, 0, this.f43323VOXoBRSAa);
            this.f43324EcrQTnpuWeUz = zArr;
        }
        boolean[] zArr2 = this.f43324EcrQTnpuWeUz;
        int i2 = this.f43323VOXoBRSAa;
        this.f43323VOXoBRSAa = i2 + 1;
        zArr2[i2] = z;
    }

    public zzicq(boolean[] zArr, int i, boolean z) {
        super(z);
        this.f43324EcrQTnpuWeUz = zArr;
        this.f43323VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m39318qkFVOXoBRSAaY(((Boolean) obj).booleanValue());
        return true;
    }
}
