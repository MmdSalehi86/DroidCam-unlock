package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.vungle.ads.internal.util.a0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends FrameLayout {
    public ImageView a;
    public boolean b;

    public final void a(Context context) {
        this.a = new ImageView(context);
        int iA = a0.a(context, 20);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
        ImageView imageView = this.a;
        ImageView imageView2 = null;
        if (imageView == null) {
            N.m18280zyhKqkFVOX("icon");
            imageView = null;
        }
        imageView.setLayoutParams(layoutParams);
        ImageView imageView3 = this.a;
        if (imageView3 == null) {
            N.m18280zyhKqkFVOX("icon");
        } else {
            imageView2 = imageView3;
        }
        addView(imageView2);
    }

    public final ImageView getPrivacyIcon$vungle_ads_release() {
        ImageView imageView = this.a;
        if (imageView != null) {
            return imageView;
        }
        N.m18280zyhKqkFVOX("icon");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        super(context);
        N.m18278jtfZsNJMlC(context, pMSxj.ibMFEPyxSbQOR);
        a(context);
    }

    public final void a(FrameLayout frameLayout, int i) {
        N.m18278jtfZsNJMlC(frameLayout, "rootView");
        if (getParent() != null) {
            ViewParent parent = getParent();
            N.m18267RSAaYb(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        frameLayout.addView(this);
        Context context = getContext();
        N.m18281oBRSAaY(context, "context");
        int iA = a0.a(context, 20);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
        if (i == 0) {
            layoutParams.gravity = 8388659;
        } else if (i == 1) {
            layoutParams.gravity = 8388661;
        } else if (i == 2) {
            layoutParams.gravity = 8388691;
        } else if (i != 3) {
            layoutParams.gravity = 8388661;
        } else {
            layoutParams.gravity = 8388693;
        }
        setLayoutParams(layoutParams);
        frameLayout.requestLayout();
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.b = true;
        try {
            ImageView imageView = this.a;
            if (imageView == null) {
                N.m18280zyhKqkFVOX("icon");
                imageView = null;
            }
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("error msg: ");
            sbA.append(e.getLocalizedMessage());
            t.c("NativeAd", sbA.toString());
        }
        ImageView imageView2 = this.a;
        if (imageView2 == null) {
            N.m18280zyhKqkFVOX("icon");
            imageView2 = null;
        }
        imageView2.setImageDrawable(null);
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            N.m18267RSAaYb(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
    }
}
