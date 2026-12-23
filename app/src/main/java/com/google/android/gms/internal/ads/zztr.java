package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.inmobi.media.core.config.models.AdConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zztr implements zzse {

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final AtomicInteger f44683YbLdHgwG = new AtomicInteger();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zztg f44684EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzsb f44685DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public float f44686lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcv f44687RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zztq f44688fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f44689xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzrf f44690EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f44691OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zztq f44692lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f44693zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f44694EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f44695VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public Handler f44696LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f44697RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f44698XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long f44699zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public zztp f44700lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f44701eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ByteBuffer f44702ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean f44703sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public zzd f44704DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f44705x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f44706OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public long f44707YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzck f44708RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public zztl f44709qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public AudioDeviceInfo f44710sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ByteBuffer f44711Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public zztp f44712ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzud f44713ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f44714EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f44715YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzti f44716puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f44717zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzqf f44718YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f44719LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public long f44720ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zztl f44721zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public long f44722AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgwm f44723jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public zzav f44724xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ArrayDeque f44725qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public zzqv f44726OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public zzrc f44727zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzuc f44728oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public zze f44729VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f44730Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f44731jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public long f44732Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final zztm f44733tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f44734hKqkFVOX;

    public /* synthetic */ zztr(zztk zztkVar, byte[] bArr) {
        this.f44717zyhKqkFVOX = zztkVar.m40929EcrQTnpuWeUzy() == null ? null : zztkVar.m40929EcrQTnpuWeUzy().getApplicationContext();
        this.f44704DjtfZsNJMl = zzd.f35252EcrQTnpuWeUzy;
        this.f44733tfZsNJMlCixm = zztkVar.m40930RSAaYb();
        this.f44690EcrQTnpuWeU = zztkVar.m40931ixm();
        zztg zztgVar = new zztg();
        this.f44684EcrQTnpuWeUzy = zztgVar;
        zzud zzudVar = new zzud();
        this.f44713ixm = zzudVar;
        this.f44687RSAaYb = new zzcv();
        this.f44728oBRSAaY = new zzuc();
        this.f44723jtfZsNJMlC = zzgwm.m37562OXoBRSAaYbL(zzudVar, zztgVar);
        this.f44686lCixm = 1.0f;
        this.f44691OXoBRS = 0;
        this.f44729VOXoBRSAaYb = new zze(0, 0.0f);
        zzav zzavVar = zzav.f28479RSAaYb;
        this.f44700lCixm = new zztp(zzavVar, 0L, 0L, null);
        this.f44724xm = zzavVar;
        this.f44703sNJMlCixm = false;
        this.f44725qkFVOXoBRSAaY = new ArrayDeque();
        this.f44692lCixm = new zztq();
        this.f44688fZsNJMl = new zztq();
        int iM40952Cixm = -1;
        if (Build.VERSION.SDK_INT >= 34 && zztkVar.m40929EcrQTnpuWeUzy() != null) {
            iM40952Cixm = m40952Cixm(zztkVar.m40929EcrQTnpuWeUzy().getDeviceId());
        }
        this.f44693zyhKq = iM40952Cixm;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static int m40952Cixm(int i) {
        if (i == 0 || i == -1) {
            return -1;
        }
        return i;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m40953RSAaY() {
        return f44683YbLdHgwG.get() > 0;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m40955hKqkFVOX(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        int i5;
        if (i == 20) {
            return zzgv.m37439EcrQTnpuWeUzy(byteBuffer);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM29443EcrQTnpuWeUzy = zzagw.m29443EcrQTnpuWeUzy(zzfl.m35695qkFVOXoB(byteBuffer, byteBuffer.position()));
                    if (iM29443EcrQTnpuWeUzy != -1) {
                        return iM29443EcrQTnpuWeUzy;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return Segment.SHARE_MINIMUM;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int[] iArr = zzaey.f26609zyhKqkFVOX;
                            int iPosition = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i6 = iPosition;
                            while (true) {
                                if (i6 > iLimit) {
                                    i5 = -1;
                                } else if ((zzfl.m35695qkFVOXoB(byteBuffer, i6 + 4) & (-2)) == -126718022) {
                                    i5 = i6 - iPosition;
                                } else {
                                    i6++;
                                }
                            }
                            if (i5 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i5) + ((byteBuffer.get((byteBuffer.position() + i5) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return Segment.SHARE_MINIMUM;
                        case 17:
                            int[] iArr2 = zzafb.f26627zyhKqkFVOX;
                            byte[] bArr = new byte[16];
                            int iPosition2 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition2);
                            return zzafb.m29309EcrQTnpuWeUzy(new zzes(bArr, 16)).f26625ixm;
                        case 18:
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
                            sb.append("Unexpected audio encoding: ");
                            sb.append(i);
                            throw new IllegalStateException(sb.toString());
                    }
                    break;
            }
            return zzaey.m29308oBRSAaY(byteBuffer);
        }
        int[] iArr3 = zzafx.f26708zyhKqkFVOX;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return Segment.SHARE_MINIMUM;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return Buffer.SEGMENTING_THRESHOLD;
        }
        int iPosition3 = byteBuffer.position();
        byte b2 = byteBuffer.get(iPosition3);
        if (b2 != -2) {
            if (b2 != -1) {
                if (b2 != 31) {
                    i3 = (byteBuffer.get(iPosition3 + 4) & 1) << 6;
                    i4 = byteBuffer.get(iPosition3 + 5) & 252;
                } else {
                    i3 = (byteBuffer.get(iPosition3 + 5) & 7) << 4;
                    b = byteBuffer.get(iPosition3 + 6);
                }
                i2 = (i4 >> 2) | i3;
            } else {
                i3 = (byteBuffer.get(iPosition3 + 4) & 7) << 4;
                b = byteBuffer.get(iPosition3 + 7);
            }
            i4 = b & 60;
            i2 = (i4 >> 2) | i3;
        } else {
            i2 = ((byteBuffer.get(iPosition3 + 5) & 1) << 6) | ((byteBuffer.get(iPosition3 + 4) & 252) >> 2);
        }
        return (i2 + 1) * 32;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo40764EcrQTnpuWeUzy(ByteBuffer byteBuffer, long j, int i) throws zzsd {
        zzqv zzqvVarM40960zyhKq;
        zzqv zzqvVar;
        ByteBuffer byteBuffer2 = this.f44702ZsNJMlCixm;
        zzgtj.m37387zyhKqkFVOX(byteBuffer2 == null || byteBuffer == byteBuffer2);
        byte[] bArr = null;
        if (this.f44709qkFVOXoB != null) {
            if (!m40979Cixm()) {
                return false;
            }
            if (this.f44726OXoBRSAaYbL != null) {
                zzre zzreVarM40935fZsNJMl = this.f44721zyhKq.m40935fZsNJMl();
                m40965SAaYbLdH(this.f44709qkFVOXoB.m40942qkFVOXoBRSAaY(), -1);
                if (this.f44709qkFVOXoB.m40935fZsNJMl().equals(zzreVarM40935fZsNJMl)) {
                    this.f44721zyhKq = this.f44709qkFVOXoB;
                    this.f44709qkFVOXoB = null;
                    zzqvVar = this.f44726OXoBRSAaYbL;
                    if (zzqvVar != null && zzqvVar.mo40686oBRSAaY()) {
                        this.f44721zyhKq.m40935fZsNJMl();
                    }
                } else {
                    m40975zyhK();
                    if (mo40785zyhKq()) {
                        return false;
                    }
                    mo40771XoBRSAaYbLdHgw();
                }
            } else {
                this.f44721zyhKq = this.f44709qkFVOXoB;
                this.f44709qkFVOXoB = null;
                zzqvVar = this.f44726OXoBRSAaYbL;
                if (zzqvVar != null) {
                    this.f44721zyhKq.m40935fZsNJMl();
                }
            }
            m40956vIEcrQTnpuWeU(j);
        }
        if (!m40970Cixm()) {
            try {
                if (this.f44692lCixm.m40949EcrQTnpuWeUzy()) {
                    return false;
                }
                try {
                    zzqvVarM40960zyhKq = m40960zyhKq(this.f44721zyhKq.m40935fZsNJMl());
                } catch (zzsa e) {
                    int i2 = this.f44721zyhKq.m40935fZsNJMl().f44460oBRSAaY;
                    while (true) {
                        if (i2 <= 1000000) {
                            m40980Cixm();
                            throw e;
                        }
                        int i3 = i2 >> 1;
                        int iM40936lCixm = this.f44721zyhKq.m40936lCixm() != -1 ? this.f44721zyhKq.m40936lCixm() : 1;
                        int i4 = i3 % iM40936lCixm;
                        if (i4 != 0) {
                            i3 += iM40936lCixm - i4;
                        }
                        int i5 = i3;
                        zzrd zzrdVar = new zzrd(this.f44721zyhKq.m40935fZsNJMl(), null);
                        zzrdVar.m40724oBRSAaY(i5);
                        zzre zzreVar = new zzre(zzrdVar, null);
                        try {
                            zzqv zzqvVarM40960zyhKq2 = m40960zyhKq(zzreVar);
                            this.f44721zyhKq = this.f44721zyhKq.m40939zyhKqkFVOX(zzreVar);
                            zzqvVarM40960zyhKq = zzqvVarM40960zyhKq2;
                            break;
                        } catch (zzsa e2) {
                            e.addSuppressed(e2);
                            i2 = i5;
                        }
                    }
                }
                this.f44726OXoBRSAaYbL = zzqvVarM40960zyhKq;
                zzti zztiVar = new zzti(this, this.f44721zyhKq.m40935fZsNJMl(), bArr);
                this.f44716puWeUzyhK = zztiVar;
                this.f44726OXoBRSAaYbL.mo40677qkFVOXoB(zztiVar);
                if (this.f44726OXoBRSAaYbL.mo40686oBRSAaY()) {
                    this.f44721zyhKq.m40935fZsNJMl();
                }
                zzqf zzqfVar = this.f44718YbLdHgwGPDjtfZsN;
                if (zzqfVar != null) {
                    this.f44726OXoBRSAaYbL.mo40674RSAaYb(zzqfVar);
                }
                m40963LdHgwGPDjtfZ();
                int i6 = this.f44729VOXoBRSAaYb.f36854zyhKqkFVOX;
                AudioDeviceInfo audioDeviceInfo = this.f44710sNJMlCixm;
                if (audioDeviceInfo != null) {
                    this.f44726OXoBRSAaYbL.mo40682zyhKq(audioDeviceInfo);
                }
                this.f44731jtfZsNJMlC = true;
                int iMo40684jtfZsNJMlC = this.f44726OXoBRSAaYbL.mo40684jtfZsNJMlC();
                int i7 = this.f44691OXoBRS;
                this.f44691OXoBRS = iMo40684jtfZsNJMlC;
                zzsb zzsbVar = this.f44685DjtfZs;
                if (zzsbVar != null) {
                    ((zztw) zzsbVar).f44736zyhKqkFVOX.m40992x6321fc81().m40742qkFVOXoB(this.f44721zyhKq.m40934RSAaYb());
                    if (iMo40684jtfZsNJMlC != i7) {
                        this.f44689xb13f1487 = true;
                        zztl zztlVar = this.f44721zyhKq;
                        zzrd zzrdVar2 = new zzrd(zztlVar.m40935fZsNJMl(), null);
                        zzrdVar2.m40723qkFVOXoBRSAaY(this.f44691OXoBRS);
                        this.f44721zyhKq = zztlVar.m40939zyhKqkFVOX(new zzre(zzrdVar2, null));
                        zztl zztlVar2 = this.f44709qkFVOXoB;
                        if (zztlVar2 != null) {
                            zzrd zzrdVar3 = new zzrd(zztlVar2.m40935fZsNJMl(), null);
                            zzrdVar3.m40723qkFVOXoBRSAaY(this.f44691OXoBRS);
                            this.f44709qkFVOXoB = zztlVar2.m40939zyhKqkFVOX(new zzre(zzrdVar3, null));
                        }
                        zzsb zzsbVar2 = this.f44685DjtfZs;
                        int i8 = this.f44691OXoBRS;
                        if (Build.VERSION.SDK_INT >= 35) {
                            zztx zztxVar = ((zztw) zzsbVar2).f44736zyhKqkFVOX;
                            if (zztxVar.m40997Cixm() != null) {
                                zztxVar.m40997Cixm().m41087zyhKqkFVOX(i8);
                            }
                        }
                        ((zztw) zzsbVar2).f44736zyhKqkFVOX.m40992x6321fc81().m40741RSAaYbLdHgwGP(i8);
                    }
                }
            } catch (zzsa e3) {
                this.f44692lCixm.m40951zyhKqkFVOX(e3);
                return false;
            }
        }
        this.f44692lCixm.m40950ixm();
        if (this.f44731jtfZsNJMlC) {
            this.f44699zyhKqkFVO = Math.max(0L, j);
            this.f44719LdHgwGPDjtfZsNJM = false;
            this.f44731jtfZsNJMlC = false;
            m40956vIEcrQTnpuWeU(j);
            if (this.f44715YbLdHgw) {
                mo40783YbLdHgwGPDjtfZsN();
            }
        }
        if (this.f44702ZsNJMlCixm == null) {
            zzgtj.m37387zyhKqkFVOX(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f44721zyhKq.m40943oBRSAaY() && this.f44697RSAaY == 0) {
                int iM40955hKqkFVOX = m40955hKqkFVOX(this.f44721zyhKq.m40935fZsNJMl().f44457zyhKqkFVOX, byteBuffer);
                this.f44697RSAaY = iM40955hKqkFVOX;
                if (iM40955hKqkFVOX == 0) {
                    return true;
                }
            }
            if (this.f44712ixm != null) {
                if (!m40979Cixm()) {
                    return false;
                }
                m40956vIEcrQTnpuWeU(j);
                this.f44712ixm = null;
            }
            long j2 = this.f44699zyhKqkFVO;
            zztl zztlVar3 = this.f44721zyhKq;
            long jM40933EcrQTnpuWeUzy = j2 + zztlVar3.m40933EcrQTnpuWeUzy((zztlVar3.m40943oBRSAaY() ? this.f44722AaYbLdHgwGPDjtfZ / ((long) this.f44721zyhKq.m40938puWeUzyhK()) : this.f44734hKqkFVOX) - this.f44713ixm.m41016zyhKqkFVOX());
            if (!this.f44719LdHgwGPDjtfZsNJM && Math.abs(jM40933EcrQTnpuWeUzy - j) > 200000) {
                zzsb zzsbVar3 = this.f44685DjtfZs;
                if (zzsbVar3 != null) {
                    zzsbVar3.mo40763zyhKqkFVOX(new zzsc(j, jM40933EcrQTnpuWeUzy));
                }
                this.f44719LdHgwGPDjtfZsNJM = true;
            }
            if (this.f44719LdHgwGPDjtfZsNJM) {
                if (!m40979Cixm()) {
                    return false;
                }
                long j3 = j - jM40933EcrQTnpuWeUzy;
                this.f44699zyhKqkFVO += j3;
                this.f44719LdHgwGPDjtfZsNJM = false;
                m40956vIEcrQTnpuWeU(j);
                zzsb zzsbVar4 = this.f44685DjtfZs;
                if (zzsbVar4 != null && j3 != 0) {
                    ((zztw) zzsbVar4).f44736zyhKqkFVOX.m40996();
                }
            }
            if (this.f44721zyhKq.m40943oBRSAaY()) {
                this.f44722AaYbLdHgwGPDjtfZ += (long) byteBuffer.remaining();
            } else {
                this.f44734hKqkFVOX += ((long) this.f44697RSAaY) * ((long) i);
            }
            this.f44702ZsNJMlCixm = byteBuffer;
            this.f44694EcrQTnpuWeU = i;
        }
        m40969YbLdHgwGPDjtfZsN(j);
        if (!this.f44702ZsNJMlCixm.hasRemaining()) {
            this.f44702ZsNJMlCixm = null;
            this.f44694EcrQTnpuWeU = 0;
            return true;
        }
        if (!this.f44726OXoBRSAaYbL.mo40676lCixm()) {
            return false;
        }
        zzeg.m34738ixm("DefaultAudioSink", "Resetting stalled audio output");
        mo40771XoBRSAaYbLdHgw();
        return true;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m40956vIEcrQTnpuWeU(long j) {
        zzav zzavVar;
        boolean z;
        if (m40957()) {
            zztm zztmVar = this.f44733tfZsNJMlCixm;
            zzavVar = this.f44724xm;
            zztmVar.m40944EcrQTnpuWeUzy(zzavVar);
        } else {
            zzavVar = zzav.f28479RSAaYb;
        }
        zzav zzavVar2 = zzavVar;
        this.f44724xm = zzavVar2;
        if (m40957()) {
            zztm zztmVar2 = this.f44733tfZsNJMlCixm;
            z = this.f44703sNJMlCixm;
            zztmVar2.m40946ixm(z);
        } else {
            z = false;
        }
        this.f44703sNJMlCixm = z;
        this.f44725qkFVOXoBRSAaY.add(new zztp(zzavVar2, Math.max(0L, j), this.f44721zyhKq.m40937ixm(m40976MlCixm()), null));
        m40971sNJMlCixm();
        zzsb zzsbVar = this.f44685DjtfZs;
        if (zzsbVar != null) {
            ((zztw) zzsbVar).f44736zyhKqkFVOX.m40992x6321fc81().m40733fZsNJMl(this.f44703sNJMlCixm);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo40765DjtfZs(int i) {
        if (this.f44689xb13f1487) {
            if (this.f44691OXoBRS != i) {
                return;
            } else {
                this.f44689xb13f1487 = false;
            }
        }
        if (this.f44691OXoBRS != i) {
            this.f44691OXoBRS = i;
            m40981tfZsNJMlCixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final long mo40766lCixm() {
        if (!m40970Cixm()) {
            return -9223372036854775807L;
        }
        if (this.f44721zyhKq.m40943oBRSAaY()) {
            return this.f44721zyhKq.m40937ixm(this.f44726OXoBRSAaYbL.mo40679puWeUzyhK());
        }
        long jMo40679puWeUzyhK = this.f44726OXoBRSAaYbL.mo40679puWeUzyhK();
        int iM29417jtfZsNJMlC = zzagc.m29417jtfZsNJMlC(this.f44721zyhKq.m40935fZsNJMl().f44457zyhKqkFVOX);
        zzgtj.m37382lCixm(iM29417jtfZsNJMlC != -2147483647);
        return zzfl.m35691x6428a58a(jMo40679puWeUzyhK, 1000000L, iM29417jtfZsNJMlC, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzqs mo40767RSAaYb(zzv zzvVar) {
        if (this.f44730Cixm) {
            return zzqs.f44417RSAaYb;
        }
        zzra zzraVarMo40729oBRSAaY = this.f44690EcrQTnpuWeU.mo40729oBRSAaY(m40965SAaYbLdH(zzvVar, -1));
        zzqr zzqrVar = new zzqr();
        zzqrVar.m40664zyhKqkFVOX(zzraVarMo40729oBRSAaY.f44444zyhKqkFVOX);
        zzqrVar.m40661EcrQTnpuWeUzy(zzraVarMo40729oBRSAaY.f44441EcrQTnpuWeUzy);
        zzqrVar.m40663ixm(zzraVarMo40729oBRSAaY.f44443ixm);
        return zzqrVar.m40662RSAaYb();
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final boolean m40957() {
        if (!this.f44721zyhKq.m40943oBRSAaY()) {
            return false;
        }
        int i = this.f44721zyhKq.m40941jtfZsNJMlC().f44844XoBRSAaYbLdHgw;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo40768fZsNJMl(int i, int i2) {
        zzqv zzqvVar = this.f44726OXoBRSAaYbL;
        if (zzqvVar != null) {
            zzqvVar.mo40686oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* synthetic */ boolean m40958xb13f1487() {
        return this.f44715YbLdHgw;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo40769EcrQTnpuWeU(zzd zzdVar) {
        if (this.f44704DjtfZsNJMl.equals(zzdVar)) {
            return;
        }
        this.f44704DjtfZsNJMl = zzdVar;
        m40981tfZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final /* synthetic */ void m40959OXoBRS(boolean z) {
        this.f44706OXoBRSAa = true;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo40770lCixm() {
        if (!this.f44698XoBRSAaYbLdHgw && m40970Cixm() && m40979Cixm()) {
            m40975zyhK();
            this.f44698XoBRSAaYbLdHgw = true;
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final zzqv m40960zyhKq(zzre zzreVar) throws zzsa {
        try {
            return ((zztd) this.f44690EcrQTnpuWeU).m40913jtfZsNJMlC(zzreVar);
        } catch (zzrb e) {
            zzsa zzsaVar = new zzsa(0, zzreVar.f44453EcrQTnpuWeUzy, zzreVar.f44455ixm, zzreVar.f44457zyhKqkFVOX, zzreVar.f44460oBRSAaY, this.f44721zyhKq.m40941jtfZsNJMlC(), false, e);
            zzsb zzsbVar = this.f44685DjtfZs;
            if (zzsbVar == null) {
                throw zzsaVar;
            }
            zzsbVar.mo40763zyhKqkFVOX(zzsaVar);
            throw zzsaVar;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ zztl m40961EcrQTnpuWeU() {
        return this.f44721zyhKq;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ void m40962VOXoBRSAa() {
        zzsb zzsbVar = this.f44685DjtfZs;
        if (zzsbVar != null) {
            ((zztw) zzsbVar).f44736zyhKqkFVOX.m40124zyhK();
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m40963LdHgwGPDjtfZ() {
        if (m40970Cixm()) {
            this.f44726OXoBRSAaYbL.mo40683Cixm(this.f44686lCixm);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final void mo40771XoBRSAaYbLdHgw() {
        if (m40970Cixm()) {
            this.f44722AaYbLdHgwGPDjtfZ = 0L;
            this.f44734hKqkFVOX = 0L;
            this.f44714EcrQTnpuWeUz = 0L;
            this.f44695VOXoBRSAa = 0L;
            this.f44705x6428a58a = false;
            this.f44697RSAaY = 0;
            this.f44700lCixm = new zztp(this.f44724xm, 0L, 0L, null);
            this.f44699zyhKqkFVO = 0L;
            this.f44712ixm = null;
            this.f44725qkFVOXoBRSAaY.clear();
            this.f44702ZsNJMlCixm = null;
            this.f44694EcrQTnpuWeU = 0;
            this.f44711Cixm = null;
            this.f44701eUzyhK = false;
            this.f44698XoBRSAaYbLdHgw = false;
            this.f44706OXoBRSAa = false;
            this.f44713ixm.m41014EcrQTnpuWeU();
            m40971sNJMlCixm();
            this.f44716puWeUzyhK = null;
            zztl zztlVar = this.f44709qkFVOXoB;
            if (zztlVar != null) {
                this.f44721zyhKq = zztlVar;
                this.f44709qkFVOXoB = null;
            }
            f44683YbLdHgwG.incrementAndGet();
            this.f44726OXoBRSAaYbL.mo40678ixm();
            this.f44726OXoBRSAaYbL = null;
        }
        this.f44688fZsNJMl.m40950ixm();
        this.f44692lCixm.m40950ixm();
        this.f44720ixm = 0L;
        this.f44732Cixm = 0L;
        Handler handler = this.f44696LdHgwGPDjtfZ;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ zzti m40964zyhKqkFVO() {
        return this.f44716puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo40772lCixm(float f) {
        if (this.f44686lCixm != f) {
            this.f44686lCixm = f;
            m40963LdHgwGPDjtfZ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final void mo40773eUzyhK() {
        mo40771XoBRSAaYbLdHgw();
        zzgwm zzgwmVar = this.f44723jtfZsNJMlC;
        int size = zzgwmVar.size();
        for (int i = 0; i < size; i++) {
            ((zzco) zzgwmVar.get(i)).mo32943puWeUzyhK();
        }
        this.f44687RSAaYb.mo32943puWeUzyhK();
        this.f44728oBRSAaY.mo32943puWeUzyhK();
        zzck zzckVar = this.f44708RSAaYbLdHgwGP;
        if (zzckVar != null) {
            zzckVar.m32632puWeUzyhK();
        }
        this.f44715YbLdHgw = false;
        this.f44730Cixm = false;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final zzqy m40965SAaYbLdH(zzv zzvVar, int i) {
        zzqx zzqxVar = new zzqx(zzvVar);
        zzqxVar.m40693zyhKqkFVOX(this.f44704DjtfZsNJMl);
        zzqxVar.m40687EcrQTnpuWeUzy(this.f44710sNJMlCixm);
        zzqxVar.m40691ixm(this.f44691OXoBRS);
        zzqxVar.m40697oBRSAaY(-1);
        zzqxVar.m40688RSAaYb(this.f44693zyhKq);
        return new zzqy(zzqxVar, null);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ zzsb m40966ZsNJMlCixm() {
        return this.f44685DjtfZs;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo40774sNJMlCixm(zzav zzavVar) {
        float f = zzavVar.f28482zyhKqkFVOX;
        String str = zzfl.f39469zyhKqkFVOX;
        zzav zzavVar2 = new zzav(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzavVar.f28480EcrQTnpuWeUzy, 8.0f)));
        this.f44724xm = zzavVar2;
        m40973YbLdHgwG(zzavVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo40775DjtfZsNJMl(boolean z) {
        this.f44703sNJMlCixm = z;
        m40973YbLdHgwG(this.f44724xm);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x017e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0182  */
    /* JADX WARN: Code duplicated, block: B:58:0x0186  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x018e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01af  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01da  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:76:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0213  */
    /* JADX WARN: Code duplicated, block: B:78:0x021b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0222  */
    /* JADX WARN: Code duplicated, block: B:80:0x0229  */
    /* JADX WARN: Code duplicated, block: B:85:0x024f  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0059 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m40967x6428a58a(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        zzgtj.m37382lCixm(this.f44711Cixm == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f44721zyhKq.m40943oBRSAaY()) {
                int iM35716Cixm = (int) zzfl.m35716Cixm(zzfl.m35679zyhKq(20L), this.f44721zyhKq.m40935fZsNJMl().f44453EcrQTnpuWeUzy);
                long jM40976MlCixm = m40976MlCixm();
                long j = iM35716Cixm;
                if (jM40976MlCixm < j) {
                    int i10 = this.f44721zyhKq.m40935fZsNJMl().f44457zyhKqkFVOX;
                    int iM40936lCixm = this.f44721zyhKq.m40936lCixm();
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i11 = (int) jM40976MlCixm;
                    while (byteBuffer.hasRemaining() && i11 < iM35716Cixm) {
                        if (i10 != 2) {
                            if (i10 == 3) {
                                i3 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                            } else if (i10 != 4) {
                                if (i10 != 21) {
                                    if (i10 == 22) {
                                        int i12 = byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                        int i13 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
                                        int i14 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                                        i8 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                                        i9 = i12 | i13 | i14;
                                    } else if (i10 == 268435456) {
                                        i = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                                        i2 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                                    } else if (i10 == 1342177280) {
                                        i5 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                                        i6 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                                        i7 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
                                    } else if (i10 == 1610612736) {
                                        int i15 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                                        int i16 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                                        int i17 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
                                        i8 = byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                        i9 = i17 | i15 | i16;
                                    } else {
                                        if (i10 != 1879048192) {
                                            throw new IllegalStateException();
                                        }
                                        double dM35692OXoBRSAa = zzfl.m35692OXoBRSAa(byteBuffer.getDouble(), -1.0d, 1.0d);
                                        i3 = (int) (dM35692OXoBRSAa < 0.0d ? (-dM35692OXoBRSAa) * (-2.147483648E9d) : dM35692OXoBRSAa * 2.147483647E9d);
                                    }
                                    i3 = i9 | i8;
                                } else {
                                    i5 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
                                    i6 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                                    i7 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                                }
                                i3 = i5 | i6 | i7;
                            } else {
                                float fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                i3 = (int) (fMax < 0.0f ? (-fMax) * (-2.1474836E9f) : fMax * 2.1474836E9f);
                            }
                            i4 = (int) ((((long) i3) * ((long) i11)) / j);
                            if (i10 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i10 != 3) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i10 != 4) {
                                if (i10 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i10 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i10 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i10 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else if (i10 != 1610612736) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                } else {
                                    if (i10 == 1879048192) {
                                        throw new IllegalStateException();
                                    }
                                    if (i4 < 0) {
                                        byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                                    } else {
                                        byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                                    }
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + iM40936lCixm) {
                                i11++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
                            i2 = (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
                        }
                        i3 = i2 | i;
                        i4 = (int) ((((long) i3) * ((long) i11)) / j);
                        if (i10 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i10 != 3) {
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i10 != 4) {
                            if (i10 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i10 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i10 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i10 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else if (i10 != 1610612736) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            } else {
                                if (i10 == 1879048192) {
                                    throw new IllegalStateException();
                                }
                                if (i4 < 0) {
                                    byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                                }
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + iM40936lCixm) {
                            i11++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.f44711Cixm = byteBuffer2;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final /* synthetic */ zzqv m40968OXoBRSAa() {
        return this.f44726OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m40969YbLdHgwGPDjtfZsN(long j) throws zzsd {
        m40977ixm(j);
        if (this.f44711Cixm != null) {
            return;
        }
        if (!this.f44708RSAaYbLdHgwGP.m32631ixm()) {
            ByteBuffer byteBuffer = this.f44702ZsNJMlCixm;
            if (byteBuffer != null) {
                m40967x6428a58a(byteBuffer);
                m40977ixm(j);
                return;
            }
            return;
        }
        while (!this.f44708RSAaYbLdHgwGP.m32635qkFVOXoBRSAaY()) {
            do {
                ByteBuffer byteBufferM32636oBRSAaY = this.f44708RSAaYbLdHgwGP.m32636oBRSAaY();
                if (byteBufferM32636oBRSAaY.hasRemaining()) {
                    m40967x6428a58a(byteBufferM32636oBRSAaY);
                    m40977ixm(j);
                } else {
                    ByteBuffer byteBuffer2 = this.f44702ZsNJMlCixm;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f44708RSAaYbLdHgwGP.m32628RSAaYb(this.f44702ZsNJMlCixm);
                    }
                }
            } while (this.f44711Cixm == null);
            return;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzqh mo40776RSAaYbLdHgwGP() {
        zzrf zzrfVar = this.f44690EcrQTnpuWeU;
        if (zzrfVar instanceof zztd) {
            return ((zztd) zzrfVar).m40914qkFVOXoBRSAaY();
        }
        return null;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final boolean m40970Cixm() {
        return this.f44726OXoBRSAaYbL != null;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo40777qkFVOXoB() {
        if (m40970Cixm()) {
            return this.f44698XoBRSAaYbLdHgw && !mo40785zyhKq();
        }
        return true;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m40971sNJMlCixm() {
        zzck zzckVarM40940YbLdHgwGPDjtfZsN = this.f44721zyhKq.m40940YbLdHgwGPDjtfZsN();
        this.f44708RSAaYbLdHgwGP = zzckVarM40940YbLdHgwGPDjtfZsN;
        zzckVarM40940YbLdHgwGPDjtfZsN.m32627EcrQTnpuWeUzy(zzcm.f32151EcrQTnpuWeUzy);
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final void mo40778Cixm() {
        this.f44690EcrQTnpuWeU.mo40727ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo40779ixm(zzqf zzqfVar) {
        this.f44718YbLdHgwGPDjtfZsN = zzqfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo40780ixm(zzrx zzrxVar) throws zzrz {
        int i;
        zzv zzvVarM40858RSAaYbLdHgwGP;
        zzck zzckVar;
        int iM35711qkFVOXoBRSAaY;
        if (this.f44727zyhKqkFVOX == null && this.f44717zyhKqkFVOX != null) {
            zzrc zzrcVar = new zzrc() { // from class: com.google.android.gms.internal.ads.zztn
                @Override // com.google.android.gms.internal.ads.zzrc
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo40709zyhKqkFVOX() {
                    this.f44674zyhKqkFVOX.m40962VOXoBRSAa();
                }
            };
            this.f44727zyhKqkFVOX = zzrcVar;
            this.f44690EcrQTnpuWeU.mo40728zyhKqkFVOX(zzrcVar);
        }
        zzv zzvVar = zzrxVar.f44500zyhKqkFVOX;
        if ("audio/raw".equals(zzvVar.f44838EcrQTnpuWeU)) {
            int i2 = zzvVar.f44844XoBRSAaYbLdHgw;
            zzgtj.m37387zyhKqkFVOX(zzfl.m35673RSAaYb(i2));
            int i3 = zzvVar.f44841EcrQTnpuWeU;
            int iM35711qkFVOXoBRSAaY2 = zzfl.m35711qkFVOXoBRSAaY(i2) * i3;
            zzgwj zzgwjVar = new zzgwj();
            zzgwjVar.m37548lCixm(this.f44723jtfZsNJMlC);
            zzgwjVar.m37550qkFVOXoBRSAaY(this.f44687RSAaYb);
            zzgwjVar.m37549puWeUzyhK(this.f44733tfZsNJMlCixm.m40947zyhKqkFVOX());
            zzck zzckVar2 = new zzck(zzgwjVar.m37547fZsNJMl());
            if (zzckVar2.equals(this.f44708RSAaYbLdHgwGP)) {
                zzckVar2 = this.f44708RSAaYbLdHgwGP;
            }
            this.f44713ixm.m41015RSAaYbLdHgwGP(zzvVar.f44847eUzyhK, zzvVar.f44851OXoBRSAa);
            this.f44684EcrQTnpuWeUzy.m40927RSAaYbLdHgwGP(zzrxVar.f44499ixm);
            try {
                zzcl zzclVarM32633zyhKqkFVOX = zzckVar2.m32633zyhKqkFVOX(new zzcl(zzvVar.f44854Cixm, i3, i2));
                zzt zztVarM41078zyhKqkFVOX = zzvVar.m41078zyhKqkFVOX();
                int i4 = zzclVarM32633zyhKqkFVOX.f31999ixm;
                zztVarM41078zyhKqkFVOX.m40839lCixm(i4);
                zztVarM41078zyhKqkFVOX.m40871puWeUzyhK(zzclVarM32633zyhKqkFVOX.f32000zyhKqkFVOX);
                int i5 = zzclVarM32633zyhKqkFVOX.f31997EcrQTnpuWeUzy;
                zztVarM41078zyhKqkFVOX.m40884qkFVOXoBRSAaY(i5);
                i = iM35711qkFVOXoBRSAaY2;
                zzckVar = zzckVar2;
                zzvVarM40858RSAaYbLdHgwGP = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
                iM35711qkFVOXoBRSAaY = zzfl.m35711qkFVOXoBRSAaY(i4) * i5;
            } catch (zzcn e) {
                throw new zzrz(e, zzvVar);
            }
        } else {
            i = -1;
            zzvVarM40858RSAaYbLdHgwGP = zzvVar;
            zzckVar = new zzck(zzgwm.m37552EcrQTnpuWeU());
            iM35711qkFVOXoBRSAaY = -1;
        }
        zzqy zzqyVarM40965SAaYbLdH = m40965SAaYbLdH(zzvVarM40858RSAaYbLdHgwGP, -1);
        try {
            zzre zzreVarMo40725EcrQTnpuWeUzy = this.f44690EcrQTnpuWeU.mo40725EcrQTnpuWeUzy(zzqyVarM40965SAaYbLdH);
            if (zzreVarMo40725EcrQTnpuWeUzy.f44457zyhKqkFVOX == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(false).length() + 36);
                sb.append("Invalid output encoding (isOffload=");
                sb.append(false);
                sb.append(")");
                throw new zzrz(sb.toString(), zzqyVarM40965SAaYbLdH.f44432zyhKqkFVOX);
            }
            if (zzreVarMo40725EcrQTnpuWeUzy.f44455ixm == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 42);
                sb2.append("Invalid output channel config (isOffload=");
                sb2.append(false);
                sb2.append(")");
                throw new zzrz(sb2.toString(), zzqyVarM40965SAaYbLdH.f44432zyhKqkFVOX);
            }
            this.f44730Cixm = false;
            zztl zztlVar = new zztl(zzvVar, zzvVarM40858RSAaYbLdHgwGP, i, iM35711qkFVOXoBRSAaY, zzreVarMo40725EcrQTnpuWeUzy, zzckVar, null);
            if (m40970Cixm()) {
                this.f44709qkFVOXoB = zztlVar;
            } else {
                this.f44721zyhKq = zztlVar;
            }
        } catch (zzqw e2) {
            throw new zzrz(e2, zzvVar);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ void m40972EcrQTnpuWeUz() {
        if (this.f44732Cixm >= 300000) {
            ((zztw) this.f44685DjtfZs).f44736zyhKqkFVOX.m40998qkFVOXoBRS(true);
            this.f44732Cixm = 0L;
        }
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m40973YbLdHgwG(zzav zzavVar) {
        zztp zztpVar = new zztp(zzavVar, -9223372036854775807L, -9223372036854775807L, null);
        if (m40970Cixm()) {
            this.f44712ixm = zztpVar;
        } else {
            this.f44700lCixm = zztpVar;
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final /* synthetic */ boolean m40974YbLdHgw() {
        return this.f44701eUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo40781puWeUzyhK() {
        this.f44719LdHgwGPDjtfZsNJM = true;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo40782zyhKqkFVOX(zzv zzvVar) {
        boolean z;
        int i = zzvVar.f44844XoBRSAaYbLdHgw;
        if (!zzfl.m35673RSAaYb(i) || i == 2) {
            z = false;
        } else {
            zzt zztVarM41078zyhKqkFVOX = zzvVar.m41078zyhKqkFVOX();
            zztVarM41078zyhKqkFVOX.m40839lCixm(2);
            zzvVar = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
            z = true;
        }
        int i2 = this.f44690EcrQTnpuWeU.mo40729oBRSAaY(m40965SAaYbLdH(zzvVar, -1)).f44442RSAaYb;
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m40975zyhK() {
        if (this.f44701eUzyhK) {
            return;
        }
        this.f44701eUzyhK = true;
        if (this.f44726OXoBRSAaYbL.mo40686oBRSAaY()) {
            this.f44706OXoBRSAa = false;
        }
        this.f44726OXoBRSAaYbL.mo40685qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo40783YbLdHgwGPDjtfZsN() {
        this.f44715YbLdHgw = true;
        if (m40970Cixm()) {
            this.f44726OXoBRSAaYbL.mo40680zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo40784LdHgwGPDjtfZsNJM() {
        this.f44715YbLdHgw = false;
        if (m40970Cixm()) {
            this.f44726OXoBRSAaYbL.mo40672EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final long m40976MlCixm() {
        if (!this.f44721zyhKq.m40943oBRSAaY()) {
            return this.f44695VOXoBRSAa;
        }
        long j = this.f44714EcrQTnpuWeUz;
        long jM40936lCixm = this.f44721zyhKq.m40936lCixm();
        String str = zzfl.f39469zyhKqkFVOX;
        return ((j + jM40936lCixm) - 1) / jM40936lCixm;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m40977ixm(long j) throws zzsd {
        zzsb zzsbVar;
        if (this.f44711Cixm == null || this.f44688fZsNJMl.m40949EcrQTnpuWeUzy()) {
            return;
        }
        int iRemaining = this.f44711Cixm.remaining();
        boolean z = true;
        try {
            boolean zMo40673DjtfZs = this.f44726OXoBRSAaYbL.mo40673DjtfZs(this.f44711Cixm, this.f44694EcrQTnpuWeU, j);
            this.f44707YbLdHgwGPDjtfZsN = SystemClock.elapsedRealtime();
            this.f44688fZsNJMl.m40950ixm();
            if (this.f44726OXoBRSAaYbL.mo40686oBRSAaY()) {
                if (this.f44695VOXoBRSAa > 0) {
                    this.f44705x6428a58a = false;
                }
                if (this.f44715YbLdHgw && (zzsbVar = this.f44685DjtfZs) != null && !zMo40673DjtfZs) {
                }
            }
            if (this.f44721zyhKq.m40943oBRSAaY()) {
                this.f44714EcrQTnpuWeUz += (long) (iRemaining - this.f44711Cixm.remaining());
            }
            if (zMo40673DjtfZs) {
                if (!this.f44721zyhKq.m40943oBRSAaY()) {
                    zzgtj.m37382lCixm(this.f44711Cixm == this.f44702ZsNJMlCixm);
                    this.f44695VOXoBRSAa += ((long) this.f44697RSAaY) * ((long) this.f44694EcrQTnpuWeU);
                }
                this.f44711Cixm = null;
            }
        } catch (zzqu e) {
            boolean z2 = e.f44421EcrQTnpuWeUz;
            if (!z2) {
                z = false;
            } else if (m40976MlCixm() <= 0) {
                if (this.f44726OXoBRSAaYbL.mo40686oBRSAaY()) {
                    m40980Cixm();
                } else {
                    z = false;
                }
            }
            zzsd zzsdVar = new zzsd(e.f44422hKqkFVOX, this.f44721zyhKq.m40941jtfZsNJMlC(), z);
            zzsb zzsbVar2 = this.f44685DjtfZs;
            if (zzsbVar2 != null) {
                zzsbVar2.mo40763zyhKqkFVOX(zzsdVar);
            }
            if (z2) {
                throw zzsdVar;
            }
            this.f44688fZsNJMl.m40951zyhKqkFVOX(zzsdVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo40785zyhKq() {
        if (!m40970Cixm()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.f44726OXoBRSAaYbL.mo40686oBRSAaY() && this.f44706OXoBRSAa) {
            return false;
        }
        long jM40976MlCixm = m40976MlCixm();
        long jMo40675fZsNJMl = this.f44726OXoBRSAaYbL.mo40675fZsNJMl();
        zzqv zzqvVar = this.f44726OXoBRSAaYbL;
        zzqvVar.getClass();
        return jM40976MlCixm > zzfl.m35716Cixm(jMo40675fZsNJMl, zzqvVar.mo40681YbLdHgwGPDjtfZsN());
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo40786AaYbLdHgwGPDjtfZ(zze zzeVar) {
        if (this.f44729VOXoBRSAaYb.equals(zzeVar)) {
            return;
        }
        if (this.f44726OXoBRSAaYbL != null) {
            int i = this.f44729VOXoBRSAaYb.f36854zyhKqkFVOX;
        }
        this.f44729VOXoBRSAaYb = zzeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo40787jtfZsNJMlC(zzv zzvVar) {
        return mo40782zyhKqkFVOX(zzvVar) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo40788xm(AudioDeviceInfo audioDeviceInfo) {
        this.f44710sNJMlCixm = audioDeviceInfo;
        zzqv zzqvVar = this.f44726OXoBRSAaYbL;
        if (zzqvVar != null) {
            zzqvVar.mo40682zyhKq(audioDeviceInfo);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo40789qkFVOXoBRSAaY(zzsb zzsbVar) {
        this.f44685DjtfZs = zzsbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final zzav mo40790OXoBRSAaYbL() {
        return this.f44724xm;
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo40791zyhKqkFVOX(zzdo zzdoVar) {
        this.f44690EcrQTnpuWeU.mo40726RSAaYb(zzdoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo40792oBRSAaY(int i) {
        int i2 = this.f44693zyhKq;
        int iM40952Cixm = m40952Cixm(i);
        if (i2 == iM40952Cixm) {
            return;
        }
        this.f44693zyhKq = iM40952Cixm;
        m40981tfZsNJMlCixm();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final /* synthetic */ long m40978VOXoBRSAaYb() {
        return this.f44707YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean m40979Cixm() throws zzsd {
        if (!this.f44708RSAaYbLdHgwGP.m32631ixm()) {
            m40977ixm(Long.MIN_VALUE);
            return this.f44711Cixm == null;
        }
        this.f44708RSAaYbLdHgwGP.m32634jtfZsNJMlC();
        m40969YbLdHgwGPDjtfZsN(Long.MIN_VALUE);
        if (!this.f44708RSAaYbLdHgwGP.m32635qkFVOXoBRSAaY()) {
            return false;
        }
        ByteBuffer byteBuffer = this.f44711Cixm;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m40980Cixm() {
        this.f44721zyhKq.m40935fZsNJMl();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m40981tfZsNJMlCixm() {
        if (this.f44721zyhKq != null) {
            zztl zztlVar = this.f44709qkFVOXoB;
            if (zztlVar != null) {
                this.f44721zyhKq = zztlVar;
                this.f44709qkFVOXoB = null;
            }
            try {
                this.f44721zyhKq = new zztl(this.f44721zyhKq.m40941jtfZsNJMlC(), this.f44721zyhKq.m40942qkFVOXoBRSAaY(), this.f44721zyhKq.m40938puWeUzyhK(), this.f44721zyhKq.m40936lCixm(), this.f44690EcrQTnpuWeU.mo40725EcrQTnpuWeUzy(m40965SAaYbLdH(this.f44721zyhKq.m40942qkFVOXoBRSAaY(), -1)), this.f44721zyhKq.m40940YbLdHgwGPDjtfZsN(), null);
            } catch (zzqw e) {
                throw new IllegalStateException(new zzrz(e, this.f44721zyhKq.m40941jtfZsNJMlC()));
            }
        }
        mo40771XoBRSAaYbLdHgw();
    }

    @Override // com.google.android.gms.internal.ads.zzse
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D */
    public final long mo40793oBRSAaYbLdHgwGPD(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (!m40970Cixm() || this.f44731jtfZsNJMlC) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.f44726OXoBRSAaYbL.mo40675fZsNJMl(), this.f44721zyhKq.m40937ixm(m40976MlCixm()));
        while (true) {
            arrayDeque = this.f44725qkFVOXoBRSAaY;
            if (arrayDeque.isEmpty() || jMin < ((zztp) arrayDeque.getFirst()).f44678ixm) {
                break;
            }
            this.f44700lCixm = (zztp) arrayDeque.remove();
        }
        zztp zztpVar = this.f44700lCixm;
        long j2 = jMin - zztpVar.f44678ixm;
        long jM35718Cixm = zzfl.m35718Cixm(j2, zztpVar.f44679zyhKqkFVOX.f28482zyhKqkFVOX);
        if (arrayDeque.isEmpty()) {
            long jM40945RSAaYb = this.f44733tfZsNJMlCixm.m40945RSAaYb(j2);
            zztp zztpVar2 = this.f44700lCixm;
            j = zztpVar2.f44676EcrQTnpuWeUzy + jM40945RSAaYb;
            zztpVar2.f44677RSAaYb = jM40945RSAaYb - jM35718Cixm;
        } else {
            zztp zztpVar3 = this.f44700lCixm;
            j = zztpVar3.f44676EcrQTnpuWeUzy + jM35718Cixm + zztpVar3.f44677RSAaYb;
        }
        long jM40948oBRSAaY = this.f44733tfZsNJMlCixm.m40948oBRSAaY();
        long jM40937ixm = j + this.f44721zyhKq.m40937ixm(jM40948oBRSAaY);
        long j3 = this.f44720ixm;
        if (jM40948oBRSAaY > j3) {
            long jM40937ixm2 = this.f44721zyhKq.m40937ixm(jM40948oBRSAaY - j3);
            this.f44720ixm = jM40948oBRSAaY;
            this.f44732Cixm += jM40937ixm2;
            if (this.f44696LdHgwGPDjtfZ == null) {
                this.f44696LdHgwGPDjtfZ = new Handler(Looper.myLooper());
            }
            this.f44696LdHgwGPDjtfZ.removeCallbacksAndMessages(null);
            this.f44696LdHgwGPDjtfZ.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzto
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44675hKqkFVOX.m40972EcrQTnpuWeUz();
                }
            }, 100L);
        }
        return jM40937ixm;
    }
}
