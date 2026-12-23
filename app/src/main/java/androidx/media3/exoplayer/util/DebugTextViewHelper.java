package androidx.media3.exoplayer.util;

import android.widget.TextView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayer;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1247tc;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class DebugTextViewHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TextView f11288EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Updater f11289ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ExoPlayer f11290zyhKqkFVOX;

    public final class Updater implements Player.Listener, Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ DebugTextViewHelper f11291hKqkFVOX;

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            AbstractC1247tc.m21438zyhKqkFVOX(this, audioAttributes);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            AbstractC1247tc.m21435ixm(this, commands);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onCues(CueGroup cueGroup) {
            AbstractC1247tc.m21417RSAaYb(this, cueGroup);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            AbstractC1247tc.m21443jtfZsNJMlC(this, deviceInfo);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            AbstractC1247tc.m21445qkFVOXoBRSAaY(this, i, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            AbstractC1247tc.m21437puWeUzyhK(this, player, events);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            AbstractC1247tc.m21420lCixm(this, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            AbstractC1247tc.m21418fZsNJMl(this, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onLoadingChanged(boolean z) {
            AbstractC1247tc.m21439YbLdHgwGPDjtfZsN(this, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            AbstractC1247tc.m21415DjtfZs(this, j);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            AbstractC1247tc.m21432qkFVOXoB(this, mediaItem, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC1247tc.m21441zyhKq(this, mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMetadata(Metadata metadata) {
            AbstractC1247tc.m21431RSAaYbLdHgwGP(this, metadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            this.f11291hKqkFVOX.m11638lCixm();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC1247tc.m21447zyhKqkFVOX(this, playbackParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackStateChanged(int i) {
            this.f11291hKqkFVOX.m11638lCixm();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            AbstractC1247tc.m21430DjtfZsNJMl(this, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            AbstractC1247tc.m21434ixm(this, playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            AbstractC1247tc.m21426lCixm(this, playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            AbstractC1247tc.m21444xm(this, z, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC1247tc.m21429sNJMlCixm(this, mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            AbstractC1247tc.m21442AaYbLdHgwGPDjtfZ(this, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onRenderedFirstFrame() {
            AbstractC1247tc.m21436EcrQTnpuWeUz(this);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            AbstractC1247tc.m21422VOXoBRSAa(this, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSeekBackIncrementChanged(long j) {
            AbstractC1247tc.m21423RSAaY(this, j);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            AbstractC1247tc.m21440LdHgwGPDjtfZsNJM(this, j);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            AbstractC1247tc.m21449jtfZsNJMlC(this, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            AbstractC1247tc.m21425zyhKqkFVO(this, z);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            AbstractC1247tc.m21416lCixm(this, i, i2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
            AbstractC1247tc.m21428ZsNJMlCixm(this, timeline, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            AbstractC1247tc.m21421EcrQTnpuWeU(this, trackSelectionParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            AbstractC1247tc.m21433Cixm(this, tracks);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC1247tc.m21424XoBRSAaYbLdHgw(this, videoSize);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f) {
            AbstractC1247tc.m21427eUzyhK(this, f);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11291hKqkFVOX.m11638lCixm();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onCues(List list) {
            AbstractC1247tc.m21448oBRSAaY(this, list);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            this.f11291hKqkFVOX.m11638lCixm();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m11634EcrQTnpuWeUzy(ColorInfo colorInfo) {
        if (colorInfo == null || !colorInfo.m7354lCixm()) {
            return "";
        }
        return " colr:" + colorInfo.m7355qkFVOXoB();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m11635RSAaYb(DecoderCounters decoderCounters) {
        if (decoderCounters == null) {
            return "";
        }
        decoderCounters.m8902ixm();
        return " sib:" + decoderCounters.f8723RSAaYb + " sb:" + decoderCounters.f8730jtfZsNJMlC + " rb:" + decoderCounters.f8732oBRSAaY + " db:" + decoderCounters.f8731qkFVOXoBRSAaY + " mcdb:" + decoderCounters.f8725lCixm + " dk:" + decoderCounters.f8724fZsNJMl;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m11636qkFVOXoBRSAaY(long j, int i) {
        return i == 0 ? "N/A" : String.valueOf((long) (j / ((double) i)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m11637oBRSAaY(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m11638lCixm() {
        this.f11288EcrQTnpuWeUzy.setText(m11639ixm());
        this.f11288EcrQTnpuWeUzy.removeCallbacks(this.f11289ixm);
        this.f11288EcrQTnpuWeUzy.postDelayed(this.f11289ixm, 1000L);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String m11639ixm() {
        return m11642jtfZsNJMlC() + m11640puWeUzyhK() + m11641zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String m11640puWeUzyhK() {
        Format formatMo8979RSAaY = this.f11290zyhKqkFVOX.mo8979RSAaY();
        VideoSize videoSizeMo7488RSAaYbLdHgwGP = this.f11290zyhKqkFVOX.mo7488RSAaYbLdHgwGP();
        DecoderCounters decoderCountersMo8982zyhKqkFVOX = this.f11290zyhKqkFVOX.mo8982zyhKqkFVOX();
        if (formatMo8979RSAaY == null || decoderCountersMo8982zyhKqkFVOX == null) {
            return "";
        }
        return "\n" + formatMo8979RSAaY.f7273zyhKq + "(id:" + formatMo8979RSAaY.f7270zyhKqkFVOX + " r:" + videoSizeMo7488RSAaYbLdHgwGP.f7968zyhKqkFVOX + "x" + videoSizeMo7488RSAaYbLdHgwGP.f7965EcrQTnpuWeUzy + m11634EcrQTnpuWeUzy(formatMo8979RSAaY.f7253VOXoBRSAa) + m11637oBRSAaY(videoSizeMo7488RSAaYbLdHgwGP.f7966RSAaYb) + m11635RSAaYb(decoderCountersMo8982zyhKqkFVOX) + " vfpo: " + m11636qkFVOXoBRSAaY(decoderCountersMo8982zyhKqkFVOX.f8729YbLdHgwGPDjtfZsN, decoderCountersMo8982zyhKqkFVOX.f8722DjtfZs) + ")";
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String m11641zyhKqkFVOX() {
        Format formatMo8977EcrQTnpuWeUzy = this.f11290zyhKqkFVOX.mo8977EcrQTnpuWeUzy();
        DecoderCounters decoderCountersMo8978OXoBRS = this.f11290zyhKqkFVOX.mo8978OXoBRS();
        if (formatMo8977EcrQTnpuWeUzy == null || decoderCountersMo8978OXoBRS == null) {
            return "";
        }
        return "\n" + formatMo8977EcrQTnpuWeUzy.f7273zyhKq + "(id:" + formatMo8977EcrQTnpuWeUzy.f7270zyhKqkFVOX + " hz:" + formatMo8977EcrQTnpuWeUzy.f7272LdHgwGPDjtfZsNJM + " ch:" + formatMo8977EcrQTnpuWeUzy.f7254RSAaY + m11635RSAaYb(decoderCountersMo8978OXoBRS) + ")";
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String m11642jtfZsNJMlC() {
        String str;
        int iMo7482VOXoBRSAa = this.f11290zyhKqkFVOX.mo7482VOXoBRSAa();
        if (iMo7482VOXoBRSAa == 1) {
            str = "idle";
        } else if (iMo7482VOXoBRSAa == 2) {
            str = "buffering";
        } else if (iMo7482VOXoBRSAa != 3) {
            str = iMo7482VOXoBRSAa != 4 ? AppLovinMediationProvider.UNKNOWN : "ended";
        } else {
            str = "ready";
        }
        return String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.f11290zyhKqkFVOX.mo7491YbLdHgwGPDjtfZsN()), str, Integer.valueOf(this.f11290zyhKqkFVOX.mo7485ZsNJMlCixm()));
    }
}
