package com.dev47apps.obsdroidcam;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1856sNJMlCixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C0778j1 f21698EcrQTnpuWeUzy = new C0778j1();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public StringBuilder f21699RSAaYb = new StringBuilder();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f21700ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f21701zyhKqkFVOX;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* synthetic */ Void m23830hKqkFVOX(AbstractC1856sNJMlCixm abstractC1856sNJMlCixm, String str, int i, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i2 & 2) != 0) {
            i = abstractC1856sNJMlCixm.f21701zyhKqkFVOX;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return abstractC1856sNJMlCixm.m23854AaYbLdHgwGPDjtfZ(str, i, str2);
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) mo18035jtfZsNJMlC()) + "', currentPosition=" + this.f21701zyhKqkFVOX + ')';
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m23831EcrQTnpuWeUzy(int i) {
        int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
        if (iMo18025EcrQTnpuWeU == -1) {
            m23830hKqkFVOX(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new C0691h2();
        }
        int i2 = iMo18025EcrQTnpuWeU + 1;
        char cCharAt = mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU);
        if (cCharAt == 'u') {
            return m23833RSAaYb(mo18035jtfZsNJMlC(), i2);
        }
        char cM25449EcrQTnpuWeUzy = AbstractC2285AaYbLdHgwGPDjtfZ.m25449EcrQTnpuWeUzy(cCharAt);
        if (cM25449EcrQTnpuWeUzy != 0) {
            this.f21699RSAaYb.append(cM25449EcrQTnpuWeUzy);
            return i2;
        }
        m23830hKqkFVOX(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract String mo18023DjtfZs(String str, boolean z);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final byte m23832lCixm() {
        CharSequence charSequenceMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        int i = this.f21701zyhKqkFVOX;
        while (true) {
            int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU == -1) {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo18035jtfZsNJMlC.charAt(iMo18025EcrQTnpuWeU);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                return AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(cCharAt);
            }
            i = iMo18025EcrQTnpuWeU + 1;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m23833RSAaYb(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.f21699RSAaYb.append((char) ((m23840RSAaY(charSequence, i) << 12) + (m23840RSAaY(charSequence, i + 1) << 8) + (m23840RSAaY(charSequence, i + 2) << 4) + m23840RSAaY(charSequence, i + 3)));
            return i2;
        }
        this.f21701zyhKqkFVOX = i;
        mo18033xm();
        if (this.f21701zyhKqkFVOX + 4 < charSequence.length()) {
            return m23833RSAaYb(charSequence, this.f21701zyhKqkFVOX);
        }
        m23830hKqkFVOX(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m23834fZsNJMl(String str, int i) {
        if (mo18035jtfZsNJMlC().length() - i < str.length()) {
            m23830hKqkFVOX(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new C0691h2();
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (mo18035jtfZsNJMlC().charAt(i + i2) | ' ')) {
                m23830hKqkFVOX(this, "Expected valid boolean literal prefix, but had '" + m23845DjtfZsNJMl() + '\'', 0, null, 6, null);
                throw new C0691h2();
            }
        }
        this.f21701zyhKqkFVOX = i + str.length();
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m23835xb13f1487(char c) {
        int i = this.f21701zyhKqkFVOX - 1;
        this.f21701zyhKqkFVOX = i;
        if (i >= 0 && c == '\"' && N.m18265EcrQTnpuWeUzy(m23845DjtfZsNJMl(), "null")) {
            m23854AaYbLdHgwGPDjtfZ("Expected string literal but 'null' literal was found", this.f21701zyhKqkFVOX - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new C0691h2();
        }
        m23850EcrQTnpuWeUz(AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(c));
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final long m23836EcrQTnpuWeU() {
        boolean z;
        int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(mo21890XoBRSAaYbLdHgw());
        if (iMo18025EcrQTnpuWeU >= mo18035jtfZsNJMlC().length() || iMo18025EcrQTnpuWeU == -1) {
            m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
            throw new C0691h2();
        }
        if (mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU) == '\"') {
            iMo18025EcrQTnpuWeU++;
            if (iMo18025EcrQTnpuWeU == mo18035jtfZsNJMlC().length()) {
                m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
                throw new C0691h2();
            }
            z = true;
        } else {
            z = false;
        }
        int i = iMo18025EcrQTnpuWeU;
        boolean z2 = false;
        boolean z3 = true;
        long j = 0;
        while (z3) {
            char cCharAt = mo18035jtfZsNJMlC().charAt(i);
            if (cCharAt != '-') {
                if (AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(cCharAt) != 0) {
                    break;
                }
                i++;
                z3 = i != mo18035jtfZsNJMlC().length();
                int i2 = cCharAt - '0';
                if (i2 < 0 || i2 >= 10) {
                    m23830hKqkFVOX(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                    throw new C0691h2();
                }
                j = (j * ((long) 10)) - ((long) i2);
                if (j > 0) {
                    m23830hKqkFVOX(this, "Numeric value overflow", 0, null, 6, null);
                    throw new C0691h2();
                }
            } else {
                if (i != iMo18025EcrQTnpuWeU) {
                    m23830hKqkFVOX(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    throw new C0691h2();
                }
                i++;
                z2 = true;
            }
        }
        if (iMo18025EcrQTnpuWeU == i || (z2 && iMo18025EcrQTnpuWeU == i - 1)) {
            m23830hKqkFVOX(this, "Expected numeric literal", 0, null, 6, null);
            throw new C0691h2();
        }
        if (z) {
            if (!z3) {
                m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
                throw new C0691h2();
            }
            if (mo18035jtfZsNJMlC().charAt(i) != '\"') {
                m23830hKqkFVOX(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new C0691h2();
            }
            i++;
        }
        this.f21701zyhKqkFVOX = i;
        if (z2) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        m23830hKqkFVOX(this, "Numeric value overflow", 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean m23837OXoBRS() {
        int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(mo21890XoBRSAaYbLdHgw());
        int length = mo18035jtfZsNJMlC().length() - iMo18025EcrQTnpuWeU;
        if (length < 4 || iMo18025EcrQTnpuWeU == -1) {
            return true;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU + i)) {
                return true;
            }
        }
        if (length > 4 && AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU + 4)) == 0) {
            return true;
        }
        this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU + 4;
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m23838lCixm() {
        boolean z;
        int iMo21890XoBRSAaYbLdHgw = mo21890XoBRSAaYbLdHgw();
        if (iMo21890XoBRSAaYbLdHgw == mo18035jtfZsNJMlC().length()) {
            m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
            throw new C0691h2();
        }
        if (mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw) == '\"') {
            iMo21890XoBRSAaYbLdHgw++;
            z = true;
        } else {
            z = false;
        }
        boolean zM23851puWeUzyhK = m23851puWeUzyhK(iMo21890XoBRSAaYbLdHgw);
        if (!z) {
            return zM23851puWeUzyhK;
        }
        if (this.f21701zyhKqkFVOX == mo18035jtfZsNJMlC().length()) {
            m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
            throw new C0691h2();
        }
        if (mo18035jtfZsNJMlC().charAt(this.f21701zyhKqkFVOX) == '\"') {
            this.f21701zyhKqkFVOX++;
            return zM23851puWeUzyhK;
        }
        m23830hKqkFVOX(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public abstract int mo18025EcrQTnpuWeU(int i);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m23839VOXoBRSAa(String str) {
        N.m18278jtfZsNJMlC(str, "key");
        m23854AaYbLdHgwGPDjtfZ("Encountered an unknown key '" + str + '\'', Pk.m18537JMlC(mo18026eUzyhK(0, this.f21701zyhKqkFVOX), str, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public int mo21890XoBRSAaYbLdHgw() {
        int iMo18025EcrQTnpuWeU;
        char cCharAt;
        int i = this.f21701zyhKqkFVOX;
        while (true) {
            iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU == -1 || !((cCharAt = mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i = iMo18025EcrQTnpuWeU + 1;
        }
        this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
        return iMo18025EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m23841zyhKqkFVO(char c) {
        return !(c == '}' || c == ']' || c == ':' || c == ',');
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final String m23842lCixm(int i, int i2) {
        mo18034oBRSAaY(i, i2);
        String string = this.f21699RSAaYb.toString();
        N.m18281oBRSAaY(string, "escapedString.toString()");
        this.f21699RSAaYb.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public String mo18026eUzyhK(int i, int i2) {
        return mo18035jtfZsNJMlC().subSequence(i, i2).toString();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final String m23843ZsNJMlCixm(boolean z) {
        String strM23857zyhKqkFVOX;
        byte bM23832lCixm = m23832lCixm();
        if (z) {
            if (bM23832lCixm != 1 && bM23832lCixm != 0) {
                return null;
            }
            strM23857zyhKqkFVOX = m23845DjtfZsNJMl();
        } else {
            if (bM23832lCixm != 1) {
                return null;
            }
            strM23857zyhKqkFVOX = m23857zyhKqkFVOX();
        }
        this.f21700ixm = strM23857zyhKqkFVOX;
        return strM23857zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m23844sNJMlCixm() {
        if (mo18028qkFVOXoB() == 10) {
            return;
        }
        m23830hKqkFVOX(this, "Expected EOF after parsing, but had " + mo18035jtfZsNJMlC().charAt(this.f21701zyhKqkFVOX - 1) + " instead", 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final String m23845DjtfZsNJMl() {
        if (this.f21700ixm != null) {
            return m23846OXoBRSAa();
        }
        int iMo21890XoBRSAaYbLdHgw = mo21890XoBRSAaYbLdHgw();
        if (iMo21890XoBRSAaYbLdHgw >= mo18035jtfZsNJMlC().length() || iMo21890XoBRSAaYbLdHgw == -1) {
            m23830hKqkFVOX(this, "EOF", iMo21890XoBRSAaYbLdHgw, null, 4, null);
            throw new C0691h2();
        }
        byte bM25450zyhKqkFVOX = AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw));
        if (bM25450zyhKqkFVOX == 1) {
            return m23857zyhKqkFVOX();
        }
        if (bM25450zyhKqkFVOX != 0) {
            m23830hKqkFVOX(this, "Expected beginning of the string, but got " + mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw), 0, null, 6, null);
            throw new C0691h2();
        }
        boolean z = false;
        while (AbstractC2285AaYbLdHgwGPDjtfZ.m25450zyhKqkFVOX(mo18035jtfZsNJMlC().charAt(iMo21890XoBRSAaYbLdHgw)) == 0) {
            iMo21890XoBRSAaYbLdHgw++;
            if (iMo21890XoBRSAaYbLdHgw >= mo18035jtfZsNJMlC().length()) {
                mo18034oBRSAaY(this.f21701zyhKqkFVOX, iMo21890XoBRSAaYbLdHgw);
                int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(iMo21890XoBRSAaYbLdHgw);
                if (iMo18025EcrQTnpuWeU == -1) {
                    this.f21701zyhKqkFVOX = iMo21890XoBRSAaYbLdHgw;
                    return m23842lCixm(0, 0);
                }
                iMo21890XoBRSAaYbLdHgw = iMo18025EcrQTnpuWeU;
                z = true;
            }
        }
        String strMo18026eUzyhK = !z ? mo18026eUzyhK(this.f21701zyhKqkFVOX, iMo21890XoBRSAaYbLdHgw) : m23842lCixm(this.f21701zyhKqkFVOX, iMo21890XoBRSAaYbLdHgw);
        this.f21701zyhKqkFVOX = iMo21890XoBRSAaYbLdHgw;
        return strMo18026eUzyhK;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final String m23846OXoBRSAa() {
        String str = this.f21700ixm;
        N.m18273ixm(str);
        this.f21700ixm = null;
        return str;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo21891RSAaYbLdHgwGP(char c) {
        mo18033xm();
        CharSequence charSequenceMo18035jtfZsNJMlC = mo18035jtfZsNJMlC();
        int i = this.f21701zyhKqkFVOX;
        while (true) {
            int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
            if (iMo18025EcrQTnpuWeU == -1) {
                this.f21701zyhKqkFVOX = iMo18025EcrQTnpuWeU;
                m23835xb13f1487(c);
                return;
            }
            int i2 = iMo18025EcrQTnpuWeU + 1;
            char cCharAt = charSequenceMo18035jtfZsNJMlC.charAt(iMo18025EcrQTnpuWeU);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f21701zyhKqkFVOX = i2;
                if (cCharAt == c) {
                    return;
                } else {
                    m23835xb13f1487(c);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract byte mo18028qkFVOXoB();

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m23847Cixm(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte bM23832lCixm = m23832lCixm();
        if (bM23832lCixm != 8 && bM23832lCixm != 6) {
            m23845DjtfZsNJMl();
            return;
        }
        while (true) {
            byte bM23832lCixm2 = m23832lCixm();
            if (bM23832lCixm2 != 1) {
                if (bM23832lCixm2 == 8 || bM23832lCixm2 == 6) {
                    arrayList.add(Byte.valueOf(bM23832lCixm2));
                } else if (bM23832lCixm2 == 9) {
                    if (((Number) AbstractC2183aYbLdHgw.m25171ixm(arrayList)).byteValue() != 8) {
                        throw W0.m19258jtfZsNJMlC(this.f21701zyhKqkFVOX, "found ] instead of } at path: " + this.f21698EcrQTnpuWeUzy, mo18035jtfZsNJMlC());
                    }
                    AbstractC2273HgwGPDjt.m25432LdHgwGPDjtfZsNJM(arrayList);
                } else if (bM23832lCixm2 == 7) {
                    if (((Number) AbstractC2183aYbLdHgw.m25171ixm(arrayList)).byteValue() != 6) {
                        throw W0.m19258jtfZsNJMlC(this.f21701zyhKqkFVOX, "found } instead of ] at path: " + this.f21698EcrQTnpuWeUzy, mo18035jtfZsNJMlC());
                    }
                    AbstractC2273HgwGPDjt.m25432LdHgwGPDjtfZsNJM(arrayList);
                } else if (bM23832lCixm2 == 10) {
                    m23830hKqkFVOX(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new C0691h2();
                }
                mo18028qkFVOXoB();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z) {
                m23845DjtfZsNJMl();
            } else {
                mo18031YbLdHgwGPDjtfZsN();
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final String m23848ixm() {
        String strM23845DjtfZsNJMl = m23845DjtfZsNJMl();
        if (!N.m18265EcrQTnpuWeUzy(strM23845DjtfZsNJMl, "null") || !m23858VOXoBRSAaYb()) {
            return strM23845DjtfZsNJMl;
        }
        m23830hKqkFVOX(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m23849ixm(int i, int i2) {
        mo18034oBRSAaY(i, i2);
        return m23831EcrQTnpuWeUzy(i2 + 1);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Void m23850EcrQTnpuWeUz(byte b) {
        String str;
        if (b == 1) {
            str = "quotation mark '\"'";
        } else if (b == 4) {
            str = "comma ','";
        } else if (b == 5) {
            str = "colon ':'";
        } else if (b == 6) {
            str = JmghxPSwNM.RFk;
        } else if (b == 7) {
            str = "end of the object '}'";
        } else if (b == 8) {
            str = "start of the array '['";
        } else {
            str = b == 9 ? "end of the array ']'" : "valid token";
        }
        m23830hKqkFVOX(this, "Expected " + str + ", but had '" + ((this.f21701zyhKqkFVOX == mo18035jtfZsNJMlC().length() || this.f21701zyhKqkFVOX <= 0) ? "EOF" : String.valueOf(mo18035jtfZsNJMlC().charAt(this.f21701zyhKqkFVOX - 1))) + "' instead", this.f21701zyhKqkFVOX - 1, null, 4, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public abstract boolean mo18030YbLdHgw();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m23851puWeUzyhK(int i) {
        int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(i);
        if (iMo18025EcrQTnpuWeU >= mo18035jtfZsNJMlC().length() || iMo18025EcrQTnpuWeU == -1) {
            m23830hKqkFVOX(this, "EOF", 0, null, 6, null);
            throw new C0691h2();
        }
        int i2 = iMo18025EcrQTnpuWeU + 1;
        int iCharAt = mo18035jtfZsNJMlC().charAt(iMo18025EcrQTnpuWeU) | ' ';
        if (iCharAt == 102) {
            m23834fZsNJMl("alse", i2);
            return false;
        }
        if (iCharAt == 116) {
            m23834fZsNJMl("rue", i2);
            return true;
        }
        m23830hKqkFVOX(this, "Expected valid boolean literal prefix, but had '" + m23845DjtfZsNJMl() + '\'', 0, null, 6, null);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public abstract String mo18031YbLdHgwGPDjtfZsN();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final StringBuilder m23852LdHgwGPDjtfZsNJM() {
        return this.f21699RSAaYb;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final byte m23853zyhKq(byte b) {
        byte bMo18028qkFVOXoB = mo18028qkFVOXoB();
        if (bMo18028qkFVOXoB == b) {
            return bMo18028qkFVOXoB;
        }
        m23850EcrQTnpuWeUz(b);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Void m23854AaYbLdHgwGPDjtfZ(String str, int i, String str2) {
        String str3;
        N.m18278jtfZsNJMlC(str, "message");
        N.m18278jtfZsNJMlC(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw W0.m19258jtfZsNJMlC(i, str + " at path: " + this.f21698EcrQTnpuWeUzy.m20552zyhKqkFVOX() + str3, mo18035jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract boolean mo18032jtfZsNJMlC();

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo18033xm() {
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m23855qkFVOXoBRSAaY() {
        return m23851puWeUzyhK(mo21890XoBRSAaYbLdHgw());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final String m23856OXoBRSAaYbL(CharSequence charSequence, int i, int i2) {
        N.m18278jtfZsNJMlC(charSequence, "source");
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iMo18025EcrQTnpuWeU = mo18025EcrQTnpuWeU(m23849ixm(i, i2));
                if (iMo18025EcrQTnpuWeU == -1) {
                    m23830hKqkFVOX(this, "EOF", iMo18025EcrQTnpuWeU, null, 4, null);
                    throw new C0691h2();
                }
                z = true;
                i = iMo18025EcrQTnpuWeU;
                i2 = i;
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    mo18034oBRSAaY(i, i2);
                    int iMo18025EcrQTnpuWeU2 = mo18025EcrQTnpuWeU(i2);
                    if (iMo18025EcrQTnpuWeU2 == -1) {
                        m23830hKqkFVOX(this, "EOF", iMo18025EcrQTnpuWeU2, null, 4, null);
                        throw new C0691h2();
                    }
                    i = iMo18025EcrQTnpuWeU2;
                    i2 = i;
                    z = true;
                } else {
                    continue;
                }
            }
            cCharAt = charSequence.charAt(i2);
        }
        String strMo18026eUzyhK = !z ? mo18026eUzyhK(i, i2) : m23842lCixm(i, i2);
        this.f21701zyhKqkFVOX = i2 + 1;
        return strMo18026eUzyhK;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final String m23857zyhKqkFVOX() {
        return this.f21700ixm != null ? m23846OXoBRSAa() : mo18031YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo18034oBRSAaY(int i, int i2) {
        this.f21699RSAaYb.append(mo18035jtfZsNJMlC(), i, i2);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m23858VOXoBRSAaYb() {
        return mo18035jtfZsNJMlC().charAt(this.f21701zyhKqkFVOX - 1) != '\"';
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public abstract CharSequence mo18035jtfZsNJMlC();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int m23840RSAaY(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m23830hKqkFVOX(this, "Invalid toHexChar char '" + cCharAt + wOsbJFEvz.WQhDiIgjwtoCdr, 0, null, 6, null);
        throw new C0691h2();
    }
}
