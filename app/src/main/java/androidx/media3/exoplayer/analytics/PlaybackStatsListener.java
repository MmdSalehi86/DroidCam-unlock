package androidx.media3.exoplayer.analytics;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1579YbLdHgwGPDjtfZ;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f9325EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Exception f9326DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Callback f9327RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f9328fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Format f9329EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f9330lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Format f9331RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f9332qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f9333ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String f9334puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final PlaybackSessionManager f9335zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f9336YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f9337zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Timeline.Period f9338jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public PlaybackStats f9339qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public VideoSize f9340zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f9341oBRSAaY;

    public interface Callback {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m9743zyhKqkFVOX(AnalyticsListener.EventTime eventTime, PlaybackStats playbackStats);
    }

    public static final class PlaybackStatsTracker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long[] f9342EcrQTnpuWeUzy = new long[16];

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f9343DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public int f9344lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final List f9345RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long f9346fZsNJMl;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public long f9347xb13f1487;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f9348EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public boolean f9349OXoBRS;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean f9350lCixm;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public long f9351zyhKq;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public int f9352EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public long f9353VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public long f9354RSAaY;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public boolean f9355XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public long f9356zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public long f9357lCixm;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public boolean f9358eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public int f9359ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public long f9360sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f9361DjtfZsNJMl;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public boolean f9362OXoBRSAa;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public long f9363YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f9364RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f9365qkFVOXoB;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public Format f9366sNJMlCixm;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public long f9367Cixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public long f9368ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f9369ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public long f9370EcrQTnpuWeUz;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public boolean f9371YbLdHgw;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final List f9372puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f9373zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f9374YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public long f9375LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f9376zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public long f9377AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final List f9378jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public long f9379xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final List f9380qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public long f9381OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f9382zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List f9383oBRSAaY;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public Format f9384VOXoBRSAaYb;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public float f9385Cixm;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public long f9386jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public long f9387hKqkFVOX;

        public PlaybackStatsTracker(boolean z, AnalyticsListener.EventTime eventTime) {
            this.f9373zyhKqkFVOX = z;
            this.f9369ixm = z ? new ArrayList() : Collections.EMPTY_LIST;
            this.f9345RSAaYb = z ? new ArrayList() : Collections.EMPTY_LIST;
            this.f9383oBRSAaY = z ? new ArrayList() : Collections.EMPTY_LIST;
            this.f9378jtfZsNJMlC = z ? new ArrayList() : Collections.EMPTY_LIST;
            this.f9380qkFVOXoBRSAaY = z ? new ArrayList() : Collections.EMPTY_LIST;
            this.f9372puWeUzyhK = z ? new ArrayList() : Collections.EMPTY_LIST;
            boolean z2 = false;
            this.f9352EcrQTnpuWeU = 0;
            this.f9367Cixm = eventTime.f9208zyhKqkFVOX;
            this.f9346fZsNJMl = -9223372036854775807L;
            this.f9381OXoBRSAaYbL = -9223372036854775807L;
            MediaSource.MediaPeriodId mediaPeriodId = eventTime.f9203RSAaYb;
            if (mediaPeriodId != null && mediaPeriodId.m10936ixm()) {
                z2 = true;
            }
            this.f9350lCixm = z2;
            this.f9357lCixm = -1L;
            this.f9368ixm = -1L;
            this.f9361DjtfZsNJMl = -1;
            this.f9385Cixm = 1.0f;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static boolean m9744RSAaYb(int i) {
            return i == 4 || i == 7;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static boolean m9745ixm(int i, int i2) {
            return ((i != 1 && i != 2 && i != 14) || i2 == 1 || i2 == 2 || i2 == 14 || i2 == 3 || i2 == 4 || i2 == 9 || i2 == 11) ? false : true;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static boolean m9746jtfZsNJMlC(int i) {
            return i == 6 || i == 7 || i == 10;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static boolean m9747oBRSAaY(int i) {
            return i == 3 || i == 4 || i == 9;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long[] m9748EcrQTnpuWeUzy(long j) {
            List list = this.f9345RSAaYb;
            long[] jArr = (long[]) list.get(list.size() - 1);
            return new long[]{j, jArr[1] + ((long) ((j - jArr[0]) * this.f9385Cixm))};
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m9749DjtfZs(AnalyticsListener.EventTime eventTime, Format format) {
            int i;
            int i2;
            if (Util.m8380ixm(this.f9384VOXoBRSAaYb, format)) {
                return;
            }
            m9755puWeUzyhK(eventTime.f9208zyhKqkFVOX);
            if (format != null) {
                if (this.f9361DjtfZsNJMl == -1 && (i2 = format.f7257lCixm) != -1) {
                    this.f9361DjtfZsNJMl = i2;
                }
                if (this.f9368ixm == -1 && (i = format.f7251lCixm) != -1) {
                    this.f9368ixm = i;
                }
            }
            this.f9384VOXoBRSAaYb = format;
            if (this.f9373zyhKqkFVOX) {
                this.f9383oBRSAaY.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m9750fZsNJMl(long j) {
            if (m9746jtfZsNJMlC(this.f9352EcrQTnpuWeU)) {
                long j2 = j - this.f9347xb13f1487;
                long j3 = this.f9381OXoBRSAaYbL;
                if (j3 == -9223372036854775807L || j2 > j3) {
                    this.f9381OXoBRSAaYbL = j2;
                }
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m9751EcrQTnpuWeU() {
            this.f9362OXoBRSAa = true;
            this.f9355XoBRSAaYbLdHgw = false;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m9752lCixm(AnalyticsListener.EventTime eventTime, Format format) {
            int i;
            if (Util.m8380ixm(this.f9366sNJMlCixm, format)) {
                return;
            }
            m9759qkFVOXoBRSAaY(eventTime.f9208zyhKqkFVOX);
            if (format != null && this.f9357lCixm == -1 && (i = format.f7251lCixm) != -1) {
                this.f9357lCixm = i;
            }
            this.f9366sNJMlCixm = format;
            if (this.f9373zyhKqkFVOX) {
                this.f9378jtfZsNJMlC.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m9753RSAaYbLdHgwGP() {
            this.f9358eUzyhK = true;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m9754qkFVOXoB(Player player, AnalyticsListener.EventTime eventTime, boolean z, long j, boolean z2, int i, boolean z3, boolean z4, PlaybackException playbackException, Exception exc, long j2, long j3, Format format, Format format2, VideoSize videoSize) {
            if (j != -9223372036854775807L) {
                m9757YbLdHgwGPDjtfZsN(eventTime.f9208zyhKqkFVOX, j);
                this.f9355XoBRSAaYbLdHgw = true;
            }
            if (player.mo7482VOXoBRSAa() != 2) {
                this.f9355XoBRSAaYbLdHgw = false;
            }
            int iMo7482VOXoBRSAa = player.mo7482VOXoBRSAa();
            if (iMo7482VOXoBRSAa == 1 || iMo7482VOXoBRSAa == 4 || z2) {
                this.f9362OXoBRSAa = false;
            }
            if (playbackException != null) {
                this.f9371YbLdHgw = true;
                this.f9344lCixm++;
                if (this.f9373zyhKqkFVOX) {
                    this.f9380qkFVOXoBRSAaY.add(new PlaybackStats.EventTimeAndException(eventTime, playbackException));
                }
            } else if (player.mo7484lCixm() == null) {
                this.f9371YbLdHgw = false;
            }
            if (this.f9358eUzyhK && !this.f9362OXoBRSAa) {
                Tracks tracksMo7492LdHgwGPDjtfZsNJM = player.mo7492LdHgwGPDjtfZsNJM();
                if (!tracksMo7492LdHgwGPDjtfZsNJM.m7923EcrQTnpuWeUzy(2)) {
                    m9749DjtfZs(eventTime, null);
                }
                if (!tracksMo7492LdHgwGPDjtfZsNJM.m7923EcrQTnpuWeUzy(1)) {
                    m9752lCixm(eventTime, null);
                }
            }
            if (format != null) {
                m9749DjtfZs(eventTime, format);
            }
            if (format2 != null) {
                m9752lCixm(eventTime, format2);
            }
            Format format3 = this.f9384VOXoBRSAaYb;
            if (format3 != null && format3.f7257lCixm == -1 && videoSize != null) {
                m9749DjtfZs(eventTime, format3.m7402zyhKqkFVOX().m7475oBRSAaYbLdHgwGPD(videoSize.f7968zyhKqkFVOX).m7474tfZsNJMlCixm(videoSize.f7965EcrQTnpuWeUzy).m7454eUzyhK());
            }
            if (z4) {
                this.f9349OXoBRS = true;
            }
            if (z3) {
                this.f9356zyhKqkFVO++;
            }
            this.f9386jtfZsNJMlC += (long) i;
            this.f9354RSAaY += j2;
            this.f9375LdHgwGPDjtfZsNJM += j3;
            if (exc != null) {
                this.f9359ZsNJMlCixm++;
                if (this.f9373zyhKqkFVOX) {
                    this.f9372puWeUzyhK.add(new PlaybackStats.EventTimeAndException(eventTime, exc));
                }
            }
            int iM9761zyhKqkFVOX = m9761zyhKqkFVOX(player);
            float f = player.mo7479RSAaYb().f7627zyhKqkFVOX;
            if (this.f9352EcrQTnpuWeU != iM9761zyhKqkFVOX || this.f9385Cixm != f) {
                m9757YbLdHgwGPDjtfZsN(eventTime.f9208zyhKqkFVOX, z ? eventTime.f9211oBRSAaY : -9223372036854775807L);
                m9755puWeUzyhK(eventTime.f9208zyhKqkFVOX);
                m9759qkFVOXoBRSAaY(eventTime.f9208zyhKqkFVOX);
            }
            this.f9385Cixm = f;
            if (this.f9352EcrQTnpuWeU != iM9761zyhKqkFVOX) {
                m9760OXoBRSAaYbL(iM9761zyhKqkFVOX, eventTime);
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m9755puWeUzyhK(long j) {
            Format format;
            if (this.f9352EcrQTnpuWeU == 3 && (format = this.f9384VOXoBRSAaYb) != null) {
                long j2 = (long) ((j - this.f9351zyhKq) * this.f9385Cixm);
                int i = format.f7257lCixm;
                if (i != -1) {
                    this.f9379xm += j2;
                    this.f9360sNJMlCixm += ((long) i) * j2;
                }
                int i2 = format.f7251lCixm;
                if (i2 != -1) {
                    this.f9377AaYbLdHgwGPDjtfZ += j2;
                    this.f9387hKqkFVOX += j2 * ((long) i2);
                }
            }
            this.f9351zyhKq = j;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PlaybackStats m9756zyhKqkFVOX(boolean z) {
            long[] jArr;
            List list;
            long[] jArr2 = this.f9342EcrQTnpuWeUzy;
            List list2 = this.f9345RSAaYb;
            if (z) {
                jArr = jArr2;
                list = list2;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long[] jArrCopyOf = Arrays.copyOf(this.f9342EcrQTnpuWeUzy, 16);
                long jMax = Math.max(0L, jElapsedRealtime - this.f9367Cixm);
                int i = this.f9352EcrQTnpuWeU;
                jArrCopyOf[i] = jArrCopyOf[i] + jMax;
                m9750fZsNJMl(jElapsedRealtime);
                m9755puWeUzyhK(jElapsedRealtime);
                m9759qkFVOXoBRSAaY(jElapsedRealtime);
                ArrayList arrayList = new ArrayList(this.f9345RSAaYb);
                if (this.f9373zyhKqkFVOX && this.f9352EcrQTnpuWeU == 3) {
                    arrayList.add(m9748EcrQTnpuWeUzy(jElapsedRealtime));
                }
                jArr = jArrCopyOf;
                list = arrayList;
            }
            int i2 = (this.f9365qkFVOXoB || !this.f9374YbLdHgwGPDjtfZsN) ? 1 : 0;
            long j = i2 != 0 ? -9223372036854775807L : jArr[2];
            int i3 = jArr[1] > 0 ? 1 : 0;
            List arrayList2 = z ? this.f9383oBRSAaY : new ArrayList(this.f9383oBRSAaY);
            List arrayList3 = z ? this.f9378jtfZsNJMlC : new ArrayList(this.f9378jtfZsNJMlC);
            List arrayList4 = z ? this.f9369ixm : new ArrayList(this.f9369ixm);
            long j2 = this.f9346fZsNJMl;
            boolean z2 = this.f9358eUzyhK;
            int i4 = !this.f9374YbLdHgwGPDjtfZsN ? 1 : 0;
            boolean z3 = this.f9343DjtfZs;
            int i5 = i2 ^ 1;
            int i6 = this.f9376zyhKq;
            int i7 = this.f9364RSAaYbLdHgwGP;
            int i8 = this.f9348EcrQTnpuWeU;
            int i9 = this.f9382zyhKqkFVOX;
            long j3 = this.f9381OXoBRSAaYbL;
            boolean z4 = this.f9350lCixm;
            long j4 = this.f9379xm;
            long j5 = this.f9360sNJMlCixm;
            long j6 = this.f9377AaYbLdHgwGPDjtfZ;
            long j7 = this.f9387hKqkFVOX;
            long j8 = this.f9370EcrQTnpuWeUz;
            long j9 = this.f9353VOXoBRSAa;
            int i10 = this.f9361DjtfZsNJMl;
            int i11 = i10 == -1 ? 0 : 1;
            long j10 = this.f9368ixm;
            int i12 = j10 == -1 ? 0 : 1;
            long j11 = this.f9357lCixm;
            int i13 = j11 == -1 ? 0 : 1;
            long j12 = this.f9354RSAaY;
            long j13 = this.f9375LdHgwGPDjtfZsNJM;
            long j14 = this.f9386jtfZsNJMlC;
            long j15 = this.f9356zyhKqkFVO;
            int i14 = this.f9344lCixm;
            return new PlaybackStats(1, jArr, arrayList4, list, j2, z2 ? 1 : 0, i4, z3 ? 1 : 0, i3, j, i5, i6, i7, i8, i9, j3, z4 ? 1 : 0, arrayList2, arrayList3, j4, j5, j6, j7, j8, j9, i11, i12, i10, j10, i13, j11, j12, j13, j14, j15, i14 > 0 ? 1 : 0, i14, this.f9359ZsNJMlCixm, this.f9380qkFVOXoBRSAaY, this.f9372puWeUzyhK);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m9757YbLdHgwGPDjtfZsN(long j, long j2) {
            if (this.f9373zyhKqkFVOX) {
                if (this.f9352EcrQTnpuWeU != 3) {
                    if (j2 == -9223372036854775807L) {
                        return;
                    }
                    if (!this.f9345RSAaYb.isEmpty()) {
                        List list = this.f9345RSAaYb;
                        long j3 = ((long[]) list.get(list.size() - 1))[1];
                        if (j3 != j2) {
                            this.f9345RSAaYb.add(new long[]{j, j3});
                        }
                    }
                }
                if (j2 != -9223372036854775807L) {
                    this.f9345RSAaYb.add(new long[]{j, j2});
                } else {
                    if (this.f9345RSAaYb.isEmpty()) {
                        return;
                    }
                    this.f9345RSAaYb.add(m9748EcrQTnpuWeUzy(j));
                }
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m9758zyhKq(AnalyticsListener.EventTime eventTime, boolean z, long j) {
            int i = 11;
            if (this.f9352EcrQTnpuWeU != 11 && !z) {
                i = 15;
            }
            m9757YbLdHgwGPDjtfZsN(eventTime.f9208zyhKqkFVOX, j);
            m9755puWeUzyhK(eventTime.f9208zyhKqkFVOX);
            m9759qkFVOXoBRSAaY(eventTime.f9208zyhKqkFVOX);
            m9760OXoBRSAaYbL(i, eventTime);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m9759qkFVOXoBRSAaY(long j) {
            Format format;
            int i;
            if (this.f9352EcrQTnpuWeU == 3 && (format = this.f9366sNJMlCixm) != null && (i = format.f7251lCixm) != -1) {
                long j2 = (long) ((j - this.f9363YbLdHgwGPDjtfZsN) * this.f9385Cixm);
                this.f9370EcrQTnpuWeUz += j2;
                this.f9353VOXoBRSAa += j2 * ((long) i);
            }
            this.f9363YbLdHgwGPDjtfZsN = j;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m9760OXoBRSAaYbL(int i, AnalyticsListener.EventTime eventTime) {
            Assertions.m8063zyhKqkFVOX(eventTime.f9208zyhKqkFVOX >= this.f9367Cixm);
            long j = eventTime.f9208zyhKqkFVOX;
            long j2 = j - this.f9367Cixm;
            long[] jArr = this.f9342EcrQTnpuWeUzy;
            int i2 = this.f9352EcrQTnpuWeU;
            jArr[i2] = jArr[i2] + j2;
            if (this.f9346fZsNJMl == -9223372036854775807L) {
                this.f9346fZsNJMl = j;
            }
            this.f9365qkFVOXoB |= m9745ixm(i2, i);
            this.f9374YbLdHgwGPDjtfZsN |= m9747oBRSAaY(i);
            this.f9343DjtfZs |= i == 11;
            if (!m9744RSAaYb(this.f9352EcrQTnpuWeU) && m9744RSAaYb(i)) {
                this.f9376zyhKq++;
            }
            if (i == 5) {
                this.f9348EcrQTnpuWeU++;
            }
            if (!m9746jtfZsNJMlC(this.f9352EcrQTnpuWeU) && m9746jtfZsNJMlC(i)) {
                this.f9382zyhKqkFVOX++;
                this.f9347xb13f1487 = eventTime.f9208zyhKqkFVOX;
            }
            if (m9746jtfZsNJMlC(this.f9352EcrQTnpuWeU) && this.f9352EcrQTnpuWeU != 7 && i == 7) {
                this.f9364RSAaYbLdHgwGP++;
            }
            m9750fZsNJMl(eventTime.f9208zyhKqkFVOX);
            this.f9352EcrQTnpuWeU = i;
            this.f9367Cixm = eventTime.f9208zyhKqkFVOX;
            if (this.f9373zyhKqkFVOX) {
                this.f9369ixm.add(new PlaybackStats.EventTimeAndPlaybackState(eventTime, i));
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final int m9761zyhKqkFVOX(Player player) {
            int iMo7482VOXoBRSAa = player.mo7482VOXoBRSAa();
            if (this.f9355XoBRSAaYbLdHgw && this.f9358eUzyhK) {
                return 5;
            }
            if (this.f9371YbLdHgw) {
                return 13;
            }
            if (!this.f9358eUzyhK) {
                return this.f9349OXoBRS ? 1 : 0;
            }
            if (this.f9362OXoBRSAa) {
                return 14;
            }
            if (iMo7482VOXoBRSAa == 4) {
                return 11;
            }
            if (iMo7482VOXoBRSAa != 2) {
                if (iMo7482VOXoBRSAa == 3) {
                    if (player.mo7491YbLdHgwGPDjtfZsN()) {
                        return player.mo7483XoBRSAaYbLdHgw() != 0 ? 9 : 3;
                    }
                    return 4;
                }
                if (iMo7482VOXoBRSAa != 1 || this.f9352EcrQTnpuWeU == 0) {
                    return this.f9352EcrQTnpuWeU;
                }
                return 12;
            }
            int i = this.f9352EcrQTnpuWeU;
            if (i == 0 || i == 1 || i == 2 || i == 14) {
                return 2;
            }
            if (player.mo7491YbLdHgwGPDjtfZsN()) {
                return player.mo7483XoBRSAaYbLdHgw() != 0 ? 10 : 6;
            }
            return 7;
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    private void m9740Cixm(AnalyticsListener.Events events) {
        for (int i = 0; i < events.m9584RSAaYb(); i++) {
            int iM9583EcrQTnpuWeUzy = events.m9583EcrQTnpuWeUzy(i);
            AnalyticsListener.EventTime eventTimeM9585ixm = events.m9585ixm(iM9583EcrQTnpuWeUzy);
            if (iM9583EcrQTnpuWeUzy == 0) {
                this.f9335zyhKqkFVOX.mo9692puWeUzyhK(eventTimeM9585ixm);
            } else if (iM9583EcrQTnpuWeUzy == 11) {
                this.f9335zyhKqkFVOX.mo9695qkFVOXoBRSAaY(eventTimeM9585ixm, this.f9328fZsNJMl);
            } else {
                this.f9335zyhKqkFVOX.mo9686EcrQTnpuWeUzy(eventTimeM9585ixm);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ void mo9509EcrQTnpuWeUzy(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22523ixm(this, eventTime, obj, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    public /* synthetic */ void mo9510vIEcrQTnpuWeU(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22510Cixm(this, eventTime, mediaItem, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public /* synthetic */ void mo9511yhKqkFVOX(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22508qkFVOXoB(this, eventTime, i, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public /* synthetic */ void mo9512RSAaYbLdHg(AnalyticsListener.EventTime eventTime, int i, int i2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22507Cixm(this, eventTime, i, i2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public void mo9513yhKqkFVOXoB(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.f9326DjtfZs = iOException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public /* synthetic */ void mo9514DjtfZs(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22521LdHgwGPDjtfZsNJM(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public /* synthetic */ void mo9515hKqkFVOXoB(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22502DjtfZsNJMl(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public /* synthetic */ void mo9516fZsNJMlCixm(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22482fZsNJMl(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public /* synthetic */ void mo9517lCixm(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC1579YbLdHgwGPDjtfZ.m22509sNJMlCixm(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public /* synthetic */ void mo9518EcrQTnpuW(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22501sNJMlCixm(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* synthetic */ void mo9519RSAaYb(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC1579YbLdHgwGPDjtfZ.m22520YbLdHgwGPDjtfZsN(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public /* synthetic */ void mo9520(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22528qkFVOXoBRSAaY(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public /* synthetic */ void mo9521x30d4d93a(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22474RSAaYbLdHg(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public /* synthetic */ void mo9522fZsNJMl(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22529OXoBRSAaYbL(this, eventTime, i, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public /* synthetic */ void mo9523xb13f1487(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        AbstractC1579YbLdHgwGPDjtfZ.m22506RSAaYbLdHgwGP(this, eventTime, cueGroup);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public /* synthetic */ void mo9524EcrQTnpuWeU(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22512ixm(this, eventTime);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final Pair m9741LdHgwGPDj(AnalyticsListener.Events events, String str) {
        MediaSource.MediaPeriodId mediaPeriodId;
        AnalyticsListener.EventTime eventTime = null;
        boolean zMo9694jtfZsNJMlC = false;
        for (int i = 0; i < events.m9584RSAaYb(); i++) {
            AnalyticsListener.EventTime eventTimeM9585ixm = events.m9585ixm(events.m9583EcrQTnpuWeUzy(i));
            boolean zMo9694jtfZsNJMlC2 = this.f9335zyhKqkFVOX.mo9694jtfZsNJMlC(eventTimeM9585ixm, str);
            if (eventTime == null || ((zMo9694jtfZsNJMlC2 && !zMo9694jtfZsNJMlC) || (zMo9694jtfZsNJMlC2 == zMo9694jtfZsNJMlC && eventTimeM9585ixm.f9208zyhKqkFVOX > eventTime.f9208zyhKqkFVOX))) {
                eventTime = eventTimeM9585ixm;
                zMo9694jtfZsNJMlC = zMo9694jtfZsNJMlC2;
            }
        }
        Assertions.m8066oBRSAaY(eventTime);
        if (!zMo9694jtfZsNJMlC && (mediaPeriodId = eventTime.f9203RSAaYb) != null && mediaPeriodId.m10936ixm()) {
            long jM7866qkFVOXoBRSAaY = eventTime.f9202EcrQTnpuWeUzy.mo7779puWeUzyhK(eventTime.f9203RSAaYb.f10408zyhKqkFVOX, this.f9338jtfZsNJMlC).m7866qkFVOXoBRSAaY(eventTime.f9203RSAaYb.f10405EcrQTnpuWeUzy);
            if (jM7866qkFVOXoBRSAaY == Long.MIN_VALUE) {
                jM7866qkFVOXoBRSAaY = this.f9338jtfZsNJMlC.f7795RSAaYb;
            }
            long jM7853EcrQTnpuWeU = jM7866qkFVOXoBRSAaY + this.f9338jtfZsNJMlC.m7853EcrQTnpuWeU();
            long j = eventTime.f9208zyhKqkFVOX;
            Timeline timeline = eventTime.f9202EcrQTnpuWeUzy;
            int i2 = eventTime.f9206ixm;
            MediaSource.MediaPeriodId mediaPeriodId2 = eventTime.f9203RSAaYb;
            AnalyticsListener.EventTime eventTime2 = new AnalyticsListener.EventTime(j, timeline, i2, new MediaSource.MediaPeriodId(mediaPeriodId2.f10408zyhKqkFVOX, mediaPeriodId2.f10406RSAaYb, mediaPeriodId2.f10405EcrQTnpuWeUzy), Util.m8357npuWeUzy(jM7853EcrQTnpuWeU), eventTime.f9202EcrQTnpuWeUzy, eventTime.f9210qkFVOXoBRSAaY, eventTime.f9207puWeUzyhK, eventTime.f9205lCixm, eventTime.f9204fZsNJMl);
            zMo9694jtfZsNJMlC = this.f9335zyhKqkFVOX.mo9694jtfZsNJMlC(eventTime2, str);
            eventTime = eventTime2;
        }
        return Pair.create(eventTime, Boolean.valueOf(zMo9694jtfZsNJMlC));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public /* synthetic */ void mo9525Cixm(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22534Cixm(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public /* synthetic */ void mo9526OXoBRS(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22536Cixm(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo9725lCixm(AnalyticsListener.EventTime eventTime, String str, String str2) {
        ((PlaybackStatsTracker) Assertions.m8066oBRSAaY((PlaybackStatsTracker) this.f9325EcrQTnpuWeUzy.get(str))).m9751EcrQTnpuWeU();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public /* synthetic */ void mo9527AaYbLdH(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22535jtfZsNJMlC(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public /* synthetic */ void mo9528zyhKq(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22499SAaYbLdH(this, eventTime, trackSelectionParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public /* synthetic */ void mo9529EcrQTnpuWeU(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22515YbLdHgwG(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public /* synthetic */ void mo9530VOXoBRSAa(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22476hKqkFVOXoB(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public /* synthetic */ void mo9531LdHgwGPDjtfZ(AnalyticsListener.EventTime eventTime, long j, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22481x30d4d93a(this, eventTime, j, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public /* synthetic */ void mo9532RSAaY(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22505YbLdHgwGPDjtfZsN(this, eventTime, z, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public /* synthetic */ void mo9533XoBRSAaYbLdHgw(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22495zyhKqkFVO(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public /* synthetic */ void mo9534zyhKqkFVO(AnalyticsListener.EventTime eventTime, Exception exc) {
        AbstractC1579YbLdHgwGPDjtfZ.m22472EcrQTnpuWeUzy(this, eventTime, exc);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public void mo9726kFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, String str) {
        this.f9325EcrQTnpuWeUzy.put(str, new PlaybackStatsTracker(this.f9341oBRSAaY, eventTime));
        this.f9333ixm.put(str, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo9535lCixm(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.f9336YbLdHgwGPDjtfZsN = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public /* synthetic */ void mo9536eUzyhK(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AbstractC1579YbLdHgwGPDjtfZ.m22519zyhK(this, eventTime, tracks);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public /* synthetic */ void mo9537SAaYbLdH(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        AbstractC1579YbLdHgwGPDjtfZ.m22531zyhKqkFVOX(this, eventTime, deviceInfo);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public /* synthetic */ void mo9538ZsNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22496kFVOXoBRSAaY(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public /* synthetic */ void mo9539sNJMlCixm(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22503x6428a58a(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public /* synthetic */ void mo9540DjtfZsNJMl(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        AbstractC1579YbLdHgwGPDjtfZ.m22538oBRSAaYb(this, eventTime, i, i2, i3, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo9541x6428a58a(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.f9340zyhKqkFVOX = videoSize;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public void mo9730OXoBRSAa(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) Assertions.m8066oBRSAaY((PlaybackStatsTracker) this.f9325EcrQTnpuWeUzy.remove(str));
        AnalyticsListener.EventTime eventTime2 = (AnalyticsListener.EventTime) Assertions.m8066oBRSAaY((AnalyticsListener.EventTime) this.f9333ixm.remove(str));
        playbackStatsTracker.m9758zyhKq(eventTime, z, str.equals(this.f9334puWeUzyhK) ? this.f9330lCixm : -9223372036854775807L);
        PlaybackStats playbackStatsM9756zyhKqkFVOX = playbackStatsTracker.m9756zyhKqkFVOX(true);
        this.f9339qkFVOXoBRSAaY = PlaybackStats.m9739zyhKqkFVOX(this.f9339qkFVOXoBRSAaY, playbackStatsM9756zyhKqkFVOX);
        Callback callback = this.f9327RSAaYb;
        if (callback != null) {
            callback.m9743zyhKqkFVOX(eventTime2, playbackStatsM9756zyhKqkFVOX);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public /* synthetic */ void mo9542YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22494XoBRSAaYbLdHgw(this, eventTime, mediaMetadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public /* synthetic */ void mo9543RSAaYbLdHgwGP(AnalyticsListener.EventTime eventTime, List list) {
        AbstractC1579YbLdHgwGPDjtfZ.m22484EcrQTnpuWeU(this, eventTime, list);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public void mo9544Cixm(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        int i = mediaLoadData.f10392EcrQTnpuWeUzy;
        if (i == 2 || i == 0) {
            this.f9331RSAaYbLdHgwGP = mediaLoadData.f10394ixm;
        } else if (i == 1) {
            this.f9329EcrQTnpuWeU = mediaLoadData.f10394ixm;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public /* synthetic */ void mo9545qkFVOXoB(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AbstractC1579YbLdHgwGPDjtfZ.m22498eUzyhK(this, eventTime, metadata);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public /* synthetic */ void mo9546HgwGPDjtf(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22473vIEcrQTnpuWeU(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public /* synthetic */ void mo9547sNJMlCixm(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22530JMlC(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public /* synthetic */ void mo9548Cixm(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22497lCixm(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ */
    public void mo9732xm(AnalyticsListener.EventTime eventTime, String str) {
        ((PlaybackStatsTracker) Assertions.m8066oBRSAaY((PlaybackStatsTracker) this.f9325EcrQTnpuWeUzy.get(str))).m9753RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public /* synthetic */ void mo9549ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22500ZsNJMlCixm(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo9550ixm(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22493RSAaY(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public /* synthetic */ void mo9551EcrQTnpuWeUz(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22504OXoBRSAa(this, eventTime, z, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public /* synthetic */ void mo9552YbLdHgwG(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22526jtfZsNJMlC(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public /* synthetic */ void mo9553qkFVOXoB(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC1579YbLdHgwGPDjtfZ.m22488AaYbLdH(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public /* synthetic */ void mo9554YbLdHgw(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22490EcrQTnpuWeU(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ void mo9555puWeUzyhK(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC1579YbLdHgwGPDjtfZ.m22478EcrQTnpuW(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo9556zyhKqkFVOX(AnalyticsListener.EventTime eventTime, String str, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22513ixm(this, eventTime, str, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public /* synthetic */ void mo9557zyhK(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22489zyhKq(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public /* synthetic */ void mo9558YbLdHgwGPDjtfZsN(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22483xb13f1487(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public /* synthetic */ void mo9559sNJMlC(AnalyticsListener.EventTime eventTime, float f) {
        AbstractC1579YbLdHgwGPDjtfZ.m22511xm(this, eventTime, f);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public /* synthetic */ void mo9560LdHgwGPDjtfZsNJM(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22540hKqkFVOX(this, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋 */
    public void mo9561MlCixm(Player player, AnalyticsListener.Events events) {
        if (events.m9584RSAaYb() == 0) {
            return;
        }
        m9740Cixm(events);
        Iterator it = this.f9325EcrQTnpuWeUzy.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Pair pairM9741LdHgwGPDj = m9741LdHgwGPDj(events, str);
            PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) this.f9325EcrQTnpuWeUzy.get(str);
            boolean zM9742HgwGPDjtfZsNJMl = m9742HgwGPDjtfZsNJMl(events, str, 11);
            boolean zM9742HgwGPDjtfZsNJMl2 = m9742HgwGPDjtfZsNJMl(events, str, 1018);
            boolean zM9742HgwGPDjtfZsNJMl3 = m9742HgwGPDjtfZsNJMl(events, str, 1011);
            boolean zM9742HgwGPDjtfZsNJMl4 = m9742HgwGPDjtfZsNJMl(events, str, 1000);
            boolean zM9742HgwGPDjtfZsNJMl5 = m9742HgwGPDjtfZsNJMl(events, str, 10);
            boolean z = m9742HgwGPDjtfZsNJMl(events, str, 1003) || m9742HgwGPDjtfZsNJMl(events, str, Segment.SHARE_MINIMUM);
            boolean zM9742HgwGPDjtfZsNJMl6 = m9742HgwGPDjtfZsNJMl(events, str, 1006);
            boolean zM9742HgwGPDjtfZsNJMl7 = m9742HgwGPDjtfZsNJMl(events, str, 1004);
            boolean zM9742HgwGPDjtfZsNJMl8 = m9742HgwGPDjtfZsNJMl(events, str, 25);
            Iterator it2 = it;
            playbackStatsTracker.m9754qkFVOXoB(player, (AnalyticsListener.EventTime) pairM9741LdHgwGPDj.first, ((Boolean) pairM9741LdHgwGPDj.second).booleanValue(), str.equals(this.f9334puWeUzyhK) ? this.f9330lCixm : -9223372036854775807L, zM9742HgwGPDjtfZsNJMl, zM9742HgwGPDjtfZsNJMl2 ? this.f9336YbLdHgwGPDjtfZsN : 0, zM9742HgwGPDjtfZsNJMl3, zM9742HgwGPDjtfZsNJMl4, zM9742HgwGPDjtfZsNJMl5 ? player.mo7484lCixm() : null, z ? this.f9326DjtfZs : null, zM9742HgwGPDjtfZsNJMl6 ? this.f9332qkFVOXoB : 0L, zM9742HgwGPDjtfZsNJMl6 ? this.f9337zyhKq : 0L, zM9742HgwGPDjtfZsNJMl7 ? this.f9331RSAaYbLdHgwGP : null, zM9742HgwGPDjtfZsNJMl7 ? this.f9329EcrQTnpuWeU : null, zM9742HgwGPDjtfZsNJMl8 ? this.f9340zyhKqkFVOX : null);
            it = it2;
        }
        this.f9331RSAaYbLdHgwGP = null;
        this.f9329EcrQTnpuWeU = null;
        this.f9334puWeUzyhK = null;
        if (events.m9586zyhKqkFVOX(1028)) {
            this.f9335zyhKqkFVOX.mo9693zyhKqkFVOX(events.m9585ixm(1028));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public /* synthetic */ void mo9562ixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22537tfZsNJMlCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public /* synthetic */ void mo9563zyhKq(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22485Cixm(this, eventTime, mediaLoadData);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public /* synthetic */ void mo9564AaYbLdHgwGPDjtfZ(AnalyticsListener.EventTime eventTime) {
        AbstractC1579YbLdHgwGPDjtfZ.m22527xm(this, eventTime);
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final boolean m9742HgwGPDjtfZsNJMl(AnalyticsListener.Events events, String str, int i) {
        return events.m9586zyhKqkFVOX(i) && this.f9335zyhKqkFVOX.mo9694jtfZsNJMlC(events.m9585ixm(i), str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* synthetic */ void mo9565jtfZsNJMlC(AnalyticsListener.EventTime eventTime, String str) {
        AbstractC1579YbLdHgwGPDjtfZ.m22532oBRSAaY(this, eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public /* synthetic */ void mo9566xm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22492LdHgwGPDjtfZ(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public /* synthetic */ void mo9567qkFVOXoBRSAaY(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AbstractC1579YbLdHgwGPDjtfZ.m22475DjtfZs(this, eventTime, audioTrackConfig);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public /* synthetic */ void mo9568OXoBRSAaYbL(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AbstractC1579YbLdHgwGPDjtfZ.m22533VOXoBRSAaYb(this, eventTime, playbackException);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public void mo9569JMlC(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (this.f9334puWeUzyhK == null) {
            this.f9334puWeUzyhK = this.f9335zyhKqkFVOX.mo9691ixm();
            this.f9330lCixm = positionInfo.f7649qkFVOXoBRSAaY;
        }
        this.f9328fZsNJMl = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
    public /* synthetic */ void mo9570Cixm(AnalyticsListener.EventTime eventTime, long j) {
        AbstractC1579YbLdHgwGPDjtfZ.m22487lCixm(this, eventTime, j);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s */
    public /* synthetic */ void mo9571bLdHgwGPDjtfZs(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        AbstractC1579YbLdHgwGPDjtfZ.m22517puWeUzyhK(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public /* synthetic */ void mo9572zyhKqkFVOX(AnalyticsListener.EventTime eventTime, boolean z) {
        AbstractC1579YbLdHgwGPDjtfZ.m22480(this, eventTime, z);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ void mo9573oBRSAaY(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22516YbLdHgw(this, eventTime, playbackParameters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public /* synthetic */ void mo9574VOXoBRSAaYb(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        AbstractC1579YbLdHgwGPDjtfZ.m22479RSAaYb(this, eventTime, str, j, j2);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public /* synthetic */ void mo9575Cixm(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AbstractC1579YbLdHgwGPDjtfZ.m22518zyhKqkFVOX(this, eventTime, audioAttributes);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public void mo9576jtfZsNJMlC(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        this.f9332qkFVOXoB = i;
        this.f9337zyhKq = j;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public /* synthetic */ void mo9577Cixm(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22522MlCixm(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo9578tfZsNJMlCixm(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f9326DjtfZs = exc;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public /* synthetic */ void mo9579oBRSAaYbLdHgwGPD(AnalyticsListener.EventTime eventTime, int i) {
        AbstractC1579YbLdHgwGPDjtfZ.m22486OXoBRS(this, eventTime, i);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public /* synthetic */ void mo9580oBRSAaYb(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AbstractC1579YbLdHgwGPDjtfZ.m22539jtfZsNJMl(this, eventTime, decoderCounters);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public /* synthetic */ void mo9581jtfZsNJMl(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        AbstractC1579YbLdHgwGPDjtfZ.m22524zyhKq(this, eventTime, commands);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public /* synthetic */ void mo9582hKqkFVOX(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        AbstractC1579YbLdHgwGPDjtfZ.m22477lCixm(this, eventTime, loadEventInfo, mediaLoadData);
    }
}
