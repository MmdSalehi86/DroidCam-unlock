package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MediaPeriodQueue {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f9070DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final HandlerWrapper f9071RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MediaPeriodHolder f9072fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MediaPeriodHolder f9074lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ExoPlayer.PreloadConfiguration f9075RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public Object f9076qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AnalyticsCollector f9077ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f9078puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MediaPeriodHolder f9080YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f9081zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f9082jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f9083qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final MediaPeriodHolder.Factory f9084oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Timeline.Period f9079zyhKqkFVOX = new Timeline.Period();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Timeline.Window f9069EcrQTnpuWeUzy = new Timeline.Window();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public List f9073EcrQTnpuWeU = new ArrayList();

    public MediaPeriodQueue(AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper, MediaPeriodHolder.Factory factory, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.f9077ixm = analyticsCollector;
        this.f9071RSAaYb = handlerWrapper;
        this.f9084oBRSAaY = factory;
        this.f9075RSAaYbLdHgwGP = preloadConfiguration;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m9307RSAaYb(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static MediaSource.MediaPeriodId m9308XoBRSAaYbLdHgw(Timeline timeline, Object obj, long j, long j2, Timeline.Window window, Timeline.Period period) {
        timeline.mo7779puWeUzyhK(obj, period);
        timeline.m7844zyhKq(period.f7796ixm, window);
        for (int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(obj); m9310LdHgwGPDjtfZsNJM(period) && iMo7772EcrQTnpuWeUzy <= window.f7827RSAaYbLdHgwGP; iMo7772EcrQTnpuWeUzy++) {
            timeline.mo7781qkFVOXoBRSAaY(iMo7772EcrQTnpuWeUzy, period, true);
            obj = Assertions.m8066oBRSAaY(period.f7794EcrQTnpuWeUzy);
        }
        timeline.mo7779puWeUzyhK(obj, period);
        int iM7864jtfZsNJMlC = period.m7864jtfZsNJMlC(j);
        return iM7864jtfZsNJMlC == -1 ? new MediaSource.MediaPeriodId(obj, j2, period.m7869oBRSAaY(j)) : new MediaSource.MediaPeriodId(obj, iM7864jtfZsNJMlC, period.m7858qkFVOXoB(iM7864jtfZsNJMlC), j2);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m9310LdHgwGPDjtfZsNJM(Timeline.Period period) {
        int iM7851RSAaYb = period.m7851RSAaYb();
        if (iM7851RSAaYb != 0 && ((iM7851RSAaYb != 1 || !period.m7856DjtfZsNJMl(0)) && period.m7859ixm(period.m7868zyhKqkFVOX()))) {
            long jM7852fZsNJMl = 0;
            if (period.m7864jtfZsNJMlC(0L) == -1) {
                if (period.f7795RSAaYb == 0) {
                    return true;
                }
                int i = iM7851RSAaYb - (period.m7856DjtfZsNJMl(iM7851RSAaYb + (-1)) ? 2 : 1);
                for (int i2 = 0; i2 <= i; i2++) {
                    jM7852fZsNJMl += period.m7852fZsNJMl(i2);
                }
                if (period.f7795RSAaYb <= jM7852fZsNJMl) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MediaPeriodHolder m9311EcrQTnpuWeUzy() {
        MediaPeriodHolder mediaPeriodHolder = this.f9074lCixm;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.f9072fZsNJMl) {
            this.f9072fZsNJMl = mediaPeriodHolder.m9294YbLdHgwGPDjtfZsN();
        }
        this.f9074lCixm.m9298xm();
        int i = this.f9070DjtfZs - 1;
        this.f9070DjtfZs = i;
        if (i == 0) {
            this.f9080YbLdHgwGPDjtfZsN = null;
            MediaPeriodHolder mediaPeriodHolder2 = this.f9074lCixm;
            this.f9076qkFVOXoB = mediaPeriodHolder2.f9045EcrQTnpuWeUzy;
            this.f9081zyhKq = mediaPeriodHolder2.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
        }
        this.f9074lCixm = this.f9074lCixm.m9294YbLdHgwGPDjtfZsN();
        m9350jtfZsNJMlC();
        return this.f9074lCixm;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final MediaPeriodInfo m9312DjtfZs(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f9057jtfZsNJMlC;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f9065zyhKqkFVOX;
        timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9079zyhKqkFVOX);
        if (!mediaPeriodId.m10936ixm()) {
            int i = mediaPeriodId.f10409oBRSAaY;
            if (i != -1 && this.f9079zyhKqkFVOX.m7856DjtfZsNJMl(i)) {
                return m9314fZsNJMl(timeline, mediaPeriodHolder, j);
            }
            int iM7858qkFVOXoB = this.f9079zyhKqkFVOX.m7858qkFVOXoB(mediaPeriodId.f10409oBRSAaY);
            boolean z = this.f9079zyhKqkFVOX.m7859ixm(mediaPeriodId.f10409oBRSAaY) && this.f9079zyhKqkFVOX.m7854lCixm(mediaPeriodId.f10409oBRSAaY, iM7858qkFVOXoB) == 3;
            if (iM7858qkFVOXoB == this.f9079zyhKqkFVOX.m7849EcrQTnpuWeUzy(mediaPeriodId.f10409oBRSAaY) || z) {
                return m9316EcrQTnpuWeU(timeline, mediaPeriodId.f10408zyhKqkFVOX, m9346OXoBRSAaYbL(timeline, mediaPeriodId.f10408zyhKqkFVOX, mediaPeriodId.f10409oBRSAaY), mediaPeriodInfo.f9068oBRSAaY, mediaPeriodId.f10406RSAaYb);
            }
            return m9331RSAaYbLdHgwGP(timeline, mediaPeriodId.f10408zyhKqkFVOX, mediaPeriodId.f10409oBRSAaY, iM7858qkFVOXoB, mediaPeriodInfo.f9068oBRSAaY, mediaPeriodId.f10406RSAaYb);
        }
        int i2 = mediaPeriodId.f10405EcrQTnpuWeUzy;
        int iM7849EcrQTnpuWeUzy = this.f9079zyhKqkFVOX.m7849EcrQTnpuWeUzy(i2);
        if (iM7849EcrQTnpuWeUzy == -1) {
            return null;
        }
        int iM7863zyhKq = this.f9079zyhKqkFVOX.m7863zyhKq(i2, mediaPeriodId.f10407ixm);
        if (iM7863zyhKq < iM7849EcrQTnpuWeUzy) {
            return m9331RSAaYbLdHgwGP(timeline, mediaPeriodId.f10408zyhKqkFVOX, i2, iM7863zyhKq, mediaPeriodInfo.f9063ixm, mediaPeriodId.f10406RSAaYb);
        }
        long jLongValue = mediaPeriodInfo.f9063ixm;
        if (jLongValue == -9223372036854775807L) {
            Timeline.Window window = this.f9069EcrQTnpuWeUzy;
            Timeline.Period period = this.f9079zyhKqkFVOX;
            Pair pairM7843YbLdHgwGPDjtfZsN = timeline.m7843YbLdHgwGPDjtfZsN(window, period, period.f7796ixm, -9223372036854775807L, Math.max(0L, j));
            if (pairM7843YbLdHgwGPDjtfZsN == null) {
                return null;
            }
            jLongValue = ((Long) pairM7843YbLdHgwGPDjtfZsN.second).longValue();
        }
        return m9316EcrQTnpuWeU(timeline, mediaPeriodId.f10408zyhKqkFVOX, Math.max(m9346OXoBRSAaYbL(timeline, mediaPeriodId.f10408zyhKqkFVOX, mediaPeriodId.f10405EcrQTnpuWeUzy), jLongValue), mediaPeriodInfo.f9063ixm, mediaPeriodId.f10406RSAaYb);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m9313lCixm(List list) {
        for (int i = 0; i < this.f9073EcrQTnpuWeU.size(); i++) {
            ((MediaPeriodHolder) this.f9073EcrQTnpuWeU.get(i)).m9298xm();
        }
        this.f9073EcrQTnpuWeU = list;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final MediaPeriodInfo m9314fZsNJMl(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        Object obj;
        long j2;
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f9057jtfZsNJMlC;
        int iM7841RSAaYb = timeline.m7841RSAaYb(timeline.mo7772EcrQTnpuWeUzy(mediaPeriodInfo.f9065zyhKqkFVOX.f10408zyhKqkFVOX), this.f9079zyhKqkFVOX, this.f9069EcrQTnpuWeUzy, this.f9083qkFVOXoBRSAaY, this.f9078puWeUzyhK);
        if (iM7841RSAaYb == -1) {
            return null;
        }
        int i = timeline.mo7781qkFVOXoBRSAaY(iM7841RSAaYb, this.f9079zyhKqkFVOX, true).f7796ixm;
        Object objM8066oBRSAaY = Assertions.m8066oBRSAaY(this.f9079zyhKqkFVOX.f7794EcrQTnpuWeUzy);
        long j3 = mediaPeriodInfo.f9065zyhKqkFVOX.f10406RSAaYb;
        long j4 = 0;
        if (timeline.m7844zyhKq(i, this.f9069EcrQTnpuWeUzy).f7833zyhKq == iM7841RSAaYb) {
            Pair pairM7843YbLdHgwGPDjtfZsN = timeline.m7843YbLdHgwGPDjtfZsN(this.f9069EcrQTnpuWeUzy, this.f9079zyhKqkFVOX, i, -9223372036854775807L, Math.max(0L, j));
            if (pairM7843YbLdHgwGPDjtfZsN == null) {
                return null;
            }
            Object obj2 = pairM7843YbLdHgwGPDjtfZsN.first;
            long jLongValue = ((Long) pairM7843YbLdHgwGPDjtfZsN.second).longValue();
            MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolder.m9294YbLdHgwGPDjtfZsN();
            if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN == null || !mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9045EcrQTnpuWeUzy.equals(obj2)) {
                long jM9338YbLdHgw = m9338YbLdHgw(obj2);
                if (jM9338YbLdHgw == -1) {
                    jM9338YbLdHgw = this.f9082jtfZsNJMlC;
                    this.f9082jtfZsNJMlC = 1 + jM9338YbLdHgw;
                }
                j3 = jM9338YbLdHgw;
            } else {
                j3 = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
            }
            obj = obj2;
            j2 = jLongValue;
            j4 = -9223372036854775807L;
        } else {
            obj = objM8066oBRSAaY;
            j2 = 0;
        }
        MediaSource.MediaPeriodId mediaPeriodIdM9308XoBRSAaYbLdHgw = m9308XoBRSAaYbLdHgw(timeline, obj, j2, j3, this.f9069EcrQTnpuWeUzy, this.f9079zyhKqkFVOX);
        if (j4 != -9223372036854775807L && mediaPeriodInfo.f9063ixm != -9223372036854775807L) {
            boolean zM9327sNJMlCixm = m9327sNJMlCixm(mediaPeriodInfo.f9065zyhKqkFVOX.f10408zyhKqkFVOX, timeline);
            if (mediaPeriodIdM9308XoBRSAaYbLdHgw.m10936ixm() && zM9327sNJMlCixm) {
                j4 = mediaPeriodInfo.f9063ixm;
            } else if (zM9327sNJMlCixm) {
                j2 = mediaPeriodInfo.f9063ixm;
            }
        }
        return m9341zyhKq(timeline, mediaPeriodIdM9308XoBRSAaYbLdHgw, j4, j2);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m9315xb13f1487(Timeline timeline) {
        Timeline timeline2;
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = this.f9074lCixm;
        if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN == null) {
            return true;
        }
        int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9045EcrQTnpuWeUzy);
        while (true) {
            timeline2 = timeline;
            iMo7772EcrQTnpuWeUzy = timeline2.m7841RSAaYb(iMo7772EcrQTnpuWeUzy, this.f9079zyhKqkFVOX, this.f9069EcrQTnpuWeUzy, this.f9083qkFVOXoBRSAaY, this.f9078puWeUzyhK);
            while (((MediaPeriodHolder) Assertions.m8066oBRSAaY(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN)).m9294YbLdHgwGPDjtfZsN() != null && !mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9067qkFVOXoBRSAaY) {
                mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN();
            }
            MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2 = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN();
            if (iMo7772EcrQTnpuWeUzy == -1 || mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2 == null || timeline2.mo7772EcrQTnpuWeUzy(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2.f9045EcrQTnpuWeUzy) != iMo7772EcrQTnpuWeUzy) {
                break;
            }
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2;
            timeline = timeline2;
        }
        boolean zM9320EcrQTnpuWeU = m9320EcrQTnpuWeU(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN);
        mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC = m9344xm(timeline2, mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC);
        return !zM9320EcrQTnpuWeU;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final MediaPeriodInfo m9316EcrQTnpuWeU(Timeline timeline, Object obj, long j, long j2, long j3) {
        boolean z;
        long j4;
        long jM7866qkFVOXoBRSAaY;
        long j5;
        long jMax = j;
        timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX);
        int iM7869oBRSAaY = this.f9079zyhKqkFVOX.m7869oBRSAaY(jMax);
        boolean z2 = iM7869oBRSAaY != -1 && this.f9079zyhKqkFVOX.m7856DjtfZsNJMl(iM7869oBRSAaY);
        if (iM7869oBRSAaY == -1) {
            if (this.f9079zyhKqkFVOX.m7851RSAaYb() > 0) {
                Timeline.Period period = this.f9079zyhKqkFVOX;
                if (period.m7859ixm(period.m7868zyhKqkFVOX())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else if (this.f9079zyhKqkFVOX.m7859ixm(iM7869oBRSAaY)) {
            long jM7866qkFVOXoBRSAaY2 = this.f9079zyhKqkFVOX.m7866qkFVOXoBRSAaY(iM7869oBRSAaY);
            Timeline.Period period2 = this.f9079zyhKqkFVOX;
            if (jM7866qkFVOXoBRSAaY2 == period2.f7795RSAaYb && period2.m7867OXoBRSAaYbL(iM7869oBRSAaY)) {
                z = true;
                iM7869oBRSAaY = -1;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, j3, iM7869oBRSAaY);
        boolean zM9351hKqkFVOX = m9351hKqkFVOX(mediaPeriodId);
        boolean zM9321VOXoBRSAa = m9321VOXoBRSAa(timeline, mediaPeriodId);
        boolean zM9337EcrQTnpuWeUz = m9337EcrQTnpuWeUz(timeline, mediaPeriodId, zM9351hKqkFVOX);
        boolean z3 = (iM7869oBRSAaY == -1 || !this.f9079zyhKqkFVOX.m7859ixm(iM7869oBRSAaY) || z2) ? false : true;
        if (iM7869oBRSAaY == -1 || z2) {
            if (z) {
                jM7866qkFVOXoBRSAaY = this.f9079zyhKqkFVOX.f7795RSAaYb;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) {
                j5 = this.f9079zyhKqkFVOX.f7795RSAaYb;
            } else {
                j5 = j4;
            }
            if (j5 != -9223372036854775807L && jMax >= j5) {
                jMax = Math.max(0L, j5 - ((long) ((zM9337EcrQTnpuWeUz && z) ? 0 : 1)));
            }
            return new MediaPeriodInfo(mediaPeriodId, jMax, j2, j4, j5, z3, zM9351hKqkFVOX, zM9321VOXoBRSAa, zM9337EcrQTnpuWeUz);
        }
        jM7866qkFVOXoBRSAaY = this.f9079zyhKqkFVOX.m7866qkFVOXoBRSAaY(iM7869oBRSAaY);
        j4 = jM7866qkFVOXoBRSAaY;
        if (j4 != -9223372036854775807L) {
            j5 = this.f9079zyhKqkFVOX.f7795RSAaYb;
        } else {
            j5 = this.f9079zyhKqkFVOX.f7795RSAaYb;
        }
        if (j5 != -9223372036854775807L) {
            jMax = Math.max(0L, j5 - ((long) ((zM9337EcrQTnpuWeUz && z) ? 0 : 1)));
        }
        return new MediaPeriodInfo(mediaPeriodId, jMax, j2, j4, j5, z3, zM9351hKqkFVOX, zM9321VOXoBRSAa, zM9337EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean m9317OXoBRS() {
        MediaPeriodHolder mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN;
        if (mediaPeriodHolder != null) {
            return !mediaPeriodHolder.f9057jtfZsNJMlC.f9062lCixm && mediaPeriodHolder.m9286DjtfZsNJMl() && this.f9080YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9068oBRSAaY != -9223372036854775807L && this.f9070DjtfZs < 100;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final MediaPeriodInfo m9318lCixm(PlaybackInfo playbackInfo) {
        return m9341zyhKq(playbackInfo.f9137zyhKqkFVOX, playbackInfo.f9125EcrQTnpuWeUzy, playbackInfo.f9135ixm, playbackInfo.f9131DjtfZsNJMl);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean m9319zyhKq(Timeline timeline, int i) {
        this.f9083qkFVOXoBRSAaY = i;
        return m9315xb13f1487(timeline);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean m9320EcrQTnpuWeU(MediaPeriodHolder mediaPeriodHolder) {
        Assertions.m8060lCixm(mediaPeriodHolder);
        boolean z = false;
        if (mediaPeriodHolder.equals(this.f9080YbLdHgwGPDjtfZsN)) {
            return false;
        }
        this.f9080YbLdHgwGPDjtfZsN = mediaPeriodHolder;
        while (mediaPeriodHolder.m9294YbLdHgwGPDjtfZsN() != null) {
            mediaPeriodHolder = (MediaPeriodHolder) Assertions.m8066oBRSAaY(mediaPeriodHolder.m9294YbLdHgwGPDjtfZsN());
            if (mediaPeriodHolder == this.f9072fZsNJMl) {
                this.f9072fZsNJMl = this.f9074lCixm;
                z = true;
            }
            mediaPeriodHolder.m9298xm();
            this.f9070DjtfZs--;
        }
        ((MediaPeriodHolder) Assertions.m8066oBRSAaY(this.f9080YbLdHgwGPDjtfZsN)).m9303hKqkFVOX(null);
        m9350jtfZsNJMlC();
        return z;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m9321VOXoBRSAa(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (m9351hKqkFVOX(mediaPeriodId)) {
            return timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9079zyhKqkFVOX).f7796ixm, this.f9069EcrQTnpuWeUzy).f7827RSAaYbLdHgwGP == timeline.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX);
        }
        return false;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean m9322RSAaY(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN;
        return mediaPeriodHolder != null && mediaPeriodHolder.f9054zyhKqkFVOX == mediaPeriod;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m9323zyhKqkFVO(long j) {
        MediaPeriodHolder mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN;
        if (mediaPeriodHolder != null) {
            mediaPeriodHolder.m9285lCixm(j);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public MediaPeriodHolder m9324lCixm() {
        return this.f9072fZsNJMl;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public MediaSource.MediaPeriodId m9325eUzyhK(Timeline timeline, Object obj, long j) {
        long jM9329OXoBRSAa = m9329OXoBRSAa(timeline, obj);
        timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX);
        timeline.m7844zyhKq(this.f9079zyhKqkFVOX.f7796ixm, this.f9069EcrQTnpuWeUzy);
        boolean z = false;
        for (int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(obj); iMo7772EcrQTnpuWeUzy >= this.f9069EcrQTnpuWeUzy.f7833zyhKq; iMo7772EcrQTnpuWeUzy--) {
            timeline.mo7781qkFVOXoBRSAaY(iMo7772EcrQTnpuWeUzy, this.f9079zyhKqkFVOX, true);
            boolean z2 = this.f9079zyhKqkFVOX.m7851RSAaYb() > 0;
            z |= z2;
            Timeline.Period period = this.f9079zyhKqkFVOX;
            if (period.m7864jtfZsNJMlC(period.f7795RSAaYb) != -1) {
                obj = Assertions.m8066oBRSAaY(this.f9079zyhKqkFVOX.f7794EcrQTnpuWeUzy);
            }
            if (z && (!z2 || this.f9079zyhKqkFVOX.f7795RSAaYb != 0)) {
                break;
            }
        }
        return m9308XoBRSAaYbLdHgw(timeline, obj, j, jM9329OXoBRSAa, this.f9069EcrQTnpuWeUzy, this.f9079zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m9326ZsNJMlCixm() {
        if (this.f9073EcrQTnpuWeU.isEmpty()) {
            return;
        }
        m9313lCixm(new ArrayList());
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m9327sNJMlCixm(Object obj, Timeline timeline) {
        int iM7851RSAaYb = timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX).m7851RSAaYb();
        int iM7868zyhKqkFVOX = this.f9079zyhKqkFVOX.m7868zyhKqkFVOX();
        if (iM7851RSAaYb <= 0 || !this.f9079zyhKqkFVOX.m7859ixm(iM7868zyhKqkFVOX)) {
            return false;
        }
        return iM7851RSAaYb > 1 || this.f9079zyhKqkFVOX.m7866qkFVOXoBRSAaY(iM7868zyhKqkFVOX) != Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public MediaPeriodInfo m9328DjtfZsNJMl(long j, PlaybackInfo playbackInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN;
        return mediaPeriodHolder == null ? m9318lCixm(playbackInfo) : m9340YbLdHgwGPDjtfZsN(playbackInfo.f9137zyhKqkFVOX, mediaPeriodHolder, j);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final long m9329OXoBRSAa(Timeline timeline, Object obj) {
        int iMo7772EcrQTnpuWeUzy;
        int i = timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX).f7796ixm;
        Object obj2 = this.f9076qkFVOXoB;
        if (obj2 != null && (iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(obj2)) != -1 && timeline.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, this.f9079zyhKqkFVOX).f7796ixm == i) {
            return this.f9081zyhKq;
        }
        for (MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = this.f9074lCixm; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN()) {
            if (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9045EcrQTnpuWeUzy.equals(obj)) {
                return mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
            }
        }
        for (MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2 = this.f9074lCixm; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2 != null; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2 = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2.m9294YbLdHgwGPDjtfZsN()) {
            int iMo7772EcrQTnpuWeUzy2 = timeline.mo7772EcrQTnpuWeUzy(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2.f9045EcrQTnpuWeUzy);
            if (iMo7772EcrQTnpuWeUzy2 != -1 && timeline.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy2, this.f9079zyhKqkFVOX).f7796ixm == i) {
                return mediaPeriodHolderM9294YbLdHgwGPDjtfZsN2.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
            }
        }
        long jM9338YbLdHgw = m9338YbLdHgw(obj);
        if (jM9338YbLdHgw != -1) {
            return jM9338YbLdHgw;
        }
        long j = this.f9082jtfZsNJMlC;
        this.f9082jtfZsNJMlC = 1 + j;
        if (this.f9074lCixm == null) {
            this.f9076qkFVOXoB = obj;
            this.f9081zyhKq = j;
        }
        return j;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean m9330YbLdHgwGPDjtfZsN(Timeline timeline, boolean z) {
        this.f9078puWeUzyhK = z;
        return m9315xb13f1487(timeline);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final MediaPeriodInfo m9331RSAaYbLdHgwGP(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i, i2, j2);
        long jM7860ixm = timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9079zyhKqkFVOX).m7860ixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm);
        long jM7861puWeUzyhK = i2 == this.f9079zyhKqkFVOX.m7858qkFVOXoB(i) ? this.f9079zyhKqkFVOX.m7861puWeUzyhK() : 0L;
        boolean zM7859ixm = this.f9079zyhKqkFVOX.m7859ixm(mediaPeriodId.f10405EcrQTnpuWeUzy);
        if (jM7860ixm != -9223372036854775807L && jM7861puWeUzyhK >= jM7860ixm) {
            jM7861puWeUzyhK = Math.max(0L, jM7860ixm - 1);
        }
        return new MediaPeriodInfo(mediaPeriodId, jM7861puWeUzyhK, j, -9223372036854775807L, jM7860ixm, zM7859ixm, false, false, false);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public MediaPeriodHolder m9332qkFVOXoB() {
        return this.f9080YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean m9333sNJMlCixm(Timeline timeline, long j, long j2) {
        boolean zM9320EcrQTnpuWeU;
        MediaPeriodInfo mediaPeriodInfoM9344xm;
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = this.f9074lCixm;
        MediaPeriodHolder mediaPeriodHolder = null;
        while (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null) {
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC;
            if (mediaPeriodHolder != null) {
                MediaPeriodInfo mediaPeriodInfoM9340YbLdHgwGPDjtfZsN = m9340YbLdHgwGPDjtfZsN(timeline, mediaPeriodHolder, j);
                if (mediaPeriodInfoM9340YbLdHgwGPDjtfZsN == null) {
                    zM9320EcrQTnpuWeU = m9320EcrQTnpuWeU(mediaPeriodHolder);
                } else if (m9348oBRSAaY(mediaPeriodInfo, mediaPeriodInfoM9340YbLdHgwGPDjtfZsN)) {
                    mediaPeriodInfoM9344xm = mediaPeriodInfoM9340YbLdHgwGPDjtfZsN;
                } else {
                    zM9320EcrQTnpuWeU = m9320EcrQTnpuWeU(mediaPeriodHolder);
                }
                return !zM9320EcrQTnpuWeU;
            }
            mediaPeriodInfoM9344xm = m9344xm(timeline, mediaPeriodInfo);
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC = mediaPeriodInfoM9344xm.m9306zyhKqkFVOX(mediaPeriodInfo.f9063ixm);
            if (!m9307RSAaYb(mediaPeriodInfo.f9068oBRSAaY, mediaPeriodInfoM9344xm.f9068oBRSAaY)) {
                mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9295LdHgwGPDjtfZsNJM();
                long j3 = mediaPeriodInfoM9344xm.f9068oBRSAaY;
                return (m9320EcrQTnpuWeU(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN) || (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN == this.f9072fZsNJMl && !mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9066jtfZsNJMlC && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9284RSAaY(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9284RSAaY(j3)) ? 0 : -1)) >= 0))) ? false : true;
            }
            mediaPeriodHolder = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN;
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN();
        }
        return true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final MediaPeriodHolder m9334Cixm(MediaPeriodInfo mediaPeriodInfo) {
        for (int i = 0; i < this.f9073EcrQTnpuWeU.size(); i++) {
            if (((MediaPeriodHolder) this.f9073EcrQTnpuWeU.get(i)).m9279RSAaYb(mediaPeriodInfo)) {
                return (MediaPeriodHolder) this.f9073EcrQTnpuWeU.remove(i);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public MediaPeriodHolder m9335ixm() {
        return this.f9074lCixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MediaPeriodHolder m9336ixm() {
        this.f9072fZsNJMl = ((MediaPeriodHolder) Assertions.m8060lCixm(this.f9072fZsNJMl)).m9294YbLdHgwGPDjtfZsN();
        m9350jtfZsNJMlC();
        return (MediaPeriodHolder) Assertions.m8060lCixm(this.f9072fZsNJMl);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m9337EcrQTnpuWeUz(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z) {
        int iMo7772EcrQTnpuWeUzy = timeline.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX);
        return !timeline.m7844zyhKq(timeline.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, this.f9079zyhKqkFVOX).f7796ixm, this.f9069EcrQTnpuWeUzy).f7826lCixm && timeline.m7846OXoBRSAaYbL(iMo7772EcrQTnpuWeUzy, this.f9079zyhKqkFVOX, this.f9069EcrQTnpuWeUzy, this.f9083qkFVOXoBRSAaY, this.f9078puWeUzyhK) && z;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final long m9338YbLdHgw(Object obj) {
        for (int i = 0; i < this.f9073EcrQTnpuWeU.size(); i++) {
            MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) this.f9073EcrQTnpuWeU.get(i);
            if (mediaPeriodHolder.f9045EcrQTnpuWeUzy.equals(obj)) {
                return mediaPeriodHolder.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Pair m9339puWeUzyhK(Timeline timeline, Object obj, long j) {
        int iMo7782oBRSAaY = timeline.mo7782oBRSAaY(timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX).f7796ixm, this.f9083qkFVOXoBRSAaY, this.f9078puWeUzyhK);
        if (iMo7782oBRSAaY != -1) {
            return timeline.m7843YbLdHgwGPDjtfZsN(this.f9069EcrQTnpuWeUzy, this.f9079zyhKqkFVOX, iMo7782oBRSAaY, -9223372036854775807L, j);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final MediaPeriodInfo m9340YbLdHgwGPDjtfZsN(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f9057jtfZsNJMlC;
        long jM9288qkFVOXoB = (mediaPeriodHolder.m9288qkFVOXoB() + mediaPeriodInfo.f9068oBRSAaY) - j;
        return mediaPeriodInfo.f9067qkFVOXoBRSAaY ? m9314fZsNJMl(timeline, mediaPeriodHolder, jM9288qkFVOXoB) : m9312DjtfZs(timeline, mediaPeriodHolder, jM9288qkFVOXoB);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final MediaPeriodInfo m9341zyhKq(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2) {
        timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9079zyhKqkFVOX);
        return mediaPeriodId.m10936ixm() ? m9331RSAaYbLdHgwGP(timeline, mediaPeriodId.f10408zyhKqkFVOX, mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm, j, mediaPeriodId.f10406RSAaYb) : m9316EcrQTnpuWeU(timeline, mediaPeriodId.f10408zyhKqkFVOX, j2, j, mediaPeriodId.f10406RSAaYb);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m9342AaYbLdHgwGPDjtfZ(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolder;
        if (this.f9075RSAaYbLdHgwGP.f8848zyhKqkFVOX == -9223372036854775807L || (mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN) == null) {
            m9326ZsNJMlCixm();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairM9339puWeUzyhK = m9339puWeUzyhK(timeline, mediaPeriodHolder.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10408zyhKqkFVOX, 0L);
        if (pairM9339puWeUzyhK != null && !timeline.m7844zyhKq(timeline.mo7779puWeUzyhK(pairM9339puWeUzyhK.first, this.f9079zyhKqkFVOX).f7796ixm, this.f9069EcrQTnpuWeUzy).m7874jtfZsNJMlC()) {
            long jM9338YbLdHgw = m9338YbLdHgw(pairM9339puWeUzyhK.first);
            if (jM9338YbLdHgw == -1) {
                jM9338YbLdHgw = this.f9082jtfZsNJMlC;
                this.f9082jtfZsNJMlC = 1 + jM9338YbLdHgw;
            }
            MediaPeriodInfo mediaPeriodInfoM9347zyhKqkFVOX = m9347zyhKqkFVOX(timeline, pairM9339puWeUzyhK.first, ((Long) pairM9339puWeUzyhK.second).longValue(), jM9338YbLdHgw);
            MediaPeriodHolder mediaPeriodHolderM9334Cixm = m9334Cixm(mediaPeriodInfoM9347zyhKqkFVOX);
            if (mediaPeriodHolderM9334Cixm == null) {
                mediaPeriodHolderM9334Cixm = this.f9084oBRSAaY.mo9304zyhKqkFVOX(mediaPeriodInfoM9347zyhKqkFVOX, (mediaPeriodHolder.m9288qkFVOXoB() + mediaPeriodHolder.f9057jtfZsNJMlC.f9068oBRSAaY) - mediaPeriodInfoM9347zyhKqkFVOX.f9060EcrQTnpuWeUzy);
            }
            arrayList.add(mediaPeriodHolderM9334Cixm);
        }
        m9313lCixm(arrayList);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m9343jtfZsNJMlC() {
        if (this.f9070DjtfZs == 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = (MediaPeriodHolder) Assertions.m8060lCixm(this.f9074lCixm);
        this.f9076qkFVOXoB = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9045EcrQTnpuWeUzy;
        this.f9081zyhKq = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9065zyhKqkFVOX.f10406RSAaYb;
        while (mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null) {
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9298xm();
            mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN();
        }
        this.f9074lCixm = null;
        this.f9080YbLdHgwGPDjtfZsN = null;
        this.f9072fZsNJMl = null;
        this.f9070DjtfZs = 0;
        m9350jtfZsNJMlC();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public MediaPeriodInfo m9344xm(Timeline timeline, MediaPeriodInfo mediaPeriodInfo) {
        long jM7850DjtfZs;
        long j;
        int i;
        boolean zM7859ixm;
        int i2;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f9065zyhKqkFVOX;
        boolean zM9351hKqkFVOX = m9351hKqkFVOX(mediaPeriodId);
        boolean zM9321VOXoBRSAa = m9321VOXoBRSAa(timeline, mediaPeriodId);
        boolean zM9337EcrQTnpuWeUz = m9337EcrQTnpuWeUz(timeline, mediaPeriodId, zM9351hKqkFVOX);
        timeline.mo7779puWeUzyhK(mediaPeriodInfo.f9065zyhKqkFVOX.f10408zyhKqkFVOX, this.f9079zyhKqkFVOX);
        long jM7866qkFVOXoBRSAaY = (mediaPeriodId.m10936ixm() || (i2 = mediaPeriodId.f10409oBRSAaY) == -1) ? -9223372036854775807L : this.f9079zyhKqkFVOX.m7866qkFVOXoBRSAaY(i2);
        if (!mediaPeriodId.m10936ixm()) {
            if (jM7866qkFVOXoBRSAaY == -9223372036854775807L || jM7866qkFVOXoBRSAaY == Long.MIN_VALUE) {
                jM7850DjtfZs = this.f9079zyhKqkFVOX.m7850DjtfZs();
            } else {
                j = jM7866qkFVOXoBRSAaY;
            }
            if (mediaPeriodId.m10936ixm()) {
                zM7859ixm = this.f9079zyhKqkFVOX.m7859ixm(mediaPeriodId.f10405EcrQTnpuWeUzy);
            } else {
                i = mediaPeriodId.f10409oBRSAaY;
                if (i == -1 && this.f9079zyhKqkFVOX.m7859ixm(i)) {
                    zM7859ixm = true;
                } else {
                    zM7859ixm = false;
                }
            }
            return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f9060EcrQTnpuWeUzy, mediaPeriodInfo.f9063ixm, jM7866qkFVOXoBRSAaY, j, zM7859ixm, zM9351hKqkFVOX, zM9321VOXoBRSAa, zM9337EcrQTnpuWeUz);
        }
        jM7850DjtfZs = this.f9079zyhKqkFVOX.m7860ixm(mediaPeriodId.f10405EcrQTnpuWeUzy, mediaPeriodId.f10407ixm);
        j = jM7850DjtfZs;
        if (mediaPeriodId.m10936ixm()) {
            zM7859ixm = this.f9079zyhKqkFVOX.m7859ixm(mediaPeriodId.f10405EcrQTnpuWeUzy);
        } else {
            i = mediaPeriodId.f10409oBRSAaY;
            if (i == -1) {
                zM7859ixm = false;
            } else {
                zM7859ixm = false;
            }
        }
        return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f9060EcrQTnpuWeUzy, mediaPeriodInfo.f9063ixm, jM7866qkFVOXoBRSAaY, j, zM7859ixm, zM9351hKqkFVOX, zM9321VOXoBRSAa, zM9337EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public MediaPeriodHolder m9345qkFVOXoBRSAaY(MediaPeriodInfo mediaPeriodInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.f9080YbLdHgwGPDjtfZsN;
        long jM9288qkFVOXoB = mediaPeriodHolder == null ? 1000000000000L : (mediaPeriodHolder.m9288qkFVOXoB() + this.f9080YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9068oBRSAaY) - mediaPeriodInfo.f9060EcrQTnpuWeUzy;
        MediaPeriodHolder mediaPeriodHolderM9334Cixm = m9334Cixm(mediaPeriodInfo);
        if (mediaPeriodHolderM9334Cixm == null) {
            mediaPeriodHolderM9334Cixm = this.f9084oBRSAaY.mo9304zyhKqkFVOX(mediaPeriodInfo, jM9288qkFVOXoB);
        } else {
            mediaPeriodHolderM9334Cixm.f9057jtfZsNJMlC = mediaPeriodInfo;
            mediaPeriodHolderM9334Cixm.m9291EcrQTnpuWeUz(jM9288qkFVOXoB);
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.f9080YbLdHgwGPDjtfZsN;
        if (mediaPeriodHolder2 != null) {
            mediaPeriodHolder2.m9303hKqkFVOX(mediaPeriodHolderM9334Cixm);
        } else {
            this.f9074lCixm = mediaPeriodHolderM9334Cixm;
            this.f9072fZsNJMl = mediaPeriodHolderM9334Cixm;
        }
        this.f9076qkFVOXoB = null;
        this.f9080YbLdHgwGPDjtfZsN = mediaPeriodHolderM9334Cixm;
        this.f9070DjtfZs++;
        m9350jtfZsNJMlC();
        return mediaPeriodHolderM9334Cixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final long m9346OXoBRSAaYbL(Timeline timeline, Object obj, int i) {
        timeline.mo7779puWeUzyhK(obj, this.f9079zyhKqkFVOX);
        long jM7866qkFVOXoBRSAaY = this.f9079zyhKqkFVOX.m7866qkFVOXoBRSAaY(i);
        return jM7866qkFVOXoBRSAaY == Long.MIN_VALUE ? this.f9079zyhKqkFVOX.f7795RSAaYb : jM7866qkFVOXoBRSAaY + this.f9079zyhKqkFVOX.m7852fZsNJMl(i);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final MediaPeriodInfo m9347zyhKqkFVOX(Timeline timeline, Object obj, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodIdM9308XoBRSAaYbLdHgw = m9308XoBRSAaYbLdHgw(timeline, obj, j, j2, this.f9069EcrQTnpuWeUzy, this.f9079zyhKqkFVOX);
        return mediaPeriodIdM9308XoBRSAaYbLdHgw.m10936ixm() ? m9331RSAaYbLdHgwGP(timeline, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10408zyhKqkFVOX, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10405EcrQTnpuWeUzy, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10407ixm, j, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10406RSAaYb) : m9316EcrQTnpuWeU(timeline, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10408zyhKqkFVOX, j, -9223372036854775807L, mediaPeriodIdM9308XoBRSAaYbLdHgw.f10406RSAaYb);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m9348oBRSAaY(MediaPeriodInfo mediaPeriodInfo, MediaPeriodInfo mediaPeriodInfo2) {
        return mediaPeriodInfo.f9060EcrQTnpuWeUzy == mediaPeriodInfo2.f9060EcrQTnpuWeUzy && mediaPeriodInfo.f9065zyhKqkFVOX.equals(mediaPeriodInfo2.f9065zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m9349VOXoBRSAaYb(Timeline timeline, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.f9075RSAaYbLdHgwGP = preloadConfiguration;
        m9342AaYbLdHgwGPDjtfZ(timeline);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m9350jtfZsNJMlC() {
        final TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        for (MediaPeriodHolder mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = this.f9074lCixm; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN != null; mediaPeriodHolderM9294YbLdHgwGPDjtfZsN = mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.m9294YbLdHgwGPDjtfZsN()) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(mediaPeriodHolderM9294YbLdHgwGPDjtfZsN.f9057jtfZsNJMlC.f9065zyhKqkFVOX);
        }
        MediaPeriodHolder mediaPeriodHolder = this.f9072fZsNJMl;
        final MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder == null ? null : mediaPeriodHolder.f9057jtfZsNJMlC.f9065zyhKqkFVOX;
        this.f9071RSAaYb.mo8134RSAaYb(new Runnable() { // from class: androidx.media3.exoplayer.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ
            @Override // java.lang.Runnable
            public final void run() {
                this.f11631hKqkFVOX.f9077ixm.mo9494sNJMlCixm(zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN(), mediaPeriodId);
            }
        });
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m9351hKqkFVOX(MediaSource.MediaPeriodId mediaPeriodId) {
        return !mediaPeriodId.m10936ixm() && mediaPeriodId.f10409oBRSAaY == -1;
    }
}
