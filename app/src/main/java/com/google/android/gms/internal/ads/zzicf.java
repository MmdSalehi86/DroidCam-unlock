package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzicf implements Closeable, Flushable {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final String[] f43301XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzibl f43303lCixm;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzibe f43305RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean f43306zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public String f43307ZsNJMlCixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String f43309LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f43310jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Writer f43311hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final Pattern f43300EcrQTnpuWeU = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String[] f43302Cixm = new String[128];

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int[] f43308EcrQTnpuWeUz = new int[32];

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f43304VOXoBRSAa = 0;

    static {
        for (int i = 0; i <= 31; i++) {
            f43302Cixm[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f43302Cixm;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f43301XoBRSAaYbLdHgw = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public zzicf(Writer writer) {
        boolean z = false;
        m39266YbLdHgw(6);
        this.f43303lCixm = zzibl.LEGACY_STRICT;
        Objects.requireNonNull(writer, "out == null");
        this.f43311hKqkFVOX = writer;
        zzibe zzibeVar = zzibe.f43239RSAaYb;
        Objects.requireNonNull(zzibeVar);
        this.f43305RSAaY = zzibeVar;
        this.f43310jtfZsNJMlC = ",";
        if (zzibeVar.m39192ixm()) {
            this.f43309LdHgwGPDjtfZsNJM = ": ";
            if (zzibeVar.m39193zyhKqkFVOX().isEmpty()) {
                this.f43310jtfZsNJMlC = ", ";
            }
        } else {
            this.f43309LdHgwGPDjtfZsNJM = ":";
        }
        if (zzibeVar.m39193zyhKqkFVOX().isEmpty() && zzibeVar.m39191EcrQTnpuWeUzy().isEmpty()) {
            z = true;
        }
        this.f43306zyhKqkFVO = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f43311hKqkFVOX.close();
        int i = this.f43304VOXoBRSAa;
        if (i > 1 || (i == 1 && this.f43308EcrQTnpuWeUz[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f43304VOXoBRSAa = 0;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f43304VOXoBRSAa == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f43311hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzicf m39252RSAaYb() throws IOException {
        m39262OXoBRSAa(1, 2, ']');
        return this;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzicf m39253fZsNJMl(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f43307ZsNJMlCixm != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iM39255OXoBRS = m39255OXoBRS();
        if (iM39255OXoBRS != 3 && iM39255OXoBRS != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f43307ZsNJMlCixm = str;
        return this;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m39254xb13f1487(int i) {
        this.f43308EcrQTnpuWeUz[this.f43304VOXoBRSAa - 1] = i;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final int m39255OXoBRS() {
        int i = this.f43304VOXoBRSAa;
        if (i != 0) {
            return this.f43308EcrQTnpuWeUz[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzicf m39256lCixm() throws IOException {
        m39262OXoBRSAa(3, 5, '}');
        return this;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzicf m39257VOXoBRSAa(Number number) throws IOException {
        if (number == null) {
            m39259RSAaY();
            return this;
        }
        m39263YbLdHgwGPDjtfZsN();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.f43303lCixm != zzibl.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                }
            } else if (cls != Float.class && cls != Double.class && !f43300EcrQTnpuWeU.matcher(string).matches()) {
                String strValueOf = String.valueOf(cls);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47 + string.length());
                sb.append("String created by ");
                sb.append(strValueOf);
                sb.append(" is not a valid JSON number: ");
                sb.append(string);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        m39258LdHgwGPDjtfZ();
        this.f43311hKqkFVOX.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m39258LdHgwGPDjtfZ() throws IOException {
        int iM39255OXoBRS = m39255OXoBRS();
        if (iM39255OXoBRS == 1) {
            m39254xb13f1487(2);
            m39261x6428a58a();
            return;
        }
        if (iM39255OXoBRS == 2) {
            this.f43311hKqkFVOX.append((CharSequence) this.f43310jtfZsNJMlC);
            m39261x6428a58a();
        } else {
            if (iM39255OXoBRS == 4) {
                this.f43311hKqkFVOX.append((CharSequence) this.f43309LdHgwGPDjtfZsNJM);
                m39254xb13f1487(5);
                return;
            }
            if (iM39255OXoBRS != 6) {
                if (iM39255OXoBRS != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f43303lCixm != zzibl.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m39254xb13f1487(7);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzicf m39259RSAaY() throws IOException {
        if (this.f43307ZsNJMlCixm != null) {
            m39263YbLdHgwGPDjtfZsN();
        }
        m39258LdHgwGPDjtfZ();
        this.f43311hKqkFVOX.write("null");
        return this;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzicf m39260ZsNJMlCixm(int i, char c) throws IOException {
        m39258LdHgwGPDjtfZ();
        m39266YbLdHgw(i);
        this.f43311hKqkFVOX.write(c);
        return this;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m39261x6428a58a() throws IOException {
        if (this.f43306zyhKqkFVO) {
            return;
        }
        Writer writer = this.f43311hKqkFVOX;
        zzibe zzibeVar = this.f43305RSAaY;
        writer.write(zzibeVar.m39193zyhKqkFVOX());
        int i = this.f43304VOXoBRSAa;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(zzibeVar.m39191EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzicf m39262OXoBRSAa(int i, int i2, char c) throws IOException {
        int iM39255OXoBRS = m39255OXoBRS();
        if (iM39255OXoBRS != i2 && iM39255OXoBRS != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.f43307ZsNJMlCixm;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.f43304VOXoBRSAa--;
        if (iM39255OXoBRS == i2) {
            m39261x6428a58a();
        }
        this.f43311hKqkFVOX.write(c);
        return this;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m39263YbLdHgwGPDjtfZsN() throws IOException {
        if (this.f43307ZsNJMlCixm != null) {
            int iM39255OXoBRS = m39255OXoBRS();
            if (iM39255OXoBRS == 5) {
                this.f43311hKqkFVOX.write(this.f43310jtfZsNJMlC);
            } else if (iM39255OXoBRS != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m39261x6428a58a();
            m39254xb13f1487(4);
            m39270Cixm(this.f43307ZsNJMlCixm);
            this.f43307ZsNJMlCixm = null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzicf m39264ixm() throws IOException {
        m39263YbLdHgwGPDjtfZsN();
        m39260ZsNJMlCixm(1, '[');
        return this;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzicf m39265EcrQTnpuWeUz(boolean z) throws IOException {
        m39263YbLdHgwGPDjtfZsN();
        m39258LdHgwGPDjtfZ();
        this.f43311hKqkFVOX.write(true != z ? "false" : "true");
        return this;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m39266YbLdHgw(int i) {
        int i2 = this.f43304VOXoBRSAa;
        int[] iArr = this.f43308EcrQTnpuWeUz;
        if (i2 == iArr.length) {
            this.f43308EcrQTnpuWeUz = Arrays.copyOf(iArr, i2 + i2);
        }
        int[] iArr2 = this.f43308EcrQTnpuWeUz;
        int i3 = this.f43304VOXoBRSAa;
        this.f43304VOXoBRSAa = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m39267zyhKqkFVOX(zzibl zziblVar) {
        Objects.requireNonNull(zziblVar);
        this.f43303lCixm = zziblVar;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzicf m39268YbLdHgwGPDjtfZsN(String str) throws IOException {
        if (str == null) {
            m39259RSAaY();
            return this;
        }
        m39263YbLdHgwGPDjtfZsN();
        m39258LdHgwGPDjtfZ();
        m39270Cixm(str);
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzicf m39269oBRSAaY() throws IOException {
        m39263YbLdHgwGPDjtfZsN();
        m39260ZsNJMlCixm(3, '{');
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m39270Cixm(String str) throws IOException {
        String str2;
        Writer writer = this.f43311hKqkFVOX;
        String[] strArr = f43302Cixm;
        writer.write(34);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i) {
                        writer.write(str, i2, i - i2);
                    }
                    writer.write(str2);
                    i2 = i3;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                    writer.write(str, i2, i - i2);
                }
                writer.write(str2);
                i2 = i3;
            }
            i = i3;
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }
}
