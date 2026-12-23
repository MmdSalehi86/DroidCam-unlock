package androidx.media3.common.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class ParsableBitArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f8196EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f8197RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f8198ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f8199zyhKqkFVOX;

    public ParsableBitArray() {
        this.f8199zyhKqkFVOX = Util.f8242jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m8207EcrQTnpuWeUzy() {
        return ((this.f8197RSAaYb - this.f8196EcrQTnpuWeUzy) * 8) - this.f8198ixm;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String m8208DjtfZs(int i, Charset charset) {
        byte[] bArr = new byte[i];
        m8219YbLdHgwGPDjtfZsN(bArr, 0, i);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m8209RSAaYb() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8198ixm == 0);
        return this.f8196EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long m8210fZsNJMl(int i) {
        return i <= 32 ? Util.m8335xb6ca75cb(m8217puWeUzyhK(i)) : Util.m8382hKqkFVOXoB(m8217puWeUzyhK(i - 32), m8217puWeUzyhK(32));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m8211EcrQTnpuWeU(int i) {
        int i2 = i / 8;
        this.f8196EcrQTnpuWeUzy = i2;
        this.f8198ixm = i - (i2 * 8);
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m8212lCixm(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f8199zyhKqkFVOX;
            int i4 = this.f8196EcrQTnpuWeUzy;
            int i5 = i4 + 1;
            this.f8196EcrQTnpuWeUzy = i5;
            byte b = bArr2[i4];
            int i6 = this.f8198ixm;
            byte b2 = (byte) (b << i6);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i7));
        bArr[i3] = b3;
        int i8 = this.f8198ixm;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.f8199zyhKqkFVOX;
            int i9 = this.f8196EcrQTnpuWeUzy;
            this.f8196EcrQTnpuWeUzy = i9 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i8));
            this.f8198ixm = i8 - 8;
        }
        int i10 = this.f8198ixm + i7;
        this.f8198ixm = i10;
        byte[] bArr4 = this.f8199zyhKqkFVOX;
        int i11 = this.f8196EcrQTnpuWeUzy;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i3]);
        if (i10 == 8) {
            this.f8198ixm = 0;
            this.f8196EcrQTnpuWeUzy = i11 + 1;
        }
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m8213DjtfZsNJMl(int i) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8198ixm == 0);
        this.f8196EcrQTnpuWeUzy += i;
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m8214RSAaYbLdHgwGP(byte[] bArr, int i) {
        this.f8199zyhKqkFVOX = bArr;
        this.f8196EcrQTnpuWeUzy = 0;
        this.f8198ixm = 0;
        this.f8197RSAaYb = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m8215qkFVOXoB(ParsableByteArray parsableByteArray) {
        m8214RSAaYbLdHgwGP(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8266qkFVOXoBRSAaY());
        m8211EcrQTnpuWeU(parsableByteArray.m8264jtfZsNJMlC() * 8);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8216ixm() {
        if (this.f8198ixm == 0) {
            return;
        }
        this.f8198ixm = 0;
        this.f8196EcrQTnpuWeUzy++;
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m8217puWeUzyhK(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f8198ixm += i;
        int i3 = 0;
        while (true) {
            i2 = this.f8198ixm;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f8198ixm = i4;
            byte[] bArr = this.f8199zyhKqkFVOX;
            int i5 = this.f8196EcrQTnpuWeUzy;
            this.f8196EcrQTnpuWeUzy = i5 + 1;
            i3 |= (bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i4;
        }
        byte[] bArr2 = this.f8199zyhKqkFVOX;
        int i6 = this.f8196EcrQTnpuWeUzy;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i2)));
        if (i2 == 8) {
            this.f8198ixm = 0;
            this.f8196EcrQTnpuWeUzy = i6 + 1;
        }
        m8218zyhKqkFVOX();
        return i7;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8218zyhKqkFVOX() {
        int i;
        int i2 = this.f8196EcrQTnpuWeUzy;
        Assertions.m8065qkFVOXoBRSAaY(i2 >= 0 && (i2 < (i = this.f8197RSAaYb) || (i2 == i && this.f8198ixm == 0)));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m8219YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8198ixm == 0);
        System.arraycopy(this.f8199zyhKqkFVOX, this.f8196EcrQTnpuWeUzy, bArr, i, i2);
        this.f8196EcrQTnpuWeUzy += i2;
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m8220zyhKq(byte[] bArr) {
        m8214RSAaYbLdHgwGP(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m8221jtfZsNJMlC(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int iMin = Math.min(8 - this.f8198ixm, i2);
        int i3 = this.f8198ixm;
        int i4 = (8 - i3) - iMin;
        byte[] bArr = this.f8199zyhKqkFVOX;
        int i5 = this.f8196EcrQTnpuWeUzy;
        byte b = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr[i5]);
        bArr[i5] = b;
        int i6 = i2 - iMin;
        bArr[i5] = (byte) (b | ((i >>> i6) << i4));
        int i7 = i5 + 1;
        while (i6 > 8) {
            this.f8199zyhKqkFVOX[i7] = (byte) (i >>> (i6 - 8));
            i6 -= 8;
            i7++;
        }
        int i8 = 8 - i6;
        byte[] bArr2 = this.f8199zyhKqkFVOX;
        byte b2 = (byte) (bArr2[i7] & ((1 << i8) - 1));
        bArr2[i7] = b2;
        bArr2[i7] = (byte) (((i & ((1 << i6) - 1)) << i8) | b2);
        m8223OXoBRSAaYbL(i2);
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m8222qkFVOXoBRSAaY() {
        boolean z = (this.f8199zyhKqkFVOX[this.f8196EcrQTnpuWeUzy] & (128 >> this.f8198ixm)) != 0;
        m8224zyhKqkFVOX();
        return z;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m8223OXoBRSAaYbL(int i) {
        int i2 = i / 8;
        int i3 = this.f8196EcrQTnpuWeUzy + i2;
        this.f8196EcrQTnpuWeUzy = i3;
        int i4 = this.f8198ixm + (i - (i2 * 8));
        this.f8198ixm = i4;
        if (i4 > 7) {
            this.f8196EcrQTnpuWeUzy = i3 + 1;
            this.f8198ixm = i4 - 8;
        }
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m8224zyhKqkFVOX() {
        int i = this.f8198ixm + 1;
        this.f8198ixm = i;
        if (i == 8) {
            this.f8198ixm = 0;
            this.f8196EcrQTnpuWeUzy++;
        }
        m8218zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m8225oBRSAaY() {
        return (this.f8196EcrQTnpuWeUzy * 8) + this.f8198ixm;
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.f8199zyhKqkFVOX = bArr;
        this.f8197RSAaYb = i;
    }
}
