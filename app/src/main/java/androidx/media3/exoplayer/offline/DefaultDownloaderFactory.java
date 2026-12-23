package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.CacheDataSource;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDownloaderFactory implements DownloaderFactory {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final SparseArray f10047ixm = m10572ixm();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f10048EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CacheDataSource.Factory f10049zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Constructor m10571RSAaYb(Class cls) {
        try {
            return cls.asSubclass(Downloader.class).getConstructor(MediaItem.class, CacheDataSource.Factory.class, Executor.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Downloader constructor missing", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static SparseArray m10572ixm() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, m10571RSAaYb(Class.forName("androidx.media3.exoplayer.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m10571RSAaYb(Class.forName("androidx.media3.exoplayer.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m10571RSAaYb(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Downloader m10573EcrQTnpuWeUzy(DownloadRequest downloadRequest, int i) {
        Constructor constructor = (Constructor) f10047ixm.get(i);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i);
        }
        try {
            return (Downloader) constructor.newInstance(new MediaItem.Builder().m7502fZsNJMl(downloadRequest.f10111EcrQTnpuWeUz).m7509qkFVOXoBRSAaY(downloadRequest.f10109RSAaY).m7500EcrQTnpuWeUzy(downloadRequest.f10113jtfZsNJMlC).m7506zyhKqkFVOX(), this.f10049zyhKqkFVOX, this.f10048EcrQTnpuWeUzy);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i, e);
        }
    }

    @Override // androidx.media3.exoplayer.offline.DownloaderFactory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Downloader mo10574zyhKqkFVOX(DownloadRequest downloadRequest) {
        int iM8395sNJMlC = Util.m8395sNJMlC(downloadRequest.f10111EcrQTnpuWeUz, downloadRequest.f10108VOXoBRSAa);
        if (iM8395sNJMlC == 0 || iM8395sNJMlC == 1 || iM8395sNJMlC == 2) {
            return m10573EcrQTnpuWeUzy(downloadRequest, iM8395sNJMlC);
        }
        if (iM8395sNJMlC == 4) {
            return new ProgressiveDownloader(new MediaItem.Builder().m7502fZsNJMl(downloadRequest.f10111EcrQTnpuWeUz).m7500EcrQTnpuWeUzy(downloadRequest.f10113jtfZsNJMlC).m7506zyhKqkFVOX(), this.f10049zyhKqkFVOX, this.f10048EcrQTnpuWeUzy);
        }
        throw new IllegalArgumentException("Unsupported type: " + iM8395sNJMlC);
    }
}
