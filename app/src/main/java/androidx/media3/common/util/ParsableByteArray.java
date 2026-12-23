package androidx.media3.common.util;

import com.applovin.shadow.okhttp3.internal.http2.Settings;
import com.applovin.shadow.okio.Utf8;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.Vo;
import com.dev47apps.obsdroidcam.qkFVOXoBR;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ParsableByteArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f8203EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f8204ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f8205zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final char[] f8200RSAaYb = {'\r', '\n'};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final char[] f8202oBRSAaY = {'\n'};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final AbstractC1801Cixm f8201jtfZsNJMlC = AbstractC1801Cixm.m23595LdHgwGPDjtfZsNJM(AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX, AbstractC2498yhKqkFVOX.f23469ixm, AbstractC2498yhKqkFVOX.f23471jtfZsNJMlC, AbstractC2498yhKqkFVOX.f23468RSAaYb, AbstractC2498yhKqkFVOX.f23472oBRSAaY);

    public ParsableByteArray() {
        this.f8205zyhKqkFVOX = Util.f8242jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m8226EcrQTnpuWeUzy() {
        return this.f8205zyhKqkFVOX.length;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m8227DjtfZs(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f8205zyhKqkFVOX, this.f8203EcrQTnpuWeUzy, bArr, i, i2);
        this.f8203EcrQTnpuWeUzy += i2;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public String m8228lCixm(int i, Charset charset) {
        String str = new String(this.f8205zyhKqkFVOX, this.f8203EcrQTnpuWeUzy, i, charset);
        this.f8203EcrQTnpuWeUzy += i;
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m8229RSAaYb(Charset charset) {
        int i;
        byte[] bArr;
        if (charset.equals(AbstractC2498yhKqkFVOX.f23469ixm) || charset.equals(AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX)) {
            i = 1;
        } else {
            if (!charset.equals(AbstractC2498yhKqkFVOX.f23471jtfZsNJMlC) && !charset.equals(AbstractC2498yhKqkFVOX.f23472oBRSAaY) && !charset.equals(AbstractC2498yhKqkFVOX.f23468RSAaYb)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i = 2;
        }
        int i2 = this.f8203EcrQTnpuWeUzy;
        while (true) {
            int i3 = this.f8204ixm;
            if (i2 >= i3 - (i - 1)) {
                return i3;
            }
            if ((!charset.equals(AbstractC2498yhKqkFVOX.f23469ixm) && !charset.equals(AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX)) || !Util.m8403HgwGPDjtfZsNJMl(this.f8205zyhKqkFVOX[i2])) {
                if (charset.equals(AbstractC2498yhKqkFVOX.f23471jtfZsNJMlC) || charset.equals(AbstractC2498yhKqkFVOX.f23468RSAaYb)) {
                    byte[] bArr2 = this.f8205zyhKqkFVOX;
                    if (bArr2[i2] != 0 || !Util.m8403HgwGPDjtfZsNJMl(bArr2[i2 + 1])) {
                        if (charset.equals(AbstractC2498yhKqkFVOX.f23472oBRSAaY)) {
                            bArr = this.f8205zyhKqkFVOX;
                            if (bArr[i2 + 1] != 0 || !Util.m8403HgwGPDjtfZsNJMl(bArr[i2])) {
                            }
                        }
                        i2 += i;
                    }
                } else {
                    if (charset.equals(AbstractC2498yhKqkFVOX.f23472oBRSAaY)) {
                        bArr = this.f8205zyhKqkFVOX;
                        if (bArr[i2 + 1] != 0) {
                            continue;
                        }
                    }
                    i2 += i;
                }
            }
            return i2;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m8230fZsNJMl() {
        return this.f8205zyhKqkFVOX[this.f8203EcrQTnpuWeUzy] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public long m8231xb13f1487() {
        int i;
        int i2;
        long j = this.f8205zyhKqkFVOX[this.f8203EcrQTnpuWeUzy];
        int i3 = 7;
        while (true) {
            if (i3 >= 0) {
                int i4 = 1 << i3;
                if ((((long) i4) & j) == 0) {
                    if (i3 < 6) {
                        j &= (long) (i4 - 1);
                        i2 = 7 - i3;
                        break;
                    }
                    if (i3 == 7) {
                        i2 = 1;
                        break;
                    }
                } else {
                    i3--;
                }
            }
            i2 = 0;
            break;
        }
        if (i2 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
        }
        for (i = 1; i < i2; i++) {
            byte b = this.f8205zyhKqkFVOX[this.f8203EcrQTnpuWeUzy + i];
            if ((b & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
            }
            j = (j << 6) | ((long) (b & Utf8.REPLACEMENT_BYTE));
        }
        this.f8203EcrQTnpuWeUzy += i2;
        return j;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float m8232EcrQTnpuWeU() {
        return Float.intBitsToFloat(m8268zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int m8233OXoBRS() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.f8203EcrQTnpuWeUzy = i + 2;
        return (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i3;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m8234lCixm(Charset charset) {
        byte bM24038zyhKqkFVOX;
        char cM24037ixm;
        int i = 1;
        if ((charset.equals(AbstractC2498yhKqkFVOX.f23469ixm) || charset.equals(AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX)) && m8258zyhKqkFVOX() >= 1) {
            bM24038zyhKqkFVOX = (byte) qkFVOXoBR.m24038zyhKqkFVOX(Vo.m19245EcrQTnpuWeUzy(this.f8205zyhKqkFVOX[this.f8203EcrQTnpuWeUzy]));
        } else {
            if ((charset.equals(AbstractC2498yhKqkFVOX.f23471jtfZsNJMlC) || charset.equals(AbstractC2498yhKqkFVOX.f23468RSAaYb)) && m8258zyhKqkFVOX() >= 2) {
                byte[] bArr = this.f8205zyhKqkFVOX;
                int i2 = this.f8203EcrQTnpuWeUzy;
                cM24037ixm = qkFVOXoBR.m24037ixm(bArr[i2], bArr[i2 + 1]);
            } else {
                if (!charset.equals(AbstractC2498yhKqkFVOX.f23472oBRSAaY) || m8258zyhKqkFVOX() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f8205zyhKqkFVOX;
                int i3 = this.f8203EcrQTnpuWeUzy;
                cM24037ixm = qkFVOXoBR.m24037ixm(bArr2[i3 + 1], bArr2[i3]);
            }
            bM24038zyhKqkFVOX = (byte) cM24037ixm;
            i = 2;
        }
        return (qkFVOXoBR.m24038zyhKqkFVOX(bM24038zyhKqkFVOX) << 16) + i;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m8235zyhKq(byte[] bArr) {
        m8248YbLdHgwGPDjtfZsN(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int m8236EcrQTnpuWeU() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        this.f8203EcrQTnpuWeUzy = i + 1;
        return bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long m8237VOXoBRSAa() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i + 2;
        this.f8203EcrQTnpuWeUzy = i3;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48);
        int i4 = i + 3;
        this.f8203EcrQTnpuWeUzy = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i + 4;
        this.f8203EcrQTnpuWeUzy = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i + 5;
        this.f8203EcrQTnpuWeUzy = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i + 6;
        this.f8203EcrQTnpuWeUzy = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i + 7;
        this.f8203EcrQTnpuWeUzy = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 8);
        this.f8203EcrQTnpuWeUzy = i + 8;
        return (((long) bArr[i8]) & 255) | j7;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public String m8238RSAaY() {
        return m8262zyhKq((char) 0);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long m8239XoBRSAaYbLdHgw() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        long j = (((long) bArr[i]) & 255) << 24;
        int i3 = i + 2;
        this.f8203EcrQTnpuWeUzy = i3;
        long j2 = j | ((((long) bArr[i2]) & 255) << 16);
        int i4 = i + 3;
        this.f8203EcrQTnpuWeUzy = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        this.f8203EcrQTnpuWeUzy = i + 4;
        return (((long) bArr[i4]) & 255) | j3;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String m8240zyhKqkFVO(int i) {
        return m8228lCixm(i, AbstractC2498yhKqkFVOX.f23469ixm);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int m8241lCixm() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = i + 2;
        this.f8203EcrQTnpuWeUzy = i4;
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3;
        int i6 = i + 3;
        this.f8203EcrQTnpuWeUzy = i6;
        int i7 = i5 | ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.f8203EcrQTnpuWeUzy = i + 4;
        return ((bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | i7;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int m8242eUzyhK() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int i4 = i + 2;
        this.f8203EcrQTnpuWeUzy = i4;
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3;
        this.f8203EcrQTnpuWeUzy = i + 3;
        return (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i5;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int m8243ZsNJMlCixm() {
        return (m8236EcrQTnpuWeU() << 21) | (m8236EcrQTnpuWeU() << 14) | (m8236EcrQTnpuWeU() << 7) | m8236EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public short m8244sNJMlCixm() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f8203EcrQTnpuWeUzy = i + 2;
        return (short) (((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public String m8245DjtfZsNJMl() {
        return m8253ixm(AbstractC2498yhKqkFVOX.f23469ixm);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m8246x6428a58a(int i) {
        Assertions.m8063zyhKqkFVOX(i >= 0 && i <= this.f8204ixm);
        this.f8203EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int m8247OXoBRSAa() {
        int iM8268zyhKqkFVOX = m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX >= 0) {
            return iM8268zyhKqkFVOX;
        }
        throw new IllegalStateException("Top bit not zero: " + iM8268zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m8248YbLdHgwGPDjtfZsN(byte[] bArr, int i) {
        this.f8205zyhKqkFVOX = bArr;
        this.f8204ixm = i;
        this.f8203EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public double m8249RSAaYbLdHgwGP() {
        return Double.longBitsToDouble(m8237VOXoBRSAa());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final char m8250qkFVOXoB(Charset charset, char[] cArr) {
        int iM8234lCixm = m8234lCixm(charset);
        if (iM8234lCixm == 0) {
            return (char) 0;
        }
        char c = (char) (iM8234lCixm >> 16);
        if (!qkFVOXoBR.m24036EcrQTnpuWeUzy(cArr, c)) {
            return (char) 0;
        }
        this.f8203EcrQTnpuWeUzy += iM8234lCixm & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        return c;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m8251sNJMlCixm(int i) {
        m8248YbLdHgwGPDjtfZsN(m8226EcrQTnpuWeUzy() < i ? new byte[i] : this.f8205zyhKqkFVOX, i);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int m8252Cixm() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.f8203EcrQTnpuWeUzy = i + 2;
        int i4 = (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i3;
        this.f8203EcrQTnpuWeUzy = i + 4;
        return i4;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public String m8253ixm(Charset charset) {
        Assertions.m8057EcrQTnpuWeUzy(f8201jtfZsNJMlC.contains(charset), "Unsupported charset: " + charset);
        if (m8258zyhKqkFVOX() == 0) {
            return null;
        }
        if (!charset.equals(AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX)) {
            m8270VOXoBRSAaYb();
        }
        String strM8228lCixm = m8228lCixm(m8229RSAaYb(charset) - this.f8203EcrQTnpuWeUzy, charset);
        if (this.f8203EcrQTnpuWeUzy == this.f8204ixm) {
            return strM8228lCixm;
        }
        m8273Cixm(charset);
        return strM8228lCixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8254ixm(int i) {
        if (i > m8226EcrQTnpuWeUzy()) {
            this.f8205zyhKqkFVOX = Arrays.copyOf(this.f8205zyhKqkFVOX, i);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int m8255EcrQTnpuWeUz() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.f8203EcrQTnpuWeUzy = i + 2;
        return ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public long m8256YbLdHgw() {
        long jM8237VOXoBRSAa = m8237VOXoBRSAa();
        if (jM8237VOXoBRSAa >= 0) {
            return jM8237VOXoBRSAa;
        }
        throw new IllegalStateException("Top bit not zero: " + jM8237VOXoBRSAa);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public char m8257puWeUzyhK(Charset charset) {
        Assertions.m8057EcrQTnpuWeUzy(f8201jtfZsNJMlC.contains(charset), "Unsupported charset: " + charset);
        return (char) (m8234lCixm(charset) >> 16);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m8258zyhKqkFVOX() {
        return this.f8204ixm - this.f8203EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m8259YbLdHgwGPDjtfZsN(ParsableBitArray parsableBitArray, int i) {
        m8227DjtfZs(parsableBitArray.f8199zyhKqkFVOX, 0, i);
        parsableBitArray.m8211EcrQTnpuWeU(0);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String m8260LdHgwGPDjtfZsNJM(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f8203EcrQTnpuWeUzy;
        int i3 = (i2 + i) - 1;
        String strM8348XoBRSAaYbLdHgw = Util.m8348XoBRSAaYbLdHgw(this.f8205zyhKqkFVOX, i2, (i3 >= this.f8204ixm || this.f8205zyhKqkFVOX[i3] != 0) ? i : i - 1);
        this.f8203EcrQTnpuWeUzy += i;
        return strM8348XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m8261ixm(int i) {
        m8246x6428a58a(this.f8203EcrQTnpuWeUzy + i);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public String m8262zyhKq(char c) {
        if (m8258zyhKqkFVOX() == 0) {
            return null;
        }
        int i = this.f8203EcrQTnpuWeUzy;
        while (i < this.f8204ixm && this.f8205zyhKqkFVOX[i] != c) {
            i++;
        }
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i2 = this.f8203EcrQTnpuWeUzy;
        String strM8348XoBRSAaYbLdHgw = Util.m8348XoBRSAaYbLdHgw(bArr, i2, i - i2);
        this.f8203EcrQTnpuWeUzy = i;
        if (i < this.f8204ixm) {
            this.f8203EcrQTnpuWeUzy = i + 1;
        }
        return strM8348XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public long m8263AaYbLdHgwGPDjtfZ() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        long j = ((long) bArr[i]) & 255;
        int i3 = i + 2;
        this.f8203EcrQTnpuWeUzy = i3;
        long j2 = j | ((((long) bArr[i2]) & 255) << 8);
        int i4 = i + 3;
        this.f8203EcrQTnpuWeUzy = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
        this.f8203EcrQTnpuWeUzy = i + 4;
        return ((((long) bArr[i4]) & 255) << 24) | j3;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m8264jtfZsNJMlC() {
        return this.f8203EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long m8265xm() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        long j = ((long) bArr[i]) & 255;
        int i3 = i + 2;
        this.f8203EcrQTnpuWeUzy = i3;
        long j2 = j | ((((long) bArr[i2]) & 255) << 8);
        int i4 = i + 3;
        this.f8203EcrQTnpuWeUzy = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i + 4;
        this.f8203EcrQTnpuWeUzy = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 24);
        int i6 = i + 5;
        this.f8203EcrQTnpuWeUzy = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i + 6;
        this.f8203EcrQTnpuWeUzy = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 40);
        int i8 = i + 7;
        this.f8203EcrQTnpuWeUzy = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 48);
        this.f8203EcrQTnpuWeUzy = i + 8;
        return ((((long) bArr[i8]) & 255) << 56) | j7;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m8266qkFVOXoBRSAaY() {
        return this.f8204ixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int m8267OXoBRSAaYbL() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        int i4 = i + 2;
        this.f8203EcrQTnpuWeUzy = i4;
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | i3;
        this.f8203EcrQTnpuWeUzy = i + 3;
        return (bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i5;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int m8268zyhKqkFVOX() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        int i4 = i + 2;
        this.f8203EcrQTnpuWeUzy = i4;
        int i5 = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | i3;
        int i6 = i + 3;
        this.f8203EcrQTnpuWeUzy = i6;
        int i7 = i5 | ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.f8203EcrQTnpuWeUzy = i + 4;
        return (bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i7;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public byte[] m8269oBRSAaY() {
        return this.f8205zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public Charset m8270VOXoBRSAaYb() {
        if (m8258zyhKqkFVOX() >= 3) {
            byte[] bArr = this.f8205zyhKqkFVOX;
            int i = this.f8203EcrQTnpuWeUzy;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.f8203EcrQTnpuWeUzy = i + 3;
                return AbstractC2498yhKqkFVOX.f23469ixm;
            }
        }
        if (m8258zyhKqkFVOX() < 2) {
            return null;
        }
        byte[] bArr2 = this.f8205zyhKqkFVOX;
        int i2 = this.f8203EcrQTnpuWeUzy;
        byte b = bArr2[i2];
        if (b == -2 && bArr2[i2 + 1] == -1) {
            this.f8203EcrQTnpuWeUzy = i2 + 2;
            return AbstractC2498yhKqkFVOX.f23468RSAaYb;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.f8203EcrQTnpuWeUzy = i2 + 2;
        return AbstractC2498yhKqkFVOX.f23472oBRSAaY;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m8271Cixm(int i) {
        Assertions.m8063zyhKqkFVOX(i >= 0 && i <= this.f8205zyhKqkFVOX.length);
        this.f8204ixm = i;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public short m8272jtfZsNJMlC() {
        byte[] bArr = this.f8205zyhKqkFVOX;
        int i = this.f8203EcrQTnpuWeUzy;
        int i2 = i + 1;
        this.f8203EcrQTnpuWeUzy = i2;
        int i3 = (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.f8203EcrQTnpuWeUzy = i + 2;
        return (short) ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i3);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m8273Cixm(Charset charset) {
        if (m8250qkFVOXoB(charset, f8200RSAaYb) == '\r') {
            m8250qkFVOXoB(charset, f8202oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m8274hKqkFVOX() {
        int iM8241lCixm = m8241lCixm();
        if (iM8241lCixm >= 0) {
            return iM8241lCixm;
        }
        throw new IllegalStateException("Top bit not zero: " + iM8241lCixm);
    }

    public ParsableByteArray(int i) {
        this.f8205zyhKqkFVOX = new byte[i];
        this.f8204ixm = i;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f8205zyhKqkFVOX = bArr;
        this.f8204ixm = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.f8205zyhKqkFVOX = bArr;
        this.f8204ixm = i;
    }
}
