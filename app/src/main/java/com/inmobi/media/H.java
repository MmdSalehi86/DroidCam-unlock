package com.inmobi.media;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.fragment.app.zb.TmKfQlOa;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H {
    public static final int a(String str, String str2, AdConfig adConfig) {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", str)) {
            return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("native", str2) ? adConfig.getNative().getViewabilityConfig().getImpressionConfig().getMinPercentageViewed() : adConfig.getViewability().getVideoImpressionMinPercentageViewed();
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", str)) {
            return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("audio", str2) ? adConfig.getViewability().getAudioImpressionMinPercentageViewed() : adConfig.getViewability().getWebImpressionMinPercentageViewed();
        }
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("native", str2) ? adConfig.getNative().getViewabilityConfig().getImpressionConfig().getMinPercentageViewed() : adConfig.getViewability().getWebImpressionMinPercentageViewed();
    }

    public static final int b(String str, String str2, AdConfig adConfig) {
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("video", str)) {
            return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("native", str2) ? adConfig.getNative().getViewabilityConfig().getImpressionConfig().getVideoMinTimeViewed() : adConfig.getViewability().getVideoImpressionMinTimeViewed();
        }
        String str3 = WjRk.XbKP;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str3, str)) {
            return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str3, str2) ? adConfig.getViewability().getAudioImpressionMinTimeViewed() : adConfig.getViewability().getWebImpressionMinTimeViewed();
        }
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("native", str2) ? adConfig.getNative().getViewabilityConfig().getImpressionConfig().getMinTimeViewed() : adConfig.getViewability().getWebImpressionMinTimeViewed();
    }

    public static final int a(String str) {
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, TmKfQlOa.kCuoNt, false, 2, null)) {
            str = str.substring(6);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "substring(...)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
