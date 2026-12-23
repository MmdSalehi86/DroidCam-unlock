package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzifd extends zzicm implements RandomAccess, zziep, zzify {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final long[] f43500RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzifd f43501LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43502VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long[] f43503EcrQTnpuWeUz;

    static {
        long[] jArr = new long[0];
        f43500RSAaY = jArr;
        f43501LdHgwGPDjtfZsNJM = new zzifd(jArr, 0, false);
    }

    public zzifd() {
        this(f43500RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private final void m39664DjtfZs(int i) {
        if (i < 0 || i >= this.f43502VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39665qkFVOXoB(i));
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final String m39665qkFVOXoB(int i) {
        int i2 = this.f43502VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzifd m39666jtfZsNJMlC() {
        return f43501LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private static int m39667qkFVOXoBRSAaY(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43502VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39665qkFVOXoB(i));
        }
        int i3 = i + 1;
        long[] jArr = this.f43503EcrQTnpuWeUz;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[m39667qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f43503EcrQTnpuWeUz, 0, jArr2, 0, i);
            System.arraycopy(this.f43503EcrQTnpuWeUz, i, jArr2, i3, this.f43502VOXoBRSAa - i);
            this.f43503EcrQTnpuWeUz = jArr2;
        }
        this.f43503EcrQTnpuWeUz[i] = jLongValue;
        this.f43502VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m39293ixm();
        collection.getClass();
        if (!(collection instanceof zzifd)) {
            return super.addAll(collection);
        }
        zzifd zzifdVar = (zzifd) collection;
        int i = zzifdVar.f43502VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f43502VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f43503EcrQTnpuWeUz;
        if (i3 > jArr.length) {
            this.f43503EcrQTnpuWeUz = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(zzifdVar.f43503EcrQTnpuWeUz, 0, this.f43503EcrQTnpuWeUz, this.f43502VOXoBRSAa, zzifdVar.f43502VOXoBRSAa);
        this.f43502VOXoBRSAa = i3;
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
        if (!(obj instanceof zzifd)) {
            return super.equals(obj);
        }
        zzifd zzifdVar = (zzifd) obj;
        if (this.f43502VOXoBRSAa != zzifdVar.f43502VOXoBRSAa) {
            return false;
        }
        long[] jArr = zzifdVar.f43503EcrQTnpuWeUz;
        for (int i = 0; i < this.f43502VOXoBRSAa; i++) {
            if (this.f43503EcrQTnpuWeUz[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m39664DjtfZs(i);
        return Long.valueOf(this.f43503EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f43502VOXoBRSAa; i2++) {
            long j = this.f43503EcrQTnpuWeUz[i2];
            byte[] bArr = zzier.f43471zyhKqkFVOX;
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
        int i = this.f43502VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f43503EcrQTnpuWeUz[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m39293ixm();
        m39664DjtfZs(i);
        long[] jArr = this.f43503EcrQTnpuWeUz;
        long j = jArr[i];
        int i2 = this.f43502VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f43502VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m39293ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f43503EcrQTnpuWeUz;
        System.arraycopy(jArr, i2, jArr, i, this.f43502VOXoBRSAa - i2);
        this.f43502VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        return Long.valueOf(m39668RSAaYb(i, ((Long) obj).longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43502VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m39668RSAaYb(int i, long j) {
        m39293ixm();
        m39664DjtfZs(i);
        long[] jArr = this.f43503EcrQTnpuWeUz;
        long j2 = jArr[i];
        jArr[i] = j;
        return j2;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m39669LdHgwGPDjtfZ(int i) {
        int length = this.f43503EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f43503EcrQTnpuWeUz = new long[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m39667qkFVOXoBRSAaY(length);
        }
        this.f43503EcrQTnpuWeUz = Arrays.copyOf(this.f43503EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final long m39670x6428a58a(int i) {
        m39664DjtfZs(i);
        return this.f43503EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: merged with bridge method [inline-methods] */
    public final zziep mo39315YbLdHgw(int i) {
        if (i >= this.f43502VOXoBRSAa) {
            return new zzifd(i == 0 ? f43500RSAaY : Arrays.copyOf(this.f43503EcrQTnpuWeUz, i), this.f43502VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zziep
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo39647puWeUzyhK(long j) {
        m39293ixm();
        int i = this.f43502VOXoBRSAa;
        int length = this.f43503EcrQTnpuWeUz.length;
        if (i == length) {
            long[] jArr = new long[m39667qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f43503EcrQTnpuWeUz, 0, jArr, 0, this.f43502VOXoBRSAa);
            this.f43503EcrQTnpuWeUz = jArr;
        }
        long[] jArr2 = this.f43503EcrQTnpuWeUz;
        int i2 = this.f43502VOXoBRSAa;
        this.f43502VOXoBRSAa = i2 + 1;
        jArr2[i2] = j;
    }

    public zzifd(long[] jArr, int i, boolean z) {
        super(z);
        this.f43503EcrQTnpuWeUz = jArr;
        this.f43502VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        mo39647puWeUzyhK(((Long) obj).longValue());
        return true;
    }
}
