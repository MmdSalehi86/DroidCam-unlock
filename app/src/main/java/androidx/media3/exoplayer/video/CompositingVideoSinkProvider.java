package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.FrameInfo;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.SurfaceInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoGraph;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.CompositingVideoSinkProvider;
import com.dev47apps.obsdroidcam.AbstractC0539dl;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class CompositingVideoSinkProvider implements VideoSinkProvider, VideoGraph.Listener {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final Executor f11303EcrQTnpuWeU = new Executor() { // from class: com.dev47apps.obsdroidcam.ㄑÅ㙽Ã㱊Äⷞï㡼Ý㱭hⴃô㟰KⳃÏᾼÂ㼦qᡞÍ㙍kᶯFᬛV㦥ç
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            CompositingVideoSinkProvider.m11679RSAaYb(runnable);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VideoSinkImpl f11304EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Pair f11305DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VideoFrameRenderControl f11306RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public HandlerWrapper f11307fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public VideoFrameMetadataListener f11308lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f11309RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f11310qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VideoFrameReleaseControl f11311ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Format f11312puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f11313zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public PreviewingVideoGraph f11314YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f11315zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Clock f11316jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final CopyOnWriteArraySet f11317qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PreviewingVideoGraph.Factory f11318oBRSAaY;

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final VideoFrameReleaseControl f11319EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public PreviewingVideoGraph.Factory f11320RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public VideoFrameProcessor.Factory f11321ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f11322zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f11323jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Clock f11324oBRSAaY = Clock.f8126zyhKqkFVOX;

        public Builder(Context context, VideoFrameReleaseControl videoFrameReleaseControl) {
            this.f11322zyhKqkFVOX = context.getApplicationContext();
            this.f11319EcrQTnpuWeUzy = videoFrameReleaseControl;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m11719jtfZsNJMlC(Clock clock) {
            this.f11324oBRSAaY = clock;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public CompositingVideoSinkProvider m11720oBRSAaY() {
            Assertions.m8065qkFVOXoBRSAaY(!this.f11323jtfZsNJMlC);
            if (this.f11320RSAaYb == null) {
                if (this.f11321ixm == null) {
                    this.f11321ixm = new ReflectiveDefaultVideoFrameProcessorFactory();
                }
                this.f11320RSAaYb = new ReflectivePreviewingSingleInputVideoGraphFactory(this.f11321ixm);
            }
            CompositingVideoSinkProvider compositingVideoSinkProvider = new CompositingVideoSinkProvider(this);
            this.f11323jtfZsNJMlC = true;
            return compositingVideoSinkProvider;
        }
    }

    public final class FrameRendererImpl implements VideoFrameRenderControl.FrameRenderer {
        public FrameRendererImpl() {
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        public void onVideoSizeChanged(VideoSize videoSize) {
            CompositingVideoSinkProvider.this.f11312puWeUzyhK = new Format.Builder().m7475oBRSAaYbLdHgwGPD(videoSize.f7968zyhKqkFVOX).m7474tfZsNJMlCixm(videoSize.f7965EcrQTnpuWeUzy).m7450AaYbLdH("video/raw").m7454eUzyhK();
            Iterator it = CompositingVideoSinkProvider.this.f11317qkFVOXoBRSAaY.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).mo11725oBRSAaY(CompositingVideoSinkProvider.this, videoSize);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo11721EcrQTnpuWeUzy() {
            Iterator it = CompositingVideoSinkProvider.this.f11317qkFVOXoBRSAaY.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).mo11723lCixm(CompositingVideoSinkProvider.this);
            }
            ((PreviewingVideoGraph) Assertions.m8060lCixm(CompositingVideoSinkProvider.this.f11314YbLdHgwGPDjtfZsN)).m7683zyhKqkFVOX(-2L);
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo11722zyhKqkFVOX(long j, long j2, long j3, boolean z) {
            if (z && CompositingVideoSinkProvider.this.f11305DjtfZs != null) {
                Iterator it = CompositingVideoSinkProvider.this.f11317qkFVOXoBRSAaY.iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).mo11724RSAaYbLdHgwGP(CompositingVideoSinkProvider.this);
                }
            }
            if (CompositingVideoSinkProvider.this.f11308lCixm != null) {
                CompositingVideoSinkProvider.this.f11308lCixm.mo9106oBRSAaY(j2, CompositingVideoSinkProvider.this.f11316jtfZsNJMlC.nanoTime(), CompositingVideoSinkProvider.this.f11312puWeUzyhK == null ? new Format.Builder().m7454eUzyhK() : CompositingVideoSinkProvider.this.f11312puWeUzyhK, null);
            }
            ((PreviewingVideoGraph) Assertions.m8060lCixm(CompositingVideoSinkProvider.this.f11314YbLdHgwGPDjtfZsN)).m7683zyhKqkFVOX(j);
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        void mo11723lCixm(CompositingVideoSinkProvider compositingVideoSinkProvider);

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        void mo11724RSAaYbLdHgwGP(CompositingVideoSinkProvider compositingVideoSinkProvider);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        void mo11725oBRSAaY(CompositingVideoSinkProvider compositingVideoSinkProvider, VideoSize videoSize);
    }

    public static final class ReflectiveDefaultVideoFrameProcessorFactory implements VideoFrameProcessor.Factory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final InterfaceC0494cl f11326zyhKqkFVOX = AbstractC0539dl.m20068zyhKqkFVOX(new InterfaceC0494cl() { // from class: androidx.media3.exoplayer.video.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
            public final Object get() {
                return CompositingVideoSinkProvider.ReflectiveDefaultVideoFrameProcessorFactory.m11726zyhKqkFVOX();
            }
        });

        private ReflectiveDefaultVideoFrameProcessorFactory() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ VideoFrameProcessor.Factory m11726zyhKqkFVOX() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (VideoFrameProcessor.Factory) Assertions.m8066oBRSAaY(cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public static final class ReflectivePreviewingSingleInputVideoGraphFactory implements PreviewingVideoGraph.Factory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final VideoFrameProcessor.Factory f11327zyhKqkFVOX;

        public ReflectivePreviewingSingleInputVideoGraphFactory(VideoFrameProcessor.Factory factory) {
            this.f11327zyhKqkFVOX = factory;
        }

        @Override // androidx.media3.common.PreviewingVideoGraph.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public PreviewingVideoGraph mo7684zyhKqkFVOX(Context context, ColorInfo colorInfo, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List list, long j) throws VideoFrameProcessingException {
            try {
                return ((PreviewingVideoGraph.Factory) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor.Factory.class).newInstance(this.f11327zyhKqkFVOX)).mo7684zyhKqkFVOX(context, colorInfo, debugViewProvider, listener, executor, list, j);
            } catch (Exception e) {
                throw VideoFrameProcessingException.m7932zyhKqkFVOX(e);
            }
        }
    }

    public static final class ScaleAndRotateAccessor {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Method f11328EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Method f11329ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Constructor f11330zyhKqkFVOX;

        private ScaleAndRotateAccessor() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m11727EcrQTnpuWeUzy() throws ClassNotFoundException {
            if (f11330zyhKqkFVOX == null || f11328EcrQTnpuWeUzy == null || f11329ixm == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                f11330zyhKqkFVOX = cls.getConstructor(null);
                f11328EcrQTnpuWeUzy = cls.getMethod("setRotationDegrees", Float.TYPE);
                f11329ixm = cls.getMethod("build", null);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Effect m11728zyhKqkFVOX(float f) {
            try {
                m11727EcrQTnpuWeUzy();
                Object objNewInstance = f11330zyhKqkFVOX.newInstance(null);
                f11328EcrQTnpuWeUzy.invoke(objNewInstance, Float.valueOf(f));
                return (Effect) Assertions.m8066oBRSAaY(f11329ixm.invoke(objNewInstance, null));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public final class VideoSinkImpl implements VideoSink, Listener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11331EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Effect f11333RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f11334fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public long f11336lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f11338qkFVOXoB;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public long f11340puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f11341zyhKqkFVOX;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public long f11343zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Format f11344jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f11345qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public VideoFrameProcessor f11347oBRSAaY;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ArrayList f11339ixm = new ArrayList();

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public long f11342YbLdHgwGPDjtfZsN = -9223372036854775807L;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long f11332DjtfZs = -9223372036854775807L;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public VideoSink.Listener f11337RSAaYbLdHgwGP = VideoSink.Listener.f11516zyhKqkFVOX;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Executor f11335EcrQTnpuWeU = CompositingVideoSinkProvider.f11303EcrQTnpuWeU;

        public VideoSinkImpl(Context context) {
            this.f11341zyhKqkFVOX = context;
            this.f11331EcrQTnpuWeUzy = Util.m8327(context);
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public static /* synthetic */ void m11729VOXoBRSAa(VideoSinkImpl videoSinkImpl, VideoSink.Listener listener, VideoSize videoSize) {
            videoSinkImpl.getClass();
            listener.mo11862EcrQTnpuWeUzy(videoSinkImpl, videoSize);
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public static /* synthetic */ void m11730EcrQTnpuWeUz(VideoSinkImpl videoSinkImpl, VideoSink.Listener listener) {
            videoSinkImpl.getClass();
            listener.mo11864zyhKqkFVOX(videoSinkImpl);
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static /* synthetic */ void m11731hKqkFVOX(VideoSinkImpl videoSinkImpl, VideoSink.Listener listener) {
            videoSinkImpl.getClass();
            listener.mo11863ixm((VideoSink) Assertions.m8060lCixm(videoSinkImpl));
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isInitialized() {
            return this.f11347oBRSAaY != null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isReady() {
            return isInitialized() && CompositingVideoSinkProvider.this.m11713jtfZsNJMlC();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo11732EcrQTnpuWeUzy() {
            if (!isInitialized()) {
                return false;
            }
            long j = this.f11342YbLdHgwGPDjtfZsN;
            return j != -9223372036854775807L && CompositingVideoSinkProvider.this.m11701VOXoBRSAa(j);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void mo11733DjtfZs(float f) {
            CompositingVideoSinkProvider.this.m11703XoBRSAaYbLdHgw(f);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo11734RSAaYb() {
            CompositingVideoSinkProvider.this.f11311ixm.m11888YbLdHgwGPDjtfZsN();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void mo11735fZsNJMl(VideoFrameMetadataListener videoFrameMetadataListener) {
            CompositingVideoSinkProvider.this.m11705eUzyhK(videoFrameMetadataListener);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void mo11736EcrQTnpuWeU(boolean z) {
            if (isInitialized()) {
                this.f11347oBRSAaY.flush();
            }
            this.f11338qkFVOXoB = false;
            this.f11342YbLdHgwGPDjtfZsN = -9223372036854775807L;
            this.f11332DjtfZs = -9223372036854775807L;
            CompositingVideoSinkProvider.this.m11711AaYbLdHgwGPDjtfZ();
            if (z) {
                CompositingVideoSinkProvider.this.f11311ixm.m11884qkFVOXoB();
            }
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo11723lCixm(CompositingVideoSinkProvider compositingVideoSinkProvider) {
            final VideoSink.Listener listener = this.f11337RSAaYbLdHgwGP;
            this.f11335EcrQTnpuWeU.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // java.lang.Runnable
                public final void run() {
                    CompositingVideoSinkProvider.VideoSinkImpl.m11731hKqkFVOX(this.f11609hKqkFVOX, listener);
                }
            });
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final void m11737RSAaY() {
            if (this.f11344jtfZsNJMlC == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Effect effect = this.f11333RSAaYb;
            if (effect != null) {
                arrayList.add(effect);
            }
            arrayList.addAll(this.f11339ixm);
            Format format = (Format) Assertions.m8066oBRSAaY(this.f11344jtfZsNJMlC);
            ((VideoFrameProcessor) Assertions.m8060lCixm(this.f11347oBRSAaY)).m7933EcrQTnpuWeUzy(this.f11345qkFVOXoBRSAaY, arrayList, new FrameInfo.Builder(CompositingVideoSinkProvider.m11689EcrQTnpuWeUz(format.f7253VOXoBRSAa), format.f7266ixm, format.f7257lCixm).m7496EcrQTnpuWeUzy(format.f7274AaYbLdHgwGPDjtfZ).m7497zyhKqkFVOX());
            this.f11342YbLdHgwGPDjtfZsN = -9223372036854775807L;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public boolean mo11738lCixm() {
            return Util.m8333LdHgwGPDj(this.f11341zyhKqkFVOX);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void mo11739sNJMlCixm(Format format) {
            Assertions.m8065qkFVOXoBRSAaY(!isInitialized());
            this.f11347oBRSAaY = CompositingVideoSinkProvider.this.m11702RSAaY(format);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void mo11740DjtfZsNJMl(int i, Format format) {
            int i2;
            Format format2;
            Assertions.m8065qkFVOXoBRSAaY(isInitialized());
            if (i != 1 && i != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i);
            }
            CompositingVideoSinkProvider.this.f11311ixm.m11880EcrQTnpuWeU(format.f7276xm);
            if (i != 1 || Util.f8239zyhKqkFVOX >= 21 || (i2 = format.f7260sNJMlCixm) == -1 || i2 == 0) {
                this.f11333RSAaYb = null;
            } else if (this.f11333RSAaYb == null || (format2 = this.f11344jtfZsNJMlC) == null || format2.f7260sNJMlCixm != i2) {
                this.f11333RSAaYb = ScaleAndRotateAccessor.m11728zyhKqkFVOX(i2);
            }
            this.f11345qkFVOXoBRSAaY = i;
            this.f11344jtfZsNJMlC = format;
            if (this.f11338qkFVOXoB) {
                Assertions.m8065qkFVOXoBRSAaY(this.f11332DjtfZs != -9223372036854775807L);
                this.f11343zyhKq = this.f11332DjtfZs;
            } else {
                m11737RSAaY();
                this.f11338qkFVOXoB = true;
                this.f11343zyhKq = -9223372036854775807L;
            }
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo11724RSAaYbLdHgwGP(CompositingVideoSinkProvider compositingVideoSinkProvider) {
            final VideoSink.Listener listener = this.f11337RSAaYbLdHgwGP;
            this.f11335EcrQTnpuWeU.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // java.lang.Runnable
                public final void run() {
                    CompositingVideoSinkProvider.VideoSinkImpl.m11730EcrQTnpuWeUz(this.f11607hKqkFVOX, listener);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void mo11741qkFVOXoB() {
            CompositingVideoSinkProvider.this.m11707sNJMlCixm();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void mo11742ixm(long j, long j2) {
            this.f11334fZsNJMl |= (this.f11340puWeUzyhK == j && this.f11336lCixm == j2) ? false : true;
            this.f11340puWeUzyhK = j;
            this.f11336lCixm = j2;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo11743ixm() {
            CompositingVideoSinkProvider.this.m11706ZsNJMlCixm();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo11744puWeUzyhK(Surface surface, Size size) {
            CompositingVideoSinkProvider.this.m11708Cixm(surface, size);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Surface mo11745zyhKqkFVOX() {
            Assertions.m8065qkFVOXoBRSAaY(isInitialized());
            return ((VideoFrameProcessor) Assertions.m8060lCixm(this.f11347oBRSAaY)).m7936zyhKqkFVOX();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void mo11746YbLdHgwGPDjtfZsN() {
            CompositingVideoSinkProvider.this.f11311ixm.m11891qkFVOXoBRSAaY();
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final void m11747LdHgwGPDjtfZsNJM(long j) {
            if (this.f11334fZsNJMl) {
                CompositingVideoSinkProvider.this.m11699lCixm(this.f11336lCixm, j, this.f11340puWeUzyhK);
                this.f11334fZsNJMl = false;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public long mo11748zyhKq(long j, boolean z) {
            Assertions.m8065qkFVOXoBRSAaY(isInitialized());
            Assertions.m8065qkFVOXoBRSAaY(this.f11331EcrQTnpuWeUzy != -1);
            long j2 = this.f11343zyhKq;
            if (j2 != -9223372036854775807L) {
                if (!CompositingVideoSinkProvider.this.m11701VOXoBRSAa(j2)) {
                    return -9223372036854775807L;
                }
                m11737RSAaY();
                this.f11343zyhKq = -9223372036854775807L;
            }
            if (((VideoFrameProcessor) Assertions.m8060lCixm(this.f11347oBRSAaY)).m7934RSAaYb() >= this.f11331EcrQTnpuWeUzy || !((VideoFrameProcessor) Assertions.m8060lCixm(this.f11347oBRSAaY)).m7935ixm()) {
                return -9223372036854775807L;
            }
            long j3 = j - this.f11336lCixm;
            m11747LdHgwGPDjtfZsNJM(j3);
            this.f11332DjtfZs = j3;
            if (z) {
                this.f11342YbLdHgwGPDjtfZsN = j3;
            }
            return j * 1000;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public void mo11749AaYbLdHgwGPDjtfZ(boolean z) {
            CompositingVideoSinkProvider.this.f11311ixm.m11886puWeUzyhK(z);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo11750jtfZsNJMlC() {
            CompositingVideoSinkProvider.this.f11311ixm.m11887zyhKqkFVOX();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void mo11751xm(VideoSink.Listener listener, Executor executor) {
            this.f11337RSAaYbLdHgwGP = listener;
            this.f11335EcrQTnpuWeU = executor;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void mo11752qkFVOXoBRSAaY(long j, long j2) throws VideoSink.VideoSinkException {
            try {
                CompositingVideoSinkProvider.this.m11700EcrQTnpuWeU(j, j2);
            } catch (ExoPlaybackException e) {
                Format formatM7454eUzyhK = this.f11344jtfZsNJMlC;
                if (formatM7454eUzyhK == null) {
                    formatM7454eUzyhK = new Format.Builder().m7454eUzyhK();
                }
                throw new VideoSink.VideoSinkException(e, formatM7454eUzyhK);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void mo11753OXoBRSAaYbL(List list) {
            if (this.f11339ixm.equals(list)) {
                return;
            }
            m11755jtfZsNJMlC(list);
            m11737RSAaY();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo11754zyhKqkFVOX() {
            CompositingVideoSinkProvider.this.f11311ixm.m11877DjtfZs();
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo11725oBRSAaY(CompositingVideoSinkProvider compositingVideoSinkProvider, final VideoSize videoSize) {
            final VideoSink.Listener listener = this.f11337RSAaYbLdHgwGP;
            this.f11335EcrQTnpuWeU.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    CompositingVideoSinkProvider.VideoSinkImpl.m11729VOXoBRSAa(this.f11605hKqkFVOX, listener, videoSize);
                }
            });
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public void m11755jtfZsNJMlC(List list) {
            this.f11339ixm.clear();
            this.f11339ixm.addAll(list);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ void m11679RSAaYb(Runnable runnable) {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static ColorInfo m11689EcrQTnpuWeUz(ColorInfo colorInfo) {
        return (colorInfo == null || !colorInfo.m7358qkFVOXoBRSAaY()) ? ColorInfo.f7169puWeUzyhK : colorInfo;
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public VideoSink mo11698EcrQTnpuWeUzy() {
        return this.f11304EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m11699lCixm(long j, long j2, long j3) {
        this.f11309RSAaYbLdHgwGP = j;
        this.f11306RSAaYb.m11936puWeUzyhK(j2, j3);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m11700EcrQTnpuWeU(long j, long j2) {
        if (this.f11310qkFVOXoB == 0) {
            this.f11306RSAaYb.m11935lCixm(j, j2);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m11701VOXoBRSAa(long j) {
        return this.f11310qkFVOXoB == 0 && this.f11306RSAaYb.m11933RSAaYb(j);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final VideoFrameProcessor m11702RSAaY(Format format) throws VideoSink.VideoSinkException {
        Assertions.m8065qkFVOXoBRSAaY(this.f11315zyhKq == 0);
        ColorInfo colorInfoM11689EcrQTnpuWeUz = m11689EcrQTnpuWeUz(format.f7253VOXoBRSAa);
        if (colorInfoM11689EcrQTnpuWeUz.f7174ixm == 7 && Util.f8239zyhKqkFVOX < 34) {
            colorInfoM11689EcrQTnpuWeUz = colorInfoM11689EcrQTnpuWeUz.m7356zyhKqkFVOX().m7365oBRSAaY(6).m7362zyhKqkFVOX();
        }
        ColorInfo colorInfo = colorInfoM11689EcrQTnpuWeUz;
        final HandlerWrapper handlerWrapperMo8076RSAaYb = this.f11316jtfZsNJMlC.mo8076RSAaYb((Looper) Assertions.m8060lCixm(Looper.myLooper()), null);
        this.f11307fZsNJMl = handlerWrapperMo8076RSAaYb;
        try {
            PreviewingVideoGraph.Factory factory = this.f11318oBRSAaY;
            Context context = this.f11313zyhKqkFVOX;
            DebugViewProvider debugViewProvider = DebugViewProvider.f7185zyhKqkFVOX;
            Objects.requireNonNull(handlerWrapperMo8076RSAaYb);
            try {
                this.f11314YbLdHgwGPDjtfZsN = factory.mo7684zyhKqkFVOX(context, colorInfo, debugViewProvider, this, new Executor() { // from class: com.dev47apps.obsdroidcam.ႁù㱅òჀÿ㮘Cᇧµ㸽ñᨮåᚥiẨxᬨm㘶Ëᙖë㵛㽷㩪㫄㜰㷼㭢ጳᙎ㨿ጣ㥰ᦕ㬪㙶ₛ㾬㣴㠴Ἲ
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handlerWrapperMo8076RSAaYb.mo8134RSAaYb(runnable);
                    }
                }, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), 0L);
                Pair pair = this.f11305DjtfZs;
                if (pair != null) {
                    Surface surface = (Surface) pair.first;
                    Size size = (Size) pair.second;
                    m11704zyhKqkFVO(surface, size.m8280EcrQTnpuWeUzy(), size.m8281zyhKqkFVOX());
                }
                this.f11314YbLdHgwGPDjtfZsN.m7940oBRSAaY(0);
                this.f11315zyhKq = 1;
                return this.f11314YbLdHgwGPDjtfZsN.m7937RSAaYb(0);
            } catch (VideoFrameProcessingException e) {
                e = e;
                throw new VideoSink.VideoSinkException(e, format);
            }
        } catch (VideoFrameProcessingException e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m11703XoBRSAaYbLdHgw(float f) {
        this.f11306RSAaYb.m11938YbLdHgwGPDjtfZsN(f);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m11704zyhKqkFVO(Surface surface, int i, int i2) {
        if (this.f11314YbLdHgwGPDjtfZsN != null) {
            this.f11314YbLdHgwGPDjtfZsN.m7939jtfZsNJMlC(surface != null ? new SurfaceInfo(surface, i, i2) : null);
            this.f11311ixm.m11893zyhKqkFVOX(surface);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m11705eUzyhK(VideoFrameMetadataListener videoFrameMetadataListener) {
        this.f11308lCixm = videoFrameMetadataListener;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m11706ZsNJMlCixm() {
        if (this.f11315zyhKq == 2) {
            return;
        }
        HandlerWrapper handlerWrapper = this.f11307fZsNJMl;
        if (handlerWrapper != null) {
            handlerWrapper.mo8133DjtfZs(null);
        }
        PreviewingVideoGraph previewingVideoGraph = this.f11314YbLdHgwGPDjtfZsN;
        if (previewingVideoGraph != null) {
            previewingVideoGraph.m7938ixm();
        }
        this.f11305DjtfZs = null;
        this.f11315zyhKq = 2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m11707sNJMlCixm() {
        Size size = Size.f8214ixm;
        m11704zyhKqkFVO(null, size.m8280EcrQTnpuWeUzy(), size.m8281zyhKqkFVOX());
        this.f11305DjtfZs = null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m11708Cixm(Surface surface, Size size) {
        Pair pair = this.f11305DjtfZs;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) this.f11305DjtfZs.second).equals(size)) {
            return;
        }
        this.f11305DjtfZs = Pair.create(surface, size);
        m11704zyhKqkFVO(surface, size.m8280EcrQTnpuWeUzy(), size.m8281zyhKqkFVOX());
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public VideoFrameReleaseControl mo11709zyhKqkFVOX() {
        return this.f11311ixm;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m11710LdHgwGPDjtfZsNJM() {
        return this.f11315zyhKq == 1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m11711AaYbLdHgwGPDjtfZ() {
        if (m11710LdHgwGPDjtfZsNJM()) {
            this.f11310qkFVOXoB++;
            this.f11306RSAaYb.m11932EcrQTnpuWeUzy();
            ((HandlerWrapper) Assertions.m8060lCixm(this.f11307fZsNJMl)).mo8134RSAaYb(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20961hKqkFVOX.m11714hKqkFVOX();
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m11712xm(Listener listener) {
        this.f11317qkFVOXoBRSAaY.add(listener);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m11713jtfZsNJMlC() {
        return this.f11310qkFVOXoB == 0 && this.f11306RSAaYb.m11941oBRSAaY();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m11714hKqkFVOX() {
        int i = this.f11310qkFVOXoB - 1;
        this.f11310qkFVOXoB = i;
        if (i > 0) {
            return;
        }
        if (i < 0) {
            throw new IllegalStateException(String.valueOf(this.f11310qkFVOXoB));
        }
        this.f11306RSAaYb.m11932EcrQTnpuWeUzy();
    }

    public CompositingVideoSinkProvider(Builder builder) {
        Context context = builder.f11322zyhKqkFVOX;
        this.f11313zyhKqkFVOX = context;
        VideoSinkImpl videoSinkImpl = new VideoSinkImpl(context);
        this.f11304EcrQTnpuWeUzy = videoSinkImpl;
        Clock clock = builder.f11324oBRSAaY;
        this.f11316jtfZsNJMlC = clock;
        VideoFrameReleaseControl videoFrameReleaseControl = builder.f11319EcrQTnpuWeUzy;
        this.f11311ixm = videoFrameReleaseControl;
        videoFrameReleaseControl.m11883RSAaYbLdHgwGP(clock);
        this.f11306RSAaYb = new VideoFrameRenderControl(new FrameRendererImpl(), videoFrameReleaseControl);
        this.f11318oBRSAaY = (PreviewingVideoGraph.Factory) Assertions.m8060lCixm(builder.f11320RSAaYb);
        this.f11317qkFVOXoBRSAaY = new CopyOnWriteArraySet();
        this.f11315zyhKq = 0;
        m11712xm(videoSinkImpl);
    }
}
