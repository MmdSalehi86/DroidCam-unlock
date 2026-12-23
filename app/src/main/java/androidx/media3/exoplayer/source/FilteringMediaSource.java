package androidx.media3.exoplayer.source;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
public class FilteringMediaSource extends WrappingMediaSource {

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final AbstractC1801Cixm f10345eUzyhK;

    public static final class FilteringMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public MediaPeriod.Callback f10346VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public TrackGroupArray f10347RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final AbstractC1801Cixm f10348EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaPeriod f10349hKqkFVOX;

        public FilteringMediaPeriod(MediaPeriod mediaPeriod, AbstractC1801Cixm abstractC1801Cixm) {
            this.f10349hKqkFVOX = mediaPeriod;
            this.f10348EcrQTnpuWeUz = abstractC1801Cixm;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public long mo10767EcrQTnpuWeUzy() {
            return this.f10349hKqkFVOX.mo10767EcrQTnpuWeUzy();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public long mo10768DjtfZs(long j, SeekParameters seekParameters) {
            return this.f10349hKqkFVOX.mo10768DjtfZs(j, seekParameters);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
            TrackGroupArray trackGroupArrayMo10782OXoBRSAaYbL = mediaPeriod.mo10782OXoBRSAaYbL();
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i = 0; i < trackGroupArrayMo10782OXoBRSAaYbL.f10650zyhKqkFVOX; i++) {
                TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArrayMo10782OXoBRSAaYbL.m11154EcrQTnpuWeUzy(i);
                if (this.f10348EcrQTnpuWeUz.contains(Integer.valueOf(trackGroupM11154EcrQTnpuWeUzy.f7841ixm))) {
                    zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(trackGroupM11154EcrQTnpuWeUzy);
                }
            }
            this.f10347RSAaY = new TrackGroupArray((TrackGroup[]) zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN().toArray(new TrackGroup[0]));
            ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10346VOXoBRSAa)).mo9139RSAaYb(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public long mo10770EcrQTnpuWeU() {
            return this.f10349hKqkFVOX.mo10770EcrQTnpuWeU();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo10774qkFVOXoB(long j) {
            return this.f10349hKqkFVOX.mo10774qkFVOXoB(j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
        public void mo10775ixm(long j, boolean z) {
            this.f10349hKqkFVOX.mo10775ixm(j, z);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo10776ixm() {
            return this.f10349hKqkFVOX.mo10776ixm();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
            ((MediaPeriod.Callback) Assertions.m8066oBRSAaY(this.f10346VOXoBRSAa)).mo9214qkFVOXoBRSAaY(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
            return this.f10349hKqkFVOX.mo10778zyhKqkFVOX(loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo10779YbLdHgwGPDjtfZsN() {
            this.f10349hKqkFVOX.mo10779YbLdHgwGPDjtfZsN();
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public long mo10780zyhKq(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            return this.f10349hKqkFVOX.mo10780zyhKq(exoTrackSelectionArr, zArr, sampleStreamArr, zArr2, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo10781jtfZsNJMlC(long j) {
            this.f10349hKqkFVOX.mo10781jtfZsNJMlC(j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public TrackGroupArray mo10782OXoBRSAaYbL() {
            return (TrackGroupArray) Assertions.m8066oBRSAaY(this.f10347RSAaY);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo10783zyhKqkFVOX(MediaPeriod.Callback callback, long j) {
            this.f10346VOXoBRSAa = callback;
            this.f10349hKqkFVOX.mo10783zyhKqkFVOX(this, j);
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public long mo10784oBRSAaY() {
            return this.f10349hKqkFVOX.mo10784oBRSAaY();
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public MediaPeriod mo10791XoBRSAaYbLdHgw(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new FilteringMediaPeriod(super.mo10791XoBRSAaYbLdHgw(mediaPeriodId, allocator, j), this.f10345eUzyhK);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo10793tfZsNJMlCixm(MediaPeriod mediaPeriod) {
        super.mo10793tfZsNJMlCixm(((FilteringMediaPeriod) mediaPeriod).f10349hKqkFVOX);
    }
}
