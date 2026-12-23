package androidx.media3.exoplayer.source;

import android.net.Uri;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes.dex */
public interface ExternalLoader {

    public static final class LoadRequest {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Uri f10329zyhKqkFVOX;

        public LoadRequest(Uri uri) {
            this.f10329zyhKqkFVOX = uri;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    InterfaceFutureC0647g3 m10898zyhKqkFVOX(LoadRequest loadRequest);
}
