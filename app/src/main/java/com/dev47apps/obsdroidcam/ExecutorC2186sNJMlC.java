package com.dev47apps.obsdroidcam;

import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛃è㕈Ù㠥s㕣N㿙JᎯÀᒺðᣪM㿬éᓝúᅞlᣈþἒùၓò㩶ÿ㓋Cᨼµ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC2186sNJMlC implements Executor, Closeable {
    public volatile /* synthetic */ int _isTerminated$volatile;
    public volatile /* synthetic */ long controlState$volatile;
    public volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f22828VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f22829RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final C1475yf f22830zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f22831EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final C2603lCixm f22832LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final C2603lCixm f22833jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f22834hKqkFVOX;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final zyhKqkFVOX f22823lCixm = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22826ZsNJMlCixm = AtomicLongFieldUpdater.newUpdater(ExecutorC2186sNJMlC.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f22824EcrQTnpuWeU = AtomicLongFieldUpdater.newUpdater(ExecutorC2186sNJMlC.class, "controlState$volatile");

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f22827Cixm = AtomicIntegerFieldUpdater.newUpdater(ExecutorC2186sNJMlC.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final C0673gl f22825XoBRSAaYbLdHgw = new C0673gl("NOT_IN_STACK");

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛃è㕈Ù㠥s㕣N㿙JᎯÀᒺðᣪM㿬éᓝúᅞlᣈþἒùၓò㩶ÿ㓋Cᨼµ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public /* synthetic */ class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f22835zyhKqkFVOX;

        static {
            int[] iArr = new int[RSAaYb.values().length];
            try {
                iArr[RSAaYb.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RSAaYb.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RSAaYb.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RSAaYb.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RSAaYb.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f22835zyhKqkFVOX = iArr;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛃è㕈Ù㠥s㕣N㿙JᎯÀᒺðᣪM㿬éᓝúᅞlᣈþἒùၓò㩶ÿ㓋Cᨼµ$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public enum RSAaYb {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public static final /* synthetic */ RSAaYbLdHgwGPDjtf f22838zyhKqkFVO = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(m25204RSAaYb());
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛃è㕈Ù㠥s㕣N㿙JᎯÀᒺðᣪM㿬éᓝúᅞlᣈþἒùၓò㩶ÿ㓋Cᨼµ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public final class ixm extends Thread {

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f22843ZsNJMlCixm = AtomicIntegerFieldUpdater.newUpdater(ixm.class, "workerCtl$volatile");
        public volatile int indexInArray;
        public volatile Object nextParkedWorker;
        public volatile /* synthetic */ int workerCtl$volatile;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public RSAaYb f22845VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public long f22846RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean f22847zyhKqkFVO;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final C0365Ye f22848EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public long f22849LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f22850jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final C0590es f22851hKqkFVOX;

        public ixm() {
            setDaemon(true);
            setContextClassLoader(ExecutorC2186sNJMlC.this.getClass().getClassLoader());
            this.f22851hKqkFVOX = new C0590es();
            this.f22848EcrQTnpuWeUz = new C0365Ye();
            this.f22845VOXoBRSAa = RSAaYb.DORMANT;
            this.nextParkedWorker = ExecutorC2186sNJMlC.f22825XoBRSAaYbLdHgw;
            int iNanoTime = (int) System.nanoTime();
            this.f22850jtfZsNJMlC = iNanoTime == 0 ? 42 : iNanoTime;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m25215qkFVOXoB();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m25207EcrQTnpuWeUzy(Hl hl) {
            this.f22846RSAaY = 0L;
            if (this.f22845VOXoBRSAa == RSAaYb.PARKING) {
                this.f22845VOXoBRSAa = RSAaYb.BLOCKING;
            }
            if (!hl.f16991EcrQTnpuWeUz) {
                ExecutorC2186sNJMlC.this.m25195x6428a58a(hl);
                return;
            }
            if (m25222OXoBRSAaYbL(RSAaYb.BLOCKING)) {
                ExecutorC2186sNJMlC.this.m25188vIEcrQTnpuWeU();
            }
            ExecutorC2186sNJMlC.this.m25195x6428a58a(hl);
            ExecutorC2186sNJMlC.m25184RSAaY().addAndGet(ExecutorC2186sNJMlC.this, -2097152L);
            if (this.f22845VOXoBRSAa != RSAaYb.TERMINATED) {
                this.f22845VOXoBRSAa = RSAaYb.DORMANT;
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final Hl m25208DjtfZs() {
            if (m25210fZsNJMl(2) == 0) {
                Hl hl = (Hl) ExecutorC2186sNJMlC.this.f22832LdHgwGPDjtfZsNJM.m17541oBRSAaY();
                return hl != null ? hl : (Hl) ExecutorC2186sNJMlC.this.f22833jtfZsNJMlC.m17541oBRSAaY();
            }
            Hl hl2 = (Hl) ExecutorC2186sNJMlC.this.f22833jtfZsNJMlC.m17541oBRSAaY();
            return hl2 != null ? hl2 : (Hl) ExecutorC2186sNJMlC.this.f22832LdHgwGPDjtfZsNJM.m17541oBRSAaY();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Hl m25209RSAaYb() {
            Hl hlM20268DjtfZs = this.f22851hKqkFVOX.m20268DjtfZs();
            if (hlM20268DjtfZs != null) {
                return hlM20268DjtfZs;
            }
            Hl hl = (Hl) ExecutorC2186sNJMlC.this.f22833jtfZsNJMlC.m17541oBRSAaY();
            return hl == null ? m25213DjtfZsNJMl(1) : hl;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int m25210fZsNJMl(int i) {
            int i2 = this.f22850jtfZsNJMlC;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.f22850jtfZsNJMlC = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final boolean m25211EcrQTnpuWeU() {
            long j;
            if (this.f22845VOXoBRSAa == RSAaYb.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC2186sNJMlC executorC2186sNJMlC = ExecutorC2186sNJMlC.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM25184RSAaY = ExecutorC2186sNJMlC.m25184RSAaY();
            do {
                j = atomicLongFieldUpdaterM25184RSAaY.get(executorC2186sNJMlC);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC2186sNJMlC.m25184RSAaY().compareAndSet(executorC2186sNJMlC, j, j - 4398046511104L));
            this.f22845VOXoBRSAa = RSAaYb.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m25212lCixm() {
            return this.nextParkedWorker != ExecutorC2186sNJMlC.f22825XoBRSAaYbLdHgw;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final Hl m25213DjtfZsNJMl(int i) {
            int i2 = (int) (ExecutorC2186sNJMlC.m25184RSAaY().get(ExecutorC2186sNJMlC.this) & 2097151);
            if (i2 < 2) {
                return null;
            }
            int iM25210fZsNJMl = m25210fZsNJMl(i2);
            ExecutorC2186sNJMlC executorC2186sNJMlC = ExecutorC2186sNJMlC.this;
            long jMin = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                iM25210fZsNJMl++;
                if (iM25210fZsNJMl > i2) {
                    iM25210fZsNJMl = 1;
                }
                ixm ixmVar = (ixm) executorC2186sNJMlC.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy(iM25210fZsNJMl);
                if (ixmVar != null && ixmVar != this) {
                    long jM20279OXoBRSAaYbL = ixmVar.f22851hKqkFVOX.m20279OXoBRSAaYbL(i, this.f22848EcrQTnpuWeUz);
                    if (jM20279OXoBRSAaYbL == -1) {
                        C0365Ye c0365Ye = this.f22848EcrQTnpuWeUz;
                        Hl hl = (Hl) c0365Ye.f18220hKqkFVOX;
                        c0365Ye.f18220hKqkFVOX = null;
                        return hl;
                    }
                    if (jM20279OXoBRSAaYbL > 0) {
                        jMin = Math.min(jMin, jM20279OXoBRSAaYbL);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f22849LdHgwGPDjtfZsNJM = jMin;
            return null;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m25214RSAaYbLdHgwGP(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m25215qkFVOXoB() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (ExecutorC2186sNJMlC.this.isTerminated() || this.f22845VOXoBRSAa == RSAaYb.TERMINATED) {
                        break loop0;
                    }
                    Hl hlM25224oBRSAaY = m25224oBRSAaY(this.f22847zyhKqkFVO);
                    if (hlM25224oBRSAaY != null) {
                        this.f22849LdHgwGPDjtfZsNJM = 0L;
                        m25207EcrQTnpuWeUzy(hlM25224oBRSAaY);
                        break;
                    }
                    this.f22847zyhKqkFVO = false;
                    if (this.f22849LdHgwGPDjtfZsNJM == 0) {
                        m25223zyhKqkFVOX();
                    } else {
                        if (z) {
                            m25222OXoBRSAaYbL(RSAaYb.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f22849LdHgwGPDjtfZsNJM);
                            this.f22849LdHgwGPDjtfZsNJM = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            m25222OXoBRSAaYbL(RSAaYb.TERMINATED);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final void m25216ixm() {
            ExecutorC2186sNJMlC executorC2186sNJMlC = ExecutorC2186sNJMlC.this;
            synchronized (executorC2186sNJMlC.f22830zyhKqkFVO) {
                try {
                    if (executorC2186sNJMlC.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC2186sNJMlC.m25184RSAaY().get(executorC2186sNJMlC) & 2097151)) <= executorC2186sNJMlC.f22834hKqkFVOX) {
                        return;
                    }
                    if (f22843ZsNJMlCixm.compareAndSet(this, -1, 1)) {
                        int i = this.indexInArray;
                        m25219zyhKq(0);
                        executorC2186sNJMlC.m25202Cixm(this, i, 0);
                        int andDecrement = (int) (2097151 & ExecutorC2186sNJMlC.m25184RSAaY().getAndDecrement(executorC2186sNJMlC));
                        if (andDecrement != i) {
                            Object objM21959EcrQTnpuWeUzy = executorC2186sNJMlC.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy(andDecrement);
                            N.m18273ixm(objM21959EcrQTnpuWeUzy);
                            ixm ixmVar = (ixm) objM21959EcrQTnpuWeUzy;
                            executorC2186sNJMlC.f22830zyhKqkFVO.m21960ixm(i, ixmVar);
                            ixmVar.m25219zyhKq(i);
                            executorC2186sNJMlC.m25202Cixm(ixmVar, andDecrement, i);
                        }
                        executorC2186sNJMlC.f22830zyhKqkFVO.m21960ixm(andDecrement, null);
                        Ho ho = Ho.f16996zyhKqkFVOX;
                        this.f22845VOXoBRSAa = RSAaYb.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Hl m25217ixm(boolean z) {
            Hl hlM25208DjtfZs;
            Hl hlM25208DjtfZs2;
            if (z) {
                boolean z2 = m25210fZsNJMl(ExecutorC2186sNJMlC.this.f22834hKqkFVOX * 2) == 0;
                if (z2 && (hlM25208DjtfZs2 = m25208DjtfZs()) != null) {
                    return hlM25208DjtfZs2;
                }
                Hl hlM20277YbLdHgwGPDjtfZsN = this.f22851hKqkFVOX.m20277YbLdHgwGPDjtfZsN();
                if (hlM20277YbLdHgwGPDjtfZsN != null) {
                    return hlM20277YbLdHgwGPDjtfZsN;
                }
                if (!z2 && (hlM25208DjtfZs = m25208DjtfZs()) != null) {
                    return hlM25208DjtfZs;
                }
            } else {
                Hl hlM25208DjtfZs3 = m25208DjtfZs();
                if (hlM25208DjtfZs3 != null) {
                    return hlM25208DjtfZs3;
                }
            }
            return m25213DjtfZsNJMl(3);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m25218YbLdHgwGPDjtfZsN() {
            if (this.f22846RSAaY == 0) {
                this.f22846RSAaY = System.nanoTime() + ExecutorC2186sNJMlC.this.f22828VOXoBRSAa;
            }
            LockSupport.parkNanos(ExecutorC2186sNJMlC.this.f22828VOXoBRSAa);
            if (System.nanoTime() - this.f22846RSAaY >= 0) {
                this.f22846RSAaY = 0L;
                m25216ixm();
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int m25220jtfZsNJMlC() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Object m25221qkFVOXoBRSAaY() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final boolean m25222OXoBRSAaYbL(RSAaYb rSAaYb) {
            RSAaYb rSAaYb2 = this.f22845VOXoBRSAa;
            boolean z = rSAaYb2 == RSAaYb.CPU_ACQUIRED;
            if (z) {
                ExecutorC2186sNJMlC.m25184RSAaY().addAndGet(ExecutorC2186sNJMlC.this, 4398046511104L);
            }
            if (rSAaYb2 != rSAaYb) {
                this.f22845VOXoBRSAa = rSAaYb;
            }
            return z;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m25223zyhKqkFVOX() {
            if (!m25212lCixm()) {
                ExecutorC2186sNJMlC.this.m25196YbLdHgwGPDjtfZsN(this);
                return;
            }
            f22843ZsNJMlCixm.set(this, -1);
            while (m25212lCixm() && f22843ZsNJMlCixm.get(this) == -1 && !ExecutorC2186sNJMlC.this.isTerminated() && this.f22845VOXoBRSAa != RSAaYb.TERMINATED) {
                m25222OXoBRSAaYbL(RSAaYb.PARKING);
                Thread.interrupted();
                m25218YbLdHgwGPDjtfZsN();
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Hl m25224oBRSAaY(boolean z) {
            return m25211EcrQTnpuWeU() ? m25217ixm(z) : m25209RSAaYb();
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m25219zyhKq(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(ExecutorC2186sNJMlC.this.f22829RSAaY);
            sb.append("-worker-");
            sb.append(i == 0 ? NucPvexsjct.SsjcZFtfiIdG : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public ixm(ExecutorC2186sNJMlC executorC2186sNJMlC, int i) {
            this();
            m25219zyhKq(i);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛃è㕈Ù㠥s㕣N㿙JᎯÀᒺðᣪM㿬éᓝúᅞlᣈþἒùၓò㩶ÿ㓋Cᨼµ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public ExecutorC2186sNJMlC(int i, int i2, long j, String str) {
        this.f22834hKqkFVOX = i;
        this.f22831EcrQTnpuWeUz = i2;
        this.f22828VOXoBRSAa = j;
        this.f22829RSAaY = str;
        if (i < 1) {
            throw new IllegalArgumentException(("Core pool size " + i + " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j > 0) {
            this.f22832LdHgwGPDjtfZsNJM = new C2603lCixm();
            this.f22833jtfZsNJMlC = new C2603lCixm();
            this.f22830zyhKqkFVO = new C1475yf((i + 1) * 2);
            this.controlState$volatile = ((long) i) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static /* synthetic */ boolean m25182x30d4d93a(ExecutorC2186sNJMlC executorC2186sNJMlC, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = f22824EcrQTnpuWeU.get(executorC2186sNJMlC);
        }
        return executorC2186sNJMlC.m25199zyhK(j);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ void m25183VOXoBRSAa(ExecutorC2186sNJMlC executorC2186sNJMlC, Runnable runnable, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        executorC2186sNJMlC.m25197EcrQTnpuWeUz(runnable, z, z2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater m25184RSAaY() {
        return f22824EcrQTnpuWeU;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m25194LdHgwGPDjtfZ(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m25183VOXoBRSAa(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return f22827Cixm.get(this) == 1;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM21961zyhKqkFVOX = this.f22830zyhKqkFVO.m21961zyhKqkFVOX();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iM21961zyhKqkFVOX; i6++) {
            ixm ixmVar = (ixm) this.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy(i6);
            if (ixmVar != null) {
                int iM20271lCixm = ixmVar.f22851hKqkFVOX.m20271lCixm();
                int i7 = EcrQTnpuWeUzy.f22835zyhKqkFVOX[ixmVar.f22845VOXoBRSAa.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM20271lCixm);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i7 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM20271lCixm);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i7 == 4) {
                    i4++;
                    if (iM20271lCixm > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM20271lCixm);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i7 != 5) {
                        throw new C0572ea();
                    }
                    i5++;
                }
            }
        }
        long j = f22824EcrQTnpuWeU.get(this);
        return this.f22829RSAaY + '@' + hKqkFVO.m23258EcrQTnpuWeUzy(this) + "[Pool Size {core = " + this.f22834hKqkFVOX + ", max = " + this.f22831EcrQTnpuWeUz + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f22832LdHgwGPDjtfZsNJM.m17539ixm() + ", global blocking queue size = " + this.f22833jtfZsNJMlC.m17539ixm() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((4398044413952L & j) >> 21)) + ", CPUs acquired = " + (this.f22834hKqkFVOX - ((int) ((9223367638808264704L & j) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m25188vIEcrQTnpuWeU() {
        if (m25193AaYbLdH() || m25182x30d4d93a(this, 0L, 1, null)) {
            return;
        }
        m25193AaYbLdH();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m25189RSAaYb(Hl hl) {
        return hl.f16991EcrQTnpuWeUz ? this.f22833jtfZsNJMlC.m17540zyhKqkFVOX(hl) : this.f22832LdHgwGPDjtfZsNJM.m17540zyhKqkFVOX(hl);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final Hl m25190(ixm ixmVar, Hl hl, boolean z) {
        RSAaYb rSAaYb;
        if (ixmVar == null || (rSAaYb = ixmVar.f22845VOXoBRSAa) == RSAaYb.TERMINATED) {
            return hl;
        }
        if (!hl.f16991EcrQTnpuWeUz && rSAaYb == RSAaYb.BLOCKING) {
            return hl;
        }
        ixmVar.f22847zyhKqkFVO = true;
        return ixmVar.f22851hKqkFVOX.m20276zyhKqkFVOX(hl, z);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Hl m25191fZsNJMl(Runnable runnable, boolean z) {
        long jMo18681zyhKqkFVOX = Nl.f17405jtfZsNJMlC.mo18681zyhKqkFVOX();
        if (!(runnable instanceof Hl)) {
            return Nl.m18311EcrQTnpuWeUzy(runnable, jMo18681zyhKqkFVOX, z);
        }
        Hl hl = (Hl) runnable;
        hl.f16992hKqkFVOX = jMo18681zyhKqkFVOX;
        hl.f16991EcrQTnpuWeUz = z;
        return hl;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final ixm m25192OXoBRS() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22826ZsNJMlCixm;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            ixm ixmVar = (ixm) this.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy((int) (2097151 & j));
            if (ixmVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & (-2097152);
            int iM25198YbLdHgw = m25198YbLdHgw(ixmVar);
            if (iM25198YbLdHgw >= 0 && f22826ZsNJMlCixm.compareAndSet(this, j, ((long) iM25198YbLdHgw) | j2)) {
                ixmVar.m25214RSAaYbLdHgwGP(f22825XoBRSAaYbLdHgw);
                return ixmVar;
            }
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m25193AaYbLdH() {
        ixm ixmVarM25192OXoBRS;
        do {
            ixmVarM25192OXoBRS = m25192OXoBRS();
            if (ixmVarM25192OXoBRS == null) {
                return false;
            }
        } while (!ixm.f22843ZsNJMlCixm.compareAndSet(ixmVarM25192OXoBRS, -1, 0));
        LockSupport.unpark(ixmVarM25192OXoBRS);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m25194LdHgwGPDjtfZ(long j) throws InterruptedException {
        int i;
        Hl hlM25224oBRSAaY;
        if (f22827Cixm.compareAndSet(this, 0, 1)) {
            ixm ixmVarM25200YbLdHgwGPDjtfZsN = m25200YbLdHgwGPDjtfZsN();
            synchronized (this.f22830zyhKqkFVO) {
                i = (int) (m25184RSAaY().get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objM21959EcrQTnpuWeUzy = this.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy(i2);
                    N.m18273ixm(objM21959EcrQTnpuWeUzy);
                    ixm ixmVar = (ixm) objM21959EcrQTnpuWeUzy;
                    if (ixmVar != ixmVarM25200YbLdHgwGPDjtfZsN) {
                        while (ixmVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(ixmVar);
                            ixmVar.join(j);
                        }
                        ixmVar.f22851hKqkFVOX.m20269fZsNJMl(this.f22833jtfZsNJMlC);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f22833jtfZsNJMlC.m17538EcrQTnpuWeUzy();
            this.f22832LdHgwGPDjtfZsNJM.m17538EcrQTnpuWeUzy();
            while (true) {
                if (ixmVarM25200YbLdHgwGPDjtfZsN == null) {
                    hlM25224oBRSAaY = (Hl) this.f22832LdHgwGPDjtfZsNJM.m17541oBRSAaY();
                    if (hlM25224oBRSAaY == null && (hlM25224oBRSAaY = (Hl) this.f22833jtfZsNJMlC.m17541oBRSAaY()) == null) {
                        break;
                    }
                } else {
                    hlM25224oBRSAaY = ixmVarM25200YbLdHgwGPDjtfZsN.m25224oBRSAaY(true);
                    if (hlM25224oBRSAaY == null) {
                        hlM25224oBRSAaY = (Hl) this.f22832LdHgwGPDjtfZsNJM.m17541oBRSAaY();
                        if (hlM25224oBRSAaY == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m25195x6428a58a(hlM25224oBRSAaY);
            }
            if (ixmVarM25200YbLdHgwGPDjtfZsN != null) {
                ixmVarM25200YbLdHgwGPDjtfZsN.m25222OXoBRSAaYbL(RSAaYb.TERMINATED);
            }
            f22826ZsNJMlCixm.set(this, 0L);
            f22824EcrQTnpuWeU.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m25195x6428a58a(Hl hl) {
        try {
            hl.run();
            AbstractC2459Cixm.m25790zyhKqkFVOX();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC2459Cixm.m25790zyhKqkFVOX();
            }
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m25196YbLdHgwGPDjtfZsN(ixm ixmVar) {
        long j;
        int iM25220jtfZsNJMlC;
        if (ixmVar.m25221qkFVOXoBRSAaY() != f22825XoBRSAaYbLdHgw) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22826ZsNJMlCixm;
        do {
            j = atomicLongFieldUpdater.get(this);
            iM25220jtfZsNJMlC = ixmVar.m25220jtfZsNJMlC();
            ixmVar.m25214RSAaYbLdHgwGP(this.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy((int) (2097151 & j)));
        } while (!f22826ZsNJMlCixm.compareAndSet(this, j, ((2097152 + j) & (-2097152)) | ((long) iM25220jtfZsNJMlC)));
        return true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m25197EcrQTnpuWeUz(Runnable runnable, boolean z, boolean z2) {
        AbstractC2459Cixm.m25790zyhKqkFVOX();
        Hl hlM25191fZsNJMl = m25191fZsNJMl(runnable, z);
        boolean z3 = hlM25191fZsNJMl.f16991EcrQTnpuWeUz;
        long jAddAndGet = z3 ? f22824EcrQTnpuWeU.addAndGet(this, 2097152L) : 0L;
        Hl hlM25190 = m25190(m25200YbLdHgwGPDjtfZsN(), hlM25191fZsNJMl, z2);
        if (hlM25190 != null && !m25189RSAaYb(hlM25190)) {
            throw new RejectedExecutionException(this.f22829RSAaY + " was terminated");
        }
        if (z3) {
            m25203tfZsNJMlCixm(jAddAndGet);
        } else {
            m25188vIEcrQTnpuWeU();
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m25198YbLdHgw(ixm ixmVar) {
        Object objM25221qkFVOXoBRSAaY = ixmVar.m25221qkFVOXoBRSAaY();
        while (objM25221qkFVOXoBRSAaY != f22825XoBRSAaYbLdHgw) {
            if (objM25221qkFVOXoBRSAaY == null) {
                return 0;
            }
            ixm ixmVar2 = (ixm) objM25221qkFVOXoBRSAaY;
            int iM25220jtfZsNJMlC = ixmVar2.m25220jtfZsNJMlC();
            if (iM25220jtfZsNJMlC != 0) {
                return iM25220jtfZsNJMlC;
            }
            objM25221qkFVOXoBRSAaY = ixmVar2.m25221qkFVOXoBRSAaY();
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final boolean m25199zyhK(long j) {
        if (AbstractC0218Fe.m17451EcrQTnpuWeUzy(((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21)), 0) < this.f22834hKqkFVOX) {
            int iM25201oBRSAaY = m25201oBRSAaY();
            if (iM25201oBRSAaY == 1 && this.f22834hKqkFVOX > 1) {
                m25201oBRSAaY();
            }
            if (iM25201oBRSAaY > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ixm m25200YbLdHgwGPDjtfZsN() {
        Thread threadCurrentThread = Thread.currentThread();
        ixm ixmVar = threadCurrentThread instanceof ixm ? (ixm) threadCurrentThread : null;
        if (ixmVar == null || !N.m18265EcrQTnpuWeUzy(ExecutorC2186sNJMlC.this, this)) {
            return null;
        }
        return ixmVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m25201oBRSAaY() {
        synchronized (this.f22830zyhKqkFVO) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j = f22824EcrQTnpuWeU.get(this);
                int i = (int) (j & 2097151);
                int iM17451EcrQTnpuWeUzy = AbstractC0218Fe.m17451EcrQTnpuWeUzy(i - ((int) ((j & 4398044413952L) >> 21)), 0);
                if (iM17451EcrQTnpuWeUzy >= this.f22834hKqkFVOX) {
                    return 0;
                }
                if (i >= this.f22831EcrQTnpuWeUz) {
                    return 0;
                }
                int i2 = ((int) (m25184RSAaY().get(this) & 2097151)) + 1;
                if (i2 <= 0 || this.f22830zyhKqkFVO.m21959EcrQTnpuWeUzy(i2) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ixm ixmVar = new ixm(this, i2);
                this.f22830zyhKqkFVO.m21960ixm(i2, ixmVar);
                if (i2 != ((int) (2097151 & f22824EcrQTnpuWeU.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i3 = iM17451EcrQTnpuWeUzy + 1;
                ixmVar.start();
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m25202Cixm(ixm ixmVar, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f22826ZsNJMlCixm;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int iM25198YbLdHgw = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (iM25198YbLdHgw == i) {
                iM25198YbLdHgw = i2 == 0 ? m25198YbLdHgw(ixmVar) : i2;
            }
            if (iM25198YbLdHgw >= 0) {
                if (f22826ZsNJMlCixm.compareAndSet(this, j, j2 | ((long) iM25198YbLdHgw))) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m25203tfZsNJMlCixm(long j) {
        if (m25193AaYbLdH() || m25199zyhK(j)) {
            return;
        }
        m25193AaYbLdH();
    }
}
