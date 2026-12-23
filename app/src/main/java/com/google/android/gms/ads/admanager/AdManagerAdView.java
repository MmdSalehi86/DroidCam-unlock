package com.google.android.gms.ads.admanager;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbzy;

/* JADX INFO: loaded from: classes2.dex */
public final class AdManagerAdView extends BaseAdView {
    public AdManagerAdView(Context context) {
        super(context, 0);
        Preconditions.m28489zyhKq(context, "Context cannot be null");
    }

    public AdSize[] getAdSizes() {
        return this.f23886hKqkFVOX.m26804YbLdHgwGPDjtfZsN();
    }

    public AppEventListener getAppEventListener() {
        return this.f23886hKqkFVOX.m26798qkFVOXoB();
    }

    public VideoController getVideoController() {
        return this.f23886hKqkFVOX.m26805LdHgwGPDjtfZsNJM();
    }

    public VideoOptions getVideoOptions() {
        return this.f23886hKqkFVOX.m26786EcrQTnpuWeUzy();
    }

    public void setAdSizes(AdSize... adSizeArr) {
        if (adSizeArr == null || adSizeArr.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.f23886hKqkFVOX.m26799ixm(adSizeArr);
    }

    public void setAppEventListener(AppEventListener appEventListener) {
        this.f23886hKqkFVOX.m26808xm(appEventListener);
    }

    public void setManualImpressionsEnabled(boolean z) {
        this.f23886hKqkFVOX.m26795sNJMlCixm(z);
    }

    public void setVideoOptions(VideoOptions videoOptions) {
        this.f23886hKqkFVOX.m26803zyhKqkFVOX(videoOptions);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m26464jtfZsNJMlC(AdManagerAdRequest adManagerAdRequest) {
        try {
            this.f23886hKqkFVOX.m26806zyhKq(adManagerAdRequest.m26382zyhKqkFVOX());
        } catch (IllegalStateException e) {
            zzbzy.m32028ixm(getContext()).mo32036zyhKqkFVOX(e, "AdManagerAdView.loadAd");
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m26465oBRSAaY(zzbu zzbuVar) {
        return this.f23886hKqkFVOX.m26800ixm(zzbuVar);
    }
}
