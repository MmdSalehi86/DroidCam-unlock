package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzmf extends zzkt implements RandomAccess, zzml, zzns {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f46621RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzmf f46622LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46623VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f46624EcrQTnpuWeUz;

    static {
        int[] iArr = new int[0];
        f46621RSAaY = iArr;
        f46622LdHgwGPDjtfZsNJM = new zzmf(iArr, 0, false);
    }

    public zzmf() {
        this(f46621RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzmf m43421RSAaYb() {
        return f46622LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m43422qkFVOXoBRSAaY(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46623VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43426qkFVOXoB(i));
        }
        int i3 = i + 1;
        int[] iArr = this.f46624EcrQTnpuWeUz;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[m43422qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f46624EcrQTnpuWeUz, 0, iArr2, 0, i);
            System.arraycopy(this.f46624EcrQTnpuWeUz, i, iArr2, i3, this.f46623VOXoBRSAa - i);
            this.f46624EcrQTnpuWeUz = iArr2;
        }
        this.f46624EcrQTnpuWeUz[i] = iIntValue;
        this.f46623VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m43232ixm();
        Charset charset = zzmo.f46626zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzmf)) {
            return super.addAll(collection);
        }
        zzmf zzmfVar = (zzmf) collection;
        int i = zzmfVar.f46623VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f46623VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f46624EcrQTnpuWeUz;
        if (i3 > iArr.length) {
            this.f46624EcrQTnpuWeUz = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(zzmfVar.f46624EcrQTnpuWeUz, 0, this.f46624EcrQTnpuWeUz, this.f46623VOXoBRSAa, zzmfVar.f46623VOXoBRSAa);
        this.f46623VOXoBRSAa = i3;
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
        if (!(obj instanceof zzmf)) {
            return super.equals(obj);
        }
        zzmf zzmfVar = (zzmf) obj;
        if (this.f46623VOXoBRSAa != zzmfVar.f46623VOXoBRSAa) {
            return false;
        }
        int[] iArr = zzmfVar.f46624EcrQTnpuWeUz;
        for (int i = 0; i < this.f46623VOXoBRSAa; i++) {
            if (this.f46624EcrQTnpuWeUz[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m43423DjtfZs(i);
        return Integer.valueOf(this.f46624EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f46623VOXoBRSAa; i2++) {
            i = (i * 31) + this.f46624EcrQTnpuWeUz[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f46623VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f46624EcrQTnpuWeUz[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m43232ixm();
        m43423DjtfZs(i);
        int[] iArr = this.f46624EcrQTnpuWeUz;
        int i2 = iArr[i];
        int i3 = this.f46623VOXoBRSAa;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f46623VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m43232ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f46624EcrQTnpuWeUz;
        System.arraycopy(iArr, i2, iArr, i, this.f46623VOXoBRSAa - i2);
        this.f46623VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m43232ixm();
        m43423DjtfZs(i);
        int[] iArr = this.f46624EcrQTnpuWeUz;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46623VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m43423DjtfZs(int i) {
        if (i < 0 || i >= this.f46623VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43426qkFVOXoB(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzml mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46623VOXoBRSAa) {
            return new zzmf(i == 0 ? f46621RSAaY : Arrays.copyOf(this.f46624EcrQTnpuWeUz, i), this.f46623VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m43425LdHgwGPDjtfZ(int i) {
        int length = this.f46624EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f46624EcrQTnpuWeUz = new int[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m43422qkFVOXoBRSAaY(length);
        }
        this.f46624EcrQTnpuWeUz = Arrays.copyOf(this.f46624EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m43426qkFVOXoB(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46623VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m43427EcrQTnpuWeUz(int i) {
        m43423DjtfZs(i);
        return this.f46624EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m43428jtfZsNJMlC(int i) {
        m43232ixm();
        int i2 = this.f46623VOXoBRSAa;
        int length = this.f46624EcrQTnpuWeUz.length;
        if (i2 == length) {
            int[] iArr = new int[m43422qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f46624EcrQTnpuWeUz, 0, iArr, 0, this.f46623VOXoBRSAa);
            this.f46624EcrQTnpuWeUz = iArr;
        }
        int[] iArr2 = this.f46624EcrQTnpuWeUz;
        int i3 = this.f46623VOXoBRSAa;
        this.f46623VOXoBRSAa = i3 + 1;
        iArr2[i3] = i;
    }

    public zzmf(int[] iArr, int i, boolean z) {
        super(z);
        this.f46624EcrQTnpuWeUz = iArr;
        this.f46623VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m43428jtfZsNJMlC(((Integer) obj).intValue());
        return true;
    }
}
