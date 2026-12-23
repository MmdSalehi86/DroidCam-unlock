package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzeg implements Iterable, Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zzeg f47059EcrQTnpuWeUz = new zzee(zzfm.f47149EcrQTnpuWeUzy);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47060hKqkFVOX = 0;

    static {
        int i = zzdt.f47039zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static zzeg m44105EcrQTnpuWeU(byte[] bArr, int i, int i2) {
        try {
            m44106RSAaYbLdHgwGP(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new zzee(bArr2);
        } catch (zzfo e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m44106RSAaYbLdHgwGP(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m44107zyhKqkFVOX(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        m44106RSAaYbLdHgwGP(i, i4, bArr.length);
        m44106RSAaYbLdHgwGP(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzeg)) {
            return false;
        }
        zzeg zzegVar = (zzeg) obj;
        int iMo44102qkFVOXoBRSAaY = mo44102qkFVOXoBRSAaY();
        if (iMo44102qkFVOXoBRSAaY != zzegVar.mo44102qkFVOXoBRSAaY()) {
            return false;
        }
        if (iMo44102qkFVOXoBRSAaY == 0) {
            return true;
        }
        int i = this.f47060hKqkFVOX;
        int i2 = zzegVar.f47060hKqkFVOX;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo44100zyhKq(zzegVar);
        }
        return false;
    }

    public final int hashCode() {
        int iMo44101jtfZsNJMlC = this.f47060hKqkFVOX;
        if (iMo44101jtfZsNJMlC == 0) {
            int iMo44102qkFVOXoBRSAaY = mo44102qkFVOXoBRSAaY();
            iMo44101jtfZsNJMlC = mo44101jtfZsNJMlC(iMo44102qkFVOXoBRSAaY, 0, iMo44102qkFVOXoBRSAaY);
            if (iMo44101jtfZsNJMlC == 0) {
                iMo44101jtfZsNJMlC = 1;
            }
            this.f47060hKqkFVOX = iMo44101jtfZsNJMlC;
        }
        return iMo44101jtfZsNJMlC;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzdy(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo44102qkFVOXoBRSAaY()), mo44102qkFVOXoBRSAaY() <= 50 ? zzhd.m44392zyhKqkFVOX(this) : zzhd.m44392zyhKqkFVOX(mo44096DjtfZs(0, 47)).concat("..."));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract zzeg mo44096DjtfZs(int i, int i2);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract byte mo44097RSAaYb(int i);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract void mo44098qkFVOXoB(zzdx zzdxVar);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract byte mo44099ixm(int i);

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public abstract boolean mo44100zyhKq(zzeg zzegVar);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract int mo44101jtfZsNJMlC(int i, int i2, int i3);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public abstract int mo44102qkFVOXoBRSAaY();
}
