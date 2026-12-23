package com.google.android.gms.internal.consent_sdk;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzqn extends zzpb implements RandomAccess, zzqq {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f45843RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzqn f45844LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f45845VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f45846EcrQTnpuWeUz;

    static {
        int[] iArr = new int[0];
        f45843RSAaY = iArr;
        f45844LdHgwGPDjtfZsNJM = new zzqn(iArr, 0, false);
    }

    public zzqn() {
        this(f45843RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzqn m41954jtfZsNJMlC() {
        return f45844LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m41955qkFVOXoBRSAaY(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m41799ixm();
        if (i < 0 || i > (i2 = this.f45845VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m41956DjtfZs(i));
        }
        int i3 = i + 1;
        int[] iArr = this.f45846EcrQTnpuWeUz;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[m41955qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f45846EcrQTnpuWeUz, 0, iArr2, 0, i);
            System.arraycopy(this.f45846EcrQTnpuWeUz, i, iArr2, i3, this.f45845VOXoBRSAa - i);
            this.f45846EcrQTnpuWeUz = iArr2;
        }
        this.f45846EcrQTnpuWeUz[i] = iIntValue;
        this.f45845VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m41799ixm();
        Charset charset = zzqs.f45848zyhKqkFVOX;
        collection.getClass();
        if (!(collection instanceof zzqn)) {
            return super.addAll(collection);
        }
        zzqn zzqnVar = (zzqn) collection;
        int i = zzqnVar.f45845VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f45845VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f45846EcrQTnpuWeUz;
        if (i3 > iArr.length) {
            this.f45846EcrQTnpuWeUz = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(zzqnVar.f45846EcrQTnpuWeUz, 0, this.f45846EcrQTnpuWeUz, this.f45845VOXoBRSAa, zzqnVar.f45845VOXoBRSAa);
        this.f45845VOXoBRSAa = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqn)) {
            return super.equals(obj);
        }
        zzqn zzqnVar = (zzqn) obj;
        if (this.f45845VOXoBRSAa != zzqnVar.f45845VOXoBRSAa) {
            return false;
        }
        int[] iArr = zzqnVar.f45846EcrQTnpuWeUz;
        for (int i = 0; i < this.f45845VOXoBRSAa; i++) {
            if (this.f45846EcrQTnpuWeUz[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m41958LdHgwGPDjtfZ(i);
        return Integer.valueOf(this.f45846EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f45845VOXoBRSAa; i2++) {
            i = (i * 31) + this.f45846EcrQTnpuWeUz[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f45845VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f45846EcrQTnpuWeUz[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m41799ixm();
        m41958LdHgwGPDjtfZ(i);
        int[] iArr = this.f45846EcrQTnpuWeUz;
        int i2 = iArr[i];
        int i3 = this.f45845VOXoBRSAa;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f45845VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m41799ixm();
        m41958LdHgwGPDjtfZ(i);
        int[] iArr = this.f45846EcrQTnpuWeUz;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45845VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m41956DjtfZs(int i) {
        return "Index:" + i + ", Size:" + this.f45845VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m41957RSAaYb(int i) {
        m41958LdHgwGPDjtfZ(i);
        return this.f45846EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqr
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final /* bridge */ /* synthetic */ zzqr mo41802xb13f1487(int i) {
        if (i >= this.f45845VOXoBRSAa) {
            return new zzqn(i == 0 ? f45843RSAaY : Arrays.copyOf(this.f45846EcrQTnpuWeUz, i), this.f45845VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m41958LdHgwGPDjtfZ(int i) {
        if (i < 0 || i >= this.f45845VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m41956DjtfZs(i));
        }
    }

    public zzqn(int[] iArr, int i, boolean z) {
        super(z);
        this.f45846EcrQTnpuWeUz = iArr;
        this.f45845VOXoBRSAa = i;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m41799ixm();
        if (i2 >= i) {
            int[] iArr = this.f45846EcrQTnpuWeUz;
            System.arraycopy(iArr, i2, iArr, i, this.f45845VOXoBRSAa - i2);
            this.f45845VOXoBRSAa -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(xBrkh.IHup);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpb, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m41799ixm();
        int i = this.f45845VOXoBRSAa;
        int length = this.f45846EcrQTnpuWeUz.length;
        if (i == length) {
            int[] iArr = new int[m41955qkFVOXoBRSAaY(length)];
            System.arraycopy(this.f45846EcrQTnpuWeUz, 0, iArr, 0, this.f45845VOXoBRSAa);
            this.f45846EcrQTnpuWeUz = iArr;
        }
        int[] iArr2 = this.f45846EcrQTnpuWeUz;
        int i2 = this.f45845VOXoBRSAa;
        this.f45845VOXoBRSAa = i2 + 1;
        iArr2[i2] = iIntValue;
        return true;
    }
}
