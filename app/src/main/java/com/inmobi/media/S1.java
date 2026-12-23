package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class S1 {
    public final boolean a;
    public final int b;
    public final int c;
    public final C2905lc d;
    public final int e;

    public S1(VideoExperience videoExperience, AdConfig.VideoPlayerAudioConfig videoPlayerAudioConfig) {
        C2905lc c2905lc;
        C2905lc c2905lc2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoExperience, "videoExperience");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoPlayerAudioConfig, "audioConfig");
        Boolean startMuted = videoExperience.getAudio().getStartMuted();
        this.a = startMuted != null ? startMuted.booleanValue() : videoPlayerAudioConfig.getStartMuted();
        Integer muteIconWidth = videoExperience.getAudio().getMuteIconWidth();
        this.b = muteIconWidth != null ? muteIconWidth.intValue() : videoPlayerAudioConfig.getMuteIconWidth();
        Integer muteIconHeight = videoExperience.getAudio().getMuteIconHeight();
        this.c = muteIconHeight != null ? muteIconHeight.intValue() : videoPlayerAudioConfig.getMuteIconHeight();
        int[] muteIconMargin = videoExperience.getAudio().getMuteIconMargin();
        if (muteIconMargin != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(muteIconMargin, "<this>");
            if (muteIconMargin.length != 4) {
                c2905lc2 = new C2905lc(0, 0, 0, 0);
            } else {
                c2905lc = new C2905lc(muteIconMargin[0], muteIconMargin[1], muteIconMargin[2], muteIconMargin[3]);
                c2905lc2 = c2905lc;
            }
        } else {
            List<Integer> muteIconMargin2 = videoPlayerAudioConfig.getMuteIconMargin();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(muteIconMargin2, "<this>");
            if (muteIconMargin2.size() != 4) {
                c2905lc2 = new C2905lc(0, 0, 0, 0);
            } else {
                c2905lc = new C2905lc(muteIconMargin2.get(0).intValue(), muteIconMargin2.get(1).intValue(), muteIconMargin2.get(2).intValue(), muteIconMargin2.get(3).intValue());
                c2905lc2 = c2905lc;
            }
        }
        this.d = c2905lc2;
        Integer muteIconPosition = videoExperience.getAudio().getMuteIconPosition();
        this.e = muteIconPosition != null ? muteIconPosition.intValue() : videoPlayerAudioConfig.getMuteIconPosition();
    }
}
