package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.text.CueGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ForwardingPlayer implements Player {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Player f7319zyhKqkFVOX;

    public static final class ForwardingListener implements Player.Listener {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Player.Listener f7320EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final ForwardingPlayer f7321hKqkFVOX;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingListener)) {
                return false;
            }
            ForwardingListener forwardingListener = (ForwardingListener) obj;
            if (this.f7321hKqkFVOX.equals(forwardingListener.f7321hKqkFVOX)) {
                return this.f7320EcrQTnpuWeUz.equals(forwardingListener.f7320EcrQTnpuWeUz);
            }
            return false;
        }

        public int hashCode() {
            return (this.f7321hKqkFVOX.hashCode() * 31) + this.f7320EcrQTnpuWeUz.hashCode();
        }

        @Override // androidx.media3.common.Player.Listener
        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            this.f7320EcrQTnpuWeUz.onAudioAttributesChanged(audioAttributes);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onAvailableCommandsChanged(Player.Commands commands) {
            this.f7320EcrQTnpuWeUz.onAvailableCommandsChanged(commands);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onCues(List list) {
            this.f7320EcrQTnpuWeUz.onCues(list);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            this.f7320EcrQTnpuWeUz.onDeviceInfoChanged(deviceInfo);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onDeviceVolumeChanged(int i, boolean z) {
            this.f7320EcrQTnpuWeUz.onDeviceVolumeChanged(i, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onEvents(Player player, Player.Events events) {
            this.f7320EcrQTnpuWeUz.onEvents(this.f7321hKqkFVOX, events);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsLoadingChanged(boolean z) {
            this.f7320EcrQTnpuWeUz.onIsLoadingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsPlayingChanged(boolean z) {
            this.f7320EcrQTnpuWeUz.onIsPlayingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onLoadingChanged(boolean z) {
            this.f7320EcrQTnpuWeUz.onIsLoadingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMaxSeekToPreviousPositionChanged(long j) {
            this.f7320EcrQTnpuWeUz.onMaxSeekToPreviousPositionChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMediaItemTransition(MediaItem mediaItem, int i) {
            this.f7320EcrQTnpuWeUz.onMediaItemTransition(mediaItem, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            this.f7320EcrQTnpuWeUz.onMediaMetadataChanged(mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMetadata(Metadata metadata) {
            this.f7320EcrQTnpuWeUz.onMetadata(metadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            this.f7320EcrQTnpuWeUz.onPlayWhenReadyChanged(z, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            this.f7320EcrQTnpuWeUz.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackStateChanged(int i) {
            this.f7320EcrQTnpuWeUz.onPlaybackStateChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackSuppressionReasonChanged(int i) {
            this.f7320EcrQTnpuWeUz.onPlaybackSuppressionReasonChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayerError(PlaybackException playbackException) {
            this.f7320EcrQTnpuWeUz.onPlayerError(playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayerErrorChanged(PlaybackException playbackException) {
            this.f7320EcrQTnpuWeUz.onPlayerErrorChanged(playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayerStateChanged(boolean z, int i) {
            this.f7320EcrQTnpuWeUz.onPlayerStateChanged(z, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            this.f7320EcrQTnpuWeUz.onPlaylistMetadataChanged(mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(int i) {
            this.f7320EcrQTnpuWeUz.onPositionDiscontinuity(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onRenderedFirstFrame() {
            this.f7320EcrQTnpuWeUz.onRenderedFirstFrame();
        }

        @Override // androidx.media3.common.Player.Listener
        public void onRepeatModeChanged(int i) {
            this.f7320EcrQTnpuWeUz.onRepeatModeChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSeekBackIncrementChanged(long j) {
            this.f7320EcrQTnpuWeUz.onSeekBackIncrementChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSeekForwardIncrementChanged(long j) {
            this.f7320EcrQTnpuWeUz.onSeekForwardIncrementChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onShuffleModeEnabledChanged(boolean z) {
            this.f7320EcrQTnpuWeUz.onShuffleModeEnabledChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSkipSilenceEnabledChanged(boolean z) {
            this.f7320EcrQTnpuWeUz.onSkipSilenceEnabledChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSurfaceSizeChanged(int i, int i2) {
            this.f7320EcrQTnpuWeUz.onSurfaceSizeChanged(i, i2);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTimelineChanged(Timeline timeline, int i) {
            this.f7320EcrQTnpuWeUz.onTimelineChanged(timeline, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            this.f7320EcrQTnpuWeUz.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTracksChanged(Tracks tracks) {
            this.f7320EcrQTnpuWeUz.onTracksChanged(tracks);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onVideoSizeChanged(VideoSize videoSize) {
            this.f7320EcrQTnpuWeUz.onVideoSizeChanged(videoSize);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onVolumeChanged(float f) {
            this.f7320EcrQTnpuWeUz.onVolumeChanged(f);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onCues(CueGroup cueGroup) {
            this.f7320EcrQTnpuWeUz.onCues(cueGroup);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            this.f7320EcrQTnpuWeUz.onPositionDiscontinuity(positionInfo, positionInfo2, i);
        }
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        return this.f7319zyhKqkFVOX.getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        return this.f7319zyhKqkFVOX.getDuration();
    }

    @Override // androidx.media3.common.Player
    public boolean isPlaying() {
        return this.f7319zyhKqkFVOX.isPlaying();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int mo7478lCixm() {
        return this.f7319zyhKqkFVOX.mo7478lCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public PlaybackParameters mo7479RSAaYb() {
        return this.f7319zyhKqkFVOX.mo7479RSAaYb();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long mo7480fZsNJMl() {
        return this.f7319zyhKqkFVOX.mo7480fZsNJMl();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public boolean mo7332xb13f1487() {
        return this.f7319zyhKqkFVOX.mo7332xb13f1487();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public boolean mo7333EcrQTnpuWeU() {
        return this.f7319zyhKqkFVOX.mo7333EcrQTnpuWeU();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean mo7481lCixm() {
        return this.f7319zyhKqkFVOX.mo7481lCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public boolean mo7335EcrQTnpuWeU() {
        return this.f7319zyhKqkFVOX.mo7335EcrQTnpuWeU();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int mo7482VOXoBRSAa() {
        return this.f7319zyhKqkFVOX.mo7482VOXoBRSAa();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int mo7483XoBRSAaYbLdHgw() {
        return this.f7319zyhKqkFVOX.mo7483XoBRSAaYbLdHgw();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public PlaybackException mo7484lCixm() {
        return this.f7319zyhKqkFVOX.mo7484lCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int mo7485ZsNJMlCixm() {
        return this.f7319zyhKqkFVOX.mo7485ZsNJMlCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public long mo7486sNJMlCixm() {
        return this.f7319zyhKqkFVOX.mo7486sNJMlCixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Timeline mo7487OXoBRSAa() {
        return this.f7319zyhKqkFVOX.mo7487OXoBRSAa();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public VideoSize mo7488RSAaYbLdHgwGP() {
        return this.f7319zyhKqkFVOX.mo7488RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void mo7489ixm() {
        this.f7319zyhKqkFVOX.mo7489ixm();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void mo7490puWeUzyhK(Surface surface) {
        this.f7319zyhKqkFVOX.mo7490puWeUzyhK(surface);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo7491YbLdHgwGPDjtfZsN() {
        return this.f7319zyhKqkFVOX.mo7491YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Tracks mo7492LdHgwGPDjtfZsNJM() {
        return this.f7319zyhKqkFVOX.mo7492LdHgwGPDjtfZsNJM();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int mo7493zyhKq() {
        return this.f7319zyhKqkFVOX.mo7493zyhKq();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo7494jtfZsNJMlC(float f) {
        this.f7319zyhKqkFVOX.mo7494jtfZsNJMlC(f);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int mo7495zyhKqkFVOX() {
        return this.f7319zyhKqkFVOX.mo7495zyhKqkFVOX();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public boolean mo7344jtfZsNJMlC() {
        return this.f7319zyhKqkFVOX.mo7344jtfZsNJMlC();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public boolean mo7345hKqkFVOX() {
        return this.f7319zyhKqkFVOX.mo7345hKqkFVOX();
    }
}
