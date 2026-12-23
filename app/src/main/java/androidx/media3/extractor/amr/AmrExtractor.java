package androidx.media3.extractor.amr;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AmrExtractor implements Extractor {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final int f11921lCixm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final int[] f11924OXoBRSAaYbL;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11926EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public ExtractorOutput f11927DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f11928RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f11929fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f11930lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f11931RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public TrackOutput f11932qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f11933ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f11934puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f11935zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f11936YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public SeekMap f11937zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11938jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f11939qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11940oBRSAaY;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final ExtractorsFactory f11920EcrQTnpuWeU = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return AmrExtractor.m12221RSAaYb();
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

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final int[] f11925zyhKqkFVOX = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final byte[] f11922DjtfZsNJMl = Util.m8377xm("#!AMR\n");

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final byte[] f11923ixm = Util.m8377xm("#!AMR-WB\n");

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f11924OXoBRSAaYbL = iArr;
        f11921lCixm = iArr[8];
    }

    public AmrExtractor() {
        this(0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12221RSAaYb() {
        return new Extractor[]{new AmrExtractor()};
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m12222jtfZsNJMlC(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m12223OXoBRSAaYbL(ExtractorInput extractorInput, byte[] bArr) {
        extractorInput.mo12082fZsNJMl();
        byte[] bArr2 = new byte[bArr.length];
        extractorInput.mo12092zyhKq(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m12224DjtfZs(int i) throws ParserException {
        if (m12232zyhKq(i)) {
            return this.f11933ixm ? f11924OXoBRSAaYbL[i] : f11925zyhKqkFVOX[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f11933ixm ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.m7662zyhKqkFVOX(sb.toString(), null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m12234oBRSAaY();
        if (extractorInput.getPosition() == 0 && !m12230ixm(extractorInput)) {
            throw ParserException.m7662zyhKqkFVOX("Could not find AMR header.", null);
        }
        m12225EcrQTnpuWeU();
        int iM12226lCixm = m12226lCixm(extractorInput);
        m12233zyhKqkFVOX(extractorInput.getLength(), iM12226lCixm);
        return iM12226lCixm;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12225EcrQTnpuWeU() {
        if (this.f11931RSAaYbLdHgwGP) {
            return;
        }
        this.f11931RSAaYbLdHgwGP = true;
        boolean z = this.f11933ixm;
        this.f11932qkFVOXoB.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH(z ? "audio/amr-wb" : "audio/3gpp").m7466zyhK(f11921lCixm).m7449OXoBRS(1).m7476oBRSAaYb(z ? 16000 : 8000).m7454eUzyhK());
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m12226lCixm(ExtractorInput extractorInput) throws ParserException {
        if (this.f11938jtfZsNJMlC == 0) {
            try {
                int iM12227DjtfZsNJMl = m12227DjtfZsNJMl(extractorInput);
                this.f11940oBRSAaY = iM12227DjtfZsNJMl;
                this.f11938jtfZsNJMlC = iM12227DjtfZsNJMl;
                if (this.f11930lCixm == -1) {
                    this.f11934puWeUzyhK = extractorInput.getPosition();
                    this.f11930lCixm = this.f11940oBRSAaY;
                }
                if (this.f11930lCixm == this.f11940oBRSAaY) {
                    this.f11929fZsNJMl++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo11067EcrQTnpuWeUzy = this.f11932qkFVOXoB.mo11067EcrQTnpuWeUzy(extractorInput, this.f11938jtfZsNJMlC, true);
        if (iMo11067EcrQTnpuWeUzy == -1) {
            return -1;
        }
        int i = this.f11938jtfZsNJMlC - iMo11067EcrQTnpuWeUzy;
        this.f11938jtfZsNJMlC = i;
        if (i > 0) {
            return 0;
        }
        this.f11932qkFVOXoB.mo9274jtfZsNJMlC(this.f11936YbLdHgwGPDjtfZsN + this.f11928RSAaYb, 1, this.f11940oBRSAaY, 0, null);
        this.f11928RSAaYb += 20000;
        return 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m12228RSAaYbLdHgwGP(int i) {
        if (this.f11933ixm) {
            return i < 10 || i > 13;
        }
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m12229qkFVOXoB(int i) {
        if (this.f11933ixm) {
            return false;
        }
        return i < 12 || i > 14;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m12230ixm(ExtractorInput extractorInput) {
        byte[] bArr = f11922DjtfZsNJMl;
        if (m12223OXoBRSAaYbL(extractorInput, bArr)) {
            this.f11933ixm = false;
            extractorInput.mo12091YbLdHgwGPDjtfZsN(bArr.length);
            return true;
        }
        byte[] bArr2 = f11923ixm;
        if (!m12223OXoBRSAaYbL(extractorInput, bArr2)) {
            return false;
        }
        this.f11933ixm = true;
        extractorInput.mo12091YbLdHgwGPDjtfZsN(bArr2.length);
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f11927DjtfZs = extractorOutput;
        this.f11932qkFVOXoB = extractorOutput.mo9268RSAaYb(0, 1);
        extractorOutput.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f11928RSAaYb = 0L;
        this.f11940oBRSAaY = 0;
        this.f11938jtfZsNJMlC = 0;
        if (j != 0) {
            SeekMap seekMap = this.f11937zyhKq;
            if (seekMap instanceof ConstantBitrateSeekMap) {
                this.f11936YbLdHgwGPDjtfZsN = ((ConstantBitrateSeekMap) seekMap).m12079EcrQTnpuWeUzy(j);
                return;
            }
        }
        this.f11936YbLdHgwGPDjtfZsN = 0L;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final SeekMap m12231YbLdHgwGPDjtfZsN(long j, boolean z) {
        return new ConstantBitrateSeekMap(j, this.f11934puWeUzyhK, m12222jtfZsNJMlC(this.f11930lCixm, 20000L), this.f11930lCixm, z);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m12232zyhKq(int i) {
        if (i < 0 || i > 15) {
            return false;
        }
        return m12228RSAaYbLdHgwGP(i) || m12229qkFVOXoB(i);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        return m12230ixm(extractorInput);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m12233zyhKqkFVOX(long j, int i) {
        int i2;
        if (this.f11939qkFVOXoBRSAaY) {
            return;
        }
        int i3 = this.f11926EcrQTnpuWeUzy;
        if ((i3 & 1) == 0 || j == -1 || !((i2 = this.f11930lCixm) == -1 || i2 == this.f11940oBRSAaY)) {
            SeekMap.Unseekable unseekable = new SeekMap.Unseekable(-9223372036854775807L);
            this.f11937zyhKq = unseekable;
            this.f11927DjtfZs.mo9269lCixm(unseekable);
            this.f11939qkFVOXoBRSAaY = true;
            return;
        }
        if (this.f11929fZsNJMl >= 20 || i == -1) {
            SeekMap seekMapM12231YbLdHgwGPDjtfZsN = m12231YbLdHgwGPDjtfZsN(j, (i3 & 2) != 0);
            this.f11937zyhKq = seekMapM12231YbLdHgwGPDjtfZsN;
            this.f11927DjtfZs.mo9269lCixm(seekMapM12231YbLdHgwGPDjtfZsN);
            this.f11939qkFVOXoBRSAaY = true;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12234oBRSAaY() {
        Assertions.m8060lCixm(this.f11932qkFVOXoB);
        Util.m8338lCixm(this.f11927DjtfZs);
    }

    public AmrExtractor(int i) {
        this.f11926EcrQTnpuWeUzy = (i & 2) != 0 ? i | 1 : i;
        this.f11935zyhKqkFVOX = new byte[1];
        this.f11930lCixm = -1;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m12227DjtfZsNJMl(ExtractorInput extractorInput) throws ParserException {
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12092zyhKq(this.f11935zyhKqkFVOX, 0, 1);
        byte b = this.f11935zyhKqkFVOX[0];
        if ((b & 131) <= 0) {
            return m12224DjtfZs((b >> 3) & 15);
        }
        throw ParserException.m7662zyhKqkFVOX(GbCuehJmsKna.lyyX + ((int) b), null);
    }
}
