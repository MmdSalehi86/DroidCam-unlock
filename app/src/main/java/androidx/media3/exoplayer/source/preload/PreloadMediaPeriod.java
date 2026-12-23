package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class PreloadMediaPeriod implements MediaPeriod {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f10850VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MediaPeriod.Callback f10851RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f10852EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public PreloadTrackSelectionHolder f10853LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediaPeriod f10854hKqkFVOX;

    public static class PreloadTrackSelectionHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean[] f10856EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean[] f10857RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final SampleStream[] f10858ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ExoTrackSelection[] f10859zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final long f10860oBRSAaY;

        public PreloadTrackSelectionHolder(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            this.f10859zyhKqkFVOX = exoTrackSelectionArr;
            this.f10856EcrQTnpuWeUzy = zArr;
            this.f10858ixm = sampleStreamArr;
            this.f10857RSAaYb = zArr2;
            this.f10860oBRSAaY = j;
        }
    }

    public PreloadMediaPeriod(MediaPeriod mediaPeriod) {
        this.f10854hKqkFVOX = mediaPeriod;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m11344lCixm(ExoTrackSelection[] exoTrackSelectionArr, PreloadTrackSelectionHolder preloadTrackSelectionHolder) {
        ExoTrackSelection[] exoTrackSelectionArr2 = ((PreloadTrackSelectionHolder) Assertions.m8066oBRSAaY(preloadTrackSelectionHolder)).f10859zyhKqkFVOX;
        int i = 0;
        boolean z = false;
        while (i < exoTrackSelectionArr.length) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
            ExoTrackSelection exoTrackSelection2 = exoTrackSelectionArr2[i];
            if (exoTrackSelection != null || exoTrackSelection2 != null) {
                preloadTrackSelectionHolder.f10856EcrQTnpuWeUzy[i] = false;
                if (exoTrackSelection == null) {
                    preloadTrackSelectionHolder.f10859zyhKqkFVOX[i] = null;
                } else if (exoTrackSelection2 == null || !m11345puWeUzyhK(exoTrackSelection, exoTrackSelection2)) {
                    preloadTrackSelectionHolder.f10859zyhKqkFVOX[i] = exoTrackSelection;
                } else if (exoTrackSelection.mo10972zyhKqkFVOX().f7841ixm == 2 || exoTrackSelection.mo10972zyhKqkFVOX().f7841ixm == 1 || exoTrackSelection.mo10975qkFVOXoBRSAaY() == exoTrackSelection2.mo10975qkFVOXoBRSAaY()) {
                    preloadTrackSelectionHolder.f10856EcrQTnpuWeUzy[i] = true;
                } else {
                    preloadTrackSelectionHolder.f10859zyhKqkFVOX[i] = exoTrackSelection;
                }
                z = true;
            }
            i++;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m11345puWeUzyhK(ExoTrackSelection exoTrackSelection, ExoTrackSelection exoTrackSelection2) {
        if (!Objects.equals(exoTrackSelection.mo10972zyhKqkFVOX(), exoTrackSelection2.mo10972zyhKqkFVOX()) || exoTrackSelection.length() != exoTrackSelection2.length()) {
            return false;
        }
        for (int i = 0; i < exoTrackSelection.length(); i++) {
            if (exoTrackSelection.mo10974jtfZsNJMlC(i) != exoTrackSelection2.mo10974jtfZsNJMlC(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        return this.f10854hKqkFVOX.mo10767EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        return this.f10854hKqkFVOX.mo10768DjtfZs(j, seekParameters);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m11347fZsNJMl(MediaPeriod.Callback callback, long j) {
        this.f10851RSAaY = callback;
        if (this.f10850VOXoBRSAa) {
            callback.mo9139RSAaYb(this);
        }
        if (this.f10852EcrQTnpuWeUz) {
            return;
        }
        m11350RSAaYbLdHgwGP(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public long mo10770EcrQTnpuWeU() {
        return this.f10854hKqkFVOX.mo10770EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final long m11348lCixm(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        PreloadTrackSelectionHolder preloadTrackSelectionHolder = this.f10853LdHgwGPDjtfZsNJM;
        if (preloadTrackSelectionHolder == null) {
            return this.f10854hKqkFVOX.mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }
        Assertions.m8065qkFVOXoBRSAaY(sampleStreamArr.length == preloadTrackSelectionHolder.f10858ixm.length);
        PreloadTrackSelectionHolder preloadTrackSelectionHolder2 = this.f10853LdHgwGPDjtfZsNJM;
        if (j == preloadTrackSelectionHolder2.f10860oBRSAaY) {
            PreloadTrackSelectionHolder preloadTrackSelectionHolder3 = (PreloadTrackSelectionHolder) Assertions.m8066oBRSAaY(preloadTrackSelectionHolder2);
            long jMo10780zyhKq = preloadTrackSelectionHolder3.f10860oBRSAaY;
            boolean[] zArr3 = preloadTrackSelectionHolder3.f10857RSAaYb;
            if (m11344lCixm(exoTrackSelectionArr, preloadTrackSelectionHolder3)) {
                boolean[] zArr4 = new boolean[zArr3.length];
                jMo10780zyhKq = this.f10854hKqkFVOX.mo10780zyhKq(preloadTrackSelectionHolder3.f10859zyhKqkFVOX, preloadTrackSelectionHolder3.f10856EcrQTnpuWeUzy, preloadTrackSelectionHolder3.f10858ixm, zArr4, preloadTrackSelectionHolder3.f10860oBRSAaY);
                int i = 0;
                while (true) {
                    boolean[] zArr5 = preloadTrackSelectionHolder3.f10856EcrQTnpuWeUzy;
                    if (i >= zArr5.length) {
                        break;
                    }
                    if (zArr5[i]) {
                        zArr4[i] = true;
                    }
                    i++;
                }
                zArr3 = zArr4;
            }
            SampleStream[] sampleStreamArr2 = preloadTrackSelectionHolder3.f10858ixm;
            System.arraycopy(sampleStreamArr2, 0, sampleStreamArr, 0, sampleStreamArr2.length);
            System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
            this.f10853LdHgwGPDjtfZsNJM = null;
            return jMo10780zyhKq;
        }
        int i2 = 0;
        while (true) {
            SampleStream[] sampleStreamArr3 = this.f10853LdHgwGPDjtfZsNJM.f10858ixm;
            if (i2 >= sampleStreamArr3.length) {
                this.f10853LdHgwGPDjtfZsNJM = null;
                return this.f10854hKqkFVOX.mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
            }
            SampleStream sampleStream = sampleStreamArr3[i2];
            if (sampleStream != null) {
                sampleStreamArr[i2] = sampleStream;
                zArr[i2] = false;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long m11349DjtfZsNJMl(ExoTrackSelection[] exoTrackSelectionArr, long j) {
        SampleStream[] sampleStreamArr = new SampleStream[exoTrackSelectionArr.length];
        boolean[] zArr = new boolean[exoTrackSelectionArr.length];
        boolean[] zArr2 = new boolean[exoTrackSelectionArr.length];
        long jM11348lCixm = m11348lCixm(exoTrackSelectionArr, zArr2, sampleStreamArr, zArr, j);
        this.f10853LdHgwGPDjtfZsNJM = new PreloadTrackSelectionHolder(exoTrackSelectionArr, zArr2, sampleStreamArr, zArr, jM11348lCixm);
        return jM11348lCixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m11350RSAaYbLdHgwGP(long j) {
        this.f10852EcrQTnpuWeUz = true;
        this.f10854hKqkFVOX.mo10783zyhKqkFVOX(new MediaPeriod.Callback() { // from class: androidx.media3.exoplayer.source.preload.PreloadMediaPeriod.1
            @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
                PreloadMediaPeriod.this.f10850VOXoBRSAa = true;
                ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(PreloadMediaPeriod.this.f10851RSAaY)).mo9139RSAaYb(PreloadMediaPeriod.this);
            }

            @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
                ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(PreloadMediaPeriod.this.f10851RSAaY)).mo9214qkFVOXoBRSAaY(PreloadMediaPeriod.this);
            }
        }, j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo10774qkFVOXoB(long j) {
        return this.f10854hKqkFVOX.mo10774qkFVOXoB(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo10775ixm(long j, boolean z) {
        this.f10854hKqkFVOX.mo10775ixm(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        return this.f10854hKqkFVOX.mo10776ixm();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        return this.f10854hKqkFVOX.mo10778zyhKqkFVOX(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10779YbLdHgwGPDjtfZsN() {
        this.f10854hKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        return m11348lCixm(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
        this.f10854hKqkFVOX.mo10781jtfZsNJMlC(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        return this.f10854hKqkFVOX.mo10782OXoBRSAaYbL();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        this.f10851RSAaY = callback;
        if (this.f10850VOXoBRSAa) {
            callback.mo9139RSAaYb(this);
        } else {
            if (this.f10852EcrQTnpuWeUz) {
                return;
            }
            m11350RSAaYbLdHgwGP(j);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        return this.f10854hKqkFVOX.mo10784oBRSAaY();
    }
}
