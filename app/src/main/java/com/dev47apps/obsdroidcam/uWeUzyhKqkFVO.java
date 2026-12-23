package com.dev47apps.obsdroidcam;

import android.content.ContentProviderClient;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗨu㝧W㻋õᮟe㻫UᬧÈḪÉḽÚᴇzㇱûᾢy㧫Å㴁ÃᢗÄ㥌ï㛛Ý㚯hᗭôⰮKᡌÏⵀÂၐq㬻Íⶼk㸃FᰓV㥵ç㐟OᵜÕ, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class uWeUzyhKqkFVO {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m22796zyhKqkFVOX(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            aYbLdHgwGPD.m22797zyhKqkFVOX((ExecutorService) obj);
            return;
        }
        if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) obj).release();
            return;
        }
        if (obj instanceof MediaDrm) {
            ((MediaDrm) obj).release();
            return;
        }
        if (obj instanceof DrmManagerClient) {
            ((DrmManagerClient) obj).release();
        } else if (obj instanceof ContentProviderClient) {
            ((ContentProviderClient) obj).release();
        } else {
            AbstractC1840kFVOXoBRSAaY.m23778zyhKqkFVOX(obj);
        }
    }
}
