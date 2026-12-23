package androidx.media3.exoplayer.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.dev47apps.obsdroidcam.AbstractC0784j7;
import com.dev47apps.obsdroidcam.AbstractC1279u7;
import com.dev47apps.obsdroidcam.AbstractC1459y7;
import com.dev47apps.obsdroidcam.AbstractC1579YbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.C6;
import com.dev47apps.obsdroidcam.N6;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.W6;
import com.dev47apps.obsdroidcam.Y6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetricsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final PlaybackSessionManager f9246EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public PlaybackMetrics.Builder f9249fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public PendingFormatUpdate f9250EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String f9251lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f9252VOXoBRSAa;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f9253lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f9254sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Format f9255DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public PendingFormatUpdate f9256RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Format f9258ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PlaybackSession f9259ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f9260EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f9262zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f9263YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public PlaybackException f9264zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f9265AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f9267xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public Format f9269OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public PendingFormatUpdate f9270zyhKqkFVOX;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f9272hKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Timeline.Window f9271oBRSAaY = new Timeline.Window();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Timeline.Period f9266jtfZsNJMlC = new Timeline.Period();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final HashMap f9261puWeUzyhK = new HashMap();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final HashMap f9268qkFVOXoBRSAaY = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f9248RSAaYb = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f9247DjtfZs = 0;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f9257qkFVOXoB = 0;

    public static final class ErrorInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f9273EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f9274zyhKqkFVOX;

        public ErrorInfo(int i, int i2) {
            this.f9274zyhKqkFVOX = i;
            this.f9273EcrQTnpuWeUzy = i2;
        }
    }

    public static final class PendingFormatUpdate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f9275EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f9276ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Format f9277zyhKqkFVOX;

        public PendingFormatUpdate(Format format, int i, String str) {
            this.f9277zyhKqkFVOX = format;
            this.f9275EcrQTnpuWeUzy = i;
            this.f9276ixm = str;
        }
    }

    public MediaMetricsListener(Context context, PlaybackSession playbackSession) {
        this.f9262zyhKqkFVOX = context.getApplicationContext();
        this.f9259ixm = playbackSession;
        DefaultPlaybackSessionManager defaultPlaybackSessionManager = new DefaultPlaybackSessionManager();
        this.f9246EcrQTnpuWeUzy = defaultPlaybackSessionManager;
        defaultPlaybackSessionManager.mo9687RSAaYb(this);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static DrmInitData m9711fZsNJMlCix(TnpuWeUzyhK tnpuWeUzyhK) {
        DrmInitData drmInitData;
        Oo it = tnpuWeUzyhK.iterator();
        while (it.hasNext()) {
            Tracks.Group group = (Tracks.Group) it.next();
            for (int i = 0; i < group.f7957zyhKqkFVOX; i++) {
                if (group.m7929jtfZsNJMlC(i) && (drmInitData = group.m7925EcrQTnpuWeUzy(i).f7278OXoBRSAaYbL) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public static int m9712JMlC(Context context) {
        switch (NetworkTypeObserver.m8195RSAaYb(context).m8203jtfZsNJMlC()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public static int m9713puWeUzyh(int i) {
        switch (Util.m8420Cixm(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public static int m9714tfZsNJ(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static int m9715hKqkFVO(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.f7200RSAaY; i++) {
            UUID uuid = drmInitData.m7377jtfZsNJMlC(i).f7205EcrQTnpuWeUz;
            if (uuid.equals(C.f7160RSAaYb)) {
                return 3;
            }
            if (uuid.equals(C.f7163oBRSAaY)) {
                return 2;
            }
            if (uuid.equals(C.f7161ixm)) {
                return 6;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public static ErrorInfo m9716EcrQTnpuWeUzyhK(PlaybackException playbackException, Context context, boolean z) {
        int i;
        boolean z2;
        if (playbackException.f7621hKqkFVOX == 1001) {
            return new ErrorInfo(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z2 = exoPlaybackException.f8806EcrQTnpuWeU == 1;
            i = exoPlaybackException.f8809OXoBRSAa;
        } else {
            i = 0;
            z2 = false;
        }
        Throwable th = (Throwable) Assertions.m8066oBRSAaY(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new ErrorInfo(35, 0);
            }
            if (z2 && i == 3) {
                return new ErrorInfo(15, 0);
            }
            if (z2 && i == 2) {
                return new ErrorInfo(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new ErrorInfo(13, Util.m8345LdHgwGPDjtfZ(((MediaCodecRenderer.DecoderInitializationException) th).f9999RSAaY));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new ErrorInfo(14, ((MediaCodecDecoderException) th).f9915VOXoBRSAa);
            }
            if (th instanceof OutOfMemoryError) {
                return new ErrorInfo(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new ErrorInfo(17, ((AudioSink.InitializationException) th).f9437hKqkFVOX);
            }
            if (th instanceof AudioSink.WriteException) {
                return new ErrorInfo(18, ((AudioSink.WriteException) th).f9442hKqkFVOX);
            }
            if (!(th instanceof MediaCodec.CryptoException)) {
                return new ErrorInfo(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new ErrorInfo(m9713puWeUzyh(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource.InvalidResponseCodeException) {
            return new ErrorInfo(5, ((HttpDataSource.InvalidResponseCodeException) th).f8427RSAaY);
        }
        if ((th instanceof HttpDataSource.InvalidContentTypeException) || (th instanceof ParserException)) {
            return new ErrorInfo(z ? 10 : 11, 0);
        }
        boolean z3 = th instanceof HttpDataSource.HttpDataSourceException;
        if (z3 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (NetworkTypeObserver.m8195RSAaYb(context).m8203jtfZsNJMlC() == 1) {
                return new ErrorInfo(3, 0);
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnknownHostException) {
                return new ErrorInfo(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new ErrorInfo(7, 0);
            }
            return (z3 && ((HttpDataSource.HttpDataSourceException) th).f8424VOXoBRSAa == 1) ? new ErrorInfo(4, 0) : new ErrorInfo(8, 0);
        }
        if (playbackException.f7621hKqkFVOX == 1002) {
            return new ErrorInfo(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new ErrorInfo(9, 0);
            }
            Throwable cause2 = ((Throwable) Assertions.m8066oBRSAaY(th.getCause())).getCause();
            return (Util.f8239zyhKqkFVOX >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new ErrorInfo(32, 0) : new ErrorInfo(31, 0);
        }
        Throwable th2 = (Throwable) Assertions.m8066oBRSAaY(th.getCause());
        int i2 = Util.f8239zyhKqkFVOX;
        if (i2 >= 21 && (th2 instanceof MediaDrm.MediaDrmStateException)) {
            int iM8345LdHgwGPDjtfZ = Util.m8345LdHgwGPDjtfZ(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
            return new ErrorInfo(m9713puWeUzyh(iM8345LdHgwGPDjtfZ), iM8345LdHgwGPDjtfZ);
        }
        if (i2 >= 23 && (th2 instanceof MediaDrmResetException)) {
            return new ErrorInfo(27, 0);
        }
        if (th2 instanceof NotProvisionedException) {
            return new ErrorInfo(24, 0);
        }
        if (th2 instanceof DeniedByServerException) {
            return new ErrorInfo(29, 0);
        }
        if (th2 instanceof UnsupportedDrmException) {
            return new ErrorInfo(23, 0);
        }
        return th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new ErrorInfo(28, 0) : new ErrorInfo(30, 0);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public static int m9717qkFVOXoBRSAaY(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f7356EcrQTnpuWeUzy;
        if (localConfiguration == null) {
            return 0;
        }
        int iM8395sNJMlC = Util.m8395sNJMlC(localConfiguration.f7459zyhKqkFVOX, localConfiguration.f7453EcrQTnpuWeUzy);
        if (iM8395sNJMlC == 0) {
            return 3;
        }
        if (iM8395sNJMlC != 1) {
            return iM8395sNJMlC != 2 ? 1 : 4;
        }
        return 5;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public static MediaMetricsListener m9718HgwGPDjtfZsNJMl(Context context) {
        MediaMetricsManager mediaMetricsManagerM21951zyhKqkFVOX = AbstractC1459y7.m21951zyhKqkFVOX(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM21951zyhKqkFVOX == null) {
            return null;
        }
        return new MediaMetricsListener(context, mediaMetricsManagerM21951zyhKqkFVOX.createPlaybackSession());
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final void m9720GPDjtfZsNJMl(int i, long j, Format format, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C6.m17163zyhKqkFVOX(i).setTimeSinceCreatedMillis(j - this.f9248RSAaYb);
        if (format != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(m9714tfZsNJ(i2));
            String str = format.f7264qkFVOXoB;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = format.f7273zyhKq;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = format.f7249fZsNJMl;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = format.f7251lCixm;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = format.f7266ixm;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = format.f7257lCixm;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = format.f7254RSAaY;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = format.f7272LdHgwGPDjtfZsNJM;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = format.f7248RSAaYb;
            if (str4 != null) {
                Pair pairM9719x9b5a29ab = m9719x9b5a29ab(str4);
                timeSinceCreatedMillis.setLanguage((String) pairM9719x9b5a29ab.first);
                Object obj = pairM9719x9b5a29ab.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = format.f7276xm;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f9252VOXoBRSAa = true;
        this.f9259ixm.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ void mo9509EcrQTnpuWeUzy(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22523ixm(this, eventTime, obj, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public /* synthetic */ void mo9510vIEcrQTnpuWeU(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22510Cixm(this, eventTime, mediaItem, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public /* synthetic */ void mo9511yhKqkFVOX(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22508qkFVOXoB(this, eventTime, i, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public /* synthetic */ void mo9512RSAaYbLdHg(AnalyticsListener.EventTime eventTime, int i, int i2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22507Cixm(this, eventTime, i, i2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public void mo9513yhKqkFVOXoB(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.f9267xm = mediaLoadData.f10395zyhKqkFVOX;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public /* synthetic */ void mo9514DjtfZs(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22521LdHgwGPDjtfZsNJM(this, eventTime, z);
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final int m9721sNJMl(Player player) {
        int iMo7482VOXoBRSAa = player.mo7482VOXoBRSAa();
        if (this.f9253lCixm) {
            return 5;
        }
        if (this.f9254sNJMlCixm) {
            return 13;
        }
        if (iMo7482VOXoBRSAa == 4) {
            return 11;
        }
        if (iMo7482VOXoBRSAa == 2) {
            int i = this.f9247DjtfZs;
            if (i == 0 || i == 2 || i == 12) {
                return 2;
            }
            if (player.mo7491YbLdHgwGPDjtfZsN()) {
                return player.mo7483XoBRSAaYbLdHgw() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iMo7482VOXoBRSAa == 3) {
            if (player.mo7491YbLdHgwGPDjtfZsN()) {
                return player.mo7483XoBRSAaYbLdHgw() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iMo7482VOXoBRSAa != 1 || this.f9247DjtfZs == 0) {
            return this.f9247DjtfZs;
        }
        return 12;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public /* synthetic */ void mo9515hKqkFVOXoB(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22502DjtfZsNJMl(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public /* synthetic */ void mo9516fZsNJMlCixm(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22482fZsNJMl(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public /* synthetic */ void mo9517lCixm(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC1579YbLdHgwGPDjtfZ.m22509sNJMlCixm(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public /* synthetic */ void mo9518EcrQTnpuW(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22501sNJMlCixm(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* synthetic */ void mo9519RSAaYb(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC1579YbLdHgwGPDjtfZ.m22520YbLdHgwGPDjtfZsN(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public /* synthetic */ void mo9520(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22528qkFVOXoBRSAaY(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public /* synthetic */ void mo9521x30d4d93a(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22474RSAaYbLdHg(this, eventTime, exc);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m9722lCixm(AnalyticsListener.Events events) {
        for (int i = 0; i < events.m9584RSAaYb(); i++) {
            int iM9583EcrQTnpuWeUzy = events.m9583EcrQTnpuWeUzy(i);
            AnalyticsListener.EventTime eventTimeM9585ixm = events.m9585ixm(iM9583EcrQTnpuWeUzy);
            if (iM9583EcrQTnpuWeUzy == 0) {
                this.f9246EcrQTnpuWeUzy.mo9692puWeUzyhK(eventTimeM9585ixm);
            } else if (iM9583EcrQTnpuWeUzy == 11) {
                this.f9246EcrQTnpuWeUzy.mo9695qkFVOXoBRSAaY(eventTimeM9585ixm, this.f9263YbLdHgwGPDjtfZsN);
            } else {
                this.f9246EcrQTnpuWeUzy.mo9686EcrQTnpuWeUzy(eventTimeM9585ixm);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public /* synthetic */ void mo9522fZsNJMl(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22529OXoBRSAaYbL(this, eventTime, i, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public /* synthetic */ void mo9523xb13f1487(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC1579YbLdHgwGPDjtfZ.m22506RSAaYbLdHgwGP(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public /* synthetic */ void mo9524EcrQTnpuWeU(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22512ixm(this, eventTime);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final boolean m9723LdHgwGPDj(PendingFormatUpdate pendingFormatUpdate) {
        return pendingFormatUpdate != null && pendingFormatUpdate.f9276ixm.equals(this.f9246EcrQTnpuWeUzy.mo9691ixm());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public /* synthetic */ void mo9525Cixm(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22534Cixm(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public /* synthetic */ void mo9526OXoBRS(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22536Cixm(this, eventTime, i);
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final void m9724kFVOXoB(Player player, AnalyticsListener.Events events, long j) {
        if (player.mo7482VOXoBRSAa() != 2) {
            this.f9253lCixm = false;
        }
        if (player.mo7484lCixm() == null) {
            this.f9254sNJMlCixm = false;
        } else if (events.m9586zyhKqkFVOX(10)) {
            this.f9254sNJMlCixm = true;
        }
        int iM9721sNJMl = m9721sNJMl(player);
        if (this.f9247DjtfZs != iM9721sNJMl) {
            this.f9247DjtfZs = iM9721sNJMl;
            this.f9252VOXoBRSAa = true;
            this.f9259ixm.reportPlaybackStateEvent(AbstractC1279u7.m21563zyhKqkFVOX().setState(this.f9247DjtfZs).setTimeSinceCreatedMillis(j - this.f9248RSAaYb).build());
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo9725lCixm(AnalyticsListener.EventTime eventTime, String str, String str2) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public /* synthetic */ void mo9527AaYbLdH(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22535jtfZsNJMlC(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public /* synthetic */ void mo9528zyhKq(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22499SAaYbLdH(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public /* synthetic */ void mo9529EcrQTnpuWeU(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22515YbLdHgwG(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo9530VOXoBRSAa(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f9265AaYbLdHgwGPDjtfZ += decoderCounters.f8731qkFVOXoBRSAaY;
        this.f9272hKqkFVOX += decoderCounters.f8732oBRSAaY;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public /* synthetic */ void mo9531LdHgwGPDjtfZ(AnalyticsListener.EventTime eventTime, long j, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22481x30d4d93a(this, eventTime, j, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public /* synthetic */ void mo9532RSAaY(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22505YbLdHgwGPDjtfZsN(this, eventTime, z, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public /* synthetic */ void mo9533XoBRSAaYbLdHgw(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22495zyhKqkFVO(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public /* synthetic */ void mo9534zyhKqkFVO(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22472EcrQTnpuWeUzy(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public void mo9726kFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, String str) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public /* synthetic */ void mo9535lCixm(AnalyticsListener.EventTime eventTime, int i, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22514EcrQTnpuWeUz(this, eventTime, i, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public /* synthetic */ void mo9536eUzyhK(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AbstractC1579YbLdHgwGPDjtfZ.m22519zyhK(this, eventTime, tracks);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public /* synthetic */ void mo9537SAaYbLdH(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC1579YbLdHgwGPDjtfZ.m22531zyhKqkFVOX(this, eventTime, deviceInfo);
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void m9727TnpuWeUzyhK(Player player, AnalyticsListener.Events events, long j) {
        if (events.m9586zyhKqkFVOX(2)) {
            Tracks tracksMo7492LdHgwGPDjtfZsNJM = player.mo7492LdHgwGPDjtfZsNJM();
            boolean zM7923EcrQTnpuWeUzy = tracksMo7492LdHgwGPDjtfZsNJM.m7923EcrQTnpuWeUzy(2);
            boolean zM7923EcrQTnpuWeUzy2 = tracksMo7492LdHgwGPDjtfZsNJM.m7923EcrQTnpuWeUzy(1);
            boolean zM7923EcrQTnpuWeUzy3 = tracksMo7492LdHgwGPDjtfZsNJM.m7923EcrQTnpuWeUzy(3);
            if (zM7923EcrQTnpuWeUzy || zM7923EcrQTnpuWeUzy2 || zM7923EcrQTnpuWeUzy3) {
                if (!zM7923EcrQTnpuWeUzy) {
                    m9737(j, null, 0);
                }
                if (!zM7923EcrQTnpuWeUzy2) {
                    m9735npuWeUzy(j, null, 0);
                }
                if (!zM7923EcrQTnpuWeUzy3) {
                    m9733qkFVOXoBRSAaY(j, null, 0);
                }
            }
        }
        if (m9723LdHgwGPDj(this.f9256RSAaYbLdHgwGP)) {
            PendingFormatUpdate pendingFormatUpdate = this.f9256RSAaYbLdHgwGP;
            Format format = pendingFormatUpdate.f9277zyhKqkFVOX;
            if (format.f7257lCixm != -1) {
                m9737(j, format, pendingFormatUpdate.f9275EcrQTnpuWeUzy);
                this.f9256RSAaYbLdHgwGP = null;
            }
        }
        if (m9723LdHgwGPDj(this.f9250EcrQTnpuWeU)) {
            PendingFormatUpdate pendingFormatUpdate2 = this.f9250EcrQTnpuWeU;
            m9735npuWeUzy(j, pendingFormatUpdate2.f9277zyhKqkFVOX, pendingFormatUpdate2.f9275EcrQTnpuWeUzy);
            this.f9250EcrQTnpuWeU = null;
        }
        if (m9723LdHgwGPDj(this.f9270zyhKqkFVOX)) {
            PendingFormatUpdate pendingFormatUpdate3 = this.f9270zyhKqkFVOX;
            m9733qkFVOXoBRSAaY(j, pendingFormatUpdate3.f9277zyhKqkFVOX, pendingFormatUpdate3.f9275EcrQTnpuWeUzy);
            this.f9270zyhKqkFVOX = null;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public /* synthetic */ void mo9538ZsNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22496kFVOXoBRSAaY(this, eventTime, str, j);
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m9728XoBRSAaYbLdH(Player player, AnalyticsListener.Events events) {
        DrmInitData drmInitDataM9711fZsNJMlCix;
        if (events.m9586zyhKqkFVOX(0)) {
            AnalyticsListener.EventTime eventTimeM9585ixm = events.m9585ixm(0);
            if (this.f9249fZsNJMl != null) {
                m9731RSAaYbLdHgwGPDjt(eventTimeM9585ixm.f9202EcrQTnpuWeUzy, eventTimeM9585ixm.f9203RSAaYb);
            }
        }
        if (events.m9586zyhKqkFVOX(2) && this.f9249fZsNJMl != null && (drmInitDataM9711fZsNJMlCix = m9711fZsNJMlCix(player.mo7492LdHgwGPDjtfZsNJM().m7924zyhKqkFVOX())) != null) {
            W6.m19262zyhKqkFVOX(Util.m8338lCixm(this.f9249fZsNJMl)).setDrmType(m9715hKqkFVO(drmInitDataM9711fZsNJMlCix));
        }
        if (events.m9586zyhKqkFVOX(1011)) {
            this.f9260EcrQTnpuWeUz++;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public /* synthetic */ void mo9539sNJMlCixm(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22503x6428a58a(this, eventTime, i);
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public LogSessionId m9729zyhKq() {
        return this.f9259ixm.getSessionId();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public /* synthetic */ void mo9540DjtfZsNJMl(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        AbstractC1579YbLdHgwGPDjtfZ.m22538oBRSAaYb(this, eventTime, i, i2, i3, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo9541x6428a58a(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        PendingFormatUpdate pendingFormatUpdate = this.f9256RSAaYbLdHgwGP;
        if (pendingFormatUpdate != null) {
            Format format = pendingFormatUpdate.f9277zyhKqkFVOX;
            if (format.f7257lCixm == -1) {
                this.f9256RSAaYbLdHgwGP = new PendingFormatUpdate(format.m7402zyhKqkFVOX().m7475oBRSAaYbLdHgwGPD(videoSize.f7968zyhKqkFVOX).m7474tfZsNJMlCixm(videoSize.f7965EcrQTnpuWeUzy).m7454eUzyhK(), pendingFormatUpdate.f9275EcrQTnpuWeUzy, pendingFormatUpdate.f9276ixm);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void mo9730OXoBRSAa(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
        if ((mediaPeriodId == null || !mediaPeriodId.m10936ixm()) && str.equals(this.f9251lCixm)) {
            m9736Cixm();
        }
        this.f9268qkFVOXoBRSAaY.remove(str);
        this.f9261puWeUzyhK.remove(str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public /* synthetic */ void mo9542YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22494XoBRSAaYbLdHgw(this, eventTime, mediaMetadata);
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m9731RSAaYbLdHgwGPDjt(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        int iMo7772EcrQTnpuWeUzy;
        PlaybackMetrics.Builder builder = this.f9249fZsNJMl;
        if (mediaPeriodId == null || (iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX)) == -1) {
            return;
        }
        timeline.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, this.f9266jtfZsNJMlC);
        timeline.m7844zyhKq(this.f9266jtfZsNJMlC.f7796ixm, this.f9271oBRSAaY);
        builder.setStreamType(m9717qkFVOXoBRSAaY(this.f9271oBRSAaY.f7829ixm));
        Timeline.Window window = this.f9271oBRSAaY;
        if (window.f7828qkFVOXoB != -9223372036854775807L && !window.f7832YbLdHgwGPDjtfZsN && !window.f7826lCixm && !window.m7874jtfZsNJMlC()) {
            builder.setMediaDurationMillis(this.f9271oBRSAaY.m7871RSAaYb());
        }
        builder.setPlaybackType(this.f9271oBRSAaY.m7874jtfZsNJMlC() ? 2 : 1);
        this.f9252VOXoBRSAa = true;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public /* synthetic */ void mo9543RSAaYbLdHgwGP(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC1579YbLdHgwGPDjtfZ.m22484EcrQTnpuWeU(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public void mo9544Cixm(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        if (eventTime.f9203RSAaYb == null) {
            return;
        }
        PendingFormatUpdate pendingFormatUpdate = new PendingFormatUpdate((Format) Assertions.m8066oBRSAaY(mediaLoadData.f10394ixm), mediaLoadData.f10393RSAaYb, this.f9246EcrQTnpuWeUzy.mo9697oBRSAaY(eventTime.f9202EcrQTnpuWeUzy, (MediaSource.MediaPeriodId) Assertions.m8066oBRSAaY(eventTime.f9203RSAaYb)));
        int i = mediaLoadData.f10392EcrQTnpuWeUzy;
        if (i != 0) {
            if (i == 1) {
                this.f9250EcrQTnpuWeU = pendingFormatUpdate;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.f9270zyhKqkFVOX = pendingFormatUpdate;
                return;
            }
        }
        this.f9256RSAaYbLdHgwGP = pendingFormatUpdate;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public /* synthetic */ void mo9545qkFVOXoB(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22498eUzyhK(this, eventTime, metadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public /* synthetic */ void mo9546HgwGPDjtf(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22473vIEcrQTnpuWeU(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public /* synthetic */ void mo9547sNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22530JMlC(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public /* synthetic */ void mo9548Cixm(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22497lCixm(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public void mo9732xm(AnalyticsListener.EventTime eventTime, String str) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
        if (mediaPeriodId == null || !mediaPeriodId.m10936ixm()) {
            m9736Cixm();
            this.f9251lCixm = str;
            this.f9249fZsNJMl = Y6.m19408zyhKqkFVOX().setPlayerName("AndroidXMedia3").setPlayerVersion("1.4.1");
            m9731RSAaYbLdHgwGPDjt(eventTime.f9202EcrQTnpuWeUzy, eventTime.f9203RSAaYb);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public /* synthetic */ void mo9549ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22500ZsNJMlCixm(this, eventTime, z);
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m9733qkFVOXoBRSAaY(long j, Format format, int i) {
        if (Util.m8380ixm(this.f9258ixm, format)) {
            return;
        }
        if (this.f9258ixm == null && i == 0) {
            i = 1;
        }
        this.f9258ixm = format;
        m9720GPDjtfZsNJMl(2, j, format, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo9550ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22493RSAaY(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public /* synthetic */ void mo9551EcrQTnpuWeUz(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22504OXoBRSAa(this, eventTime, z, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public /* synthetic */ void mo9552YbLdHgwG(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22526jtfZsNJMlC(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public /* synthetic */ void mo9553qkFVOXoB(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC1579YbLdHgwGPDjtfZ.m22488AaYbLdH(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public /* synthetic */ void mo9554YbLdHgw(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22490EcrQTnpuWeU(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ void mo9555puWeUzyhK(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC1579YbLdHgwGPDjtfZ.m22478EcrQTnpuW(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo9556zyhKqkFVOX(AnalyticsListener.EventTime eventTime, String str, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22513ixm(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public /* synthetic */ void mo9557zyhK(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22489zyhKq(this, eventTime);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final void m9734EcrQTnpuWeUzy(long j) {
        PlaybackException playbackException = this.f9264zyhKq;
        if (playbackException == null) {
            return;
        }
        ErrorInfo errorInfoM9716EcrQTnpuWeUzyhK = m9716EcrQTnpuWeUzyhK(playbackException, this.f9262zyhKqkFVOX, this.f9267xm == 4);
        this.f9259ixm.reportPlaybackErrorEvent(AbstractC0784j7.m20559zyhKqkFVOX().setTimeSinceCreatedMillis(j - this.f9248RSAaYb).setErrorCode(errorInfoM9716EcrQTnpuWeUzyhK.f9274zyhKqkFVOX).setSubErrorCode(errorInfoM9716EcrQTnpuWeUzyhK.f9273EcrQTnpuWeUzy).setException(playbackException).build());
        this.f9252VOXoBRSAa = true;
        this.f9264zyhKq = null;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m9735npuWeUzy(long j, Format format, int i) {
        if (Util.m8380ixm(this.f9255DjtfZsNJMl, format)) {
            return;
        }
        if (this.f9255DjtfZsNJMl == null && i == 0) {
            i = 1;
        }
        this.f9255DjtfZsNJMl = format;
        m9720GPDjtfZsNJMl(0, j, format, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public /* synthetic */ void mo9558YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22483xb13f1487(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public /* synthetic */ void mo9559sNJMlC(AnalyticsListener.EventTime eventTime, float f) {
        AbstractC1579YbLdHgwGPDjtfZ.m22511xm(this, eventTime, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public /* synthetic */ void mo9560LdHgwGPDjtfZsNJM(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22540hKqkFVOX(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public void mo9561MlCixm(Player player, AnalyticsListener.Events events) {
        if (events.m9584RSAaYb() == 0) {
            return;
        }
        m9722lCixm(events);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m9728XoBRSAaYbLdH(player, events);
        m9734EcrQTnpuWeUzy(jElapsedRealtime);
        m9727TnpuWeUzyhK(player, events, jElapsedRealtime);
        m9738fZsNJMl(jElapsedRealtime);
        m9724kFVOXoB(player, events, jElapsedRealtime);
        if (events.m9586zyhKqkFVOX(1028)) {
            this.f9246EcrQTnpuWeUzy.mo9693zyhKqkFVOX(events.m9585ixm(1028));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public /* synthetic */ void mo9562ixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22537tfZsNJMlCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public /* synthetic */ void mo9563zyhKq(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22485Cixm(this, eventTime, mediaLoadData);
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m9736Cixm() {
        PlaybackMetrics.Builder builder = this.f9249fZsNJMl;
        if (builder != null && this.f9252VOXoBRSAa) {
            builder.setAudioUnderrunCount(this.f9260EcrQTnpuWeUz);
            this.f9249fZsNJMl.setVideoFramesDropped(this.f9265AaYbLdHgwGPDjtfZ);
            this.f9249fZsNJMl.setVideoFramesPlayed(this.f9272hKqkFVOX);
            Long l = (Long) this.f9268qkFVOXoBRSAaY.get(this.f9251lCixm);
            this.f9249fZsNJMl.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f9261puWeUzyhK.get(this.f9251lCixm);
            this.f9249fZsNJMl.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.f9249fZsNJMl.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.f9259ixm.reportPlaybackMetrics(this.f9249fZsNJMl.build());
        }
        this.f9249fZsNJMl = null;
        this.f9251lCixm = null;
        this.f9260EcrQTnpuWeUz = 0;
        this.f9265AaYbLdHgwGPDjtfZ = 0;
        this.f9272hKqkFVOX = 0;
        this.f9269OXoBRSAaYbL = null;
        this.f9255DjtfZsNJMl = null;
        this.f9258ixm = null;
        this.f9252VOXoBRSAa = false;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m9737(long j, Format format, int i) {
        if (Util.m8380ixm(this.f9269OXoBRSAaYbL, format)) {
            return;
        }
        if (this.f9269OXoBRSAaYbL == null && i == 0) {
            i = 1;
        }
        this.f9269OXoBRSAaYbL = format;
        m9720GPDjtfZsNJMl(1, j, format, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public /* synthetic */ void mo9564AaYbLdHgwGPDjtfZ(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22527xm(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* synthetic */ void mo9565jtfZsNJMlC(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC1579YbLdHgwGPDjtfZ.m22532oBRSAaY(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public /* synthetic */ void mo9566xm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22492LdHgwGPDjtfZ(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public /* synthetic */ void mo9567qkFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC1579YbLdHgwGPDjtfZ.m22475DjtfZs(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo9568OXoBRSAaYbL(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        this.f9264zyhKq = playbackException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public void mo9569JMlC(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (i == 1) {
            this.f9253lCixm = true;
        }
        this.f9263YbLdHgwGPDjtfZsN = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public /* synthetic */ void mo9570Cixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22487lCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public /* synthetic */ void mo9571bLdHgwGPDjtfZs(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC1579YbLdHgwGPDjtfZ.m22517puWeUzyhK(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public /* synthetic */ void mo9572zyhKqkFVOX(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22480(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ void mo9573oBRSAaY(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22516YbLdHgw(this, eventTime, playbackParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public /* synthetic */ void mo9574VOXoBRSAaYb(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22479RSAaYb(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public /* synthetic */ void mo9575Cixm(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AbstractC1579YbLdHgwGPDjtfZ.m22518zyhKqkFVOX(this, eventTime, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo9576jtfZsNJMlC(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
        if (mediaPeriodId != null) {
            String strMo9697oBRSAaY = this.f9246EcrQTnpuWeUzy.mo9697oBRSAaY(eventTime.f9202EcrQTnpuWeUzy, (MediaSource.MediaPeriodId) Assertions.m8066oBRSAaY(mediaPeriodId));
            Long l = (Long) this.f9261puWeUzyhK.get(strMo9697oBRSAaY);
            Long l2 = (Long) this.f9268qkFVOXoBRSAaY.get(strMo9697oBRSAaY);
            this.f9261puWeUzyhK.put(strMo9697oBRSAaY, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.f9268qkFVOXoBRSAaY.put(strMo9697oBRSAaY, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public /* synthetic */ void mo9577Cixm(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22522MlCixm(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public /* synthetic */ void mo9578tfZsNJMlCixm(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22525AaYbLdHgwGPDjtfZ(this, eventTime, exc);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final void m9738fZsNJMl(long j) {
        int iM9712JMlC = m9712JMlC(this.f9262zyhKqkFVOX);
        if (iM9712JMlC != this.f9257qkFVOXoB) {
            this.f9257qkFVOXoB = iM9712JMlC;
            this.f9259ixm.reportNetworkEvent(N6.m18293zyhKqkFVOX().setNetworkType(iM9712JMlC).setTimeSinceCreatedMillis(j - this.f9248RSAaYb).build());
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public /* synthetic */ void mo9579oBRSAaYbLdHgwGPD(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22486OXoBRS(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public /* synthetic */ void mo9580oBRSAaYb(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22539jtfZsNJMl(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public /* synthetic */ void mo9581jtfZsNJMl(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC1579YbLdHgwGPDjtfZ.m22524zyhKq(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public /* synthetic */ void mo9582hKqkFVOX(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22477lCixm(this, eventTime, loadEventInfo, mediaLoadData);
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static Pair m9719x9b5a29ab(String str) {
        String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(str, RUOsaeAVubb.QlPpsyQPMvddxv);
        return Pair.create(strArrM8412DjtfZsNJ[0], strArrM8412DjtfZsNJ.length >= 2 ? strArrM8412DjtfZsNJ[1] : null);
    }
}
