package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzief extends zzicm implements RandomAccess, zziem, zzify {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f43464RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzief f43465LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43466VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f43467EcrQTnpuWeUz;

    static {
        int[] iArr = new int[0];
        f43464RSAaY = iArr;
        f43465LdHgwGPDjtfZsNJM = new zzief(iArr, 0, false);
    }

    public zzief() {
        this(f43464RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m39637DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzief m39638RSAaYb() {
        return f43465LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43466VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39643zyhKq(i));
        }
        int i3 = i + 1;
        int[] iArr = this.f43467EcrQTnpuWeUz;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[m39637DjtfZs(length)];
            System.arraycopy(this.f43467EcrQTnpuWeUz, 0, iArr2, 0, i);
            System.arraycopy(this.f43467EcrQTnpuWeUz, i, iArr2, i3, this.f43466VOXoBRSAa - i);
            this.f43467EcrQTnpuWeUz = iArr2;
        }
        this.f43467EcrQTnpuWeUz[i] = iIntValue;
        this.f43466VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m39293ixm();
        collection.getClass();
        if (!(collection instanceof zzief)) {
            return super.addAll(collection);
        }
        zzief zziefVar = (zzief) collection;
        int i = zziefVar.f43466VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f43466VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f43467EcrQTnpuWeUz;
        if (i3 > iArr.length) {
            this.f43467EcrQTnpuWeUz = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(zziefVar.f43467EcrQTnpuWeUz, 0, this.f43467EcrQTnpuWeUz, this.f43466VOXoBRSAa, zziefVar.f43466VOXoBRSAa);
        this.f43466VOXoBRSAa = i3;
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
        if (!(obj instanceof zzief)) {
            return super.equals(obj);
        }
        zzief zziefVar = (zzief) obj;
        if (this.f43466VOXoBRSAa != zziefVar.f43466VOXoBRSAa) {
            return false;
        }
        int[] iArr = zziefVar.f43467EcrQTnpuWeUz;
        for (int i = 0; i < this.f43466VOXoBRSAa; i++) {
            if (this.f43467EcrQTnpuWeUz[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m39641qkFVOXoB(i);
        return Integer.valueOf(this.f43467EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f43466VOXoBRSAa; i2++) {
            i = (i * 31) + this.f43467EcrQTnpuWeUz[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f43466VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f43467EcrQTnpuWeUz[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m39293ixm();
        m39641qkFVOXoB(i);
        int[] iArr = this.f43467EcrQTnpuWeUz;
        int i2 = iArr[i];
        int i3 = this.f43466VOXoBRSAa;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f43466VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m39293ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f43467EcrQTnpuWeUz;
        System.arraycopy(iArr, i2, iArr, i, this.f43466VOXoBRSAa - i2);
        this.f43466VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        return Integer.valueOf(m39644jtfZsNJMlC(i, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43466VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zziem mo39315YbLdHgw(int i) {
        if (i >= this.f43466VOXoBRSAa) {
            return new zzief(i == 0 ? f43464RSAaY : Arrays.copyOf(this.f43467EcrQTnpuWeUz, i), this.f43466VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zziem
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void mo39640LdHgwGPDjtfZ(int i) {
        m39293ixm();
        int i2 = this.f43466VOXoBRSAa;
        int length = this.f43467EcrQTnpuWeUz.length;
        if (i2 == length) {
            int[] iArr = new int[m39637DjtfZs(length)];
            System.arraycopy(this.f43467EcrQTnpuWeUz, 0, iArr, 0, this.f43466VOXoBRSAa);
            this.f43467EcrQTnpuWeUz = iArr;
        }
        int[] iArr2 = this.f43467EcrQTnpuWeUz;
        int i3 = this.f43466VOXoBRSAa;
        this.f43466VOXoBRSAa = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m39641qkFVOXoB(int i) {
        if (i < 0 || i >= this.f43466VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39643zyhKq(i));
        }
    }

    @Override // com.google.android.gms.internal.ads.zziem
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int mo39642EcrQTnpuWeUz(int i) {
        m39641qkFVOXoB(i);
        return this.f43467EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m39643zyhKq(int i) {
        int i2 = this.f43466VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m39644jtfZsNJMlC(int i, int i2) {
        m39293ixm();
        m39641qkFVOXoB(i);
        int[] iArr = this.f43467EcrQTnpuWeUz;
        int i3 = iArr[i];
        iArr[i] = i2;
        return i3;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39645qkFVOXoBRSAaY(int i) {
        int length = this.f43467EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f43467EcrQTnpuWeUz = new int[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m39637DjtfZs(length);
        }
        this.f43467EcrQTnpuWeUz = Arrays.copyOf(this.f43467EcrQTnpuWeUz, length);
    }

    public zzief(int[] iArr, int i, boolean z) {
        super(z);
        this.f43467EcrQTnpuWeUz = iArr;
        this.f43466VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        mo39640LdHgwGPDjtfZ(((Integer) obj).intValue());
        return true;
    }
}
