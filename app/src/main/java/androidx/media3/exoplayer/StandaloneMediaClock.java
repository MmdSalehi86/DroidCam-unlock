package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0918m6;

/* JADX INFO: loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f9180VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f9181RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f9182EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public PlaybackParameters f9183LdHgwGPDjtfZsNJM = PlaybackParameters.f7622RSAaYb;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Clock f9184hKqkFVOX;

    public StandaloneMediaClock(Clock clock) {
        this.f9184hKqkFVOX = clock;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m9465EcrQTnpuWeUzy() {
        if (this.f9182EcrQTnpuWeUz) {
            return;
        }
        this.f9181RSAaY = this.f9184hKqkFVOX.mo8075EcrQTnpuWeUzy();
        this.f9182EcrQTnpuWeUz = true;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo8931RSAaYb() {
        return this.f9183LdHgwGPDjtfZsNJM;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public /* synthetic */ boolean mo8934sNJMlCixm() {
        return AbstractC0918m6.m20750zyhKqkFVOX(this);
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public long mo8935ixm() {
        long j = this.f9180VOXoBRSAa;
        if (!this.f9182EcrQTnpuWeUz) {
            return j;
        }
        long jMo8075EcrQTnpuWeUzy = this.f9184hKqkFVOX.mo8075EcrQTnpuWeUzy() - this.f9181RSAaY;
        PlaybackParameters playbackParameters = this.f9183LdHgwGPDjtfZsNJM;
        return j + (playbackParameters.f7627zyhKqkFVOX == 1.0f ? Util.m8364zyhKq(jMo8075EcrQTnpuWeUzy) : playbackParameters.m7666zyhKqkFVOX(jMo8075EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m9466ixm() {
        if (this.f9182EcrQTnpuWeUz) {
            m9467zyhKqkFVOX(mo8935ixm());
            this.f9182EcrQTnpuWeUz = false;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m9467zyhKqkFVOX(long j) {
        this.f9180VOXoBRSAa = j;
        if (this.f9182EcrQTnpuWeUz) {
            this.f9181RSAaY = this.f9184hKqkFVOX.mo8075EcrQTnpuWeUzy();
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo8941oBRSAaY(PlaybackParameters playbackParameters) {
        if (this.f9182EcrQTnpuWeUz) {
            m9467zyhKqkFVOX(mo8935ixm());
        }
        this.f9183LdHgwGPDjtfZsNJM = playbackParameters;
    }
}
