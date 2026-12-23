package androidx.media3.exoplayer.offline;

import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheWriter;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ProgressiveDownloader implements Downloader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataSpec f10148EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CacheWriter f10149RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CacheDataSource f10150ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public volatile boolean f10151puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f10152zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Downloader.ProgressListener f10153jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public volatile RunnableFutureTask f10154qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PriorityTaskManager f10155oBRSAaY;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this.f10152zyhKqkFVOX = (Executor) Assertions.m8066oBRSAaY(executor);
        Assertions.m8066oBRSAaY(mediaItem.f7356EcrQTnpuWeUzy);
        DataSpec dataSpecM8517zyhKqkFVOX = new DataSpec.Builder().m8514lCixm(mediaItem.f7356EcrQTnpuWeUzy.f7459zyhKqkFVOX).m8519jtfZsNJMlC(mediaItem.f7356EcrQTnpuWeUzy.f7460jtfZsNJMlC).m8511EcrQTnpuWeUzy(4).m8517zyhKqkFVOX();
        this.f10148EcrQTnpuWeUzy = dataSpecM8517zyhKqkFVOX;
        CacheDataSource cacheDataSourceM8645ixm = factory.m8645ixm();
        this.f10150ixm = cacheDataSourceM8645ixm;
        this.f10149RSAaYb = new CacheWriter(cacheDataSourceM8645ixm, dataSpecM8517zyhKqkFVOX, null, new CacheWriter.ProgressListener() { // from class: com.dev47apps.obsdroidcam.Ad
            @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo8673zyhKqkFVOX(long j, long j2, long j3) {
                this.f16491zyhKqkFVOX.m10685RSAaYb(j, j2, j3);
            }
        });
        this.f10155oBRSAaY = factory.m8648jtfZsNJMlC();
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        this.f10151puWeUzyhK = true;
        RunnableFutureTask runnableFutureTask = this.f10154qkFVOXoBRSAaY;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void remove() {
        this.f10150ixm.m8626EcrQTnpuWeU().mo8610fZsNJMl(this.f10150ixm.m8637zyhKqkFVOX().mo8662zyhKqkFVOX(this.f10148EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m10685RSAaYb(long j, long j2, long j3) {
        Downloader.ProgressListener progressListener = this.f10153jtfZsNJMlC;
        if (progressListener == null) {
            return;
        }
        progressListener.mo10641zyhKqkFVOX(j, j2, (j == -1 || j == 0) ? -1.0f : (j2 * 100.0f) / j);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0021 */
    @Override // androidx.media3.exoplayer.offline.Downloader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10679zyhKqkFVOX(Downloader.ProgressListener progressListener) {
        this.f10153jtfZsNJMlC = progressListener;
        PriorityTaskManager priorityTaskManager = this.f10155oBRSAaY;
        if (priorityTaskManager != null) {
            priorityTaskManager.m7688zyhKqkFVOX(-4000);
        }
        boolean z = false;
        while (!z) {
            if (this.f10151puWeUzyhK) {
                break;
            }
            this.f10154qkFVOXoBRSAaY = new RunnableFutureTask<Void, IOException>() { // from class: androidx.media3.exoplayer.offline.ProgressiveDownloader.1
                @Override // androidx.media3.common.util.RunnableFutureTask
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public void mo8277ixm() {
                    ProgressiveDownloader.this.f10149RSAaYb.m8666EcrQTnpuWeUzy();
                }

                @Override // androidx.media3.common.util.RunnableFutureTask
                /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public Void mo8276RSAaYb() throws InterruptedIOException {
                    ProgressiveDownloader.this.f10149RSAaYb.m8669zyhKqkFVOX();
                    return null;
                }
            };
            PriorityTaskManager priorityTaskManager2 = this.f10155oBRSAaY;
            if (priorityTaskManager2 != null) {
                priorityTaskManager2.m7685EcrQTnpuWeUzy(-4000);
            }
            this.f10152zyhKqkFVOX.execute(this.f10154qkFVOXoBRSAaY);
            try {
                this.f10154qkFVOXoBRSAaY.get();
                z = true;
            } catch (ExecutionException e) {
                Throwable th = (Throwable) Assertions.m8066oBRSAaY(e.getCause());
                if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    Util.m8350NJMlC(th);
                }
            }
        }
        ((RunnableFutureTask) Assertions.m8066oBRSAaY(this.f10154qkFVOXoBRSAaY)).m8278zyhKqkFVOX();
        PriorityTaskManager priorityTaskManager3 = this.f10155oBRSAaY;
        if (priorityTaskManager3 != null) {
            priorityTaskManager3.m7686RSAaYb(-4000);
        }
    }
}
