package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ScrollbarHelper {
    private ScrollbarHelper() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m14594EcrQTnpuWeUzy(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        if (layoutManager.m14473VOXoBRSAaYb() == 0 || state.m14575EcrQTnpuWeUzy() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (state.m14575EcrQTnpuWeUzy() - Math.max(layoutManager.m14484jtfZsNJMl(view), layoutManager.m14484jtfZsNJMl(view2))) - 1) : Math.max(0, Math.min(layoutManager.m14484jtfZsNJMl(view), layoutManager.m14484jtfZsNJMl(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(orientationHelper.mo14196RSAaYb(view2) - orientationHelper.mo14207qkFVOXoBRSAaY(view)) / (Math.abs(layoutManager.m14484jtfZsNJMl(view) - layoutManager.m14484jtfZsNJMl(view2)) + 1))) + (orientationHelper.mo14202qkFVOXoB() - orientationHelper.mo14207qkFVOXoBRSAaY(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m14595ixm(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m14473VOXoBRSAaYb() == 0 || state.m14575EcrQTnpuWeUzy() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return state.m14575EcrQTnpuWeUzy();
        }
        return (int) (((orientationHelper.mo14196RSAaYb(view2) - orientationHelper.mo14207qkFVOXoBRSAaY(view)) / (Math.abs(layoutManager.m14484jtfZsNJMl(view) - layoutManager.m14484jtfZsNJMl(view2)) + 1)) * state.m14575EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m14596zyhKqkFVOX(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m14473VOXoBRSAaYb() == 0 || state.m14575EcrQTnpuWeUzy() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.m14484jtfZsNJMl(view) - layoutManager.m14484jtfZsNJMl(view2)) + 1;
        }
        return Math.min(orientationHelper.mo14205zyhKq(), orientationHelper.mo14196RSAaYb(view2) - orientationHelper.mo14207qkFVOXoBRSAaY(view));
    }
}
