package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1683uWeUzyhKqkFVOX implements Closeable {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f20973vIEcrQTnpuWeU = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final C0848ki f20974;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Ml f20975lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public long f20976xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public long f20977OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public C0848ki f20978zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Ll f20979EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Map f20980VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final qkFVOXoBRSAaYb f20981LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f20982RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final InterfaceC0532de f20983XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f20984zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f20985eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Ll f20986ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public long f20987x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public long f20988OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public long f20989YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final C0848ki f20990sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Ll f20991Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ixm f20992EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final Set f20993YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public long f20994YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f20995LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public long f20996ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public long f20997VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public long f20998Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f20999jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final Socket f21000Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final RSAaYb f21001tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f21002hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C0848ki m22882zyhKqkFVOX() {
            return C1683uWeUzyhKqkFVOX.f20974;
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: invalid class name */
    public static final class DjtfZs extends Gl {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ long f21003lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21004puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21005jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21006qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21007oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DjtfZs(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, long j) {
            super(str, z);
            this.f21007oBRSAaY = str;
            this.f21005jtfZsNJMlC = z;
            this.f21006qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21004puWeUzyhK = i;
            this.f21003lCixm = j;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            try {
                this.f21006qkFVOXoBRSAaY.m22847yhKqkFVOXoB().m24829YbLdHgw(this.f21004puWeUzyhK, this.f21003lCixm);
                return -1L;
            } catch (IOException e) {
                this.f21006qkFVOXoBRSAaY.m22877tfZsNJMlCixm(e);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: invalid class name */
    public static final class fZsNJMl extends Gl {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21028jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ long f21029qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21030oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public fZsNJMl(String str, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, long j) {
            super(str, false, 2, null);
            this.f21030oBRSAaY = str;
            this.f21028jtfZsNJMlC = c1683uWeUzyhKqkFVOX;
            this.f21029qkFVOXoBRSAaY = j;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            boolean z;
            synchronized (this.f21028jtfZsNJMlC) {
                if (this.f21028jtfZsNJMlC.f20988OXoBRSAa < this.f21028jtfZsNJMlC.f20985eUzyhK) {
                    z = true;
                } else {
                    this.f21028jtfZsNJMlC.f20985eUzyhK++;
                    z = false;
                }
            }
            if (z) {
                this.f21028jtfZsNJMlC.m22877tfZsNJMlCixm(null);
                return -1L;
            }
            this.f21028jtfZsNJMlC.m22859TnpuWeUzyhK(false, 1, 0);
            return this.f21029qkFVOXoBRSAaY;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: invalid class name */
    public static final class lCixm extends Gl {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21031jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21032qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21033oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public lCixm(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX) {
            super(str, z);
            this.f21033oBRSAaY = str;
            this.f21031jtfZsNJMlC = z;
            this.f21032qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            this.f21032qkFVOXoBRSAaY.m22859TnpuWeUzyhK(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static abstract class ixm {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final EcrQTnpuWeUzy f21035zyhKqkFVOX = new EcrQTnpuWeUzy(null);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final ixm f21034EcrQTnpuWeUzy = new zyhKqkFVOX();

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
        public static final class EcrQTnpuWeUzy {
            public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
                this();
            }

            public EcrQTnpuWeUzy() {
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX extends ixm {
            @Override // com.dev47apps.obsdroidcam.C1683uWeUzyhKqkFVOX.ixm
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo18649EcrQTnpuWeUzy(C1898RSAaYbLdHgw c1898RSAaYbLdHgw) {
                N.m18278jtfZsNJMlC(c1898RSAaYbLdHgw, "stream");
                c1898RSAaYbLdHgw.m23980RSAaYb(EnumC2205ZsNJMl.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract void mo18649EcrQTnpuWeUzy(C1898RSAaYbLdHgw c1898RSAaYbLdHgw);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo18668zyhKqkFVOX(C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, C0848ki c0848ki) {
            N.m18278jtfZsNJMlC(c1683uWeUzyhKqkFVOX, "connection");
            N.m18278jtfZsNJMlC(c0848ki, "settings");
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
    public static final class puWeUzyhK extends Gl {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ EnumC2205ZsNJMl f21036lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21037puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21038jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21039qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21040oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public puWeUzyhK(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
            super(str, z);
            this.f21040oBRSAaY = str;
            this.f21038jtfZsNJMlC = z;
            this.f21039qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21037puWeUzyhK = i;
            this.f21036lCixm = enumC2205ZsNJMl;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            this.f21039qkFVOXoBRSAaY.f20983XoBRSAaYbLdHgw.mo20007EcrQTnpuWeUzy(this.f21037puWeUzyhK, this.f21036lCixm);
            synchronized (this.f21039qkFVOXoBRSAaY) {
                this.f21039qkFVOXoBRSAaY.f20993YbLdHgwG.remove(Integer.valueOf(this.f21037puWeUzyhK));
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Ml f21041EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public String f21042RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f21043lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Socket f21044ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public InterfaceC0532de f21045puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f21046zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public InterfaceC2087eUzyhKqkFVOX f21047jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ixm f21048qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public AaYbLdHgwGP f21049oBRSAaY;

        public zyhKqkFVOX(boolean z, Ml ml) {
            N.m18278jtfZsNJMlC(ml, "taskRunner");
            this.f21046zyhKqkFVOX = z;
            this.f21041EcrQTnpuWeUzy = ml;
            this.f21048qkFVOXoBRSAaY = ixm.f21034EcrQTnpuWeUzy;
            this.f21045puWeUzyhK = InterfaceC0532de.f18827EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m22889EcrQTnpuWeUzy() {
            return this.f21046zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final zyhKqkFVOX m22890DjtfZs(int i) {
            m22896RSAaYbLdHgwGP(i);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final ixm m22891RSAaYb() {
            return this.f21048qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final Ml m22892fZsNJMl() {
            return this.f21041EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final void m22893EcrQTnpuWeU(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
            N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "<set-?>");
            this.f21047jtfZsNJMlC = interfaceC2087eUzyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final AaYbLdHgwGP m22894lCixm() {
            AaYbLdHgwGP aaYbLdHgwGP = this.f21049oBRSAaY;
            if (aaYbLdHgwGP != null) {
                return aaYbLdHgwGP;
            }
            N.m18280zyhKqkFVOX("source");
            return null;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final zyhKqkFVOX m22895DjtfZsNJMl(Socket socket, String str, AaYbLdHgwGP aaYbLdHgwGP, InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
            String strM18266DjtfZs;
            N.m18278jtfZsNJMlC(socket, "socket");
            N.m18278jtfZsNJMlC(str, "peerName");
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
            N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "sink");
            m22906zyhKqkFVOX(socket);
            if (m22889EcrQTnpuWeUzy()) {
                strM18266DjtfZs = Jp.f17127lCixm + ' ' + str;
            } else {
                strM18266DjtfZs = N.m18266DjtfZs("MockWebServer ", str);
            }
            m22897qkFVOXoB(strM18266DjtfZs);
            m22905OXoBRSAaYbL(aaYbLdHgwGP);
            m22893EcrQTnpuWeU(interfaceC2087eUzyhKqkFVOX);
            return this;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m22896RSAaYbLdHgwGP(int i) {
            this.f21043lCixm = i;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m22897qkFVOXoB(String str) {
            N.m18278jtfZsNJMlC(str, "<set-?>");
            this.f21042RSAaYb = str;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String m22898ixm() {
            String str = this.f21042RSAaYb;
            if (str != null) {
                return str;
            }
            N.m18280zyhKqkFVOX("connectionName");
            return null;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Socket m22899puWeUzyhK() {
            Socket socket = this.f21044ixm;
            if (socket != null) {
                return socket;
            }
            N.m18280zyhKqkFVOX("socket");
            return null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1683uWeUzyhKqkFVOX m22900zyhKqkFVOX() {
            return new C1683uWeUzyhKqkFVOX(this);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final zyhKqkFVOX m22901YbLdHgwGPDjtfZsN(ixm ixmVar) {
            N.m18278jtfZsNJMlC(ixmVar, "listener");
            m22902zyhKq(ixmVar);
            return this;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m22902zyhKq(ixm ixmVar) {
            N.m18278jtfZsNJMlC(ixmVar, "<set-?>");
            this.f21048qkFVOXoBRSAaY = ixmVar;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final InterfaceC0532de m22903jtfZsNJMlC() {
            return this.f21045puWeUzyhK;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final InterfaceC2087eUzyhKqkFVOX m22904qkFVOXoBRSAaY() {
            InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX = this.f21047jtfZsNJMlC;
            if (interfaceC2087eUzyhKqkFVOX != null) {
                return interfaceC2087eUzyhKqkFVOX;
            }
            N.m18280zyhKqkFVOX("sink");
            return null;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m22905OXoBRSAaYbL(AaYbLdHgwGP aaYbLdHgwGP) {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "<set-?>");
            this.f21049oBRSAaY = aaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m22906zyhKqkFVOX(Socket socket) {
            N.m18278jtfZsNJMlC(socket, "<set-?>");
            this.f21044ixm = socket;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int m22907oBRSAaY() {
            return this.f21043lCixm;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: invalid class name */
    public static final class YbLdHgwGPDjtfZsN extends Gl {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ EnumC2205ZsNJMl f21050lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21051puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21052jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21053qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21054oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YbLdHgwGPDjtfZsN(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
            super(str, z);
            this.f21054oBRSAaY = str;
            this.f21052jtfZsNJMlC = z;
            this.f21053qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21051puWeUzyhK = i;
            this.f21050lCixm = enumC2205ZsNJMl;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            try {
                this.f21053qkFVOXoBRSAaY.m22870npuWeUzy(this.f21051puWeUzyhK, this.f21050lCixm);
                return -1L;
            } catch (IOException e) {
                this.f21053qkFVOXoBRSAaY.m22877tfZsNJMlCixm(e);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public static final class jtfZsNJMlC extends Gl {

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final /* synthetic */ boolean f21055fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ List f21056lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21057puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21058jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21059qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21060oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public jtfZsNJMlC(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, List list, boolean z2) {
            super(str, z);
            this.f21060oBRSAaY = str;
            this.f21058jtfZsNJMlC = z;
            this.f21059qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21057puWeUzyhK = i;
            this.f21056lCixm = list;
            this.f21055fZsNJMl = z2;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            boolean zOnHeaders = this.f21059qkFVOXoBRSAaY.f20983XoBRSAaYbLdHgw.onHeaders(this.f21057puWeUzyhK, this.f21056lCixm, this.f21055fZsNJMl);
            if (zOnHeaders) {
                try {
                    this.f21059qkFVOXoBRSAaY.m22847yhKqkFVOXoB().m24825ZsNJMlCixm(this.f21057puWeUzyhK, EnumC2205ZsNJMl.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zOnHeaders && !this.f21055fZsNJMl) {
                return -1L;
            }
            synchronized (this.f21059qkFVOXoBRSAaY) {
                this.f21059qkFVOXoBRSAaY.f20993YbLdHgwG.remove(Integer.valueOf(this.f21057puWeUzyhK));
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public static final class qkFVOXoBRSAaY extends Gl {

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ List f21061lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21062puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21063jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21064qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21065oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public qkFVOXoBRSAaY(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, List list) {
            super(str, z);
            this.f21065oBRSAaY = str;
            this.f21063jtfZsNJMlC = z;
            this.f21064qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21062puWeUzyhK = i;
            this.f21061lCixm = list;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            if (!this.f21064qkFVOXoBRSAaY.f20983XoBRSAaYbLdHgw.onRequest(this.f21062puWeUzyhK, this.f21061lCixm)) {
                return -1L;
            }
            try {
                this.f21064qkFVOXoBRSAaY.m22847yhKqkFVOXoB().m24825ZsNJMlCixm(this.f21062puWeUzyhK, EnumC2205ZsNJMl.CANCEL);
                synchronized (this.f21064qkFVOXoBRSAaY) {
                    this.f21064qkFVOXoBRSAaY.f20993YbLdHgwG.remove(Integer.valueOf(this.f21062puWeUzyhK));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static final class oBRSAaY extends Gl {

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final /* synthetic */ int f21066fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final /* synthetic */ oBRSAaYbLdH f21067lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final /* synthetic */ int f21068puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final /* synthetic */ boolean f21069YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ boolean f21070jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21071qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ String f21072oBRSAaY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oBRSAaY(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, oBRSAaYbLdH obrsaaybldh, int i2, boolean z2) {
            super(str, z);
            this.f21072oBRSAaY = str;
            this.f21070jtfZsNJMlC = z;
            this.f21071qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
            this.f21068puWeUzyhK = i;
            this.f21067lCixm = obrsaaybldh;
            this.f21066fZsNJMl = i2;
            this.f21069YbLdHgwGPDjtfZsN = z2;
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            try {
                boolean zMo20008zyhKqkFVOX = this.f21071qkFVOXoBRSAaY.f20983XoBRSAaYbLdHgw.mo20008zyhKqkFVOX(this.f21068puWeUzyhK, this.f21067lCixm, this.f21066fZsNJMl, this.f21069YbLdHgwGPDjtfZsN);
                if (zMo20008zyhKqkFVOX) {
                    this.f21071qkFVOXoBRSAaY.m22847yhKqkFVOXoB().m24825ZsNJMlCixm(this.f21068puWeUzyhK, EnumC2205ZsNJMl.CANCEL);
                }
                if (!zMo20008zyhKqkFVOX && !this.f21069YbLdHgwGPDjtfZsN) {
                    return -1L;
                }
                synchronized (this.f21071qkFVOXoBRSAaY) {
                    this.f21071qkFVOXoBRSAaY.f20993YbLdHgwG.remove(Integer.valueOf(this.f21068puWeUzyhK));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    static {
        C0848ki c0848ki = new C0848ki();
        c0848ki.m20650puWeUzyhK(7, com.applovin.shadow.okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        c0848ki.m20650puWeUzyhK(5, Http2.INITIAL_MAX_FRAME_SIZE);
        f20974 = c0848ki;
    }

    public C1683uWeUzyhKqkFVOX(zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(zyhkqkfvox, "builder");
        boolean zM22889EcrQTnpuWeUzy = zyhkqkfvox.m22889EcrQTnpuWeUzy();
        this.f21002hKqkFVOX = zM22889EcrQTnpuWeUzy;
        this.f20992EcrQTnpuWeUz = zyhkqkfvox.m22891RSAaYb();
        this.f20980VOXoBRSAa = new LinkedHashMap();
        String strM22898ixm = zyhkqkfvox.m22898ixm();
        this.f20982RSAaY = strM22898ixm;
        this.f20999jtfZsNJMlC = zyhkqkfvox.m22889EcrQTnpuWeUzy() ? 3 : 2;
        Ml mlM22892fZsNJMl = zyhkqkfvox.m22892fZsNJMl();
        this.f20975lCixm = mlM22892fZsNJMl;
        Ll llM18215lCixm = mlM22892fZsNJMl.m18215lCixm();
        this.f20986ZsNJMlCixm = llM18215lCixm;
        this.f20979EcrQTnpuWeU = mlM22892fZsNJMl.m18215lCixm();
        this.f20991Cixm = mlM22892fZsNJMl.m18215lCixm();
        this.f20983XoBRSAaYbLdHgw = zyhkqkfvox.m22903jtfZsNJMlC();
        C0848ki c0848ki = new C0848ki();
        if (zyhkqkfvox.m22889EcrQTnpuWeUzy()) {
            c0848ki.m20650puWeUzyhK(7, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        }
        this.f20990sNJMlCixm = c0848ki;
        C0848ki c0848ki2 = f20974;
        this.f20978zyhKq = c0848ki2;
        this.f20996ixm = c0848ki2.m20649ixm();
        this.f21000Cixm = zyhkqkfvox.m22899puWeUzyhK();
        this.f20981LdHgwGPDjtfZ = new qkFVOXoBRSAaYb(zyhkqkfvox.m22904qkFVOXoBRSAaY(), zM22889EcrQTnpuWeUzy);
        this.f21001tfZsNJMlCixm = new RSAaYb(this, new C1918MlCixm(zyhkqkfvox.m22894lCixm(), zM22889EcrQTnpuWeUzy));
        this.f20993YbLdHgwG = new LinkedHashSet();
        if (zyhkqkfvox.m22907oBRSAaY() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(zyhkqkfvox.m22907oBRSAaY());
            llM18215lCixm.m18051lCixm(new fZsNJMl(N.m18266DjtfZs(strM22898ixm, " ping"), this, nanos), nanos);
        }
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public static /* synthetic */ void m22827lCixm(C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, boolean z, Ml ml, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            ml = Ml.f17324lCixm;
        }
        c1683uWeUzyhKqkFVOX.m22858tfZsNJ(z, ml);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m22856LdHgwGPDjtfZ(EnumC2205ZsNJMl.NO_ERROR, EnumC2205ZsNJMl.CANCEL, null);
    }

    public final void flush() {
        this.f20981LdHgwGPDjtfZ.flush();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final boolean m22845vIEcrQTnpuWeU() {
        return this.f21002hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final C1898RSAaYbLdHgw m22846yhKqkFVOX(int i, List list, boolean z) throws Throwable {
        Throwable th;
        boolean z2 = !z;
        synchronized (this.f20981LdHgwGPDjtfZ) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (m22853AaYbLdH() > 1073741823) {
                                try {
                                    m22871qkFVOXoBRSAaY(EnumC2205ZsNJMl.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f20984zyhKqkFVO) {
                                    throw new C1761oBRSAaYbLdHgw();
                                }
                                int iM22853AaYbLdH = m22853AaYbLdH();
                                m22862zyhKq(m22853AaYbLdH() + 2);
                                C1898RSAaYbLdHgw c1898RSAaYbLdHgw = new C1898RSAaYbLdHgw(iM22853AaYbLdH, this, z2, false, null);
                                boolean z3 = !z || m22879oBRSAaYbLdHgwGPD() >= m22863HgwGPDjtf() || c1898RSAaYbLdHgw.m24005OXoBRSAaYbL() >= c1898RSAaYbLdHgw.m24006zyhKqkFVOX();
                                if (c1898RSAaYbLdHgw.m23987lCixm()) {
                                    m22872sNJMlC().put(Integer.valueOf(iM22853AaYbLdH), c1898RSAaYbLdHgw);
                                }
                                Ho ho = Ho.f16996zyhKqkFVOX;
                                if (i == 0) {
                                    m22847yhKqkFVOXoB().m24831YbLdHgwGPDjtfZsN(z2, iM22853AaYbLdH, list);
                                } else {
                                    if (m22845vIEcrQTnpuWeU()) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    m22847yhKqkFVOXoB().m24824RSAaY(i, iM22853AaYbLdH, list);
                                }
                                if (z3) {
                                    this.f20981LdHgwGPDjtfZ.flush();
                                }
                                return c1898RSAaYbLdHgw;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final qkFVOXoBRSAaYb m22847yhKqkFVOXoB() {
        return this.f20981LdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final synchronized C1898RSAaYbLdHgw m22848fZsNJMlCixm(int i) {
        return (C1898RSAaYbLdHgw) this.f20980VOXoBRSAa.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final String m22849() {
        return this.f20982RSAaY;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final ixm m22850x30d4d93a() {
        return this.f20992EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m22851LdHgwGPDj(int i, AaYbLdHgwGP aaYbLdHgwGP, int i2, boolean z) {
        N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        long j = i2;
        aaYbLdHgwGP.require(j);
        aaYbLdHgwGP.read(obrsaaybldh, j);
        this.f20979EcrQTnpuWeU.m18051lCixm(new oBRSAaY(this.f20982RSAaY + '[' + i + "] onData", true, this, i, obrsaaybldh, i2, z), 0L);
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final void m22852kFVOXoB(int i, boolean z, List list) {
        N.m18278jtfZsNJMlC(list, "alternating");
        this.f20981LdHgwGPDjtfZ.m24831YbLdHgwGPDjtfZsN(z, i, list);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final int m22853AaYbLdH() {
        return this.f20999jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final boolean m22854fZsNJMlCix(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m22855JMlC(C0848ki c0848ki) {
        N.m18278jtfZsNJMlC(c0848ki, "<set-?>");
        this.f20978zyhKq = c0848ki;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final void m22857puWeUzyh(int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
        this.f20979EcrQTnpuWeU.m18051lCixm(new puWeUzyhK(this.f20982RSAaY + '[' + i + "] onReset", true, this, i, enumC2205ZsNJMl), 0L);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m22858tfZsNJ(boolean z, Ml ml) {
        N.m18278jtfZsNJMlC(ml, "taskRunner");
        if (z) {
            this.f20981LdHgwGPDjtfZ.m24827ixm();
            this.f20981LdHgwGPDjtfZ.m24826OXoBRSAa(this.f20990sNJMlCixm);
            int iM20649ixm = this.f20990sNJMlCixm.m20649ixm();
            if (iM20649ixm != 65535) {
                this.f20981LdHgwGPDjtfZ.m24829YbLdHgw(0, iM20649ixm - com.applovin.shadow.okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
        }
        ml.m18215lCixm().m18051lCixm(new Kl(this.f20982RSAaY, true, this.f21001tfZsNJMlCixm), 0L);
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void m22859TnpuWeUzyhK(boolean z, int i, int i2) {
        try {
            this.f20981LdHgwGPDjtfZ.m24823VOXoBRSAa(z, i, i2);
        } catch (IOException e) {
            m22877tfZsNJMlCixm(e);
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final synchronized C1898RSAaYbLdHgw m22860hKqkFVO(int i) {
        C1898RSAaYbLdHgw c1898RSAaYbLdHgw;
        c1898RSAaYbLdHgw = (C1898RSAaYbLdHgw) this.f20980VOXoBRSAa.remove(Integer.valueOf(i));
        notifyAll();
        return c1898RSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m22861XoBRSAaYbLdH(int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
        this.f20986ZsNJMlCixm.m18051lCixm(new YbLdHgwGPDjtfZsN(this.f20982RSAaY + '[' + i + "] writeSynReset", true, this, i, enumC2205ZsNJMl), 0L);
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void m22862zyhKq(int i) {
        this.f20999jtfZsNJMlC = i;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final long m22863HgwGPDjtf() {
        return this.f20996ixm;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final C0848ki m22864xm() {
        return this.f20978zyhKq;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final void m22865qkFVOXoBRSAaY(int i, long j) {
        this.f20986ZsNJMlCixm.m18051lCixm(new DjtfZs(this.f20982RSAaY + '[' + i + "] windowUpdate", true, this, i, j), 0L);
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final Socket m22866qkFVOXoB() {
        return this.f21000Cixm;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m22867EcrQTnpuWeUzyhK() {
        synchronized (this) {
            long j = this.f20977OXoBRS;
            long j2 = this.f20994YbLdHgw;
            if (j < j2) {
                return;
            }
            this.f20994YbLdHgw = j2 + 1;
            this.f20997VOXoBRSAaYb = System.nanoTime() + ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS);
            Ho ho = Ho.f16996zyhKqkFVOX;
            this.f20986ZsNJMlCixm.m18051lCixm(new lCixm(N.m18266DjtfZs(this.f20982RSAaY, " ping"), true, this), 0L);
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final int m22868zyhK() {
        return this.f20995LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final void m22869EcrQTnpuWeUzy(int i, boolean z, oBRSAaYbLdH obrsaaybldh, long j) {
        int iMin;
        long j2;
        if (j == 0) {
            this.f20981LdHgwGPDjtfZ.m24819RSAaYb(z, i, obrsaaybldh, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (m22879oBRSAaYbLdHgwGPD() >= m22863HgwGPDjtf()) {
                    try {
                        try {
                            if (!m22872sNJMlC().containsKey(Integer.valueOf(i))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, m22863HgwGPDjtf() - m22879oBRSAaYbLdHgwGPD()), m22847yhKqkFVOXoB().m24828EcrQTnpuWeUz());
                j2 = iMin;
                this.f20987x6428a58a = m22879oBRSAaYbLdHgwGPD() + j2;
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
            j -= j2;
            this.f20981LdHgwGPDjtfZ.m24819RSAaYb(z && j == 0, i, obrsaaybldh, iMin);
        }
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void m22870npuWeUzy(int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "statusCode");
        this.f20981LdHgwGPDjtfZ.m24825ZsNJMlCixm(i, enumC2205ZsNJMl);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final void m22871qkFVOXoBRSAaY(EnumC2205ZsNJMl enumC2205ZsNJMl) {
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "statusCode");
        synchronized (this.f20981LdHgwGPDjtfZ) {
            C0351We c0351We = new C0351We();
            synchronized (this) {
                if (this.f20984zyhKqkFVO) {
                    return;
                }
                this.f20984zyhKqkFVO = true;
                c0351We.f18110hKqkFVOX = m22868zyhK();
                Ho ho = Ho.f16996zyhKqkFVOX;
                m22847yhKqkFVOXoB().m24820fZsNJMl(c0351We.f18110hKqkFVOX, enumC2205ZsNJMl, Jp.f17130zyhKqkFVOX);
            }
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final Map m22872sNJMlC() {
        return this.f20980VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final void m22873Cixm(int i, List list) throws Throwable {
        Throwable th;
        N.m18278jtfZsNJMlC(list, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.f20993YbLdHgwG.contains(Integer.valueOf(i))) {
                    this.f20993YbLdHgwG.add(Integer.valueOf(i));
                    this.f20979EcrQTnpuWeU.m18051lCixm(new qkFVOXoBRSAaY(this.f20982RSAaY + '[' + i + "] onRequest", true, this, i, list), 0L);
                    return;
                }
                try {
                    m22861XoBRSAaYbLdH(i, EnumC2205ZsNJMl.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m22874HgwGPDjtfZsNJMl(int i, List list, boolean z) {
        N.m18278jtfZsNJMlC(list, "requestHeaders");
        this.f20979EcrQTnpuWeU.m18051lCixm(new jtfZsNJMlC(this.f20982RSAaY + '[' + i + "] onHeaders", true, this, i, list, z), 0L);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final synchronized boolean m22875Cixm(long j) {
        if (this.f20984zyhKqkFVO) {
            return false;
        }
        return this.f20977OXoBRS >= this.f20994YbLdHgw || j < this.f20997VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final C1898RSAaYbLdHgw m22876bLdHgwGPDjtfZs(List list, boolean z) {
        N.m18278jtfZsNJMlC(list, "requestHeaders");
        return m22846yhKqkFVOX(0, list, z);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m22877tfZsNJMlCixm(IOException iOException) {
        EnumC2205ZsNJMl enumC2205ZsNJMl = EnumC2205ZsNJMl.PROTOCOL_ERROR;
        m22856LdHgwGPDjtfZ(enumC2205ZsNJMl, enumC2205ZsNJMl, iOException);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final synchronized void m22878fZsNJMl(long j) {
        long j2 = this.f20989YbLdHgwGPDjtfZsN + j;
        this.f20989YbLdHgwGPDjtfZsN = j2;
        long j3 = j2 - this.f20998Cixm;
        if (j3 >= this.f20990sNJMlCixm.m20649ixm() / 2) {
            m22865qkFVOXoBRSAaY(0, j3);
            this.f20998Cixm += j3;
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final long m22879oBRSAaYbLdHgwGPD() {
        return this.f20987x6428a58a;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final C0848ki m22880oBRSAaYb() {
        return this.f20990sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final void m22881x9b5a29ab(int i) {
        this.f20995LdHgwGPDjtfZsNJM = i;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m22856LdHgwGPDjtfZ(EnumC2205ZsNJMl enumC2205ZsNJMl, EnumC2205ZsNJMl enumC2205ZsNJMl2, IOException iOException) {
        int i;
        Object[] array;
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "connectionCode");
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl2, "streamCode");
        if (Jp.f17129puWeUzyhK && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + NIUmUeJA.WrGDBzpwPgo + this);
        }
        try {
            m22871qkFVOXoBRSAaY(enumC2205ZsNJMl);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (m22872sNJMlC().isEmpty()) {
                    array = null;
                } else {
                    array = m22872sNJMlC().values().toArray(new C1898RSAaYbLdHgw[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    m22872sNJMlC().clear();
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        C1898RSAaYbLdHgw[] c1898RSAaYbLdHgwArr = (C1898RSAaYbLdHgw[]) array;
        if (c1898RSAaYbLdHgwArr != null) {
            for (C1898RSAaYbLdHgw c1898RSAaYbLdHgw : c1898RSAaYbLdHgwArr) {
                try {
                    c1898RSAaYbLdHgw.m23980RSAaYb(enumC2205ZsNJMl2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            m22847yhKqkFVOXoB().close();
        } catch (IOException unused3) {
        }
        try {
            m22866qkFVOXoB().close();
        } catch (IOException unused4) {
        }
        this.f20986ZsNJMlCixm.m18052RSAaYbLdHgwGP();
        this.f20979EcrQTnpuWeU.m18052RSAaYbLdHgwGP();
        this.f20991Cixm.m18052RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public final class RSAaYb implements C1918MlCixm.ixm, gwGPDjtfZ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ C1683uWeUzyhKqkFVOX f21008EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final C1918MlCixm f21009hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
        public static final class EcrQTnpuWeUzy extends Gl {

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public final /* synthetic */ C1898RSAaYbLdHgw f21010puWeUzyhK;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public final /* synthetic */ boolean f21011jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public final /* synthetic */ C1683uWeUzyhKqkFVOX f21012qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final /* synthetic */ String f21013oBRSAaY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EcrQTnpuWeUzy(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, C1898RSAaYbLdHgw c1898RSAaYbLdHgw) {
                super(str, z);
                this.f21013oBRSAaY = str;
                this.f21011jtfZsNJMlC = z;
                this.f21012qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
                this.f21010puWeUzyhK = c1898RSAaYbLdHgw;
            }

            @Override // com.dev47apps.obsdroidcam.Gl
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public long mo17593jtfZsNJMlC() {
                try {
                    this.f21012qkFVOXoBRSAaY.m22850x30d4d93a().mo18649EcrQTnpuWeUzy(this.f21010puWeUzyhK);
                    return -1L;
                } catch (IOException e) {
                    C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().m20770YbLdHgwGPDjtfZsN(N.m18266DjtfZs("Http2Connection.Listener failure for ", this.f21012qkFVOXoBRSAaY.m22849()), 4, e);
                    try {
                        this.f21010puWeUzyhK.m23980RSAaYb(EnumC2205ZsNJMl.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name and collision with other inner class name */
        public static final class C0062RSAaYb extends Gl {

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public final /* synthetic */ C0848ki f21014lCixm;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public final /* synthetic */ boolean f21015puWeUzyhK;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public final /* synthetic */ boolean f21016jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public final /* synthetic */ RSAaYb f21017qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final /* synthetic */ String f21018oBRSAaY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0062RSAaYb(String str, boolean z, RSAaYb rSAaYb, boolean z2, C0848ki c0848ki) {
                super(str, z);
                this.f21018oBRSAaY = str;
                this.f21016jtfZsNJMlC = z;
                this.f21017qkFVOXoBRSAaY = rSAaYb;
                this.f21015puWeUzyhK = z2;
                this.f21014lCixm = c0848ki;
            }

            @Override // com.dev47apps.obsdroidcam.Gl
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public long mo17593jtfZsNJMlC() {
                this.f21017qkFVOXoBRSAaY.m22888qkFVOXoBRSAaY(this.f21015puWeUzyhK, this.f21014lCixm);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
        public static final class ixm extends Gl {

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public final /* synthetic */ int f21019lCixm;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public final /* synthetic */ int f21020puWeUzyhK;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public final /* synthetic */ boolean f21021jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public final /* synthetic */ C1683uWeUzyhKqkFVOX f21022qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final /* synthetic */ String f21023oBRSAaY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ixm(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, int i, int i2) {
                super(str, z);
                this.f21023oBRSAaY = str;
                this.f21021jtfZsNJMlC = z;
                this.f21022qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
                this.f21020puWeUzyhK = i;
                this.f21019lCixm = i2;
            }

            @Override // com.dev47apps.obsdroidcam.Gl
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public long mo17593jtfZsNJMlC() {
                this.f21022qkFVOXoBRSAaY.m22859TnpuWeUzyhK(true, this.f21020puWeUzyhK, this.f21019lCixm);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿu㪓WႴõᾚeᚍUዼÈᗾÉᔈÚぎzნû㗔y㾅Å㗜ÃㄱÄჿïႣÝ㾞hᄸôⲥK㓰ÏⶳÂმq㗍Í㕛kᔀF㰂V㧩ç㽠OᠡÕዋØⳟX$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public static final class zyhKqkFVOX extends Gl {

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public final /* synthetic */ C0365Ye f21024puWeUzyhK;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public final /* synthetic */ boolean f21025jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public final /* synthetic */ C1683uWeUzyhKqkFVOX f21026qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final /* synthetic */ String f21027oBRSAaY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public zyhKqkFVOX(String str, boolean z, C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, C0365Ye c0365Ye) {
                super(str, z);
                this.f21027oBRSAaY = str;
                this.f21025jtfZsNJMlC = z;
                this.f21026qkFVOXoBRSAaY = c1683uWeUzyhKqkFVOX;
                this.f21024puWeUzyhK = c0365Ye;
            }

            @Override // com.dev47apps.obsdroidcam.Gl
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public long mo17593jtfZsNJMlC() {
                this.f21026qkFVOXoBRSAaY.m22850x30d4d93a().mo18668zyhKqkFVOX(this.f21026qkFVOXoBRSAaY, (C0848ki) this.f21024puWeUzyhK.f18220hKqkFVOX);
                return -1L;
            }
        }

        public RSAaYb(C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX, C1918MlCixm c1918MlCixm) {
            N.m18278jtfZsNJMlC(c1683uWeUzyhKqkFVOX, "this$0");
            N.m18278jtfZsNJMlC(c1918MlCixm, "reader");
            this.f21008EcrQTnpuWeUz = c1683uWeUzyhKqkFVOX;
            this.f21009hKqkFVOX = c1918MlCixm;
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void headers(boolean z, int i, int i2, List list) {
            N.m18278jtfZsNJMlC(list, "headerBlock");
            if (this.f21008EcrQTnpuWeUz.m22854fZsNJMlCix(i)) {
                this.f21008EcrQTnpuWeUz.m22874HgwGPDjtfZsNJMl(i, list, z);
                return;
            }
            C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
            synchronized (c1683uWeUzyhKqkFVOX) {
                C1898RSAaYbLdHgw c1898RSAaYbLdHgwM22848fZsNJMlCixm = c1683uWeUzyhKqkFVOX.m22848fZsNJMlCixm(i);
                if (c1898RSAaYbLdHgwM22848fZsNJMlCixm != null) {
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    c1898RSAaYbLdHgwM22848fZsNJMlCixm.m24001AaYbLdHgwGPDjtfZ(Jp.m17825sNJMlCixm(list), z);
                    return;
                }
                if (c1683uWeUzyhKqkFVOX.f20984zyhKqkFVO) {
                    return;
                }
                if (i <= c1683uWeUzyhKqkFVOX.m22868zyhK()) {
                    return;
                }
                if (i % 2 == c1683uWeUzyhKqkFVOX.m22853AaYbLdH() % 2) {
                    return;
                }
                C1898RSAaYbLdHgw c1898RSAaYbLdHgw = new C1898RSAaYbLdHgw(i, c1683uWeUzyhKqkFVOX, false, z, Jp.m17825sNJMlCixm(list));
                c1683uWeUzyhKqkFVOX.m22881x9b5a29ab(i);
                c1683uWeUzyhKqkFVOX.m22872sNJMlC().put(Integer.valueOf(i), c1898RSAaYbLdHgw);
                c1683uWeUzyhKqkFVOX.f20975lCixm.m18215lCixm().m18051lCixm(new EcrQTnpuWeUzy(c1683uWeUzyhKqkFVOX.m22849() + '[' + i + "] onStream", true, c1683uWeUzyhKqkFVOX, c1898RSAaYbLdHgw), 0L);
            }
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            m22885puWeUzyhK();
            return Ho.f16996zyhKqkFVOX;
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void ping(boolean z, int i, int i2) {
            if (!z) {
                this.f21008EcrQTnpuWeUz.f20986ZsNJMlCixm.m18051lCixm(new ixm(N.m18266DjtfZs(this.f21008EcrQTnpuWeUz.m22849(), " ping"), true, this.f21008EcrQTnpuWeUz, i, i2), 0L);
                return;
            }
            C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
            synchronized (c1683uWeUzyhKqkFVOX) {
                try {
                    if (i == 1) {
                        c1683uWeUzyhKqkFVOX.f20988OXoBRSAa++;
                    } else if (i != 2) {
                        if (i == 3) {
                            c1683uWeUzyhKqkFVOX.f20976xb13f1487++;
                            c1683uWeUzyhKqkFVOX.notifyAll();
                        }
                        Ho ho = Ho.f16996zyhKqkFVOX;
                    } else {
                        c1683uWeUzyhKqkFVOX.f20977OXoBRS++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void pushPromise(int i, int i2, List list) throws Throwable {
            N.m18278jtfZsNJMlC(list, "requestHeaders");
            this.f21008EcrQTnpuWeUz.m22873Cixm(i2, list);
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void windowUpdate(int i, long j) {
            if (i == 0) {
                C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
                synchronized (c1683uWeUzyhKqkFVOX) {
                    c1683uWeUzyhKqkFVOX.f20996ixm = c1683uWeUzyhKqkFVOX.m22863HgwGPDjtf() + j;
                    c1683uWeUzyhKqkFVOX.notifyAll();
                    Ho ho = Ho.f16996zyhKqkFVOX;
                }
                return;
            }
            C1898RSAaYbLdHgw c1898RSAaYbLdHgwM22848fZsNJMlCixm = this.f21008EcrQTnpuWeUz.m22848fZsNJMlCixm(i);
            if (c1898RSAaYbLdHgwM22848fZsNJMlCixm != null) {
                synchronized (c1898RSAaYbLdHgwM22848fZsNJMlCixm) {
                    c1898RSAaYbLdHgwM22848fZsNJMlCixm.m23997zyhKqkFVOX(j);
                    Ho ho2 = Ho.f16996zyhKqkFVOX;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo22883EcrQTnpuWeUzy(int i, EnumC2205ZsNJMl enumC2205ZsNJMl, C0100 c0100) {
            int i2;
            Object[] array;
            N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
            N.m18278jtfZsNJMlC(c0100, "debugData");
            c0100.m25763EcrQTnpuWeUz();
            C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
            synchronized (c1683uWeUzyhKqkFVOX) {
                i2 = 0;
                array = c1683uWeUzyhKqkFVOX.m22872sNJMlC().values().toArray(new C1898RSAaYbLdHgw[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                c1683uWeUzyhKqkFVOX.f20984zyhKqkFVO = true;
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
            C1898RSAaYbLdHgw[] c1898RSAaYbLdHgwArr = (C1898RSAaYbLdHgw[]) array;
            int length = c1898RSAaYbLdHgwArr.length;
            while (i2 < length) {
                C1898RSAaYbLdHgw c1898RSAaYbLdHgw = c1898RSAaYbLdHgwArr[i2];
                i2++;
                if (c1898RSAaYbLdHgw.m23981fZsNJMl() > i && c1898RSAaYbLdHgw.m23993ixm()) {
                    c1898RSAaYbLdHgw.m24009hKqkFVOX(EnumC2205ZsNJMl.REFUSED_STREAM);
                    this.f21008EcrQTnpuWeUz.m22860hKqkFVO(c1898RSAaYbLdHgw.m23981fZsNJMl());
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo22884RSAaYb(boolean z, C0848ki c0848ki) {
            N.m18278jtfZsNJMlC(c0848ki, "settings");
            this.f21008EcrQTnpuWeUz.f20986ZsNJMlCixm.m18051lCixm(new C0062RSAaYb(N.m18266DjtfZs(this.f21008EcrQTnpuWeUz.m22849(), " applyAndAckSettings"), true, this, z, c0848ki), 0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.dev47apps.obsdroidcam.㜾à㓿ZᖾèႧÙጫsℶNᱢJ㞭ÀᜉðᢾM㠙é㺠úᬤlឋþἸù] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.dev47apps.obsdroidcam.ῧðℏMㄠéⳂúⰷlሢþドùᗱòᔫÿ㧘C㢩µጦñ㥩åᵔi㲧xⲺmⱧËₐëⷛ㥊㚌ᤐⶣῸ㗒ⵂ, java.io.Closeable] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m22885puWeUzyhK() throws Throwable {
            EnumC2205ZsNJMl enumC2205ZsNJMl;
            EnumC2205ZsNJMl enumC2205ZsNJMl2 = EnumC2205ZsNJMl.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f21009hKqkFVOX.m24075RSAaYb(this);
                    while (this.f21009hKqkFVOX.m24083ixm(false, this)) {
                    }
                    EnumC2205ZsNJMl enumC2205ZsNJMl3 = EnumC2205ZsNJMl.NO_ERROR;
                    try {
                        this.f21008EcrQTnpuWeUz.m22856LdHgwGPDjtfZ(enumC2205ZsNJMl3, EnumC2205ZsNJMl.CANCEL, null);
                        enumC2205ZsNJMl = enumC2205ZsNJMl3;
                    } catch (IOException e2) {
                        e = e2;
                        EnumC2205ZsNJMl enumC2205ZsNJMl4 = EnumC2205ZsNJMl.PROTOCOL_ERROR;
                        C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
                        c1683uWeUzyhKqkFVOX.m22856LdHgwGPDjtfZ(enumC2205ZsNJMl4, enumC2205ZsNJMl4, e);
                        enumC2205ZsNJMl = c1683uWeUzyhKqkFVOX;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f21008EcrQTnpuWeUz.m22856LdHgwGPDjtfZ(enumC2205ZsNJMl, enumC2205ZsNJMl2, e);
                    Jp.m17824qkFVOXoB(this.f21009hKqkFVOX);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                enumC2205ZsNJMl = enumC2205ZsNJMl2;
                this.f21008EcrQTnpuWeUz.m22856LdHgwGPDjtfZ(enumC2205ZsNJMl, enumC2205ZsNJMl2, e);
                Jp.m17824qkFVOXoB(this.f21009hKqkFVOX);
                throw th;
            }
            enumC2205ZsNJMl2 = this.f21009hKqkFVOX;
            Jp.m17824qkFVOXoB(enumC2205ZsNJMl2);
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo22886zyhKqkFVOX(int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
            N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
            if (this.f21008EcrQTnpuWeUz.m22854fZsNJMlCix(i)) {
                this.f21008EcrQTnpuWeUz.m22857puWeUzyh(i, enumC2205ZsNJMl);
                return;
            }
            C1898RSAaYbLdHgw c1898RSAaYbLdHgwM22860hKqkFVO = this.f21008EcrQTnpuWeUz.m22860hKqkFVO(i);
            if (c1898RSAaYbLdHgwM22860hKqkFVO == null) {
                return;
            }
            c1898RSAaYbLdHgwM22860hKqkFVO.m24009hKqkFVOX(enumC2205ZsNJMl);
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void mo22887jtfZsNJMlC(boolean z, int i, AaYbLdHgwGP aaYbLdHgwGP, int i2) {
            N.m18278jtfZsNJMlC(aaYbLdHgwGP, "source");
            if (this.f21008EcrQTnpuWeUz.m22854fZsNJMlCix(i)) {
                this.f21008EcrQTnpuWeUz.m22851LdHgwGPDj(i, aaYbLdHgwGP, i2, z);
                return;
            }
            C1898RSAaYbLdHgw c1898RSAaYbLdHgwM22848fZsNJMlCixm = this.f21008EcrQTnpuWeUz.m22848fZsNJMlCixm(i);
            if (c1898RSAaYbLdHgwM22848fZsNJMlCixm == null) {
                this.f21008EcrQTnpuWeUz.m22861XoBRSAaYbLdH(i, EnumC2205ZsNJMl.PROTOCOL_ERROR);
                long j = i2;
                this.f21008EcrQTnpuWeUz.m22878fZsNJMl(j);
                aaYbLdHgwGP.skip(j);
                return;
            }
            c1898RSAaYbLdHgwM22848fZsNJMlCixm.m23989sNJMlCixm(aaYbLdHgwGP, i2);
            if (z) {
                c1898RSAaYbLdHgwM22848fZsNJMlCixm.m24001AaYbLdHgwGPDjtfZ(Jp.f17125EcrQTnpuWeUzy, true);
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m22888qkFVOXoBRSAaY(boolean z, C0848ki c0848ki) {
            long jM20649ixm;
            int i;
            C1898RSAaYbLdHgw[] c1898RSAaYbLdHgwArr;
            N.m18278jtfZsNJMlC(c0848ki, "settings");
            C0365Ye c0365Ye = new C0365Ye();
            qkFVOXoBRSAaYb qkfvoxobrsaaybM22847yhKqkFVOXoB = this.f21008EcrQTnpuWeUz.m22847yhKqkFVOXoB();
            C1683uWeUzyhKqkFVOX c1683uWeUzyhKqkFVOX = this.f21008EcrQTnpuWeUz;
            synchronized (qkfvoxobrsaaybM22847yhKqkFVOXoB) {
                synchronized (c1683uWeUzyhKqkFVOX) {
                    try {
                        C0848ki c0848kiM22864xm = c1683uWeUzyhKqkFVOX.m22864xm();
                        if (!z) {
                            C0848ki c0848ki2 = new C0848ki();
                            c0848ki2.m20653qkFVOXoBRSAaY(c0848kiM22864xm);
                            c0848ki2.m20653qkFVOXoBRSAaY(c0848ki);
                            c0848ki = c0848ki2;
                        }
                        c0365Ye.f18220hKqkFVOX = c0848ki;
                        jM20649ixm = ((long) c0848ki.m20649ixm()) - ((long) c0848kiM22864xm.m20649ixm());
                        i = 0;
                        if (jM20649ixm == 0 || c1683uWeUzyhKqkFVOX.m22872sNJMlC().isEmpty()) {
                            c1898RSAaYbLdHgwArr = null;
                        } else {
                            Object[] array = c1683uWeUzyhKqkFVOX.m22872sNJMlC().values().toArray(new C1898RSAaYbLdHgw[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            }
                            c1898RSAaYbLdHgwArr = (C1898RSAaYbLdHgw[]) array;
                        }
                        c1683uWeUzyhKqkFVOX.m22855JMlC((C0848ki) c0365Ye.f18220hKqkFVOX);
                        c1683uWeUzyhKqkFVOX.f20991Cixm.m18051lCixm(new zyhKqkFVOX(N.m18266DjtfZs(c1683uWeUzyhKqkFVOX.m22849(), " onSettings"), true, c1683uWeUzyhKqkFVOX, c0365Ye), 0L);
                        Ho ho = Ho.f16996zyhKqkFVOX;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    c1683uWeUzyhKqkFVOX.m22847yhKqkFVOXoB().m24830zyhKqkFVOX((C0848ki) c0365Ye.f18220hKqkFVOX);
                } catch (IOException e) {
                    c1683uWeUzyhKqkFVOX.m22877tfZsNJMlCixm(e);
                }
                Ho ho2 = Ho.f16996zyhKqkFVOX;
            }
            if (c1898RSAaYbLdHgwArr != null) {
                int length = c1898RSAaYbLdHgwArr.length;
                while (i < length) {
                    C1898RSAaYbLdHgw c1898RSAaYbLdHgw = c1898RSAaYbLdHgwArr[i];
                    i++;
                    synchronized (c1898RSAaYbLdHgw) {
                        c1898RSAaYbLdHgw.m23997zyhKqkFVOX(jM20649ixm);
                        Ho ho3 = Ho.f16996zyhKqkFVOX;
                    }
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void ackSettings() {
        }

        @Override // com.dev47apps.obsdroidcam.C1918MlCixm.ixm
        public void priority(int i, int i2, int i3, boolean z) {
        }
    }
}
