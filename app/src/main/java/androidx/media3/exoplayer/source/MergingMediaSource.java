package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;
import com.dev47apps.obsdroidcam.L8;
import com.dev47apps.obsdroidcam.M8;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MergingMediaSource extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final MediaItem f10426Cixm = new MediaItem.Builder().m7510oBRSAaY("MergingMediaSource").m7506zyhKqkFVOX();

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Map f10427xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final CompositeSequenceableLoaderFactory f10428OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public long[][] f10429zyhKq;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean f10430XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final MediaSource[] f10431eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Timeline[] f10432OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public IllegalMergeException f10433YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f10434sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean f10435Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final ArrayList f10436YbLdHgw;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final L8 f10437VOXoBRSAaYb;

    public static final class ClippedTimeline extends ForwardingTimeline {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final long[] f10438jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final long[] f10439qkFVOXoBRSAaY;

        public ClippedTimeline(Timeline timeline, Map map) {
            super(timeline);
            int iMo7774EcrQTnpuWeU = timeline.mo7774EcrQTnpuWeU();
            this.f10439qkFVOXoBRSAaY = new long[timeline.mo7774EcrQTnpuWeU()];
            Timeline.Window window = new Timeline.Window();
            for (int i = 0; i < iMo7774EcrQTnpuWeU; i++) {
                this.f10439qkFVOXoBRSAaY[i] = timeline.m7844zyhKq(i, window).f7828qkFVOXoB;
            }
            int iMo7775lCixm = timeline.mo7775lCixm();
            this.f10438jtfZsNJMlC = new long[iMo7775lCixm];
            Timeline.Period period = new Timeline.Period();
            for (int i2 = 0; i2 < iMo7775lCixm; i2++) {
                timeline.mo7781qkFVOXoBRSAaY(i2, period, true);
                long jLongValue = ((Long) Assertions.m8066oBRSAaY((Long) map.get(period.f7794EcrQTnpuWeUzy))).longValue();
                long[] jArr = this.f10438jtfZsNJMlC;
                jLongValue = jLongValue == Long.MIN_VALUE ? period.f7795RSAaYb : jLongValue;
                jArr[i2] = jLongValue;
                long j = period.f7795RSAaYb;
                if (j != -9223372036854775807L) {
                    long[] jArr2 = this.f10439qkFVOXoBRSAaY;
                    int i3 = period.f7796ixm;
                    jArr2[i3] = jArr2[i3] - (j - jLongValue);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            long jMin;
            super.mo7776RSAaYbLdHgwGP(i, window, j);
            long j2 = this.f10439qkFVOXoBRSAaY[i];
            window.f7828qkFVOXoB = j2;
            if (j2 != -9223372036854775807L) {
                long j3 = window.f7822DjtfZs;
                if (j3 == -9223372036854775807L) {
                    jMin = window.f7822DjtfZs;
                } else {
                    jMin = Math.min(j3, j2);
                }
            } else {
                jMin = window.f7822DjtfZs;
            }
            window.f7822DjtfZs = jMin;
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            super.mo7781qkFVOXoBRSAaY(i, period, z);
            period.f7795RSAaYb = this.f10438jtfZsNJMlC[i];
            return period;
        }
    }

    public static final class IllegalMergeException extends IOException {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f10440hKqkFVOX;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalMergeException(int i) {
            this.f10440hKqkFVOX = i;
        }
    }

    public MergingMediaSource(MediaSource... mediaSourceArr) {
        this(false, mediaSourceArr);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo10801sNJMlC(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() == 0) {
            return mediaPeriodId;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public void mo10789OXoBRS() throws IllegalMergeException {
        IllegalMergeException illegalMergeException = this.f10433YbLdHgwGPDjtfZsN;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.mo10789OXoBRS();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        super.mo10742AaYbLdH();
        Arrays.fill(this.f10432OXoBRSAa, (Object) null);
        this.f10434sNJMlCixm = -1;
        this.f10433YbLdHgwGPDjtfZsN = null;
        this.f10436YbLdHgw.clear();
        Collections.addAll(this.f10436YbLdHgw, this.f10431eUzyhK);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        int length = this.f10431eUzyhK.length;
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[length];
        int iMo7772EcrQTnpuWeUzy = this.f10432OXoBRSAa[0].mo7772EcrQTnpuWeUzy(mediaPeriodId.f10408zyhKqkFVOX);
        for (int i = 0; i < length; i++) {
            mediaPeriodArr[i] = this.f10431eUzyhK[i].mo10791XoBRSAaYbLdHgw(mediaPeriodId.m10937zyhKqkFVOX(this.f10432OXoBRSAa[i].mo7777qkFVOXoB(iMo7772EcrQTnpuWeUzy)), allocator, j - this.f10429zyhKq[iMo7772EcrQTnpuWeUzy][i]);
        }
        MergingMediaPeriod mergingMediaPeriod = new MergingMediaPeriod(this.f10428OXoBRS, this.f10429zyhKq[iMo7772EcrQTnpuWeUzy], mediaPeriodArr);
        if (!this.f10430XoBRSAaYbLdHgw) {
            return mergingMediaPeriod;
        }
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mergingMediaPeriod, true, 0L, ((Long) Assertions.m8066oBRSAaY((Long) this.f10427xb13f1487.get(mediaPeriodId.f10408zyhKqkFVOX))).longValue());
        this.f10437VOXoBRSAaYb.put(mediaPeriodId.f10408zyhKqkFVOX, clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public MediaItem mo10823OXoBRSAa() {
        MediaSource[] mediaSourceArr = this.f10431eUzyhK;
        return mediaSourceArr.length > 0 ? mediaSourceArr[0].mo10823OXoBRSAa() : f10426Cixm;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m10978Cixm() {
        Timeline[] timelineArr;
        Timeline.Period period = new Timeline.Period();
        for (int i = 0; i < this.f10434sNJMlCixm; i++) {
            int i2 = 0;
            long j = Long.MIN_VALUE;
            while (true) {
                timelineArr = this.f10432OXoBRSAa;
                if (i2 >= timelineArr.length) {
                    break;
                }
                long jM7850DjtfZs = timelineArr[i2].m7845jtfZsNJMlC(i, period).m7850DjtfZs();
                if (jM7850DjtfZs != -9223372036854775807L) {
                    long j2 = jM7850DjtfZs + this.f10429zyhKq[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object objMo7777qkFVOXoB = timelineArr[0].mo7777qkFVOXoB(i);
            this.f10427xb13f1487.put(objMo7777qkFVOXoB, Long.valueOf(j));
            Iterator it = this.f10437VOXoBRSAaYb.get(objMo7777qkFVOXoB).iterator();
            while (it.hasNext()) {
                ((ClippingMediaPeriod) it.next()).m10772lCixm(0L, j);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo10797yhKqkFVOXoB(Integer num, MediaSource mediaSource, Timeline timeline) {
        if (this.f10433YbLdHgwGPDjtfZsN != null) {
            return;
        }
        if (this.f10434sNJMlCixm == -1) {
            this.f10434sNJMlCixm = timeline.mo7775lCixm();
        } else if (timeline.mo7775lCixm() != this.f10434sNJMlCixm) {
            this.f10433YbLdHgwGPDjtfZsN = new IllegalMergeException(0);
            return;
        }
        if (this.f10429zyhKq.length == 0) {
            this.f10429zyhKq = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f10434sNJMlCixm, this.f10432OXoBRSAa.length);
        }
        this.f10436YbLdHgw.remove(mediaSource);
        this.f10432OXoBRSAa[num.intValue()] = timeline;
        if (this.f10436YbLdHgw.isEmpty()) {
            if (this.f10435Cixm) {
                m10980bLdHgwGPDjtfZs();
            }
            Timeline clippedTimeline = this.f10432OXoBRSAa[0];
            if (this.f10430XoBRSAaYbLdHgw) {
                m10978Cixm();
                clippedTimeline = new ClippedTimeline(clippedTimeline, this.f10427xb13f1487);
            }
            m10739x30d4d93a(clippedTimeline);
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m10980bLdHgwGPDjtfZs() {
        Timeline.Period period = new Timeline.Period();
        for (int i = 0; i < this.f10434sNJMlCixm; i++) {
            long j = -this.f10432OXoBRSAa[0].m7845jtfZsNJMlC(i, period).m7853EcrQTnpuWeU();
            int i2 = 1;
            while (true) {
                Timeline[] timelineArr = this.f10432OXoBRSAa;
                if (i2 < timelineArr.length) {
                    this.f10429zyhKq[i][i2] = j - (-timelineArr[i2].m7845jtfZsNJMlC(i, period).m7853EcrQTnpuWeU());
                    i2++;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        if (this.f10430XoBRSAaYbLdHgw) {
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) mediaPeriod;
            for (Map.Entry entry : this.f10437VOXoBRSAaYb.mo18011zyhKqkFVOX()) {
                if (((ClippingMediaPeriod) entry.getValue()).equals(clippingMediaPeriod)) {
                    this.f10437VOXoBRSAaYb.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            mediaPeriod = clippingMediaPeriod.f10220hKqkFVOX;
        }
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i = 0;
        while (true) {
            MediaSource[] mediaSourceArr = this.f10431eUzyhK;
            if (i >= mediaSourceArr.length) {
                return;
            }
            mediaSourceArr[i].mo10793tfZsNJMlCixm(mergingMediaPeriod.m10964lCixm(i));
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        super.mo10757jtfZsNJMl(transferListener);
        for (int i = 0; i < this.f10431eUzyhK.length; i++) {
            m10802Cixm(Integer.valueOf(i), this.f10431eUzyhK[i]);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10431eUzyhK[0].mo10758hKqkFVOX(mediaItem);
    }

    public MergingMediaSource(boolean z, MediaSource... mediaSourceArr) {
        this(z, false, mediaSourceArr);
    }

    public MergingMediaSource(boolean z, boolean z2, MediaSource... mediaSourceArr) {
        this(z, z2, new DefaultCompositeSequenceableLoaderFactory(), mediaSourceArr);
    }

    public MergingMediaSource(boolean z, boolean z2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource... mediaSourceArr) {
        this.f10435Cixm = z;
        this.f10430XoBRSAaYbLdHgw = z2;
        this.f10431eUzyhK = mediaSourceArr;
        this.f10428OXoBRS = compositeSequenceableLoaderFactory;
        this.f10436YbLdHgw = new ArrayList(Arrays.asList(mediaSourceArr));
        this.f10434sNJMlCixm = -1;
        this.f10432OXoBRSAa = new Timeline[mediaSourceArr.length];
        this.f10429zyhKq = new long[0][];
        this.f10427xb13f1487 = new HashMap();
        this.f10437VOXoBRSAaYb = M8.m18119zyhKqkFVOX().m18124zyhKqkFVOX().mo18121oBRSAaY();
    }
}
