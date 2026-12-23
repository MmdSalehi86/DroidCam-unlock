package com.inmobi.media;

import com.inmobi.media.ads.network.inmobiJson.model.VideoExperience;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.inmobi.media.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3020pn {
    public final boolean a;
    public final boolean b;
    public final Wg c;
    public final S1 d;
    public final C2839io e;

    public C3020pn(boolean z, VideoExperience videoExperience, AdConfig.NativeConfig nativeConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(videoExperience, "videoExperience");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nativeConfig, "nativeConfig");
        this.a = z;
        Boolean loopVideoOnComplete = videoExperience.getLoopVideoOnComplete();
        this.b = loopVideoOnComplete != null ? loopVideoOnComplete.booleanValue() : nativeConfig.getVideoPlayerConfig().getLoopVideoOnComplete();
        this.c = new Wg(videoExperience, nativeConfig.getVideoPlayerConfig().getLoopVideoOnComplete(), nativeConfig.getVideoPlayerConfig().getProgressConfig());
        this.d = new S1(videoExperience, nativeConfig.getVideoPlayerConfig().getAudioConfig());
        this.e = new C2839io(nativeConfig.getVideoPlayerConfig().getViewability());
    }
}
