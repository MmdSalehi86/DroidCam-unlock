package androidx.media3.extractor.ts;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f13223EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f13224DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public SampleReader f13225RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TrackOutput f13229ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SeiReader f13231zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f13236oBRSAaY;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean[] f13234jtfZsNJMlC = new boolean[3];

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13235qkFVOXoBRSAaY = new NalUnitTargetBuffer(32, 128);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13230puWeUzyhK = new NalUnitTargetBuffer(33, 128);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13227lCixm = new NalUnitTargetBuffer(34, 128);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13226fZsNJMl = new NalUnitTargetBuffer(39, 128);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13232YbLdHgwGPDjtfZsN = new NalUnitTargetBuffer(40, 128);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f13228qkFVOXoB = -9223372036854775807L;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ParsableByteArray f13233zyhKq = new ParsableByteArray();

    public static final class SampleReader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f13237EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long f13238DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13239RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f13240fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f13241lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f13242qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f13243ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f13244puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackOutput f13245zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public long f13246YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f13247jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f13248qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f13249oBRSAaY;

        public SampleReader(TrackOutput trackOutput) {
            this.f13245zyhKqkFVOX = trackOutput;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static boolean m13213RSAaYb(int i) {
            return i < 32 || i == 40;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static boolean m13214ixm(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m13215EcrQTnpuWeUzy(long j, int i, boolean z) {
            if (this.f13240fZsNJMl && this.f13248qkFVOXoBRSAaY) {
                this.f13242qkFVOXoB = this.f13243ixm;
                this.f13240fZsNJMl = false;
            } else if (this.f13244puWeUzyhK || this.f13248qkFVOXoBRSAaY) {
                if (z && this.f13241lCixm) {
                    m13220oBRSAaY(i + ((int) (j - this.f13237EcrQTnpuWeUzy)));
                }
                this.f13246YbLdHgwGPDjtfZsN = this.f13237EcrQTnpuWeUzy;
                this.f13238DjtfZs = this.f13249oBRSAaY;
                this.f13242qkFVOXoB = this.f13243ixm;
                this.f13241lCixm = true;
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m13216puWeUzyhK(long j, int i, int i2, long j2, boolean z) {
            this.f13248qkFVOXoBRSAaY = false;
            this.f13244puWeUzyhK = false;
            this.f13249oBRSAaY = j2;
            this.f13239RSAaYb = 0;
            this.f13237EcrQTnpuWeUzy = j;
            if (!m13213RSAaYb(i2)) {
                if (this.f13241lCixm && !this.f13240fZsNJMl) {
                    if (z) {
                        m13220oBRSAaY(i);
                    }
                    this.f13241lCixm = false;
                }
                if (m13214ixm(i2)) {
                    this.f13244puWeUzyhK = !this.f13240fZsNJMl;
                    this.f13240fZsNJMl = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.f13243ixm = z2;
            this.f13247jtfZsNJMlC = z2 || i2 <= 9;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13217zyhKqkFVOX(long j) {
            this.f13242qkFVOXoB = this.f13243ixm;
            m13220oBRSAaY((int) (j - this.f13237EcrQTnpuWeUzy));
            this.f13246YbLdHgwGPDjtfZsN = this.f13237EcrQTnpuWeUzy;
            this.f13237EcrQTnpuWeUzy = j;
            m13220oBRSAaY(0);
            this.f13241lCixm = false;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m13218jtfZsNJMlC(byte[] bArr, int i, int i2) {
            if (this.f13247jtfZsNJMlC) {
                int i3 = this.f13239RSAaYb;
                int i4 = (i + 2) - i3;
                if (i4 >= i2) {
                    this.f13239RSAaYb = i3 + (i2 - i);
                } else {
                    this.f13248qkFVOXoBRSAaY = (bArr[i4] & 128) != 0;
                    this.f13247jtfZsNJMlC = false;
                }
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m13219qkFVOXoBRSAaY() {
            this.f13247jtfZsNJMlC = false;
            this.f13248qkFVOXoBRSAaY = false;
            this.f13244puWeUzyhK = false;
            this.f13241lCixm = false;
            this.f13240fZsNJMl = false;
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
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m13220oBRSAaY(int i) {
            long j = this.f13238DjtfZs;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.f13242qkFVOXoB;
            this.f13245zyhKqkFVOX.mo9274jtfZsNJMlC(j, z ? 1 : 0, (int) (this.f13237EcrQTnpuWeUzy - this.f13246YbLdHgwGPDjtfZsN), i, null);
        }
    }

    public H265Reader(SeiReader seiReader) {
        this.f13231zyhKqkFVOX = seiReader;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Format m13208lCixm(String str, NalUnitTargetBuffer nalUnitTargetBuffer, NalUnitTargetBuffer nalUnitTargetBuffer2, NalUnitTargetBuffer nalUnitTargetBuffer3) {
        int i = nalUnitTargetBuffer.f13323oBRSAaY;
        byte[] bArr = new byte[nalUnitTargetBuffer2.f13323oBRSAaY + i + nalUnitTargetBuffer3.f13323oBRSAaY];
        System.arraycopy(nalUnitTargetBuffer.f13320RSAaYb, 0, bArr, 0, i);
        System.arraycopy(nalUnitTargetBuffer2.f13320RSAaYb, 0, bArr, nalUnitTargetBuffer.f13323oBRSAaY, nalUnitTargetBuffer2.f13323oBRSAaY);
        System.arraycopy(nalUnitTargetBuffer3.f13320RSAaYb, 0, bArr, nalUnitTargetBuffer.f13323oBRSAaY + nalUnitTargetBuffer2.f13323oBRSAaY, nalUnitTargetBuffer3.f13323oBRSAaY);
        NalUnitUtil.H265SpsData h265SpsDataM8453puWeUzyhK = NalUnitUtil.m8453puWeUzyhK(nalUnitTargetBuffer2.f13320RSAaYb, 3, nalUnitTargetBuffer2.f13323oBRSAaY);
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("video/hevc").m7447xb13f1487(CodecSpecificDataUtil.m8082ixm(h265SpsDataM8453puWeUzyhK.f8270zyhKqkFVOX, h265SpsDataM8453puWeUzyhK.f8260EcrQTnpuWeUzy, h265SpsDataM8453puWeUzyhK.f8268ixm, h265SpsDataM8453puWeUzyhK.f8262RSAaYb, h265SpsDataM8453puWeUzyhK.f8269puWeUzyhK, h265SpsDataM8453puWeUzyhK.f8265lCixm)).m7475oBRSAaYbLdHgwGPD(h265SpsDataM8453puWeUzyhK.f8271YbLdHgwGPDjtfZsN).m7474tfZsNJMlCixm(h265SpsDataM8453puWeUzyhK.f8261DjtfZs).m7471VOXoBRSAaYb(new ColorInfo.Builder().m7360RSAaYb(h265SpsDataM8453puWeUzyhK.f8266RSAaYbLdHgwGP).m7361ixm(h265SpsDataM8453puWeUzyhK.f8264EcrQTnpuWeU).m7365oBRSAaY(h265SpsDataM8453puWeUzyhK.f8275zyhKqkFVOX).m7364qkFVOXoBRSAaY(h265SpsDataM8453puWeUzyhK.f8273jtfZsNJMlC + 8).m7359EcrQTnpuWeUzy(h265SpsDataM8453puWeUzyhK.f8274qkFVOXoBRSAaY + 8).m7362zyhKqkFVOX()).m7444EcrQTnpuW(h265SpsDataM8453puWeUzyhK.f8267qkFVOXoB).m7448Cixm(h265SpsDataM8453puWeUzyhK.f8272zyhKq).m7445(Collections.singletonList(bArr)).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    private void m13209puWeUzyhK(byte[] bArr, int i, int i2) {
        this.f13225RSAaYb.m13218jtfZsNJMlC(bArr, i, i2);
        if (!this.f13236oBRSAaY) {
            this.f13235qkFVOXoBRSAaY.m13258zyhKqkFVOX(bArr, i, i2);
            this.f13230puWeUzyhK.m13258zyhKqkFVOX(bArr, i, i2);
            this.f13227lCixm.m13258zyhKqkFVOX(bArr, i, i2);
        }
        this.f13226fZsNJMl.m13258zyhKqkFVOX(bArr, i, i2);
        this.f13232YbLdHgwGPDjtfZsN.m13258zyhKqkFVOX(bArr, i, i2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private void m13210jtfZsNJMlC() {
        Assertions.m8060lCixm(this.f13229ixm);
        Util.m8338lCixm(this.f13225RSAaYb);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private void m13211qkFVOXoBRSAaY(long j, int i, int i2, long j2) {
        this.f13225RSAaYb.m13215EcrQTnpuWeUzy(j, i, this.f13236oBRSAaY);
        if (!this.f13236oBRSAaY) {
            this.f13235qkFVOXoBRSAaY.m13255EcrQTnpuWeUzy(i2);
            this.f13230puWeUzyhK.m13255EcrQTnpuWeUzy(i2);
            this.f13227lCixm.m13255EcrQTnpuWeUzy(i2);
            if (this.f13235qkFVOXoBRSAaY.m13257ixm() && this.f13230puWeUzyhK.m13257ixm() && this.f13227lCixm.m13257ixm()) {
                this.f13229ixm.mo11108oBRSAaY(m13208lCixm(this.f13223EcrQTnpuWeUzy, this.f13235qkFVOXoBRSAaY, this.f13230puWeUzyhK, this.f13227lCixm));
                this.f13236oBRSAaY = true;
            }
        }
        if (this.f13226fZsNJMl.m13255EcrQTnpuWeUzy(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f13226fZsNJMl;
            this.f13233zyhKq.m8248YbLdHgwGPDjtfZsN(this.f13226fZsNJMl.f13320RSAaYb, NalUnitUtil.m8459OXoBRSAaYbL(nalUnitTargetBuffer.f13320RSAaYb, nalUnitTargetBuffer.f13323oBRSAaY));
            this.f13233zyhKq.m8261ixm(5);
            this.f13231zyhKqkFVOX.m13295zyhKqkFVOX(j2, this.f13233zyhKq);
        }
        if (this.f13232YbLdHgwGPDjtfZsN.m13255EcrQTnpuWeUzy(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f13232YbLdHgwGPDjtfZsN;
            this.f13233zyhKq.m8248YbLdHgwGPDjtfZsN(this.f13232YbLdHgwGPDjtfZsN.f13320RSAaYb, NalUnitUtil.m8459OXoBRSAaYbL(nalUnitTargetBuffer2.f13320RSAaYb, nalUnitTargetBuffer2.f13323oBRSAaY));
            this.f13233zyhKq.m8261ixm(5);
            this.f13231zyhKqkFVOX.m13295zyhKqkFVOX(j2, this.f13233zyhKq);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        m13210jtfZsNJMlC();
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
            byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
            this.f13224DjtfZs += (long) parsableByteArray.m8258zyhKqkFVOX();
            this.f13229ixm.mo11070RSAaYb(parsableByteArray, parsableByteArray.m8258zyhKqkFVOX());
            while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY) {
                int iM8452ixm = NalUnitUtil.m8452ixm(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY, this.f13234jtfZsNJMlC);
                if (iM8452ixm == iM8266qkFVOXoBRSAaY) {
                    m13209puWeUzyhK(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
                    return;
                }
                int iM8461oBRSAaY = NalUnitUtil.m8461oBRSAaY(bArrM8269oBRSAaY, iM8452ixm);
                int i = iM8452ixm - iM8264jtfZsNJMlC;
                if (i > 0) {
                    m13209puWeUzyhK(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
                }
                int i2 = iM8266qkFVOXoBRSAaY - iM8452ixm;
                long j = this.f13224DjtfZs - ((long) i2);
                m13211qkFVOXoBRSAaY(j, i2, i < 0 ? -i : 0, this.f13228qkFVOXoB);
                m13212fZsNJMl(j, i2, iM8461oBRSAaY, this.f13228qkFVOXoB);
                iM8264jtfZsNJMlC = iM8452ixm + 3;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13223EcrQTnpuWeUzy = trackIdGenerator.m13329EcrQTnpuWeUzy();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 2);
        this.f13229ixm = trackOutputMo9268RSAaYb;
        this.f13225RSAaYb = new SampleReader(trackOutputMo9268RSAaYb);
        this.f13231zyhKqkFVOX.m13294EcrQTnpuWeUzy(extractorOutput, trackIdGenerator);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m13212fZsNJMl(long j, int i, int i2, long j2) {
        this.f13225RSAaYb.m13216puWeUzyhK(j, i, i2, j2, this.f13236oBRSAaY);
        if (!this.f13236oBRSAaY) {
            this.f13235qkFVOXoBRSAaY.m13259oBRSAaY(i2);
            this.f13230puWeUzyhK.m13259oBRSAaY(i2);
            this.f13227lCixm.m13259oBRSAaY(i2);
        }
        this.f13226fZsNJMl.m13259oBRSAaY(i2);
        this.f13232YbLdHgwGPDjtfZsN.m13259oBRSAaY(i2);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        m13210jtfZsNJMlC();
        if (z) {
            this.f13225RSAaYb.m13217zyhKqkFVOX(this.f13224DjtfZs);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13224DjtfZs = 0L;
        this.f13228qkFVOXoB = -9223372036854775807L;
        NalUnitUtil.m8454zyhKqkFVOX(this.f13234jtfZsNJMlC);
        this.f13235qkFVOXoBRSAaY.m13256RSAaYb();
        this.f13230puWeUzyhK.m13256RSAaYb();
        this.f13227lCixm.m13256RSAaYb();
        this.f13226fZsNJMl.m13256RSAaYb();
        this.f13232YbLdHgwGPDjtfZsN.m13256RSAaYb();
        SampleReader sampleReader = this.f13225RSAaYb;
        if (sampleReader != null) {
            sampleReader.m13219qkFVOXoBRSAaY();
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13228qkFVOXoB = j;
    }
}
