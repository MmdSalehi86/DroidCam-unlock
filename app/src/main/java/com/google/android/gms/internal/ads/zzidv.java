package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzidv extends zzicm implements RandomAccess, zziel, zzify {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final float[] f43443RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zzidv f43444LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43445VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float[] f43446EcrQTnpuWeUz;

    static {
        float[] fArr = new float[0];
        f43443RSAaY = fArr;
        f43444LdHgwGPDjtfZsNJM = new zzidv(fArr, 0, false);
    }

    public zzidv() {
        this(f43443RSAaY, 0, true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static int m39567DjtfZs(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private final void m39568qkFVOXoB(int i) {
        if (i < 0 || i >= this.f43445VOXoBRSAa) {
            throw new IndexOutOfBoundsException(m39569zyhKq(i));
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final String m39569zyhKq(int i) {
        int i2 = this.f43445VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 13 + String.valueOf(i2).length());
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        m39293ixm();
        if (i < 0 || i > (i2 = this.f43445VOXoBRSAa)) {
            throw new IndexOutOfBoundsException(m39569zyhKq(i));
        }
        int i3 = i + 1;
        float[] fArr = this.f43446EcrQTnpuWeUz;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[m39567DjtfZs(length)];
            System.arraycopy(this.f43446EcrQTnpuWeUz, 0, fArr2, 0, i);
            System.arraycopy(this.f43446EcrQTnpuWeUz, i, fArr2, i3, this.f43445VOXoBRSAa - i);
            this.f43446EcrQTnpuWeUz = fArr2;
        }
        this.f43446EcrQTnpuWeUz[i] = fFloatValue;
        this.f43445VOXoBRSAa++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m39293ixm();
        collection.getClass();
        if (!(collection instanceof zzidv)) {
            return super.addAll(collection);
        }
        zzidv zzidvVar = (zzidv) collection;
        int i = zzidvVar.f43445VOXoBRSAa;
        if (i == 0) {
            return false;
        }
        int i2 = this.f43445VOXoBRSAa;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f43446EcrQTnpuWeUz;
        if (i3 > fArr.length) {
            this.f43446EcrQTnpuWeUz = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(zzidvVar.f43446EcrQTnpuWeUz, 0, this.f43446EcrQTnpuWeUz, this.f43445VOXoBRSAa, zzidvVar.f43445VOXoBRSAa);
        this.f43445VOXoBRSAa = i3;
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
        if (!(obj instanceof zzidv)) {
            return super.equals(obj);
        }
        zzidv zzidvVar = (zzidv) obj;
        if (this.f43445VOXoBRSAa != zzidvVar.f43445VOXoBRSAa) {
            return false;
        }
        float[] fArr = zzidvVar.f43446EcrQTnpuWeUz;
        for (int i = 0; i < this.f43445VOXoBRSAa; i++) {
            if (Float.floatToIntBits(this.f43446EcrQTnpuWeUz[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m39568qkFVOXoB(i);
        return Float.valueOf(this.f43446EcrQTnpuWeUz[i]);
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f43445VOXoBRSAa; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f43446EcrQTnpuWeUz[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f43445VOXoBRSAa;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f43446EcrQTnpuWeUz[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m39293ixm();
        m39568qkFVOXoB(i);
        float[] fArr = this.f43446EcrQTnpuWeUz;
        float f = fArr[i];
        int i2 = this.f43445VOXoBRSAa;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f43445VOXoBRSAa--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m39293ixm();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f43446EcrQTnpuWeUz;
        System.arraycopy(fArr, i2, fArr, i, this.f43445VOXoBRSAa - i2);
        this.f43445VOXoBRSAa -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        m39293ixm();
        m39568qkFVOXoB(i);
        float[] fArr = this.f43446EcrQTnpuWeUz;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43445VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzieq
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zziel mo39315YbLdHgw(int i) {
        if (i >= this.f43445VOXoBRSAa) {
            return new zzidv(i == 0 ? f43443RSAaY : Arrays.copyOf(this.f43446EcrQTnpuWeUz, i), this.f43445VOXoBRSAa, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m39571LdHgwGPDjtfZ(int i) {
        int length = this.f43446EcrQTnpuWeUz.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.f43446EcrQTnpuWeUz = new float[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = m39567DjtfZs(length);
        }
        this.f43446EcrQTnpuWeUz = Arrays.copyOf(this.f43446EcrQTnpuWeUz, length);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float m39572jtfZsNJMlC(int i) {
        m39568qkFVOXoB(i);
        return this.f43446EcrQTnpuWeUz[i];
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m39573qkFVOXoBRSAaY(float f) {
        m39293ixm();
        int i = this.f43445VOXoBRSAa;
        int length = this.f43446EcrQTnpuWeUz.length;
        if (i == length) {
            float[] fArr = new float[m39567DjtfZs(length)];
            System.arraycopy(this.f43446EcrQTnpuWeUz, 0, fArr, 0, this.f43445VOXoBRSAa);
            this.f43446EcrQTnpuWeUz = fArr;
        }
        float[] fArr2 = this.f43446EcrQTnpuWeUz;
        int i2 = this.f43445VOXoBRSAa;
        this.f43445VOXoBRSAa = i2 + 1;
        fArr2[i2] = f;
    }

    public zzidv(float[] fArr, int i, boolean z) {
        super(z);
        this.f43446EcrQTnpuWeUz = fArr;
        this.f43445VOXoBRSAa = i;
    }

    @Override // com.google.android.gms.internal.ads.zzicm, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m39573qkFVOXoBRSAaY(((Float) obj).floatValue());
        return true;
    }
}
