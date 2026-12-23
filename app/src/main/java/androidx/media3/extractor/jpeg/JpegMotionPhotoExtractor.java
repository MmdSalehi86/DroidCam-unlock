package androidx.media3.extractor.jpeg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class JpegMotionPhotoExtractor implements Extractor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ExtractorOutput f12043EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f12044RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Mp4Extractor f12045fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public StartOffsetExtractorInput f12046lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f12047ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ExtractorInput f12048puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12049zyhKqkFVOX = new ParsableByteArray(6);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f12050jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public MotionPhotoMetadata f12051qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f12052oBRSAaY;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m12311zyhKq(ExtractorInput extractorInput) {
        String strM8238RSAaY;
        if (this.f12044RSAaYb == 65505) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(this.f12052oBRSAaY);
            extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, this.f12052oBRSAaY);
            if (this.f12051qkFVOXoBRSAaY == null && "http://ns.adobe.com/xap/1.0/".equals(parsableByteArray.m8238RSAaY()) && (strM8238RSAaY = parsableByteArray.m8238RSAaY()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM12312jtfZsNJMlC = m12312jtfZsNJMlC(strM8238RSAaY, extractorInput.getLength());
                this.f12051qkFVOXoBRSAaY = motionPhotoMetadataM12312jtfZsNJMlC;
                if (motionPhotoMetadataM12312jtfZsNJMlC != null) {
                    this.f12050jtfZsNJMlC = motionPhotoMetadataM12312jtfZsNJMlC.f12148RSAaY;
                }
            }
        } else {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12052oBRSAaY);
        }
        this.f12047ixm = 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static MotionPhotoMetadata m12312jtfZsNJMlC(String str, long j) {
        MotionPhotoDescription motionPhotoDescriptionM12326zyhKqkFVOX;
        if (j == -1 || (motionPhotoDescriptionM12326zyhKqkFVOX = XmpMotionPhotoDescriptionParser.m12326zyhKqkFVOX(str)) == null) {
            return null;
        }
        return motionPhotoDescriptionM12326zyhKqkFVOX.m12321zyhKqkFVOX(j);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m12313DjtfZs(ExtractorInput extractorInput) {
        this.f12049zyhKqkFVOX.m8251sNJMlCixm(2);
        extractorInput.mo12092zyhKq(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 2);
        return this.f12049zyhKqkFVOX.m8233OXoBRS();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m12314RSAaYb(ExtractorInput extractorInput) {
        this.f12049zyhKqkFVOX.m8251sNJMlCixm(2);
        extractorInput.mo12092zyhKq(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 2);
        extractorInput.mo12094qkFVOXoBRSAaY(this.f12049zyhKqkFVOX.m8233OXoBRS() - 2);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i = this.f12047ixm;
        if (i == 0) {
            m12317qkFVOXoB(extractorInput);
            return 0;
        }
        if (i == 1) {
            m12316RSAaYbLdHgwGP(extractorInput);
            return 0;
        }
        if (i == 2) {
            m12311zyhKq(extractorInput);
            return 0;
        }
        if (i == 4) {
            long position = extractorInput.getPosition();
            long j = this.f12050jtfZsNJMlC;
            if (position != j) {
                positionHolder.f11871zyhKqkFVOX = j;
                return 1;
            }
            m12315EcrQTnpuWeU(extractorInput);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f12046lCixm == null || extractorInput != this.f12048puWeUzyhK) {
            this.f12048puWeUzyhK = extractorInput;
            this.f12046lCixm = new StartOffsetExtractorInput(extractorInput, this.f12050jtfZsNJMlC);
        }
        int iMo10892fZsNJMl = ((Mp4Extractor) Assertions.m8066oBRSAaY(this.f12045fZsNJMl)).mo10892fZsNJMl(this.f12046lCixm, positionHolder);
        if (iMo10892fZsNJMl == 1) {
            positionHolder.f11871zyhKqkFVOX += this.f12050jtfZsNJMlC;
        }
        return iMo10892fZsNJMl;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12315EcrQTnpuWeU(ExtractorInput extractorInput) {
        if (!extractorInput.mo12097oBRSAaY(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 1, true)) {
            m12320oBRSAaY();
            return;
        }
        extractorInput.mo12082fZsNJMl();
        if (this.f12045fZsNJMl == null) {
            this.f12045fZsNJMl = new Mp4Extractor(SubtitleParser.Factory.f12666zyhKqkFVOX, 8);
        }
        StartOffsetExtractorInput startOffsetExtractorInput = new StartOffsetExtractorInput(extractorInput, this.f12050jtfZsNJMlC);
        this.f12046lCixm = startOffsetExtractorInput;
        if (!this.f12045fZsNJMl.mo10897qkFVOXoBRSAaY(startOffsetExtractorInput)) {
            m12320oBRSAaY();
        } else {
            this.f12045fZsNJMl.mo10895puWeUzyhK(new StartOffsetExtractorOutput(this.f12050jtfZsNJMlC, (ExtractorOutput) Assertions.m8066oBRSAaY(this.f12043EcrQTnpuWeUzy)));
            m12319zyhKqkFVOX();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12316RSAaYbLdHgwGP(ExtractorInput extractorInput) {
        this.f12049zyhKqkFVOX.m8251sNJMlCixm(2);
        extractorInput.readFully(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 2);
        this.f12052oBRSAaY = this.f12049zyhKqkFVOX.m8233OXoBRS() - 2;
        this.f12047ixm = 2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m12317qkFVOXoB(ExtractorInput extractorInput) {
        this.f12049zyhKqkFVOX.m8251sNJMlCixm(2);
        extractorInput.readFully(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 2);
        int iM8233OXoBRS = this.f12049zyhKqkFVOX.m8233OXoBRS();
        this.f12044RSAaYb = iM8233OXoBRS;
        if (iM8233OXoBRS == 65498) {
            if (this.f12050jtfZsNJMlC != -1) {
                this.f12047ixm = 4;
                return;
            } else {
                m12320oBRSAaY();
                return;
            }
        }
        if ((iM8233OXoBRS < 65488 || iM8233OXoBRS > 65497) && iM8233OXoBRS != 65281) {
            this.f12047ixm = 1;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
        Mp4Extractor mp4Extractor = this.f12045fZsNJMl;
        if (mp4Extractor != null) {
            mp4Extractor.mo10894ixm();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12043EcrQTnpuWeUzy = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        if (j == 0) {
            this.f12047ixm = 0;
            this.f12045fZsNJMl = null;
        } else if (this.f12047ixm == 5) {
            ((Mp4Extractor) Assertions.m8066oBRSAaY(this.f12045fZsNJMl)).mo10896zyhKqkFVOX(j, j2);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m12318YbLdHgwGPDjtfZsN(MotionPhotoMetadata motionPhotoMetadata) {
        ((ExtractorOutput) Assertions.m8066oBRSAaY(this.f12043EcrQTnpuWeUzy)).mo9268RSAaYb(Segment.SHARE_MINIMUM, 4).mo11108oBRSAaY(new Format.Builder().m7461sNJMlCixm("image/jpeg").m7441RSAaYbLdHg(new Metadata(motionPhotoMetadata)).m7454eUzyhK());
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        if (m12313DjtfZs(extractorInput) != 65496) {
            return false;
        }
        int iM12313DjtfZs = m12313DjtfZs(extractorInput);
        this.f12044RSAaYb = iM12313DjtfZs;
        if (iM12313DjtfZs == 65504) {
            m12314RSAaYb(extractorInput);
            this.f12044RSAaYb = m12313DjtfZs(extractorInput);
        }
        if (this.f12044RSAaYb != 65505) {
            return false;
        }
        extractorInput.mo12094qkFVOXoBRSAaY(2);
        this.f12049zyhKqkFVOX.m8251sNJMlCixm(6);
        extractorInput.mo12092zyhKq(this.f12049zyhKqkFVOX.m8269oBRSAaY(), 0, 6);
        return this.f12049zyhKqkFVOX.m8239XoBRSAaYbLdHgw() == 1165519206 && this.f12049zyhKqkFVOX.m8233OXoBRS() == 0;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m12319zyhKqkFVOX() {
        m12318YbLdHgwGPDjtfZsN((MotionPhotoMetadata) Assertions.m8066oBRSAaY(this.f12051qkFVOXoBRSAaY));
        this.f12047ixm = 5;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12320oBRSAaY() {
        ((ExtractorOutput) Assertions.m8066oBRSAaY(this.f12043EcrQTnpuWeUzy)).mo9270RSAaYbLdHgwGP();
        this.f12043EcrQTnpuWeUzy.mo9269lCixm(new SeekMap.Unseekable(-9223372036854775807L));
        this.f12047ixm = 6;
    }
}
