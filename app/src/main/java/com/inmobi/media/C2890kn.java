package com.inmobi.media;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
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
import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.AbstractC1247tc;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2890kn implements Player.Listener {
    public final /* synthetic */ C2502rQTnpuWeU a;
    public final /* synthetic */ P2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC3213x9 d;
    public final /* synthetic */ ExoPlayer e;

    public C2890kn(C2502rQTnpuWeU c2502rQTnpuWeU, P2 p2, String str, InterfaceC3213x9 interfaceC3213x9, ExoPlayer exoPlayer) {
        this.a = c2502rQTnpuWeU;
        this.b = p2;
        this.c = str;
        this.d = interfaceC3213x9;
        this.e = exoPlayer;
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        AbstractC1247tc.m21438zyhKqkFVOX(this, audioAttributes);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
        AbstractC1247tc.m21414EcrQTnpuWeUzy(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        AbstractC1247tc.m21435ixm(this, commands);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onCues(CueGroup cueGroup) {
        AbstractC1247tc.m21417RSAaYb(this, cueGroup);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        AbstractC1247tc.m21443jtfZsNJMlC(this, deviceInfo);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        AbstractC1247tc.m21445qkFVOXoBRSAaY(this, i, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onEvents(Player player, Player.Events events) {
        AbstractC1247tc.m21437puWeUzyhK(this, player, events);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        AbstractC1247tc.m21420lCixm(this, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        AbstractC1247tc.m21418fZsNJMl(this, z);
    }

    @Override // androidx.media3.common.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
        AbstractC1247tc.m21439YbLdHgwGPDjtfZsN(this, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        AbstractC1247tc.m21415DjtfZs(this, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
        AbstractC1247tc.m21432qkFVOXoB(this, mediaItem, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC1247tc.m21441zyhKq(this, mediaMetadata);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
        AbstractC1247tc.m21431RSAaYbLdHgwGP(this, metadata);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        AbstractC1247tc.m21419EcrQTnpuWeU(this, z, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        AbstractC1247tc.m21447zyhKqkFVOX(this, playbackParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i) {
        if (i == 3) {
            if (this.a.m25894eUzyhK()) {
                int iA = this.b.a(this.c);
                InterfaceC3213x9 interfaceC3213x9 = this.d;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("VideoLoaderHelper", "Media loaded successfully from URL with cache progress: " + iA);
                }
                X4.a(this.a, new C2953n8(iA, this.e.getDuration(), this.c));
            }
            this.e.mo7667zyhKqkFVO(this);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        AbstractC1247tc.m21430DjtfZsNJMl(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(playbackException, "error");
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("VideoLoaderHelper", "Failed to load URL (" + this.c + "): " + playbackException.getMessage());
        }
        if (this.a.m25894eUzyhK()) {
            X4.a(this.a, new C2875k8(Zm.NETWORK));
        }
        this.e.mo7667zyhKqkFVO(this);
        this.e.stop();
        this.e.mo7331DjtfZs();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        AbstractC1247tc.m21426lCixm(this, playbackException);
    }

    @Override // androidx.media3.common.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        AbstractC1247tc.m21444xm(this, z, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC1247tc.m21429sNJMlCixm(this, mediaMetadata);
    }

    @Override // androidx.media3.common.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
        AbstractC1247tc.m21442AaYbLdHgwGPDjtfZ(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        AbstractC1247tc.m21436EcrQTnpuWeUz(this);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
        AbstractC1247tc.m21422VOXoBRSAa(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
        AbstractC1247tc.m21423RSAaY(this, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        AbstractC1247tc.m21440LdHgwGPDjtfZsNJM(this, j);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        AbstractC1247tc.m21449jtfZsNJMlC(this, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        AbstractC1247tc.m21425zyhKqkFVO(this, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        AbstractC1247tc.m21416lCixm(this, i, i2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
        AbstractC1247tc.m21428ZsNJMlCixm(this, timeline, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        AbstractC1247tc.m21421EcrQTnpuWeU(this, trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onTracksChanged(Tracks tracks) {
        AbstractC1247tc.m21433Cixm(this, tracks);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        AbstractC1247tc.m21424XoBRSAaYbLdHgw(this, videoSize);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
        AbstractC1247tc.m21427eUzyhK(this, f);
    }

    @Override // androidx.media3.common.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        AbstractC1247tc.m21448oBRSAaY(this, list);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        AbstractC1247tc.m21450hKqkFVOX(this, positionInfo, positionInfo2, i);
    }
}
