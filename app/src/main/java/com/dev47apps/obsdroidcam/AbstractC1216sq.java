package com.dev47apps.obsdroidcam;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1216sq {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m21389EcrQTnpuWeUzy(View view) {
        if (Build.VERSION.SDK_INT >= 35 && view != null) {
            final int paddingBottom = view.getPaddingBottom();
            final int paddingTop = view.getPaddingTop();
            final int paddingLeft = view.getPaddingLeft();
            final int paddingRight = view.getPaddingRight();
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.dev47apps.obsdroidcam.rq
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return AbstractC1216sq.m21390zyhKqkFVOX(paddingLeft, paddingTop, paddingRight, paddingBottom, view2, windowInsets);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ WindowInsets m21390zyhKqkFVOX(int i, int i2, int i3, int i4, View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        view.setPadding(i + insets.left, i2 + insets.top, i3 + insets.right, i4 + insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
