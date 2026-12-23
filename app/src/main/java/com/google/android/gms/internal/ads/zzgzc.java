package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzgzc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final char[] f41956EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f41957RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f41958lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f41959ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean[] f41960puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f41961zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f41962jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final byte[] f41963qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f41964oBRSAaY;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgzc(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            boolean z = true;
            zzgtj.m37385ixm(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            zzgtj.m37385ixm(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgzc) {
            zzgzc zzgzcVar = (zzgzc) obj;
            if (this.f41958lCixm == zzgzcVar.f41958lCixm && Arrays.equals(this.f41956EcrQTnpuWeUzy, zzgzcVar.f41956EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f41956EcrQTnpuWeUzy) + (true != this.f41958lCixm ? 1237 : 1231);
    }

    public final String toString() {
        return this.f41961zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m37650EcrQTnpuWeUzy(int i) {
        return this.f41960puWeUzyhK[i % this.f41964oBRSAaY];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgzc m37651RSAaYb() {
        boolean z;
        int i = 0;
        while (true) {
            char[] cArr = this.f41956EcrQTnpuWeUzy;
            int length = cArr.length;
            if (i >= length) {
                return this;
            }
            if (zzgss.m37358RSAaYb(cArr[i])) {
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    if (zzgss.m37359ixm(cArr[i2])) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                zzgtj.m37380fZsNJMl(!z, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[cArr.length];
                for (int i3 = 0; i3 < cArr.length; i3++) {
                    char c = cArr[i3];
                    if (zzgss.m37358RSAaYb(c)) {
                        c ^= 32;
                    }
                    cArr2[i3] = (char) c;
                }
                zzgzc zzgzcVar = new zzgzc(this.f41961zyhKqkFVOX.concat(".lowerCase()"), cArr2);
                if (!this.f41958lCixm || zzgzcVar.f41958lCixm) {
                    return zzgzcVar;
                }
                byte[] bArr = zzgzcVar.f41963qkFVOXoBRSAaY;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (int i4 = 65; i4 <= 90; i4++) {
                    int i5 = i4 | 32;
                    byte b = bArr[i4];
                    byte b2 = bArr[i5];
                    if (b == -1) {
                        bArrCopyOf[i4] = b2;
                    } else {
                        char c2 = (char) i4;
                        char c3 = (char) i5;
                        if (b2 != -1) {
                            throw new IllegalStateException(zzgua.m37409RSAaYb("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c2), Character.valueOf(c3)));
                        }
                        bArrCopyOf[i5] = b;
                    }
                }
                return new zzgzc(zzgzcVar.f41961zyhKqkFVOX.concat(".ignoreCase()"), zzgzcVar.f41956EcrQTnpuWeUzy, bArrCopyOf, true);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m37652ixm(char c) throws zzgzf {
        if (c > 127) {
            throw new zzgzf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        byte b = this.f41963qkFVOXoBRSAaY[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new zzgzf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 24);
        sb.append("Unrecognized character: ");
        sb.append(c);
        throw new zzgzf(sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final char m37653zyhKqkFVOX(int i) {
        return this.f41956EcrQTnpuWeUzy[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ char[] m37654jtfZsNJMlC() {
        return this.f41956EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m37655oBRSAaY(char c) {
        byte[] bArr = this.f41963qkFVOXoBRSAaY;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public zzgzc(String str, char[] cArr, byte[] bArr, boolean z) {
        this.f41961zyhKqkFVOX = str;
        cArr.getClass();
        this.f41956EcrQTnpuWeUzy = cArr;
        try {
            int length = cArr.length;
            int iM37688zyhKqkFVOX = zzgzz.m37688zyhKqkFVOX(length, RoundingMode.UNNECESSARY);
            this.f41957RSAaYb = iM37688zyhKqkFVOX;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM37688zyhKqkFVOX);
            int i = 1 << (3 - iNumberOfTrailingZeros);
            this.f41964oBRSAaY = i;
            this.f41962jtfZsNJMlC = iM37688zyhKqkFVOX >> iNumberOfTrailingZeros;
            this.f41959ixm = length - 1;
            this.f41963qkFVOXoBRSAaY = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.f41962jtfZsNJMlC; i2++) {
                zArr[zzgzz.m37687EcrQTnpuWeUzy(i2 * 8, this.f41957RSAaYb, RoundingMode.CEILING)] = true;
            }
            this.f41960puWeUzyhK = zArr;
            this.f41958lCixm = z;
        } catch (ArithmeticException e) {
            int length2 = cArr.length;
            StringBuilder sb = new StringBuilder(String.valueOf(length2).length() + 24);
            sb.append("Illegal alphabet length ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }
}
