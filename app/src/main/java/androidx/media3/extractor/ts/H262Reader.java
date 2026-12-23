package androidx.media3.extractor.ts;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final double[] f13125zyhKqkFVOX = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TrackOutput f13126EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f13127DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableByteArray f13128RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13129fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f13130EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13131lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f13132RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f13133qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final UserDataReader f13134ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f13135puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f13136zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f13137YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f13138zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean[] f13139jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final CsdBuffer f13140qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13141oBRSAaY;

    public static final class CsdBuffer {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final byte[] f13142oBRSAaY = {0, 0, 1};

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13143EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public byte[] f13144RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13145ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f13146zyhKqkFVOX;

        public CsdBuffer(int i) {
            this.f13144RSAaYb = new byte[i];
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m13177EcrQTnpuWeUzy(int i, int i2) {
            if (this.f13146zyhKqkFVOX) {
                int i3 = this.f13143EcrQTnpuWeUzy - i2;
                this.f13143EcrQTnpuWeUzy = i3;
                if (this.f13145ixm != 0 || i != 181) {
                    this.f13146zyhKqkFVOX = false;
                    return true;
                }
                this.f13145ixm = i3;
            } else if (i == 179) {
                this.f13146zyhKqkFVOX = true;
            }
            byte[] bArr = f13142oBRSAaY;
            m13179zyhKqkFVOX(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13178ixm() {
            this.f13146zyhKqkFVOX = false;
            this.f13143EcrQTnpuWeUzy = 0;
            this.f13145ixm = 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13179zyhKqkFVOX(byte[] bArr, int i, int i2) {
            if (this.f13146zyhKqkFVOX) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f13144RSAaYb;
                int length = bArr2.length;
                int i4 = this.f13143EcrQTnpuWeUzy;
                if (length < i4 + i3) {
                    this.f13144RSAaYb = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f13144RSAaYb, this.f13143EcrQTnpuWeUzy, i3);
                this.f13143EcrQTnpuWeUzy += i3;
            }
        }
    }

    public H262Reader() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Pair m13176jtfZsNJMlC(CsdBuffer csdBuffer, String str) {
        float f;
        int i;
        float f2;
        int i2;
        long j;
        double[] dArr;
        double d;
        int i3;
        int i4;
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f13144RSAaYb, csdBuffer.f13143EcrQTnpuWeUzy);
        int i5 = bArrCopyOf[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b = bArrCopyOf[5];
        int i6 = (i5 << 4) | ((b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4);
        int i7 = ((b & 15) << 8) | (bArrCopyOf[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int i8 = (bArrCopyOf[7] & 240) >> 4;
        if (i8 == 2) {
            f = i7 * 4;
            i = i6 * 3;
        } else {
            if (i8 != 3) {
                if (i8 != 4) {
                    f2 = 1.0f;
                } else {
                    f = i7 * 121;
                    i = i6 * 100;
                }
                Format formatM7454eUzyhK = new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("video/mpeg2").m7475oBRSAaYbLdHgwGPD(i6).m7474tfZsNJMlCixm(i7).m7444EcrQTnpuW(f2).m7445(Collections.singletonList(bArrCopyOf)).m7454eUzyhK();
                i2 = (bArrCopyOf[7] & 15) - 1;
                if (i2 >= 0) {
                    dArr = f13125zyhKqkFVOX;
                    if (i2 < dArr.length) {
                        d = dArr[i2];
                        byte b2 = bArrCopyOf[csdBuffer.f13145ixm + 9];
                        i3 = (b2 & 96) >> 5;
                        i4 = b2 & 31;
                        if (i3 != i4) {
                            d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                        }
                        j = (long) (1000000.0d / d);
                    } else {
                        j = 0;
                    }
                } else {
                    j = 0;
                }
                return Pair.create(formatM7454eUzyhK, Long.valueOf(j));
            }
            f = i7 * 16;
            i = i6 * 9;
        }
        f2 = f / i;
        Format formatM7454eUzyhK2 = new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("video/mpeg2").m7475oBRSAaYbLdHgwGPD(i6).m7474tfZsNJMlCixm(i7).m7444EcrQTnpuW(f2).m7445(Collections.singletonList(bArrCopyOf)).m7454eUzyhK();
        i2 = (bArrCopyOf[7] & 15) - 1;
        if (i2 >= 0) {
            dArr = f13125zyhKqkFVOX;
            if (i2 < dArr.length) {
                d = dArr[i2];
                byte b3 = bArrCopyOf[csdBuffer.f13145ixm + 9];
                i3 = (b3 & 96) >> 5;
                i4 = b3 & 31;
                if (i3 != i4) {
                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                }
                j = (long) (1000000.0d / d);
            } else {
                j = 0;
            }
        } else {
            j = 0;
        }
        return Pair.create(formatM7454eUzyhK2, Long.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        boolean z;
        int i;
        Assertions.m8060lCixm(this.f13126EcrQTnpuWeUzy);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        this.f13135puWeUzyhK += (long) parsableByteArray.m8258zyhKqkFVOX();
        this.f13126EcrQTnpuWeUzy.mo11070RSAaYb(parsableByteArray, parsableByteArray.m8258zyhKqkFVOX());
        while (true) {
            int iM8452ixm = NalUnitUtil.m8452ixm(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY, this.f13139jtfZsNJMlC);
            if (iM8452ixm == iM8266qkFVOXoBRSAaY) {
                break;
            }
            int i2 = iM8452ixm + 3;
            int i3 = parsableByteArray.m8269oBRSAaY()[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i4 = iM8452ixm - iM8264jtfZsNJMlC;
            if (!this.f13129fZsNJMl) {
                if (i4 > 0) {
                    this.f13140qkFVOXoBRSAaY.m13179zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
                }
                if (this.f13140qkFVOXoBRSAaY.m13177EcrQTnpuWeUzy(i3, i4 < 0 ? -i4 : 0)) {
                    Pair pairM13176jtfZsNJMlC = m13176jtfZsNJMlC(this.f13140qkFVOXoBRSAaY, (String) Assertions.m8066oBRSAaY(this.f13136zyhKqkFVOX));
                    this.f13126EcrQTnpuWeUzy.mo11108oBRSAaY((Format) pairM13176jtfZsNJMlC.first);
                    this.f13137YbLdHgwGPDjtfZsN = ((Long) pairM13176jtfZsNJMlC.second).longValue();
                    this.f13129fZsNJMl = true;
                }
            }
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f13141oBRSAaY;
            if (nalUnitTargetBuffer != null) {
                if (i4 > 0) {
                    nalUnitTargetBuffer.m13258zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f13141oBRSAaY.m13255EcrQTnpuWeUzy(i)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f13141oBRSAaY;
                    ((ParsableByteArray) Util.m8338lCixm(this.f13128RSAaYb)).m8248YbLdHgwGPDjtfZsN(this.f13141oBRSAaY.f13320RSAaYb, NalUnitUtil.m8459OXoBRSAaYbL(nalUnitTargetBuffer2.f13320RSAaYb, nalUnitTargetBuffer2.f13323oBRSAaY));
                    ((UserDataReader) Util.m8338lCixm(this.f13134ixm)).m13338zyhKqkFVOX(this.f13138zyhKq, this.f13128RSAaYb);
                }
                if (i3 == 178 && parsableByteArray.m8269oBRSAaY()[iM8452ixm + 2] == 1) {
                    this.f13141oBRSAaY.m13259oBRSAaY(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = iM8266qkFVOXoBRSAaY - iM8452ixm;
                if (this.f13130EcrQTnpuWeU && this.f13129fZsNJMl) {
                    long j = this.f13138zyhKq;
                    if (j != -9223372036854775807L) {
                        this.f13126EcrQTnpuWeUzy.mo9274jtfZsNJMlC(j, this.f13132RSAaYbLdHgwGP ? 1 : 0, ((int) (this.f13135puWeUzyhK - this.f13133qkFVOXoB)) - i5, i5, null);
                    }
                }
                if (!this.f13131lCixm || this.f13130EcrQTnpuWeU) {
                    this.f13133qkFVOXoB = this.f13135puWeUzyhK - ((long) i5);
                    long j2 = this.f13127DjtfZs;
                    if (j2 == -9223372036854775807L) {
                        long j3 = this.f13138zyhKq;
                        j2 = j3 != -9223372036854775807L ? j3 + this.f13137YbLdHgwGPDjtfZsN : -9223372036854775807L;
                    }
                    this.f13138zyhKq = j2;
                    this.f13132RSAaYbLdHgwGP = false;
                    this.f13127DjtfZs = -9223372036854775807L;
                    z = true;
                    this.f13131lCixm = true;
                } else {
                    z = true;
                }
                this.f13130EcrQTnpuWeU = i3 == 0 ? z : false;
            } else {
                if (i3 == 184) {
                    this.f13132RSAaYbLdHgwGP = true;
                }
                iM8266qkFVOXoBRSAaY = iM8266qkFVOXoBRSAaY;
            }
            iM8266qkFVOXoBRSAaY = iM8266qkFVOXoBRSAaY;
            iM8264jtfZsNJMlC = i2;
        }
        if (!this.f13129fZsNJMl) {
            this.f13140qkFVOXoBRSAaY.m13179zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        }
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f13141oBRSAaY;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m13258zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13136zyhKqkFVOX = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13126EcrQTnpuWeUzy = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 2);
        UserDataReader userDataReader = this.f13134ixm;
        if (userDataReader != null) {
            userDataReader.m13337EcrQTnpuWeUzy(extractorOutput, trackIdGenerator);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        Assertions.m8060lCixm(this.f13126EcrQTnpuWeUzy);
        if (z) {
            boolean z2 = this.f13132RSAaYbLdHgwGP;
            this.f13126EcrQTnpuWeUzy.mo9274jtfZsNJMlC(this.f13138zyhKq, z2 ? 1 : 0, (int) (this.f13135puWeUzyhK - this.f13133qkFVOXoB), 0, null);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        NalUnitUtil.m8454zyhKqkFVOX(this.f13139jtfZsNJMlC);
        this.f13140qkFVOXoBRSAaY.m13178ixm();
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f13141oBRSAaY;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m13256RSAaYb();
        }
        this.f13135puWeUzyhK = 0L;
        this.f13131lCixm = false;
        this.f13127DjtfZs = -9223372036854775807L;
        this.f13138zyhKq = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13127DjtfZs = j;
    }

    public H262Reader(UserDataReader userDataReader) {
        this.f13134ixm = userDataReader;
        this.f13139jtfZsNJMlC = new boolean[4];
        this.f13140qkFVOXoBRSAaY = new CsdBuffer(128);
        if (userDataReader != null) {
            this.f13141oBRSAaY = new NalUnitTargetBuffer(178, 128);
            this.f13128RSAaYb = new ParsableByteArray();
        } else {
            this.f13141oBRSAaY = null;
            this.f13128RSAaYb = null;
        }
        this.f13127DjtfZs = -9223372036854775807L;
        this.f13138zyhKq = -9223372036854775807L;
    }
}
