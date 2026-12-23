package com.inmobi.media;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3159v7 {
    public long a;

    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    public final boolean a(View view, View view2, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "rootView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view2, "adView");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        boolean z5 = viewGroup == null || a(viewGroup, view2, i);
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < childCount; iIndexOfChild++) {
                View childAt = viewGroup.getChildAt(iIndexOfChild);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(childAt, "getChildAt(...)");
                if (childAt.getVisibility() == 0) {
                    if (view2 instanceof GestureDetectorOnGestureListenerC3222xi) {
                        if (!(childAt instanceof C3164vc)) {
                            if (!(childAt instanceof Fi)) {
                                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) view2;
                                Map<View, FriendlyObstructionPurpose> friendlyViews = gestureDetectorOnGestureListenerC3222xi.getFriendlyViews();
                                if (!(friendlyViews != null ? friendlyViews.containsKey(childAt) : false)) {
                                    Rect rect = new Rect();
                                    view2.getGlobalVisibleRect(rect);
                                    Rect rect2 = new Rect();
                                    childAt.getGlobalVisibleRect(rect2);
                                    Rect rect3 = new Rect();
                                    boolean intersect = rect3.setIntersect(rect, rect2);
                                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect, "<this>");
                                    int i2 = (rect.bottom - rect.top) * (rect.right - rect.left);
                                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect3, "<this>");
                                    int i3 = i2 - ((rect3.bottom - rect3.top) * (rect3.right - rect3.left));
                                    float configuredArea = (i / 100) * gestureDetectorOnGestureListenerC3222xi.getConfiguredArea();
                                    if (intersect && i3 < configuredArea) {
                                        if (childAt.getAlpha() > 0.3f) {
                                            if (!(childAt instanceof ImageView) || ((ImageView) childAt).getDrawable() == null) {
                                                if (childAt.getBackground() instanceof ColorDrawable) {
                                                    Drawable background = childAt.getBackground();
                                                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                    if (((ColorDrawable) background).getColor() == 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                } else if (childAt.getBackground() == null) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (childAt.getForeground() instanceof ColorDrawable) {
                                                    Drawable foreground = childAt.getForeground();
                                                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(foreground, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                                    if (((ColorDrawable) foreground).getColor() == 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                } else if (childAt.getForeground() == null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z3 && z4) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        if (!z2) {
                                        }
                                    }
                                }
                            }
                            z = true;
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return false;
                    }
                }
            }
        }
        return z5;
    }

    public final boolean b(View view, View view2, int i) {
        if (view2 != null && view2.getVisibility() == 0) {
            if ((view != null ? view.getParent() : null) != null && view2.isShown()) {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = view2 instanceof GestureDetectorOnGestureListenerC3222xi ? (GestureDetectorOnGestureListenerC3222xi) view2 : null;
                if (gestureDetectorOnGestureListenerC3222xi == null) {
                    return false;
                }
                if (gestureDetectorOnGestureListenerC3222xi.getPlacementType() != 1 && (gestureDetectorOnGestureListenerC3222xi.getHeight() <= 0 || gestureDetectorOnGestureListenerC3222xi.getWidth() <= 0)) {
                    return false;
                }
                Rect rect = new Rect();
                if (!gestureDetectorOnGestureListenerC3222xi.getGlobalVisibleRect(rect)) {
                    return false;
                }
                this.a = ((long) rect.height()) * ((long) rect.width());
                if (gestureDetectorOnGestureListenerC3222xi.getPlacementType() == 1) {
                    gestureDetectorOnGestureListenerC3222xi.setConfiguredArea(gestureDetectorOnGestureListenerC3222xi.getHeight() * gestureDetectorOnGestureListenerC3222xi.getWidth());
                }
                if (gestureDetectorOnGestureListenerC3222xi.getArea() > 0) {
                    if (((long) 100) * this.a >= gestureDetectorOnGestureListenerC3222xi.getConfiguredArea() * ((long) i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
