package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.applovin.shadow.okio.Utf8;
import com.dev47apps.obsdroidcam.AbstractC0973nG;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f38236EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f38237ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f38238zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final char[] f38232RSAaYb = {'\r', '\n'};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final char[] f38235oBRSAaY = {'\n'};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzgww f38233jtfZsNJMlC = zzgww.m37595ixm(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final AtomicBoolean f38234qkFVOXoBRSAaY = new AtomicBoolean();

    public zzet(byte[] bArr, int i) {
        this.f38238zyhKqkFVOX = bArr;
        this.f38237ixm = i;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m35135AaYbLdHgwGPDjtfZ(byte b) {
        return (b & 192) == 128;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m35136xm(Charset charset) {
        zzgtj.m37390jtfZsNJMlC(f38233jtfZsNJMlC.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m35137hKqkFVOX(int i, int i2, int i3, int i4) {
        return zzhah.m37726oBRSAaY((byte) 0, zzhal.m37729zyhKqkFVOX(((i & 7) << 2) | ((i2 & 48) >> 4)), zzhal.m37729zyhKqkFVOX(((i3 & 60) >> 2) | ((i2 & 15) << 4)), zzhal.m37729zyhKqkFVOX((i4 & 63) | ((i3 & 3) << 6)));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m35138EcrQTnpuWeUzy() {
        m35157sNJMlCixm(4);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 2;
        this.f38236EcrQTnpuWeUzy = i4;
        int i5 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i6 = i + 3;
        this.f38236EcrQTnpuWeUzy = i6;
        int i7 = bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 4;
        return (bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (i3 << 24) | (i5 << 16) | (i7 << 8);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String m35139DjtfZs(int i) {
        m35157sNJMlCixm(i);
        if (i == 0) {
            return "";
        }
        int i2 = this.f38236EcrQTnpuWeUzy;
        int i3 = (i2 + i) - 1;
        String strM35684XoBRSAaYbLdHgw = zzfl.m35684XoBRSAaYbLdHgw(this.f38238zyhKqkFVOX, i2, (i3 >= this.f38237ixm || this.f38238zyhKqkFVOX[i3] != 0) ? i : i - 1);
        this.f38236EcrQTnpuWeUzy += i;
        return strM35684XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int m35140lCixm() {
        return this.f38236EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m35141RSAaYb() {
        m35157sNJMlCixm(8);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.f38236EcrQTnpuWeUzy = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.f38236EcrQTnpuWeUzy = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.f38236EcrQTnpuWeUzy = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.f38236EcrQTnpuWeUzy = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.f38236EcrQTnpuWeUzy = i7;
        long j6 = bArr[i6];
        int i8 = i + 7;
        this.f38236EcrQTnpuWeUzy = i8;
        long j7 = bArr[i7];
        this.f38236EcrQTnpuWeUzy = i + 8;
        return ((j7 & 255) << 8) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | (((long) bArr[i8]) & 255);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final long m35142fZsNJMl() {
        long jM35141RSAaYb = m35141RSAaYb();
        if (jM35141RSAaYb >= 0) {
            return jM35141RSAaYb;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(jM35141RSAaYb).length() + 18);
        sb.append("Top bit not zero: ");
        sb.append(jM35141RSAaYb);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int m35143xb13f1487(Charset charset) {
        int iM35154lCixm = m35154lCixm(charset);
        if (iM35154lCixm != 0) {
            return zzhah.m37723zyhKqkFVOX(iM35154lCixm >>> 8);
        }
        return 1114112;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final long m35144EcrQTnpuWeU() {
        long j = 0;
        for (int i = 0; i < 9; i++) {
            if (this.f38236EcrQTnpuWeUzy == this.f38237ixm) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jM35147zyhKq = m35147zyhKq();
            j |= (127 & jM35147zyhKq) << (i * 7);
            if ((jM35147zyhKq & 128) == 0) {
                return j;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final char m35145OXoBRS() {
        return m35158DjtfZsNJMl(ByteOrder.BIG_ENDIAN, 0);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m35146lCixm() {
        int iM35167ixm = m35167ixm();
        if (iM35167ixm >= 0) {
            return iM35167ixm;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iM35167ixm).length() + 18);
        sb.append("Top bit not zero: ");
        sb.append(iM35167ixm);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final int m35147zyhKq() {
        m35157sNJMlCixm(1);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        this.f38236EcrQTnpuWeUzy = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final byte[] m35148EcrQTnpuWeU() {
        return this.f38238zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m35149VOXoBRSAa(byte[] bArr, int i) {
        this.f38238zyhKqkFVOX = bArr;
        this.f38237ixm = i;
        this.f38236EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final int m35150LdHgwGPDjtfZ() {
        m35157sNJMlCixm(3);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 2;
        this.f38236EcrQTnpuWeUzy = i4;
        int i5 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 3;
        return (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((i3 << 24) >> 8) | (i5 << 8);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m35151RSAaY(int i) {
        byte[] bArr = this.f38238zyhKqkFVOX;
        if (i > bArr.length) {
            this.f38238zyhKqkFVOX = Arrays.copyOf(bArr, i);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m35152XoBRSAaYbLdHgw(int i) {
        m35156ZsNJMlCixm(this.f38236EcrQTnpuWeUzy + i);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m35153zyhKqkFVO(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.f38238zyhKqkFVOX.length) {
            z = true;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        this.f38237ixm = i;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m35154lCixm(Charset charset) {
        int codePoint;
        int i;
        int iM20899zyhKqkFVOX;
        zzgtj.m37390jtfZsNJMlC(f38233jtfZsNJMlC.contains(charset), "Unsupported charset: %s", charset);
        if (m35173LdHgwGPDjtfZsNJM() < m35136xm(charset)) {
            int i2 = this.f38236EcrQTnpuWeUzy;
            int i3 = this.f38237ixm;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 17 + String.valueOf(i3).length());
            sb.append("position=");
            sb.append(i2);
            sb.append(", limit=");
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int i4 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b = this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy];
            if ((b & 128) == 0) {
                codePoint = AbstractC0973nG.m20899zyhKqkFVOX(b);
                return (codePoint << 8) | i4;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b2 = this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy];
            if ((b2 & 128) == 0) {
                i = 1;
            } else if ((b2 & 224) == 192 && m35173LdHgwGPDjtfZsNJM() >= 2 && m35135AaYbLdHgwGPDjtfZ(this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy + 1])) {
                i = 2;
            } else if ((this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy] & 240) == 224 && m35173LdHgwGPDjtfZsNJM() >= 3) {
                byte[] bArr = this.f38238zyhKqkFVOX;
                int i5 = this.f38236EcrQTnpuWeUzy;
                if (m35135AaYbLdHgwGPDjtfZ(bArr[i5 + 1]) && m35135AaYbLdHgwGPDjtfZ(bArr[i5 + 2])) {
                    i = 3;
                } else if ((this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy] & 248) == 240) {
                    i = 0;
                } else {
                    i = 0;
                }
            } else if ((this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy] & 248) == 240 || m35173LdHgwGPDjtfZsNJM() < 4) {
                i = 0;
            } else {
                byte[] bArr2 = this.f38238zyhKqkFVOX;
                int i6 = this.f38236EcrQTnpuWeUzy;
                if (m35135AaYbLdHgwGPDjtfZ(bArr2[i6 + 1]) && m35135AaYbLdHgwGPDjtfZ(bArr2[i6 + 2]) && m35135AaYbLdHgwGPDjtfZ(bArr2[i6 + 3])) {
                    i = 4;
                } else {
                    i = 0;
                }
            }
            if (i == 1) {
                iM20899zyhKqkFVOX = AbstractC0973nG.m20899zyhKqkFVOX(this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy]);
            } else if (i == 2) {
                byte[] bArr3 = this.f38238zyhKqkFVOX;
                int i7 = this.f38236EcrQTnpuWeUzy;
                iM20899zyhKqkFVOX = m35137hKqkFVOX(0, 0, bArr3[i7], bArr3[i7 + 1]);
            } else {
                if (i != 3) {
                    if (i == 4) {
                        byte[] bArr4 = this.f38238zyhKqkFVOX;
                        int i8 = this.f38236EcrQTnpuWeUzy;
                        iM20899zyhKqkFVOX = m35137hKqkFVOX(bArr4[i8], bArr4[i8 + 1], bArr4[i8 + 2], bArr4[i8 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.f38238zyhKqkFVOX;
                int i9 = this.f38236EcrQTnpuWeUzy;
                iM20899zyhKqkFVOX = m35137hKqkFVOX(0, bArr5[i9] & 15, bArr5[i9 + 1], bArr5[i9 + 2]);
            }
            i4 = i;
            codePoint = iM20899zyhKqkFVOX;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM35158DjtfZsNJMl = m35158DjtfZsNJMl(byteOrder, 0);
            if (!Character.isHighSurrogate(cM35158DjtfZsNJMl) || m35173LdHgwGPDjtfZsNJM() < 4) {
                codePoint = cM35158DjtfZsNJMl;
                i4 = 2;
            } else {
                codePoint = Character.toCodePoint(cM35158DjtfZsNJMl, m35158DjtfZsNJMl(byteOrder, 2));
                i4 = 4;
            }
        }
        return (codePoint << 8) | i4;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m35155eUzyhK(zzes zzesVar, int i) {
        m35160OXoBRSAa(zzesVar.f38179zyhKqkFVOX, 0, i);
        zzesVar.m35122jtfZsNJMlC(0);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m35156ZsNJMlCixm(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.f38237ixm) {
            z = true;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        this.f38236EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m35157sNJMlCixm(int i) {
        if (!f38234qkFVOXoBRSAaY.get() || m35173LdHgwGPDjtfZsNJM() >= i) {
            return;
        }
        int iM35173LdHgwGPDjtfZsNJM = m35173LdHgwGPDjtfZsNJM();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 25 + String.valueOf(iM35173LdHgwGPDjtfZsNJM).length());
        sb.append("bytesNeeded= ");
        sb.append(i);
        sb.append(", bytesLeft=");
        sb.append(iM35173LdHgwGPDjtfZsNJM);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final char m35158DjtfZsNJMl(ByteOrder byteOrder, int i) {
        m35157sNJMlCixm(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f38238zyhKqkFVOX;
            int i2 = this.f38236EcrQTnpuWeUzy + i;
            return zzhad.m37705zyhKqkFVOX(bArr[i2], bArr[i2 + 1]);
        }
        byte[] bArr2 = this.f38238zyhKqkFVOX;
        int i3 = this.f38236EcrQTnpuWeUzy + i;
        return zzhad.m37705zyhKqkFVOX(bArr2[i3 + 1], bArr2[i3]);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final short m35159x6428a58a() {
        m35157sNJMlCixm(2);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 2;
        return (short) ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (i3 << 8));
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m35160OXoBRSAa(byte[] bArr, int i, int i2) {
        m35157sNJMlCixm(i2);
        System.arraycopy(this.f38238zyhKqkFVOX, this.f38236EcrQTnpuWeUzy, bArr, i, i2);
        this.f38236EcrQTnpuWeUzy += i2;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final int m35161YbLdHgwGPDjtfZsN() {
        m35157sNJMlCixm(2);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 2;
        return (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (i3 << 8);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final long m35162RSAaYbLdHgwGP() {
        int i;
        m35157sNJMlCixm(1);
        long j = this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy];
        int i2 = 7;
        while (true) {
            i = 0;
            if (i2 < 0) {
                break;
            }
            int i3 = 1 << i2;
            if ((((long) i3) & j) == 0) {
                if (i2 >= 6) {
                    if (i2 != 7) {
                        break;
                    }
                    i = 1;
                    break;
                }
                j &= (long) (i3 - 1);
                i = 7 - i2;
                break;
            }
            i2--;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("Invalid UTF-8 sequence first byte: ");
            sb.append(j);
            throw new NumberFormatException(sb.toString());
        }
        m35157sNJMlCixm(i);
        for (int i4 = 1; i4 < i; i4++) {
            byte b = this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy + i4];
            if ((b & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 42);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | ((long) (b & Utf8.REPLACEMENT_BYTE));
        }
        this.f38236EcrQTnpuWeUzy += i;
        return j;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m35163qkFVOXoB(char c) {
        if (m35173LdHgwGPDjtfZsNJM() == 0) {
            return null;
        }
        int i = this.f38236EcrQTnpuWeUzy;
        while (i < this.f38237ixm && this.f38238zyhKqkFVOX[i] != 0) {
            i++;
        }
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i2 = this.f38236EcrQTnpuWeUzy;
        String strM35684XoBRSAaYbLdHgw = zzfl.m35684XoBRSAaYbLdHgw(bArr, i2, i - i2);
        this.f38236EcrQTnpuWeUzy = i;
        if (i < this.f38237ixm) {
            this.f38236EcrQTnpuWeUzy = i + 1;
        }
        return strM35684XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final int m35164sNJMlCixm() {
        if (m35173LdHgwGPDjtfZsNJM() >= 4) {
            int iM35138EcrQTnpuWeUzy = m35138EcrQTnpuWeUzy();
            this.f38236EcrQTnpuWeUzy -= 4;
            return iM35138EcrQTnpuWeUzy;
        }
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = this.f38237ixm;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i2).length());
        sb.append("position=");
        sb.append(i);
        sb.append(", limit=");
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int m35165Cixm() {
        return this.f38238zyhKqkFVOX.length;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final char m35166ixm(Charset charset, char[] cArr) {
        int iM35154lCixm;
        if (m35173LdHgwGPDjtfZsNJM() >= m35136xm(charset) && (iM35154lCixm = m35154lCixm(charset)) != 0) {
            int i = iM35154lCixm >>> 8;
            if (!Character.isSupplementaryCodePoint(i)) {
                long j = i;
                char c = (char) j;
                zzgtj.m37392oBRSAaY(((long) c) == j, "Out of range: %s", j);
                for (char c2 : cArr) {
                    if (c2 == c) {
                        this.f38236EcrQTnpuWeUzy += zzhah.m37723zyhKqkFVOX(iM35154lCixm & 255);
                        return c;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m35167ixm() {
        m35157sNJMlCixm(4);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 2;
        this.f38236EcrQTnpuWeUzy = i4;
        int i5 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i6 = i + 3;
        this.f38236EcrQTnpuWeUzy = i6;
        int i7 = bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 4;
        return ((bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i5 << 8) | i3 | (i7 << 16);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m35168EcrQTnpuWeUz(int i) {
        byte[] bArr = this.f38238zyhKqkFVOX;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        m35149VOXoBRSAa(bArr, i);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m35169YbLdHgw() {
        m35157sNJMlCixm(1);
        return this.f38238zyhKqkFVOX[this.f38236EcrQTnpuWeUzy] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m35170puWeUzyhK() {
        int iM35138EcrQTnpuWeUzy = m35138EcrQTnpuWeUzy();
        if (iM35138EcrQTnpuWeUzy >= 0) {
            return iM35138EcrQTnpuWeUzy;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iM35138EcrQTnpuWeUzy).length() + 18);
        sb.append("Top bit not zero: ");
        sb.append(iM35138EcrQTnpuWeUzy);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m35171zyhKqkFVOX() {
        m35157sNJMlCixm(4);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.f38236EcrQTnpuWeUzy = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.f38236EcrQTnpuWeUzy = i4;
        long j3 = bArr[i3];
        this.f38236EcrQTnpuWeUzy = i + 4;
        return ((((long) bArr[i4]) & 255) << 24) | (255 & j) | ((j2 & 255) << 8) | ((j3 & 255) << 16);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String m35172YbLdHgwGPDjtfZsN(int i, Charset charset) {
        m35157sNJMlCixm(i);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i2 = this.f38236EcrQTnpuWeUzy;
        String str = new String(bArr, i2, i, charset);
        this.f38236EcrQTnpuWeUzy = i2 + i;
        return str;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int m35173LdHgwGPDjtfZsNJM() {
        return Math.max(this.f38237ixm - this.f38236EcrQTnpuWeUzy, 0);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final short m35174ixm() {
        m35157sNJMlCixm(2);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 2;
        return (short) (((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String m35175zyhKq(Charset charset) {
        byte[] bArr;
        zzgtj.m37390jtfZsNJMlC(f38233jtfZsNJMlC.contains(charset), "Unsupported charset: %s", charset);
        if (m35173LdHgwGPDjtfZsNJM() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            m35178OXoBRSAaYbL();
        }
        int i = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i2 = this.f38236EcrQTnpuWeUzy;
        while (true) {
            int i3 = this.f38237ixm;
            if (i2 >= i3 - (i - 1)) {
                i2 = i3;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && zzfl.m35687eUzyhK(this.f38238zyhKqkFVOX[i2])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.f38238zyhKqkFVOX;
                if (bArr2[i2] == 0 && zzfl.m35687eUzyhK(bArr2[i2 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f38238zyhKqkFVOX;
                    if (bArr[i2 + 1] == 0 && zzfl.m35687eUzyhK(bArr[i2])) {
                        break;
                    }
                }
                i2 += i;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.f38238zyhKqkFVOX;
                    if (bArr[i2 + 1] == 0) {
                        continue;
                    }
                }
                i2 += i;
            }
        }
        String strM35172YbLdHgwGPDjtfZsN = m35172YbLdHgwGPDjtfZsN(i2 - this.f38236EcrQTnpuWeUzy, charset);
        if (this.f38236EcrQTnpuWeUzy != this.f38237ixm && m35166ixm(charset, f38232RSAaYb) == '\r') {
            m35166ixm(charset, f38235oBRSAaY);
        }
        return strM35172YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m35176jtfZsNJMlC() {
        m35157sNJMlCixm(4);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 2;
        int i4 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 4;
        return (i3 << 8) | i4;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m35177qkFVOXoBRSAaY() {
        return (m35147zyhKq() << 21) | (m35147zyhKq() << 14) | (m35147zyhKq() << 7) | m35147zyhKq();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Charset m35178OXoBRSAaYbL() {
        if (m35173LdHgwGPDjtfZsNJM() >= 3) {
            byte[] bArr = this.f38238zyhKqkFVOX;
            int i = this.f38236EcrQTnpuWeUzy;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.f38236EcrQTnpuWeUzy = i + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m35173LdHgwGPDjtfZsNJM() < 2) {
            return null;
        }
        byte[] bArr2 = this.f38238zyhKqkFVOX;
        int i2 = this.f38236EcrQTnpuWeUzy;
        byte b = bArr2[i2];
        if (b == -2) {
            if (bArr2[i2 + 1] != -1) {
                return null;
            }
            this.f38236EcrQTnpuWeUzy = i2 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.f38236EcrQTnpuWeUzy = i2 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m35179zyhKqkFVOX() {
        while ((m35147zyhKq() & 128) != 0) {
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m35180oBRSAaY() {
        m35157sNJMlCixm(8);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.f38236EcrQTnpuWeUzy = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.f38236EcrQTnpuWeUzy = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.f38236EcrQTnpuWeUzy = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.f38236EcrQTnpuWeUzy = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.f38236EcrQTnpuWeUzy = i7;
        long j6 = bArr[i6];
        int i8 = i + 7;
        this.f38236EcrQTnpuWeUzy = i8;
        long j7 = bArr[i7];
        this.f38236EcrQTnpuWeUzy = i + 8;
        return ((j7 & 255) << 48) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((((long) bArr[i8]) & 255) << 56);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final int m35182Cixm() {
        m35157sNJMlCixm(2);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 2;
        return ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int m35183jtfZsNJMlC() {
        return this.f38237ixm;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final int m35184Cixm() {
        m35157sNJMlCixm(3);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 2;
        this.f38236EcrQTnpuWeUzy = i4;
        int i5 = bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f38236EcrQTnpuWeUzy = i + 3;
        return (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (i3 << 16) | (i5 << 8);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final long m35185tfZsNJMlCixm() {
        m35157sNJMlCixm(4);
        byte[] bArr = this.f38238zyhKqkFVOX;
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f38236EcrQTnpuWeUzy = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.f38236EcrQTnpuWeUzy = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.f38236EcrQTnpuWeUzy = i4;
        long j3 = bArr[i3];
        this.f38236EcrQTnpuWeUzy = i + 4;
        return (((long) bArr[i4]) & 255) | ((j & 255) << 24) | ((j2 & 255) << 16) | ((j3 & 255) << 8);
    }

    public zzet() {
        this.f38238zyhKqkFVOX = zzfl.f39464EcrQTnpuWeUzy;
    }

    public zzet(int i) {
        this.f38238zyhKqkFVOX = new byte[i];
        this.f38237ixm = i;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m35181VOXoBRSAaYb() {
        if (m35173LdHgwGPDjtfZsNJM() >= 3) {
            int iM35184Cixm = m35184Cixm();
            this.f38236EcrQTnpuWeUzy -= 3;
            return iM35184Cixm;
        }
        int i = this.f38236EcrQTnpuWeUzy;
        int i2 = this.f38237ixm;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i2).length());
        sb.append("position=");
        sb.append(i);
        sb.append(OinyKsWeRKQE.DFgJoqNrhUOmmrV);
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public zzet(byte[] bArr) {
        this.f38238zyhKqkFVOX = bArr;
        this.f38237ixm = bArr.length;
    }
}
