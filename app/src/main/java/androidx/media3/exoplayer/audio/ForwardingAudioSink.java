package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.analytics.PlayerId;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ForwardingAudioSink implements AudioSink {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AudioSink f9644zyhKqkFVOX;

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        this.f9644zyhKqkFVOX.flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.f9644zyhKqkFVOX.pause();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        this.f9644zyhKqkFVOX.reset();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f9644zyhKqkFVOX.setPreferredDevice(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9830EcrQTnpuWeUzy() {
        return this.f9644zyhKqkFVOX.mo9830EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo9831DjtfZs() {
        return this.f9644zyhKqkFVOX.mo9831DjtfZs();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo9832RSAaYb() {
        return this.f9644zyhKqkFVOX.mo9832RSAaYb();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public AudioOffloadSupport mo9833fZsNJMl(Format format) {
        return this.f9644zyhKqkFVOX.mo9833fZsNJMl(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo9834EcrQTnpuWeU(int i) {
        this.f9644zyhKqkFVOX.mo9834EcrQTnpuWeU(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9835lCixm(AudioAttributes audioAttributes) {
        this.f9644zyhKqkFVOX.mo9835lCixm(audioAttributes);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo9836VOXoBRSAa(Clock clock) {
        this.f9644zyhKqkFVOX.mo9836VOXoBRSAa(clock);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo9837lCixm() {
        this.f9644zyhKqkFVOX.mo9837lCixm();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public int mo9838sNJMlCixm(Format format) {
        return this.f9644zyhKqkFVOX.mo9838sNJMlCixm(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo9839DjtfZsNJMl(PlayerId playerId) {
        this.f9644zyhKqkFVOX.mo9839DjtfZsNJMl(playerId);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo9840RSAaYbLdHgwGP(AudioSink.Listener listener) {
        this.f9644zyhKqkFVOX.mo9840RSAaYbLdHgwGP(listener);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo9841qkFVOXoB(int i) {
        this.f9644zyhKqkFVOX.mo9841qkFVOXoB(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo9842ixm(long j) {
        this.f9644zyhKqkFVOX.mo9842ixm(j);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo9843ixm() {
        this.f9644zyhKqkFVOX.mo9843ixm();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo9844EcrQTnpuWeUz(AuxEffectInfo auxEffectInfo) {
        this.f9644zyhKqkFVOX.mo9844EcrQTnpuWeUz(auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo9845puWeUzyhK(Format format, int i, int[] iArr) {
        this.f9644zyhKqkFVOX.mo9845puWeUzyhK(format, i, iArr);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo9846zyhKqkFVOX(Format format) {
        return this.f9644zyhKqkFVOX.mo9846zyhKqkFVOX(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo9847YbLdHgwGPDjtfZsN() {
        this.f9644zyhKqkFVOX.mo9847YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo9848zyhKq(int i, int i2) {
        this.f9644zyhKqkFVOX.mo9848zyhKq(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public boolean mo9849AaYbLdHgwGPDjtfZ(ByteBuffer byteBuffer, long j, int i) {
        return this.f9644zyhKqkFVOX.mo9849AaYbLdHgwGPDjtfZ(byteBuffer, j, i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9850jtfZsNJMlC(float f) {
        this.f9644zyhKqkFVOX.mo9850jtfZsNJMlC(f);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo9851xm() {
        this.f9644zyhKqkFVOX.mo9851xm();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9852qkFVOXoBRSAaY() {
        this.f9644zyhKqkFVOX.mo9852qkFVOXoBRSAaY();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo9853OXoBRSAaYbL() {
        this.f9644zyhKqkFVOX.mo9853OXoBRSAaYbL();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public long mo9854zyhKqkFVOX(boolean z) {
        return this.f9644zyhKqkFVOX.mo9854zyhKqkFVOX(z);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo9855oBRSAaY(PlaybackParameters playbackParameters) {
        this.f9644zyhKqkFVOX.mo9855oBRSAaY(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo9856hKqkFVOX(boolean z) {
        this.f9644zyhKqkFVOX.mo9856hKqkFVOX(z);
    }
}
