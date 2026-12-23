package androidx.media3.exoplayer.offline;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsingLoadable.Parser f10157EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CacheDataSource.Factory f10158RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ArrayList f10159fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long f10160lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f10161ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Executor f10162puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSpec f10163zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public volatile boolean f10164YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final CacheKeyFactory f10165jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final PriorityTaskManager f10166qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Cache f10167oBRSAaY;

    public static final class ProgressNotifier implements CacheWriter.ProgressListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f10171EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f10172RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f10173ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Downloader.ProgressListener f10174zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f10175oBRSAaY;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j, int i, long j2, int i2) {
            this.f10174zyhKqkFVOX = progressListener;
            this.f10171EcrQTnpuWeUzy = j;
            this.f10173ixm = i;
            this.f10172RSAaYb = j2;
            this.f10175oBRSAaY = i2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final float m10697EcrQTnpuWeUzy() {
            long j = this.f10171EcrQTnpuWeUzy;
            if (j != -1 && j != 0) {
                return (this.f10172RSAaYb * 100.0f) / j;
            }
            int i = this.f10173ixm;
            if (i != 0) {
                return (this.f10175oBRSAaY * 100.0f) / i;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m10698ixm() {
            this.f10175oBRSAaY++;
            this.f10174zyhKqkFVOX.mo10641zyhKqkFVOX(this.f10171EcrQTnpuWeUzy, this.f10172RSAaYb, m10697EcrQTnpuWeUzy());
        }

        @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo8673zyhKqkFVOX(long j, long j2, long j3) {
            long j4 = this.f10172RSAaYb + j3;
            this.f10172RSAaYb = j4;
            this.f10174zyhKqkFVOX.mo10641zyhKqkFVOX(this.f10171EcrQTnpuWeUzy, j4, m10697EcrQTnpuWeUzy());
        }
    }

    public static class Segment implements Comparable<Segment> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final DataSpec f10176EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long f10177hKqkFVOX;

        public Segment(long j, DataSpec dataSpec) {
            this.f10177hKqkFVOX = j;
            this.f10176EcrQTnpuWeUz = dataSpec;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(Segment segment) {
            return Util.m8399zyhKq(this.f10177hKqkFVOX, segment.f10177hKqkFVOX);
        }
    }

    public static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final Segment f10178lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final ProgressNotifier f10179EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final CacheWriter f10180XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final CacheDataSource f10181ZsNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final byte[] f10182Cixm;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, ProgressNotifier progressNotifier, byte[] bArr) {
            this.f10178lCixm = segment;
            this.f10181ZsNJMlCixm = cacheDataSource;
            this.f10179EcrQTnpuWeU = progressNotifier;
            this.f10182Cixm = bArr;
            this.f10180XoBRSAaYbLdHgw = new CacheWriter(cacheDataSource, segment.f10176EcrQTnpuWeUz, bArr, progressNotifier);
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo8277ixm() {
            this.f10180XoBRSAaYbLdHgw.m8666EcrQTnpuWeUzy();
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void mo8276RSAaYb() throws InterruptedIOException {
            this.f10180XoBRSAaYbLdHgw.m8669zyhKqkFVOX();
            ProgressNotifier progressNotifier = this.f10179EcrQTnpuWeU;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.m10698ixm();
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m10688RSAaYb(DataSpec dataSpec, DataSpec dataSpec2) {
        if (!dataSpec.f8360zyhKqkFVOX.equals(dataSpec2.f8360zyhKqkFVOX)) {
            return false;
        }
        long j = dataSpec.f8359puWeUzyhK;
        return j != -1 && dataSpec.f8363qkFVOXoBRSAaY + j == dataSpec2.f8363qkFVOXoBRSAaY && Util.m8380ixm(dataSpec.f8357lCixm, dataSpec2.f8357lCixm) && dataSpec.f8356fZsNJMl == dataSpec2.f8356fZsNJMl && dataSpec.f8358ixm == dataSpec2.f8358ixm && dataSpec.f8364oBRSAaY.equals(dataSpec2.f8364oBRSAaY);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m10689puWeUzyhK(List list, CacheKeyFactory cacheKeyFactory, long j) {
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Segment segment = (Segment) list.get(i2);
            String strMo8662zyhKqkFVOX = cacheKeyFactory.mo8662zyhKqkFVOX(segment.f10176EcrQTnpuWeUz);
            Integer num = (Integer) map.get(strMo8662zyhKqkFVOX);
            Segment segment2 = num == null ? null : (Segment) list.get(num.intValue());
            if (segment2 == null || segment.f10177hKqkFVOX > segment2.f10177hKqkFVOX + j || !m10688RSAaYb(segment2.f10176EcrQTnpuWeUz, segment.f10176EcrQTnpuWeUz)) {
                map.put(strMo8662zyhKqkFVOX, Integer.valueOf(i));
                list.set(i, segment);
                i++;
            } else {
                long j2 = segment.f10176EcrQTnpuWeUz.f8359puWeUzyhK;
                list.set(((Integer) Assertions.m8066oBRSAaY(num)).intValue(), new Segment(segment2.f10177hKqkFVOX, segment2.f10176EcrQTnpuWeUz.m8508jtfZsNJMlC(0L, j2 != -1 ? segment2.f10176EcrQTnpuWeUz.f8359puWeUzyhK + j2 : -1L)));
            }
        }
        Util.m8358TnpuWeUzyhK(list, i, list.size());
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        synchronized (this.f10159fZsNJMl) {
            try {
                this.f10164YbLdHgwGPDjtfZsN = true;
                for (int i = 0; i < this.f10159fZsNJMl.size(); i++) {
                    ((RunnableFutureTask) this.f10159fZsNJMl.get(i)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void remove() {
        CacheDataSource cacheDataSourceM8642RSAaYb = this.f10158RSAaYb.m8642RSAaYb();
        try {
            List listM10694qkFVOXoBRSAaY = m10694qkFVOXoBRSAaY(cacheDataSourceM8642RSAaYb, m10693jtfZsNJMlC(cacheDataSourceM8642RSAaYb, this.f10163zyhKqkFVOX, true), true);
            for (int i = 0; i < listM10694qkFVOXoBRSAaY.size(); i++) {
                this.f10167oBRSAaY.mo8610fZsNJMl(this.f10165jtfZsNJMlC.mo8662zyhKqkFVOX(((Segment) listM10694qkFVOXoBRSAaY.get(i)).f10176EcrQTnpuWeUz));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.f10167oBRSAaY.mo8610fZsNJMl(this.f10165jtfZsNJMlC.mo8662zyhKqkFVOX(this.f10163zyhKqkFVOX));
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m10690fZsNJMl(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f10159fZsNJMl) {
            this.f10159fZsNJMl.remove(runnableFutureTask);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m10691lCixm(int i) {
        synchronized (this.f10159fZsNJMl) {
            this.f10159fZsNJMl.remove(i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m10692ixm(RunnableFutureTask runnableFutureTask) {
        synchronized (this.f10159fZsNJMl) {
            try {
                if (this.f10164YbLdHgwGPDjtfZsN) {
                    throw new InterruptedException();
                }
                this.f10159fZsNJMl.add(runnableFutureTask);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo10679zyhKqkFVOX(Downloader.ProgressListener progressListener) {
        CacheDataSource cacheDataSourceM8645ixm;
        byte[] bArr;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.f10166qkFVOXoBRSAaY;
        if (priorityTaskManager != null) {
            priorityTaskManager.m7688zyhKqkFVOX(-4000);
        }
        try {
            CacheDataSource cacheDataSourceM8645ixm2 = this.f10158RSAaYb.m8645ixm();
            FilterableManifest filterableManifestM10693jtfZsNJMlC = m10693jtfZsNJMlC(cacheDataSourceM8645ixm2, this.f10163zyhKqkFVOX, false);
            if (!this.f10161ixm.isEmpty()) {
                filterableManifestM10693jtfZsNJMlC = (FilterableManifest) filterableManifestM10693jtfZsNJMlC.m10680zyhKqkFVOX(this.f10161ixm);
            }
            List listM10694qkFVOXoBRSAaY = m10694qkFVOXoBRSAaY(cacheDataSourceM8645ixm2, filterableManifestM10693jtfZsNJMlC, false);
            Collections.sort(listM10694qkFVOXoBRSAaY);
            m10689puWeUzyhK(listM10694qkFVOXoBRSAaY, this.f10165jtfZsNJMlC, this.f10160lCixm);
            int size = listM10694qkFVOXoBRSAaY.size();
            int i = 0;
            long j = 0;
            long j2 = 0;
            for (int size2 = listM10694qkFVOXoBRSAaY.size() - 1; size2 >= 0; size2--) {
                DataSpec dataSpec = ((Segment) listM10694qkFVOXoBRSAaY.get(size2)).f10176EcrQTnpuWeUz;
                String strMo8662zyhKqkFVOX = this.f10165jtfZsNJMlC.mo8662zyhKqkFVOX(dataSpec);
                long j3 = dataSpec.f8359puWeUzyhK;
                if (j3 == -1) {
                    long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(this.f10167oBRSAaY.mo8612ixm(strMo8662zyhKqkFVOX));
                    if (jM23666zyhKqkFVOX != -1) {
                        j3 = jM23666zyhKqkFVOX - dataSpec.f8363qkFVOXoBRSAaY;
                    }
                }
                long j4 = j3;
                long jMo8609RSAaYb = this.f10167oBRSAaY.mo8609RSAaYb(strMo8662zyhKqkFVOX, dataSpec.f8363qkFVOXoBRSAaY, j4);
                j2 += jMo8609RSAaYb;
                if (j4 != -1) {
                    if (j4 == jMo8609RSAaYb) {
                        i++;
                        listM10694qkFVOXoBRSAaY.remove(size2);
                    }
                    if (j != -1) {
                        j += j4;
                    }
                } else {
                    j = -1;
                }
            }
            ProgressNotifier progressNotifier = progressListener != null ? new ProgressNotifier(progressListener, j, size, j2, i) : null;
            arrayDeque.addAll(listM10694qkFVOXoBRSAaY);
            while (!this.f10164YbLdHgwGPDjtfZsN && !arrayDeque.isEmpty()) {
                PriorityTaskManager priorityTaskManager2 = this.f10166qkFVOXoBRSAaY;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.m7685EcrQTnpuWeUzy(-4000);
                }
                if (arrayDeque2.isEmpty()) {
                    cacheDataSourceM8645ixm = this.f10158RSAaYb.m8645ixm();
                    bArr = new byte[131072];
                } else {
                    SegmentDownloadRunnable segmentDownloadRunnable = (SegmentDownloadRunnable) arrayDeque2.removeFirst();
                    cacheDataSourceM8645ixm = segmentDownloadRunnable.f10181ZsNJMlCixm;
                    bArr = segmentDownloadRunnable.f10182Cixm;
                }
                SegmentDownloadRunnable segmentDownloadRunnable2 = new SegmentDownloadRunnable((Segment) arrayDeque.removeFirst(), cacheDataSourceM8645ixm, progressNotifier, bArr);
                m10692ixm(segmentDownloadRunnable2);
                this.f10162puWeUzyhK.execute(segmentDownloadRunnable2);
                for (int size3 = this.f10159fZsNJMl.size() - 1; size3 >= 0; size3--) {
                    SegmentDownloadRunnable segmentDownloadRunnable3 = (SegmentDownloadRunnable) this.f10159fZsNJMl.get(size3);
                    if (arrayDeque.isEmpty() || segmentDownloadRunnable3.isDone()) {
                        try {
                            segmentDownloadRunnable3.get();
                            m10691lCixm(size3);
                            arrayDeque2.addLast(segmentDownloadRunnable3);
                        } catch (ExecutionException e) {
                            Throwable th = (Throwable) Assertions.m8066oBRSAaY(e.getCause());
                            if (th instanceof PriorityTaskManager.PriorityTooLowException) {
                                arrayDeque.addFirst(segmentDownloadRunnable3.f10178lCixm);
                                m10691lCixm(size3);
                                arrayDeque2.addLast(segmentDownloadRunnable3);
                            } else {
                                if (th instanceof IOException) {
                                    throw ((IOException) th);
                                }
                                Util.m8350NJMlC(th);
                            }
                        }
                    }
                }
                segmentDownloadRunnable2.m8275EcrQTnpuWeUzy();
            }
            for (int i2 = 0; i2 < this.f10159fZsNJMl.size(); i2++) {
                ((RunnableFutureTask) this.f10159fZsNJMl.get(i2)).cancel(true);
            }
            for (int size4 = this.f10159fZsNJMl.size() - 1; size4 >= 0; size4--) {
                ((RunnableFutureTask) this.f10159fZsNJMl.get(size4)).m8278zyhKqkFVOX();
                m10691lCixm(size4);
            }
            PriorityTaskManager priorityTaskManager3 = this.f10166qkFVOXoBRSAaY;
            if (priorityTaskManager3 != null) {
                priorityTaskManager3.m7686RSAaYb(-4000);
            }
        } catch (Throwable th2) {
            for (int i3 = 0; i3 < this.f10159fZsNJMl.size(); i3++) {
                ((RunnableFutureTask) this.f10159fZsNJMl.get(i3)).cancel(true);
            }
            for (int size5 = this.f10159fZsNJMl.size() - 1; size5 >= 0; size5--) {
                ((RunnableFutureTask) this.f10159fZsNJMl.get(size5)).m8278zyhKqkFVOX();
                m10691lCixm(size5);
            }
            PriorityTaskManager priorityTaskManager4 = this.f10166qkFVOXoBRSAaY;
            if (priorityTaskManager4 != null) {
                priorityTaskManager4.m7686RSAaYb(-4000);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final FilterableManifest m10693jtfZsNJMlC(final DataSource dataSource, final DataSpec dataSpec, boolean z) {
        return (FilterableManifest) m10695oBRSAaY(new RunnableFutureTask<M, IOException>() { // from class: androidx.media3.exoplayer.offline.SegmentDownloader.1
            @Override // androidx.media3.common.util.RunnableFutureTask
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public FilterableManifest mo8276RSAaYb() {
                return (FilterableManifest) ParsingLoadable.m11605ixm(dataSource, SegmentDownloader.this.f10157EcrQTnpuWeUzy, dataSpec, 4);
            }
        }, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract List m10694qkFVOXoBRSAaY(DataSource dataSource, FilterableManifest filterableManifest, boolean z);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m10695oBRSAaY(RunnableFutureTask runnableFutureTask, boolean z) throws Throwable {
        if (z) {
            runnableFutureTask.run();
            try {
                return runnableFutureTask.get();
            } catch (ExecutionException e) {
                Throwable th = (Throwable) Assertions.m8066oBRSAaY(e.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                Util.m8350NJMlC(e);
            }
        }
        while (!this.f10164YbLdHgwGPDjtfZsN) {
            PriorityTaskManager priorityTaskManager = this.f10166qkFVOXoBRSAaY;
            if (priorityTaskManager != null) {
                priorityTaskManager.m7685EcrQTnpuWeUzy(-4000);
            }
            m10692ixm(runnableFutureTask);
            this.f10162puWeUzyhK.execute(runnableFutureTask);
            try {
                Object obj = runnableFutureTask.get();
                runnableFutureTask.m8278zyhKqkFVOX();
                m10690fZsNJMl(runnableFutureTask);
                return obj;
            } catch (ExecutionException e2) {
                try {
                    Throwable th2 = (Throwable) Assertions.m8066oBRSAaY(e2.getCause());
                    if (!(th2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        Util.m8350NJMlC(e2);
                    }
                    runnableFutureTask.m8278zyhKqkFVOX();
                    m10690fZsNJMl(runnableFutureTask);
                } catch (Throwable th3) {
                    runnableFutureTask.m8278zyhKqkFVOX();
                    m10690fZsNJMl(runnableFutureTask);
                    throw th3;
                }
            }
        }
        throw new InterruptedException();
    }
}
