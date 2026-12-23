package androidx.core.view;

import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public final class DisplayCompat {

    public static class Api23Impl {
        private Api23Impl() {
        }
    }

    public static final class ModeCompat {

        public static class Api23Impl {
            private Api23Impl() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static int m4815EcrQTnpuWeUzy(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static int m4816zyhKqkFVOX(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }
        }
    }

    private DisplayCompat() {
    }
}
