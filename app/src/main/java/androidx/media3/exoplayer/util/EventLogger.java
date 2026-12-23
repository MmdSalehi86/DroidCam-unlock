package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import com.dev47apps.obsdroidcam.AbstractC1579YbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class EventLogger implements AnalyticsListener {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final NumberFormat f11292oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Timeline.Window f11293EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f11294RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Timeline.Period f11295ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f11296zyhKqkFVOX;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f11292oBRSAaY = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger() {
        this("EventLogger");
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public static String m11643LdHgwGPDj(int i) {
        if (i == 0) {
            return "REPEAT";
        }
        if (i == 1) {
            return "AUTO";
        }
        if (i != 2) {
            return i != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m11644lCixm(AudioSink.AudioTrackConfig audioTrackConfig) {
        return audioTrackConfig.f9431zyhKqkFVOX + "," + audioTrackConfig.f9430ixm + "," + audioTrackConfig.f9428EcrQTnpuWeUzy + "," + audioTrackConfig.f9429RSAaYb + "," + audioTrackConfig.f9433oBRSAaY + "," + audioTrackConfig.f9432jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static String m11645fZsNJMlCix(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "BUFFERING";
        }
        if (i != 3) {
            return i != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public static String m11646puWeUzyh(int i) {
        if (i == 0) {
            return "OFF";
        }
        if (i != 1) {
            return i != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static String m11647hKqkFVO(long j) {
        return j == -9223372036854775807L ? "?" : f11292oBRSAaY.format(j / 1000.0f);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static String m11648OXoBRSAa(int i) {
        switch (i) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return "REMOVE";
            case 5:
                return "INTERNAL";
            case 6:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public static String m11649EcrQTnpuWeUzyhK(int i) {
        if (i != 0) {
            return i != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public static String m11650Cixm(int i) {
        if (i != 0) {
            return i != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        return "NONE";
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public static String m11651HgwGPDjtfZsNJMl(int i) {
        if (i == 1) {
            return "USER_REQUEST";
        }
        if (i == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i != 4) {
            return i != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static String m11652x9b5a29ab(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo9509EcrQTnpuWeUzy(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        m11655JMlC(eventTime, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public void mo9510vIEcrQTnpuWeU(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        m11661qkFVOXoBRSAaY("mediaItem [" + m11659xm(eventTime) + ", reason=" + m11643LdHgwGPDj(i) + "]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public void mo9511yhKqkFVOX(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        m11656tfZsNJ(eventTime, "audioTrackUnderrun", i + ", " + j + ", " + j2, null);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public void mo9512RSAaYbLdHg(AnalyticsListener.EventTime eventTime, int i, int i2) {
        m11655JMlC(eventTime, "surfaceSize", i + ", " + i2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public void mo9513yhKqkFVOXoB(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        m11660EcrQTnpuWeUzy(eventTime, "loadError", iOException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo9514DjtfZs(AnalyticsListener.EventTime eventTime, boolean z) {
        m11655JMlC(eventTime, "isPlaying", Boolean.toString(z));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public void mo9515hKqkFVOXoB(AnalyticsListener.EventTime eventTime) {
        m11658zyhKq(eventTime, "drmKeysLoaded");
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
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo9519RSAaYb(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        m11655JMlC(eventTime, "audioTrackInit", m11644lCixm(audioTrackConfig));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public void mo9520(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m11658zyhKq(eventTime, "audioEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public /* synthetic */ void mo9521x30d4d93a(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22474RSAaYbLdHg(this, eventTime, exc);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m11653lCixm(AnalyticsListener.EventTime eventTime, String str, Throwable th) {
        m11662fZsNJMl(m11657kFVOXoBRSAaY(eventTime, str, null, th));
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
    public void mo9524EcrQTnpuWeU(AnalyticsListener.EventTime eventTime) {
        m11658zyhKq(eventTime, "drmKeysRemoved");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public /* synthetic */ void mo9525Cixm(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22534Cixm(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo9526OXoBRS(AnalyticsListener.EventTime eventTime, int i) {
        m11655JMlC(eventTime, "repeatMode", m11646puWeUzyh(i));
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final void m11654kFVOXoB(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m7637jtfZsNJMlC(); i++) {
            m11661qkFVOXoBRSAaY(str + metadata.m7638oBRSAaY(i));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo9527AaYbLdH(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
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
        m11658zyhKq(eventTime, "videoDisabled");
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m11655JMlC(AnalyticsListener.EventTime eventTime, String str, String str2) {
        m11661qkFVOXoBRSAaY(m11657kFVOXoBRSAaY(eventTime, str, str2, null));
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
    public void mo9533XoBRSAaYbLdHgw(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public /* synthetic */ void mo9534zyhKqkFVO(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22472EcrQTnpuWeUzy(this, eventTime, exc);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m11656tfZsNJ(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        m11662fZsNJMl(m11657kFVOXoBRSAaY(eventTime, str, str2, th));
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final String m11657kFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, String str, String str2, Throwable th) {
        String str3 = str + " [" + m11659xm(eventTime);
        if (th instanceof PlaybackException) {
            str3 = str3 + ", errorCode=" + ((PlaybackException) th).m7664zyhKqkFVOX();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String strM8170oBRSAaY = Log.m8170oBRSAaY(th);
        if (!TextUtils.isEmpty(strM8170oBRSAaY)) {
            str3 = str3 + "\n  " + strM8170oBRSAaY.replace("\n", "\n  ") + '\n';
        }
        return str3 + "]";
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo9535lCixm(AnalyticsListener.EventTime eventTime, int i, long j) {
        m11655JMlC(eventTime, "droppedFrames", Integer.toString(i));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public void mo9536eUzyhK(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        Metadata metadata;
        m11661qkFVOXoBRSAaY("tracks [" + m11659xm(eventTime));
        TnpuWeUzyhK tnpuWeUzyhKM7924zyhKqkFVOX = tracks.m7924zyhKqkFVOX();
        for (int i = 0; i < tnpuWeUzyhKM7924zyhKqkFVOX.size(); i++) {
            Tracks.Group group = (Tracks.Group) tnpuWeUzyhKM7924zyhKqkFVOX.get(i);
            m11661qkFVOXoBRSAaY("  group [");
            for (int i2 = 0; i2 < group.f7957zyhKqkFVOX; i2++) {
                m11661qkFVOXoBRSAaY("    " + m11652x9b5a29ab(group.m7929jtfZsNJMlC(i2)) + " Track:" + i2 + ", " + Format.m7398qkFVOXoBRSAaY(group.m7925EcrQTnpuWeUzy(i2)) + ", supported=" + Util.m8421tfZsNJMlCixm(group.m7927ixm(i2)));
            }
            m11661qkFVOXoBRSAaY("  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < tnpuWeUzyhKM7924zyhKqkFVOX.size(); i3++) {
            Tracks.Group group2 = (Tracks.Group) tnpuWeUzyhKM7924zyhKqkFVOX.get(i3);
            for (int i4 = 0; !z && i4 < group2.f7957zyhKqkFVOX; i4++) {
                if (group2.m7929jtfZsNJMlC(i4) && (metadata = group2.m7925EcrQTnpuWeUzy(i4).f7271YbLdHgwGPDjtfZsN) != null && metadata.m7637jtfZsNJMlC() > 0) {
                    m11661qkFVOXoBRSAaY("  Metadata [");
                    m11654kFVOXoB(metadata, "    ");
                    m11661qkFVOXoBRSAaY("  ]");
                    z = true;
                }
            }
        }
        m11661qkFVOXoBRSAaY("]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public /* synthetic */ void mo9537SAaYbLdH(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC1579YbLdHgwGPDjtfZ.m22531zyhKqkFVOX(this, eventTime, deviceInfo);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public /* synthetic */ void mo9538ZsNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22496kFVOXoBRSAaY(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public /* synthetic */ void mo9539sNJMlCixm(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22503x6428a58a(this, eventTime, i);
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m11658zyhKq(AnalyticsListener.EventTime eventTime, String str) {
        m11661qkFVOXoBRSAaY(m11657kFVOXoBRSAaY(eventTime, str, null, null));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public /* synthetic */ void mo9540DjtfZsNJMl(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        AbstractC1579YbLdHgwGPDjtfZ.m22538oBRSAaYb(this, eventTime, i, i2, i3, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo9541x6428a58a(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        m11655JMlC(eventTime, "videoSize", videoSize.f7968zyhKqkFVOX + ", " + videoSize.f7965EcrQTnpuWeUzy);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public /* synthetic */ void mo9542YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22494XoBRSAaYbLdHgw(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public /* synthetic */ void mo9543RSAaYbLdHgwGP(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC1579YbLdHgwGPDjtfZ.m22484EcrQTnpuWeU(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public void mo9544Cixm(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m11655JMlC(eventTime, "downstreamFormat", Format.m7398qkFVOXoBRSAaY(mediaLoadData.f10394ixm));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo9545qkFVOXoB(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        m11661qkFVOXoBRSAaY("metadata [" + m11659xm(eventTime));
        m11654kFVOXoB(metadata, "  ");
        m11661qkFVOXoBRSAaY("]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public void mo9546HgwGPDjtf(AnalyticsListener.EventTime eventTime, boolean z) {
        m11655JMlC(eventTime, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public void mo9547sNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        m11655JMlC(eventTime, "videoDecoderInitialized", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public void mo9548Cixm(AnalyticsListener.EventTime eventTime) {
        m11658zyhKq(eventTime, "drmKeysRestored");
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final String m11659xm(AnalyticsListener.EventTime eventTime) {
        String str = "window=" + eventTime.f9206ixm;
        if (eventTime.f9203RSAaYb != null) {
            str = str + ", period=" + eventTime.f9202EcrQTnpuWeUzy.mo7772EcrQTnpuWeUzy(eventTime.f9203RSAaYb.f10408zyhKqkFVOX);
            if (eventTime.f9203RSAaYb.m10936ixm()) {
                str = (str + ", adGroup=" + eventTime.f9203RSAaYb.f10405EcrQTnpuWeUzy) + ", ad=" + eventTime.f9203RSAaYb.f10407ixm;
            }
        }
        return "eventTime=" + m11647hKqkFVO(eventTime.f9208zyhKqkFVOX - this.f11294RSAaYb) + ", mediaPos=" + m11647hKqkFVO(eventTime.f9211oBRSAaY) + ", " + str;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public /* synthetic */ void mo9549ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22500ZsNJMlCixm(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo9550ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        m11655JMlC(eventTime, "loading", Boolean.toString(z));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public void mo9551EcrQTnpuWeUz(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        m11655JMlC(eventTime, "playWhenReady", z + ", " + m11651HgwGPDjtfZsNJMl(i));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo9552YbLdHgwG(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m11658zyhKq(eventTime, "audioDisabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public void mo9553qkFVOXoB(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m11655JMlC(eventTime, "videoInputFormat", Format.m7398qkFVOXoBRSAaY(format));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public /* synthetic */ void mo9554YbLdHgw(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22490EcrQTnpuWeU(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo9555puWeUzyhK(AnalyticsListener.EventTime eventTime, String str) {
        m11655JMlC(eventTime, "videoDecoderReleased", str);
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
    public final void m11660EcrQTnpuWeUzy(AnalyticsListener.EventTime eventTime, String str, Exception exc) {
        m11656tfZsNJ(eventTime, "internalError", str, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo9558YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, int i) {
        m11655JMlC(eventTime, "playbackSuppressionReason", m11650Cixm(i));
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m11661qkFVOXoBRSAaY(String str) {
        Log.m8162EcrQTnpuWeUzy(this.f11296zyhKqkFVOX, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public void mo9559sNJMlC(AnalyticsListener.EventTime eventTime, float f) {
        m11655JMlC(eventTime, "volume", Float.toString(f));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public void mo9560LdHgwGPDjtfZsNJM(AnalyticsListener.EventTime eventTime) {
        m11658zyhKq(eventTime, "drmSessionReleased");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public /* synthetic */ void mo9561MlCixm(Player player, AnalyticsListener.Events events) {
        AbstractC1579YbLdHgwGPDjtfZ.m22491VOXoBRSAa(this, player, events);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public /* synthetic */ void mo9562ixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22537tfZsNJMlCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo9563zyhKq(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m11655JMlC(eventTime, "upstreamDiscarded", Format.m7398qkFVOXoBRSAaY(mediaLoadData.f10394ixm));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public /* synthetic */ void mo9564AaYbLdHgwGPDjtfZ(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22527xm(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9565jtfZsNJMlC(AnalyticsListener.EventTime eventTime, String str) {
        m11655JMlC(eventTime, "audioDecoderReleased", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public /* synthetic */ void mo9566xm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22492LdHgwGPDjtfZ(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9567qkFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        m11655JMlC(eventTime, "audioTrackReleased", m11644lCixm(audioTrackConfig));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo9568OXoBRSAaYbL(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        m11653lCixm(eventTime, "playerFailed", playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public void mo9569JMlC(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("reason=");
        sb.append(m11648OXoBRSAa(i));
        sb.append(", PositionInfo:old [");
        sb.append("mediaItem=");
        sb.append(positionInfo.f7645ixm);
        sb.append(", period=");
        sb.append(positionInfo.f7648jtfZsNJMlC);
        sb.append(", pos=");
        sb.append(positionInfo.f7649qkFVOXoBRSAaY);
        if (positionInfo.f7644lCixm != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo.f7646puWeUzyhK);
            sb.append(", adGroup=");
            sb.append(positionInfo.f7644lCixm);
            sb.append(", ad=");
            sb.append(positionInfo.f7643fZsNJMl);
        }
        sb.append("], PositionInfo:new [");
        sb.append("mediaItem=");
        sb.append(positionInfo2.f7645ixm);
        sb.append(", period=");
        sb.append(positionInfo2.f7648jtfZsNJMlC);
        sb.append(", pos=");
        sb.append(positionInfo2.f7649qkFVOXoBRSAaY);
        if (positionInfo2.f7644lCixm != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo2.f7646puWeUzyhK);
            sb.append(", adGroup=");
            sb.append(positionInfo2.f7644lCixm);
            sb.append(", ad=");
            sb.append(positionInfo2.f7643fZsNJMl);
        }
        sb.append("]");
        m11655JMlC(eventTime, "positionDiscontinuity", sb.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public /* synthetic */ void mo9570Cixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22487lCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public void mo9571bLdHgwGPDjtfZs(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        m11655JMlC(eventTime, "audioInputFormat", Format.m7398qkFVOXoBRSAaY(format));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo9572zyhKqkFVOX(AnalyticsListener.EventTime eventTime, boolean z) {
        m11655JMlC(eventTime, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo9573oBRSAaY(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        m11655JMlC(eventTime, "playbackParameters", playbackParameters.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public void mo9574VOXoBRSAaYb(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        m11655JMlC(eventTime, "audioDecoderInitialized", str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo9575Cixm(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        m11655JMlC(eventTime, "audioAttributes", audioAttributes.f7145zyhKqkFVOX + "," + audioAttributes.f7142EcrQTnpuWeUzy + "," + audioAttributes.f7144ixm + "," + audioAttributes.f7143RSAaYb);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo9576jtfZsNJMlC(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public void mo9577Cixm(AnalyticsListener.EventTime eventTime, int i) {
        int iMo7775lCixm = eventTime.f9202EcrQTnpuWeUzy.mo7775lCixm();
        int iMo7774EcrQTnpuWeU = eventTime.f9202EcrQTnpuWeUzy.mo7774EcrQTnpuWeU();
        m11661qkFVOXoBRSAaY("timeline [" + m11659xm(eventTime) + ", periodCount=" + iMo7775lCixm + ", windowCount=" + iMo7774EcrQTnpuWeU + ", reason=" + m11649EcrQTnpuWeUzyhK(i));
        for (int i2 = 0; i2 < Math.min(iMo7775lCixm, 3); i2++) {
            eventTime.f9202EcrQTnpuWeUzy.m7845jtfZsNJMlC(i2, this.f11295ixm);
            m11661qkFVOXoBRSAaY("  period [" + m11647hKqkFVO(this.f11295ixm.m7862YbLdHgwGPDjtfZsN()) + "]");
        }
        if (iMo7775lCixm > 3) {
            m11661qkFVOXoBRSAaY("  ...");
        }
        for (int i3 = 0; i3 < Math.min(iMo7774EcrQTnpuWeU, 3); i3++) {
            eventTime.f9202EcrQTnpuWeUzy.m7844zyhKq(i3, this.f11293EcrQTnpuWeUzy);
            m11661qkFVOXoBRSAaY("  window [" + m11647hKqkFVO(this.f11293EcrQTnpuWeUzy.m7871RSAaYb()) + ", seekable=" + this.f11293EcrQTnpuWeUzy.f7830puWeUzyhK + ", dynamic=" + this.f11293EcrQTnpuWeUzy.f7826lCixm + "]");
        }
        if (iMo7774EcrQTnpuWeU > 3) {
            m11661qkFVOXoBRSAaY("  ...");
        }
        m11661qkFVOXoBRSAaY("]");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo9578tfZsNJMlCixm(AnalyticsListener.EventTime eventTime, Exception exc) {
        m11660EcrQTnpuWeUzy(eventTime, "drmSessionManagerError", exc);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m11662fZsNJMl(String str) {
        Log.m8165ixm(this.f11296zyhKqkFVOX, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public void mo9579oBRSAaYbLdHgwGPD(AnalyticsListener.EventTime eventTime, int i) {
        m11655JMlC(eventTime, "state", m11645fZsNJMlCix(i));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public void mo9580oBRSAaYb(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m11658zyhKq(eventTime, "videoEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public /* synthetic */ void mo9581jtfZsNJMl(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC1579YbLdHgwGPDjtfZ.m22524zyhKq(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo9582hKqkFVOX(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    public EventLogger(String str) {
        this.f11296zyhKqkFVOX = str;
        this.f11293EcrQTnpuWeUzy = new Timeline.Window();
        this.f11295ixm = new Timeline.Period();
        this.f11294RSAaYb = SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo9518EcrQTnpuW(AnalyticsListener.EventTime eventTime, int i) {
        m11655JMlC(eventTime, NucPvexsjct.xxVGvEVHX, "state=" + i);
    }
}
