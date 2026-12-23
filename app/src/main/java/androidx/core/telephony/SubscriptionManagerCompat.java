package androidx.core.telephony;

import android.telephony.SubscriptionManager;

/* JADX INFO: loaded from: classes.dex */
public class SubscriptionManagerCompat {

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m4656zyhKqkFVOX(int i) {
            return SubscriptionManager.getSlotIndex(i);
        }
    }

    private SubscriptionManagerCompat() {
    }
}
