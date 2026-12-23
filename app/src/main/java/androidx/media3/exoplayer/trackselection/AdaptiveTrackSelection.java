package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.dev47apps.obsdroidcam.InterfaceC0602f3;
import com.dev47apps.obsdroidcam.M8;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AdaptiveTrackSelection extends BaseTrackSelection {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int f10933DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final long f10934fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final TnpuWeUzyhK f10935EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long f10936lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f10937lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public long f10938sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f10939DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final float f10940RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f10941qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f10942ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final BandwidthMeter f10943puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final long f10944YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final float f10945zyhKq;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public MediaChunk f10946xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float f10947OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Clock f10948zyhKqkFVOX;

    public static final class AdaptationCheckpoint {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f10949EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f10950zyhKqkFVOX;

        public AdaptationCheckpoint(long j, long j2) {
            this.f10950zyhKqkFVOX = j;
            this.f10949EcrQTnpuWeUzy = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.f10950zyhKqkFVOX == adaptationCheckpoint.f10950zyhKqkFVOX && this.f10949EcrQTnpuWeUzy == adaptationCheckpoint.f10949EcrQTnpuWeUzy;
        }

        public int hashCode() {
            return (((int) this.f10950zyhKqkFVOX) * 31) + ((int) this.f10949EcrQTnpuWeUzy);
        }
    }

    public static class Factory implements ExoTrackSelection.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f10951EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f10952RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f10953ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Clock f10954puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10955zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final float f10956jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final float f10957qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f10958oBRSAaY;

        public Factory() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public AdaptiveTrackSelection m11410EcrQTnpuWeUzy(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, TnpuWeUzyhK tnpuWeUzyhK) {
            return new AdaptiveTrackSelection(trackGroup, iArr, i, bandwidthMeter, this.f10955zyhKqkFVOX, this.f10951EcrQTnpuWeUzy, this.f10953ixm, this.f10952RSAaYb, this.f10958oBRSAaY, this.f10956jtfZsNJMlC, this.f10957qkFVOXoBRSAaY, tnpuWeUzyhK, this.f10954puWeUzyhK);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0015  */
        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final ExoTrackSelection[] mo10579zyhKqkFVOX(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            BandwidthMeter bandwidthMeter2;
            ExoTrackSelection exoTrackSelectionM11410EcrQTnpuWeUzy;
            TnpuWeUzyhK tnpuWeUzyhKM11409zyhKqkFVOX = AdaptiveTrackSelection.m11409zyhKqkFVOX(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            int i = 0;
            while (i < definitionArr.length) {
                ExoTrackSelection.Definition definition = definitionArr[i];
                if (definition != null) {
                    int[] iArr = definition.f11093EcrQTnpuWeUzy;
                    if (iArr.length == 0) {
                        bandwidthMeter2 = bandwidthMeter;
                    } else {
                        if (iArr.length == 1) {
                            exoTrackSelectionM11410EcrQTnpuWeUzy = new FixedTrackSelection(definition.f11095zyhKqkFVOX, iArr[0], definition.f11094ixm);
                            bandwidthMeter2 = bandwidthMeter;
                        } else {
                            bandwidthMeter2 = bandwidthMeter;
                            exoTrackSelectionM11410EcrQTnpuWeUzy = m11410EcrQTnpuWeUzy(definition.f11095zyhKqkFVOX, iArr, definition.f11094ixm, bandwidthMeter2, (TnpuWeUzyhK) tnpuWeUzyhKM11409zyhKqkFVOX.get(i));
                        }
                        exoTrackSelectionArr[i] = exoTrackSelectionM11410EcrQTnpuWeUzy;
                    }
                } else {
                    bandwidthMeter2 = bandwidthMeter;
                }
                i++;
                bandwidthMeter = bandwidthMeter2;
            }
            return exoTrackSelectionArr;
        }

        public Factory(int i, int i2, int i3, float f) {
            this(i, i2, i3, 1279, 719, f, 0.75f, Clock.f8126zyhKqkFVOX);
        }

        public Factory(int i, int i2, int i3, int i4, int i5, float f, float f2, Clock clock) {
            this.f10955zyhKqkFVOX = i;
            this.f10951EcrQTnpuWeUzy = i2;
            this.f10953ixm = i3;
            this.f10952RSAaYb = i4;
            this.f10958oBRSAaY = i5;
            this.f10956jtfZsNJMlC = f;
            this.f10957qkFVOXoBRSAaY = f2;
            this.f10954puWeUzyhK = clock;
        }
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i, BandwidthMeter bandwidthMeter, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, Clock clock) {
        long j4;
        super(trackGroup, iArr, i);
        if (j3 < j) {
            Log.m8166puWeUzyhK("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j;
        } else {
            j4 = j3;
        }
        this.f10943puWeUzyhK = bandwidthMeter;
        this.f10936lCixm = j * 1000;
        this.f10934fZsNJMl = j2 * 1000;
        this.f10944YbLdHgwGPDjtfZsN = j4 * 1000;
        this.f10933DjtfZs = i2;
        this.f10941qkFVOXoB = i3;
        this.f10945zyhKq = f;
        this.f10940RSAaYbLdHgwGP = f2;
        this.f10935EcrQTnpuWeU = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
        this.f10948zyhKqkFVOX = clock;
        this.f10947OXoBRSAaYbL = 1.0f;
        this.f10942ixm = 0;
        this.f10937lCixm = -9223372036854775807L;
        this.f10938sNJMlCixm = -2147483647L;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m11405EcrQTnpuWeU(List list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = (TnpuWeUzyhK.zyhKqkFVOX) list.get(i);
            if (zyhkqkfvox != null) {
                zyhkqkfvox.mo22182zyhKqkFVOX(new AdaptationCheckpoint(j, jArr[i]));
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static TnpuWeUzyhK m11406DjtfZsNJMl(long[][] jArr) {
        InterfaceC0602f3 interfaceC0602f3Mo18121oBRSAaY = M8.m18118ixm().m18124zyhKqkFVOX().mo18121oBRSAaY();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    interfaceC0602f3Mo18121oBRSAaY.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return TnpuWeUzyhK.m22163DjtfZsNJMl(interfaceC0602f3Mo18121oBRSAaY.values());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static long[][] m11408OXoBRSAaYbL(ExoTrackSelection.Definition[] definitionArr) {
        long[][] jArr = new long[definitionArr.length][];
        for (int i = 0; i < definitionArr.length; i++) {
            ExoTrackSelection.Definition definition = definitionArr[i];
            if (definition == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[definition.f11093EcrQTnpuWeUzy.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = definition.f11093EcrQTnpuWeUzy;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = definition.f11095zyhKqkFVOX.m7881zyhKqkFVOX(iArr[i2]).f7251lCixm;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static TnpuWeUzyhK m11409zyhKqkFVOX(ExoTrackSelection.Definition[] definitionArr) {
        ArrayList arrayList = new ArrayList();
        for (ExoTrackSelection.Definition definition : definitionArr) {
            if (definition == null || definition.f11093EcrQTnpuWeUzy.length <= 1) {
                arrayList.add(null);
            } else {
                TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new AdaptationCheckpoint(0L, 0L));
                arrayList.add(zyhkqkfvoxM22160EcrQTnpuWeU);
            }
        }
        long[][] jArrM11408OXoBRSAaYbL = m11408OXoBRSAaYbL(definitionArr);
        int[] iArr = new int[jArrM11408OXoBRSAaYbL.length];
        long[] jArr = new long[jArrM11408OXoBRSAaYbL.length];
        for (int i = 0; i < jArrM11408OXoBRSAaYbL.length; i++) {
            long[] jArr2 = jArrM11408OXoBRSAaYbL[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m11405EcrQTnpuWeU(arrayList, jArr);
        TnpuWeUzyhK tnpuWeUzyhKM11406DjtfZsNJMl = m11406DjtfZsNJMl(jArrM11408OXoBRSAaYbL);
        for (int i2 = 0; i2 < tnpuWeUzyhKM11406DjtfZsNJMl.size(); i2++) {
            int iIntValue = ((Integer) tnpuWeUzyhKM11406DjtfZsNJMl.get(i2)).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = jArrM11408OXoBRSAaYbL[iIntValue][i3];
            m11405EcrQTnpuWeU(arrayList, jArr);
        }
        for (int i4 = 0; i4 < definitionArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        m11405EcrQTnpuWeU(arrayList, jArr);
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU2 = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = (TnpuWeUzyhK.zyhKqkFVOX) arrayList.get(i5);
            zyhkqkfvoxM22160EcrQTnpuWeU2.mo22182zyhKqkFVOX(zyhkqkfvox == null ? TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ() : zyhkqkfvox.m22183YbLdHgwGPDjtfZsN());
        }
        return zyhkqkfvoxM22160EcrQTnpuWeU2.m22183YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo10578EcrQTnpuWeUzy() {
        return this.f10939DjtfZsNJMl;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo10967fZsNJMl(float f) {
        this.f10947OXoBRSAaYbL = f;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10971puWeUzyhK() {
        this.f10946xm = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo10976oBRSAaY() {
        this.f10937lCixm = -9223372036854775807L;
        this.f10946xm = null;
    }
}
