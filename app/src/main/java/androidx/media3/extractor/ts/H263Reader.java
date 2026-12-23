package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class H263Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final float[] f13147DjtfZs = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f13148EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CsdBuffer f13149RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13150fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public TrackOutput f13151lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean[] f13152ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String f13153puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final UserDataReader f13154zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f13155YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SampleReader f13156jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13157qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13158oBRSAaY;

    public static final class CsdBuffer {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final byte[] f13159jtfZsNJMlC = {0, 0, 1};

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13160EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13161RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13162ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f13163zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public byte[] f13164oBRSAaY;

        public CsdBuffer(int i) {
            this.f13164oBRSAaY = new byte[i];
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m13181EcrQTnpuWeUzy(int i, int i2) {
            int i3 = this.f13160EcrQTnpuWeUzy;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i == 179 || i == 181) {
                                this.f13162ixm -= i2;
                                this.f13163zyhKqkFVOX = false;
                                return true;
                            }
                        } else if ((i & 240) != 32) {
                            Log.m8166puWeUzyhK("H263Reader", "Unexpected start code value");
                            m13182ixm();
                        } else {
                            this.f13161RSAaYb = this.f13162ixm;
                            this.f13160EcrQTnpuWeUzy = 4;
                        }
                    } else if (i > 31) {
                        Log.m8166puWeUzyhK("H263Reader", "Unexpected start code value");
                        m13182ixm();
                    } else {
                        this.f13160EcrQTnpuWeUzy = 3;
                    }
                } else if (i != 181) {
                    Log.m8166puWeUzyhK("H263Reader", "Unexpected start code value");
                    m13182ixm();
                } else {
                    this.f13160EcrQTnpuWeUzy = 2;
                }
            } else if (i == 176) {
                this.f13160EcrQTnpuWeUzy = 1;
                this.f13163zyhKqkFVOX = true;
            }
            byte[] bArr = f13159jtfZsNJMlC;
            m13183zyhKqkFVOX(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13182ixm() {
            this.f13163zyhKqkFVOX = false;
            this.f13162ixm = 0;
            this.f13160EcrQTnpuWeUzy = 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13183zyhKqkFVOX(byte[] bArr, int i, int i2) {
            if (this.f13163zyhKqkFVOX) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f13164oBRSAaY;
                int length = bArr2.length;
                int i4 = this.f13162ixm;
                if (length < i4 + i3) {
                    this.f13164oBRSAaY = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f13164oBRSAaY, this.f13162ixm, i3);
                this.f13162ixm += i3;
            }
        }
    }

    public static final class SampleReader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f13165EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f13166RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f13167ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public long f13168puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackOutput f13169zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f13170jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public long f13171qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f13172oBRSAaY;

        public SampleReader(TrackOutput trackOutput) {
            this.f13169zyhKqkFVOX = trackOutput;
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
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m13184EcrQTnpuWeUzy(long j, int i, boolean z) {
            Assertions.m8065qkFVOXoBRSAaY(this.f13168puWeUzyhK != -9223372036854775807L);
            if (this.f13172oBRSAaY == 182 && z && this.f13165EcrQTnpuWeUzy) {
                this.f13169zyhKqkFVOX.mo9274jtfZsNJMlC(this.f13168puWeUzyhK, this.f13166RSAaYb ? 1 : 0, (int) (j - this.f13171qkFVOXoBRSAaY), i, null);
            }
            if (this.f13172oBRSAaY != 179) {
                this.f13171qkFVOXoBRSAaY = j;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m13185RSAaYb() {
            this.f13165EcrQTnpuWeUzy = false;
            this.f13167ixm = false;
            this.f13166RSAaYb = false;
            this.f13172oBRSAaY = -1;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13186ixm(int i, long j) {
            this.f13172oBRSAaY = i;
            this.f13166RSAaYb = false;
            this.f13165EcrQTnpuWeUzy = i == 182 || i == 179;
            this.f13167ixm = i == 182;
            this.f13170jtfZsNJMlC = 0;
            this.f13168puWeUzyhK = j;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13187zyhKqkFVOX(byte[] bArr, int i, int i2) {
            if (this.f13167ixm) {
                int i3 = this.f13170jtfZsNJMlC;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.f13170jtfZsNJMlC = i3 + (i2 - i);
                } else {
                    this.f13166RSAaYb = ((bArr[i4] & 192) >> 6) == 0;
                    this.f13167ixm = false;
                }
            }
        }
    }

    public H263Reader() {
        this(null);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        Assertions.m8060lCixm(this.f13156jtfZsNJMlC);
        Assertions.m8060lCixm(this.f13151lCixm);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        this.f13157qkFVOXoBRSAaY += (long) parsableByteArray.m8258zyhKqkFVOX();
        this.f13151lCixm.mo11070RSAaYb(parsableByteArray, parsableByteArray.m8258zyhKqkFVOX());
        while (true) {
            int iM8452ixm = NalUnitUtil.m8452ixm(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY, this.f13152ixm);
            if (iM8452ixm == iM8266qkFVOXoBRSAaY) {
                break;
            }
            int i = iM8452ixm + 3;
            int i2 = parsableByteArray.m8269oBRSAaY()[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i3 = iM8452ixm - iM8264jtfZsNJMlC;
            int i4 = 0;
            if (!this.f13150fZsNJMl) {
                if (i3 > 0) {
                    this.f13149RSAaYb.m13183zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
                }
                if (this.f13149RSAaYb.m13181EcrQTnpuWeUzy(i2, i3 < 0 ? -i3 : 0)) {
                    TrackOutput trackOutput = this.f13151lCixm;
                    CsdBuffer csdBuffer = this.f13149RSAaYb;
                    trackOutput.mo11108oBRSAaY(m13180jtfZsNJMlC(csdBuffer, csdBuffer.f13161RSAaYb, (String) Assertions.m8066oBRSAaY(this.f13153puWeUzyhK)));
                    this.f13150fZsNJMl = true;
                }
            }
            this.f13156jtfZsNJMlC.m13187zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f13158oBRSAaY;
            if (nalUnitTargetBuffer != null) {
                if (i3 > 0) {
                    nalUnitTargetBuffer.m13258zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
                } else {
                    i4 = -i3;
                }
                if (this.f13158oBRSAaY.m13255EcrQTnpuWeUzy(i4)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f13158oBRSAaY;
                    ((ParsableByteArray) Util.m8338lCixm(this.f13148EcrQTnpuWeUzy)).m8248YbLdHgwGPDjtfZsN(this.f13158oBRSAaY.f13320RSAaYb, NalUnitUtil.m8459OXoBRSAaYbL(nalUnitTargetBuffer2.f13320RSAaYb, nalUnitTargetBuffer2.f13323oBRSAaY));
                    ((UserDataReader) Util.m8338lCixm(this.f13154zyhKqkFVOX)).m13338zyhKqkFVOX(this.f13155YbLdHgwGPDjtfZsN, this.f13148EcrQTnpuWeUzy);
                }
                if (i2 == 178 && parsableByteArray.m8269oBRSAaY()[iM8452ixm + 2] == 1) {
                    this.f13158oBRSAaY.m13259oBRSAaY(i2);
                }
            }
            int i5 = iM8266qkFVOXoBRSAaY - iM8452ixm;
            this.f13156jtfZsNJMlC.m13184EcrQTnpuWeUzy(this.f13157qkFVOXoBRSAaY - ((long) i5), i5, this.f13150fZsNJMl);
            this.f13156jtfZsNJMlC.m13186ixm(i2, this.f13155YbLdHgwGPDjtfZsN);
            iM8264jtfZsNJMlC = i;
        }
        if (!this.f13150fZsNJMl) {
            this.f13149RSAaYb.m13183zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        }
        this.f13156jtfZsNJMlC.m13187zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f13158oBRSAaY;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m13258zyhKqkFVOX(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13153puWeUzyhK = trackIdGenerator.m13329EcrQTnpuWeUzy();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 2);
        this.f13151lCixm = trackOutputMo9268RSAaYb;
        this.f13156jtfZsNJMlC = new SampleReader(trackOutputMo9268RSAaYb);
        UserDataReader userDataReader = this.f13154zyhKqkFVOX;
        if (userDataReader != null) {
            userDataReader.m13337EcrQTnpuWeUzy(extractorOutput, trackIdGenerator);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        Assertions.m8060lCixm(this.f13156jtfZsNJMlC);
        if (z) {
            this.f13156jtfZsNJMlC.m13184EcrQTnpuWeUzy(this.f13157qkFVOXoBRSAaY, 0, this.f13150fZsNJMl);
            this.f13156jtfZsNJMlC.m13185RSAaYb();
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        NalUnitUtil.m8454zyhKqkFVOX(this.f13152ixm);
        this.f13149RSAaYb.m13182ixm();
        SampleReader sampleReader = this.f13156jtfZsNJMlC;
        if (sampleReader != null) {
            sampleReader.m13185RSAaYb();
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f13158oBRSAaY;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m13256RSAaYb();
        }
        this.f13157qkFVOXoBRSAaY = 0L;
        this.f13155YbLdHgwGPDjtfZsN = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13155YbLdHgwGPDjtfZsN = j;
    }

    public H263Reader(UserDataReader userDataReader) {
        this.f13154zyhKqkFVOX = userDataReader;
        this.f13152ixm = new boolean[4];
        this.f13149RSAaYb = new CsdBuffer(128);
        this.f13155YbLdHgwGPDjtfZsN = -9223372036854775807L;
        if (userDataReader != null) {
            this.f13158oBRSAaY = new NalUnitTargetBuffer(178, 128);
            this.f13148EcrQTnpuWeUzy = new ParsableByteArray();
        } else {
            this.f13158oBRSAaY = null;
            this.f13148EcrQTnpuWeUzy = null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Format m13180jtfZsNJMlC(CsdBuffer csdBuffer, int i, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f13164oBRSAaY, csdBuffer.f13162ixm);
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        parsableBitArray.m8213DjtfZsNJMl(i);
        parsableBitArray.m8213DjtfZsNJMl(4);
        parsableBitArray.m8224zyhKqkFVOX();
        parsableBitArray.m8223OXoBRSAaYbL(8);
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(4);
            parsableBitArray.m8223OXoBRSAaYbL(3);
        }
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4);
        float f = 1.0f;
        if (iM8217puWeUzyhK == 15) {
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(8);
            int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(8);
            if (iM8217puWeUzyhK3 == 0) {
                Log.m8166puWeUzyhK("H263Reader", "Invalid aspect ratio");
            } else {
                f = iM8217puWeUzyhK2 / iM8217puWeUzyhK3;
            }
        } else {
            float[] fArr = f13147DjtfZs;
            if (iM8217puWeUzyhK < fArr.length) {
                f = fArr[iM8217puWeUzyhK];
            } else {
                Log.m8166puWeUzyhK("H263Reader", "Invalid aspect ratio");
            }
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(2);
            parsableBitArray.m8223OXoBRSAaYbL(1);
            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                parsableBitArray.m8223OXoBRSAaYbL(15);
                parsableBitArray.m8224zyhKqkFVOX();
                parsableBitArray.m8223OXoBRSAaYbL(15);
                parsableBitArray.m8224zyhKqkFVOX();
                parsableBitArray.m8223OXoBRSAaYbL(15);
                parsableBitArray.m8224zyhKqkFVOX();
                parsableBitArray.m8223OXoBRSAaYbL(3);
                parsableBitArray.m8223OXoBRSAaYbL(11);
                parsableBitArray.m8224zyhKqkFVOX();
                parsableBitArray.m8223OXoBRSAaYbL(15);
                parsableBitArray.m8224zyhKqkFVOX();
            }
        }
        if (parsableBitArray.m8217puWeUzyhK(2) != 0) {
            Log.m8166puWeUzyhK("H263Reader", "Unhandled video object layer shape");
        }
        parsableBitArray.m8224zyhKqkFVOX();
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(16);
        parsableBitArray.m8224zyhKqkFVOX();
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            if (iM8217puWeUzyhK4 == 0) {
                Log.m8166puWeUzyhK("H263Reader", QoFXof.fABRUHX);
            } else {
                int i2 = 0;
                for (int i3 = iM8217puWeUzyhK4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                parsableBitArray.m8223OXoBRSAaYbL(i2);
            }
        }
        parsableBitArray.m8224zyhKqkFVOX();
        int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(13);
        parsableBitArray.m8224zyhKqkFVOX();
        int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(13);
        parsableBitArray.m8224zyhKqkFVOX();
        parsableBitArray.m8224zyhKqkFVOX();
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("video/mp4v-es").m7475oBRSAaYbLdHgwGPD(iM8217puWeUzyhK5).m7474tfZsNJMlCixm(iM8217puWeUzyhK6).m7444EcrQTnpuW(f).m7445(Collections.singletonList(bArrCopyOf)).m7454eUzyhK();
    }
}
