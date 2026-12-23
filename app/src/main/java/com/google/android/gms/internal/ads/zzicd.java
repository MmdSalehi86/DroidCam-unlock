package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzicd implements Closeable {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f43287EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public String[] f43292eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public long f43293ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int[] f43294OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int[] f43295Cixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Reader f43299hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzibl f43296EcrQTnpuWeUz = zzibl.LEGACY_STRICT;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final char[] f43288VOXoBRSAa = new char[Segment.SHARE_MINIMUM];

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f43289RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f43297LdHgwGPDjtfZsNJM = 0;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f43298jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f43291zyhKqkFVO = 0;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f43286lCixm = 0;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f43290XoBRSAaYbLdHgw = 1;

    static {
        zzibn.f43251zyhKqkFVOX = new zzicc();
    }

    public zzicd(Reader reader) {
        int[] iArr = new int[32];
        this.f43295Cixm = iArr;
        iArr[0] = 6;
        this.f43292eUzyhK = new String[32];
        this.f43294OXoBRSAa = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f43299hKqkFVOX = reader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f43286lCixm = 0;
        this.f43295Cixm[0] = 8;
        this.f43290XoBRSAaYbLdHgw = 1;
        this.f43299hKqkFVOX.close();
    }

    public final String toString() {
        return zzicd.class.getSimpleName().concat(m39240OXoBRSAa());
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m39228vIEcrQTnpuWeU() {
        char c;
        do {
            if (this.f43289RSAaY >= this.f43297LdHgwGPDjtfZsNJM && !m39239x6428a58a(1)) {
                return;
            }
            char[] cArr = this.f43288VOXoBRSAa;
            int i = this.f43289RSAaY;
            int i2 = i + 1;
            this.f43289RSAaY = i2;
            c = cArr[i];
            if (c == '\n') {
                this.f43298jtfZsNJMlC++;
                this.f43291zyhKqkFVO = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39229RSAaYb() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN != 4) {
            throw m39246zyhK("END_ARRAY");
        }
        int i = this.f43290XoBRSAaYbLdHgw;
        this.f43290XoBRSAaYbLdHgw = i - 1;
        int[] iArr = this.f43294OXoBRSAa;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.f43286lCixm = 0;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final zzicg m39230(String str) throws zzicg {
        String strM39240OXoBRSAa = m39240OXoBRSAa();
        StringBuilder sb = new StringBuilder(str.length() + strM39240OXoBRSAa.length() + 79);
        sb.append(str);
        sb.append(strM39240OXoBRSAa);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
        throw new zzicg(sb.toString());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m39231fZsNJMl() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        return (iM39247YbLdHgwGPDjtfZsN == 2 || iM39247YbLdHgwGPDjtfZsN == 4 || iM39247YbLdHgwGPDjtfZsN == 17) ? false : true;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final String m39232xb13f1487(char c) throws zzicg {
        char[] cArr;
        int i;
        StringBuilder sb = null;
        do {
            int i2 = this.f43289RSAaY;
            int i3 = this.f43297LdHgwGPDjtfZsNJM;
            int i4 = i2;
            while (true) {
                cArr = this.f43288VOXoBRSAa;
                if (i2 < i3) {
                    int i5 = i2 + 1;
                    char c2 = cArr[i2];
                    zzibl zziblVar = this.f43296EcrQTnpuWeUz;
                    zzibl zziblVar2 = zzibl.STRICT;
                    if (zziblVar == zziblVar2 && c2 < ' ') {
                        throw m39230("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                    }
                    if (c2 == c) {
                        int i6 = (i5 - i4) - 1;
                        this.f43289RSAaY = i5;
                        if (sb == null) {
                            return new String(cArr, i4, i6);
                        }
                        sb.append(cArr, i4, i6);
                        return sb.toString();
                    }
                    char c3 = '\n';
                    if (c2 == '\\') {
                        int i7 = i5 - i4;
                        int i8 = i7 - 1;
                        this.f43289RSAaY = i5;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i7 + i7, 16));
                        }
                        sb.append(cArr, i4, i8);
                        if (this.f43289RSAaY == this.f43297LdHgwGPDjtfZsNJM && !m39239x6428a58a(1)) {
                            throw m39230("Unterminated escape sequence");
                        }
                        int i9 = this.f43289RSAaY;
                        int i10 = i9 + 1;
                        this.f43289RSAaY = i10;
                        char c4 = cArr[i9];
                        if (c4 != '\n') {
                            if (c4 == '\"') {
                                c3 = c4;
                            } else {
                                if (c4 != '\'') {
                                    if (c4 != '/' && c4 != '\\') {
                                        if (c4 == 'b') {
                                            c3 = '\b';
                                        } else if (c4 == 'f') {
                                            c3 = '\f';
                                        } else if (c4 != 'n') {
                                            if (c4 == 'r') {
                                                c3 = '\r';
                                            } else if (c4 == 't') {
                                                c3 = '\t';
                                            } else {
                                                if (c4 != 'u') {
                                                    throw m39230("Invalid escape sequence");
                                                }
                                                if (i9 + 5 > this.f43297LdHgwGPDjtfZsNJM && !m39239x6428a58a(4)) {
                                                    throw m39230("Unterminated escape sequence");
                                                }
                                                int i11 = this.f43289RSAaY;
                                                int i12 = i11 + 4;
                                                int i13 = 0;
                                                while (i11 < i12) {
                                                    int i14 = i13 << 4;
                                                    char c5 = cArr[i11];
                                                    if (c5 >= '0' && c5 <= '9') {
                                                        i = c5 - '0';
                                                    } else if (c5 >= 'a' && c5 <= 'f') {
                                                        i = c5 - 'W';
                                                    } else {
                                                        if (c5 < 'A' || c5 > 'F') {
                                                            throw m39230("Malformed Unicode escape \\u".concat(new String(cArr, this.f43289RSAaY, 4)));
                                                        }
                                                        i = c5 - '7';
                                                    }
                                                    i13 = i14 + i;
                                                    i11++;
                                                }
                                                this.f43289RSAaY += 4;
                                                c3 = (char) i13;
                                            }
                                        }
                                    }
                                }
                                c3 = c4;
                            }
                            sb.append(c3);
                            i4 = this.f43289RSAaY;
                            i3 = this.f43297LdHgwGPDjtfZsNJM;
                            i2 = i4;
                        } else {
                            if (this.f43296EcrQTnpuWeUz == zziblVar2) {
                                throw m39230("Cannot escape a newline character in strict mode");
                            }
                            this.f43298jtfZsNJMlC++;
                            this.f43291zyhKqkFVO = i10;
                        }
                        if (this.f43296EcrQTnpuWeUz == zziblVar2) {
                            throw m39230("Invalid escaped character \"'\" in strict mode");
                        }
                        c3 = c4;
                        sb.append(c3);
                        i4 = this.f43289RSAaY;
                        i3 = this.f43297LdHgwGPDjtfZsNJM;
                        i2 = i4;
                    } else {
                        if (c2 == '\n') {
                            this.f43298jtfZsNJMlC++;
                            this.f43291zyhKqkFVO = i5;
                        }
                        i2 = i5;
                    }
                }
            }
            int i15 = i2 - i4;
            if (sb == null) {
                sb = new StringBuilder(Math.max(i15 + i15, 16));
            }
            sb.append(cArr, i4, i15);
            this.f43289RSAaY = i2;
        } while (m39239x6428a58a(1));
        throw m39230("Unterminated string");
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean m39233OXoBRS(char c) throws zzicg {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m39250tfZsNJMlCixm();
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m39234lCixm() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN != 2) {
            throw m39246zyhK("END_OBJECT");
        }
        int i = this.f43290XoBRSAaYbLdHgw;
        int i2 = i - 1;
        this.f43290XoBRSAaYbLdHgw = i2;
        this.f43292eUzyhK[i2] = null;
        int[] iArr = this.f43294OXoBRSAa;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f43286lCixm = 0;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String m39235VOXoBRSAa() throws IOException {
        String string;
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN == 10) {
            string = m39241YbLdHgwGPDjtfZsN();
        } else if (iM39247YbLdHgwGPDjtfZsN == 8) {
            string = m39232xb13f1487('\'');
        } else if (iM39247YbLdHgwGPDjtfZsN == 9) {
            string = m39232xb13f1487('\"');
        } else if (iM39247YbLdHgwGPDjtfZsN == 11) {
            string = null;
        } else if (iM39247YbLdHgwGPDjtfZsN == 15) {
            string = Long.toString(this.f43293ZsNJMlCixm);
        } else {
            if (iM39247YbLdHgwGPDjtfZsN != 16) {
                throw m39246zyhK("a string");
            }
            String str = new String(this.f43288VOXoBRSAa, this.f43289RSAaY, this.f43287EcrQTnpuWeU);
            this.f43289RSAaY += this.f43287EcrQTnpuWeU;
            string = str;
        }
        this.f43286lCixm = 0;
        int[] iArr = this.f43294OXoBRSAa;
        int i = this.f43290XoBRSAaYbLdHgw - 1;
        iArr[i] = iArr[i] + 1;
        return string;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final int m39236LdHgwGPDjtfZ(boolean z) throws IOException {
        int i = this.f43289RSAaY;
        int i2 = this.f43297LdHgwGPDjtfZsNJM;
        while (true) {
            if (i == i2) {
                this.f43289RSAaY = i;
                if (!m39239x6428a58a(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m39240OXoBRSAa()));
                    }
                    return -1;
                }
                i = this.f43289RSAaY;
                i2 = this.f43297LdHgwGPDjtfZsNJM;
            }
            char[] cArr = this.f43288VOXoBRSAa;
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f43298jtfZsNJMlC++;
                this.f43291zyhKqkFVO = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.f43289RSAaY = i3;
                    if (i3 == i2) {
                        this.f43289RSAaY = i;
                        boolean zM39239x6428a58a = m39239x6428a58a(2);
                        this.f43289RSAaY++;
                        if (!zM39239x6428a58a) {
                            return 47;
                        }
                    }
                    m39250tfZsNJMlCixm();
                    int i4 = this.f43289RSAaY;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.f43289RSAaY = i4 + 1;
                        while (true) {
                            if (this.f43289RSAaY + 2 > this.f43297LdHgwGPDjtfZsNJM && !m39239x6428a58a(2)) {
                                throw m39230("Unterminated comment");
                            }
                            int i5 = this.f43289RSAaY;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.f43289RSAaY + 2;
                                        i2 = this.f43297LdHgwGPDjtfZsNJM;
                                        break;
                                    }
                                    if (cArr[this.f43289RSAaY + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.f43298jtfZsNJMlC++;
                                this.f43291zyhKqkFVO = i5 + 1;
                            }
                            this.f43289RSAaY++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.f43289RSAaY = i4 + 1;
                        m39228vIEcrQTnpuWeU();
                        i = this.f43289RSAaY;
                        i2 = this.f43297LdHgwGPDjtfZsNJM;
                    }
                } else {
                    if (c != '#') {
                        this.f43289RSAaY = i3;
                        return c;
                    }
                    this.f43289RSAaY = i3;
                    m39250tfZsNJMlCixm();
                    m39228vIEcrQTnpuWeU();
                    i = this.f43289RSAaY;
                    i2 = this.f43297LdHgwGPDjtfZsNJM;
                }
            }
            i = i3;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m39237RSAaY() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN == 5) {
            this.f43286lCixm = 0;
            int[] iArr = this.f43294OXoBRSAa;
            int i = this.f43290XoBRSAaYbLdHgw - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iM39247YbLdHgwGPDjtfZsN != 6) {
            throw m39246zyhK("a boolean");
        }
        this.f43286lCixm = 0;
        int[] iArr2 = this.f43294OXoBRSAa;
        int i2 = this.f43290XoBRSAaYbLdHgw - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m39238ZsNJMlCixm() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN != 7) {
            throw m39246zyhK("null");
        }
        this.f43286lCixm = 0;
        int[] iArr = this.f43294OXoBRSAa;
        int i = this.f43290XoBRSAaYbLdHgw - 1;
        iArr[i] = iArr[i] + 1;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean m39239x6428a58a(int i) throws IOException {
        int i2;
        int i3 = this.f43291zyhKqkFVO;
        int i4 = this.f43289RSAaY;
        this.f43291zyhKqkFVO = i3 - i4;
        char[] cArr = this.f43288VOXoBRSAa;
        int i5 = this.f43297LdHgwGPDjtfZsNJM;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.f43297LdHgwGPDjtfZsNJM = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.f43297LdHgwGPDjtfZsNJM = 0;
        }
        this.f43289RSAaY = 0;
        do {
            Reader reader = this.f43299hKqkFVOX;
            int i7 = this.f43297LdHgwGPDjtfZsNJM;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.f43297LdHgwGPDjtfZsNJM + i8;
            this.f43297LdHgwGPDjtfZsNJM = i2;
            if (this.f43298jtfZsNJMlC == 0 && this.f43291zyhKqkFVO == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f43289RSAaY++;
                this.f43291zyhKqkFVO = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final String m39240OXoBRSAa() {
        int i = this.f43298jtfZsNJMlC + 1;
        int i2 = this.f43289RSAaY - this.f43291zyhKqkFVO;
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        for (int i3 = 0; i3 < this.f43290XoBRSAaYbLdHgw; i3++) {
            int i4 = this.f43295Cixm[i3];
            switch (i4) {
                case 1:
                case 2:
                    int i5 = this.f43294OXoBRSAa[i3];
                    sb.append('[');
                    sb.append(i5);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f43292eUzyhK[i3];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 21);
                    sb2.append("Unknown scope value: ");
                    sb2.append(i4);
                    throw new AssertionError(sb2.toString());
            }
        }
        int i6 = i2 + 1;
        String string = sb.toString();
        StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i6).length() + 6 + string.length());
        sb3.append(" at line ");
        sb3.append(i);
        sb3.append(" column ");
        sb3.append(i6);
        sb3.append(" path ");
        sb3.append(string);
        return sb3.toString();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final String m39241YbLdHgwGPDjtfZsN() throws zzicg {
        String string;
        int i = 0;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.f43289RSAaY + i2;
                if (i3 < this.f43297LdHgwGPDjtfZsNJM) {
                    char c = this.f43288VOXoBRSAa[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m39250tfZsNJMlCixm();
                    }
                    i = i2;
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.f43288VOXoBRSAa, this.f43289RSAaY, i2);
                    this.f43289RSAaY += i2;
                    if (!m39239x6428a58a(1)) {
                    }
                } else if (!m39239x6428a58a(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.f43288VOXoBRSAa, this.f43289RSAaY, i);
                } else {
                    sb.append(this.f43288VOXoBRSAa, this.f43289RSAaY, i);
                    string = sb.toString();
                }
                this.f43289RSAaY += i;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m39242ixm() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN != 3) {
            throw m39246zyhK("BEGIN_ARRAY");
        }
        m39249Cixm(1);
        this.f43294OXoBRSAa[this.f43290XoBRSAaYbLdHgw - 1] = 0;
        this.f43286lCixm = 0;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String m39243EcrQTnpuWeUz() throws IOException {
        String strM39232xb13f1487;
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN == 14) {
            strM39232xb13f1487 = m39241YbLdHgwGPDjtfZsN();
        } else if (iM39247YbLdHgwGPDjtfZsN == 12) {
            strM39232xb13f1487 = m39232xb13f1487('\'');
        } else {
            if (iM39247YbLdHgwGPDjtfZsN != 13) {
                throw m39246zyhK("a name");
            }
            strM39232xb13f1487 = m39232xb13f1487('\"');
        }
        this.f43286lCixm = 0;
        this.f43292eUzyhK[this.f43290XoBRSAaYbLdHgw - 1] = strM39232xb13f1487;
        return strM39232xb13f1487;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m39244YbLdHgw() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        switch (iM39247YbLdHgwGPDjtfZsN) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m39245zyhKqkFVOX(zzibl zziblVar) {
        Objects.requireNonNull(zziblVar);
        this.f43296EcrQTnpuWeUz = zziblVar;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final IllegalStateException m39246zyhK(String str) throws IOException {
        int iM39244YbLdHgw = m39244YbLdHgw();
        String strM39251zyhKqkFVOX = zzice.m39251zyhKqkFVOX(m39244YbLdHgw());
        String strM39240OXoBRSAa = m39240OXoBRSAa();
        int length = str.length() + 18 + strM39251zyhKqkFVOX.length() + strM39240OXoBRSAa.length();
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iM39244YbLdHgw == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(length + 5 + strConcat.length());
        sb.append("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(strM39251zyhKqkFVOX);
        sb.append(strM39240OXoBRSAa);
        sb.append("\nSee ");
        sb.append(strConcat);
        return new IllegalStateException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:112:0x018e  */
    /* JADX WARN: Code duplicated, block: B:115:0x019e  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bc A[PHI: r2 r6
  0x01bc: PHI (r2v41 int) = (r2v40 int), (r2v43 int) binds: [B:114:0x019c, B:123:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x01bc: PHI (r6v15 int) = (r6v14 int), (r6v16 int) binds: [B:114:0x019c, B:123:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:166:0x0232  */
    /* JADX WARN: Code duplicated, block: B:167:0x0234  */
    /* JADX WARN: Code duplicated, block: B:169:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x023c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0241  */
    /* JADX WARN: Code duplicated, block: B:175:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x025a A[DONT_INVERT, PHI: r8 r15
  0x025a: PHI (r8v20 int) = (r8v19 int), (r8v21 int) binds: [B:165:0x0230, B:171:0x023e] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r15v15 int) = (r15v6 int), (r15v16 int) binds: [B:165:0x0230, B:171:0x023e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x025c  */
    /* JADX WARN: Code duplicated, block: B:195:0x027c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0282  */
    /* JADX WARN: Code duplicated, block: B:200:0x0287  */
    /* JADX WARN: Code duplicated, block: B:205:0x0296 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:206:0x0297  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:210:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:217:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:226:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:228:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:244:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0310  */
    /* JADX WARN: Code duplicated, block: B:247:0x0314  */
    /* JADX WARN: Code duplicated, block: B:249:0x0326  */
    /* JADX WARN: Code duplicated, block: B:250:0x0329  */
    /* JADX WARN: Code duplicated, block: B:252:0x032e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0331  */
    /* JADX WARN: Code duplicated, block: B:256:0x0336  */
    /* JADX WARN: Code duplicated, block: B:258:0x033e  */
    /* JADX WARN: Code duplicated, block: B:267:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0247, code lost:
    
        if (r3 == 0) goto L179;
     */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m39247YbLdHgwGPDjtfZsN() throws IOException {
        int iM39236LdHgwGPDjtfZ;
        int iM39236LdHgwGPDjtfZ2;
        int i;
        int iM39236LdHgwGPDjtfZ3;
        int i2;
        String str;
        String str2;
        int i3;
        char c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        long j;
        char c2;
        long j2;
        char[] cArr;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f43295Cixm;
        int i13 = this.f43290XoBRSAaYbLdHgw - 1;
        int i14 = iArr[i13];
        int i15 = 3;
        int i16 = 1;
        if (i14 != 1) {
            if (i14 == 2) {
                int iM39236LdHgwGPDjtfZ4 = m39236LdHgwGPDjtfZ(true);
                if (iM39236LdHgwGPDjtfZ4 != 44) {
                    if (iM39236LdHgwGPDjtfZ4 == 59) {
                        m39250tfZsNJMlCixm();
                    } else {
                        if (iM39236LdHgwGPDjtfZ4 != 93) {
                            throw m39230("Unterminated array");
                        }
                        i15 = 4;
                    }
                }
            } else if (i14 == 3 || i14 == 5) {
                int i17 = 2;
                iArr[i13] = 4;
                if (i14 != 5 || (iM39236LdHgwGPDjtfZ2 = m39236LdHgwGPDjtfZ(true)) == 44) {
                    iM39236LdHgwGPDjtfZ = m39236LdHgwGPDjtfZ(true);
                    if (iM39236LdHgwGPDjtfZ != 34) {
                        i15 = 13;
                    } else {
                        if (iM39236LdHgwGPDjtfZ != 39) {
                            m39250tfZsNJMlCixm();
                            this.f43286lCixm = 12;
                            return 12;
                        }
                        if (iM39236LdHgwGPDjtfZ != 125) {
                            m39250tfZsNJMlCixm();
                            this.f43289RSAaY--;
                            if (m39233OXoBRS((char) iM39236LdHgwGPDjtfZ)) {
                                throw m39230("Expected name");
                            }
                            i15 = 14;
                        } else {
                            if (i14 == 5) {
                                throw m39230("Expected name");
                            }
                            i15 = i17;
                        }
                    }
                } else {
                    if (iM39236LdHgwGPDjtfZ2 == 59) {
                        m39250tfZsNJMlCixm();
                        iM39236LdHgwGPDjtfZ = m39236LdHgwGPDjtfZ(true);
                        if (iM39236LdHgwGPDjtfZ != 34) {
                            i15 = 13;
                        } else {
                            if (iM39236LdHgwGPDjtfZ != 39) {
                                m39250tfZsNJMlCixm();
                                this.f43286lCixm = 12;
                                return 12;
                            }
                            if (iM39236LdHgwGPDjtfZ != 125) {
                                m39250tfZsNJMlCixm();
                                this.f43289RSAaY--;
                                if (m39233OXoBRS((char) iM39236LdHgwGPDjtfZ)) {
                                    throw m39230("Expected name");
                                }
                                i15 = 14;
                            } else if (i14 == 5) {
                                throw m39230("Expected name");
                            }
                        }
                    } else if (iM39236LdHgwGPDjtfZ2 != 125) {
                        throw m39230("Unterminated object");
                    }
                    i15 = i17;
                }
            } else if (i14 == 4) {
                iArr[i13] = 5;
                int iM39236LdHgwGPDjtfZ5 = m39236LdHgwGPDjtfZ(true);
                if (iM39236LdHgwGPDjtfZ5 != 58) {
                    if (iM39236LdHgwGPDjtfZ5 != 61) {
                        throw m39230("Expected ':'");
                    }
                    m39250tfZsNJMlCixm();
                    if (this.f43289RSAaY < this.f43297LdHgwGPDjtfZsNJM || m39239x6428a58a(1)) {
                        char[] cArr2 = this.f43288VOXoBRSAa;
                        int i18 = this.f43289RSAaY;
                        if (cArr2[i18] == '>') {
                            this.f43289RSAaY = i18 + 1;
                        }
                    }
                }
            } else if (i14 == 6) {
                if (this.f43296EcrQTnpuWeUz == zzibl.LENIENT) {
                    m39236LdHgwGPDjtfZ(true);
                    int i19 = this.f43289RSAaY;
                    this.f43289RSAaY = i19 - 1;
                    if (i19 + 4 <= this.f43297LdHgwGPDjtfZsNJM || m39239x6428a58a(5)) {
                        int i20 = this.f43289RSAaY;
                        char[] cArr3 = this.f43288VOXoBRSAa;
                        if (cArr3[i20] == ')' && cArr3[i20 + 1] == ']' && cArr3[i20 + 2] == '}' && cArr3[i20 + 3] == '\'' && cArr3[i20 + 4] == '\n') {
                            this.f43289RSAaY = i20 + 5;
                        }
                    }
                }
                this.f43295Cixm[this.f43290XoBRSAaYbLdHgw - 1] = 7;
            } else {
                if (i14 == 7) {
                    i = 0;
                    if (m39236LdHgwGPDjtfZ(false) == -1) {
                        i15 = 17;
                    } else {
                        m39250tfZsNJMlCixm();
                        this.f43289RSAaY--;
                    }
                } else {
                    i = 0;
                    if (i14 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iM39236LdHgwGPDjtfZ3 = m39236LdHgwGPDjtfZ(true);
                if (iM39236LdHgwGPDjtfZ3 != 34) {
                    if (iM39236LdHgwGPDjtfZ3 != 39) {
                        m39250tfZsNJMlCixm();
                        this.f43286lCixm = 8;
                        return 8;
                    }
                    if (iM39236LdHgwGPDjtfZ3 != 44 || iM39236LdHgwGPDjtfZ3 == 59) {
                        i2 = 1;
                    } else if (iM39236LdHgwGPDjtfZ3 != 91) {
                        if (iM39236LdHgwGPDjtfZ3 == 93) {
                            i2 = 1;
                            if (i14 == 1) {
                                i15 = 4;
                            }
                        } else {
                            if (iM39236LdHgwGPDjtfZ3 != 123) {
                                int i21 = this.f43289RSAaY - 1;
                                this.f43289RSAaY = i21;
                                char[] cArr4 = this.f43288VOXoBRSAa;
                                char c3 = cArr4[i21];
                                if (c3 == 't' || c3 == 'T') {
                                    str = "TRUE";
                                    str2 = "true";
                                    i3 = 5;
                                } else {
                                    if (c3 != 'f' && c3 != 'F') {
                                        if (c3 != 'n' && c3 != 'N') {
                                            i3 = i;
                                            break;
                                        }
                                        str = "NULL";
                                        str2 = "null";
                                        i3 = 7;
                                        if (i3 == 0) {
                                            return i3;
                                        }
                                        i4 = this.f43289RSAaY;
                                        i5 = this.f43297LdHgwGPDjtfZsNJM;
                                        i6 = i;
                                        i7 = i6;
                                        i8 = i7;
                                        z = true;
                                        j = 0;
                                        while (true) {
                                            if (i4 + i6 != i5) {
                                                c2 = cArr4[i4 + i6];
                                                j2 = 0;
                                                if (c2 != '+') {
                                                    if (c2 != 'E' || c2 == 'e') {
                                                        cArr = cArr4;
                                                        if (i7 != 2 || i7 == 4) {
                                                            i7 = 5;
                                                            i6++;
                                                            cArr4 = cArr;
                                                            i16 = 1;
                                                        }
                                                    } else if (c2 == '-') {
                                                        cArr = cArr4;
                                                        i9 = 6;
                                                        if (i7 == 0) {
                                                            i7 = 1;
                                                            i8 = 1;
                                                        } else {
                                                            if (i7 != 5) {
                                                            }
                                                            i7 = i9;
                                                        }
                                                        i6++;
                                                        cArr4 = cArr;
                                                        i16 = 1;
                                                    } else if (c2 == '.') {
                                                        cArr = cArr4;
                                                        if (i7 == 2) {
                                                            i7 = 3;
                                                            i6++;
                                                            cArr4 = cArr;
                                                            i16 = 1;
                                                        }
                                                    } else if (c2 < '0' || c2 > '9') {
                                                        cArr = cArr4;
                                                        if (!m39233OXoBRS(c2)) {
                                                            i11 = 2;
                                                            if (i7 == 2) {
                                                                if (z) {
                                                                    if (j != Long.MIN_VALUE) {
                                                                        i12 = i8;
                                                                    } else if (i8 != 0) {
                                                                        i12 = 1;
                                                                    }
                                                                    if (j != j2) {
                                                                        if (i12 == 0) {
                                                                        }
                                                                        this.f43293ZsNJMlCixm = j;
                                                                        this.f43289RSAaY += i6;
                                                                        i10 = 15;
                                                                    }
                                                                    j = -j;
                                                                    this.f43293ZsNJMlCixm = j;
                                                                    this.f43289RSAaY += i6;
                                                                    i10 = 15;
                                                                }
                                                                i11 = 2;
                                                                i7 = 2;
                                                                if (i7 != i11) {
                                                                }
                                                                this.f43287EcrQTnpuWeU = i6;
                                                                i10 = 16;
                                                            } else if (i7 != i11 || i7 == 4 || i7 == 7) {
                                                                this.f43287EcrQTnpuWeU = i6;
                                                                i10 = 16;
                                                            }
                                                            this.f43286lCixm = i10;
                                                        }
                                                    } else {
                                                        if (i7 == i16 || i7 == 0) {
                                                            cArr = cArr4;
                                                            j = -(c2 - '0');
                                                            i7 = 2;
                                                        } else if (i7 != 2) {
                                                            cArr = cArr4;
                                                            if (i7 == 3) {
                                                                i7 = 4;
                                                            } else if (i7 == 5 || i7 == 6) {
                                                                i7 = 7;
                                                            }
                                                        } else if (j == 0) {
                                                            cArr = cArr4;
                                                        } else {
                                                            cArr = cArr4;
                                                            long j3 = (10 * j) - ((long) (c2 - '0'));
                                                            z &= j > Buffer.OVERFLOW_ZONE || (j == Buffer.OVERFLOW_ZONE && j3 < j);
                                                            j = j3;
                                                        }
                                                        i6++;
                                                        cArr4 = cArr;
                                                        i16 = 1;
                                                    }
                                                    if (i10 != 0) {
                                                        return i10;
                                                    }
                                                    if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                        throw m39230("Expected value");
                                                    }
                                                    m39250tfZsNJMlCixm();
                                                    this.f43286lCixm = 10;
                                                    return 10;
                                                }
                                                cArr = cArr4;
                                                i9 = 6;
                                                if (i7 != 5) {
                                                }
                                                i7 = i9;
                                                i6++;
                                                cArr4 = cArr;
                                                i16 = 1;
                                            } else {
                                                if (i6 != 1024) {
                                                    if (m39239x6428a58a(i6 + 1)) {
                                                        int i22 = this.f43289RSAaY;
                                                        i5 = this.f43297LdHgwGPDjtfZsNJM;
                                                        i4 = i22;
                                                        c2 = cArr4[i4 + i6];
                                                        j2 = 0;
                                                        if (c2 != '+') {
                                                            if (c2 != 'E') {
                                                                cArr = cArr4;
                                                                if (i7 != 2) {
                                                                }
                                                                i7 = 5;
                                                                i6++;
                                                                cArr4 = cArr;
                                                                i16 = 1;
                                                            } else {
                                                                cArr = cArr4;
                                                                if (i7 != 2) {
                                                                }
                                                                i7 = 5;
                                                                i6++;
                                                                cArr4 = cArr;
                                                                i16 = 1;
                                                            }
                                                            if (i10 != 0) {
                                                                return i10;
                                                            }
                                                            if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                                throw m39230("Expected value");
                                                            }
                                                            m39250tfZsNJMlCixm();
                                                            this.f43286lCixm = 10;
                                                            return 10;
                                                        }
                                                        cArr = cArr4;
                                                        i9 = 6;
                                                        if (i7 != 5) {
                                                        }
                                                        i7 = i9;
                                                        i6++;
                                                        cArr4 = cArr;
                                                        i16 = 1;
                                                    } else {
                                                        cArr = cArr4;
                                                        j2 = 0;
                                                    }
                                                    i11 = 2;
                                                    if (i7 == 2) {
                                                        if (i7 != i11) {
                                                        }
                                                        this.f43287EcrQTnpuWeU = i6;
                                                        i10 = 16;
                                                    } else {
                                                        if (z) {
                                                            if (j != Long.MIN_VALUE) {
                                                                i12 = i8;
                                                            } else if (i8 != 0) {
                                                                i12 = 1;
                                                            }
                                                            if (j != j2) {
                                                                if (i12 == 0) {
                                                                }
                                                                this.f43293ZsNJMlCixm = j;
                                                                this.f43289RSAaY += i6;
                                                                i10 = 15;
                                                            }
                                                            j = -j;
                                                            this.f43293ZsNJMlCixm = j;
                                                            this.f43289RSAaY += i6;
                                                            i10 = 15;
                                                        }
                                                        i11 = 2;
                                                        i7 = 2;
                                                        if (i7 != i11) {
                                                        }
                                                        this.f43287EcrQTnpuWeU = i6;
                                                        i10 = 16;
                                                    }
                                                    this.f43286lCixm = i10;
                                                    if (i10 != 0) {
                                                        return i10;
                                                    }
                                                    if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                        throw m39230("Expected value");
                                                    }
                                                    m39250tfZsNJMlCixm();
                                                    this.f43286lCixm = 10;
                                                    return 10;
                                                }
                                                cArr = cArr4;
                                            }
                                            i10 = 0;
                                            if (i10 != 0) {
                                                return i10;
                                            }
                                            if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                throw m39230("Expected value");
                                            }
                                            m39250tfZsNJMlCixm();
                                            this.f43286lCixm = 10;
                                            return 10;
                                        }
                                    }
                                    str = "FALSE";
                                    str2 = "false";
                                    i3 = 6;
                                }
                                zzibl zziblVar = this.f43296EcrQTnpuWeUz;
                                zzibl zziblVar2 = zzibl.STRICT;
                                int i23 = i;
                                while (true) {
                                    int length = str2.length();
                                    if (i23 >= length) {
                                        if ((this.f43289RSAaY + length >= this.f43297LdHgwGPDjtfZsNJM && !m39239x6428a58a(length + 1)) || !m39233OXoBRS(cArr4[this.f43289RSAaY + length])) {
                                            this.f43289RSAaY += length;
                                            this.f43286lCixm = i3;
                                            break;
                                        }
                                        break;
                                    }
                                    if ((this.f43289RSAaY + i23 < this.f43297LdHgwGPDjtfZsNJM || m39239x6428a58a(i23 + 1)) && ((c = cArr4[this.f43289RSAaY + i23]) == str2.charAt(i23) || (zziblVar != zziblVar2 && c == str.charAt(i23)))) {
                                        i23++;
                                    }
                                    i3 = i;
                                    break;
                                }
                                if (i3 == 0) {
                                    return i3;
                                }
                                i4 = this.f43289RSAaY;
                                i5 = this.f43297LdHgwGPDjtfZsNJM;
                                i6 = i;
                                i7 = i6;
                                i8 = i7;
                                z = true;
                                j = 0;
                                while (true) {
                                    if (i4 + i6 != i5) {
                                        c2 = cArr4[i4 + i6];
                                        j2 = 0;
                                        if (c2 != '+') {
                                            if (c2 != 'E') {
                                                cArr = cArr4;
                                                if (i7 != 2) {
                                                }
                                                i7 = 5;
                                                i6++;
                                                cArr4 = cArr;
                                                i16 = 1;
                                            } else {
                                                cArr = cArr4;
                                                if (i7 != 2) {
                                                }
                                                i7 = 5;
                                                i6++;
                                                cArr4 = cArr;
                                                i16 = 1;
                                            }
                                            if (i10 != 0) {
                                                return i10;
                                            }
                                            if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                throw m39230("Expected value");
                                            }
                                            m39250tfZsNJMlCixm();
                                            this.f43286lCixm = 10;
                                            return 10;
                                        }
                                        cArr = cArr4;
                                        i9 = 6;
                                        if (i7 != 5) {
                                        }
                                        i7 = i9;
                                        i6++;
                                        cArr4 = cArr;
                                        i16 = 1;
                                    } else {
                                        if (i6 != 1024) {
                                            if (m39239x6428a58a(i6 + 1)) {
                                                cArr = cArr4;
                                                j2 = 0;
                                            } else {
                                                int i24 = this.f43289RSAaY;
                                                i5 = this.f43297LdHgwGPDjtfZsNJM;
                                                i4 = i24;
                                                c2 = cArr4[i4 + i6];
                                                j2 = 0;
                                                if (c2 != '+') {
                                                    if (c2 != 'E') {
                                                        cArr = cArr4;
                                                        if (i7 != 2) {
                                                        }
                                                        i7 = 5;
                                                        i6++;
                                                        cArr4 = cArr;
                                                        i16 = 1;
                                                    } else {
                                                        cArr = cArr4;
                                                        if (i7 != 2) {
                                                        }
                                                        i7 = 5;
                                                        i6++;
                                                        cArr4 = cArr;
                                                        i16 = 1;
                                                    }
                                                    if (i10 != 0) {
                                                        return i10;
                                                    }
                                                    if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                        throw m39230("Expected value");
                                                    }
                                                    m39250tfZsNJMlCixm();
                                                    this.f43286lCixm = 10;
                                                    return 10;
                                                }
                                                cArr = cArr4;
                                                i9 = 6;
                                                if (i7 != 5) {
                                                }
                                                i7 = i9;
                                                i6++;
                                                cArr4 = cArr;
                                                i16 = 1;
                                            }
                                            i11 = 2;
                                            if (i7 == 2) {
                                                if (i7 != i11) {
                                                }
                                                this.f43287EcrQTnpuWeU = i6;
                                                i10 = 16;
                                            } else {
                                                if (z) {
                                                    if (j != Long.MIN_VALUE) {
                                                        i12 = i8;
                                                    } else if (i8 != 0) {
                                                        i12 = 1;
                                                    }
                                                    if (j != j2) {
                                                        if (i12 == 0) {
                                                        }
                                                        this.f43293ZsNJMlCixm = j;
                                                        this.f43289RSAaY += i6;
                                                        i10 = 15;
                                                    }
                                                    j = -j;
                                                    this.f43293ZsNJMlCixm = j;
                                                    this.f43289RSAaY += i6;
                                                    i10 = 15;
                                                }
                                                i11 = 2;
                                                i7 = 2;
                                                if (i7 != i11) {
                                                }
                                                this.f43287EcrQTnpuWeU = i6;
                                                i10 = 16;
                                            }
                                            this.f43286lCixm = i10;
                                            if (i10 != 0) {
                                                return i10;
                                            }
                                            if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                                throw m39230("Expected value");
                                            }
                                            m39250tfZsNJMlCixm();
                                            this.f43286lCixm = 10;
                                            return 10;
                                        }
                                        cArr = cArr4;
                                    }
                                    i10 = 0;
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (m39233OXoBRS(cArr[this.f43289RSAaY])) {
                                        throw m39230("Expected value");
                                    }
                                    m39250tfZsNJMlCixm();
                                    this.f43286lCixm = 10;
                                    return 10;
                                }
                            }
                            i15 = 1;
                        }
                    }
                    if (i14 == i2 && i14 != 2) {
                        throw m39230("Unexpected value");
                    }
                    m39250tfZsNJMlCixm();
                    this.f43289RSAaY--;
                    this.f43286lCixm = 7;
                    return 7;
                }
                i15 = 9;
            }
            this.f43286lCixm = i15;
            return i15;
        }
        iArr[i13] = 2;
        i = 0;
        iM39236LdHgwGPDjtfZ3 = m39236LdHgwGPDjtfZ(true);
        if (iM39236LdHgwGPDjtfZ3 != 34) {
            if (iM39236LdHgwGPDjtfZ3 != 39) {
                m39250tfZsNJMlCixm();
                this.f43286lCixm = 8;
                return 8;
            }
            if (iM39236LdHgwGPDjtfZ3 != 44) {
                i2 = 1;
            } else {
                i2 = 1;
            }
            if (i14 == i2) {
            }
            m39250tfZsNJMlCixm();
            this.f43289RSAaY--;
            this.f43286lCixm = 7;
            return 7;
        }
        i15 = 9;
        this.f43286lCixm = i15;
        return i15;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m39248oBRSAaY() throws IOException {
        int iM39247YbLdHgwGPDjtfZsN = this.f43286lCixm;
        if (iM39247YbLdHgwGPDjtfZsN == 0) {
            iM39247YbLdHgwGPDjtfZsN = m39247YbLdHgwGPDjtfZsN();
        }
        if (iM39247YbLdHgwGPDjtfZsN != 1) {
            throw m39246zyhK("BEGIN_OBJECT");
        }
        m39249Cixm(3);
        this.f43286lCixm = 0;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m39249Cixm(int i) throws zzicg {
        int i2 = this.f43290XoBRSAaYbLdHgw;
        if (i2 - 1 >= 1280) {
            String strM39240OXoBRSAa = m39240OXoBRSAa();
            StringBuilder sb = new StringBuilder(strM39240OXoBRSAa.length() + 26);
            sb.append("Nesting limit 1280 reached");
            sb.append(strM39240OXoBRSAa);
            throw new zzicg(sb.toString());
        }
        int[] iArr = this.f43295Cixm;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.f43295Cixm = Arrays.copyOf(iArr, i3);
            this.f43294OXoBRSAa = Arrays.copyOf(this.f43294OXoBRSAa, i3);
            this.f43292eUzyhK = (String[]) Arrays.copyOf(this.f43292eUzyhK, i3);
        }
        int[] iArr2 = this.f43295Cixm;
        int i4 = this.f43290XoBRSAaYbLdHgw;
        this.f43290XoBRSAaYbLdHgw = i4 + 1;
        iArr2[i4] = i;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m39250tfZsNJMlCixm() throws zzicg {
        if (this.f43296EcrQTnpuWeUz != zzibl.LENIENT) {
            throw m39230("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }
}
