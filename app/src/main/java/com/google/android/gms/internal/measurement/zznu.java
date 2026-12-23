package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zznu extends zzkt implements RandomAccess {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final Object[] f46682RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zznu f46683LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f46684VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object[] f46685EcrQTnpuWeUz;

    static {
        Object[] objArr = new Object[0];
        f46682RSAaY = objArr;
        f46683LdHgwGPDjtfZsNJM = new zznu(objArr, 0, false);
    }

    public zznu() {
        this(f46682RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zznu m43517RSAaYb() {
        return f46683LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    private static int m43518EcrQTnpuWeUz(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private final void m43519qkFVOXoBRSAaY(int i) {
        if (i < 0 || i >= this.f46684VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m43520DjtfZs(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m43232ixm();
        if (i < 0 || i > (i2 = this.f46684VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m43520DjtfZs(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.f46685EcrQTnpuWeUz;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[m43518EcrQTnpuWeUz(length)];
            System.arraycopy(this.f46685EcrQTnpuWeUz, 0, objArr2, 0, i);
            System.arraycopy(this.f46685EcrQTnpuWeUz, i, objArr2, i3, this.f46684VOXoBRSAa - i);
            this.f46685EcrQTnpuWeUz = objArr2;
        }
        this.f46685EcrQTnpuWeUz[i] = obj;
        this.f46684VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m43519qkFVOXoBRSAaY(i);
        return this.f46685EcrQTnpuWeUz[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m43232ixm();
        m43519qkFVOXoBRSAaY(i);
        Object[] objArr = this.f46685EcrQTnpuWeUz;
        Object obj = objArr[i];
        int i2 = this.f46684VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f46684VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m43232ixm();
        m43519qkFVOXoBRSAaY(i);
        Object[] objArr = this.f46685EcrQTnpuWeUz;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46684VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m43520DjtfZs(int i) {
        return zzkv.m43234zyhKqkFVOX(this.f46684VOXoBRSAa, i, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.measurement.zzmn
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public final /* bridge */ /* synthetic */ zzmn mo43254fZsNJMlCixm(int i) {
        if (i >= this.f46684VOXoBRSAa) {
            return new zznu(i == 0 ? f46682RSAaY : Arrays.copyOf(this.f46685EcrQTnpuWeUz, i), this.f46684VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m43521jtfZsNJMlC(int i) {
        int length = this.f46685EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f46685EcrQTnpuWeUz = new Object[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m43518EcrQTnpuWeUz(length);
        }
        this.f46685EcrQTnpuWeUz = Arrays.copyOf(this.f46685EcrQTnpuWeUz, length);
    }

    public zznu(Object[] objArr, int i, boolean z) {
        super(z);
        this.f46685EcrQTnpuWeUz = objArr;
        this.f46684VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzkt, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m43232ixm();
        int i = this.f46684VOXoBRSAa;
        int length = this.f46685EcrQTnpuWeUz.length;
        if (i == length) {
            this.f46685EcrQTnpuWeUz = Arrays.copyOf(this.f46685EcrQTnpuWeUz, m43518EcrQTnpuWeUz(length));
        }
        Object[] objArr = this.f46685EcrQTnpuWeUz;
        int i2 = this.f46684VOXoBRSAa;
        this.f46684VOXoBRSAa = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
