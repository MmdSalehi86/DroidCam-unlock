package androidx.media3.exoplayer;

import android.view.Surface;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ExoPlayerImpl f9178EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ConditionVariable f9179ixm;

    @Deprecated
    public static final class Builder {
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.getDuration();
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.stop();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Format mo8977EcrQTnpuWeUzy() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo8977EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public int mo7478lCixm() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7478lCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo7479RSAaYb() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7479RSAaYb();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public long mo7480fZsNJMl() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7480fZsNJMl();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public DecoderCounters mo8978OXoBRS() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo8978OXoBRS();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public boolean mo7481lCixm() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7481lCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public int mo7482VOXoBRSAa() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7482VOXoBRSAa();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public Format mo8979RSAaY() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo8979RSAaY();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public int mo7483XoBRSAaYbLdHgw() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7483XoBRSAaYbLdHgw();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public void mo7667zyhKqkFVO(Player.Listener listener) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7667zyhKqkFVO(listener);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public int mo7668eUzyhK() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7668eUzyhK();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public int mo7485ZsNJMlCixm() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7485ZsNJMlCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public long mo7486sNJMlCixm() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7486sNJMlCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo7669DjtfZsNJMl(int i, int i2) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7669DjtfZsNJMl(i, i2);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public Timeline mo7487OXoBRSAa() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7487OXoBRSAa();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public VideoSize mo7488RSAaYbLdHgwGP() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7488RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public void mo7670Cixm(Player.Listener listener) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7670Cixm(listener);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo7489ixm() {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7489ixm();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8980ixm() {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo8980ixm();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo8981EcrQTnpuWeUz(MediaSource mediaSource) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo8981EcrQTnpuWeUz(mediaSource);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public boolean mo7671YbLdHgw() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7671YbLdHgw();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo7490puWeUzyhK(Surface surface) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7490puWeUzyhK(surface);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public DecoderCounters mo8982zyhKqkFVOX() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo8982zyhKqkFVOX();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo7491YbLdHgwGPDjtfZsN() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7491YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public Tracks mo7492LdHgwGPDjtfZsNJM() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7492LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m9463ixm() {
        this.f9179ixm.m8091ixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public int mo7493zyhKq() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7493zyhKq();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public long mo7672AaYbLdHgwGPDjtfZ() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7672AaYbLdHgwGPDjtfZ();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo7494jtfZsNJMlC(float f) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7494jtfZsNJMlC(f);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo7673xm(boolean z) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7673xm(z);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public int mo7495zyhKqkFVOX() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7495zyhKqkFVOX();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7674oBRSAaY() {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7674oBRSAaY();
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo7343Cixm(int i, long j, int i2, boolean z) {
        m9463ixm();
        this.f9178EcrQTnpuWeUzy.mo7343Cixm(i, j, i2, z);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ExoPlaybackException mo7484lCixm() {
        m9463ixm();
        return this.f9178EcrQTnpuWeUzy.mo7484lCixm();
    }
}
