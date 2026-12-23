package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.ClippingMediaPeriod;
import androidx.media3.exoplayer.source.EmptySampleStream;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class MediaPeriodHolder {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f9045EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public MediaPeriodHolder f9046DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f9047RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final TrackSelector f9048fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final RendererCapabilities[] f9049lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f9050RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public TrackGroupArray f9051qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SampleStream[] f9052ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean[] f9053puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaPeriod f9054zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final MediaSourceList f9055YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public TrackSelectorResult f9056zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public MediaPeriodInfo f9057jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f9058qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f9059oBRSAaY;

    public interface Factory {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        MediaPeriodHolder mo9304zyhKqkFVOX(MediaPeriodInfo mediaPeriodInfo, long j);
    }

    public MediaPeriodHolder(RendererCapabilities[] rendererCapabilitiesArr, long j, TrackSelector trackSelector, Allocator allocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.f9049lCixm = rendererCapabilitiesArr;
        this.f9050RSAaYbLdHgwGP = j;
        this.f9048fZsNJMl = trackSelector;
        this.f9055YbLdHgwGPDjtfZsN = mediaSourceList;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f9065zyhKqkFVOX;
        this.f9045EcrQTnpuWeUzy = mediaPeriodId.f10408zyhKqkFVOX;
        this.f9057jtfZsNJMlC = mediaPeriodInfo;
        this.f9051qkFVOXoB = TrackGroupArray.f10646RSAaYb;
        this.f9056zyhKq = trackSelectorResult;
        this.f9052ixm = new SampleStream[rendererCapabilitiesArr.length];
        this.f9053puWeUzyhK = new boolean[rendererCapabilitiesArr.length];
        this.f9054zyhKqkFVOX = m9276jtfZsNJMlC(mediaPeriodId, mediaSourceList, allocator, mediaPeriodInfo.f9060EcrQTnpuWeUzy, mediaPeriodInfo.f9061RSAaYb);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m9275sNJMlCixm(MediaSourceList mediaSourceList, MediaPeriod mediaPeriod) {
        try {
            if (mediaPeriod instanceof ClippingMediaPeriod) {
                mediaSourceList.m9371EcrQTnpuWeUz(((ClippingMediaPeriod) mediaPeriod).f10220hKqkFVOX);
            } else {
                mediaSourceList.m9371EcrQTnpuWeUz(mediaPeriod);
            }
        } catch (RuntimeException e) {
            Log.m8163RSAaYb("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static MediaPeriod m9276jtfZsNJMlC(MediaSource.MediaPeriodId mediaPeriodId, MediaSourceList mediaSourceList, Allocator allocator, long j, long j2) {
        MediaPeriod mediaPeriodM9372puWeUzyhK = mediaSourceList.m9372puWeUzyhK(mediaPeriodId, allocator, j);
        return j2 != -9223372036854775807L ? new ClippingMediaPeriod(mediaPeriodM9372puWeUzyhK, true, 0L, j2) : mediaPeriodM9372puWeUzyhK;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m9277EcrQTnpuWeUzy(TrackSelectorResult trackSelectorResult, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= trackSelectorResult.f11116zyhKqkFVOX) {
                break;
            }
            boolean[] zArr2 = this.f9053puWeUzyhK;
            if (z || !trackSelectorResult.m11547EcrQTnpuWeUzy(this.f9056zyhKq, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m9292puWeUzyhK(this.f9052ixm);
        m9299qkFVOXoBRSAaY();
        this.f9056zyhKq = trackSelectorResult;
        m9282lCixm();
        long jMo10780zyhKq = this.f9054zyhKqkFVOX.mo10780zyhKq(trackSelectorResult.f11115ixm, this.f9053puWeUzyhK, this.f9052ixm, zArr, j);
        m9290ixm(this.f9052ixm);
        this.f9059oBRSAaY = false;
        int i2 = 0;
        while (true) {
            SampleStream[] sampleStreamArr = this.f9052ixm;
            if (i2 >= sampleStreamArr.length) {
                return jMo10780zyhKq;
            }
            if (sampleStreamArr[i2] != null) {
                Assertions.m8065qkFVOXoBRSAaY(trackSelectorResult.m11548ixm(i2));
                if (this.f9049lCixm[i2].mo8861lCixm() != -2) {
                    this.f9059oBRSAaY = true;
                }
            } else {
                Assertions.m8065qkFVOXoBRSAaY(trackSelectorResult.f11115ixm[i2] == null);
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long m9278DjtfZs() {
        if (this.f9047RSAaYb) {
            return this.f9054zyhKqkFVOX.mo10767EcrQTnpuWeUzy();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m9279RSAaYb(MediaPeriodInfo mediaPeriodInfo) {
        if (!MediaPeriodQueue.m9307RSAaYb(this.f9057jtfZsNJMlC.f9068oBRSAaY, mediaPeriodInfo.f9068oBRSAaY)) {
            return false;
        }
        MediaPeriodInfo mediaPeriodInfo2 = this.f9057jtfZsNJMlC;
        return mediaPeriodInfo2.f9060EcrQTnpuWeUzy == mediaPeriodInfo.f9060EcrQTnpuWeUzy && mediaPeriodInfo2.f9065zyhKqkFVOX.equals(mediaPeriodInfo.f9065zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long m9280fZsNJMl() {
        if (!this.f9047RSAaYb) {
            return this.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy;
        }
        long jMo10784oBRSAaY = this.f9059oBRSAaY ? this.f9054zyhKqkFVOX.mo10784oBRSAaY() : Long.MIN_VALUE;
        return jMo10784oBRSAaY == Long.MIN_VALUE ? this.f9057jtfZsNJMlC.f9068oBRSAaY : jMo10784oBRSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public TrackSelectorResult m9281EcrQTnpuWeU() {
        return this.f9056zyhKq;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m9282lCixm() {
        if (!m9289ixm()) {
            return;
        }
        int i = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f9056zyhKq;
            if (i >= trackSelectorResult.f11116zyhKqkFVOX) {
                return;
            }
            boolean zM11548ixm = trackSelectorResult.m11548ixm(i);
            ExoTrackSelection exoTrackSelection = this.f9056zyhKq.f11115ixm[i];
            if (zM11548ixm && exoTrackSelection != null) {
                exoTrackSelection.mo10976oBRSAaY();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long m9283VOXoBRSAa(long j) {
        return j - m9288qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long m9284RSAaY(long j) {
        return j + m9288qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m9285lCixm(long j) {
        Assertions.m8065qkFVOXoBRSAaY(m9289ixm());
        if (this.f9047RSAaYb) {
            this.f9054zyhKqkFVOX.mo10781jtfZsNJMlC(m9283VOXoBRSAa(j));
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m9286DjtfZsNJMl() {
        if (this.f9047RSAaYb) {
            return !this.f9059oBRSAaY || this.f9054zyhKqkFVOX.mo10784oBRSAaY() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public TrackGroupArray m9287RSAaYbLdHgwGP() {
        return this.f9051qkFVOXoB;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long m9288qkFVOXoB() {
        return this.f9050RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m9289ixm() {
        return this.f9046DjtfZs == null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m9290ixm(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f9049lCixm;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].mo8861lCixm() == -2 && this.f9056zyhKq.m11548ixm(i)) {
                sampleStreamArr[i] = new EmptySampleStream();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m9291EcrQTnpuWeUz(long j) {
        this.f9050RSAaYbLdHgwGP = j;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m9292puWeUzyhK(SampleStream[] sampleStreamArr) {
        int i = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f9049lCixm;
            if (i >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i].mo8861lCixm() == -2) {
                sampleStreamArr[i] = null;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m9293zyhKqkFVOX(TrackSelectorResult trackSelectorResult, long j, boolean z) {
        return m9277EcrQTnpuWeUzy(trackSelectorResult, j, z, new boolean[this.f9049lCixm.length]);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MediaPeriodHolder m9294YbLdHgwGPDjtfZsN() {
        return this.f9046DjtfZs;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m9295LdHgwGPDjtfZsNJM() {
        MediaPeriod mediaPeriod = this.f9054zyhKqkFVOX;
        if (mediaPeriod instanceof ClippingMediaPeriod) {
            long j = this.f9057jtfZsNJMlC.f9061RSAaYb;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((ClippingMediaPeriod) mediaPeriod).m10772lCixm(0L, j);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long m9296zyhKq() {
        return this.f9057jtfZsNJMlC.f9060EcrQTnpuWeUzy + this.f9050RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public TrackSelectorResult m9297AaYbLdHgwGPDjtfZ(float f, Timeline timeline) {
        TrackSelectorResult trackSelectorResultMo11528fZsNJMl = this.f9048fZsNJMl.mo11528fZsNJMl(this.f9049lCixm, m9287RSAaYbLdHgwGP(), this.f9057jtfZsNJMlC.f9065zyhKqkFVOX, timeline);
        for (int i = 0; i < trackSelectorResultMo11528fZsNJMl.f11116zyhKqkFVOX; i++) {
            boolean z = true;
            if (trackSelectorResultMo11528fZsNJMl.m11548ixm(i)) {
                if (trackSelectorResultMo11528fZsNJMl.f11115ixm[i] == null && this.f9049lCixm[i].mo8861lCixm() != -2) {
                    z = false;
                }
                Assertions.m8065qkFVOXoBRSAaY(z);
            } else {
                Assertions.m8065qkFVOXoBRSAaY(trackSelectorResultMo11528fZsNJMl.f11115ixm[i] == null);
            }
        }
        for (ExoTrackSelection exoTrackSelection : trackSelectorResultMo11528fZsNJMl.f11115ixm) {
            if (exoTrackSelection != null) {
                exoTrackSelection.mo10967fZsNJMl(f);
            }
        }
        return trackSelectorResultMo11528fZsNJMl;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m9298xm() {
        m9299qkFVOXoBRSAaY();
        m9275sNJMlCixm(this.f9055YbLdHgwGPDjtfZsN, this.f9054zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m9299qkFVOXoBRSAaY() {
        if (!m9289ixm()) {
            return;
        }
        int i = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.f9056zyhKq;
            if (i >= trackSelectorResult.f11116zyhKqkFVOX) {
                return;
            }
            boolean zM11548ixm = trackSelectorResult.m11548ixm(i);
            ExoTrackSelection exoTrackSelection = this.f9056zyhKq.f11115ixm[i];
            if (zM11548ixm && exoTrackSelection != null) {
                exoTrackSelection.mo10971puWeUzyhK();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m9300OXoBRSAaYbL() {
        try {
            if (this.f9047RSAaYb) {
                for (SampleStream sampleStream : this.f9052ixm) {
                    if (sampleStream != null) {
                        sampleStream.mo10785RSAaYb();
                    }
                }
            } else {
                this.f9054zyhKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m9301zyhKqkFVOX(float f, Timeline timeline) {
        this.f9047RSAaYb = true;
        this.f9051qkFVOXoB = this.f9054zyhKqkFVOX.mo10782OXoBRSAaYbL();
        TrackSelectorResult trackSelectorResultM9297AaYbLdHgwGPDjtfZ = m9297AaYbLdHgwGPDjtfZ(f, timeline);
        MediaPeriodInfo mediaPeriodInfo = this.f9057jtfZsNJMlC;
        long jMax = mediaPeriodInfo.f9060EcrQTnpuWeUzy;
        long j = mediaPeriodInfo.f9068oBRSAaY;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jM9293zyhKqkFVOX = m9293zyhKqkFVOX(trackSelectorResultM9297AaYbLdHgwGPDjtfZ, jMax, false);
        long j2 = this.f9050RSAaYbLdHgwGP;
        MediaPeriodInfo mediaPeriodInfo2 = this.f9057jtfZsNJMlC;
        this.f9050RSAaYbLdHgwGP = j2 + (mediaPeriodInfo2.f9060EcrQTnpuWeUzy - jM9293zyhKqkFVOX);
        this.f9057jtfZsNJMlC = mediaPeriodInfo2.m9305EcrQTnpuWeUzy(jM9293zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m9302oBRSAaY(long j, float f, long j2) {
        Assertions.m8065qkFVOXoBRSAaY(m9289ixm());
        this.f9054zyhKqkFVOX.mo10778zyhKqkFVOX(new LoadingInfo.Builder().m9257jtfZsNJMlC(m9283VOXoBRSAa(j)).m9258qkFVOXoBRSAaY(f).m9259oBRSAaY(j2).m9256RSAaYb());
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m9303hKqkFVOX(MediaPeriodHolder mediaPeriodHolder) {
        if (mediaPeriodHolder == this.f9046DjtfZs) {
            return;
        }
        m9299qkFVOXoBRSAaY();
        this.f9046DjtfZs = mediaPeriodHolder;
        m9282lCixm();
    }
}
