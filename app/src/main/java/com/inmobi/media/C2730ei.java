package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import com.inmobi.media.C2730ei;

/* JADX INFO: renamed from: com.inmobi.media.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2730ei extends C2653bi {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2730ei(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        super(gestureDetectorOnGestureListenerC3222xi);
        this.b = gestureDetectorOnGestureListenerC3222xi;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        a();
        super.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(customViewCallback, "callback");
        if (this.b.u.get() != null) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.b;
            gestureDetectorOnGestureListenerC3222xi.S = view;
            gestureDetectorOnGestureListenerC3222xi.T = customViewCallback;
            if (view != null) {
                view.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.Bv
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return C2730ei.a(view2, motionEvent);
                    }
                });
            }
            Activity activity = (Activity) this.b.u.get();
            FrameLayout frameLayout = activity != null ? (FrameLayout) activity.findViewById(R.id.content) : null;
            View view2 = this.b.S;
            if (view2 != null) {
                view2.setBackgroundColor(-16777216);
            }
            if (frameLayout != null) {
                frameLayout.addView(this.b.S, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
            }
            View view3 = this.b.S;
            if (view3 != null) {
                view3.requestFocus();
            }
            final GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.b;
            View view4 = gestureDetectorOnGestureListenerC3222xi2.S;
            View.OnKeyListener onKeyListener = new View.OnKeyListener() { // from class: com.dev47apps.obsdroidcam.Cv
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view5, int i, KeyEvent keyEvent) {
                    return C2730ei.a(gestureDetectorOnGestureListenerC3222xi2, this, view5, i, keyEvent);
                }
            };
            if (view4 != null) {
                view4.setOnKeyListener(onKeyListener);
            }
            if (view4 != null) {
                view4.setFocusable(true);
            }
            if (view4 != null) {
                view4.setFocusableInTouchMode(true);
            }
            if (view4 != null) {
                view4.requestFocus();
            }
        }
    }

    public final void a() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.b;
        if (gestureDetectorOnGestureListenerC3222xi.S == null) {
            return;
        }
        WebChromeClient.CustomViewCallback customViewCallback = gestureDetectorOnGestureListenerC3222xi.T;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.b;
        gestureDetectorOnGestureListenerC3222xi2.T = null;
        View view = gestureDetectorOnGestureListenerC3222xi2.S;
        if ((view != null ? view.getParent() : null) != null) {
            View view2 = this.b.S;
            ViewParent parent = view2 != null ? view2.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.b.S);
            }
            this.b.S = null;
        }
    }

    public static final boolean a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, C2730ei c2730ei, View view, int i, KeyEvent keyEvent) {
        if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 0) {
            return false;
        }
        InterfaceC3213x9 interfaceC3213x9 = gestureDetectorOnGestureListenerC3222xi.i;
        if (interfaceC3213x9 != null) {
            String str = GestureDetectorOnGestureListenerC3222xi.i1;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
            ((C3239y9) interfaceC3213x9).a(str, "Back pressed when HTML5 video is playing.");
        }
        c2730ei.a();
        return true;
    }
}
