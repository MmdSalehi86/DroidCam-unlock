package androidx.media3.container;

import androidx.media3.common.util.Assertions;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ParsableNalUnitBitArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f8300EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f8301RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f8302ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] f8303zyhKqkFVOX;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        m8466lCixm(bArr, i, i2);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m8462EcrQTnpuWeUzy(int i) {
        int i2 = this.f8302ixm;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f8301RSAaYb + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f8300EcrQTnpuWeUzy) {
                break;
            }
            if (m8465fZsNJMl(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f8300EcrQTnpuWeUzy;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m8463DjtfZs(int i) {
        int i2 = this.f8302ixm;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f8302ixm = i4;
        int i5 = this.f8301RSAaYb + (i - (i3 * 8));
        this.f8301RSAaYb = i5;
        if (i5 > 7) {
            this.f8302ixm = i4 + 1;
            this.f8301RSAaYb = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f8302ixm) {
                m8469zyhKqkFVOX();
                return;
            } else if (m8465fZsNJMl(i2)) {
                this.f8302ixm++;
                i2 += 2;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m8464RSAaYb() {
        boolean z = (this.f8303zyhKqkFVOX[this.f8302ixm] & (128 >> this.f8301RSAaYb)) != 0;
        m8470YbLdHgwGPDjtfZsN();
        return z;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m8465fZsNJMl(int i) {
        if (2 > i || i >= this.f8300EcrQTnpuWeUzy) {
            return false;
        }
        byte[] bArr = this.f8303zyhKqkFVOX;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m8466lCixm(byte[] bArr, int i, int i2) {
        this.f8303zyhKqkFVOX = bArr;
        this.f8302ixm = i;
        this.f8300EcrQTnpuWeUzy = i2;
        this.f8301RSAaYb = 0;
        m8469zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m8467ixm() {
        int i = this.f8302ixm;
        int i2 = this.f8301RSAaYb;
        int i3 = 0;
        while (this.f8302ixm < this.f8300EcrQTnpuWeUzy && !m8464RSAaYb()) {
            i3++;
        }
        boolean z = this.f8302ixm == this.f8300EcrQTnpuWeUzy;
        this.f8302ixm = i;
        this.f8301RSAaYb = i2;
        return !z && m8462EcrQTnpuWeUzy((i3 * 2) + 1);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m8468puWeUzyhK() {
        return m8471jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m8469zyhKqkFVOX() {
        int i;
        int i2 = this.f8302ixm;
        Assertions.m8065qkFVOXoBRSAaY(i2 >= 0 && (i2 < (i = this.f8300EcrQTnpuWeUzy) || (i2 == i && this.f8301RSAaYb == 0)));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m8470YbLdHgwGPDjtfZsN() {
        int i = this.f8301RSAaYb + 1;
        this.f8301RSAaYb = i;
        if (i == 8) {
            this.f8301RSAaYb = 0;
            int i2 = this.f8302ixm;
            this.f8302ixm = i2 + (m8465fZsNJMl(i2 + 1) ? 2 : 1);
        }
        m8469zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m8471jtfZsNJMlC() {
        int i = 0;
        while (!m8464RSAaYb()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m8473oBRSAaY(i) : 0);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m8472qkFVOXoBRSAaY() {
        int iM8471jtfZsNJMlC = m8471jtfZsNJMlC();
        return (iM8471jtfZsNJMlC % 2 == 0 ? -1 : 1) * ((iM8471jtfZsNJMlC + 1) / 2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m8473oBRSAaY(int i) {
        int i2;
        this.f8301RSAaYb += i;
        int i3 = 0;
        while (true) {
            i2 = this.f8301RSAaYb;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f8301RSAaYb = i5;
            byte[] bArr = this.f8303zyhKqkFVOX;
            int i6 = this.f8302ixm;
            i3 |= (bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i5;
            if (!m8465fZsNJMl(i6 + 1)) {
                i4 = 1;
            }
            this.f8302ixm = i6 + i4;
        }
        byte[] bArr2 = this.f8303zyhKqkFVOX;
        int i7 = this.f8302ixm;
        int i8 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - i2)));
        if (i2 == 8) {
            this.f8301RSAaYb = 0;
            this.f8302ixm = i7 + (m8465fZsNJMl(i7 + 1) ? 2 : 1);
        }
        m8469zyhKqkFVOX();
        return i8;
    }
}
