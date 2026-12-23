package com.inmobi.media;

import androidx.media3.common.AudioAttributes;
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
import com.dev47apps.obsdroidcam.AbstractC1247tc;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class N7 implements Player.Listener {
    public final /* synthetic */ V7 a;

    public N7(V7 v7) {
        this.a = v7;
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
    public final void onIsLoadingChanged(boolean z) {
        AbstractC1247tc.m21420lCixm(this, z);
        if (z) {
            this.a.o.setVisibility(0);
        } else {
            this.a.o.setVisibility(8);
        }
        if (this.a.p.mo7482VOXoBRSAa() == 3 && this.a.p.mo7338qkFVOXoB() == 100) {
            this.a.a(C2720e8.a);
        }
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
        AbstractC1247tc.m21446OXoBRSAaYbL(this, i);
        if (i == 4) {
            InterfaceC3213x9 interfaceC3213x9 = this.a.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "Playback ended");
            }
            C6 c6 = this.a.x;
            if (c6.g != 2) {
                c6.g = 2;
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c6.b, C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB(), null, new C3236y6(c6, c6.a.getDuration(), null), 2, null);
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        AbstractC1247tc.m21430DjtfZsNJMl(this, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(playbackException, "error");
        InterfaceC3213x9 interfaceC3213x9 = this.a.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("HtmlMediaPlayer", "Playback error: " + playbackException.m7664zyhKqkFVOX(), playbackException);
        }
        this.a.l.set(Jg.STATE_ERROR);
        V7 v7 = this.a;
        int i = playbackException.f7621hKqkFVOX;
        String strM7664zyhKqkFVOX = playbackException.m7664zyhKqkFVOX();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strM7664zyhKqkFVOX, "getErrorCodeName(...)");
        v7.a(new C3031q8(strM7664zyhKqkFVOX));
        this.a.f();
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
    public final void onVideoSizeChanged(VideoSize videoSize) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoSize, "videoSize");
        InterfaceC3213x9 interfaceC3213x9 = this.a.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "onVideoSizeChanged: width=" + videoSize.f7968zyhKqkFVOX + ", height=" + videoSize.f7965EcrQTnpuWeUzy + ", ratio=" + videoSize.f7966RSAaYb);
        }
        this.a.i = (int) (videoSize.f7968zyhKqkFVOX * videoSize.f7966RSAaYb);
        this.a.j = videoSize.f7965EcrQTnpuWeUzy;
        V7 v7 = this.a;
        K1 k1 = v7.n;
        int i = v7.i;
        int i2 = this.a.j;
        k1.getClass();
        if (i > 0 && i2 > 0) {
            k1.a = i / i2;
            k1.requestLayout();
        }
        this.a.z.d.a(videoSize.f7968zyhKqkFVOX, videoSize.f7965EcrQTnpuWeUzy);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(float f) {
        AbstractC1247tc.m21427eUzyhK(this, f);
        if (f == 0.0f || f == 1.0f) {
            return;
        }
        V7 v7 = this.a;
        boolean z = v7.y.e;
        v7.a(new C3176vo());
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

    @Override // androidx.media3.common.Player.Listener
    public final void onTracksChanged(Tracks tracks) {
        Object obj;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tracks, dlDaqGe.qjPfewpxNsoQ);
        TnpuWeUzyhK tnpuWeUzyhKM7924zyhKqkFVOX = tracks.m7924zyhKqkFVOX();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(tnpuWeUzyhKM7924zyhKqkFVOX, "getGroups(...)");
        int size = tnpuWeUzyhKM7924zyhKqkFVOX.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = tnpuWeUzyhKM7924zyhKqkFVOX.get(i);
                i++;
            }
        } while (((Tracks.Group) obj).m7926RSAaYb() != 2);
        Tracks.Group group = (Tracks.Group) obj;
        if (group != null) {
            V7 v7 = this.a;
            int i2 = group.m7928zyhKqkFVOX().f7842zyhKqkFVOX;
            for (int i3 = 0; i3 < i2; i3++) {
                Format formatM7881zyhKqkFVOX = group.m7928zyhKqkFVOX().m7881zyhKqkFVOX(i3);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(formatM7881zyhKqkFVOX, "getFormat(...)");
                InterfaceC3213x9 interfaceC3213x9 = v7.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).b("HtmlMediaPlayer", "Metadata loaded: " + formatM7881zyhKqkFVOX.f7266ixm + "x" + formatM7881zyhKqkFVOX.f7257lCixm + ", " + formatM7881zyhKqkFVOX.f7273zyhKq);
                }
                v7.a(C3005p8.a);
            }
        }
    }
}
