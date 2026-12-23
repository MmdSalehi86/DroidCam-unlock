package com.inmobi.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.media.C2626ah;
import com.inmobi.media.C3188wa;
import com.inmobi.media.C3214xa;
import com.inmobi.media.Xb;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements PreloadManager {
    public final C3188wa a;
    public final /* synthetic */ InMobiInterstitial b;

    public e(InMobiInterstitial inMobiInterstitial) {
        this.b = inMobiInterstitial;
        this.a = new C3188wa(inMobiInterstitial);
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void load() throws JSONException {
        try {
            this.b.getMAdManager$media_release().i();
        } catch (IllegalStateException e) {
            String strAccess$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
            N.m18281oBRSAaY(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            Xb.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
            this.b.getMPubListener$media_release().a(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void preload() {
        this.b.b = true;
        C2626ah c2626ah = this.b.d;
        c2626ah.getClass();
        N.m18278jtfZsNJMlC("Preload", "<set-?>");
        c2626ah.h = "Preload";
        C3214xa mAdManager$media_release = this.b.getMAdManager$media_release();
        C2626ah c2626ah2 = this.b.d;
        Context context = this.b.a;
        if (context == null) {
            N.m18280zyhKqkFVOX("mContext");
            context = null;
        }
        mAdManager$media_release.a(c2626ah2, context, true, "intHtml");
        this.b.getMAdManager$media_release().b(this.a);
    }
}
