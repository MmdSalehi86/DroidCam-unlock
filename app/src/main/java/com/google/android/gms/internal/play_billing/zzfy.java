package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzfy extends zzds implements RandomAccess, zzfl {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final long[] f47169RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f47170VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long[] f47171EcrQTnpuWeUz;

    static {
        long[] jArr = new long[0];
        f47169RSAaY = jArr;
        new zzfy(jArr, 0, false);
    }

    public zzfy() {
        this(f47169RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static int m44268DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final String m44269qkFVOXoB(int i) {
        return "Index:" + i + ", Size:" + this.f47170VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final void m44270zyhKq(int i) {
        if (i < 0 || i >= this.f47170VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m44269qkFVOXoB(i));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        m44070ixm();
        if (i < 0 || i > (i2 = this.f47170VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m44269qkFVOXoB(i));
        }
        int i3 = i + 1;
        long[] jArr = this.f47171EcrQTnpuWeUz;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[m44268DjtfZs(length)];
            System.arraycopy(this.f47171EcrQTnpuWeUz, 0, jArr2, 0, i);
            System.arraycopy(this.f47171EcrQTnpuWeUz, i, jArr2, i3, this.f47170VOXoBRSAa - i);
            this.f47171EcrQTnpuWeUz = jArr2;
        }
        this.f47171EcrQTnpuWeUz[i] = jLongValue;
        this.f47170VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m44070ixm();
        Charset charset = zzfm.f47150zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzfy)) {
            return super.addAll(collection);
        }
        zzfy zzfyVar = (zzfy) collection;
        int i = zzfyVar.f47170VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f47170VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f47171EcrQTnpuWeUz;
        if (i3 > jArr.length) {
            this.f47171EcrQTnpuWeUz = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(zzfyVar.f47171EcrQTnpuWeUz, 0, this.f47171EcrQTnpuWeUz, this.f47170VOXoBRSAa, zzfyVar.f47170VOXoBRSAa);
        this.f47170VOXoBRSAa = i3;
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
        if (!(obj instanceof zzfy)) {
            return super.equals(obj);
        }
        zzfy zzfyVar = (zzfy) obj;
        if (this.f47170VOXoBRSAa != zzfyVar.f47170VOXoBRSAa) {
            return false;
        }
        long[] jArr = zzfyVar.f47171EcrQTnpuWeUz;
        for (int i = 0; i < this.f47170VOXoBRSAa; i++) {
            if (this.f47171EcrQTnpuWeUz[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m44270zyhKq(i);
        return Long.valueOf(this.f47171EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f47170VOXoBRSAa; i2++) {
            long j = this.f47171EcrQTnpuWeUz[i2];
            Charset charset = zzfm.f47150zyhKqkFVOX;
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
        int i = this.f47170VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f47171EcrQTnpuWeUz[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m44070ixm();
        m44270zyhKq(i);
        long[] jArr = this.f47171EcrQTnpuWeUz;
        long j = jArr[i];
        int i2 = this.f47170VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f47170VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m44070ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f47171EcrQTnpuWeUz;
        System.arraycopy(jArr, i2, jArr, i, this.f47170VOXoBRSAa - i2);
        this.f47170VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m44070ixm();
        m44270zyhKq(i);
        long[] jArr = this.f47171EcrQTnpuWeUz;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f47170VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m44271RSAaYb(int i) {
        m44270zyhKq(i);
        return this.f47171EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfl
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzfl mo44090xb13f1487(int i) {
        if (i >= this.f47170VOXoBRSAa) {
            return new zzfy(i == 0 ? f47169RSAaY : Arrays.copyOf(this.f47171EcrQTnpuWeUz, i), this.f47170VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m44272jtfZsNJMlC(long j) {
        m44070ixm();
        int i = this.f47170VOXoBRSAa;
        int length = this.f47171EcrQTnpuWeUz.length;
        if (i == length) {
            long[] jArr = new long[m44268DjtfZs(length)];
            System.arraycopy(this.f47171EcrQTnpuWeUz, 0, jArr, 0, this.f47170VOXoBRSAa);
            this.f47171EcrQTnpuWeUz = jArr;
        }
        long[] jArr2 = this.f47171EcrQTnpuWeUz;
        int i2 = this.f47170VOXoBRSAa;
        this.f47170VOXoBRSAa = i2 + 1;
        jArr2[i2] = j;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m44273qkFVOXoBRSAaY(int i) {
        int length = this.f47171EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f47171EcrQTnpuWeUz = new long[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m44268DjtfZs(length);
        }
        this.f47171EcrQTnpuWeUz = Arrays.copyOf(this.f47171EcrQTnpuWeUz, length);
    }

    public zzfy(long[] jArr, int i, boolean z) {
        super(z);
        this.f47171EcrQTnpuWeUz = jArr;
        this.f47170VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzds, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m44272jtfZsNJMlC(((Long) obj).longValue());
        return true;
    }
}
