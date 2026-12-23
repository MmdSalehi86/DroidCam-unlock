package androidx.media3.extractor.avif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AvifExtractor implements Extractor {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f11989zyhKqkFVOX = new ParsableByteArray(4);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SingleSampleExtractor f11988EcrQTnpuWeUzy = new SingleSampleExtractor(-1, -1, "image/avif");

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m12275RSAaYb(ExtractorInput extractorInput, int i) {
        this.f11989zyhKqkFVOX.m8251sNJMlCixm(4);
        extractorInput.mo12092zyhKq(this.f11989zyhKqkFVOX.m8269oBRSAaY(), 0, 4);
        return this.f11989zyhKqkFVOX.m8239XoBRSAaYbLdHgw() == ((long) i);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        return this.f11988EcrQTnpuWeUzy.mo10892fZsNJMl(extractorInput, positionHolder);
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
        this.f11988EcrQTnpuWeUzy.mo10895puWeUzyhK(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f11988EcrQTnpuWeUzy.mo10896zyhKqkFVOX(j, j2);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        extractorInput.mo12094qkFVOXoBRSAaY(4);
        return m12275RSAaYb(extractorInput, 1718909296) && m12275RSAaYb(extractorInput, 1635150182);
    }
}
