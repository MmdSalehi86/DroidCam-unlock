package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.Allocator;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ConcatenatingMediaSource2 extends CompositeMediaSource<Integer> {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final IdentityHashMap f10285XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Handler f10286eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f10287OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final TnpuWeUzyhK f10288Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public MediaItem f10289YbLdHgw;

    public static final class Builder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TnpuWeUzyhK.zyhKqkFVOX f10290zyhKqkFVOX = TnpuWeUzyhK.m22160EcrQTnpuWeU();
    }

    public static final class ConcatenatedTimeline extends Timeline {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final long f10291DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final boolean f10292fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean f10293lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final Object f10294qkFVOXoB;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final TnpuWeUzyhK f10295puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final long f10296YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final TnpuWeUzyhK f10297jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final TnpuWeUzyhK f10298qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final MediaItem f10299oBRSAaY;

        public ConcatenatedTimeline(MediaItem mediaItem, TnpuWeUzyhK tnpuWeUzyhK, TnpuWeUzyhK tnpuWeUzyhK2, TnpuWeUzyhK tnpuWeUzyhK3, boolean z, boolean z2, long j, long j2, Object obj) {
            this.f10299oBRSAaY = mediaItem;
            this.f10297jtfZsNJMlC = tnpuWeUzyhK;
            this.f10298qkFVOXoBRSAaY = tnpuWeUzyhK2;
            this.f10295puWeUzyhK = tnpuWeUzyhK3;
            this.f10293lCixm = z;
            this.f10292fZsNJMl = z2;
            this.f10296YbLdHgwGPDjtfZsN = j;
            this.f10291DjtfZs = j2;
            this.f10294qkFVOXoB = obj;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        private int m10853DjtfZsNJMl(int i) {
            return Util.m8405jtfZsNJMlC(this.f10298qkFVOXoBRSAaY, Integer.valueOf(i + 1), false, false);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo7772EcrQTnpuWeUzy(Object obj) {
            if (!(obj instanceof Pair) || !(((Pair) obj).first instanceof Integer)) {
                return -1;
            }
            int iM10836fZsNJMlCix = ConcatenatingMediaSource2.m10836fZsNJMlCix(obj);
            int iMo7772EcrQTnpuWeUzy = ((Timeline) this.f10297jtfZsNJMlC.get(iM10836fZsNJMlCix)).mo7772EcrQTnpuWeUzy(ConcatenatingMediaSource2.m10838EcrQTnpuWeUzyhK(obj));
            if (iMo7772EcrQTnpuWeUzy == -1) {
                return -1;
            }
            return ((Integer) this.f10298qkFVOXoBRSAaY.get(iM10836fZsNJMlCix)).intValue() + iMo7772EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public int mo7774EcrQTnpuWeU() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public int mo7775lCixm() {
            return this.f10295puWeUzyhK.size();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            return window.m7875qkFVOXoBRSAaY(Timeline.Window.f7818zyhKqkFVOX, this.f10299oBRSAaY, this.f10294qkFVOXoB, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f10293lCixm, this.f10292fZsNJMl, null, this.f10291DjtfZs, this.f10296YbLdHgwGPDjtfZsN, 0, mo7775lCixm() - 1, -((Long) this.f10295puWeUzyhK.get(0)).longValue());
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public Object mo7777qkFVOXoB(int i) {
            int iM10853DjtfZsNJMl = m10853DjtfZsNJMl(i);
            return ConcatenatingMediaSource2.m10839qkFVOXoBRSAaY(iM10853DjtfZsNJMl, ((Timeline) this.f10297jtfZsNJMlC.get(iM10853DjtfZsNJMl)).mo7777qkFVOXoB(i - ((Integer) this.f10298qkFVOXoBRSAaY.get(iM10853DjtfZsNJMl)).intValue()));
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final long m10854ixm(Timeline.Period period, int i) {
            if (period.f7795RSAaYb == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return (i == this.f10295puWeUzyhK.size() + (-1) ? this.f10296YbLdHgwGPDjtfZsN : ((Long) this.f10295puWeUzyhK.get(i + 1)).longValue()) - ((Long) this.f10295puWeUzyhK.get(i)).longValue();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public Timeline.Period mo7779puWeUzyhK(Object obj, Timeline.Period period) {
            int iM10836fZsNJMlCix = ConcatenatingMediaSource2.m10836fZsNJMlCix(obj);
            Object objM10838EcrQTnpuWeUzyhK = ConcatenatingMediaSource2.m10838EcrQTnpuWeUzyhK(obj);
            Timeline timeline = (Timeline) this.f10297jtfZsNJMlC.get(iM10836fZsNJMlCix);
            int iIntValue = ((Integer) this.f10298qkFVOXoBRSAaY.get(iM10836fZsNJMlCix)).intValue() + timeline.mo7772EcrQTnpuWeUzy(objM10838EcrQTnpuWeUzyhK);
            timeline.mo7779puWeUzyhK(objM10838EcrQTnpuWeUzyhK, period);
            period.f7796ixm = 0;
            period.f7800oBRSAaY = ((Long) this.f10295puWeUzyhK.get(iIntValue)).longValue();
            period.f7795RSAaYb = m10854ixm(period, iIntValue);
            period.f7794EcrQTnpuWeUzy = obj;
            return period;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            int iM10853DjtfZsNJMl = m10853DjtfZsNJMl(i);
            ((Timeline) this.f10297jtfZsNJMlC.get(iM10853DjtfZsNJMl)).mo7781qkFVOXoBRSAaY(i - ((Integer) this.f10298qkFVOXoBRSAaY.get(iM10853DjtfZsNJMl)).intValue(), period, z);
            period.f7796ixm = 0;
            period.f7800oBRSAaY = ((Long) this.f10295puWeUzyhK.get(i)).longValue();
            period.f7795RSAaYb = m10854ixm(period, i);
            if (z) {
                period.f7794EcrQTnpuWeUzy = ConcatenatingMediaSource2.m10839qkFVOXoBRSAaY(iM10853DjtfZsNJMl, Assertions.m8066oBRSAaY(period.f7794EcrQTnpuWeUzy));
            }
            return period;
        }
    }

    public static final class MediaSourceHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f10300EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final HashMap f10301RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f10302ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MaskingMediaSource f10303zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f10304oBRSAaY;
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public static long m10834lCixm(long j, int i) {
        return j / ((long) i);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static int m10836fZsNJMlCix(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static int m10837hKqkFVO(long j, int i) {
        return (int) (j % ((long) i));
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public static Object m10838EcrQTnpuWeUzyhK(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public static Object m10839qkFVOXoBRSAaY(int i, Object obj) {
        return Pair.create(Integer.valueOf(i), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public boolean m10843fZsNJMl(Message message) {
        if (message.what == 1) {
            m10852npuWeUzy();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static long m10844x9b5a29ab(long j, int i, int i2) {
        return (j * ((long) i)) + ((long) i2);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo10797yhKqkFVOXoB(Integer num, MediaSource mediaSource, Timeline timeline) {
        m10849TnpuWeUzyhK();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public void mo10742AaYbLdH() {
        super.mo10742AaYbLdH();
        Handler handler = this.f10286eUzyhK;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10286eUzyhK = null;
        }
        this.f10287OXoBRSAa = false;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public long mo10799HgwGPDjtf(Integer num, long j, MediaSource.MediaPeriodId mediaPeriodId) {
        Long l;
        return (j == -9223372036854775807L || mediaPeriodId == null || mediaPeriodId.m10936ixm() || (l = (Long) ((MediaSourceHolder) this.f10288Cixm.get(num.intValue())).f10301RSAaYb.get(mediaPeriodId.f10408zyhKqkFVOX)) == null) ? j : j + Util.m8357npuWeUzy(l.longValue());
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m10847puWeUzyh() {
        for (int i = 0; i < this.f10288Cixm.size(); i++) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10288Cixm.get(i);
            if (mediaSourceHolder.f10304oBRSAaY == 0) {
                m10800qkFVOXoB(Integer.valueOf(mediaSourceHolder.f10300EcrQTnpuWeUzy));
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) this.f10288Cixm.get(m10836fZsNJMlCix(mediaPeriodId.f10408zyhKqkFVOX));
        MediaSource.MediaPeriodId mediaPeriodIdM10935EcrQTnpuWeUzy = mediaPeriodId.m10937zyhKqkFVOX(m10838EcrQTnpuWeUzyhK(mediaPeriodId.f10408zyhKqkFVOX)).m10935EcrQTnpuWeUzy(m10844x9b5a29ab(mediaPeriodId.f10406RSAaYb, this.f10288Cixm.size(), mediaSourceHolder.f10300EcrQTnpuWeUzy));
        m10798fZsNJMlCixm(Integer.valueOf(mediaSourceHolder.f10300EcrQTnpuWeUzy));
        mediaSourceHolder.f10304oBRSAaY++;
        long jLongValue = mediaPeriodId.m10936ixm() ? 0L : ((Long) Assertions.m8066oBRSAaY((Long) mediaSourceHolder.f10301RSAaYb.get(mediaPeriodIdM10935EcrQTnpuWeUzy.f10408zyhKqkFVOX))).longValue();
        TimeOffsetMediaPeriod timeOffsetMediaPeriod = new TimeOffsetMediaPeriod(mediaSourceHolder.f10303zyhKqkFVOX.mo10791XoBRSAaYbLdHgw(mediaPeriodIdM10935EcrQTnpuWeUzy, allocator, j - jLongValue), jLongValue);
        this.f10285XoBRSAaYbLdHgw.put(timeOffsetMediaPeriod, mediaSourceHolder);
        m10847puWeUzyh();
        return timeOffsetMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo10803oBRSAaYbLdHgwGPD(Integer num, int i) {
        return 0;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public void mo10744kFVOXoBRSAaY() {
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void m10849TnpuWeUzyhK() {
        if (this.f10287OXoBRSAa) {
            return;
        }
        ((Handler) Assertions.m8066oBRSAaY(this.f10286eUzyhK)).obtainMessage(1).sendToTarget();
        this.f10287OXoBRSAa = true;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public MediaSource.MediaPeriodId mo10801sNJMlC(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() != m10837hKqkFVO(mediaPeriodId.f10406RSAaYb, this.f10288Cixm.size())) {
            return null;
        }
        return mediaPeriodId.m10937zyhKqkFVOX(m10839qkFVOXoBRSAaY(num.intValue(), mediaPeriodId.f10408zyhKqkFVOX)).m10935EcrQTnpuWeUzy(m10834lCixm(mediaPeriodId.f10406RSAaYb, this.f10288Cixm.size()));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public synchronized MediaItem mo10823OXoBRSAa() {
        return this.f10289YbLdHgw;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final ConcatenatedTimeline m10851EcrQTnpuWeUzy() {
        long j;
        long j2;
        Timeline.Window window;
        boolean z;
        ConcatenatingMediaSource2 concatenatingMediaSource2 = this;
        Timeline.Window window2 = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU2 = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU3 = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        int size = concatenatingMediaSource2.f10288Cixm.size();
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        int i = 0;
        Object obj = null;
        int iMo7775lCixm = 0;
        boolean z5 = false;
        boolean z6 = false;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (i < size) {
            MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) concatenatingMediaSource2.f10288Cixm.get(i);
            Timeline timelineM10922lCixm = mediaSourceHolder.f10303zyhKqkFVOX.m10922lCixm();
            Assertions.m8057EcrQTnpuWeUzy(timelineM10922lCixm.m7847zyhKqkFVOX() ^ z2, "Can't concatenate empty child Timeline.");
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(timelineM10922lCixm);
            zyhkqkfvoxM22160EcrQTnpuWeU2.mo22182zyhKqkFVOX(Integer.valueOf(iMo7775lCixm));
            iMo7775lCixm += timelineM10922lCixm.mo7775lCixm();
            int i2 = 0;
            while (i2 < timelineM10922lCixm.mo7774EcrQTnpuWeU()) {
                timelineM10922lCixm.m7844zyhKq(i2, window2);
                if (!z5) {
                    z5 = z2;
                    obj = window2.f7823RSAaYb;
                }
                z3 = (z3 && Util.m8380ixm(obj, window2.f7823RSAaYb)) ? z2 : false;
                Timeline timeline = timelineM10922lCixm;
                long j6 = window2.f7828qkFVOXoB;
                if (j6 == -9223372036854775807L) {
                    j6 = mediaSourceHolder.f10302ixm;
                    if (j6 == -9223372036854775807L) {
                        return null;
                    }
                }
                j3 += j6;
                if (mediaSourceHolder.f10300EcrQTnpuWeUzy == 0 && i2 == 0) {
                    j4 = window2.f7822DjtfZs;
                    j5 = -window2.f7825EcrQTnpuWeU;
                }
                z4 &= window2.f7830puWeUzyhK || window2.f7832YbLdHgwGPDjtfZsN;
                z6 |= window2.f7826lCixm;
                int i3 = window2.f7833zyhKq;
                while (i3 <= window2.f7827RSAaYbLdHgwGP) {
                    zyhkqkfvoxM22160EcrQTnpuWeU3.mo22182zyhKqkFVOX(Long.valueOf(j5));
                    Timeline timeline2 = timeline;
                    timeline2.mo7781qkFVOXoBRSAaY(i3, period, true);
                    TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = zyhkqkfvoxM22160EcrQTnpuWeU3;
                    long j7 = period.f7795RSAaYb;
                    if (j7 == -9223372036854775807L) {
                        Assertions.m8057EcrQTnpuWeUzy(window2.f7833zyhKq == window2.f7827RSAaYbLdHgwGP, "Can't apply placeholder duration to multiple periods with unknown duration in a single window.");
                        j7 = window2.f7825EcrQTnpuWeU + j6;
                    }
                    if (i3 != window2.f7833zyhKq || ((mediaSourceHolder.f10300EcrQTnpuWeUzy == 0 && i2 == 0) || j7 == -9223372036854775807L)) {
                        j = j7;
                        j2 = 0;
                    } else {
                        j2 = -window2.f7825EcrQTnpuWeU;
                        j = j7 + j2;
                    }
                    Object objM8066oBRSAaY = Assertions.m8066oBRSAaY(period.f7794EcrQTnpuWeUzy);
                    int i4 = i3;
                    if (mediaSourceHolder.f10304oBRSAaY == 0 || !mediaSourceHolder.f10301RSAaYb.containsKey(objM8066oBRSAaY)) {
                        window = window2;
                    } else {
                        window = window2;
                        if (!((Long) mediaSourceHolder.f10301RSAaYb.get(objM8066oBRSAaY)).equals(Long.valueOf(j2))) {
                            z = false;
                        }
                        Assertions.m8057EcrQTnpuWeUzy(z, "Can't handle windows with changing offset in first period.");
                        mediaSourceHolder.f10301RSAaYb.put(objM8066oBRSAaY, Long.valueOf(j2));
                        j5 += j;
                        i3 = i4 + 1;
                        zyhkqkfvoxM22160EcrQTnpuWeU3 = zyhkqkfvox;
                        timeline = timeline2;
                        window2 = window;
                    }
                    z = true;
                    Assertions.m8057EcrQTnpuWeUzy(z, "Can't handle windows with changing offset in first period.");
                    mediaSourceHolder.f10301RSAaYb.put(objM8066oBRSAaY, Long.valueOf(j2));
                    j5 += j;
                    i3 = i4 + 1;
                    zyhkqkfvoxM22160EcrQTnpuWeU3 = zyhkqkfvox;
                    timeline = timeline2;
                    window2 = window;
                }
                i2++;
                zyhkqkfvoxM22160EcrQTnpuWeU = zyhkqkfvoxM22160EcrQTnpuWeU;
                zyhkqkfvoxM22160EcrQTnpuWeU2 = zyhkqkfvoxM22160EcrQTnpuWeU2;
                timelineM10922lCixm = timeline;
                z2 = true;
            }
            i++;
            concatenatingMediaSource2 = this;
            z2 = true;
        }
        return new ConcatenatedTimeline(mo10823OXoBRSAa(), zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN(), zyhkqkfvoxM22160EcrQTnpuWeU2.m22183YbLdHgwGPDjtfZsN(), zyhkqkfvoxM22160EcrQTnpuWeU3.m22183YbLdHgwGPDjtfZsN(), z4, z6, j3, j4, z3 ? obj : null);
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m10852npuWeUzy() {
        this.f10287OXoBRSAa = false;
        ConcatenatedTimeline concatenatedTimelineM10851EcrQTnpuWeUzy = m10851EcrQTnpuWeUzy();
        if (concatenatedTimelineM10851EcrQTnpuWeUzy != null) {
            m10739x30d4d93a(concatenatedTimelineM10851EcrQTnpuWeUzy);
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public Timeline mo10754VOXoBRSAaYb() {
        return m10851EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f10285XoBRSAaYbLdHgw.remove(mediaPeriod));
        mediaSourceHolder.f10303zyhKqkFVOX.mo10793tfZsNJMlCixm(((TimeOffsetMediaPeriod) mediaPeriod).m11151puWeUzyhK());
        mediaSourceHolder.f10304oBRSAaY--;
        if (this.f10285XoBRSAaYbLdHgw.isEmpty()) {
            return;
        }
        m10847puWeUzyh();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public void mo10757jtfZsNJMl(TransferListener transferListener) {
        super.mo10757jtfZsNJMl(transferListener);
        this.f10286eUzyhK = new Handler(new Handler.Callback() { // from class: com.dev47apps.obsdroidcam.㴤É㐻Ú㪂zㅠûᄮyぼÅⱅÃᛏÄጷïảÝႎh㧺ôⲧKᔞÏ
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f23370hKqkFVOX.m10843fZsNJMl(message);
            }
        });
        for (int i = 0; i < this.f10288Cixm.size(); i++) {
            m10802Cixm(Integer.valueOf(i), ((MediaSourceHolder) this.f10288Cixm.get(i)).f10303zyhKqkFVOX);
        }
        m10849TnpuWeUzyhK();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public synchronized void mo10758hKqkFVOX(MediaItem mediaItem) {
        this.f10289YbLdHgw = mediaItem;
    }
}
