package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.dev47apps.obsdroidcam.AbstractC0870l3;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CompositeSequenceableLoaderFactory f10416VOXoBRSAa;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public TrackGroupArray f10418zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public SequenceableLoader f10419ZsNJMlCixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public MediaPeriod.Callback f10422jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final MediaPeriod[] f10423hKqkFVOX;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ArrayList f10417RSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final HashMap f10421LdHgwGPDjtfZsNJM = new HashMap();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final IdentityHashMap f10420EcrQTnpuWeUz = new IdentityHashMap();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public MediaPeriod[] f10415lCixm = new MediaPeriod[0];

    public static final class ForwardingTrackSelection implements ExoTrackSelection {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TrackGroup f10424EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ExoTrackSelection f10425zyhKqkFVOX;

        public ForwardingTrackSelection(ExoTrackSelection exoTrackSelection, TrackGroup trackGroup) {
            this.f10425zyhKqkFVOX = exoTrackSelection;
            this.f10424EcrQTnpuWeUzy = trackGroup;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingTrackSelection)) {
                return false;
            }
            ForwardingTrackSelection forwardingTrackSelection = (ForwardingTrackSelection) obj;
            return this.f10425zyhKqkFVOX.equals(forwardingTrackSelection.f10425zyhKqkFVOX) && this.f10424EcrQTnpuWeUzy.equals(forwardingTrackSelection.f10424EcrQTnpuWeUzy);
        }

        public int hashCode() {
            return ((527 + this.f10424EcrQTnpuWeUzy.hashCode()) * 31) + this.f10425zyhKqkFVOX.hashCode();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        public int length() {
            return this.f10425zyhKqkFVOX.length();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void mo10965DjtfZs() {
            this.f10425zyhKqkFVOX.mo10965DjtfZs();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Format mo10966RSAaYb(int i) {
            return this.f10424EcrQTnpuWeUzy.m7881zyhKqkFVOX(this.f10425zyhKqkFVOX.mo10974jtfZsNJMlC(i));
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void mo10967fZsNJMl(float f) {
            this.f10425zyhKqkFVOX.mo10967fZsNJMl(f);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Format mo10968lCixm() {
            return this.f10424EcrQTnpuWeUzy.m7881zyhKqkFVOX(this.f10425zyhKqkFVOX.mo10975qkFVOXoBRSAaY());
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int mo10969qkFVOXoB(int i) {
            return this.f10425zyhKqkFVOX.mo10969qkFVOXoB(i);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo10970ixm(boolean z) {
            this.f10425zyhKqkFVOX.mo10970ixm(z);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo10971puWeUzyhK() {
            this.f10425zyhKqkFVOX.mo10971puWeUzyhK();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public TrackGroup mo10972zyhKqkFVOX() {
            return this.f10424EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void mo10973YbLdHgwGPDjtfZsN() {
            this.f10425zyhKqkFVOX.mo10973YbLdHgwGPDjtfZsN();
        }

        @Override // androidx.media3.exoplayer.trackselection.TrackSelection
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int mo10974jtfZsNJMlC(int i) {
            return this.f10425zyhKqkFVOX.mo10974jtfZsNJMlC(i);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int mo10975qkFVOXoBRSAaY() {
            return this.f10425zyhKqkFVOX.mo10975qkFVOXoBRSAaY();
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void mo10976oBRSAaY() {
            this.f10425zyhKqkFVOX.mo10976oBRSAaY();
        }
    }

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, long[] jArr, MediaPeriod... mediaPeriodArr) {
        this.f10416VOXoBRSAa = compositeSequenceableLoaderFactory;
        this.f10423hKqkFVOX = mediaPeriodArr;
        this.f10419ZsNJMlCixm = compositeSequenceableLoaderFactory.empty();
        for (int i = 0; i < mediaPeriodArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.f10423hKqkFVOX[i] = new TimeOffsetMediaPeriod(mediaPeriodArr[i], j);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        return this.f10419ZsNJMlCixm.mo10767EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
        MediaPeriod[] mediaPeriodArr = this.f10415lCixm;
        return (mediaPeriodArr.length > 0 ? mediaPeriodArr[0] : this.f10423hKqkFVOX[0]).mo10768DjtfZs(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
        this.f10417RSAaY.remove(mediaPeriod);
        if (!this.f10417RSAaY.isEmpty()) {
            return;
        }
        int i = 0;
        for (MediaPeriod mediaPeriod2 : this.f10423hKqkFVOX) {
            i += mediaPeriod2.mo10782OXoBRSAaYbL().f10650zyhKqkFVOX;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f10423hKqkFVOX;
            if (i2 >= mediaPeriodArr.length) {
                this.f10418zyhKqkFVO = new TrackGroupArray(trackGroupArr);
                ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10422jtfZsNJMlC)).mo9139RSAaYb(this);
                return;
            }
            TrackGroupArray trackGroupArrayMo10782OXoBRSAaYbL = mediaPeriodArr[i2].mo10782OXoBRSAaYbL();
            int i4 = trackGroupArrayMo10782OXoBRSAaYbL.f10650zyhKqkFVOX;
            int i5 = 0;
            while (i5 < i4) {
                TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArrayMo10782OXoBRSAaYbL.m11154EcrQTnpuWeUzy(i5);
                Format[] formatArr = new Format[trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX];
                for (int i6 = 0; i6 < trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX; i6++) {
                    Format formatM7881zyhKqkFVOX = trackGroupM11154EcrQTnpuWeUzy.m7881zyhKqkFVOX(i6);
                    Format.Builder builderM7402zyhKqkFVOX = formatM7881zyhKqkFVOX.m7402zyhKqkFVOX();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append(":");
                    String str = formatM7881zyhKqkFVOX.f7270zyhKqkFVOX;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    formatArr[i6] = builderM7402zyhKqkFVOX.m7440vIEcrQTnpuWeU(sb.toString()).m7454eUzyhK();
                }
                TrackGroup trackGroup = new TrackGroup(i2 + ":" + trackGroupM11154EcrQTnpuWeUzy.f7839EcrQTnpuWeUzy, formatArr);
                this.f10421LdHgwGPDjtfZsNJM.put(trackGroup, trackGroupM11154EcrQTnpuWeUzy);
                trackGroupArr[i3] = trackGroup;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
        ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10422jtfZsNJMlC)).mo9214qkFVOXoBRSAaY(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public long mo10770EcrQTnpuWeU() {
        long j = -9223372036854775807L;
        for (MediaPeriod mediaPeriod : this.f10415lCixm) {
            long jMo10770EcrQTnpuWeU = mediaPeriod.mo10770EcrQTnpuWeU();
            if (jMo10770EcrQTnpuWeU == -9223372036854775807L) {
                if (j != -9223372036854775807L && mediaPeriod.mo10774qkFVOXoB(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (MediaPeriod mediaPeriod2 : this.f10415lCixm) {
                    if (mediaPeriod2 == mediaPeriod) {
                        break;
                    }
                    if (mediaPeriod2.mo10774qkFVOXoB(jMo10770EcrQTnpuWeU) != jMo10770EcrQTnpuWeU) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jMo10770EcrQTnpuWeU;
            } else if (jMo10770EcrQTnpuWeU != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MediaPeriod m10964lCixm(int i) {
        MediaPeriod mediaPeriod = this.f10423hKqkFVOX[i];
        return mediaPeriod instanceof TimeOffsetMediaPeriod ? ((TimeOffsetMediaPeriod) mediaPeriod).m11151puWeUzyhK() : mediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo10774qkFVOXoB(long j) {
        long jMo10774qkFVOXoB = this.f10415lCixm[0].mo10774qkFVOXoB(j);
        int i = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f10415lCixm;
            if (i >= mediaPeriodArr.length) {
                return jMo10774qkFVOXoB;
            }
            if (mediaPeriodArr[i].mo10774qkFVOXoB(jMo10774qkFVOXoB) != jMo10774qkFVOXoB) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo10775ixm(long j, boolean z) {
        for (MediaPeriod mediaPeriod : this.f10415lCixm) {
            mediaPeriod.mo10775ixm(j, z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        return this.f10419ZsNJMlCixm.mo10776ixm();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        if (this.f10417RSAaY.isEmpty()) {
            return this.f10419ZsNJMlCixm.mo10778zyhKqkFVOX(loadingInfo);
        }
        int size = this.f10417RSAaY.size();
        for (int i = 0; i < size; i++) {
            ((MediaPeriod) this.f10417RSAaY.get(i)).mo10778zyhKqkFVOX(loadingInfo);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10779YbLdHgwGPDjtfZsN() {
        for (MediaPeriod mediaPeriod : this.f10423hKqkFVOX) {
            mediaPeriod.mo10779YbLdHgwGPDjtfZsN();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        int i = 0;
        for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
            SampleStream sampleStream = sampleStreamArr[i2];
            Integer num = sampleStream == null ? null : (Integer) this.f10420EcrQTnpuWeUz.get(sampleStream);
            iArr[i2] = num == null ? -1 : num.intValue();
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
            if (exoTrackSelection != null) {
                String str = exoTrackSelection.mo10972zyhKqkFVOX().f7839EcrQTnpuWeUzy;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
        }
        this.f10420EcrQTnpuWeUz.clear();
        int length = exoTrackSelectionArr.length;
        SampleStream[] sampleStreamArr2 = new SampleStream[length];
        SampleStream[] sampleStreamArr3 = new SampleStream[exoTrackSelectionArr.length];
        ExoTrackSelection[] exoTrackSelectionArr2 = new ExoTrackSelection[exoTrackSelectionArr.length];
        ArrayList arrayList = new ArrayList(this.f10423hKqkFVOX.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f10423hKqkFVOX.length) {
            for (int i4 = i; i4 < exoTrackSelectionArr.length; i4++) {
                sampleStreamArr3[i4] = iArr[i4] == i3 ? sampleStreamArr[i4] : null;
                if (iArr2[i4] == i3) {
                    ExoTrackSelection exoTrackSelection2 = (ExoTrackSelection) Assertions.m8066oBRSAaY(exoTrackSelectionArr[i4]);
                    exoTrackSelectionArr2[i4] = new ForwardingTrackSelection(exoTrackSelection2, (TrackGroup) Assertions.m8066oBRSAaY((TrackGroup) this.f10421LdHgwGPDjtfZsNJM.get(exoTrackSelection2.mo10972zyhKqkFVOX())));
                } else {
                    exoTrackSelectionArr2[i4] = null;
                }
            }
            int i5 = i3;
            long jMo10780zyhKq = this.f10423hKqkFVOX[i3].mo10780zyhKq(exoTrackSelectionArr2, zArr, sampleStreamArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jMo10780zyhKq;
            } else if (jMo10780zyhKq != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < exoTrackSelectionArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    SampleStream sampleStream2 = (SampleStream) Assertions.m8066oBRSAaY(sampleStreamArr3[i6]);
                    sampleStreamArr2[i6] = sampleStreamArr3[i6];
                    this.f10420EcrQTnpuWeUz.put(sampleStream2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    Assertions.m8065qkFVOXoBRSAaY(sampleStreamArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(this.f10423hKqkFVOX[i5]);
            }
            i3 = i5 + 1;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(sampleStreamArr2, i7, sampleStreamArr, i7, length);
        this.f10415lCixm = (MediaPeriod[]) arrayList.toArray(new MediaPeriod[i7]);
        this.f10419ZsNJMlCixm = this.f10416VOXoBRSAa.mo10807zyhKqkFVOX(arrayList, AbstractC0870l3.m20673lCixm(arrayList, new InterfaceC1631oBRSAaYbLdHgw() { // from class: androidx.media3.exoplayer.source.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return ((MediaPeriod) obj).mo10782OXoBRSAaYbL().m11156ixm();
            }
        }));
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
        this.f10419ZsNJMlCixm.mo10781jtfZsNJMlC(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public TrackGroupArray mo10782OXoBRSAaYbL() {
        return (TrackGroupArray) Assertions.m8066oBRSAaY(this.f10418zyhKqkFVO);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
        this.f10422jtfZsNJMlC = callback;
        Collections.addAll(this.f10417RSAaY, this.f10423hKqkFVOX);
        for (MediaPeriod mediaPeriod : this.f10423hKqkFVOX) {
            mediaPeriod.mo10783zyhKqkFVOX(this, j);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        return this.f10419ZsNJMlCixm.mo10784oBRSAaY();
    }
}
