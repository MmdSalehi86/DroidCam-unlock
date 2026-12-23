package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class VideoFrameReleaseHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DisplayHelper f11479EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f11480DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f11481RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f11482fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f11483EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float f11484lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f11485RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f11486qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VSyncSampler f11487ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f11488puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FixedFrameRateEstimator f11489zyhKqkFVOX = new FixedFrameRateEstimator();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f11490YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f11491zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f11492jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f11493qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f11494zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Surface f11495oBRSAaY;

    public static final class Api30 {
        private Api30() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m11921zyhKqkFVOX(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                Log.m8163RSAaYb("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    public final class DisplayHelper implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final DisplayManager f11497hKqkFVOX;

        public DisplayHelper(DisplayManager displayManager) {
            this.f11497hKqkFVOX = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                VideoFrameReleaseHelper.this.m11910EcrQTnpuWeU(m11924zyhKqkFVOX());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m11922EcrQTnpuWeUzy() {
            this.f11497hKqkFVOX.registerDisplayListener(this, Util.m8342VOXoBRSAa());
            VideoFrameReleaseHelper.this.m11910EcrQTnpuWeU(m11924zyhKqkFVOX());
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m11923ixm() {
            this.f11497hKqkFVOX.unregisterDisplayListener(this);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Display m11924zyhKqkFVOX() {
            return this.f11497hKqkFVOX.getDisplay(0);
        }
    }

    public static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public static final VSyncSampler f11498jtfZsNJMlC = new VSyncSampler();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final HandlerThread f11499VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Choreographer f11500RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Handler f11501EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f11502LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public volatile long f11503hKqkFVOX = -9223372036854775807L;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f11499VOXoBRSAa = handlerThread;
            handlerThread.start();
            Handler handlerM8381EcrQTnpuWeUz = Util.m8381EcrQTnpuWeUz(handlerThread.getLooper(), this);
            this.f11501EcrQTnpuWeUz = handlerM8381EcrQTnpuWeUz;
            handlerM8381EcrQTnpuWeUz.sendEmptyMessage(1);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static VSyncSampler m11925RSAaYb() {
            return f11498jtfZsNJMlC;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.f11503hKqkFVOX = j;
            ((Choreographer) Assertions.m8066oBRSAaY(this.f11500RSAaY)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                m11927ixm();
                return true;
            }
            if (i == 2) {
                m11926EcrQTnpuWeUzy();
                return true;
            }
            if (i != 3) {
                return false;
            }
            m11929jtfZsNJMlC();
            return true;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m11926EcrQTnpuWeUzy() {
            Choreographer choreographer = this.f11500RSAaY;
            if (choreographer != null) {
                int i = this.f11502LdHgwGPDjtfZsNJM + 1;
                this.f11502LdHgwGPDjtfZsNJM = i;
                if (i == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m11927ixm() {
            try {
                this.f11500RSAaY = Choreographer.getInstance();
            } catch (RuntimeException e) {
                Log.m8164lCixm("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m11928zyhKqkFVOX() {
            this.f11501EcrQTnpuWeUz.sendEmptyMessage(2);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m11929jtfZsNJMlC() {
            Choreographer choreographer = this.f11500RSAaY;
            if (choreographer != null) {
                int i = this.f11502LdHgwGPDjtfZsNJM - 1;
                this.f11502LdHgwGPDjtfZsNJM = i;
                if (i == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f11503hKqkFVOX = -9223372036854775807L;
                }
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m11930oBRSAaY() {
            this.f11501EcrQTnpuWeUz.sendEmptyMessage(3);
        }
    }

    public VideoFrameReleaseHelper(Context context) {
        DisplayHelper displayHelperM11917jtfZsNJMlC = m11917jtfZsNJMlC(context);
        this.f11479EcrQTnpuWeUzy = displayHelperM11917jtfZsNJMlC;
        this.f11487ixm = displayHelperM11917jtfZsNJMlC != null ? VSyncSampler.m11925RSAaYb() : null;
        this.f11490YbLdHgwGPDjtfZsN = -9223372036854775807L;
        this.f11480DjtfZs = -9223372036854775807L;
        this.f11492jtfZsNJMlC = -1.0f;
        this.f11484lCixm = 1.0f;
        this.f11482fZsNJMl = 0;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m11903ixm(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m11905oBRSAaY(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            long j6 = j3 + j5;
            j4 = j5;
            j5 = j6;
        }
        return j5 - j < j - j4 ? j5 : j4;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m11906EcrQTnpuWeUzy(long j) {
        long j2;
        if (this.f11483EcrQTnpuWeU == -1 || !this.f11489zyhKqkFVOX.m11800oBRSAaY()) {
            j2 = j;
        } else {
            long jM11797zyhKqkFVOX = this.f11494zyhKqkFVOX + ((long) ((this.f11489zyhKqkFVOX.m11797zyhKqkFVOX() * (this.f11486qkFVOXoB - this.f11483EcrQTnpuWeU)) / this.f11484lCixm));
            if (m11903ixm(j, jM11797zyhKqkFVOX)) {
                j2 = jM11797zyhKqkFVOX;
            } else {
                m11916zyhKq();
                j2 = j;
            }
        }
        this.f11491zyhKq = this.f11486qkFVOXoB;
        this.f11485RSAaYbLdHgwGP = j2;
        VSyncSampler vSyncSampler = this.f11487ixm;
        if (vSyncSampler != null && this.f11490YbLdHgwGPDjtfZsN != -9223372036854775807L) {
            long j3 = vSyncSampler.f11503hKqkFVOX;
            if (j3 != -9223372036854775807L) {
                return m11905oBRSAaY(j2, j3, this.f11490YbLdHgwGPDjtfZsN) - this.f11480DjtfZs;
            }
        }
        return j2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m11907DjtfZs() {
        this.f11481RSAaYb = false;
        DisplayHelper displayHelper = this.f11479EcrQTnpuWeUzy;
        if (displayHelper != null) {
            displayHelper.m11923ixm();
            ((VSyncSampler) Assertions.m8066oBRSAaY(this.f11487ixm)).m11930oBRSAaY();
        }
        m11908RSAaYb();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m11908RSAaYb() {
        Surface surface;
        if (Util.f8239zyhKqkFVOX < 30 || (surface = this.f11495oBRSAaY) == null || this.f11482fZsNJMl == Integer.MIN_VALUE || this.f11488puWeUzyhK == 0.0f) {
            return;
        }
        this.f11488puWeUzyhK = 0.0f;
        Api30.m11921zyhKqkFVOX(surface, 0.0f);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m11909fZsNJMl() {
        m11916zyhKq();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m11910EcrQTnpuWeU(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f11490YbLdHgwGPDjtfZsN = refreshRate;
            this.f11480DjtfZs = (refreshRate * 80) / 100;
        } else {
            Log.m8166puWeUzyhK("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f11490YbLdHgwGPDjtfZsN = -9223372036854775807L;
            this.f11480DjtfZs = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m11911lCixm(float f) {
        this.f11484lCixm = f;
        m11916zyhKq();
        m11919OXoBRSAaYbL(false);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m11912RSAaYbLdHgwGP(int i) {
        if (this.f11482fZsNJMl == i) {
            return;
        }
        this.f11482fZsNJMl = i;
        m11919OXoBRSAaYbL(true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m11913qkFVOXoB(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f11495oBRSAaY == surface) {
            return;
        }
        m11908RSAaYb();
        this.f11495oBRSAaY = surface;
        m11919OXoBRSAaYbL(true);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m11914puWeUzyhK(long j) {
        long j2 = this.f11491zyhKq;
        if (j2 != -1) {
            this.f11483EcrQTnpuWeU = j2;
            this.f11494zyhKqkFVOX = this.f11485RSAaYbLdHgwGP;
        }
        this.f11486qkFVOXoB++;
        this.f11489zyhKqkFVOX.m11798jtfZsNJMlC(j * 1000);
        m11920zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m11915YbLdHgwGPDjtfZsN() {
        this.f11481RSAaYb = true;
        m11916zyhKq();
        if (this.f11479EcrQTnpuWeUzy != null) {
            ((VSyncSampler) Assertions.m8066oBRSAaY(this.f11487ixm)).m11928zyhKqkFVOX();
            this.f11479EcrQTnpuWeUzy.m11922EcrQTnpuWeUzy();
        }
        m11919OXoBRSAaYbL(false);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m11916zyhKq() {
        this.f11486qkFVOXoB = 0L;
        this.f11483EcrQTnpuWeU = -1L;
        this.f11491zyhKq = -1L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final DisplayHelper m11917jtfZsNJMlC(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new DisplayHelper(displayManager);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m11918qkFVOXoBRSAaY(float f) {
        this.f11492jtfZsNJMlC = f;
        this.f11489zyhKqkFVOX.m11799qkFVOXoBRSAaY();
        m11920zyhKqkFVOX();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m11919OXoBRSAaYbL(boolean z) {
        Surface surface;
        float f;
        if (Util.f8239zyhKqkFVOX < 30 || (surface = this.f11495oBRSAaY) == null || this.f11482fZsNJMl == Integer.MIN_VALUE) {
            return;
        }
        if (this.f11481RSAaYb) {
            float f2 = this.f11493qkFVOXoBRSAaY;
            if (f2 != -1.0f) {
                f = f2 * this.f11484lCixm;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        if (z || this.f11488puWeUzyhK != f) {
            this.f11488puWeUzyhK = f;
            Api30.m11921zyhKqkFVOX(surface, f);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m11920zyhKqkFVOX() {
        if (Util.f8239zyhKqkFVOX < 30 || this.f11495oBRSAaY == null) {
            return;
        }
        float fM11794EcrQTnpuWeUzy = this.f11489zyhKqkFVOX.m11800oBRSAaY() ? this.f11489zyhKqkFVOX.m11794EcrQTnpuWeUzy() : this.f11492jtfZsNJMlC;
        float f = this.f11493qkFVOXoBRSAaY;
        if (fM11794EcrQTnpuWeUzy == f) {
            return;
        }
        if (fM11794EcrQTnpuWeUzy != -1.0f && f != -1.0f) {
            if (Math.abs(fM11794EcrQTnpuWeUzy - this.f11493qkFVOXoBRSAaY) < ((!this.f11489zyhKqkFVOX.m11800oBRSAaY() || this.f11489zyhKqkFVOX.m11795RSAaYb() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM11794EcrQTnpuWeUzy == -1.0f && this.f11489zyhKqkFVOX.m11796ixm() < 30) {
            return;
        }
        this.f11493qkFVOXoBRSAaY = fM11794EcrQTnpuWeUzy;
        m11919OXoBRSAaYbL(false);
    }
}
