package com.inmobi.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.inmobi.ads.R;
import com.inmobi.media.C3053r5;

/* JADX INFO: renamed from: com.inmobi.media.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3053r5 extends ImageView {
    public final byte a;
    public final InterfaceC3213x9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3053r5(Context context, byte b, InterfaceC3213x9 interfaceC3213x9) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.a = b;
        this.b = interfaceC3213x9;
        int i = b == 0 ? 15 : (b == 2 || b == 3 || b == 4 || b == 5 || b == 6) ? 30 : 0;
        try {
            Integer numA = a(b);
            try {
                if (numA == null) {
                    if (interfaceC3213x9 != null) {
                        ((C3239y9) interfaceC3213x9).b("CustomView", "null drawable id while creating button - " + ((int) b));
                        return;
                    }
                    return;
                }
                a(numA.intValue(), i, i, i, i);
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("CustomView", "new customView - " + ((int) b) + " created");
                    return;
                }
                return;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        Exception exc = e;
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("CustomView", "exception while building customView", exc);
        }
        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
        AbstractC3109t9.a(exc);
    }

    public static Integer a(byte b) {
        if (b == 0) {
            return Integer.valueOf(R.drawable.im_close_button);
        }
        if (b == 1) {
            return Integer.valueOf(R.drawable.im_close_transparent);
        }
        if (b == 2) {
            return Integer.valueOf(R.drawable.im_close_icon);
        }
        if (b == 3) {
            return Integer.valueOf(R.drawable.im_refresh);
        }
        if (b == 4) {
            return Integer.valueOf(R.drawable.im_back);
        }
        if (b == 5) {
            return Integer.valueOf(R.drawable.im_forward_active);
        }
        if (b == 6) {
            return Integer.valueOf(R.drawable.im_forward_inactive);
        }
        if (b == 9) {
            return Integer.valueOf(R.drawable.im_mute);
        }
        if (b == 10) {
            return Integer.valueOf(R.drawable.im_unmute);
        }
        return null;
    }

    public final void a(int i, final int i2, final int i3, final int i4, final int i5) {
        F5.a.getClass();
        if (!F5.y()) {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C3028q5(this, i, i2, i3, i4, i5, null), 3, null);
        } else {
            Icon.createWithResource(getContext(), i).loadDrawableAsync(getContext(), new Icon.OnDrawableLoadedListener() { // from class: com.dev47apps.obsdroidcam.AB
                @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
                public final void onDrawableLoaded(Drawable drawable) {
                    C3053r5.a(this.f16484zyhKqkFVOX, i2, i3, i4, i5, drawable);
                }
            }, ((ExecutorC2853jc) AbstractC3184w6.e.getValue()).a);
        }
    }

    public static final void a(C3053r5 c3053r5, int i, int i2, int i3, int i4, Drawable drawable) {
        if (drawable == null) {
            InterfaceC3213x9 interfaceC3213x9 = c3053r5.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("CustomView", "drawable for " + ((int) c3053r5.a) + " is null");
                return;
            }
            return;
        }
        c3053r5.setImageDrawable(drawable);
        c3053r5.setPadding(i, i2, i3, i4);
    }

    public final void a(final Drawable drawable, final int i, final int i2, final int i3, final int i4) {
        post(new Runnable() { // from class: com.dev47apps.obsdroidcam.CB
            @Override // java.lang.Runnable
            public final void run() {
                C3053r5.a(this.f16616hKqkFVOX, drawable, i, i2, i3, i4);
            }
        });
    }

    public static final void a(C3053r5 c3053r5, Drawable drawable, int i, int i2, int i3, int i4) {
        c3053r5.setImageDrawable(drawable);
        c3053r5.setPadding(i, i2, i3, i4);
    }
}
