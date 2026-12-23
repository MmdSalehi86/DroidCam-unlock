package androidx.webkit;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WebViewAssetLoader {

    public static final class AssetsPathHandler implements PathHandler {
    }

    public static final class Builder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f15453zyhKqkFVOX = "appassets.androidplatform.net";

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final List f15452EcrQTnpuWeUzy = new ArrayList();
    }

    public static final class InternalStoragePathHandler implements PathHandler {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final String[] f15454zyhKqkFVOX = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
    }

    public interface PathHandler {
    }

    public static class PathMatcher {
    }

    public static final class ResourcesPathHandler implements PathHandler {
    }
}
