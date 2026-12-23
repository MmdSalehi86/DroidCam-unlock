package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Wg {
    public final boolean a;
    public final boolean b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final long f;

    public Wg(VideoExperience videoExperience, boolean z, AdConfig.VideoPlayerProgressConfig videoPlayerProgressConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoExperience, "videoExperience");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoPlayerProgressConfig, "progressConfig");
        Boolean showProgress = videoExperience.getProgress().getShowProgress();
        this.a = showProgress != null ? showProgress.booleanValue() : videoPlayerProgressConfig.getShowProgress();
        Boolean loopVideoOnComplete = videoExperience.getLoopVideoOnComplete();
        this.b = !(loopVideoOnComplete != null ? loopVideoOnComplete.booleanValue() : z);
        int[] color = videoExperience.getProgress().getColor();
        this.c = color == null ? AbstractC2183aYbLdHgw.m25172JMlC(videoPlayerProgressConfig.getForegroundColor()) : color;
        this.d = AbstractC2183aYbLdHgw.m25172JMlC(videoPlayerProgressConfig.getBackgroundColor());
        Integer height = videoExperience.getProgress().getHeight();
        this.e = height != null ? height.intValue() : videoPlayerProgressConfig.getHeight();
        this.f = videoPlayerProgressConfig.getProgressPolling();
    }
}
