package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;

/* JADX INFO: loaded from: classes.dex */
final class DefaultMediaClock implements MediaClock {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Renderer f8785VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MediaClock f8786RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final PlaybackParametersListener f8787EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f8788LdHgwGPDjtfZsNJM = true;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f8789jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final StandaloneMediaClock f8790hKqkFVOX;

    public interface PlaybackParametersListener {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    public DefaultMediaClock(PlaybackParametersListener playbackParametersListener, Clock clock) {
        this.f8787EcrQTnpuWeUz = playbackParametersListener;
        this.f8790hKqkFVOX = new StandaloneMediaClock(clock);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m8930EcrQTnpuWeUzy(Renderer renderer) throws ExoPlaybackException {
        MediaClock mediaClock;
        MediaClock mediaClockMo8872ZsNJMlCixm = renderer.mo8872ZsNJMlCixm();
        if (mediaClockMo8872ZsNJMlCixm == null || mediaClockMo8872ZsNJMlCixm == (mediaClock = this.f8786RSAaY)) {
            return;
        }
        if (mediaClock != null) {
            throw ExoPlaybackException.m8973jtfZsNJMlC(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f8786RSAaY = mediaClockMo8872ZsNJMlCixm;
        this.f8785VOXoBRSAa = renderer;
        mediaClockMo8872ZsNJMlCixm.mo8941oBRSAaY(this.f8790hKqkFVOX.mo8931RSAaYb());
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public PlaybackParameters mo8931RSAaYb() {
        MediaClock mediaClock = this.f8786RSAaY;
        return mediaClock != null ? mediaClock.mo8931RSAaYb() : this.f8790hKqkFVOX.mo8931RSAaYb();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m8932fZsNJMl(boolean z) {
        if (m8939jtfZsNJMlC(z)) {
            this.f8788LdHgwGPDjtfZsNJM = true;
            if (this.f8789jtfZsNJMlC) {
                this.f8790hKqkFVOX.m9465EcrQTnpuWeUzy();
                return;
            }
            return;
        }
        MediaClock mediaClock = (MediaClock) Assertions.m8066oBRSAaY(this.f8786RSAaY);
        long jMo8935ixm = mediaClock.mo8935ixm();
        if (this.f8788LdHgwGPDjtfZsNJM) {
            if (jMo8935ixm < this.f8790hKqkFVOX.mo8935ixm()) {
                this.f8790hKqkFVOX.m9466ixm();
                return;
            } else {
                this.f8788LdHgwGPDjtfZsNJM = false;
                if (this.f8789jtfZsNJMlC) {
                    this.f8790hKqkFVOX.m9465EcrQTnpuWeUzy();
                }
            }
        }
        this.f8790hKqkFVOX.m9467zyhKqkFVOX(jMo8935ixm);
        PlaybackParameters playbackParametersMo8931RSAaYb = mediaClock.mo8931RSAaYb();
        if (playbackParametersMo8931RSAaYb.equals(this.f8790hKqkFVOX.mo8931RSAaYb())) {
            return;
        }
        this.f8790hKqkFVOX.mo8941oBRSAaY(playbackParametersMo8931RSAaYb);
        this.f8787EcrQTnpuWeUz.onPlaybackParametersChanged(playbackParametersMo8931RSAaYb);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long m8933lCixm(boolean z) {
        m8932fZsNJMl(z);
        return mo8935ixm();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean mo8934sNJMlCixm() {
        return this.f8788LdHgwGPDjtfZsNJM ? this.f8790hKqkFVOX.mo8934sNJMlCixm() : ((MediaClock) Assertions.m8066oBRSAaY(this.f8786RSAaY)).mo8934sNJMlCixm();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long mo8935ixm() {
        return this.f8788LdHgwGPDjtfZsNJM ? this.f8790hKqkFVOX.mo8935ixm() : ((MediaClock) Assertions.m8066oBRSAaY(this.f8786RSAaY)).mo8935ixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8936ixm(long j) {
        this.f8790hKqkFVOX.m9467zyhKqkFVOX(j);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m8937puWeUzyhK() {
        this.f8789jtfZsNJMlC = false;
        this.f8790hKqkFVOX.m9466ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m8938zyhKqkFVOX(Renderer renderer) {
        if (renderer == this.f8785VOXoBRSAa) {
            this.f8786RSAaY = null;
            this.f8785VOXoBRSAa = null;
            this.f8788LdHgwGPDjtfZsNJM = true;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m8939jtfZsNJMlC(boolean z) {
        Renderer renderer = this.f8785VOXoBRSAa;
        if (renderer == null || renderer.mo9418EcrQTnpuWeUzy()) {
            return true;
        }
        if (z && this.f8785VOXoBRSAa.getState() != 2) {
            return true;
        }
        if (this.f8785VOXoBRSAa.isReady()) {
            return false;
        }
        return z || this.f8785VOXoBRSAa.mo8855DjtfZs();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m8940qkFVOXoBRSAaY() {
        this.f8789jtfZsNJMlC = true;
        this.f8790hKqkFVOX.m9465EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo8941oBRSAaY(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.f8786RSAaY;
        if (mediaClock != null) {
            mediaClock.mo8941oBRSAaY(playbackParameters);
            playbackParameters = this.f8786RSAaY.mo8931RSAaYb();
        }
        this.f8790hKqkFVOX.mo8941oBRSAaY(playbackParameters);
    }
}
