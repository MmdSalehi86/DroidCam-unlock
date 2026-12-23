package com.inmobi.media;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC1271u;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3150uo {
    public static final boolean a(View view, H5 h5) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h5, "minDimension");
        if (view.getVisibility() == 0 && view.getParent() != null && view.isShown() && view.getWidth() >= h5.a && view.getHeight() >= h5.b) {
            if (view.getHeight() * view.getWidth() > 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean a(View view, Rect rect, int i, H5 h5) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect, "adViewRect");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h5, "minDimension");
        if (a(view, h5)) {
            return ((long) 100) * (((long) rect.height()) * ((long) rect.width())) >= ((long) (i * (view.getHeight() * view.getWidth())));
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    public static final boolean a(View view, Rect rect, int i, List list) {
        boolean z;
        boolean z2;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect, "adViewRect");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "friendlyViews");
        float height = (i / 100.0f) * view.getHeight() * view.getWidth();
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewParent parent = view2.getParent();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            Iterable iterableM17457YbLdHgwGPDjtfZsN = AbstractC0218Fe.m17457YbLdHgwGPDjtfZsN(viewGroup.indexOfChild(view2) + 1, viewGroup.getChildCount());
            if (!(iterableM17457YbLdHgwGPDjtfZsN instanceof Collection) || !((Collection) iterableM17457YbLdHgwGPDjtfZsN).isEmpty()) {
                Iterator it = iterableM17457YbLdHgwGPDjtfZsN.iterator();
                while (it.hasNext()) {
                    View childAt = viewGroup.getChildAt(((AbstractC1271u) it).nextInt());
                    if (childAt.getVisibility() == 0) {
                        com.dev47apps.obsdroidcam.N.m18273ixm(childAt);
                        if (list.contains(childAt)) {
                            continue;
                        } else {
                            Rect rect2 = new Rect();
                            childAt.getGlobalVisibleRect(rect2);
                            Rect rect3 = new Rect();
                            boolean intersect = rect3.setIntersect(rect, rect2);
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect, "<this>");
                            int i2 = (rect.bottom - rect.top) * (rect.right - rect.left);
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rect3, "<this>");
                            int i3 = i2 - ((rect3.bottom - rect3.top) * (rect3.right - rect3.left));
                            if (intersect && i3 < height) {
                                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(childAt, "<this>");
                                if (childAt.getAlpha() > 0.3f) {
                                    if (!(childAt instanceof ImageView) || ((ImageView) childAt).getDrawable() == null) {
                                        if (childAt.getBackground() instanceof ColorDrawable) {
                                            Drawable background = childAt.getBackground();
                                            com.dev47apps.obsdroidcam.N.m18267RSAaYb(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                            if (((ColorDrawable) background).getColor() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                        } else if (childAt.getBackground() == null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (childAt.getForeground() instanceof ColorDrawable) {
                                            Drawable foreground = childAt.getForeground();
                                            com.dev47apps.obsdroidcam.N.m18267RSAaYb(foreground, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                                            if (((ColorDrawable) foreground).getColor() == 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                        } else if (childAt.getForeground() == null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (!z || !z2) {
                                        }
                                    }
                                    return false;
                                }
                                continue;
                            }
                        }
                    }
                }
            }
            view2 = viewGroup;
        }
        return true;
    }
}
