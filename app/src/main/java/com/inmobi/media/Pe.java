package com.inmobi.media;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Pe {
    public final ViewGroup a;
    public final ImageView b;
    public final MediaView c;
    public final List d;
    public final Te e;

    public Pe(ViewGroup viewGroup, ImageView imageView, MediaView mediaView, List list, Te te) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "parentView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "friendlyViews");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(te, "nativeVisibilitySpec");
        this.a = viewGroup;
        this.b = imageView;
        this.c = mediaView;
        this.d = list;
        this.e = te;
    }
}
