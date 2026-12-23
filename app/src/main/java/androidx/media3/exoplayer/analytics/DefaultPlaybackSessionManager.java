package androidx.media3.exoplayer.analytics;

import android.util.Base64;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultPlaybackSessionManager implements PlaybackSessionManager {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Timeline.Period f9231EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC0494cl f9232RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final HashMap f9233ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f9234puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Timeline.Window f9235zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Timeline f9236jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f9237qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public PlaybackSessionManager.Listener f9238oBRSAaY;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final InterfaceC0494cl f9230lCixm = new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.㲬NⅹJ㟕ÀᛑðᾷMᛰé㵨ú㖃lᘯþ㤩ùᇛòᜂÿ㵄C
        @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
        public final Object get() {
            return DefaultPlaybackSessionManager.m9685zyhKq();
        }
    };

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final Random f9229fZsNJMl = new Random();

    public final class SessionDescriptor {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f9239EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public MediaSource.MediaPeriodId f9240RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f9241ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f9242zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f9243jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f9245oBRSAaY;

        public SessionDescriptor(String str, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f9242zyhKqkFVOX = str;
            this.f9239EcrQTnpuWeUzy = i;
            this.f9241ixm = mediaPeriodId == null ? -1L : mediaPeriodId.f10406RSAaYb;
            if (mediaPeriodId == null || !mediaPeriodId.m10936ixm()) {
                return;
            }
            this.f9240RSAaYb = mediaPeriodId;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final int m9706DjtfZs(Timeline timeline, Timeline timeline2, int i) {
            if (i >= timeline.mo7774EcrQTnpuWeU()) {
                if (i < timeline2.mo7774EcrQTnpuWeU()) {
                    return i;
                }
                return -1;
            }
            timeline.m7844zyhKq(i, DefaultPlaybackSessionManager.this.f9235zyhKqkFVOX);
            for (int i2 = DefaultPlaybackSessionManager.this.f9235zyhKqkFVOX.f7833zyhKq; i2 <= DefaultPlaybackSessionManager.this.f9235zyhKqkFVOX.f7827RSAaYbLdHgwGP; i2++) {
                int iMo7772EcrQTnpuWeUzy = timeline2.mo7772EcrQTnpuWeUzy(timeline.mo7777qkFVOXoB(i2));
                if (iMo7772EcrQTnpuWeUzy != -1) {
                    return timeline2.m7845jtfZsNJMlC(iMo7772EcrQTnpuWeUzy, DefaultPlaybackSessionManager.this.f9231EcrQTnpuWeUzy).f7796ixm;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m9707fZsNJMl(AnalyticsListener.EventTime eventTime) {
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
            if (mediaPeriodId == null) {
                return this.f9239EcrQTnpuWeUzy != eventTime.f9206ixm;
            }
            long j = this.f9241ixm;
            if (j == -1) {
                return false;
            }
            if (mediaPeriodId.f10406RSAaYb > j) {
                return true;
            }
            if (this.f9240RSAaYb == null) {
                return false;
            }
            int iMo7772EcrQTnpuWeUzy = eventTime.f9202EcrQTnpuWeUzy.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX);
            int iMo7772EcrQTnpuWeUzy2 = eventTime.f9202EcrQTnpuWeUzy.mo7772EcrQTnpuWeUzy(this.f9240RSAaYb.f10408zyhKqkFVOX);
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f9203RSAaYb;
            if (mediaPeriodId2.f10406RSAaYb < this.f9240RSAaYb.f10406RSAaYb || iMo7772EcrQTnpuWeUzy < iMo7772EcrQTnpuWeUzy2) {
                return false;
            }
            if (iMo7772EcrQTnpuWeUzy > iMo7772EcrQTnpuWeUzy2) {
                return true;
            }
            if (!mediaPeriodId2.m10936ixm()) {
                int i = eventTime.f9203RSAaYb.f10409oBRSAaY;
                return i == -1 || i > this.f9240RSAaYb.f10405EcrQTnpuWeUzy;
            }
            MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.f9203RSAaYb;
            int i2 = mediaPeriodId3.f10405EcrQTnpuWeUzy;
            int i3 = mediaPeriodId3.f10407ixm;
            MediaSource.MediaPeriodId mediaPeriodId4 = this.f9240RSAaYb;
            int i4 = mediaPeriodId4.f10405EcrQTnpuWeUzy;
            return i2 > i4 || (i2 == i4 && i3 > mediaPeriodId4.f10407ixm);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m9708lCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (mediaPeriodId == null) {
                return i == this.f9239EcrQTnpuWeUzy;
            }
            MediaSource.MediaPeriodId mediaPeriodId2 = this.f9240RSAaYb;
            if (mediaPeriodId2 == null) {
                return !mediaPeriodId.m10936ixm() && mediaPeriodId.f10406RSAaYb == this.f9241ixm;
            }
            return mediaPeriodId.f10406RSAaYb == mediaPeriodId2.f10406RSAaYb && mediaPeriodId.f10405EcrQTnpuWeUzy == mediaPeriodId2.f10405EcrQTnpuWeUzy && mediaPeriodId.f10407ixm == mediaPeriodId2.f10407ixm;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean m9709qkFVOXoB(Timeline timeline, Timeline timeline2) {
            int iM9706DjtfZs = m9706DjtfZs(timeline, timeline2, this.f9239EcrQTnpuWeUzy);
            this.f9239EcrQTnpuWeUzy = iM9706DjtfZs;
            if (iM9706DjtfZs == -1) {
                return false;
            }
            MediaSource.MediaPeriodId mediaPeriodId = this.f9240RSAaYb;
            return mediaPeriodId == null || timeline2.mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX) != -1;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m9710YbLdHgwGPDjtfZsN(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            if (this.f9241ixm != -1 || i != this.f9239EcrQTnpuWeUzy || mediaPeriodId == null || mediaPeriodId.f10406RSAaYb < DefaultPlaybackSessionManager.this.m9689RSAaYbLdHgwGP()) {
                return;
            }
            this.f9241ixm = mediaPeriodId.f10406RSAaYb;
        }
    }

    public DefaultPlaybackSessionManager() {
        this(f9230lCixm);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static String m9685zyhKq() {
        byte[] bArr = new byte[12];
        f9229fZsNJMl.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized void mo9686EcrQTnpuWeUzy(AnalyticsListener.EventTime eventTime) {
        Assertions.m8066oBRSAaY(this.f9238oBRSAaY);
        if (eventTime.f9202EcrQTnpuWeUzy.m7847zyhKqkFVOX()) {
            return;
        }
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
        if (mediaPeriodId != null) {
            if (mediaPeriodId.f10406RSAaYb < m9689RSAaYbLdHgwGP()) {
                return;
            }
            SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f9233ixm.get(this.f9237qkFVOXoBRSAaY);
            if (sessionDescriptor != null && sessionDescriptor.f9241ixm == -1 && sessionDescriptor.f9239EcrQTnpuWeUzy != eventTime.f9206ixm) {
                return;
            }
        }
        SessionDescriptor sessionDescriptorM9688EcrQTnpuWeU = m9688EcrQTnpuWeU(eventTime.f9206ixm, eventTime.f9203RSAaYb);
        if (this.f9237qkFVOXoBRSAaY == null) {
            this.f9237qkFVOXoBRSAaY = sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX;
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f9203RSAaYb;
        if (mediaPeriodId2 != null && mediaPeriodId2.m10936ixm()) {
            MediaSource.MediaPeriodId mediaPeriodId3 = eventTime.f9203RSAaYb;
            MediaSource.MediaPeriodId mediaPeriodId4 = new MediaSource.MediaPeriodId(mediaPeriodId3.f10408zyhKqkFVOX, mediaPeriodId3.f10406RSAaYb, mediaPeriodId3.f10405EcrQTnpuWeUzy);
            SessionDescriptor sessionDescriptorM9688EcrQTnpuWeU2 = m9688EcrQTnpuWeU(eventTime.f9206ixm, mediaPeriodId4);
            if (!sessionDescriptorM9688EcrQTnpuWeU2.f9245oBRSAaY) {
                sessionDescriptorM9688EcrQTnpuWeU2.f9245oBRSAaY = true;
                eventTime.f9202EcrQTnpuWeUzy.mo7779puWeUzyhK(eventTime.f9203RSAaYb.f10408zyhKqkFVOX, this.f9231EcrQTnpuWeUzy);
                this.f9238oBRSAaY.mo9726kFVOXoBRSAaY(new AnalyticsListener.EventTime(eventTime.f9208zyhKqkFVOX, eventTime.f9202EcrQTnpuWeUzy, eventTime.f9206ixm, mediaPeriodId4, Math.max(0L, Util.m8357npuWeUzy(this.f9231EcrQTnpuWeUzy.m7866qkFVOXoBRSAaY(eventTime.f9203RSAaYb.f10405EcrQTnpuWeUzy)) + this.f9231EcrQTnpuWeUzy.m7857RSAaYbLdHgwGP()), eventTime.f9209jtfZsNJMlC, eventTime.f9210qkFVOXoBRSAaY, eventTime.f9207puWeUzyhK, eventTime.f9205lCixm, eventTime.f9204fZsNJMl), sessionDescriptorM9688EcrQTnpuWeU2.f9242zyhKqkFVOX);
            }
        }
        if (!sessionDescriptorM9688EcrQTnpuWeU.f9245oBRSAaY) {
            sessionDescriptorM9688EcrQTnpuWeU.f9245oBRSAaY = true;
            this.f9238oBRSAaY.mo9726kFVOXoBRSAaY(eventTime, sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX);
        }
        if (sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX.equals(this.f9237qkFVOXoBRSAaY) && !sessionDescriptorM9688EcrQTnpuWeU.f9243jtfZsNJMlC) {
            sessionDescriptorM9688EcrQTnpuWeU.f9243jtfZsNJMlC = true;
            this.f9238oBRSAaY.mo9732xm(eventTime, sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo9687RSAaYb(PlaybackSessionManager.Listener listener) {
        this.f9238oBRSAaY = listener;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final SessionDescriptor m9688EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        SessionDescriptor sessionDescriptor = null;
        long j = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : this.f9233ixm.values()) {
            sessionDescriptor2.m9710YbLdHgwGPDjtfZsN(i, mediaPeriodId);
            if (sessionDescriptor2.m9708lCixm(i, mediaPeriodId)) {
                long j2 = sessionDescriptor2.f9241ixm;
                if (j2 == -1 || j2 < j) {
                    sessionDescriptor = sessionDescriptor2;
                    j = j2;
                } else if (j2 == j && ((SessionDescriptor) Util.m8338lCixm(sessionDescriptor)).f9240RSAaYb != null && sessionDescriptor2.f9240RSAaYb != null) {
                    sessionDescriptor = sessionDescriptor2;
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = (String) this.f9232RSAaYb.get();
        SessionDescriptor sessionDescriptor3 = new SessionDescriptor(str, i, mediaPeriodId);
        this.f9233ixm.put(str, sessionDescriptor3);
        return sessionDescriptor3;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final long m9689RSAaYbLdHgwGP() {
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f9233ixm.get(this.f9237qkFVOXoBRSAaY);
        return (sessionDescriptor == null || sessionDescriptor.f9241ixm == -1) ? this.f9234puWeUzyhK + 1 : sessionDescriptor.f9241ixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m9690qkFVOXoB(SessionDescriptor sessionDescriptor) {
        if (sessionDescriptor.f9241ixm != -1) {
            this.f9234puWeUzyhK = sessionDescriptor.f9241ixm;
        }
        this.f9237qkFVOXoBRSAaY = null;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized String mo9691ixm() {
        return this.f9237qkFVOXoBRSAaY;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public synchronized void mo9692puWeUzyhK(AnalyticsListener.EventTime eventTime) {
        try {
            Assertions.m8066oBRSAaY(this.f9238oBRSAaY);
            Timeline timeline = this.f9236jtfZsNJMlC;
            this.f9236jtfZsNJMlC = eventTime.f9202EcrQTnpuWeUzy;
            Iterator it = this.f9233ixm.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                if (!sessionDescriptor.m9709qkFVOXoB(timeline, this.f9236jtfZsNJMlC) || sessionDescriptor.m9707fZsNJMl(eventTime)) {
                    it.remove();
                    if (sessionDescriptor.f9245oBRSAaY) {
                        if (sessionDescriptor.f9242zyhKqkFVOX.equals(this.f9237qkFVOXoBRSAaY)) {
                            m9690qkFVOXoB(sessionDescriptor);
                        }
                        this.f9238oBRSAaY.mo9730OXoBRSAa(eventTime, sessionDescriptor.f9242zyhKqkFVOX, false);
                    }
                }
            }
            m9696zyhKqkFVOX(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public synchronized void mo9693zyhKqkFVOX(AnalyticsListener.EventTime eventTime) {
        PlaybackSessionManager.Listener listener;
        try {
            String str = this.f9237qkFVOXoBRSAaY;
            if (str != null) {
                m9690qkFVOXoB((SessionDescriptor) Assertions.m8066oBRSAaY((SessionDescriptor) this.f9233ixm.get(str)));
            }
            Iterator it = this.f9233ixm.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                it.remove();
                if (sessionDescriptor.f9245oBRSAaY && (listener = this.f9238oBRSAaY) != null) {
                    listener.mo9730OXoBRSAa(eventTime, sessionDescriptor.f9242zyhKqkFVOX, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public synchronized boolean mo9694jtfZsNJMlC(AnalyticsListener.EventTime eventTime, String str) {
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f9233ixm.get(str);
        if (sessionDescriptor == null) {
            return false;
        }
        sessionDescriptor.m9710YbLdHgwGPDjtfZsN(eventTime.f9206ixm, eventTime.f9203RSAaYb);
        return sessionDescriptor.m9708lCixm(eventTime.f9206ixm, eventTime.f9203RSAaYb);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized void mo9695qkFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, int i) {
        try {
            Assertions.m8066oBRSAaY(this.f9238oBRSAaY);
            boolean z = i == 0;
            Iterator it = this.f9233ixm.values().iterator();
            while (it.hasNext()) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) it.next();
                if (sessionDescriptor.m9707fZsNJMl(eventTime)) {
                    it.remove();
                    if (sessionDescriptor.f9245oBRSAaY) {
                        boolean zEquals = sessionDescriptor.f9242zyhKqkFVOX.equals(this.f9237qkFVOXoBRSAaY);
                        boolean z2 = z && zEquals && sessionDescriptor.f9243jtfZsNJMlC;
                        if (zEquals) {
                            m9690qkFVOXoB(sessionDescriptor);
                        }
                        this.f9238oBRSAaY.mo9730OXoBRSAa(eventTime, sessionDescriptor.f9242zyhKqkFVOX, z2);
                    }
                }
            }
            m9696zyhKqkFVOX(eventTime);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m9696zyhKqkFVOX(AnalyticsListener.EventTime eventTime) {
        if (eventTime.f9202EcrQTnpuWeUzy.m7847zyhKqkFVOX()) {
            String str = this.f9237qkFVOXoBRSAaY;
            if (str != null) {
                m9690qkFVOXoB((SessionDescriptor) Assertions.m8066oBRSAaY((SessionDescriptor) this.f9233ixm.get(str)));
                return;
            }
            return;
        }
        SessionDescriptor sessionDescriptor = (SessionDescriptor) this.f9233ixm.get(this.f9237qkFVOXoBRSAaY);
        SessionDescriptor sessionDescriptorM9688EcrQTnpuWeU = m9688EcrQTnpuWeU(eventTime.f9206ixm, eventTime.f9203RSAaYb);
        this.f9237qkFVOXoBRSAaY = sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX;
        mo9686EcrQTnpuWeUzy(eventTime);
        MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
        if (mediaPeriodId == null || !mediaPeriodId.m10936ixm()) {
            return;
        }
        if (sessionDescriptor != null && sessionDescriptor.f9241ixm == eventTime.f9203RSAaYb.f10406RSAaYb && sessionDescriptor.f9240RSAaYb != null && sessionDescriptor.f9240RSAaYb.f10405EcrQTnpuWeUzy == eventTime.f9203RSAaYb.f10405EcrQTnpuWeUzy && sessionDescriptor.f9240RSAaYb.f10407ixm == eventTime.f9203RSAaYb.f10407ixm) {
            return;
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f9203RSAaYb;
        this.f9238oBRSAaY.mo9725lCixm(eventTime, m9688EcrQTnpuWeU(eventTime.f9206ixm, new MediaSource.MediaPeriodId(mediaPeriodId2.f10408zyhKqkFVOX, mediaPeriodId2.f10406RSAaYb)).f9242zyhKqkFVOX, sessionDescriptorM9688EcrQTnpuWeU.f9242zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public synchronized String mo9697oBRSAaY(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        return m9688EcrQTnpuWeU(timeline.mo7779puWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX, this.f9231EcrQTnpuWeUzy).f7796ixm, mediaPeriodId).f9242zyhKqkFVOX;
    }

    public DefaultPlaybackSessionManager(InterfaceC0494cl interfaceC0494cl) {
        this.f9232RSAaYb = interfaceC0494cl;
        this.f9235zyhKqkFVOX = new Timeline.Window();
        this.f9231EcrQTnpuWeUzy = new Timeline.Period();
        this.f9233ixm = new HashMap();
        this.f9236jtfZsNJMlC = Timeline.f7788zyhKqkFVOX;
        this.f9234puWeUzyhK = -1L;
    }
}
