package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SingleSampleExtractor implements Extractor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11879EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f11880RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f11881ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11882zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ExtractorOutput f11883jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public TrackOutput f11884qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11885oBRSAaY;

    public SingleSampleExtractor(int i, int i2, String str) {
        this.f11882zyhKqkFVOX = i;
        this.f11879EcrQTnpuWeUzy = i2;
        this.f11881ixm = str;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m12193RSAaYb(String str) {
        TrackOutput trackOutputMo9268RSAaYb = this.f11883jtfZsNJMlC.mo9268RSAaYb(Segment.SHARE_MINIMUM, 4);
        this.f11884qkFVOXoBRSAaY = trackOutputMo9268RSAaYb;
        trackOutputMo9268RSAaYb.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH(str).m7454eUzyhK());
        this.f11883jtfZsNJMlC.mo9270RSAaYbLdHgwGP();
        this.f11883jtfZsNJMlC.mo9269lCixm(new SingleSampleSeekMap(-9223372036854775807L));
        this.f11885oBRSAaY = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i = this.f11885oBRSAaY;
        if (i == 1) {
            m12194oBRSAaY(extractorInput);
            return 0;
        }
        if (i == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f11883jtfZsNJMlC = extractorOutput;
        m12193RSAaYb(this.f11881ixm);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        if (j == 0 || this.f11885oBRSAaY == 1) {
            this.f11885oBRSAaY = 1;
            this.f11880RSAaYb = 0;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        Assertions.m8065qkFVOXoBRSAaY((this.f11882zyhKqkFVOX == -1 || this.f11879EcrQTnpuWeUzy == -1) ? false : true);
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f11879EcrQTnpuWeUzy);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, this.f11879EcrQTnpuWeUzy);
        return parsableByteArray.m8233OXoBRS() == this.f11882zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12194oBRSAaY(ExtractorInput extractorInput) {
        int iMo11067EcrQTnpuWeUzy = ((TrackOutput) Assertions.m8066oBRSAaY(this.f11884qkFVOXoBRSAaY)).mo11067EcrQTnpuWeUzy(extractorInput, Segment.SHARE_MINIMUM, true);
        if (iMo11067EcrQTnpuWeUzy != -1) {
            this.f11880RSAaYb += iMo11067EcrQTnpuWeUzy;
            return;
        }
        this.f11885oBRSAaY = 2;
        this.f11884qkFVOXoBRSAaY.mo9274jtfZsNJMlC(0L, 1, this.f11880RSAaYb, 0, null);
        this.f11880RSAaYb = 0;
    }
}
