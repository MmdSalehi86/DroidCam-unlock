package androidx.media3.exoplayer;

import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import com.dev47apps.obsdroidcam.AbstractC0499cq;
import com.dev47apps.obsdroidcam.aYbLdHgwGPDjtf;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultRendererCapabilitiesList implements RendererCapabilitiesList {

    public static final class Factory implements RendererCapabilitiesList.Factory {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.DefaultRendererCapabilitiesList$Factory$1, reason: invalid class name */
        class AnonymousClass1 implements VideoRendererEventListener {
            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
                AbstractC0499cq.m19954fZsNJMl(this, videoSize);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
            public /* synthetic */ void mo8942DjtfZs(Object obj, long j) {
                AbstractC0499cq.m19952EcrQTnpuWeUzy(this, obj, j);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public /* synthetic */ void mo8943lCixm(int i, long j) {
                AbstractC0499cq.m19958zyhKqkFVOX(this, i, j);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
            public /* synthetic */ void mo8944lCixm(long j, int i) {
                AbstractC0499cq.m19957puWeUzyhK(this, j, i);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
            public /* synthetic */ void mo8945qkFVOXoB(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
                AbstractC0499cq.m19955lCixm(this, format, decoderReuseEvaluation);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public /* synthetic */ void mo8946YbLdHgwGPDjtfZsN(DecoderCounters decoderCounters) {
                AbstractC0499cq.m19960qkFVOXoBRSAaY(this, decoderCounters);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
            public /* synthetic */ void mo8947zyhKq(DecoderCounters decoderCounters) {
                AbstractC0499cq.m19959jtfZsNJMlC(this, decoderCounters);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public /* synthetic */ void mo8948jtfZsNJMlC(String str, long j, long j2) {
                AbstractC0499cq.m19953RSAaYb(this, str, j, j2);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
            public /* synthetic */ void mo8949OXoBRSAaYbL(Exception exc) {
                AbstractC0499cq.m19956ixm(this, exc);
            }

            @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public /* synthetic */ void mo8950oBRSAaY(String str) {
                AbstractC0499cq.m19961oBRSAaY(this, str);
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.DefaultRendererCapabilitiesList$Factory$2, reason: invalid class name */
        class AnonymousClass2 implements AudioRendererEventListener {
            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                aYbLdHgwGPDjtf.m22237DjtfZs(this, z);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public /* synthetic */ void mo8951EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig) {
                aYbLdHgwGPDjtf.m22239fZsNJMl(this, audioTrackConfig);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public /* synthetic */ void mo8952RSAaYb(Exception exc) {
                aYbLdHgwGPDjtf.m22242puWeUzyhK(this, exc);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public /* synthetic */ void mo8953fZsNJMl(DecoderCounters decoderCounters) {
                aYbLdHgwGPDjtf.m22247oBRSAaY(this, decoderCounters);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
            public /* synthetic */ void mo8954EcrQTnpuWeU(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
                aYbLdHgwGPDjtf.m22245jtfZsNJMlC(this, format, decoderReuseEvaluation);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
            public /* synthetic */ void mo8955DjtfZsNJMl(int i, long j, long j2) {
                aYbLdHgwGPDjtf.m22244YbLdHgwGPDjtfZsN(this, i, j, j2);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
            public /* synthetic */ void mo8956RSAaYbLdHgwGP(long j) {
                aYbLdHgwGPDjtf.m22246qkFVOXoBRSAaY(this, j);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
            public /* synthetic */ void mo8957ixm(DecoderCounters decoderCounters) {
                aYbLdHgwGPDjtf.m22238RSAaYb(this, decoderCounters);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public /* synthetic */ void mo8958puWeUzyhK(String str, long j, long j2) {
                aYbLdHgwGPDjtf.m22236EcrQTnpuWeUzy(this, str, j, j2);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public /* synthetic */ void mo8959zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig) {
                aYbLdHgwGPDjtf.m22240lCixm(this, audioTrackConfig);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public /* synthetic */ void mo8960qkFVOXoBRSAaY(String str) {
                aYbLdHgwGPDjtf.m22241ixm(this, str);
            }

            @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
            /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
            public /* synthetic */ void mo8961zyhKqkFVOX(Exception exc) {
                aYbLdHgwGPDjtf.m22243zyhKqkFVOX(this, exc);
            }
        }
    }
}
