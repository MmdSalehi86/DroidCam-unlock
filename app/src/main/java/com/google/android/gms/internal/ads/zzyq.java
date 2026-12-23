package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import com.vungle.ads.internal.protos.Sdk;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzyq implements zzxi, zzagb, zzabv, zzaca, zzza {

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static final zzv f45156x30d4d93a;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final Map f45157jtfZsNJMl;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f45160hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final long f45161lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public boolean f45162EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f45163;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public zzajd f45164xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public long f45165Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public zzxh f45166OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzun f45169VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public zzahb f45170LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzxu f45171RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzabl f45173zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f45174kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f45176SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long f45177ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f45178x6428a58a;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f45180YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f45181Cixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzyd f45183Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzhp f45184EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f45185YbLdHgwG;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean f45187zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzui f45188LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f45189MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f45190ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public int f45191JMlC;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f45193Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzyi f45194jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public zzyp f45195Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public long f45196tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Uri f45197hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final zzacd f45168EcrQTnpuWeU = new zzacd("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zzds f45172XoBRSAaYbLdHgw = new zzds(zzdo.f35818zyhKqkFVOX);

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Runnable f45175eUzyhK = new Runnable() { // from class: com.google.android.gms.internal.ads.zzym
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f45147hKqkFVOX.m41290lCixm();
        }
    };

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Runnable f45179OXoBRSAa = new Runnable() { // from class: com.google.android.gms.internal.ads.zzyj
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f45143hKqkFVOX.m41304xm();
        }
    };

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Handler f45186YbLdHgw = zzfl.m35705LdHgwGPDjtfZsNJM(null);

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public zzyo[] f45167zyhKq = new zzyo[0];

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public zzzb[] f45182sNJMlCixm = new zzzb[0];

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public zzyg[] f45192VOXoBRSAaYb = new zzyg[0];

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public long f45159RSAaYbLdHg = -9223372036854775807L;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f45158vIEcrQTnpuWeU = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f45157jtfZsNJMl = Collections.unmodifiableMap(map);
        zzt zztVar = new zzt();
        zztVar.m40843VOXoBRSAa("icy");
        zztVar.m40864xm("application/x-icy");
        f45156x30d4d93a = zztVar.m40858RSAaYbLdHgwGP();
    }

    public zzyq(Uri uri, zzhp zzhpVar, zzyd zzydVar, zzun zzunVar, zzui zzuiVar, zzabu zzabuVar, zzxu zzxuVar, zzyi zzyiVar, zzabl zzablVar, String str, int i, boolean z, int i2, zzv zzvVar, long j, zzacj zzacjVar) {
        this.f45197hKqkFVOX = uri;
        this.f45184EcrQTnpuWeUz = zzhpVar;
        this.f45169VOXoBRSAa = zzunVar;
        this.f45188LdHgwGPDjtfZsNJM = zzuiVar;
        this.f45171RSAaY = zzxuVar;
        this.f45194jtfZsNJMlC = zzyiVar;
        this.f45173zyhKqkFVO = zzablVar;
        this.f45161lCixm = i;
        this.f45183Cixm = zzydVar;
        this.f45177ZsNJMlCixm = j;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static int m41279x6428a58a(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            return i != 4 ? 0 : 2;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    public final void zzc() throws IOException {
        m41287LdHgwGPDjtfZ();
        if (this.f45162EcrQTnpuW && !this.f45193Cixm) {
            throw zzat.m30124EcrQTnpuWeUzy("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzahk mo29410EcrQTnpuWeUzy(int i, int i2) {
        return m41301YbLdHgw(new zzyo(i, false));
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final zzahk m41281vIEcrQTnpuWeU() {
        return m41301YbLdHgw(new zzyo(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final /* bridge */ /* synthetic */ void mo28998DjtfZs(zzabz zzabzVar, long j, long j2) {
        zzyh zzyhVar = (zzyh) zzabzVar;
        if (this.f45196tfZsNJMlCixm == -9223372036854775807L && this.f45170LdHgwGPDjtfZ != null) {
            long jM41297sNJMlCixm = m41297sNJMlCixm(true);
            long j3 = jM41297sNJMlCixm == Long.MIN_VALUE ? 0L : jM41297sNJMlCixm + 10000;
            this.f45196tfZsNJMlCixm = j3;
            this.f45194jtfZsNJMlC.mo41276zyhKqkFVOX(j3, this.f45170LdHgwGPDjtfZ, this.f45185YbLdHgwG);
        }
        zzim zzimVarM41275oBRSAaY = zzyhVar.m41275oBRSAaY();
        zzxb zzxbVar = new zzxb(zzyhVar.m41270RSAaYb(), zzyhVar.m41274qkFVOXoBRSAaY(), zzimVarM41275oBRSAaY.m40029RSAaYb(), zzimVarM41275oBRSAaY.m40031oBRSAaY(), j, j2, zzimVarM41275oBRSAaY.m40030ixm());
        zzyhVar.m41270RSAaYb();
        this.f45171RSAaY.m41263oBRSAaY(zzxbVar, new zzxg(1, -1, null, 0, null, zzfl.m35696sNJMlCixm(zzyhVar.m41273jtfZsNJMlC()), zzfl.m35696sNJMlCixm(this.f45196tfZsNJMlCixm)));
        this.f45162EcrQTnpuW = true;
        zzxh zzxhVar = this.f45166OXoBRS;
        zzxhVar.getClass();
        zzxhVar.mo40315puWeUzyhK(this);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ Handler m41282lCixm() {
        return this.f45186YbLdHgw;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo28999RSAaYb(zzabz zzabzVar, long j, long j2, int i) {
        zzxb zzxbVar;
        zzyh zzyhVar = (zzyh) zzabzVar;
        zzim zzimVarM41275oBRSAaY = zzyhVar.m41275oBRSAaY();
        if (i == 0) {
            long jM41270RSAaYb = zzyhVar.m41270RSAaYb();
            zzht zzhtVarM41274qkFVOXoBRSAaY = zzyhVar.m41274qkFVOXoBRSAaY();
            zzxbVar = new zzxb(jM41270RSAaYb, zzhtVarM41274qkFVOXoBRSAaY, zzhtVarM41274qkFVOXoBRSAaY.f42773zyhKqkFVOX, Collections.EMPTY_MAP, j, 0L, 0L);
        } else {
            zzxbVar = new zzxb(zzyhVar.m41270RSAaYb(), zzyhVar.m41274qkFVOXoBRSAaY(), zzimVarM41275oBRSAaY.m40029RSAaYb(), zzimVarM41275oBRSAaY.m40031oBRSAaY(), j, j2, zzimVarM41275oBRSAaY.m40030ixm());
        }
        this.f45171RSAaY.m41256RSAaYb(zzxbVar, new zzxg(1, -1, null, 0, null, zzfl.m35696sNJMlCixm(zzyhVar.m41273jtfZsNJMlC()), zzfl.m35696sNJMlCixm(this.f45196tfZsNJMlCixm)), i);
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo41206fZsNJMl(long j, boolean z) {
        if (this.f45190ixm) {
            return;
        }
        m41306Cixm();
        if (m41285zyhKq()) {
            return;
        }
        boolean[] zArr = this.f45195Cixm.f45154ixm;
        int length = this.f45182sNJMlCixm.length;
        for (int i = 0; i < length; i++) {
            this.f45182sNJMlCixm[i].m41357YbLdHgw(j, false, zArr[i]);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m41283xb13f1487() {
        zzyh zzyhVar = new zzyh(this, this.f45197hKqkFVOX, this.f45184EcrQTnpuWeUz, this.f45183Cixm, this, this.f45172XoBRSAaYbLdHgw);
        if (this.f45193Cixm) {
            zzgtj.m37382lCixm(m41285zyhKq());
            long j = this.f45196tfZsNJMlCixm;
            if (j != -9223372036854775807L && this.f45159RSAaYbLdHg > j) {
                this.f45162EcrQTnpuW = true;
                this.f45159RSAaYbLdHg = -9223372036854775807L;
                return;
            }
            zzahb zzahbVar = this.f45170LdHgwGPDjtfZ;
            zzahbVar.getClass();
            zzyhVar.m41271ixm(zzahbVar.mo29322ixm(this.f45159RSAaYbLdHg).f26783zyhKqkFVOX.f26787EcrQTnpuWeUzy, this.f45159RSAaYbLdHg);
            for (zzzb zzzbVar : this.f45182sNJMlCixm) {
                zzzbVar.m41349sNJMlCixm(this.f45159RSAaYbLdHg);
            }
            this.f45159RSAaYbLdHg = -9223372036854775807L;
        }
        this.f45191JMlC = m41305VOXoBRSAaYb();
        this.f45168EcrQTnpuWeU.m29015RSAaYb(zzyhVar, this, zzabu.m28997zyhKqkFVOX(this.f45158vIEcrQTnpuWeU));
    }

    @Override // com.google.android.gms.internal.ads.zzaca
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo29011EcrQTnpuWeU() {
        for (zzzb zzzbVar : this.f45182sNJMlCixm) {
            zzzbVar.m41346lCixm();
        }
        this.f45183Cixm.mo41194EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m41290lCixm() {
        int i;
        if (this.f45160hKqkFVOXoB || this.f45193Cixm || !this.f45180YbLdHgwGPDjtfZsN || this.f45170LdHgwGPDjtfZ == null) {
            return;
        }
        for (zzzb zzzbVar : this.f45182sNJMlCixm) {
            if (zzzbVar.m41366jtfZsNJMlC() == null) {
                return;
            }
        }
        this.f45172XoBRSAaYbLdHgw.m34171EcrQTnpuWeUzy();
        int length = this.f45182sNJMlCixm.length;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            zzv zzvVarM41366jtfZsNJMlC = this.f45182sNJMlCixm[i4].m41366jtfZsNJMlC();
            zzvVarM41366jtfZsNJMlC.getClass();
            int iM30069jtfZsNJMlC = zzas.m30069jtfZsNJMlC(zzvVarM41366jtfZsNJMlC.f44838EcrQTnpuWeU);
            int iM41279x6428a58a = m41279x6428a58a(iM30069jtfZsNJMlC);
            int iM41279x6428a58a2 = m41279x6428a58a(i2);
            if (iM41279x6428a58a > iM41279x6428a58a2) {
                i2 = iM30069jtfZsNJMlC;
            }
            if (iM41279x6428a58a > iM41279x6428a58a2) {
                i3 = i4;
            }
        }
        zzbg[] zzbgVarArr = new zzbg[length];
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            zzv zzvVarM41366jtfZsNJMlC2 = this.f45182sNJMlCixm[i5].m41366jtfZsNJMlC();
            zzvVarM41366jtfZsNJMlC2.getClass();
            String str = zzvVarM41366jtfZsNJMlC2.f44838EcrQTnpuWeU;
            boolean zM30068zyhKqkFVOX = zzas.m30068zyhKqkFVOX(str);
            boolean z = zM30068zyhKqkFVOX || zzas.m30062EcrQTnpuWeUzy(str);
            zArr[i5] = z;
            this.f45178x6428a58a = z | this.f45178x6428a58a;
            this.f45190ixm = this.f45177ZsNJMlCixm != -9223372036854775807L && length == 1 && zzas.m30066ixm(str);
            zzajd zzajdVar = this.f45164xb13f1487;
            if (zzajdVar != null) {
                if (zM30068zyhKqkFVOX || this.f45167zyhKq[i5].f45150EcrQTnpuWeUzy) {
                    zzap zzapVar = zzvVarM41366jtfZsNJMlC2.f44833DjtfZs;
                    zzap zzapVar2 = zzapVar == null ? new zzap(-9223372036854775807L, zzajdVar) : zzapVar.m29919qkFVOXoBRSAaY(zzajdVar);
                    zzt zztVarM41078zyhKqkFVOX = zzvVarM41366jtfZsNJMlC2.m41078zyhKqkFVOX();
                    zztVarM41078zyhKqkFVOX.m40832x30d4d93a(zzapVar2);
                    zzvVarM41366jtfZsNJMlC2 = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
                }
                if (zM30068zyhKqkFVOX && zzvVarM41366jtfZsNJMlC2.f44859puWeUzyhK == -1 && zzvVarM41366jtfZsNJMlC2.f44840lCixm == -1 && (i = zzajdVar.f26999zyhKqkFVOX) != -1) {
                    zzt zztVarM41078zyhKqkFVOX2 = zzvVarM41366jtfZsNJMlC2.m41078zyhKqkFVOX();
                    zztVarM41078zyhKqkFVOX2.m40829EcrQTnpuW(i);
                    zzvVarM41366jtfZsNJMlC2 = zztVarM41078zyhKqkFVOX2.m40858RSAaYbLdHgwGP();
                }
            }
            zzv zzvVarM41075EcrQTnpuWeUzy = zzvVarM41366jtfZsNJMlC2.m41075EcrQTnpuWeUzy(this.f45169VOXoBRSAa.mo41022zyhKqkFVOX(zzvVarM41366jtfZsNJMlC2));
            if (i5 != i3) {
                zzt zztVarM41078zyhKqkFVOX3 = zzvVarM41075EcrQTnpuWeUzy.m41078zyhKqkFVOX();
                zztVarM41078zyhKqkFVOX3.m40840AaYbLdH(Integer.toString(i3));
                zzvVarM41075EcrQTnpuWeUzy = zztVarM41078zyhKqkFVOX3.m40858RSAaYbLdHgwGP();
            }
            zzbgVarArr[i5] = new zzbg(Integer.toString(i5), zzvVarM41075EcrQTnpuWeUzy);
            this.f45189MlCixm = zzvVarM41075EcrQTnpuWeUzy.f44866xm | this.f45189MlCixm;
            this.f45182sNJMlCixm[i5].m41362AaYbLdHgwGPDjtfZ(Long.MIN_VALUE);
        }
        this.f45195Cixm = new zzyp(new zzzn(zzbgVarArr), zArr);
        if (this.f45190ixm && this.f45196tfZsNJMlCixm == -9223372036854775807L) {
            this.f45196tfZsNJMlCixm = this.f45177ZsNJMlCixm;
            this.f45170LdHgwGPDjtfZ = new zzye(this, this.f45170LdHgwGPDjtfZ);
        }
        this.f45194jtfZsNJMlC.mo41276zyhKqkFVOX(this.f45196tfZsNJMlCixm, this.f45170LdHgwGPDjtfZ, this.f45185YbLdHgwG);
        this.f45193Cixm = true;
        zzxh zzxhVar = this.f45166OXoBRS;
        zzxhVar.getClass();
        zzxhVar.mo40279RSAaYb(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final long mo41207lCixm() {
        return mo41213YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m41285zyhKq() {
        return this.f45159RSAaYbLdHg != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ void m41286EcrQTnpuWeU(zzajd zzajdVar) {
        this.f45164xb13f1487 = zzajdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo29411VOXoBRSAa() {
        this.f45180YbLdHgwGPDjtfZsN = true;
        this.f45186YbLdHgw.post(this.f45175eUzyhK);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m41287LdHgwGPDjtfZ() throws IOException {
        this.f45168EcrQTnpuWeU.m29019puWeUzyhK(zzabu.m28997zyhKqkFVOX(this.f45158vIEcrQTnpuWeU));
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m41288XoBRSAaYbLdHgw(int i) {
        m41306Cixm();
        zzyp zzypVar = this.f45195Cixm;
        boolean[] zArr = zzypVar.f45153RSAaYb;
        if (zArr[i]) {
            return;
        }
        zzv zzvVarM31014zyhKqkFVOX = zzypVar.f45155zyhKqkFVOX.m41386zyhKqkFVOX(i).m31014zyhKqkFVOX(0);
        this.f45171RSAaY.m41259puWeUzyhK(new zzxg(1, zzas.m30069jtfZsNJMlC(zzvVarM31014zyhKqkFVOX.f44838EcrQTnpuWeU), zzvVarM31014zyhKqkFVOX, 0, null, zzfl.m35696sNJMlCixm(this.f45165Cixm), -9223372036854775807L));
        zArr[i] = true;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ Runnable m41289zyhKqkFVO() {
        return this.f45179OXoBRSAa;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m41291eUzyhK(int i) {
        m41306Cixm();
        if (this.f45174kFVOXoBRSAaY) {
            if ((!this.f45178x6428a58a || this.f45195Cixm.f45152EcrQTnpuWeUzy[i]) && !this.f45182sNJMlCixm[i].m41348ZsNJMlCixm(false)) {
                this.f45159RSAaYbLdHg = 0L;
                this.f45174kFVOXoBRSAaY = false;
                this.f45181Cixm = true;
                this.f45165Cixm = 0L;
                this.f45191JMlC = 0;
                for (zzzb zzzbVar : this.f45182sNJMlCixm) {
                    zzzbVar.m41363xm(false);
                }
                zzxh zzxhVar = this.f45166OXoBRS;
                zzxhVar.getClass();
                zzxhVar.mo40315puWeUzyhK(this);
            }
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ zzajd m41292ZsNJMlCixm() {
        return this.f45164xb13f1487;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final /* synthetic */ void m41293sNJMlCixm(zzahb zzahbVar) {
        this.f45170LdHgwGPDjtfZ = this.f45164xb13f1487 == null ? zzahbVar : new zzaha(-9223372036854775807L, 0L);
        this.f45196tfZsNJMlCixm = zzahbVar.mo29324zyhKqkFVOX();
        boolean z = false;
        if (!this.f45187zyhK && zzahbVar.mo29324zyhKqkFVOX() == -9223372036854775807L) {
            z = true;
        }
        this.f45185YbLdHgwG = z;
        this.f45158vIEcrQTnpuWeU = true == z ? 7 : 1;
        if (this.f45193Cixm) {
            this.f45194jtfZsNJMlC.mo41276zyhKqkFVOX(this.f45196tfZsNJMlCixm, zzahbVar, z);
        } else {
            m41290lCixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final /* bridge */ /* synthetic */ void mo29000DjtfZsNJMl(zzabz zzabzVar, long j, long j2, boolean z) {
        zzyh zzyhVar = (zzyh) zzabzVar;
        zzim zzimVarM41275oBRSAaY = zzyhVar.m41275oBRSAaY();
        zzxb zzxbVar = new zzxb(zzyhVar.m41270RSAaYb(), zzyhVar.m41274qkFVOXoBRSAaY(), zzimVarM41275oBRSAaY.m40029RSAaYb(), zzimVarM41275oBRSAaY.m40031oBRSAaY(), j, j2, zzimVarM41275oBRSAaY.m40030ixm());
        zzyhVar.m41270RSAaYb();
        this.f45171RSAaY.m41261jtfZsNJMlC(zzxbVar, new zzxg(1, -1, null, 0, null, zzfl.m35696sNJMlCixm(zzyhVar.m41273jtfZsNJMlC()), zzfl.m35696sNJMlCixm(this.f45196tfZsNJMlCixm)));
        if (z) {
            return;
        }
        for (zzzb zzzbVar : this.f45182sNJMlCixm) {
            zzzbVar.m41363xm(false);
        }
        if (this.f45176SAaYbLdH > 0) {
            zzxh zzxhVar = this.f45166OXoBRS;
            zzxhVar.getClass();
            zzxhVar.mo40315puWeUzyhK(this);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m41294OXoBRSAa() {
        return this.f45181Cixm || m41285zyhKq();
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m41295YbLdHgwGPDjtfZsN() {
        if (this.f45193Cixm) {
            for (zzzb zzzbVar : this.f45182sNJMlCixm) {
                zzzbVar.m41356EcrQTnpuWeUz();
            }
        }
        this.f45168EcrQTnpuWeU.m29022qkFVOXoBRSAaY(this);
        this.f45186YbLdHgw.removeCallbacksAndMessages(null);
        this.f45166OXoBRS = null;
        this.f45160hKqkFVOXoB = true;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final /* bridge */ /* synthetic */ zzabx mo29001RSAaYbLdHgwGP(zzabz zzabzVar, long j, long j2, IOException iOException, int i) {
        long jMin;
        zzabx zzabxVarM29012zyhKqkFVOX;
        zzahb zzahbVar;
        zzyh zzyhVar = (zzyh) zzabzVar;
        zzim zzimVarM41275oBRSAaY = zzyhVar.m41275oBRSAaY();
        zzxb zzxbVar = new zzxb(zzyhVar.m41270RSAaYb(), zzyhVar.m41274qkFVOXoBRSAaY(), zzimVarM41275oBRSAaY.m40029RSAaYb(), zzimVarM41275oBRSAaY.m40031oBRSAaY(), j, j2, zzimVarM41275oBRSAaY.m40030ixm());
        zzyhVar.m41273jtfZsNJMlC();
        String str = zzfl.f39469zyhKqkFVOX;
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
                break;
            }
            if ((cause instanceof zzat) || (cause instanceof FileNotFoundException) || (cause instanceof zzid) || (cause instanceof zzacc) || ((cause instanceof zzhq) && ((zzhq) cause).f42737hKqkFVOX == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            zzabxVarM29012zyhKqkFVOX = zzacd.f26339oBRSAaY;
        } else {
            int iM41305VOXoBRSAaYb = m41305VOXoBRSAaYb();
            boolean z = iM41305VOXoBRSAaYb > this.f45191JMlC;
            if (this.f45187zyhK || !((zzahbVar = this.f45170LdHgwGPDjtfZ) == null || zzahbVar.mo29324zyhKqkFVOX() == -9223372036854775807L)) {
                this.f45191JMlC = iM41305VOXoBRSAaYb;
            } else {
                boolean z2 = this.f45193Cixm;
                if (!z2 || m41294OXoBRSAa()) {
                    this.f45181Cixm = z2;
                    this.f45165Cixm = 0L;
                    this.f45191JMlC = 0;
                    for (zzzb zzzbVar : this.f45182sNJMlCixm) {
                        zzzbVar.m41363xm(false);
                    }
                    zzyhVar.m41271ixm(0L, 0L);
                } else {
                    this.f45174kFVOXoBRSAaY = true;
                    zzabxVarM29012zyhKqkFVOX = zzacd.f26338RSAaYb;
                }
            }
            zzabxVarM29012zyhKqkFVOX = zzacd.m29012zyhKqkFVOX(z, jMin);
        }
        boolean zM29005zyhKqkFVOX = zzabxVarM29012zyhKqkFVOX.m29005zyhKqkFVOX();
        this.f45171RSAaY.m41262qkFVOXoBRSAaY(zzxbVar, new zzxg(1, -1, null, 0, null, zzfl.m35696sNJMlCixm(zzyhVar.m41273jtfZsNJMlC()), zzfl.m35696sNJMlCixm(this.f45196tfZsNJMlCixm)), iOException, !zM29005zyhKqkFVOX);
        if (!zM29005zyhKqkFVOX) {
            zzyhVar.m41270RSAaYb();
        }
        return zzabxVarM29012zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo41296qkFVOXoB(zzv zzvVar) {
        this.f45186YbLdHgw.post(this.f45175eUzyhK);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final long m41297sNJMlCixm(boolean z) {
        int i = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            zzzb[] zzzbVarArr = this.f45182sNJMlCixm;
            if (i >= zzzbVarArr.length) {
                return jMax;
            }
            if (z) {
                jMax = Math.max(jMax, zzzbVarArr[i].m41345zyhKqkFVO());
            } else {
                zzyp zzypVar = this.f45195Cixm;
                zzypVar.getClass();
                if (zzypVar.f45154ixm[i]) {
                    jMax = Math.max(jMax, zzzbVarArr[i].m41345zyhKqkFVO());
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final /* synthetic */ long m41298Cixm() {
        return this.f45196tfZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final long mo41210ixm(zzaba[] zzabaVarArr, boolean[] zArr, zzzc[] zzzcVarArr, boolean[] zArr2, long j) {
        zzaba zzabaVar;
        m41306Cixm();
        zzyp zzypVar = this.f45195Cixm;
        zzzn zzznVar = zzypVar.f45155zyhKqkFVOX;
        boolean[] zArr3 = zzypVar.f45154ixm;
        int i = this.f45176SAaYbLdH;
        int i2 = 0;
        for (int i3 = 0; i3 < zzabaVarArr.length; i3++) {
            zzzc zzzcVar = zzzcVarArr[i3];
            if (zzzcVar != null && (zzabaVarArr[i3] == null || !zArr[i3])) {
                int iM41277RSAaYb = ((zzyn) zzzcVar).m41277RSAaYb();
                zzgtj.m37382lCixm(zArr3[iM41277RSAaYb]);
                this.f45176SAaYbLdH--;
                zArr3[iM41277RSAaYb] = false;
                zzzcVarArr[i3] = null;
            }
        }
        boolean z = !this.f45163 ? j == 0 || this.f45190ixm : i != 0;
        for (int i4 = 0; i4 < zzabaVarArr.length; i4++) {
            if (zzzcVarArr[i4] == null && (zzabaVar = zzabaVarArr[i4]) != null) {
                zzgtj.m37382lCixm(zzabaVar.mo28948ixm() == 1);
                zzgtj.m37382lCixm(zzabaVar.mo28949EcrQTnpuWeUz(0) == 0);
                int iM41384EcrQTnpuWeUzy = zzznVar.m41384EcrQTnpuWeUzy(zzabaVar.mo28950zyhKqkFVOX());
                zzgtj.m37382lCixm(!zArr3[iM41384EcrQTnpuWeUzy]);
                this.f45176SAaYbLdH++;
                zArr3[iM41384EcrQTnpuWeUzy] = true;
                this.f45189MlCixm = zzabaVar.zzc().f44866xm | this.f45189MlCixm;
                zzzcVarArr[i4] = new zzyn(this, iM41384EcrQTnpuWeUzy);
                zArr2[i4] = true;
                if (!z) {
                    zzzb zzzbVar = this.f45182sNJMlCixm[iM41384EcrQTnpuWeUzy];
                    z = (zzzbVar.m41360LdHgwGPDjtfZsNJM() == 0 || zzzbVar.m41344XoBRSAaYbLdHgw(j, true)) ? false : true;
                }
            }
        }
        if (this.f45176SAaYbLdH == 0) {
            this.f45174kFVOXoBRSAaY = false;
            this.f45181Cixm = false;
            this.f45189MlCixm = false;
            zzacd zzacdVar = this.f45168EcrQTnpuWeU;
            if (zzacdVar.m29023oBRSAaY()) {
                zzzb[] zzzbVarArr = this.f45182sNJMlCixm;
                int length = zzzbVarArr.length;
                while (i2 < length) {
                    zzzbVarArr[i2].m41340OXoBRS();
                    i2++;
                }
                zzacdVar.m29021jtfZsNJMlC();
            } else {
                this.f45162EcrQTnpuW = false;
                for (zzzb zzzbVar2 : this.f45182sNJMlCixm) {
                    zzzbVar2.m41363xm(false);
                }
            }
        } else if (z) {
            j = mo41217OXoBRSAaYbL(j);
            while (i2 < zzzcVarArr.length) {
                if (zzzcVarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f45163 = true;
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo41211ixm(long j) {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ long m41299EcrQTnpuWeUz(boolean z) {
        return m41297sNJMlCixm(true);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final int m41300YbLdHgwG(int i, long j) {
        if (m41294OXoBRSAa()) {
            return 0;
        }
        m41288XoBRSAaYbLdHgw(i);
        zzzb zzzbVar = this.f45182sNJMlCixm[i];
        int iM41347eUzyhK = zzzbVar.m41347eUzyhK(j, this.f45162EcrQTnpuW);
        zzzbVar.m41351OXoBRSAa(iM41347eUzyhK);
        if (iM41347eUzyhK != 0) {
            return iM41347eUzyhK;
        }
        m41291eUzyhK(i);
        return 0;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final zzahk m41301YbLdHgw(zzyo zzyoVar) {
        int length = this.f45182sNJMlCixm.length;
        for (int i = 0; i < length; i++) {
            if (zzyoVar.equals(this.f45167zyhKq[i])) {
                return this.f45182sNJMlCixm[i];
            }
        }
        if (this.f45180YbLdHgwGPDjtfZsN) {
            int i2 = zzyoVar.f45151zyhKqkFVOX;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 55);
            sb.append("Extractor added new track (id=");
            sb.append(i2);
            sb.append(") after finishing tracks.");
            zzeg.m34738ixm("ProgressiveMediaPeriod", sb.toString());
            return new zzafv();
        }
        zzzb zzzbVar = new zzzb(this.f45173zyhKqkFVO, this.f45169VOXoBRSAa, this.f45188LdHgwGPDjtfZsNJM);
        zzyg zzygVar = new zzyg(zzzbVar);
        zzzbVar.m41338xb13f1487(this);
        int i3 = length + 1;
        zzyo[] zzyoVarArr = (zzyo[]) Arrays.copyOf(this.f45167zyhKq, i3);
        zzyoVarArr[length] = zzyoVar;
        String str = zzfl.f39469zyhKqkFVOX;
        this.f45167zyhKq = zzyoVarArr;
        zzzb[] zzzbVarArr = (zzzb[]) Arrays.copyOf(this.f45182sNJMlCixm, i3);
        zzzbVarArr[length] = zzzbVar;
        this.f45182sNJMlCixm = zzzbVarArr;
        zzyg[] zzygVarArr = (zzyg[]) Arrays.copyOf(this.f45192VOXoBRSAaYb, i3);
        zzygVarArr[length] = zzygVar;
        this.f45192VOXoBRSAaYb = zzygVarArr;
        return zzygVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29412puWeUzyhK(final zzahb zzahbVar) {
        this.f45186YbLdHgw.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45145hKqkFVOX.m41293sNJMlCixm(zzahbVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo41212zyhKqkFVOX(zzma zzmaVar) {
        if (this.f45162EcrQTnpuW) {
            return false;
        }
        zzacd zzacdVar = this.f45168EcrQTnpuWeU;
        if (zzacdVar.m29013EcrQTnpuWeUzy() || this.f45174kFVOXoBRSAaY) {
            return false;
        }
        if (this.f45193Cixm && this.f45176SAaYbLdH == 0) {
            return false;
        }
        boolean zM34174zyhKqkFVOX = this.f45172XoBRSAaYbLdHgw.m34174zyhKqkFVOX();
        if (zzacdVar.m29023oBRSAaY()) {
            return zM34174zyhKqkFVOX;
        }
        m41283xb13f1487();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final long mo41213YbLdHgwGPDjtfZsN() {
        long jM41297sNJMlCixm;
        m41306Cixm();
        if (this.f45162EcrQTnpuW || this.f45176SAaYbLdH == 0) {
            return Long.MIN_VALUE;
        }
        if (m41285zyhKq()) {
            return this.f45159RSAaYbLdHg;
        }
        if (this.f45178x6428a58a) {
            int length = this.f45182sNJMlCixm.length;
            jM41297sNJMlCixm = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                zzyp zzypVar = this.f45195Cixm;
                if (zzypVar.f45152EcrQTnpuWeUzy[i] && zzypVar.f45154ixm[i] && !this.f45182sNJMlCixm[i].m41336lCixm()) {
                    jM41297sNJMlCixm = Math.min(jM41297sNJMlCixm, this.f45182sNJMlCixm[i].m41345zyhKqkFVO());
                }
            }
        } else {
            jM41297sNJMlCixm = Long.MAX_VALUE;
        }
        if (jM41297sNJMlCixm == Long.MAX_VALUE) {
            jM41297sNJMlCixm = m41297sNJMlCixm(false);
        }
        return jM41297sNJMlCixm == Long.MIN_VALUE ? this.f45165Cixm : jM41297sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean m41302ixm(int i) {
        return !m41294OXoBRSAa() && this.f45182sNJMlCixm[i].m41348ZsNJMlCixm(this.f45162EcrQTnpuW);
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo41214zyhKq() {
        return !this.f45162EcrQTnpuW && this.f45168EcrQTnpuWeU.m29023oBRSAaY() && this.f45172XoBRSAaYbLdHgw.m34175jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ void m41303AaYbLdHgwGPDjtfZ() {
        this.f45187zyhK = true;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final long mo41215jtfZsNJMlC() {
        if (this.f45189MlCixm) {
            this.f45189MlCixm = false;
        } else {
            if (!this.f45181Cixm) {
                return -9223372036854775807L;
            }
            if (!this.f45162EcrQTnpuW && m41305VOXoBRSAaYb() <= this.f45191JMlC) {
                return -9223372036854775807L;
            }
            this.f45181Cixm = false;
        }
        return this.f45165Cixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final /* synthetic */ void m41304xm() {
        if (this.f45160hKqkFVOXoB) {
            return;
        }
        zzxh zzxhVar = this.f45166OXoBRS;
        zzxhVar.getClass();
        zzxhVar.mo40315puWeUzyhK(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final zzzn mo41216qkFVOXoBRSAaY() {
        m41306Cixm();
        return this.f45195Cixm.f45155zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088 A[LOOP:1: B:38:0x0086->B:39:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[LOOP:2: B:43:0x009b->B:44:0x009d, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0083, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0094, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final long mo41217OXoBRSAaYbL(long j) {
        zzacd zzacdVar;
        int i;
        m41306Cixm();
        boolean[] zArr = this.f45195Cixm.f45152EcrQTnpuWeUzy;
        if (true != this.f45170LdHgwGPDjtfZ.mo29319EcrQTnpuWeUzy()) {
            j = 0;
        }
        this.f45181Cixm = false;
        long j2 = this.f45165Cixm;
        this.f45165Cixm = j;
        if (m41285zyhKq()) {
            this.f45159RSAaYbLdHg = j;
            return j;
        }
        if (this.f45158vIEcrQTnpuWeU == 7 || !(this.f45162EcrQTnpuW || this.f45168EcrQTnpuWeU.m29023oBRSAaY())) {
            this.f45174kFVOXoBRSAaY = false;
            this.f45159RSAaYbLdHg = j;
            this.f45162EcrQTnpuW = false;
            this.f45189MlCixm = false;
            zzacdVar = this.f45168EcrQTnpuWeU;
            if (zzacdVar.m29023oBRSAaY()) {
                zzacdVar.m29018ixm();
                for (zzzb zzzbVar : this.f45182sNJMlCixm) {
                    zzzbVar.m41363xm(false);
                }
                break;
            }
            for (zzzb zzzbVar2 : this.f45182sNJMlCixm) {
                zzzbVar2.m41340OXoBRS();
            }
            zzacdVar.m29021jtfZsNJMlC();
            return j;
        }
        int length = this.f45182sNJMlCixm.length;
        for (int i2 = 0; i2 < length; i2++) {
            zzzb zzzbVar3 = this.f45182sNJMlCixm[i2];
            if (this.f45192VOXoBRSAaYb[i2].m41269zyhKqkFVOX() && (zzzbVar3.m41360LdHgwGPDjtfZsNJM() != 0 || j2 != j)) {
                if (!(this.f45190ixm ? zzzbVar3.m41354Cixm(zzzbVar3.m41343RSAaY()) : zzzbVar3.m41344XoBRSAaYbLdHgw(j, this.f45162EcrQTnpuW)) && (zArr[i2] || !this.f45178x6428a58a)) {
                    this.f45174kFVOXoBRSAaY = false;
                    this.f45159RSAaYbLdHg = j;
                    this.f45162EcrQTnpuW = false;
                    this.f45189MlCixm = false;
                    zzacdVar = this.f45168EcrQTnpuWeU;
                    if (zzacdVar.m29023oBRSAaY()) {
                        zzacdVar.m29018ixm();
                        while (i < r2) {
                            zzzbVar.m41363xm(false);
                        }
                        break;
                        break;
                    }
                    while (i < r3) {
                        zzzbVar2.m41340OXoBRS();
                    }
                    zzacdVar.m29021jtfZsNJMlC();
                    return j;
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00db A[RETURN] */
    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final long mo41218zyhKqkFVOX(long j, zzni zzniVar) {
        long j2;
        boolean z;
        long j3;
        boolean z2;
        m41306Cixm();
        if (!this.f45170LdHgwGPDjtfZ.mo29319EcrQTnpuWeUzy()) {
            return 0L;
        }
        zzagz zzagzVarMo29322ixm = this.f45170LdHgwGPDjtfZ.mo29322ixm(j);
        zzahc zzahcVar = zzagzVarMo29322ixm.f26783zyhKqkFVOX;
        zzahc zzahcVar2 = zzagzVarMo29322ixm.f26782EcrQTnpuWeUzy;
        long j4 = zzniVar.f44239zyhKqkFVOX;
        if (j4 == 0) {
            if (zzniVar.f44238EcrQTnpuWeUzy == 0) {
                return j;
            }
            j4 = 0;
        }
        String str = zzfl.f39469zyhKqkFVOX;
        long j5 = j - j4;
        long j6 = Long.MAX_VALUE;
        long j7 = (((j4 ^ j) > 0L ? 1 : ((j4 ^ j) == 0L ? 0 : -1)) >= 0) | (((j ^ j5) > 0L ? 1 : ((j ^ j5) == 0L ? 0 : -1)) >= 0) ? j5 : ((j5 >>> 63) ^ 1) + Long.MAX_VALUE;
        long j8 = Long.MIN_VALUE;
        if (j7 != Long.MIN_VALUE) {
            if (j7 == Long.MAX_VALUE) {
                if (j5 != Long.MAX_VALUE) {
                    j7 = Long.MIN_VALUE;
                } else {
                    j7 = Long.MAX_VALUE;
                }
            }
        } else if (j5 == Long.MIN_VALUE) {
            j5 = Long.MIN_VALUE;
            if (j7 == Long.MAX_VALUE) {
                if (j5 != Long.MAX_VALUE) {
                    j7 = Long.MIN_VALUE;
                } else {
                    j7 = Long.MAX_VALUE;
                }
            }
        } else {
            j7 = Long.MIN_VALUE;
        }
        long j9 = zzniVar.f44238EcrQTnpuWeUzy;
        long j10 = j + j9;
        long j11 = (((j ^ j10) > 0L ? 1 : ((j ^ j10) == 0L ? 0 : -1)) >= 0) | (((j9 ^ j) > 0L ? 1 : ((j9 ^ j) == 0L ? 0 : -1)) < 0) ? j10 : ((j10 >>> 63) ^ 1) + Long.MAX_VALUE;
        if (j11 == Long.MIN_VALUE) {
            if (j10 == Long.MIN_VALUE) {
            }
            j2 = zzahcVar.f26788zyhKqkFVOX;
            if (j7 <= j2 || j2 > j6) {
                z = false;
            } else {
                z = true;
            }
            j3 = zzahcVar2.f26788zyhKqkFVOX;
            z2 = j7 > j3 && j3 <= j6;
            if (!z && z2) {
                if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                    return j2;
                }
                return j3;
            }
            if (!z) {
                if (z2) {
                    return j3;
                }
                return j7;
            }
            return j2;
        }
        j8 = j10;
        if (j11 == Long.MAX_VALUE) {
            int i = (j8 > Long.MAX_VALUE ? 1 : (j8 == Long.MAX_VALUE ? 0 : -1));
        } else {
            j6 = j11;
        }
        j2 = zzahcVar.f26788zyhKqkFVOX;
        if (j7 <= j2) {
            z = false;
        } else {
            z = false;
        }
        j3 = zzahcVar2.f26788zyhKqkFVOX;
        if (j7 > j3) {
        }
        if (!z) {
        }
        if (!z) {
            if (z2) {
                return j3;
            }
            return j7;
        }
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo41219oBRSAaY(zzxh zzxhVar, long j) {
        this.f45166OXoBRS = zzxhVar;
        this.f45172XoBRSAaYbLdHgw.m34174zyhKqkFVOX();
        m41283xb13f1487();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m41305VOXoBRSAaYb() {
        int iM41367hKqkFVOX = 0;
        for (zzzb zzzbVar : this.f45182sNJMlCixm) {
            iM41367hKqkFVOX += zzzbVar.m41367hKqkFVOX();
        }
        return iM41367hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m41306Cixm() {
        zzgtj.m37382lCixm(this.f45193Cixm);
        this.f45195Cixm.getClass();
        this.f45170LdHgwGPDjtfZ.getClass();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ long m41307jtfZsNJMlC() {
        return this.f45161lCixm;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m41308Cixm(int i) throws IOException {
        this.f45182sNJMlCixm[i].m41342VOXoBRSAa();
        m41287LdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final int m41309tfZsNJMlCixm(int i, zzlw zzlwVar, zziv zzivVar, int i2) {
        if (m41294OXoBRSAa()) {
            return -3;
        }
        m41288XoBRSAaYbLdHgw(i);
        int iM41341EcrQTnpuWeU = this.f45182sNJMlCixm[i].m41341EcrQTnpuWeU(zzlwVar, zzivVar, i2, this.f45162EcrQTnpuW);
        if (iM41341EcrQTnpuWeU == -3) {
            m41291eUzyhK(i);
        }
        return iM41341EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m41310hKqkFVOX() {
        this.f45186YbLdHgw.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45146hKqkFVOX.m41303AaYbLdHgwGPDjtfZ();
            }
        });
    }
}
