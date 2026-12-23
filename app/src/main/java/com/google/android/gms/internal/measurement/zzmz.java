package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzmz extends zzkt implements RandomAccess, zzmm, zzns {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final long[] f46645RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzmz f46646LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46647VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long[] f46648EcrQTnpuWeUz;

    static {
        long[] jArr = new long[0];
        f46645RSAaY = jArr;
        f46646LdHgwGPDjtfZsNJM = new zzmz(jArr, 0, false);
    }

    public zzmz() {
        this(f46645RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static int m43444DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzmz m43445RSAaYb() {
        return f46646LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final void m43446qkFVOXoB(int i) {
        if (i < 0 || i >= this.f46647VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43447zyhKq(i));
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final String m43447zyhKq(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46647VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46647VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43447zyhKq(i));
        }
        int i3 = i + 1;
        long[] jArr = this.f46648EcrQTnpuWeUz;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[m43444DjtfZs(length)];
            System.arraycopy(this.f46648EcrQTnpuWeUz, 0, jArr2, 0, i);
            System.arraycopy(this.f46648EcrQTnpuWeUz, i, jArr2, i3, this.f46647VOXoBRSAa - i);
            this.f46648EcrQTnpuWeUz = jArr2;
        }
        this.f46648EcrQTnpuWeUz[i] = jLongValue;
        this.f46647VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m43232ixm();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzmz)) {
            return super.addAll(collection);
        }
        zzmz zzmzVar = (zzmz) collection;
        int i = zzmzVar.f46647VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f46647VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f46648EcrQTnpuWeUz;
        if (i3 > jArr.length) {
            this.f46648EcrQTnpuWeUz = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(zzmzVar.f46648EcrQTnpuWeUz, 0, this.f46648EcrQTnpuWeUz, this.f46647VOXoBRSAa, zzmzVar.f46647VOXoBRSAa);
        this.f46647VOXoBRSAa = i3;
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
        if (!(obj instanceof zzmz)) {
            return super.equals(obj);
        }
        zzmz zzmzVar = (zzmz) obj;
        if (this.f46647VOXoBRSAa != zzmzVar.f46647VOXoBRSAa) {
            return false;
        }
        long[] jArr = zzmzVar.f46648EcrQTnpuWeUz;
        for (int i = 0; i < this.f46647VOXoBRSAa; i++) {
            if (this.f46648EcrQTnpuWeUz[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m43446qkFVOXoB(i);
        return Long.valueOf(this.f46648EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f46647VOXoBRSAa; i2++) {
            long j = this.f46648EcrQTnpuWeUz[i2];
            Charset charset = zzmo.f46626zyhKqkFVOX;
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
        int i = this.f46647VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f46648EcrQTnpuWeUz[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m43232ixm();
        m43446qkFVOXoB(i);
        long[] jArr = this.f46648EcrQTnpuWeUz;
        long j = jArr[i];
        int i2 = this.f46647VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f46647VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m43232ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f46648EcrQTnpuWeUz;
        System.arraycopy(jArr, i2, jArr, i, this.f46647VOXoBRSAa - i2);
        this.f46647VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m43232ixm();
        m43446qkFVOXoB(i);
        long[] jArr = this.f46648EcrQTnpuWeUz;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46647VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: merged with bridge method [inline-methods] */
    public final zzmm mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46647VOXoBRSAa) {
            return new zzmz(i == 0 ? f46645RSAaY : Arrays.copyOf(this.f46648EcrQTnpuWeUz, i), this.f46647VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzmm
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final long mo43430x6428a58a(int i) {
        m43446qkFVOXoB(i);
        return this.f46648EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m43448jtfZsNJMlC(long j) {
        m43232ixm();
        int i = this.f46647VOXoBRSAa;
        int length = this.f46648EcrQTnpuWeUz.length;
        if (i == length) {
            long[] jArr = new long[m43444DjtfZs(length)];
            System.arraycopy(this.f46648EcrQTnpuWeUz, 0, jArr, 0, this.f46647VOXoBRSAa);
            this.f46648EcrQTnpuWeUz = jArr;
        }
        long[] jArr2 = this.f46648EcrQTnpuWeUz;
        int i2 = this.f46647VOXoBRSAa;
        this.f46647VOXoBRSAa = i2 + 1;
        jArr2[i2] = j;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m43449qkFVOXoBRSAaY(int i) {
        int length = this.f46648EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f46648EcrQTnpuWeUz = new long[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m43444DjtfZs(length);
        }
        this.f46648EcrQTnpuWeUz = Arrays.copyOf(this.f46648EcrQTnpuWeUz, length);
    }

    public zzmz(long[] jArr, int i, boolean z) {
        super(z);
        this.f46648EcrQTnpuWeUz = jArr;
        this.f46647VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m43448jtfZsNJMlC(((Long) obj).longValue());
        return true;
    }
}
