package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
final class zzlh extends zzf implements zzjv {

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final /* synthetic */ int f43928MlCixm = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzabi f43929EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f43930vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzlu f43931DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f43932lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzds f43933RSAaYb = new zzds(zzdo.f35818zyhKqkFVOX);

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public long f43934;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzdz f43935fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public Surface f43936xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final List f43937EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Object f43938OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzabh f43939lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public zzd f43940zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f43941EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdm f43942VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f43943LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfc f43944RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public zzni f43945XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzjx f43946zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final zzdo f43947lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public zzju f43948eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f43949ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final zzlc f43950sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Looper f43951DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f43952x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public zzax f43953OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public float f43954YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzbd f43955RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public zzzf f43956Cixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzef f43957qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public zzeu f43958sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zznh f43959Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzabq f43960ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzax f43961ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f43962EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public zzms f43963YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public zzan f43964YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzna[] f43965puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzls f43966YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzlg f43967LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f43968ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final CopyOnWriteArraySet f43969zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zzfr f43970AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbb f43971jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzkd f43972xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzna[] f43973qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zznm f43974OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean f43975zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f43976oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f43977VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f43978Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzjx f43979jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f43980Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public zzan f43981tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzfs f43982hKqkFVOX;

    public zzlh(zzjt zzjtVar, zzbb zzbbVar) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zzfl.f39469zyhKqkFVOX;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + 1);
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [AndroidXMedia3/1.10.0-rc02] [");
            sb.append(str);
            sb.append("]");
            zzeg.m34736EcrQTnpuWeUzy("ExoPlayerImpl", sb.toString());
            this.f43976oBRSAaY = zzjtVar.f43864zyhKqkFVOX.getApplicationContext();
            this.f43974OXoBRSAaYbL = (zznm) zzjtVar.f43863puWeUzyhK.apply(zzjtVar.f43849EcrQTnpuWeUzy);
            this.f43980Cixm = zzjtVar.f43852fZsNJMl;
            this.f43940zyhKq = zzjtVar.f43865YbLdHgwGPDjtfZsN;
            this.f43977VOXoBRSAaYb = zzjtVar.f43850DjtfZs;
            this.f43978Cixm = false;
            this.f43962EcrQTnpuWeUz = zzjtVar.f43872zyhKqkFVOX;
            zzkd zzkdVar = new zzkd(this, null);
            this.f43972xm = zzkdVar;
            this.f43950sNJMlCixm = new zzlc(null);
            zzna[] zznaVarArrMo32626zyhKqkFVOX = ((zznf) zzjtVar.f43861ixm.mo29184zyhKqkFVOX()).mo32626zyhKqkFVOX(new Handler(zzjtVar.f43854lCixm), zzkdVar, zzkdVar, zzkdVar, zzkdVar);
            this.f43973qkFVOXoBRSAaY = zznaVarArrMo32626zyhKqkFVOX;
            int length = zznaVarArrMo32626zyhKqkFVOX.length;
            this.f43965puWeUzyhK = new zzna[2];
            int i = 0;
            while (true) {
                zzna[] zznaVarArr = this.f43965puWeUzyhK;
                int length2 = zznaVarArr.length;
                if (i >= 2) {
                    break;
                }
                zzna zznaVar = this.f43973qkFVOXoBRSAaY[i];
                zznaVarArr[i] = null;
                i++;
            }
            zzabh zzabhVar = (zzabh) zzjtVar.f43873oBRSAaY.mo29184zyhKqkFVOX();
            this.f43939lCixm = zzabhVar;
            zzabq zzabqVar = (zzabq) zzjtVar.f43870qkFVOXoBRSAaY.mo29184zyhKqkFVOX();
            this.f43960ixm = zzabqVar;
            this.f43975zyhKqkFVOX = zzjtVar.f43859qkFVOXoB;
            this.f43945XoBRSAaYbLdHgw = zzjtVar.f43866zyhKq;
            this.f43959Cixm = zzjtVar.f43858RSAaYbLdHgwGP;
            Looper looper = zzjtVar.f43854lCixm;
            this.f43951DjtfZsNJMl = looper;
            zzdo zzdoVar = zzjtVar.f43849EcrQTnpuWeUzy;
            this.f43947lCixm = zzdoVar;
            this.f43971jtfZsNJMlC = zzbbVar;
            this.f43957qkFVOXoB = new zzef(looper, zzdoVar, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlb
                @Override // com.google.android.gms.internal.ads.zzeb
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo34529zyhKqkFVOX(Object obj, zzs zzsVar) {
                    this.f43920zyhKqkFVOX.m40228sNJMlCixm((zzaz) obj, zzsVar);
                }
            });
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.f43969zyhKq = copyOnWriteArraySet;
            this.f43937EcrQTnpuWeU = new ArrayList();
            this.f43956Cixm = new zzzf(0);
            this.f43948eUzyhK = zzju.f43875EcrQTnpuWeUzy;
            int length3 = this.f43973qkFVOXoBRSAaY.length;
            zzabi zzabiVar = new zzabi(new zznd[2], new zzaba[2], zzbn.f30690EcrQTnpuWeUzy, null);
            this.f43929EcrQTnpuWeUzy = zzabiVar;
            this.f43955RSAaYbLdHgwGP = new zzbd();
            zzaw zzawVar = new zzaw();
            zzawVar.m30246ixm(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzabhVar.mo28937ixm();
            zzawVar.m30244EcrQTnpuWeUzy(29, true);
            zzawVar.m30244EcrQTnpuWeUzy(23, false);
            zzawVar.m30244EcrQTnpuWeUzy(25, false);
            zzawVar.m30244EcrQTnpuWeUzy(33, false);
            zzawVar.m30244EcrQTnpuWeUzy(26, false);
            zzawVar.m30244EcrQTnpuWeUzy(34, false);
            zzax zzaxVarM30248oBRSAaY = zzawVar.m30248oBRSAaY();
            this.f43961ixm = zzaxVarM30248oBRSAaY;
            zzaw zzawVar2 = new zzaw();
            zzawVar2.m30245RSAaYb(zzaxVarM30248oBRSAaY);
            zzawVar2.m30247zyhKqkFVOX(4);
            zzawVar2.m30247zyhKqkFVOX(10);
            this.f43953OXoBRSAa = zzawVar2.m30248oBRSAaY();
            this.f43935fZsNJMl = zzdoVar.mo33867ixm(looper, null);
            zzls zzlsVar = new zzls() { // from class: com.google.android.gms.internal.ads.zzke
                @Override // com.google.android.gms.internal.ads.zzls
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final /* synthetic */ void mo40206zyhKqkFVOX(zzlr zzlrVar) {
                    this.f43890zyhKqkFVOX.m40242AaYbLdHgwGPDjtfZ(zzlrVar);
                }
            };
            this.f43966YbLdHgwGPDjtfZsN = zzlsVar;
            this.f43963YbLdHgwG = zzms.m40445zyhKqkFVOX(zzabiVar);
            this.f43974OXoBRSAaYbL.mo40551OXoBRSAaYbL(zzbbVar, looper);
            final zzqf zzqfVar = new zzqf(zzjtVar.f43867AaYbLdHgwGPDjtfZ);
            zzlu zzluVar = new zzlu(this.f43976oBRSAaY, this.f43973qkFVOXoBRSAaY, this.f43965puWeUzyhK, zzabhVar, zzabiVar, (zzly) zzjtVar.f43868jtfZsNJMlC.mo29184zyhKqkFVOX(), zzabqVar, 0, false, this.f43974OXoBRSAaYbL, this.f43945XoBRSAaYbLdHgw, zzjtVar.f43862EcrQTnpuWeUz, zzjtVar.f43853EcrQTnpuWeU, false, false, looper, zzdoVar, zzlsVar, zzqfVar, null, this.f43948eUzyhK, this.f43950sNJMlCixm, zzjtVar.f43874hKqkFVOX);
            this.f43931DjtfZs = zzluVar;
            Looper looperM40331bLdHgwGPDjtfZs = zzluVar.m40331bLdHgwGPDjtfZs();
            this.f43954YbLdHgwGPDjtfZsN = 1.0f;
            zzan zzanVar = zzan.f27542RSAaY;
            this.f43964YbLdHgw = zzanVar;
            this.f43981tfZsNJMlCixm = zzanVar;
            this.f43930vIEcrQTnpuWeU = -1;
            zzgyg zzgygVar = zzcz.f35211zyhKqkFVOX;
            this.f43952x6428a58a = true;
            mo30715YbLdHgw(this.f43974OXoBRSAaYbL);
            zzabqVar.mo28978EcrQTnpuWeUzy(new Handler(looper), this.f43974OXoBRSAaYbL);
            copyOnWriteArraySet.add(this.f43972xm);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31) {
                final Context context = this.f43976oBRSAaY;
                final boolean z = zzjtVar.f43869xm;
                zzdoVar.mo33867ixm(zzluVar.m40331bLdHgwGPDjtfZs(), null).mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzjw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzqb zzqbVarM40614ixm = zzqb.m40614ixm(context);
                        if (zzqbVarM40614ixm == null) {
                            zzeg.m34738ixm("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z) {
                            this.mo40187ixm(zzqbVarM40614ixm);
                        }
                        zzqfVar.m40630EcrQTnpuWeUzy(zzqbVarM40614ixm.m40621lCixm());
                    }
                });
            }
            zzdm zzdmVar = new zzdm(0, looperM40331bLdHgwGPDjtfZs, looper, zzdoVar, new zzdl() { // from class: com.google.android.gms.internal.ads.zzkp
                @Override // com.google.android.gms.internal.ads.zzdl
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo33783zyhKqkFVOX(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    this.f43901zyhKqkFVOX.m40235EcrQTnpuWeUz(((Integer) obj).intValue(), iIntValue);
                }
            });
            this.f43942VOXoBRSAa = zzdmVar;
            zzdmVar.m33801RSAaYb(new Runnable() { // from class: com.google.android.gms.internal.ads.zzku
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f43908hKqkFVOX.m40224RSAaY();
                }
            });
            new zzbz(zzjtVar.f43864zyhKqkFVOX, looperM40331bLdHgwGPDjtfZs, zzjtVar.f43854lCixm, this.f43972xm, zzdoVar);
            boolean z2 = (zzjtVar.f43857DjtfZsNJMl == Integer.MAX_VALUE || zzjtVar.f43860ixm == Integer.MAX_VALUE) ? false : true;
            zzfr zzfrVar = new zzfr(zzjtVar.f43864zyhKqkFVOX, looperM40331bLdHgwGPDjtfZs, zzdoVar);
            this.f43970AaYbLdHgwGPDjtfZ = zzfrVar;
            zzfrVar.m36092zyhKqkFVOX(z2);
            this.f43982hKqkFVOX = new zzfs(zzjtVar.f43864zyhKqkFVOX, looperM40331bLdHgwGPDjtfZs, zzdoVar);
            int i3 = zzm.f44077zyhKqkFVOX;
            zzbv zzbvVar = zzbv.f30956RSAaYb;
            this.f43958sNJMlCixm = zzeu.f38304ixm;
            this.f43967LdHgwGPDjtfZsNJM = i2 >= 34 ? new zzlg(this, zzjtVar.f43864zyhKqkFVOX, null) : null;
            this.f43979jtfZsNJMlC = new zzjx(this, 1, null);
            this.f43946zyhKqkFVO = new zzjx(this, 2, null);
            this.f43944RSAaY = new zzfc(this, this.f43972xm, zzdoVar, zzjtVar.f43871OXoBRSAaYbL, zzjtVar.f43857DjtfZsNJMl, zzjtVar.f43860ixm, zzjtVar.f43855lCixm);
            zzluVar.m40319sNJMlC(this.f43959Cixm);
            zzluVar.m40337oBRSAaYbLdHgwGPD(this.f43940zyhKq, false);
            m40232HgwGPDjtf(1, 3, this.f43940zyhKq);
            m40232HgwGPDjtf(2, 4, Integer.valueOf(this.f43977VOXoBRSAaYb));
            m40232HgwGPDjtf(2, 5, 0);
            m40232HgwGPDjtf(1, 9, Boolean.valueOf(this.f43978Cixm));
            m40232HgwGPDjtf(6, 8, this.f43950sNJMlCixm);
            m40232HgwGPDjtf(-1, 16, Integer.valueOf(this.f43980Cixm));
        } finally {
            this.f43933RSAaYb.m34174zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static long m40211EcrQTnpuW(zzms zzmsVar) {
        zzbe zzbeVar = new zzbe();
        zzbd zzbdVar = new zzbd();
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        zzbfVar.mo30948RSAaYbLdHgwGP(zzmsVar.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX, zzbdVar);
        long j = zzmsVar.f44185ixm;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = zzbfVar.mo30788EcrQTnpuWeUzy(zzbdVar.f29110ixm, zzbeVar, 0L).f29155YbLdHgwGPDjtfZsN;
        return 0L;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static zzms m40212jtfZsNJMl(zzms zzmsVar, int i) {
        zzms zzmsVarM40453oBRSAaY = zzmsVar.m40453oBRSAaY(i);
        return (i == 1 || i == 4) ? zzmsVarM40453oBRSAaY.m40452qkFVOXoBRSAaY(false) : zzmsVarM40453oBRSAaY;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final /* synthetic */ zzjx m40213vIEcrQTnpuWeU() {
        return this.f43946zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final long m40214RSAaYbLdHg(zzms zzmsVar) {
        zzxk zzxkVar = zzmsVar.f44175EcrQTnpuWeUzy;
        if (!zzxkVar.m41252EcrQTnpuWeUzy()) {
            return zzfl.m35696sNJMlCixm(m40225kFVOXoBRSAaY(zzmsVar));
        }
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP);
        long j = zzmsVar.f44185ixm;
        if (j != -9223372036854775807L) {
            return zzfl.m35696sNJMlCixm(0L) + zzfl.m35696sNJMlCixm(j);
        }
        long j2 = zzbfVar.mo30788EcrQTnpuWeUzy(m40220Cixm(zzmsVar), this.f38665zyhKqkFVOX, 0L).f29155YbLdHgwGPDjtfZsN;
        return zzfl.m35696sNJMlCixm(0L);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final zzbf mo30699DjtfZs() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44187zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final zzms m40215hKqkFVOXoB(zzms zzmsVar, zzbf zzbfVar, Pair pair) {
        boolean z;
        zzgtj.m37387zyhKqkFVOX(zzbfVar.m30953qkFVOXoBRSAaY() || pair != null);
        zzbf zzbfVar2 = zzmsVar.f44187zyhKqkFVOX;
        long jM40214RSAaYbLdHg = m40214RSAaYbLdHg(zzmsVar);
        zzms zzmsVarM40446RSAaYb = zzmsVar.m40446RSAaYb(zzbfVar);
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            zzxk zzxkVarM40444EcrQTnpuWeUzy = zzms.m40444EcrQTnpuWeUzy();
            long jM35679zyhKq = zzfl.m35679zyhKq(this.f43934);
            zzms zzmsVarM40450puWeUzyhK = zzmsVarM40446RSAaYb.m40449ixm(zzxkVarM40444EcrQTnpuWeUzy, jM35679zyhKq, jM35679zyhKq, jM35679zyhKq, 0L, zzzn.f45287RSAaYb, this.f43929EcrQTnpuWeUzy, zzgwm.m37552EcrQTnpuWeU()).m40450puWeUzyhK(zzxkVarM40444EcrQTnpuWeUzy);
            zzmsVarM40450puWeUzyhK.f44193zyhKqkFVOX = zzmsVarM40450puWeUzyhK.f44181DjtfZsNJMl;
            return zzmsVarM40450puWeUzyhK;
        }
        zzxk zzxkVar = zzmsVarM40446RSAaYb.f44175EcrQTnpuWeUzy;
        Object obj = zzxkVar.f45073zyhKqkFVOX;
        String str = zzfl.f39469zyhKqkFVOX;
        boolean zEquals = obj.equals(pair.first);
        zzxk zzxkVar2 = !zEquals ? new zzxk(pair.first, -1L) : zzxkVar;
        long jLongValue = ((Long) pair.second).longValue();
        long jM35679zyhKq2 = zzfl.m35679zyhKq(jM40214RSAaYbLdHg);
        if (zzbfVar2.m30953qkFVOXoBRSAaY()) {
            z = true;
        } else {
            zzbd zzbdVar = this.f43955RSAaYbLdHgwGP;
            zzbfVar2.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
            if (zEquals && jM35679zyhKq2 - jLongValue == 1) {
                zzbd zzbdVarMo30948RSAaYbLdHgwGP = zzbfVar2.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
                z = true;
                if (jM35679zyhKq2 == zzbdVarMo30948RSAaYbLdHgwGP.f29109RSAaYb) {
                    jM35679zyhKq2--;
                }
            } else {
                z = true;
            }
        }
        if (!zEquals || jLongValue < jM35679zyhKq2) {
            zzgtj.m37382lCixm(zzxkVar2.m41252EcrQTnpuWeUzy() ^ z);
            zzxk zzxkVar3 = zzxkVar2;
            zzms zzmsVarM40450puWeUzyhK2 = zzmsVarM40446RSAaYb.m40449ixm(zzxkVar3, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? zzzn.f45287RSAaYb : zzmsVarM40446RSAaYb.f44186puWeUzyhK, !zEquals ? this.f43929EcrQTnpuWeUzy : zzmsVarM40446RSAaYb.f44180lCixm, !zEquals ? zzgwm.m37552EcrQTnpuWeU() : zzmsVarM40446RSAaYb.f44178fZsNJMl).m40450puWeUzyhK(zzxkVar3);
            zzmsVarM40450puWeUzyhK2.f44193zyhKqkFVOX = jLongValue;
            return zzmsVarM40450puWeUzyhK2;
        }
        if (jLongValue != jM35679zyhKq2) {
            zzgtj.m37382lCixm(zzxkVar2.m41252EcrQTnpuWeUzy() ^ z);
            long jMax = Math.max(0L, zzmsVarM40446RSAaYb.f44192OXoBRSAaYbL - (jLongValue - jM35679zyhKq2));
            long j = zzmsVarM40446RSAaYb.f44193zyhKqkFVOX;
            if (zzmsVarM40446RSAaYb.f44188YbLdHgwGPDjtfZsN.equals(zzxkVar)) {
                j = jLongValue + jMax;
            }
            zzms zzmsVarM40449ixm = zzmsVarM40446RSAaYb.m40449ixm(zzxkVar2, jLongValue, jLongValue, jLongValue, jMax, zzmsVarM40446RSAaYb.f44186puWeUzyhK, zzmsVarM40446RSAaYb.f44180lCixm, zzmsVarM40446RSAaYb.f44178fZsNJMl);
            zzmsVarM40449ixm.f44193zyhKqkFVOX = j;
            return zzmsVarM40449ixm;
        }
        int iMo30793oBRSAaY = zzbfVar.mo30793oBRSAaY(zzmsVarM40446RSAaYb.f44188YbLdHgwGPDjtfZsN.f45073zyhKqkFVOX);
        if (iMo30793oBRSAaY != -1) {
            zzbd zzbdVar2 = this.f43955RSAaYbLdHgwGP;
            if (zzbfVar.mo30789RSAaYb(iMo30793oBRSAaY, zzbdVar2, false).f29110ixm == zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar2.f45073zyhKqkFVOX, zzbdVar2).f29110ixm) {
                return zzmsVarM40446RSAaYb;
            }
        }
        Object obj2 = zzxkVar2.f45073zyhKqkFVOX;
        zzbd zzbdVar3 = this.f43955RSAaYbLdHgwGP;
        zzbfVar.mo30948RSAaYbLdHgwGP(obj2, zzbdVar3);
        long jM30811puWeUzyhK = zzxkVar2.m41252EcrQTnpuWeUzy() ? zzbdVar3.m30811puWeUzyhK(zzxkVar2.f45070EcrQTnpuWeUzy, zzxkVar2.f45072ixm) : zzbdVar3.f29109RSAaYb;
        zzxk zzxkVar4 = zzxkVar2;
        zzms zzmsVarM40450puWeUzyhK3 = zzmsVarM40446RSAaYb.m40449ixm(zzxkVar4, zzmsVarM40446RSAaYb.f44181DjtfZsNJMl, zzmsVarM40446RSAaYb.f44181DjtfZsNJMl, zzmsVarM40446RSAaYb.f44177RSAaYb, jM30811puWeUzyhK - zzmsVarM40446RSAaYb.f44181DjtfZsNJMl, zzmsVarM40446RSAaYb.f44186puWeUzyhK, zzmsVarM40446RSAaYb.f44180lCixm, zzmsVarM40446RSAaYb.f44178fZsNJMl).m40450puWeUzyhK(zzxkVar4);
        zzmsVarM40450puWeUzyhK3.f44193zyhKqkFVOX = jM30811puWeUzyhK;
        return zzmsVarM40450puWeUzyhK3;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m40216fZsNJMlCixm() {
        int iMo30720jtfZsNJMlC = mo30720jtfZsNJMlC();
        if (iMo30720jtfZsNJMlC != 2 && iMo30720jtfZsNJMlC != 3) {
            this.f43970AaYbLdHgwGPDjtfZ.m36089EcrQTnpuWeUzy(false);
            this.f43982hKqkFVOX.m36124zyhKqkFVOX(false);
        } else {
            m40239sNJMlC();
            boolean z = this.f43963YbLdHgwG.f44179EcrQTnpuWeU;
            this.f43970AaYbLdHgwGPDjtfZ.m36089EcrQTnpuWeUzy(mo30701fZsNJMl());
            this.f43982hKqkFVOX.m36124zyhKqkFVOX(mo30701fZsNJMl());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final boolean mo30700lCixm() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzjv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo40185RSAaYb(zznp zznpVar) {
        m40239sNJMlC();
        this.f43974OXoBRSAaYbL.mo40547zyhKq(zznpVar);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final /* synthetic */ Object m40217() {
        return this.f43938OXoBRS;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final Pair m40218x30d4d93a(zzbf zzbfVar, int i, long j) {
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            this.f43930vIEcrQTnpuWeU = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f43934 = j;
            return null;
        }
        if (i == -1 || i >= zzbfVar.mo30791zyhKqkFVOX()) {
            i = zzbfVar.mo30951YbLdHgwGPDjtfZsN(false);
            long j2 = zzbfVar.mo30788EcrQTnpuWeUzy(i, this.f38665zyhKqkFVOX, 0L).f29155YbLdHgwGPDjtfZsN;
            j = zzfl.m35696sNJMlCixm(0L);
        }
        return zzbfVar.m30949qkFVOXoB(this.f38665zyhKqkFVOX, this.f43955RSAaYbLdHgwGP, i, zzfl.m35679zyhKq(j));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo30701fZsNJMl() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44176DjtfZs;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* synthetic */ void m40219xb13f1487(zzlr zzlrVar) {
        int i;
        long j;
        boolean z;
        int i2 = this.f43932lCixm - zzlrVar.f44001ixm;
        this.f43932lCixm = i2;
        boolean z2 = true;
        if (zzlrVar.f44000RSAaYb) {
            this.f43949ZsNJMlCixm = zzlrVar.f44003oBRSAaY;
            this.f43941EcrQTnpuWeU = true;
        }
        if (i2 == 0) {
            zzbf zzbfVar = zzlrVar.f43999EcrQTnpuWeUzy.f44187zyhKqkFVOX;
            int iMo30712RSAaYbLdHgwGP = -1;
            if (!this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() && zzbfVar.m30953qkFVOXoBRSAaY()) {
                this.f43930vIEcrQTnpuWeU = -1;
                this.f43934 = 0L;
            }
            if (!zzbfVar.m30953qkFVOXoBRSAaY()) {
                List listM40466hKqkFVOX = ((zzmy) zzbfVar).m40466hKqkFVOX();
                int size = listM40466hKqkFVOX.size();
                List list = this.f43937EcrQTnpuWeU;
                zzgtj.m37382lCixm(size == list.size());
                for (int i3 = 0; i3 < listM40466hKqkFVOX.size(); i3++) {
                    ((zzld) list.get(i3)).m40208ixm((zzbf) listM40466hKqkFVOX.get(i3));
                }
            }
            long j2 = -9223372036854775807L;
            if (this.f43941EcrQTnpuWeU) {
                boolean z3 = zzlrVar.f43999EcrQTnpuWeUzy.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() && this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY();
                boolean zEquals = zzlrVar.f43999EcrQTnpuWeUzy.f44175EcrQTnpuWeUzy.equals(this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy);
                long j3 = zzlrVar.f43999EcrQTnpuWeUzy.f44177RSAaYb;
                long j4 = this.f43963YbLdHgwG.f44181DjtfZsNJMl;
                if (z3 || (zEquals && j3 == j4)) {
                    z2 = false;
                }
                if (z2) {
                    iMo30712RSAaYbLdHgwGP = mo30712RSAaYbLdHgwGP();
                    if (zzbfVar.m30953qkFVOXoBRSAaY() || zzlrVar.f43999EcrQTnpuWeUzy.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                        j2 = zzlrVar.f43999EcrQTnpuWeUzy.f44177RSAaYb;
                    } else {
                        zzms zzmsVar = zzlrVar.f43999EcrQTnpuWeUzy;
                        zzxk zzxkVar = zzmsVar.f44175EcrQTnpuWeUzy;
                        long j5 = zzmsVar.f44177RSAaYb;
                        m40221AaYbLdH(zzbfVar, zzxkVar, j5);
                        j2 = j5;
                    }
                }
                z = z2;
                long j6 = j2;
                i = iMo30712RSAaYbLdHgwGP;
                j = j6;
            } else {
                i = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.f43941EcrQTnpuWeU = false;
            m40244JMlC(zzlrVar.f43999EcrQTnpuWeUzy, 1, z, this.f43949ZsNJMlCixm, j, i, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo30702EcrQTnpuWeU() {
        m40239sNJMlC();
        m40245VOXoBRSAaYb(null);
        new zzcz(zzgwm.m37552EcrQTnpuWeU(), this.f43963YbLdHgwG.f44181DjtfZsNJMl);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final int m40220Cixm(zzms zzmsVar) {
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        return zzbfVar.m30953qkFVOXoBRSAaY() ? this.f43930vIEcrQTnpuWeU : zzbfVar.mo30948RSAaYbLdHgwGP(zzmsVar.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP).f29110ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo30703OXoBRS(Surface surface) {
        m40239sNJMlC();
        m40234xm(surface);
        int i = surface == null ? 0 : -1;
        m40230YbLdHgwGPDjtfZsN(i, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo30704lCixm() {
        m40239sNJMlC();
        return 0;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final long m40221AaYbLdH(zzbf zzbfVar, zzxk zzxkVar, long j) {
        zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP);
        return j;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final /* synthetic */ void m40222zyhKq(Object obj) {
        m40234xm(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final int mo30705EcrQTnpuWeU() {
        m40239sNJMlC();
        if (mo30700lCixm()) {
            return this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.f45070EcrQTnpuWeUzy;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final long mo30706VOXoBRSAa() {
        m40239sNJMlC();
        if (mo30700lCixm()) {
            zzms zzmsVar = this.f43963YbLdHgwG;
            return zzmsVar.f44188YbLdHgwGPDjtfZsN.equals(zzmsVar.f44175EcrQTnpuWeUzy) ? zzfl.m35696sNJMlCixm(this.f43963YbLdHgwG.f44193zyhKqkFVOX) : mo30723zyhKqkFVOX();
        }
        m40239sNJMlC();
        if (this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) {
            return this.f43934;
        }
        zzms zzmsVar2 = this.f43963YbLdHgwG;
        long j = 0;
        if (zzmsVar2.f44188YbLdHgwGPDjtfZsN.f45071RSAaYb != zzmsVar2.f44175EcrQTnpuWeUzy.f45071RSAaYb) {
            return zzfl.m35696sNJMlCixm(zzmsVar2.f44187zyhKqkFVOX.mo30788EcrQTnpuWeUzy(mo30712RSAaYbLdHgwGP(), this.f38665zyhKqkFVOX, 0L).f29147DjtfZs);
        }
        long j2 = zzmsVar2.f44193zyhKqkFVOX;
        if (this.f43963YbLdHgwG.f44188YbLdHgwGPDjtfZsN.m41252EcrQTnpuWeUzy()) {
            zzms zzmsVar3 = this.f43963YbLdHgwG;
            zzmsVar3.f44187zyhKqkFVOX.mo30948RSAaYbLdHgwGP(zzmsVar3.f44188YbLdHgwGPDjtfZsN.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP).m30810ixm(this.f43963YbLdHgwG.f44188YbLdHgwGPDjtfZsN.f45070EcrQTnpuWeUzy);
        } else {
            j = j2;
        }
        zzms zzmsVar4 = this.f43963YbLdHgwG;
        m40221AaYbLdH(zzmsVar4.f44187zyhKqkFVOX, zzmsVar4.f44188YbLdHgwGPDjtfZsN, j);
        return zzfl.m35696sNJMlCixm(j);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final /* synthetic */ zzdo m40223LdHgwGPDjtfZ() {
        return this.f43947lCixm;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ void m40224RSAaY() {
        String str = zzfl.f39469zyhKqkFVOX;
        int iGenerateAudioSessionId = zzcj.m32565zyhKqkFVOX(this.f43976oBRSAaY).generateAudioSessionId();
        if (iGenerateAudioSessionId == -1) {
            iGenerateAudioSessionId = 0;
        }
        zzdm zzdmVar = this.f43942VOXoBRSAa;
        if (((Integer) zzdmVar.m33805zyhKqkFVOX()).intValue() != iGenerateAudioSessionId) {
            Integer numValueOf = Integer.valueOf(iGenerateAudioSessionId);
            zzdmVar.m33803ixm(numValueOf);
            m40232HgwGPDjtf(1, 10, numValueOf);
            m40232HgwGPDjtf(2, 10, numValueOf);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final void mo30707XoBRSAaYbLdHgw(boolean z) {
        m40239sNJMlC();
        zzms zzmsVar = this.f43963YbLdHgwG;
        int i = zzmsVar.f44189zyhKq;
        int i2 = 0;
        if (i == 1) {
            if (z) {
                i = 1;
            } else {
                i = 1;
                i2 = 1;
            }
        }
        if (zzmsVar.f44176DjtfZs == z && i == i2 && zzmsVar.f44183qkFVOXoB == 1) {
            return;
        }
        this.f43932lCixm++;
        zzms zzmsVarM40448lCixm = zzmsVar.m40448lCixm(z, 1, i2);
        this.f43931DjtfZs.m40312qkFVOXoB(z, 1, i2);
        m40244JMlC(zzmsVarM40448lCixm, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final long mo30708zyhKqkFVO() {
        m40239sNJMlC();
        return zzfl.m35696sNJMlCixm(this.f43963YbLdHgwG.f44192OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final long m40225kFVOXoBRSAaY(zzms zzmsVar) {
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            return zzfl.m35679zyhKq(this.f43934);
        }
        long j = zzmsVar.f44181DjtfZsNJMl;
        zzxk zzxkVar = zzmsVar.f44175EcrQTnpuWeUzy;
        if (zzxkVar.m41252EcrQTnpuWeUzy()) {
            return j;
        }
        m40221AaYbLdH(zzbfVar, zzxkVar, j);
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final int mo30709lCixm() {
        m40239sNJMlC();
        if (!this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) {
            zzms zzmsVar = this.f43963YbLdHgwG;
            return zzmsVar.f44187zyhKqkFVOX.mo30793oBRSAaY(zzmsVar.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX);
        }
        int i = this.f43930vIEcrQTnpuWeU;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final void mo30710eUzyhK(zzaz zzazVar) {
        m40239sNJMlC();
        zzazVar.getClass();
        this.f43957qkFVOXoB.m34700RSAaYb(zzazVar);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final /* synthetic */ boolean m40226SAaYbLdH() {
        return this.f43943LdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ void m40227ZsNJMlCixm(zzaz zzazVar) {
        zzazVar.mo30602Cixm(this.f43953OXoBRSAa);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final /* synthetic */ void m40228sNJMlCixm(zzaz zzazVar, zzs zzsVar) {
        zzazVar.mo30610zyhK(this.f43971jtfZsNJMlC, new zzay(zzsVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final long mo30711DjtfZsNJMl() {
        m40239sNJMlC();
        return zzfl.m35696sNJMlCixm(m40225kFVOXoBRSAaY(this.f43963YbLdHgwG));
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final /* synthetic */ zzef m40229x6428a58a() {
        return this.f43957qkFVOXoB;
    }

    @Override // com.google.android.gms.internal.ads.zzjv
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final void mo40186OXoBRSAa() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfl.f39469zyhKqkFVOX;
        String strM29602zyhKqkFVOX = zzal.m29602zyhKqkFVOX();
        int length = String.valueOf(hexString).length();
        StringBuilder sb = new StringBuilder(length + 39 + String.valueOf(str).length() + 3 + String.valueOf(strM29602zyhKqkFVOX).length() + 1);
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [AndroidXMedia3/1.10.0-rc02] [");
        sb.append(str);
        sb.append("] [");
        sb.append(strM29602zyhKqkFVOX);
        sb.append("]");
        zzeg.m34736EcrQTnpuWeUzy("ExoPlayerImpl", sb.toString());
        m40239sNJMlC();
        this.f43970AaYbLdHgwGPDjtfZ.m36089EcrQTnpuWeUzy(false);
        this.f43982hKqkFVOX.m36124zyhKqkFVOX(false);
        zzlg zzlgVar = this.f43967LdHgwGPDjtfZsNJM;
        if (zzlgVar != null && Build.VERSION.SDK_INT >= 34) {
            zzlgVar.m40210zyhKqkFVOX();
        }
        this.f43944RSAaY.m35388zyhKqkFVOX();
        if (!this.f43931DjtfZs.m40272yhKqkFVOX()) {
            zzef zzefVar = this.f43957qkFVOXoB;
            zzefVar.m34707oBRSAaY(10, new zzea() { // from class: com.google.android.gms.internal.ads.zzkv
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                    int i = zzlh.f43928MlCixm;
                    ((zzaz) obj).mo30615jtfZsNJMl(zzjk.m40182ixm(new zzlv(1), 1003));
                }
            });
            zzefVar.m34705jtfZsNJMlC();
        }
        this.f43957qkFVOXoB.m34706qkFVOXoBRSAaY();
        this.f43935fZsNJMl.mo34408puWeUzyhK(null);
        zzabq zzabqVar = this.f43960ixm;
        zznm zznmVar = this.f43974OXoBRSAaYbL;
        zzabqVar.mo28980zyhKqkFVOX(zznmVar);
        zzms zzmsVar = this.f43963YbLdHgwG;
        boolean z = zzmsVar.f44179EcrQTnpuWeU;
        zzms zzmsVarM40212jtfZsNJMl = m40212jtfZsNJMl(zzmsVar, 1);
        this.f43963YbLdHgwG = zzmsVarM40212jtfZsNJMl;
        zzms zzmsVarM40450puWeUzyhK = zzmsVarM40212jtfZsNJMl.m40450puWeUzyhK(zzmsVarM40212jtfZsNJMl.f44175EcrQTnpuWeUzy);
        this.f43963YbLdHgwG = zzmsVarM40450puWeUzyhK;
        zzmsVarM40450puWeUzyhK.f44193zyhKqkFVOX = zzmsVarM40450puWeUzyhK.f44181DjtfZsNJMl;
        this.f43963YbLdHgwG.f44192OXoBRSAaYbL = 0L;
        zznmVar.mo40533EcrQTnpuWeU();
        Surface surface = this.f43936xb13f1487;
        if (surface != null) {
            surface.release();
            this.f43936xb13f1487 = null;
        }
        zzgyg zzgygVar = zzcz.f35211zyhKqkFVOX;
        this.f43943LdHgwGPDjtfZ = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final int mo30712RSAaYbLdHgwGP() {
        m40239sNJMlC();
        int iM40220Cixm = m40220Cixm(this.f43963YbLdHgwG);
        if (iM40220Cixm == -1) {
            return 0;
        }
        return iM40220Cixm;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final /* synthetic */ boolean m40231Cixm() {
        return this.f43978Cixm;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo30713qkFVOXoB() {
        m40239sNJMlC();
        return false;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m40232HgwGPDjtf(int i, int i2, Object obj) {
        zzna[] zznaVarArr = this.f43973qkFVOXoBRSAaY;
        int length = zznaVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzna zznaVar = zznaVarArr[i3];
            if (i == -1 || zznaVar.mo40123zyhKqkFVOX() == i) {
                zzmw zzmwVarM40249oBRSAaYb = m40249oBRSAaYb(zznaVar);
                zzmwVarM40249oBRSAaYb.m40456EcrQTnpuWeUzy(i2);
                zzmwVarM40249oBRSAaYb.m40457RSAaYb(obj);
                zzmwVarM40249oBRSAaYb.m40463qkFVOXoBRSAaY();
            }
        }
        zzna[] zznaVarArr2 = this.f43965puWeUzyhK;
        int length2 = zznaVarArr2.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzna zznaVar2 = zznaVarArr2[i4];
            if (zznaVar2 != null && (i == -1 || zznaVar2.mo40123zyhKqkFVOX() == i)) {
                zzmw zzmwVarM40249oBRSAaYb2 = m40249oBRSAaYb(zznaVar2);
                zzmwVarM40249oBRSAaYb2.m40456EcrQTnpuWeUzy(i2);
                zzmwVarM40249oBRSAaYb2.m40457RSAaYb(obj);
                zzmwVarM40249oBRSAaYb2.m40463qkFVOXoBRSAaY();
            }
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final /* synthetic */ void m40233sNJMlCixm(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m40234xm(surface);
        this.f43936xb13f1487 = surface;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final void mo30714Cixm(float f) {
        m40239sNJMlC();
        String str = zzfl.f39469zyhKqkFVOX;
        final float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.f43954YbLdHgwGPDjtfZsN == fMax) {
            return;
        }
        this.f43954YbLdHgwGPDjtfZsN = fMax;
        this.f43931DjtfZs.m40274yhKqkFVOXoB(fMax);
        zzef zzefVar = this.f43957qkFVOXoB;
        zzefVar.m34707oBRSAaY(22, new zzea() { // from class: com.google.android.gms.internal.ads.zzkw
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                int i = zzlh.f43928MlCixm;
                ((zzaz) obj).mo30598hKqkFVOXoB(fMax);
            }
        });
        zzefVar.m34705jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m40234xm(Object obj) {
        Object obj2 = this.f43938OXoBRS;
        boolean z = false;
        if (obj2 != null && obj2 != obj) {
            z = true;
        }
        boolean zM40330Cixm = this.f43931DjtfZs.m40330Cixm(obj, z ? this.f43962EcrQTnpuWeUz : -9223372036854775807L);
        if (z) {
            Object obj3 = this.f43938OXoBRS;
            Surface surface = this.f43936xb13f1487;
            if (obj3 == surface) {
                surface.release();
                this.f43936xb13f1487 = null;
            }
        }
        this.f43938OXoBRS = obj;
        if (zM40330Cixm) {
            return;
        }
        m40245VOXoBRSAaYb(zzjk.m40182ixm(new zzlv(3), 1003));
    }

    @Override // com.google.android.gms.internal.ads.zzf
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo35348ixm(int i, long j, int i2, boolean z) {
        m40239sNJMlC();
        if (i == -1) {
            return;
        }
        zzgtj.m37387zyhKqkFVOX(i >= 0);
        zzbf zzbfVar = this.f43963YbLdHgwG.f44187zyhKqkFVOX;
        if (zzbfVar.m30953qkFVOXoBRSAaY() || i < zzbfVar.mo30791zyhKqkFVOX()) {
            this.f43974OXoBRSAaYbL.mo40546LdHgwGPDjtfZsNJM();
            this.f43932lCixm++;
            if (mo30700lCixm()) {
                zzeg.m34738ixm("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzlr zzlrVar = new zzlr(this.f43963YbLdHgwG);
                zzlrVar.m40259zyhKqkFVOX(1);
                this.f43966YbLdHgwGPDjtfZsN.mo40206zyhKqkFVOX(zzlrVar);
                return;
            }
            zzms zzmsVarM40212jtfZsNJMl = this.f43963YbLdHgwG;
            int i3 = zzmsVarM40212jtfZsNJMl.f44194oBRSAaY;
            if (i3 == 3 || (i3 == 4 && !zzbfVar.m30953qkFVOXoBRSAaY())) {
                zzmsVarM40212jtfZsNJMl = m40212jtfZsNJMl(this.f43963YbLdHgwG, 2);
            }
            int iMo30712RSAaYbLdHgwGP = mo30712RSAaYbLdHgwGP();
            zzms zzmsVarM40215hKqkFVOXoB = m40215hKqkFVOXoB(zzmsVarM40212jtfZsNJMl, zzbfVar, m40218x30d4d93a(zzbfVar, i, j));
            this.f43931DjtfZs.m40276fZsNJMlCixm(zzbfVar, i, zzfl.m35679zyhKq(j));
            m40244JMlC(zzmsVarM40215hKqkFVOXoB, 0, true, 1, m40225kFVOXoBRSAaY(zzmsVarM40215hKqkFVOXoB), iMo30712RSAaYbLdHgwGP, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzjv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo40187ixm(zznp zznpVar) {
        this.f43974OXoBRSAaYbL.mo40552zyhKqkFVOX(zznpVar);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ void m40235EcrQTnpuWeUz(int i, final int i2) {
        m40239sNJMlC();
        Integer numValueOf = Integer.valueOf(i2);
        m40232HgwGPDjtf(1, 10, numValueOf);
        m40232HgwGPDjtf(2, 10, numValueOf);
        zzea zzeaVar = new zzea() { // from class: com.google.android.gms.internal.ads.zzks
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                int i3 = zzlh.f43928MlCixm;
                ((zzaz) obj).mo30609YbLdHgwG(i2);
            }
        };
        zzef zzefVar = this.f43957qkFVOXoB;
        zzefVar.m34707oBRSAaY(21, zzeaVar);
        zzefVar.m34705jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final /* synthetic */ zzjx m40236YbLdHgwG() {
        return this.f43979jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m40230YbLdHgwGPDjtfZsN(final int i, final int i2) {
        if (i == this.f43958sNJMlCixm.m35222zyhKqkFVOX() && i2 == this.f43958sNJMlCixm.m35221EcrQTnpuWeUzy()) {
            return;
        }
        this.f43958sNJMlCixm = new zzeu(i, i2);
        zzef zzefVar = this.f43957qkFVOXoB;
        zzefVar.m34707oBRSAaY(24, new zzea() { // from class: com.google.android.gms.internal.ads.zzkr
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                int i3 = zzlh.f43928MlCixm;
                ((zzaz) obj).mo30595EcrQTnpuWeUzy(i, i2);
            }
        });
        zzefVar.m34705jtfZsNJMlC();
        m40232HgwGPDjtf(2, 14, new zzeu(i, i2));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final void mo30715YbLdHgw(zzaz zzazVar) {
        zzazVar.getClass();
        this.f43957qkFVOXoB.m34702ixm(zzazVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    @Override // com.google.android.gms.internal.ads.zzjv
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo40188puWeUzyhK(zzxm zzxmVar) {
        m40239sNJMlC();
        List listSingletonList = Collections.singletonList(zzxmVar);
        m40239sNJMlC();
        m40239sNJMlC();
        m40220Cixm(this.f43963YbLdHgwG);
        mo30711DjtfZsNJMl();
        this.f43932lCixm++;
        List list = this.f43937EcrQTnpuWeU;
        list.clear();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listSingletonList.size(); i++) {
            zzmo zzmoVar = new zzmo((zzxm) listSingletonList.get(i), this.f43975zyhKqkFVOX);
            arrayList.add(zzmoVar);
            list.add(i, new zzld(zzmoVar.f44156EcrQTnpuWeUzy, zzmoVar.f44159zyhKqkFVOX));
        }
        this.f43956Cixm = this.f43956Cixm.m41373qkFVOXoBRSAaY().m41372jtfZsNJMlC(0, arrayList.size());
        zzmy zzmyVar = new zzmy(list, this.f43956Cixm);
        if (!zzmyVar.m30953qkFVOXoBRSAaY() && zzmyVar.mo30791zyhKqkFVOX() < 0) {
            throw new zzw(zzmyVar, -1, -9223372036854775807L);
        }
        int iMo30951YbLdHgwGPDjtfZsN = zzmyVar.mo30951YbLdHgwGPDjtfZsN(false);
        zzms zzmsVarM40215hKqkFVOXoB = m40215hKqkFVOXoB(this.f43963YbLdHgwG, zzmyVar, m40218x30d4d93a(zzmyVar, iMo30951YbLdHgwGPDjtfZsN, -9223372036854775807L));
        int i2 = zzmsVarM40215hKqkFVOXoB.f44194oBRSAaY;
        if (i2 == 1) {
            i2 = 1;
        } else if (zzmyVar.m30953qkFVOXoBRSAaY()) {
            i2 = 4;
        } else if (iMo30951YbLdHgwGPDjtfZsN != -1) {
            if (iMo30951YbLdHgwGPDjtfZsN >= zzmyVar.mo30791zyhKqkFVOX()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
        }
        zzms zzmsVarM40212jtfZsNJMl = m40212jtfZsNJMl(zzmsVarM40215hKqkFVOXoB, i2);
        this.f43931DjtfZs.m40314EcrQTnpuWeUzyhK(arrayList, iMo30951YbLdHgwGPDjtfZsN, zzfl.m35679zyhKq(-9223372036854775807L), this.f43956Cixm);
        m40244JMlC(zzmsVarM40212jtfZsNJMl, 0, (this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX.equals(zzmsVarM40212jtfZsNJMl.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX) || this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) ? false : true, 4, m40225kFVOXoBRSAaY(zzmsVarM40212jtfZsNJMl), -1, false);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m40245VOXoBRSAaYb(zzjk zzjkVar) {
        zzms zzmsVar = this.f43963YbLdHgwG;
        zzms zzmsVarM40450puWeUzyhK = zzmsVar.m40450puWeUzyhK(zzmsVar.f44175EcrQTnpuWeUzy);
        zzmsVarM40450puWeUzyhK.f44193zyhKqkFVOX = zzmsVarM40450puWeUzyhK.f44181DjtfZsNJMl;
        zzmsVarM40450puWeUzyhK.f44192OXoBRSAaYbL = 0L;
        zzms zzmsVarM40212jtfZsNJMl = m40212jtfZsNJMl(zzmsVarM40450puWeUzyhK, 1);
        if (zzjkVar != null) {
            zzmsVarM40212jtfZsNJMl = zzmsVarM40212jtfZsNJMl.m40451jtfZsNJMlC(zzjkVar);
        }
        this.f43932lCixm++;
        this.f43931DjtfZs.m40306HgwGPDjtf();
        m40244JMlC(zzmsVarM40212jtfZsNJMl, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final int mo30717YbLdHgwGPDjtfZsN() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44189zyhKq;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final long mo30718LdHgwGPDjtfZsNJM() {
        m40239sNJMlC();
        return m40214RSAaYbLdHg(this.f43963YbLdHgwG);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final /* synthetic */ void m40240MlCixm(boolean z) {
        this.f43978Cixm = z;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final /* synthetic */ zznm m40241ixm() {
        return this.f43974OXoBRSAaYbL;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final zzav mo30719zyhKq() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44182RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ void m40242AaYbLdHgwGPDjtfZ(final zzlr zzlrVar) {
        this.f43935fZsNJMl.mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkt
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43907hKqkFVOX.m40219xb13f1487(zzlrVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo30720jtfZsNJMlC() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44194oBRSAaY;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzjk m40243xm() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44190jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Looper mo30721qkFVOXoBRSAaY() {
        return this.f43951DjtfZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final zzbn mo30722OXoBRSAaYbL() {
        m40239sNJMlC();
        return this.f43963YbLdHgwG.f44180lCixm.f26286RSAaYb;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0286  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:117:0x0307  */
    /* JADX WARN: Code duplicated, block: B:119:0x031b  */
    /* JADX WARN: Code duplicated, block: B:121:0x032b  */
    /* JADX WARN: Code duplicated, block: B:124:0x033b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0349  */
    /* JADX WARN: Code duplicated, block: B:132:0x035c  */
    /* JADX WARN: Code duplicated, block: B:135:0x036d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0382  */
    /* JADX WARN: Code duplicated, block: B:141:0x0398  */
    /* JADX WARN: Code duplicated, block: B:144:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:146:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x03de  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0404  */
    /* JADX WARN: Code duplicated, block: B:159:0x0406  */
    /* JADX WARN: Code duplicated, block: B:161:0x0416  */
    /* JADX WARN: Code duplicated, block: B:164:0x0421  */
    /* JADX WARN: Code duplicated, block: B:166:0x0433  */
    /* JADX WARN: Code duplicated, block: B:168:0x0437  */
    /* JADX WARN: Code duplicated, block: B:171:0x0444  */
    /* JADX WARN: Code duplicated, block: B:174:0x0454  */
    /* JADX WARN: Code duplicated, block: B:177:0x046c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0470  */
    /* JADX WARN: Code duplicated, block: B:182:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x047a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0480 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x0487  */
    /* JADX WARN: Code duplicated, block: B:196:0x0491 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x0495  */
    /* JADX WARN: Code duplicated, block: B:201:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:210:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:215:0x04c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:220:0x04db  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130 A[LOOP:1: B:52:0x012a->B:54:0x0130, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x017d  */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0206  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0213  */
    /* JADX WARN: Code duplicated, block: B:92:0x0216  */
    /* JADX WARN: Code duplicated, block: B:94:0x021e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0225  */
    /* JADX WARN: Code duplicated, block: B:98:0x0255  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.ads.zzbf] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.ads.zzbf] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m40244JMlC(final zzms zzmsVar, final int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        int i5;
        final int i6;
        boolean z3;
        Pair pair;
        boolean z4;
        boolean z5;
        int i7;
        boolean zBooleanValue;
        final int iIntValue;
        final zzak zzakVar;
        zzam zzamVarM29763zyhKqkFVOX;
        List list;
        int i8;
        zzap zzapVar;
        int i9;
        zzbf zzbfVarMo30699DjtfZs;
        zzan zzanVarM29712Cixm;
        boolean zEquals;
        int i10;
        int i11;
        int i12;
        zzjk zzjkVar;
        zzjk zzjkVar2;
        zzabi zzabiVar;
        zzabi zzabiVar2;
        zzax zzaxVar;
        zzbb zzbbVar;
        zzf zzfVar;
        zzbf zzbfVarMo30699DjtfZs2;
        zzbb zzbbVar2;
        boolean z6;
        zzbf zzbfVarMo30699DjtfZs3;
        ?? r15;
        int iMo30947lCixm;
        int i13;
        boolean z7;
        ?? Mo30699DjtfZs;
        int iMo30712RSAaYbLdHgwGP;
        ?? r5;
        zzbf zzbfVarMo30699DjtfZs4;
        long j2;
        zzbf zzbfVarMo30699DjtfZs5;
        boolean z8;
        boolean zM30953qkFVOXoBRSAaY;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        zzax zzaxVarM30248oBRSAaY;
        zzef zzefVar;
        zzbd zzbdVar;
        int i16;
        int i17;
        Object obj;
        zzak zzakVar2;
        Object obj2;
        long jM40211EcrQTnpuW;
        long jM40211EcrQTnpuW2;
        int iMo30712RSAaYbLdHgwGP2;
        int iMo30709lCixm;
        Object obj3;
        zzak zzakVar3;
        Object obj4;
        long jM35696sNJMlCixm;
        long jM35696sNJMlCixm2;
        zzxk zzxkVar;
        int i18 = i2;
        zzms zzmsVar2 = this.f43963YbLdHgwG;
        this.f43963YbLdHgwG = zzmsVar;
        ?? r6 = zzmsVar2.f44187zyhKqkFVOX;
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        boolean zEquals2 = r6.equals(zzbfVar);
        if (!zzbfVar.m30953qkFVOXoBRSAaY() || !r6.m30953qkFVOXoBRSAaY()) {
            i4 = 3;
            if (zzbfVar.m30953qkFVOXoBRSAaY() != r6.m30953qkFVOXoBRSAaY()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                zzxk zzxkVar2 = zzmsVar2.f44175EcrQTnpuWeUzy;
                Object obj5 = zzxkVar2.f45073zyhKqkFVOX;
                zzbd zzbdVar2 = this.f43955RSAaYbLdHgwGP;
                int i19 = r6.mo30948RSAaYbLdHgwGP(obj5, zzbdVar2).f29110ixm;
                zzbe zzbeVar = this.f38665zyhKqkFVOX;
                Object obj6 = r6.mo30788EcrQTnpuWeUzy(i19, zzbeVar, 0L).f29154zyhKqkFVOX;
                i5 = 0;
                zzxk zzxkVar3 = zzmsVar.f44175EcrQTnpuWeUzy;
                if (obj6.equals(zzbfVar.mo30788EcrQTnpuWeUzy(zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar3.f45073zyhKqkFVOX, zzbdVar2).f29110ixm, zzbeVar, 0L).f29154zyhKqkFVOX)) {
                    if (z) {
                        if (i18 != 0) {
                            i6 = i18;
                        } else if (zzxkVar2.f45071RSAaYb < zzxkVar3.f45071RSAaYb) {
                            pair = new Pair(Boolean.TRUE, 0);
                            i6 = 0;
                            z3 = true;
                        } else {
                            i6 = 0;
                        }
                        z3 = true;
                    } else {
                        i6 = i18;
                        z3 = false;
                    }
                    pair = new Pair(Boolean.FALSE, -1);
                } else {
                    if (z) {
                        if (i18 == 0) {
                            i18 = 0;
                            i7 = 1;
                            z5 = true;
                        } else {
                            z4 = true;
                            z5 = true;
                        }
                        pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
                        i6 = i18;
                        z3 = z5;
                    } else {
                        z4 = false;
                        z5 = false;
                    }
                    if (z4 && i18 == 1) {
                        i7 = 2;
                    } else {
                        if (zEquals2) {
                            throw new IllegalStateException();
                        }
                        i7 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
                    i6 = i18;
                    z3 = z5;
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (zzbfVar.m30953qkFVOXoBRSAaY()) {
                    zzakVar = null;
                } else {
                    zzakVar = zzbfVar.mo30788EcrQTnpuWeUzy(zzbfVar.mo30948RSAaYbLdHgwGP(zzmsVar.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP).f29110ixm, this.f38665zyhKqkFVOX, 0L).f29152ixm;
                }
                this.f43981tfZsNJMlCixm = zzan.f27542RSAaY;
            } else {
                zzakVar = null;
            }
            if (zBooleanValue || !zzmsVar2.f44178fZsNJMl.equals(zzmsVar.f44178fZsNJMl)) {
                zzamVarM29763zyhKqkFVOX = this.f43981tfZsNJMlCixm.m29763zyhKqkFVOX();
                list = zzmsVar.f44178fZsNJMl;
                for (i8 = i5; i8 < list.size(); i8++) {
                    zzapVar = (zzap) list.get(i8);
                    for (i9 = i5; i9 < zzapVar.m29917zyhKqkFVOX(); i9++) {
                        zzapVar.m29914EcrQTnpuWeUzy(i9).mo29511zyhKqkFVOX(zzamVarM29763zyhKqkFVOX);
                    }
                }
                this.f43981tfZsNJMlCixm = zzamVarM29763zyhKqkFVOX.m29712Cixm();
            }
            zzbfVarMo30699DjtfZs = mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
                zzanVarM29712Cixm = this.f43981tfZsNJMlCixm;
            } else {
                zzak zzakVar4 = zzbfVarMo30699DjtfZs.mo30788EcrQTnpuWeUzy(mo30712RSAaYbLdHgwGP(), this.f38665zyhKqkFVOX, 0L).f29152ixm;
                zzam zzamVarM29763zyhKqkFVOX2 = this.f43981tfZsNJMlCixm.m29763zyhKqkFVOX();
                zzamVarM29763zyhKqkFVOX2.m29689YbLdHgwGPDjtfZsN(zzakVar4.f27057RSAaYb);
                zzanVarM29712Cixm = zzamVarM29763zyhKqkFVOX2.m29712Cixm();
            }
            zEquals = zzanVarM29712Cixm.equals(this.f43964YbLdHgw);
            this.f43964YbLdHgw = zzanVarM29712Cixm;
            if (zzmsVar2.f44176DjtfZs != zzmsVar.f44176DjtfZs) {
                i10 = 1;
            } else {
                i10 = i5;
            }
            if (zzmsVar2.f44194oBRSAaY != zzmsVar.f44194oBRSAaY) {
                i11 = 1;
            } else {
                i11 = i5;
            }
            if (i11 == 0 || i10 != 0) {
                m40216fZsNJMlCixm();
            }
            if (zzmsVar2.f44191qkFVOXoBRSAaY != zzmsVar.f44191qkFVOXoBRSAaY) {
                i12 = 1;
            } else {
                i12 = i5;
            }
            if (!zEquals2) {
                this.f43957qkFVOXoB.m34707oBRSAaY(i5, new zzea() { // from class: com.google.android.gms.internal.ads.zzkx
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj7) {
                        int i20 = zzlh.f43928MlCixm;
                        ((zzaz) obj7).mo30606kFVOXoBRSAaY(zzmsVar.f44187zyhKqkFVOX, i);
                    }
                });
            }
            if (z3) {
                zzbdVar = new zzbd();
                if (r6.m30953qkFVOXoBRSAaY()) {
                    i16 = i3;
                    i17 = i16;
                    obj = null;
                    zzakVar2 = null;
                    obj2 = null;
                } else {
                    Object obj7 = zzmsVar2.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX;
                    r6.mo30948RSAaYbLdHgwGP(obj7, zzbdVar);
                    int i20 = zzbdVar.f29110ixm;
                    int iMo30793oBRSAaY = r6.mo30793oBRSAaY(obj7);
                    zzbe zzbeVar2 = this.f38665zyhKqkFVOX;
                    obj = r6.mo30788EcrQTnpuWeUzy(i20, zzbeVar2, 0L).f29154zyhKqkFVOX;
                    zzakVar2 = zzbeVar2.f29152ixm;
                    obj2 = obj7;
                    i16 = i20;
                    i17 = iMo30793oBRSAaY;
                }
                if (i6 == 0) {
                    zzxkVar = zzmsVar2.f44175EcrQTnpuWeUzy;
                    if (zzxkVar.m41252EcrQTnpuWeUzy()) {
                        jM40211EcrQTnpuW = zzbdVar.m30811puWeUzyhK(zzxkVar.f45070EcrQTnpuWeUzy, zzxkVar.f45072ixm);
                        jM40211EcrQTnpuW2 = m40211EcrQTnpuW(zzmsVar2);
                    } else {
                        if (zzxkVar.f45074oBRSAaY != -1) {
                            jM40211EcrQTnpuW = m40211EcrQTnpuW(this.f43963YbLdHgwG);
                        } else {
                            jM40211EcrQTnpuW = zzbdVar.f29109RSAaYb;
                        }
                        jM40211EcrQTnpuW2 = jM40211EcrQTnpuW;
                    }
                } else if (zzmsVar2.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                    jM40211EcrQTnpuW = zzmsVar2.f44181DjtfZsNJMl;
                    jM40211EcrQTnpuW2 = m40211EcrQTnpuW(zzmsVar2);
                } else {
                    jM40211EcrQTnpuW = zzmsVar2.f44181DjtfZsNJMl;
                    jM40211EcrQTnpuW2 = jM40211EcrQTnpuW;
                }
                String str = zzfl.f39469zyhKqkFVOX;
                zzxk zzxkVar4 = zzmsVar2.f44175EcrQTnpuWeUzy;
                final zzba zzbaVar = new zzba(obj, i16, zzakVar2, obj2, i17, zzfl.m35696sNJMlCixm(jM40211EcrQTnpuW), zzfl.m35696sNJMlCixm(jM40211EcrQTnpuW2), zzxkVar4.f45070EcrQTnpuWeUzy, zzxkVar4.f45072ixm);
                iMo30712RSAaYbLdHgwGP2 = mo30712RSAaYbLdHgwGP();
                iMo30709lCixm = mo30709lCixm();
                if (this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) {
                    obj3 = null;
                    zzakVar3 = null;
                    obj4 = null;
                } else {
                    zzms zzmsVar3 = this.f43963YbLdHgwG;
                    Object obj8 = zzmsVar3.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX;
                    zzmsVar3.f44187zyhKqkFVOX.mo30948RSAaYbLdHgwGP(obj8, this.f43955RSAaYbLdHgwGP);
                    iMo30709lCixm = this.f43963YbLdHgwG.f44187zyhKqkFVOX.mo30793oBRSAaY(obj8);
                    zzbf zzbfVar2 = this.f43963YbLdHgwG.f44187zyhKqkFVOX;
                    zzbe zzbeVar3 = this.f38665zyhKqkFVOX;
                    obj4 = obj8;
                    obj3 = zzbfVar2.mo30788EcrQTnpuWeUzy(iMo30712RSAaYbLdHgwGP2, zzbeVar3, 0L).f29154zyhKqkFVOX;
                    zzakVar3 = zzbeVar3.f29152ixm;
                }
                int i21 = iMo30709lCixm;
                jM35696sNJMlCixm = zzfl.m35696sNJMlCixm(j);
                if (this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                    jM35696sNJMlCixm2 = zzfl.m35696sNJMlCixm(m40211EcrQTnpuW(this.f43963YbLdHgwG));
                } else {
                    jM35696sNJMlCixm2 = jM35696sNJMlCixm;
                }
                zzxk zzxkVar5 = this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy;
                final zzba zzbaVar2 = new zzba(obj3, iMo30712RSAaYbLdHgwGP2, zzakVar3, obj4, i21, jM35696sNJMlCixm, jM35696sNJMlCixm2, zzxkVar5.f45070EcrQTnpuWeUzy, zzxkVar5.f45072ixm);
                this.f43957qkFVOXoB.m34707oBRSAaY(11, new zzea() { // from class: com.google.android.gms.internal.ads.zzky
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30612JMlC(zzbaVar, zzbaVar2, i6);
                    }
                });
            } else {
                i10 = i10;
                zEquals = zEquals;
                i11 = i11;
                i12 = i12;
            }
            if (zBooleanValue) {
                this.f43957qkFVOXoB.m34707oBRSAaY(1, new zzea() { // from class: com.google.android.gms.internal.ads.zzkz
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30604AaYbLdH(zzakVar, iIntValue);
                    }
                });
            }
            zzjkVar = zzmsVar2.f44190jtfZsNJMlC;
            zzjkVar2 = zzmsVar.f44190jtfZsNJMlC;
            if (zzjkVar != zzjkVar2) {
                zzefVar = this.f43957qkFVOXoB;
                zzefVar.m34707oBRSAaY(10, new zzea() { // from class: com.google.android.gms.internal.ads.zzla
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30599EcrQTnpuW(zzmsVar.f44190jtfZsNJMlC);
                    }
                });
                if (zzjkVar2 != null) {
                    zzefVar.m34707oBRSAaY(10, new zzea() { // from class: com.google.android.gms.internal.ads.zzkf
                        @Override // com.google.android.gms.internal.ads.zzea
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                        public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                            int i22 = zzlh.f43928MlCixm;
                            ((zzaz) obj9).mo30615jtfZsNJMl(zzmsVar.f44190jtfZsNJMlC);
                        }
                    });
                }
            }
            zzabiVar = zzmsVar2.f44180lCixm;
            zzabiVar2 = zzmsVar.f44180lCixm;
            if (zzabiVar != zzabiVar2) {
                this.f43939lCixm.mo28956jtfZsNJMlC(zzabiVar2.f26289oBRSAaY);
                this.f43957qkFVOXoB.m34707oBRSAaY(2, new zzea() { // from class: com.google.android.gms.internal.ads.zzkg
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30597RSAaYbLdHg(zzmsVar.f44180lCixm.f26286RSAaYb);
                    }
                });
            }
            if (!zEquals) {
                final zzan zzanVar = this.f43964YbLdHgw;
                this.f43957qkFVOXoB.m34707oBRSAaY(14, new zzea() { // from class: com.google.android.gms.internal.ads.zzkh
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30614oBRSAaYb(zzanVar);
                    }
                });
            }
            if (i12 != 0) {
                this.f43957qkFVOXoB.m34707oBRSAaY(i4, new zzea() { // from class: com.google.android.gms.internal.ads.zzki
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30601x30d4d93a(zzmsVar.f44191qkFVOXoBRSAaY);
                    }
                });
            }
            if (i11 == 0 || i10 != 0) {
                this.f43957qkFVOXoB.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzkj
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        zzms zzmsVar4 = zzmsVar;
                        ((zzaz) obj9).mo30607SAaYbLdH(zzmsVar4.f44176DjtfZs, zzmsVar4.f44194oBRSAaY);
                    }
                });
            }
            if (i11 != 0) {
                this.f43957qkFVOXoB.m34707oBRSAaY(4, new zzea() { // from class: com.google.android.gms.internal.ads.zzkk
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30605LdHgwGPDjtfZ(zzmsVar.f44194oBRSAaY);
                    }
                });
            }
            if (i10 == 0 || zzmsVar2.f44183qkFVOXoB != zzmsVar.f44183qkFVOXoB) {
                this.f43957qkFVOXoB.m34707oBRSAaY(5, new zzea() { // from class: com.google.android.gms.internal.ads.zzkl
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        zzms zzmsVar4 = zzmsVar;
                        ((zzaz) obj9).mo30608Cixm(zzmsVar4.f44176DjtfZs, zzmsVar4.f44183qkFVOXoB);
                    }
                });
            }
            if (zzmsVar2.f44189zyhKq != zzmsVar.f44189zyhKq) {
                this.f43957qkFVOXoB.m34707oBRSAaY(6, new zzea() { // from class: com.google.android.gms.internal.ads.zzkm
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30603OXoBRS(zzmsVar.f44189zyhKq);
                    }
                });
            }
            if (zzmsVar2.m40447fZsNJMl() != zzmsVar.m40447fZsNJMl()) {
                this.f43957qkFVOXoB.m34707oBRSAaY(7, new zzea() { // from class: com.google.android.gms.internal.ads.zzkn
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30600(zzmsVar.m40447fZsNJMl());
                    }
                });
            }
            if (!zzmsVar2.f44182RSAaYbLdHgwGP.equals(zzmsVar.f44182RSAaYbLdHgwGP)) {
                this.f43957qkFVOXoB.m34707oBRSAaY(12, new zzea() { // from class: com.google.android.gms.internal.ads.zzko
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        int i22 = zzlh.f43928MlCixm;
                        ((zzaz) obj9).mo30611MlCixm(zzmsVar.f44182RSAaYbLdHgwGP);
                    }
                });
            }
            zzaxVar = this.f43953OXoBRSAa;
            zzbbVar = this.f43971jtfZsNJMlC;
            zzax zzaxVar2 = this.f43961ixm;
            String str2 = zzfl.f39469zyhKqkFVOX;
            boolean zMo30700lCixm = zzbbVar.mo30700lCixm();
            zzfVar = (zzf) zzbbVar;
            zzbfVarMo30699DjtfZs2 = zzfVar.mo30699DjtfZs();
            if (!zzbfVarMo30699DjtfZs2.m30953qkFVOXoBRSAaY()) {
                zzbbVar2 = zzbbVar;
                z6 = zzbfVarMo30699DjtfZs2.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).f29158qkFVOXoBRSAaY;
                zzbfVarMo30699DjtfZs3 = zzfVar.mo30699DjtfZs();
                if (zzbfVarMo30699DjtfZs3.m30953qkFVOXoBRSAaY()) {
                    i13 = -1;
                    r15 = 0;
                    z7 = false;
                } else {
                    int iMo30712RSAaYbLdHgwGP3 = zzfVar.mo30712RSAaYbLdHgwGP();
                    zzfVar.mo30704lCixm();
                    zzfVar.mo30713qkFVOXoB();
                    r15 = 0;
                    r15 = 0;
                    iMo30947lCixm = zzbfVarMo30699DjtfZs3.mo30947lCixm(iMo30712RSAaYbLdHgwGP3, 0, false);
                    i13 = -1;
                    if (iMo30947lCixm != -1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                }
                Mo30699DjtfZs = zzfVar.mo30699DjtfZs();
                if (Mo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
                    r5 = r15;
                } else {
                    iMo30712RSAaYbLdHgwGP = zzfVar.mo30712RSAaYbLdHgwGP();
                    zzfVar.mo30704lCixm();
                    zzfVar.mo30713qkFVOXoB();
                    if (Mo30699DjtfZs.mo30950puWeUzyhK(iMo30712RSAaYbLdHgwGP, r15, r15) != i13) {
                        r5 = 1;
                    } else {
                        r5 = r15;
                    }
                }
                zzbfVarMo30699DjtfZs4 = zzfVar.mo30699DjtfZs();
                if (!zzbfVarMo30699DjtfZs4.m30953qkFVOXoBRSAaY()) {
                    j2 = 0;
                    boolean z16 = zzbfVarMo30699DjtfZs4.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).m30876EcrQTnpuWeUzy();
                    zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
                    if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY() && zzbfVarMo30699DjtfZs5.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, j2).f29153puWeUzyhK) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
                    zzaw zzawVar = new zzaw();
                    zzawVar.m30245RSAaYb(zzaxVar2);
                    boolean z17 = !zMo30700lCixm;
                    zzawVar.m30244EcrQTnpuWeUzy(4, z17);
                    if (z6 || zMo30700lCixm) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(5, z9);
                    if (z7 || zMo30700lCixm) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(6, z10);
                    if (!zM30953qkFVOXoBRSAaY || (!(z7 || !z16 || z6) || zMo30700lCixm)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(7, z11);
                    if (r5 != 0 || zMo30700lCixm) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(8, z12);
                    if (!zM30953qkFVOXoBRSAaY || ((r5 == 0 && !(z16 && z8)) || zMo30700lCixm)) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(9, z13);
                    zzawVar.m30244EcrQTnpuWeUzy(10, z17);
                    if (z6 || zMo30700lCixm) {
                        i14 = 11;
                        z14 = false;
                    } else {
                        i14 = 11;
                        z14 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(i14, z14);
                    if (z6 || zMo30700lCixm) {
                        i15 = 12;
                        z15 = false;
                    } else {
                        i15 = 12;
                        z15 = true;
                    }
                    zzawVar.m30244EcrQTnpuWeUzy(i15, z15);
                    zzaxVarM30248oBRSAaY = zzawVar.m30248oBRSAaY();
                    this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
                    if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                        this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                            @Override // com.google.android.gms.internal.ads.zzea
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                                this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj9);
                            }
                        });
                    }
                    this.f43957qkFVOXoB.m34705jtfZsNJMlC();
                }
                j2 = 0;
                zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
                if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
                zzaw zzawVar2 = new zzaw();
                zzawVar2.m30245RSAaYb(zzaxVar2);
                boolean z18 = !zMo30700lCixm;
                zzawVar2.m30244EcrQTnpuWeUzy(4, z18);
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(5, z9);
                if (z7) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(6, z10);
                if (zM30953qkFVOXoBRSAaY) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(7, z11);
                if (r5 != 0) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(8, z12);
                if (zM30953qkFVOXoBRSAaY) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(9, z13);
                zzawVar2.m30244EcrQTnpuWeUzy(10, z18);
                if (z6) {
                    i14 = 11;
                    z14 = false;
                } else {
                    i14 = 11;
                    z14 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(i14, z14);
                if (z6) {
                    i15 = 12;
                    z15 = false;
                } else {
                    i15 = 12;
                    z15 = false;
                }
                zzawVar2.m30244EcrQTnpuWeUzy(i15, z15);
                zzaxVarM30248oBRSAaY = zzawVar2.m30248oBRSAaY();
                this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
                if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                    this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                        @Override // com.google.android.gms.internal.ads.zzea
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                        public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                            this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj9);
                        }
                    });
                }
                this.f43957qkFVOXoB.m34705jtfZsNJMlC();
            }
            zzbbVar2 = zzbbVar;
            zzbfVarMo30699DjtfZs3 = zzfVar.mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs3.m30953qkFVOXoBRSAaY()) {
                i13 = -1;
                r15 = 0;
                z7 = false;
            } else {
                int iMo30712RSAaYbLdHgwGP4 = zzfVar.mo30712RSAaYbLdHgwGP();
                zzfVar.mo30704lCixm();
                zzfVar.mo30713qkFVOXoB();
                r15 = 0;
                r15 = 0;
                iMo30947lCixm = zzbfVarMo30699DjtfZs3.mo30947lCixm(iMo30712RSAaYbLdHgwGP4, 0, false);
                i13 = -1;
                if (iMo30947lCixm != -1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            Mo30699DjtfZs = zzfVar.mo30699DjtfZs();
            if (Mo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
                r5 = r15;
            } else {
                iMo30712RSAaYbLdHgwGP = zzfVar.mo30712RSAaYbLdHgwGP();
                zzfVar.mo30704lCixm();
                zzfVar.mo30713qkFVOXoB();
                if (Mo30699DjtfZs.mo30950puWeUzyhK(iMo30712RSAaYbLdHgwGP, r15, r15) != i13) {
                    r5 = 1;
                } else {
                    r5 = r15;
                }
            }
            zzbfVarMo30699DjtfZs4 = zzfVar.mo30699DjtfZs();
            if (!zzbfVarMo30699DjtfZs4.m30953qkFVOXoBRSAaY()) {
                j2 = 0;
                if (zzbfVarMo30699DjtfZs4.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).m30876EcrQTnpuWeUzy()) {
                }
                zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
                if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
                zzaw zzawVar3 = new zzaw();
                zzawVar3.m30245RSAaYb(zzaxVar2);
                boolean z19 = !zMo30700lCixm;
                zzawVar3.m30244EcrQTnpuWeUzy(4, z19);
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(5, z9);
                if (z7) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(6, z10);
                if (zM30953qkFVOXoBRSAaY) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(7, z11);
                if (r5 != 0) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(8, z12);
                if (zM30953qkFVOXoBRSAaY) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(9, z13);
                zzawVar3.m30244EcrQTnpuWeUzy(10, z19);
                if (z6) {
                    i14 = 11;
                    z14 = false;
                } else {
                    i14 = 11;
                    z14 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(i14, z14);
                if (z6) {
                    i15 = 12;
                    z15 = false;
                } else {
                    i15 = 12;
                    z15 = false;
                }
                zzawVar3.m30244EcrQTnpuWeUzy(i15, z15);
                zzaxVarM30248oBRSAaY = zzawVar3.m30248oBRSAaY();
                this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
                if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                    this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                        @Override // com.google.android.gms.internal.ads.zzea
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                        public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                            this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj9);
                        }
                    });
                }
                this.f43957qkFVOXoB.m34705jtfZsNJMlC();
            }
            j2 = 0;
            zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                z8 = false;
            } else {
                z8 = false;
            }
            zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
            zzaw zzawVar4 = new zzaw();
            zzawVar4.m30245RSAaYb(zzaxVar2);
            boolean z110 = !zMo30700lCixm;
            zzawVar4.m30244EcrQTnpuWeUzy(4, z110);
            if (z6) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(5, z9);
            if (z7) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(6, z10);
            if (zM30953qkFVOXoBRSAaY) {
                z11 = false;
            } else {
                z11 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(7, z11);
            if (r5 != 0) {
                z12 = false;
            } else {
                z12 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(8, z12);
            if (zM30953qkFVOXoBRSAaY) {
                z13 = false;
            } else {
                z13 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(9, z13);
            zzawVar4.m30244EcrQTnpuWeUzy(10, z110);
            if (z6) {
                i14 = 11;
                z14 = false;
            } else {
                i14 = 11;
                z14 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(i14, z14);
            if (z6) {
                i15 = 12;
                z15 = false;
            } else {
                i15 = 12;
                z15 = false;
            }
            zzawVar4.m30244EcrQTnpuWeUzy(i15, z15);
            zzaxVarM30248oBRSAaY = zzawVar4.m30248oBRSAaY();
            this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
            if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                        this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj9);
                    }
                });
            }
            this.f43957qkFVOXoB.m34705jtfZsNJMlC();
        }
        i4 = 3;
        pair = new Pair(Boolean.FALSE, -1);
        i6 = i18;
        i5 = 0;
        z3 = z;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (zzbfVar.m30953qkFVOXoBRSAaY()) {
                zzakVar = zzbfVar.mo30788EcrQTnpuWeUzy(zzbfVar.mo30948RSAaYbLdHgwGP(zzmsVar.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX, this.f43955RSAaYbLdHgwGP).f29110ixm, this.f38665zyhKqkFVOX, 0L).f29152ixm;
            } else {
                zzakVar = null;
            }
            this.f43981tfZsNJMlCixm = zzan.f27542RSAaY;
        } else {
            zzakVar = null;
        }
        if (zBooleanValue) {
            zzamVarM29763zyhKqkFVOX = this.f43981tfZsNJMlCixm.m29763zyhKqkFVOX();
            list = zzmsVar.f44178fZsNJMl;
            while (i8 < list.size()) {
                zzapVar = (zzap) list.get(i8);
                while (i9 < zzapVar.m29917zyhKqkFVOX()) {
                    zzapVar.m29914EcrQTnpuWeUzy(i9).mo29511zyhKqkFVOX(zzamVarM29763zyhKqkFVOX);
                }
            }
            this.f43981tfZsNJMlCixm = zzamVarM29763zyhKqkFVOX.m29712Cixm();
        } else {
            zzamVarM29763zyhKqkFVOX = this.f43981tfZsNJMlCixm.m29763zyhKqkFVOX();
            list = zzmsVar.f44178fZsNJMl;
            while (i8 < list.size()) {
                zzapVar = (zzap) list.get(i8);
                while (i9 < zzapVar.m29917zyhKqkFVOX()) {
                    zzapVar.m29914EcrQTnpuWeUzy(i9).mo29511zyhKqkFVOX(zzamVarM29763zyhKqkFVOX);
                }
            }
            this.f43981tfZsNJMlCixm = zzamVarM29763zyhKqkFVOX.m29712Cixm();
        }
        zzbfVarMo30699DjtfZs = mo30699DjtfZs();
        if (zzbfVarMo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
            zzanVarM29712Cixm = this.f43981tfZsNJMlCixm;
        } else {
            zzak zzakVar5 = zzbfVarMo30699DjtfZs.mo30788EcrQTnpuWeUzy(mo30712RSAaYbLdHgwGP(), this.f38665zyhKqkFVOX, 0L).f29152ixm;
            zzam zzamVarM29763zyhKqkFVOX3 = this.f43981tfZsNJMlCixm.m29763zyhKqkFVOX();
            zzamVarM29763zyhKqkFVOX3.m29689YbLdHgwGPDjtfZsN(zzakVar5.f27057RSAaYb);
            zzanVarM29712Cixm = zzamVarM29763zyhKqkFVOX3.m29712Cixm();
        }
        zEquals = zzanVarM29712Cixm.equals(this.f43964YbLdHgw);
        this.f43964YbLdHgw = zzanVarM29712Cixm;
        if (zzmsVar2.f44176DjtfZs != zzmsVar.f44176DjtfZs) {
            i10 = 1;
        } else {
            i10 = i5;
        }
        if (zzmsVar2.f44194oBRSAaY != zzmsVar.f44194oBRSAaY) {
            i11 = 1;
        } else {
            i11 = i5;
        }
        if (i11 == 0) {
            m40216fZsNJMlCixm();
        } else {
            m40216fZsNJMlCixm();
        }
        if (zzmsVar2.f44191qkFVOXoBRSAaY != zzmsVar.f44191qkFVOXoBRSAaY) {
            i12 = 1;
        } else {
            i12 = i5;
        }
        if (!zEquals2) {
            this.f43957qkFVOXoB.m34707oBRSAaY(i5, new zzea() { // from class: com.google.android.gms.internal.ads.zzkx
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj9) {
                    int i22 = zzlh.f43928MlCixm;
                    ((zzaz) obj9).mo30606kFVOXoBRSAaY(zzmsVar.f44187zyhKqkFVOX, i);
                }
            });
        }
        if (z3) {
            zzbdVar = new zzbd();
            if (r6.m30953qkFVOXoBRSAaY()) {
                Object obj9 = zzmsVar2.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX;
                r6.mo30948RSAaYbLdHgwGP(obj9, zzbdVar);
                int i22 = zzbdVar.f29110ixm;
                int iMo30793oBRSAaY2 = r6.mo30793oBRSAaY(obj9);
                zzbe zzbeVar4 = this.f38665zyhKqkFVOX;
                obj = r6.mo30788EcrQTnpuWeUzy(i22, zzbeVar4, 0L).f29154zyhKqkFVOX;
                zzakVar2 = zzbeVar4.f29152ixm;
                obj2 = obj9;
                i16 = i22;
                i17 = iMo30793oBRSAaY2;
            } else {
                i16 = i3;
                i17 = i16;
                obj = null;
                zzakVar2 = null;
                obj2 = null;
            }
            if (i6 == 0) {
                zzxkVar = zzmsVar2.f44175EcrQTnpuWeUzy;
                if (zzxkVar.m41252EcrQTnpuWeUzy()) {
                    jM40211EcrQTnpuW = zzbdVar.m30811puWeUzyhK(zzxkVar.f45070EcrQTnpuWeUzy, zzxkVar.f45072ixm);
                    jM40211EcrQTnpuW2 = m40211EcrQTnpuW(zzmsVar2);
                } else {
                    if (zzxkVar.f45074oBRSAaY != -1) {
                        jM40211EcrQTnpuW = m40211EcrQTnpuW(this.f43963YbLdHgwG);
                    } else {
                        jM40211EcrQTnpuW = zzbdVar.f29109RSAaYb;
                    }
                    jM40211EcrQTnpuW2 = jM40211EcrQTnpuW;
                }
            } else if (zzmsVar2.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                jM40211EcrQTnpuW = zzmsVar2.f44181DjtfZsNJMl;
                jM40211EcrQTnpuW2 = m40211EcrQTnpuW(zzmsVar2);
            } else {
                jM40211EcrQTnpuW = zzmsVar2.f44181DjtfZsNJMl;
                jM40211EcrQTnpuW2 = jM40211EcrQTnpuW;
            }
            String str3 = zzfl.f39469zyhKqkFVOX;
            zzxk zzxkVar6 = zzmsVar2.f44175EcrQTnpuWeUzy;
            final zzba zzbaVar3 = new zzba(obj, i16, zzakVar2, obj2, i17, zzfl.m35696sNJMlCixm(jM40211EcrQTnpuW), zzfl.m35696sNJMlCixm(jM40211EcrQTnpuW2), zzxkVar6.f45070EcrQTnpuWeUzy, zzxkVar6.f45072ixm);
            iMo30712RSAaYbLdHgwGP2 = mo30712RSAaYbLdHgwGP();
            iMo30709lCixm = mo30709lCixm();
            if (this.f43963YbLdHgwG.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) {
                zzms zzmsVar4 = this.f43963YbLdHgwG;
                Object obj10 = zzmsVar4.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX;
                zzmsVar4.f44187zyhKqkFVOX.mo30948RSAaYbLdHgwGP(obj10, this.f43955RSAaYbLdHgwGP);
                iMo30709lCixm = this.f43963YbLdHgwG.f44187zyhKqkFVOX.mo30793oBRSAaY(obj10);
                zzbf zzbfVar3 = this.f43963YbLdHgwG.f44187zyhKqkFVOX;
                zzbe zzbeVar5 = this.f38665zyhKqkFVOX;
                obj4 = obj10;
                obj3 = zzbfVar3.mo30788EcrQTnpuWeUzy(iMo30712RSAaYbLdHgwGP2, zzbeVar5, 0L).f29154zyhKqkFVOX;
                zzakVar3 = zzbeVar5.f29152ixm;
            } else {
                obj3 = null;
                zzakVar3 = null;
                obj4 = null;
            }
            int i23 = iMo30709lCixm;
            jM35696sNJMlCixm = zzfl.m35696sNJMlCixm(j);
            if (this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                jM35696sNJMlCixm2 = zzfl.m35696sNJMlCixm(m40211EcrQTnpuW(this.f43963YbLdHgwG));
            } else {
                jM35696sNJMlCixm2 = jM35696sNJMlCixm;
            }
            zzxk zzxkVar7 = this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy;
            final zzba zzbaVar4 = new zzba(obj3, iMo30712RSAaYbLdHgwGP2, zzakVar3, obj4, i23, jM35696sNJMlCixm, jM35696sNJMlCixm2, zzxkVar7.f45070EcrQTnpuWeUzy, zzxkVar7.f45072ixm);
            this.f43957qkFVOXoB.m34707oBRSAaY(11, new zzea() { // from class: com.google.android.gms.internal.ads.zzky
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30612JMlC(zzbaVar3, zzbaVar4, i6);
                }
            });
        } else {
            i10 = i10;
            zEquals = zEquals;
            i11 = i11;
            i12 = i12;
        }
        if (zBooleanValue) {
            this.f43957qkFVOXoB.m34707oBRSAaY(1, new zzea() { // from class: com.google.android.gms.internal.ads.zzkz
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30604AaYbLdH(zzakVar, iIntValue);
                }
            });
        }
        zzjkVar = zzmsVar2.f44190jtfZsNJMlC;
        zzjkVar2 = zzmsVar.f44190jtfZsNJMlC;
        if (zzjkVar != zzjkVar2) {
            zzefVar = this.f43957qkFVOXoB;
            zzefVar.m34707oBRSAaY(10, new zzea() { // from class: com.google.android.gms.internal.ads.zzla
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30599EcrQTnpuW(zzmsVar.f44190jtfZsNJMlC);
                }
            });
            if (zzjkVar2 != null) {
                zzefVar.m34707oBRSAaY(10, new zzea() { // from class: com.google.android.gms.internal.ads.zzkf
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                        int i24 = zzlh.f43928MlCixm;
                        ((zzaz) obj11).mo30615jtfZsNJMl(zzmsVar.f44190jtfZsNJMlC);
                    }
                });
            }
        }
        zzabiVar = zzmsVar2.f44180lCixm;
        zzabiVar2 = zzmsVar.f44180lCixm;
        if (zzabiVar != zzabiVar2) {
            this.f43939lCixm.mo28956jtfZsNJMlC(zzabiVar2.f26289oBRSAaY);
            this.f43957qkFVOXoB.m34707oBRSAaY(2, new zzea() { // from class: com.google.android.gms.internal.ads.zzkg
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30597RSAaYbLdHg(zzmsVar.f44180lCixm.f26286RSAaYb);
                }
            });
        }
        if (!zEquals) {
            final zzan zzanVar2 = this.f43964YbLdHgw;
            this.f43957qkFVOXoB.m34707oBRSAaY(14, new zzea() { // from class: com.google.android.gms.internal.ads.zzkh
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30614oBRSAaYb(zzanVar2);
                }
            });
        }
        if (i12 != 0) {
            this.f43957qkFVOXoB.m34707oBRSAaY(i4, new zzea() { // from class: com.google.android.gms.internal.ads.zzki
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30601x30d4d93a(zzmsVar.f44191qkFVOXoBRSAaY);
                }
            });
        }
        if (i11 == 0) {
            this.f43957qkFVOXoB.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzkj
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    zzms zzmsVar5 = zzmsVar;
                    ((zzaz) obj11).mo30607SAaYbLdH(zzmsVar5.f44176DjtfZs, zzmsVar5.f44194oBRSAaY);
                }
            });
        } else {
            this.f43957qkFVOXoB.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzkj
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    zzms zzmsVar5 = zzmsVar;
                    ((zzaz) obj11).mo30607SAaYbLdH(zzmsVar5.f44176DjtfZs, zzmsVar5.f44194oBRSAaY);
                }
            });
        }
        if (i11 != 0) {
            this.f43957qkFVOXoB.m34707oBRSAaY(4, new zzea() { // from class: com.google.android.gms.internal.ads.zzkk
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30605LdHgwGPDjtfZ(zzmsVar.f44194oBRSAaY);
                }
            });
        }
        if (i10 == 0) {
            this.f43957qkFVOXoB.m34707oBRSAaY(5, new zzea() { // from class: com.google.android.gms.internal.ads.zzkl
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    zzms zzmsVar5 = zzmsVar;
                    ((zzaz) obj11).mo30608Cixm(zzmsVar5.f44176DjtfZs, zzmsVar5.f44183qkFVOXoB);
                }
            });
        } else {
            this.f43957qkFVOXoB.m34707oBRSAaY(5, new zzea() { // from class: com.google.android.gms.internal.ads.zzkl
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    zzms zzmsVar5 = zzmsVar;
                    ((zzaz) obj11).mo30608Cixm(zzmsVar5.f44176DjtfZs, zzmsVar5.f44183qkFVOXoB);
                }
            });
        }
        if (zzmsVar2.f44189zyhKq != zzmsVar.f44189zyhKq) {
            this.f43957qkFVOXoB.m34707oBRSAaY(6, new zzea() { // from class: com.google.android.gms.internal.ads.zzkm
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30603OXoBRS(zzmsVar.f44189zyhKq);
                }
            });
        }
        if (zzmsVar2.m40447fZsNJMl() != zzmsVar.m40447fZsNJMl()) {
            this.f43957qkFVOXoB.m34707oBRSAaY(7, new zzea() { // from class: com.google.android.gms.internal.ads.zzkn
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30600(zzmsVar.m40447fZsNJMl());
                }
            });
        }
        if (!zzmsVar2.f44182RSAaYbLdHgwGP.equals(zzmsVar.f44182RSAaYbLdHgwGP)) {
            this.f43957qkFVOXoB.m34707oBRSAaY(12, new zzea() { // from class: com.google.android.gms.internal.ads.zzko
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    int i24 = zzlh.f43928MlCixm;
                    ((zzaz) obj11).mo30611MlCixm(zzmsVar.f44182RSAaYbLdHgwGP);
                }
            });
        }
        zzaxVar = this.f43953OXoBRSAa;
        zzbbVar = this.f43971jtfZsNJMlC;
        zzax zzaxVar3 = this.f43961ixm;
        String str4 = zzfl.f39469zyhKqkFVOX;
        boolean zMo30700lCixm2 = zzbbVar.mo30700lCixm();
        zzfVar = (zzf) zzbbVar;
        zzbfVarMo30699DjtfZs2 = zzfVar.mo30699DjtfZs();
        if (!zzbfVarMo30699DjtfZs2.m30953qkFVOXoBRSAaY()) {
            zzbbVar2 = zzbbVar;
            if (zzbfVarMo30699DjtfZs2.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).f29158qkFVOXoBRSAaY) {
            }
            zzbfVarMo30699DjtfZs3 = zzfVar.mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs3.m30953qkFVOXoBRSAaY()) {
                i13 = -1;
                r15 = 0;
                z7 = false;
            } else {
                int iMo30712RSAaYbLdHgwGP5 = zzfVar.mo30712RSAaYbLdHgwGP();
                zzfVar.mo30704lCixm();
                zzfVar.mo30713qkFVOXoB();
                r15 = 0;
                r15 = 0;
                iMo30947lCixm = zzbfVarMo30699DjtfZs3.mo30947lCixm(iMo30712RSAaYbLdHgwGP5, 0, false);
                i13 = -1;
                if (iMo30947lCixm != -1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            Mo30699DjtfZs = zzfVar.mo30699DjtfZs();
            if (Mo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
                r5 = r15;
            } else {
                iMo30712RSAaYbLdHgwGP = zzfVar.mo30712RSAaYbLdHgwGP();
                zzfVar.mo30704lCixm();
                zzfVar.mo30713qkFVOXoB();
                if (Mo30699DjtfZs.mo30950puWeUzyhK(iMo30712RSAaYbLdHgwGP, r15, r15) != i13) {
                    r5 = 1;
                } else {
                    r5 = r15;
                }
            }
            zzbfVarMo30699DjtfZs4 = zzfVar.mo30699DjtfZs();
            if (!zzbfVarMo30699DjtfZs4.m30953qkFVOXoBRSAaY()) {
                j2 = 0;
                if (zzbfVarMo30699DjtfZs4.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).m30876EcrQTnpuWeUzy()) {
                }
                zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
                if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
                zzaw zzawVar5 = new zzaw();
                zzawVar5.m30245RSAaYb(zzaxVar3);
                boolean z111 = !zMo30700lCixm2;
                zzawVar5.m30244EcrQTnpuWeUzy(4, z111);
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(5, z9);
                if (z7) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(6, z10);
                if (zM30953qkFVOXoBRSAaY) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(7, z11);
                if (r5 != 0) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(8, z12);
                if (zM30953qkFVOXoBRSAaY) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(9, z13);
                zzawVar5.m30244EcrQTnpuWeUzy(10, z111);
                if (z6) {
                    i14 = 11;
                    z14 = false;
                } else {
                    i14 = 11;
                    z14 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(i14, z14);
                if (z6) {
                    i15 = 12;
                    z15 = false;
                } else {
                    i15 = 12;
                    z15 = false;
                }
                zzawVar5.m30244EcrQTnpuWeUzy(i15, z15);
                zzaxVarM30248oBRSAaY = zzawVar5.m30248oBRSAaY();
                this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
                if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                    this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                        @Override // com.google.android.gms.internal.ads.zzea
                        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                        public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                            this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj11);
                        }
                    });
                }
                this.f43957qkFVOXoB.m34705jtfZsNJMlC();
            }
            j2 = 0;
            zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                z8 = false;
            } else {
                z8 = false;
            }
            zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
            zzaw zzawVar6 = new zzaw();
            zzawVar6.m30245RSAaYb(zzaxVar3);
            boolean z112 = !zMo30700lCixm2;
            zzawVar6.m30244EcrQTnpuWeUzy(4, z112);
            if (z6) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(5, z9);
            if (z7) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(6, z10);
            if (zM30953qkFVOXoBRSAaY) {
                z11 = false;
            } else {
                z11 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(7, z11);
            if (r5 != 0) {
                z12 = false;
            } else {
                z12 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(8, z12);
            if (zM30953qkFVOXoBRSAaY) {
                z13 = false;
            } else {
                z13 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(9, z13);
            zzawVar6.m30244EcrQTnpuWeUzy(10, z112);
            if (z6) {
                i14 = 11;
                z14 = false;
            } else {
                i14 = 11;
                z14 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(i14, z14);
            if (z6) {
                i15 = 12;
                z15 = false;
            } else {
                i15 = 12;
                z15 = false;
            }
            zzawVar6.m30244EcrQTnpuWeUzy(i15, z15);
            zzaxVarM30248oBRSAaY = zzawVar6.m30248oBRSAaY();
            this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
            if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                        this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj11);
                    }
                });
            }
            this.f43957qkFVOXoB.m34705jtfZsNJMlC();
        }
        zzbbVar2 = zzbbVar;
        zzbfVarMo30699DjtfZs3 = zzfVar.mo30699DjtfZs();
        if (zzbfVarMo30699DjtfZs3.m30953qkFVOXoBRSAaY()) {
            i13 = -1;
            r15 = 0;
            z7 = false;
        } else {
            int iMo30712RSAaYbLdHgwGP6 = zzfVar.mo30712RSAaYbLdHgwGP();
            zzfVar.mo30704lCixm();
            zzfVar.mo30713qkFVOXoB();
            r15 = 0;
            r15 = 0;
            iMo30947lCixm = zzbfVarMo30699DjtfZs3.mo30947lCixm(iMo30712RSAaYbLdHgwGP6, 0, false);
            i13 = -1;
            if (iMo30947lCixm != -1) {
                z7 = true;
            } else {
                z7 = false;
            }
        }
        Mo30699DjtfZs = zzfVar.mo30699DjtfZs();
        if (Mo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
            r5 = r15;
        } else {
            iMo30712RSAaYbLdHgwGP = zzfVar.mo30712RSAaYbLdHgwGP();
            zzfVar.mo30704lCixm();
            zzfVar.mo30713qkFVOXoB();
            if (Mo30699DjtfZs.mo30950puWeUzyhK(iMo30712RSAaYbLdHgwGP, r15, r15) != i13) {
                r5 = 1;
            } else {
                r5 = r15;
            }
        }
        zzbfVarMo30699DjtfZs4 = zzfVar.mo30699DjtfZs();
        if (!zzbfVarMo30699DjtfZs4.m30953qkFVOXoBRSAaY()) {
            j2 = 0;
            if (zzbfVarMo30699DjtfZs4.mo30788EcrQTnpuWeUzy(zzfVar.mo30712RSAaYbLdHgwGP(), zzfVar.f38665zyhKqkFVOX, 0L).m30876EcrQTnpuWeUzy()) {
            }
            zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
                z8 = false;
            } else {
                z8 = false;
            }
            zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
            zzaw zzawVar7 = new zzaw();
            zzawVar7.m30245RSAaYb(zzaxVar3);
            boolean z113 = !zMo30700lCixm2;
            zzawVar7.m30244EcrQTnpuWeUzy(4, z113);
            if (z6) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(5, z9);
            if (z7) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(6, z10);
            if (zM30953qkFVOXoBRSAaY) {
                z11 = false;
            } else {
                z11 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(7, z11);
            if (r5 != 0) {
                z12 = false;
            } else {
                z12 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(8, z12);
            if (zM30953qkFVOXoBRSAaY) {
                z13 = false;
            } else {
                z13 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(9, z13);
            zzawVar7.m30244EcrQTnpuWeUzy(10, z113);
            if (z6) {
                i14 = 11;
                z14 = false;
            } else {
                i14 = 11;
                z14 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(i14, z14);
            if (z6) {
                i15 = 12;
                z15 = false;
            } else {
                i15 = 12;
                z15 = false;
            }
            zzawVar7.m30244EcrQTnpuWeUzy(i15, z15);
            zzaxVarM30248oBRSAaY = zzawVar7.m30248oBRSAaY();
            this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
            if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
                this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                        this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj11);
                    }
                });
            }
            this.f43957qkFVOXoB.m34705jtfZsNJMlC();
        }
        j2 = 0;
        zzbfVarMo30699DjtfZs5 = zzfVar.mo30699DjtfZs();
        if (zzbfVarMo30699DjtfZs5.m30953qkFVOXoBRSAaY()) {
            z8 = false;
        } else {
            z8 = false;
        }
        zM30953qkFVOXoBRSAaY = zzbbVar2.mo30699DjtfZs().m30953qkFVOXoBRSAaY();
        zzaw zzawVar8 = new zzaw();
        zzawVar8.m30245RSAaYb(zzaxVar3);
        boolean z114 = !zMo30700lCixm2;
        zzawVar8.m30244EcrQTnpuWeUzy(4, z114);
        if (z6) {
            z9 = false;
        } else {
            z9 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(5, z9);
        if (z7) {
            z10 = false;
        } else {
            z10 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(6, z10);
        if (zM30953qkFVOXoBRSAaY) {
            z11 = false;
        } else {
            z11 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(7, z11);
        if (r5 != 0) {
            z12 = false;
        } else {
            z12 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(8, z12);
        if (zM30953qkFVOXoBRSAaY) {
            z13 = false;
        } else {
            z13 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(9, z13);
        zzawVar8.m30244EcrQTnpuWeUzy(10, z114);
        if (z6) {
            i14 = 11;
            z14 = false;
        } else {
            i14 = 11;
            z14 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(i14, z14);
        if (z6) {
            i15 = 12;
            z15 = false;
        } else {
            i15 = 12;
            z15 = false;
        }
        zzawVar8.m30244EcrQTnpuWeUzy(i15, z15);
        zzaxVarM30248oBRSAaY = zzawVar8.m30248oBRSAaY();
        this.f43953OXoBRSAa = zzaxVarM30248oBRSAaY;
        if (!zzaxVarM30248oBRSAaY.equals(zzaxVar)) {
            this.f43957qkFVOXoB.m34707oBRSAaY(13, new zzea() { // from class: com.google.android.gms.internal.ads.zzkq
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj11) {
                    this.f43902zyhKqkFVOX.m40227ZsNJMlCixm((zzaz) obj11);
                }
            });
        }
        this.f43957qkFVOXoB.m34705jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final long mo30723zyhKqkFVOX() {
        m40239sNJMlC();
        if (!mo30700lCixm()) {
            zzbf zzbfVarMo30699DjtfZs = mo30699DjtfZs();
            if (zzbfVarMo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
                return -9223372036854775807L;
            }
            return zzfl.m35696sNJMlCixm(zzbfVarMo30699DjtfZs.mo30788EcrQTnpuWeUzy(mo30712RSAaYbLdHgwGP(), this.f38665zyhKqkFVOX, 0L).f29147DjtfZs);
        }
        zzms zzmsVar = this.f43963YbLdHgwG;
        zzxk zzxkVar = zzmsVar.f44175EcrQTnpuWeUzy;
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        Object obj = zzxkVar.f45073zyhKqkFVOX;
        zzbd zzbdVar = this.f43955RSAaYbLdHgwGP;
        zzbfVar.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
        return zzfl.m35696sNJMlCixm(zzbdVar.m30811puWeUzyhK(zzxkVar.f45070EcrQTnpuWeUzy, zzxkVar.f45072ixm));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo30724oBRSAaY() {
        m40239sNJMlC();
        zzms zzmsVar = this.f43963YbLdHgwG;
        if (zzmsVar.f44194oBRSAaY != 1) {
            return;
        }
        zzms zzmsVarM40451jtfZsNJMlC = zzmsVar.m40451jtfZsNJMlC(null);
        zzms zzmsVarM40212jtfZsNJMl = m40212jtfZsNJMl(zzmsVarM40451jtfZsNJMlC, true != zzmsVarM40451jtfZsNJMlC.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() ? 2 : 4);
        this.f43932lCixm++;
        this.f43931DjtfZs.m40308xm();
        m40244JMlC(zzmsVarM40212jtfZsNJMl, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final /* synthetic */ void m40246Cixm(int i, int i2, Object obj) {
        m40232HgwGPDjtf(1, 19, obj);
    }

    @Override // com.google.android.gms.internal.ads.zzjv
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final int mo40189jtfZsNJMlC() {
        m40239sNJMlC();
        int length = this.f43973qkFVOXoBRSAaY.length;
        return 2;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final /* synthetic */ Looper m40247Cixm() {
        return this.f43951DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final /* synthetic */ zzdm m40248tfZsNJMlCixm() {
        return this.f43942VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final zzmw m40249oBRSAaYb(zzmv zzmvVar) {
        int iM40220Cixm = m40220Cixm(this.f43963YbLdHgwG);
        zzbf zzbfVar = this.f43963YbLdHgwG.f44187zyhKqkFVOX;
        if (iM40220Cixm == -1) {
            iM40220Cixm = 0;
        }
        zzdo zzdoVar = this.f43947lCixm;
        zzlu zzluVar = this.f43931DjtfZs;
        return new zzmw(zzluVar, zzmvVar, zzbfVar, iM40220Cixm, zzdoVar, zzluVar.m40331bLdHgwGPDjtfZs());
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final int mo30725hKqkFVOX() {
        m40239sNJMlC();
        if (mo30700lCixm()) {
            return this.f43963YbLdHgwG.f44175EcrQTnpuWeUzy.f45072ixm;
        }
        return -1;
    }

    static {
        zzal.m29601EcrQTnpuWeUzy(xcsxTCsNzokgj.lqTqtW);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m40239sNJMlC() {
        this.f43933RSAaYb.m34172RSAaYb();
        Looper looper = this.f43951DjtfZsNJMl;
        if (Thread.currentThread() != looper.getThread()) {
            Object[] objArr = {Thread.currentThread().getName(), looper.getThread().getName()};
            String str = zzfl.f39469zyhKqkFVOX;
            String str2 = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", objArr);
            if (this.f43952x6428a58a) {
                throw new IllegalStateException(str2);
            }
            zzeg.m34737RSAaYb(DkmxfR.crJSIFlE, str2, this.f43968ixm ? null : new IllegalStateException());
            this.f43968ixm = true;
        }
    }
}
