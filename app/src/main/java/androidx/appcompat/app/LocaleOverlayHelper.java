package androidx.appcompat.app;

import androidx.core.os.LocaleListCompat;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class LocaleOverlayHelper {
    private LocaleOverlayHelper() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static LocaleListCompat m501EcrQTnpuWeUzy(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        return (localeListCompat == null || localeListCompat.m4557jtfZsNJMlC()) ? LocaleListCompat.m4553oBRSAaY() : m502zyhKqkFVOX(localeListCompat, localeListCompat2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static LocaleListCompat m502zyhKqkFVOX(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (i < localeListCompat.m4558qkFVOXoBRSAaY() + localeListCompat2.m4558qkFVOXoBRSAaY()) {
            Locale localeM4554RSAaYb = i < localeListCompat.m4558qkFVOXoBRSAaY() ? localeListCompat.m4554RSAaYb(i) : localeListCompat2.m4554RSAaYb(i - localeListCompat.m4558qkFVOXoBRSAaY());
            if (localeM4554RSAaYb != null) {
                linkedHashSet.add(localeM4554RSAaYb);
            }
            i++;
        }
        return LocaleListCompat.m4552zyhKqkFVOX((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }
}
