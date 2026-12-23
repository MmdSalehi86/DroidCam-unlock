package androidx.media3.extractor.flv;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final ExtractorsFactory f12013zyhKqkFVOX = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㟲wΆáᐊGりP㹽DᣯjᅨÇ㧙t㶴â㨺Ûẖf㵦ÁᑈàᥚZ㳔èぅÙᠪsさNᛝJ㭴Àῂð㗐Mᕝé〺úᣵlㄨþ㡄ù㼞ò㡟ÿ
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return FlvExtractor.m12289RSAaYb();
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ Extractor[] mo12104RSAaYb(Uri uri, Map map) {
            return HgwGPDjtfZsNJMlC.m26003zyhKqkFVOX(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ ExtractorsFactory mo12105ixm(boolean z) {
            return HgwGPDjtfZsNJMlC.m26000EcrQTnpuWeUzy(this, z);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ ExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory) {
            return HgwGPDjtfZsNJMlC.m26002ixm(this, factory);
        }
    };

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f12015DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f12017fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public VideoTagPayloadReader f12018EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f12019lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public AudioTagPayloadReader f12020RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f12021qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f12023puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f12025YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f12026zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ExtractorOutput f12027jtfZsNJMlC;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12024zyhKqkFVOX = new ParsableByteArray(4);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f12014EcrQTnpuWeUzy = new ParsableByteArray(9);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12022ixm = new ParsableByteArray(11);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableByteArray f12016RSAaYb = new ParsableByteArray();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ScriptTagPayloadReader f12029oBRSAaY = new ScriptTagPayloadReader();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f12028qkFVOXoBRSAaY = 1;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12289RSAaYb() {
        return new Extractor[]{new FlvExtractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m12290DjtfZs(ExtractorInput extractorInput) {
        if (!extractorInput.mo12088ixm(this.f12014EcrQTnpuWeUzy.m8269oBRSAaY(), 0, 9, true)) {
            return false;
        }
        this.f12014EcrQTnpuWeUzy.m8246x6428a58a(0);
        this.f12014EcrQTnpuWeUzy.m8261ixm(4);
        int iM8236EcrQTnpuWeU = this.f12014EcrQTnpuWeUzy.m8236EcrQTnpuWeU();
        boolean z = (iM8236EcrQTnpuWeU & 4) != 0;
        boolean z2 = (iM8236EcrQTnpuWeU & 1) != 0;
        if (z && this.f12020RSAaYbLdHgwGP == null) {
            this.f12020RSAaYbLdHgwGP = new AudioTagPayloadReader(this.f12027jtfZsNJMlC.mo9268RSAaYb(8, 1));
        }
        if (z2 && this.f12018EcrQTnpuWeU == null) {
            this.f12018EcrQTnpuWeU = new VideoTagPayloadReader(this.f12027jtfZsNJMlC.mo9268RSAaYb(9, 2));
        }
        this.f12027jtfZsNJMlC.mo9270RSAaYbLdHgwGP();
        this.f12017fZsNJMl = this.f12014EcrQTnpuWeUzy.m8268zyhKqkFVOX() - 5;
        this.f12028qkFVOXoBRSAaY = 2;
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        Assertions.m8060lCixm(this.f12027jtfZsNJMlC);
        while (true) {
            int i = this.f12028qkFVOXoBRSAaY;
            if (i != 1) {
                if (i == 2) {
                    m12291RSAaYbLdHgwGP(extractorInput);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    if (m12292qkFVOXoB(extractorInput)) {
                        return 0;
                    }
                } else if (!m12294zyhKq(extractorInput)) {
                    return -1;
                }
            } else if (!m12290DjtfZs(extractorInput)) {
                return -1;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12291RSAaYbLdHgwGP(ExtractorInput extractorInput) {
        extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12017fZsNJMl);
        this.f12017fZsNJMl = 0;
        this.f12028qkFVOXoBRSAaY = 3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m12292qkFVOXoB(ExtractorInput extractorInput) {
        boolean zM12309zyhKqkFVOX;
        boolean z;
        long j;
        long jM12295jtfZsNJMlC = m12295jtfZsNJMlC();
        int i = this.f12025YbLdHgwGPDjtfZsN;
        if (i == 8 && this.f12020RSAaYbLdHgwGP != null) {
            m12296oBRSAaY();
            zM12309zyhKqkFVOX = this.f12020RSAaYbLdHgwGP.m12309zyhKqkFVOX(m12293YbLdHgwGPDjtfZsN(extractorInput), jM12295jtfZsNJMlC);
        } else {
            if (i != 9 || this.f12018EcrQTnpuWeU == null) {
                if (i != 18 || this.f12026zyhKq) {
                    extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12015DjtfZs);
                    zM12309zyhKqkFVOX = false;
                    z = false;
                } else {
                    zM12309zyhKqkFVOX = this.f12029oBRSAaY.m12309zyhKqkFVOX(m12293YbLdHgwGPDjtfZsN(extractorInput), jM12295jtfZsNJMlC);
                    long jM12306RSAaYb = this.f12029oBRSAaY.m12306RSAaYb();
                    if (jM12306RSAaYb != -9223372036854775807L) {
                        this.f12027jtfZsNJMlC.mo9269lCixm(new IndexSeekMap(this.f12029oBRSAaY.m12308oBRSAaY(), this.f12029oBRSAaY.m12307jtfZsNJMlC(), jM12306RSAaYb));
                        this.f12026zyhKq = true;
                    }
                }
                if (!this.f12023puWeUzyhK && zM12309zyhKqkFVOX) {
                    this.f12023puWeUzyhK = true;
                    if (this.f12029oBRSAaY.m12306RSAaYb() == -9223372036854775807L) {
                        j = -this.f12021qkFVOXoB;
                    } else {
                        j = 0;
                    }
                    this.f12019lCixm = j;
                }
                this.f12017fZsNJMl = 4;
                this.f12028qkFVOXoBRSAaY = 2;
                return z;
            }
            m12296oBRSAaY();
            zM12309zyhKqkFVOX = this.f12018EcrQTnpuWeU.m12309zyhKqkFVOX(m12293YbLdHgwGPDjtfZsN(extractorInput), jM12295jtfZsNJMlC);
        }
        z = true;
        if (!this.f12023puWeUzyhK) {
            this.f12023puWeUzyhK = true;
            if (this.f12029oBRSAaY.m12306RSAaYb() == -9223372036854775807L) {
                j = -this.f12021qkFVOXoB;
            } else {
                j = 0;
            }
            this.f12019lCixm = j;
        }
        this.f12017fZsNJMl = 4;
        this.f12028qkFVOXoBRSAaY = 2;
        return z;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12027jtfZsNJMlC = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        if (j == 0) {
            this.f12028qkFVOXoBRSAaY = 1;
            this.f12023puWeUzyhK = false;
        } else {
            this.f12028qkFVOXoBRSAaY = 3;
        }
        this.f12017fZsNJMl = 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ParsableByteArray m12293YbLdHgwGPDjtfZsN(ExtractorInput extractorInput) {
        if (this.f12015DjtfZs > this.f12016RSAaYb.m8226EcrQTnpuWeUzy()) {
            ParsableByteArray parsableByteArray = this.f12016RSAaYb;
            parsableByteArray.m8248YbLdHgwGPDjtfZsN(new byte[Math.max(parsableByteArray.m8226EcrQTnpuWeUzy() * 2, this.f12015DjtfZs)], 0);
        } else {
            this.f12016RSAaYb.m8246x6428a58a(0);
        }
        this.f12016RSAaYb.m8271Cixm(this.f12015DjtfZs);
        extractorInput.readFully(this.f12016RSAaYb.m8269oBRSAaY(), 0, this.f12015DjtfZs);
        return this.f12016RSAaYb;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m12294zyhKq(ExtractorInput extractorInput) {
        if (!extractorInput.mo12088ixm(this.f12022ixm.m8269oBRSAaY(), 0, 11, true)) {
            return false;
        }
        this.f12022ixm.m8246x6428a58a(0);
        this.f12025YbLdHgwGPDjtfZsN = this.f12022ixm.m8236EcrQTnpuWeU();
        this.f12015DjtfZs = this.f12022ixm.m8242eUzyhK();
        this.f12021qkFVOXoB = this.f12022ixm.m8242eUzyhK();
        this.f12021qkFVOXoB = (((long) (this.f12022ixm.m8236EcrQTnpuWeU() << 24)) | this.f12021qkFVOXoB) * 1000;
        this.f12022ixm.m8261ixm(3);
        this.f12028qkFVOXoBRSAaY = 4;
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long m12295jtfZsNJMlC() {
        if (this.f12023puWeUzyhK) {
            return this.f12019lCixm + this.f12021qkFVOXoB;
        }
        if (this.f12029oBRSAaY.m12306RSAaYb() == -9223372036854775807L) {
            return 0L;
        }
        return this.f12021qkFVOXoB;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        extractorInput.mo12092zyhKq(this.f12024zyhKqkFVOX.m8269oBRSAaY(), 0, 3);
        this.f12024zyhKqkFVOX.m8246x6428a58a(0);
        if (this.f12024zyhKqkFVOX.m8242eUzyhK() != 4607062) {
            return false;
        }
        extractorInput.mo12092zyhKq(this.f12024zyhKqkFVOX.m8269oBRSAaY(), 0, 2);
        this.f12024zyhKqkFVOX.m8246x6428a58a(0);
        if ((this.f12024zyhKqkFVOX.m8233OXoBRS() & 250) != 0) {
            return false;
        }
        extractorInput.mo12092zyhKq(this.f12024zyhKqkFVOX.m8269oBRSAaY(), 0, 4);
        this.f12024zyhKqkFVOX.m8246x6428a58a(0);
        int iM8268zyhKqkFVOX = this.f12024zyhKqkFVOX.m8268zyhKqkFVOX();
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12094qkFVOXoBRSAaY(iM8268zyhKqkFVOX);
        extractorInput.mo12092zyhKq(this.f12024zyhKqkFVOX.m8269oBRSAaY(), 0, 4);
        this.f12024zyhKqkFVOX.m8246x6428a58a(0);
        return this.f12024zyhKqkFVOX.m8268zyhKqkFVOX() == 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12296oBRSAaY() {
        if (this.f12026zyhKq) {
            return;
        }
        this.f12027jtfZsNJMlC.mo9269lCixm(new SeekMap.Unseekable(-9223372036854775807L));
        this.f12026zyhKq = true;
    }
}
