package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zziga extends zzicm implements RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object[] f43539RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zziga f43540LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43541VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f43542EcrQTnpuWeUz;

    static {
        Object[] objArr = new Object[0];
        f43539RSAaY = objArr;
        f43540LdHgwGPDjtfZsNJM = new zziga(objArr, 0, false);
    }

    public zziga() {
        this(f43539RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zziga m39743RSAaYb() {
        return f43540LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m39744EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43541VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39745DjtfZs(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.f43542EcrQTnpuWeUz;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[m39744EcrQTnpuWeUz(length)];
            System.arraycopy(this.f43542EcrQTnpuWeUz, 0, objArr2, 0, i);
            System.arraycopy(this.f43542EcrQTnpuWeUz, i, objArr2, i3, this.f43541VOXoBRSAa - i);
            this.f43542EcrQTnpuWeUz = objArr2;
        }
        this.f43542EcrQTnpuWeUz[i] = obj;
        this.f43541VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i = this.f43541VOXoBRSAa;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof zziga)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.f43542EcrQTnpuWeUz[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        zziga zzigaVar = (zziga) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.f43542EcrQTnpuWeUz[i3].equals(zzigaVar.f43542EcrQTnpuWeUz[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m39747qkFVOXoBRSAaY(i);
        return this.f43542EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.f43541VOXoBRSAa;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.f43542EcrQTnpuWeUz[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m39293ixm();
        m39747qkFVOXoBRSAaY(i);
        Object[] objArr = this.f43542EcrQTnpuWeUz;
        Object obj = objArr[i];
        int i2 = this.f43541VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f43541VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m39293ixm();
        m39747qkFVOXoBRSAaY(i);
        Object[] objArr = this.f43542EcrQTnpuWeUz;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43541VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m39745DjtfZs(int i) {
        int i2 = this.f43541VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final /* bridge */ /* synthetic */ zzieq mo39315YbLdHgw(int i) {
        if (i >= this.f43541VOXoBRSAa) {
            return new zziga(i == 0 ? f43539RSAaY : Arrays.copyOf(this.f43542EcrQTnpuWeUz, i), this.f43541VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m39746jtfZsNJMlC(int i) {
        int length = this.f43542EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f43542EcrQTnpuWeUz = new Object[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m39744EcrQTnpuWeUz(length);
        }
        this.f43542EcrQTnpuWeUz = Arrays.copyOf(this.f43542EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39747qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f43541VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39745DjtfZs(i));
        }
    }

    public zziga(Object[] objArr, int i, boolean z) {
        super(z);
        this.f43542EcrQTnpuWeUz = objArr;
        this.f43541VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m39293ixm();
        int i = this.f43541VOXoBRSAa;
        int length = this.f43542EcrQTnpuWeUz.length;
        if (i == length) {
            this.f43542EcrQTnpuWeUz = Arrays.copyOf(this.f43542EcrQTnpuWeUz, m39744EcrQTnpuWeUz(length));
        }
        Object[] objArr = this.f43542EcrQTnpuWeUz;
        int i2 = this.f43541VOXoBRSAa;
        this.f43541VOXoBRSAa = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
