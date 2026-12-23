package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ClippingSampleStream[] f10214VOXoBRSAa = new ClippingSampleStream[0];

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f10215RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ClippingMediaSource.IllegalClippingException f10216zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public MediaPeriod.Callback f10217EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f10218LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f10219jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediaPeriod f10220hKqkFVOX;

    public final class ClippingSampleStream implements SampleStream {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f10222EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SampleStream f10223hKqkFVOX;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.f10223hKqkFVOX = sampleStream;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public boolean isReady() {
            return !ClippingMediaPeriod.this.m10771lCixm() && this.f10223hKqkFVOX.isReady();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo10785RSAaYb() {
            this.f10223hKqkFVOX.mo10785RSAaYb();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int mo10786fZsNJMl(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (ClippingMediaPeriod.this.m10771lCixm()) {
                return -3;
            }
            if (this.f10222EcrQTnpuWeUz) {
                decoderInputBuffer.m8779ixm(4);
                return -4;
            }
            long jMo10784oBRSAaY = ClippingMediaPeriod.this.mo10784oBRSAaY();
            int iMo10786fZsNJMl = this.f10223hKqkFVOX.mo10786fZsNJMl(formatHolder, decoderInputBuffer, i);
            if (iMo10786fZsNJMl == -5) {
                Format format = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
                int i2 = format.f7256zyhKqkFVO;
                if (i2 != 0 || format.f7247lCixm != 0) {
                    ClippingMediaPeriod clippingMediaPeriod = ClippingMediaPeriod.this;
                    if (clippingMediaPeriod.f10218LdHgwGPDjtfZsNJM != 0) {
                        i2 = 0;
                    }
                    formatHolder.f9013EcrQTnpuWeUzy = format.m7402zyhKqkFVOX().m7469ixm(i2).m7473Cixm(clippingMediaPeriod.f10219jtfZsNJMlC == Long.MIN_VALUE ? format.f7247lCixm : 0).m7454eUzyhK();
                }
                return -5;
            }
            long j = ClippingMediaPeriod.this.f10219jtfZsNJMlC;
            if (j == Long.MIN_VALUE || ((iMo10786fZsNJMl != -4 || decoderInputBuffer.f8654jtfZsNJMlC < j) && !(iMo10786fZsNJMl == -3 && jMo10784oBRSAaY == Long.MIN_VALUE && !decoderInputBuffer.f8653LdHgwGPDjtfZsNJM))) {
                return iMo10786fZsNJMl;
            }
            decoderInputBuffer.mo8780YbLdHgwGPDjtfZsN();
            decoderInputBuffer.m8779ixm(4);
            this.f10222EcrQTnpuWeUz = true;
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int mo10787lCixm(long j) {
            if (ClippingMediaPeriod.this.m10771lCixm()) {
                return -3;
            }
            return this.f10223hKqkFVOX.mo10787lCixm(j);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10788zyhKqkFVOX() {
            this.f10222EcrQTnpuWeUz = false;
        }
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z, long j, long j2) {
        this.f10220hKqkFVOX = mediaPeriod;
        this.f10215RSAaY = z ? j : -9223372036854775807L;
        this.f10218LdHgwGPDjtfZsNJM = j;
        this.f10219jtfZsNJMlC = j2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m10766DjtfZsNJMl(long j, ExoTrackSelection[] exoTrackSelectionArr) {
        if (j != 0) {
            for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
                if (exoTrackSelection != null) {
                    Format formatMo10968lCixm = exoTrackSelection.mo10968lCixm();
                    if (!MimeTypes.m7653zyhKqkFVOX(formatMo10968lCixm.f7273zyhKq, formatMo10968lCixm.f7249fZsNJMl)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long mo10767EcrQTnpuWeUzy() {
        long jMo10767EcrQTnpuWeUzy = this.f10220hKqkFVOX.mo10767EcrQTnpuWeUzy();
        if (jMo10767EcrQTnpuWeUzy != Long.MIN_VALUE) {
            long j = this.f10219jtfZsNJMlC;
            if (j == Long.MIN_VALUE || jMo10767EcrQTnpuWeUzy < j) {
                return jMo10767EcrQTnpuWeUzy;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        long j2 = this.f10218LdHgwGPDjtfZsNJM;
        if (j == j2) {
            return j2;
        }
        return this.f10220hKqkFVOX.mo10768DjtfZs(j, m10777puWeUzyhK(j, seekParameters));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
        if (this.f10216zyhKqkFVO != null) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10217EcrQTnpuWeUz)).mo9139RSAaYb(this);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10217EcrQTnpuWeUz)).mo9214qkFVOXoBRSAaY(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long mo10770EcrQTnpuWeU() {
        if (m10771lCixm()) {
            long j = this.f10215RSAaY;
            this.f10215RSAaY = -9223372036854775807L;
            long jMo10770EcrQTnpuWeU = mo10770EcrQTnpuWeU();
            return jMo10770EcrQTnpuWeU != -9223372036854775807L ? jMo10770EcrQTnpuWeU : j;
        }
        long jMo10770EcrQTnpuWeU2 = this.f10220hKqkFVOX.mo10770EcrQTnpuWeU();
        if (jMo10770EcrQTnpuWeU2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        Assertions.m8065qkFVOXoBRSAaY(jMo10770EcrQTnpuWeU2 >= this.f10218LdHgwGPDjtfZsNJM);
        long j2 = this.f10219jtfZsNJMlC;
        Assertions.m8065qkFVOXoBRSAaY(j2 == Long.MIN_VALUE || jMo10770EcrQTnpuWeU2 <= j2);
        return jMo10770EcrQTnpuWeU2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m10771lCixm() {
        return this.f10215RSAaY != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m10772lCixm(long j, long j2) {
        this.f10218LdHgwGPDjtfZsNJM = j;
        this.f10219jtfZsNJMlC = j2;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m10773RSAaYbLdHgwGP(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f10216zyhKqkFVO = illegalClippingException;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long mo10774qkFVOXoB(long j) {
        this.f10215RSAaY = -9223372036854775807L;
        boolean z = false;
        for (ClippingSampleStream clippingSampleStream : this.f10214VOXoBRSAa) {
            if (clippingSampleStream != null) {
                clippingSampleStream.m10788zyhKqkFVOX();
            }
        }
        long jMo10774qkFVOXoB = this.f10220hKqkFVOX.mo10774qkFVOXoB(j);
        if (jMo10774qkFVOXoB == j) {
            z = true;
        } else if (jMo10774qkFVOXoB >= this.f10218LdHgwGPDjtfZsNJM) {
            long j2 = this.f10219jtfZsNJMlC;
            if (j2 == Long.MIN_VALUE || jMo10774qkFVOXoB <= j2) {
                z = true;
            }
        }
        Assertions.m8065qkFVOXoBRSAaY(z);
        return jMo10774qkFVOXoB;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void mo10775ixm(long j, boolean z) {
        this.f10220hKqkFVOX.mo10775ixm(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo10776ixm() {
        return this.f10220hKqkFVOX.mo10776ixm();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final SeekParameters m10777puWeUzyhK(long j, SeekParameters seekParameters) {
        long jM8414zyhKqkFVOX = Util.m8414zyhKqkFVOX(seekParameters.f9177zyhKqkFVOX, 0L, j - this.f10218LdHgwGPDjtfZsNJM);
        long j2 = seekParameters.f9176EcrQTnpuWeUzy;
        long j3 = this.f10219jtfZsNJMlC;
        long jM8414zyhKqkFVOX2 = Util.m8414zyhKqkFVOX(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jM8414zyhKqkFVOX == seekParameters.f9177zyhKqkFVOX && jM8414zyhKqkFVOX2 == seekParameters.f9176EcrQTnpuWeUzy) ? seekParameters : new SeekParameters(jM8414zyhKqkFVOX, jM8414zyhKqkFVOX2);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        return this.f10220hKqkFVOX.mo10778zyhKqkFVOX(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo10779YbLdHgwGPDjtfZsN() throws ClippingMediaSource.IllegalClippingException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f10216zyhKqkFVO;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f10220hKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.f10214VOXoBRSAa = new ClippingSampleStream[sampleStreamArr.length];
        SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
        int i = 0;
        while (true) {
            SampleStream sampleStream = null;
            if (i >= sampleStreamArr.length) {
                break;
            }
            ClippingSampleStream[] clippingSampleStreamArr = this.f10214VOXoBRSAa;
            ClippingSampleStream clippingSampleStream = (ClippingSampleStream) sampleStreamArr[i];
            clippingSampleStreamArr[i] = clippingSampleStream;
            if (clippingSampleStream != null) {
                sampleStream = clippingSampleStream.f10223hKqkFVOX;
            }
            sampleStreamArr2[i] = sampleStream;
            i++;
        }
        long jMo10780zyhKq = this.f10220hKqkFVOX.mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j);
        if (m10771lCixm()) {
            long j3 = this.f10218LdHgwGPDjtfZsNJM;
            if (j == j3 && m10766DjtfZsNJMl(j3, exoTrackSelectionArr)) {
                j2 = jMo10780zyhKq;
            } else {
                j2 = -9223372036854775807L;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        this.f10215RSAaY = j2;
        if (jMo10780zyhKq != j) {
            if (jMo10780zyhKq >= this.f10218LdHgwGPDjtfZsNJM) {
                long j4 = this.f10219jtfZsNJMlC;
                z = j4 == Long.MIN_VALUE || jMo10780zyhKq <= j4;
            }
        }
        Assertions.m8065qkFVOXoBRSAaY(z);
        for (int i2 = 0; i2 < sampleStreamArr.length; i2++) {
            SampleStream sampleStream2 = sampleStreamArr2[i2];
            if (sampleStream2 == null) {
                this.f10214VOXoBRSAa[i2] = null;
            } else {
                ClippingSampleStream[] clippingSampleStreamArr2 = this.f10214VOXoBRSAa;
                ClippingSampleStream clippingSampleStream2 = clippingSampleStreamArr2[i2];
                if (clippingSampleStream2 == null || clippingSampleStream2.f10223hKqkFVOX != sampleStream2) {
                    clippingSampleStreamArr2[i2] = new ClippingSampleStream(sampleStream2);
                }
            }
            sampleStreamArr[i2] = this.f10214VOXoBRSAa[i2];
        }
        return jMo10780zyhKq;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo10781jtfZsNJMlC(long j) {
        this.f10220hKqkFVOX.mo10781jtfZsNJMlC(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        return this.f10220hKqkFVOX.mo10782OXoBRSAaYbL();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        this.f10217EcrQTnpuWeUz = callback;
        this.f10220hKqkFVOX.mo10783zyhKqkFVOX(this, j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long mo10784oBRSAaY() {
        long jMo10784oBRSAaY = this.f10220hKqkFVOX.mo10784oBRSAaY();
        if (jMo10784oBRSAaY != Long.MIN_VALUE) {
            long j = this.f10219jtfZsNJMlC;
            if (j == Long.MIN_VALUE || jMo10784oBRSAaY < j) {
                return jMo10784oBRSAaY;
            }
        }
        return Long.MIN_VALUE;
    }
}
