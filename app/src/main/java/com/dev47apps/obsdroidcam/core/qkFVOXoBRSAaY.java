package com.dev47apps.obsdroidcam.core;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.SurfaceView;
import com.dev47apps.obsdroidcam.C2033QTnpuWeUzyhK;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw;
import java.net.Socket;
import java.util.Objects;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class qkFVOXoBRSAaY {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public oBRSAaY f18680RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f18681fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f18682lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f18684puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AudioManager f18685zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f18687qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public HandlerThread f18688oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy f18679EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public VideoEncoder f18683ixm = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f18686jtfZsNJMlC = null;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f18689EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f18690DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public String f18691lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f18692RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f18693fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public boolean f18694EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f18695lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public String f18696EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f18697VOXoBRSAa = 1220;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final int f18698RSAaY = 700;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public oBRSAaY.zyhKqkFVOX[] f18699XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public String f18700zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public boolean f18701lCixm;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public String f18702ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public boolean f18703sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean f18704DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f18705RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f18706qkFVOXoB;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public String f18707Cixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public boolean f18708ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f18709ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f18710EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f18711puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f18712zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f18713YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f18714LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f18715zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public boolean f18716AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f18717jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public boolean f18718xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f18719qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean f18720OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public boolean f18721zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f18722oBRSAaY;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f18723jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f18724hKqkFVOX;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f18725EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f18726RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f18727ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f18728zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f18729oBRSAaY;
    }

    public qkFVOXoBRSAaY(Context context, Handler handler, AudioManager audioManager, int i, boolean z) {
        this.f18680RSAaYb = null;
        this.f18688oBRSAaY = null;
        if (i == 2) {
            ixm ixmVar = new ixm(context);
            HandlerThread handlerThread = new HandlerThread("droidcamobs.camera2");
            this.f18688oBRSAaY = handlerThread;
            handlerThread.start();
            ixmVar.f18745OXoBRSAaYbL = new Handler(this.f18688oBRSAaY.getLooper());
            ixmVar.f18746zyhKqkFVOX = handler;
            this.f18680RSAaYb = ixmVar;
            this.f18687qkFVOXoBRSAaY = 2;
        }
        if (this.f18680RSAaYb == null) {
            this.f18680RSAaYb = new RSAaYb(context);
            this.f18687qkFVOXoBRSAaY = 1;
        }
        this.f18681fZsNJMl = false;
        this.f18685zyhKqkFVOX = audioManager;
        this.f18684puWeUzyhK = 0;
        this.f18682lCixm = z;
        if (z) {
            try {
                if (audioManager.isBluetoothScoAvailableOffCall()) {
                    this.f18685zyhKqkFVOX.startBluetoothSco();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m19870EcrQTnpuWeUzy() {
        if (m19895sNJMlCixm()) {
            this.f18680RSAaYb.m19919EcrQTnpuWeUzy(this.f18686jtfZsNJMlC);
            EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18686jtfZsNJMlC;
            if (ecrQTnpuWeUzy == null || ecrQTnpuWeUzy.f18712zyhKqkFVOX != 0 || ecrQTnpuWeUzy.f18692RSAaYb <= 512 || ecrQTnpuWeUzy.f18708ixm) {
                return;
            }
            this.f18683ixm.f18586RSAaY = true;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m19871DjtfZs(boolean z) {
        if (m19895sNJMlCixm()) {
            this.f18683ixm.f18677qkFVOXoBRSAaY = z;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int m19872lCixm(int i) {
        oBRSAaY obrsaay = this.f18680RSAaYb;
        if (obrsaay.f18730EcrQTnpuWeUzy && obrsaay.f18738ixm == i) {
            return 0;
        }
        if (!obrsaay.m19942jtfZsNJMlC(i)) {
            return R.string.e_camera_open;
        }
        if (!m19895sNJMlCixm()) {
            return 0;
        }
        int iMo19811lCixm = this.f18680RSAaYb.mo19811lCixm(this.f18686jtfZsNJMlC);
        if (iMo19811lCixm == 0) {
            this.f18683ixm.f18588sNJMlCixm = 1;
        }
        return iMo19811lCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m19873RSAaYb() {
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18679EcrQTnpuWeUzy;
        return ecrQTnpuWeUzy != null && ecrQTnpuWeUzy.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m19874fZsNJMl(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        this.f18686jtfZsNJMlC = ecrQTnpuWeUzy;
        if (!this.f18680RSAaYb.m19921lCixm(ecrQTnpuWeUzy)) {
            UB.m18950qkFVOXoBRSAaY("Camera Init Failed");
            return false;
        }
        if (ecrQTnpuWeUzy.f18690DjtfZs == 1) {
            UB.m18943fZsNJMl("HDR Requested, Camera HDR Support:", Boolean.valueOf(this.f18680RSAaYb.f18736RSAaYbLdHgwGP));
            if (!this.f18680RSAaYb.f18736RSAaYbLdHgwGP) {
                this.f18686jtfZsNJMlC.f18690DjtfZs = 0;
            }
        }
        int i = ecrQTnpuWeUzy.f18693fZsNJMl;
        if (i == 1) {
            int i2 = ecrQTnpuWeUzy.f18692RSAaYb;
            if (i2 > 1080 && ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY > 60) {
                this.f18686jtfZsNJMlC.f18719qkFVOXoBRSAaY = 60;
            }
            if (i2 > 1440 && ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY > 30) {
                this.f18686jtfZsNJMlC.f18719qkFVOXoBRSAaY = 30;
            }
        }
        if (i == 3 && ecrQTnpuWeUzy.f18692RSAaYb > 1080 && ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY > 60) {
            this.f18686jtfZsNJMlC.f18719qkFVOXoBRSAaY = 60;
        }
        if (ecrQTnpuWeUzy.f18712zyhKqkFVOX < 128 && ecrQTnpuWeUzy.f18692RSAaYb > 500 && !ecrQTnpuWeUzy.f18708ixm) {
            this.f18686jtfZsNJMlC.f18704DjtfZsNJMl = true;
        }
        try {
            m19905ixm(this.f18686jtfZsNJMlC);
            return true;
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY(e.toString());
            m19893RSAaYbLdHgwGP();
            return false;
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public String m19875xb13f1487() {
        VOXoBRSAaYbLdHgw vOXoBRSAaYbLdHgw;
        VideoEncoder videoEncoder = this.f18683ixm;
        if (videoEncoder == null || (vOXoBRSAaYbLdHgw = videoEncoder.f18672RSAaYb) == null || vOXoBRSAaYbLdHgw.f22472zyhKqkFVOX == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18683ixm.f18672RSAaYb.f22472zyhKqkFVOX);
        sb.append(this.f18683ixm.m19792puWeUzyhK() ? "-HDR" : "");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m19876EcrQTnpuWeU(int i) {
        return this.f18680RSAaYb.m19937puWeUzyhK(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m19877OXoBRS() {
        if (m19895sNJMlCixm()) {
            VideoEncoder videoEncoder = this.f18683ixm;
            videoEncoder.f18585VOXoBRSAa = !videoEncoder.f18585VOXoBRSAa;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m19878lCixm(zyhKqkFVOX zyhkqkfvox) {
        try {
            m19890x6428a58a(zyhkqkfvox);
            return true;
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY(e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public String m19879zyhKq() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18686jtfZsNJMlC;
        if (ecrQTnpuWeUzy != null) {
            int i = ecrQTnpuWeUzy.f18693fZsNJMl;
            String[] strArr = VideoEncoder.f18583jtfZsNJMlC;
            if (i < strArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(strArr[this.f18686jtfZsNJMlC.f18693fZsNJMl]);
                sb.append(this.f18683ixm.m19792puWeUzyhK() ? " (HDR)" : "");
                return sb.toString();
            }
        }
        return VideoEncoder.f18583jtfZsNJMlC[0];
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m19880EcrQTnpuWeU() {
        this.f18680RSAaYb.m19941AaYbLdHgwGPDjtfZ(this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m19881VOXoBRSAa(float f) {
        return this.f18680RSAaYb.m19934ixm(f, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int m19882RSAaY(Socket socket, Handler handler) {
        if (!m19898ixm() || !m19895sNJMlCixm()) {
            UB.m18950qkFVOXoBRSAaY("audio encoder not ready at start");
            return R.string.e_encoder_init;
        }
        if (this.f18679EcrQTnpuWeUzy.m19801oBRSAaY(socket, handler, this.f18683ixm.f18587lCixm) == 0) {
            UB.m18950qkFVOXoBRSAaY("audio-start failed");
            return R.string.e_mic_capture;
        }
        this.f18681fZsNJMl = true;
        return 0;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean m19883XoBRSAaYbLdHgw() {
        return this.f18680RSAaYb.m19936EcrQTnpuWeUz(this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m19884zyhKqkFVO(Handler handler) {
        int i;
        this.f18680RSAaYb.mo19825xm();
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18679EcrQTnpuWeUzy;
        if (ecrQTnpuWeUzy != null && ecrQTnpuWeUzy.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
            this.f18679EcrQTnpuWeUzy.mo19799EcrQTnpuWeUzy();
        }
        VideoEncoder videoEncoder = this.f18683ixm;
        if (videoEncoder == null || videoEncoder.f18676jtfZsNJMlC != jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
            i = 0;
        } else {
            this.f18683ixm.mo19799EcrQTnpuWeUzy();
            i = 250;
        }
        handler.sendEmptyMessageDelayed(4, i);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m19885lCixm(SurfaceView surfaceView) {
        VideoEncoder videoEncoder = this.f18683ixm;
        if (videoEncoder != null) {
            videoEncoder.m19797oBRSAaY(surfaceView);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m19886eUzyhK() {
        if (m19895sNJMlCixm()) {
            VideoEncoder videoEncoder = this.f18683ixm;
            videoEncoder.f18594LdHgwGPDjtfZsNJM = !videoEncoder.f18594LdHgwGPDjtfZsNJM;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean m19887ZsNJMlCixm() {
        return this.f18680RSAaYb.m19930sNJMlCixm(this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean m19888sNJMlCixm(int i) {
        return this.f18680RSAaYb.m19932RSAaYbLdHgwGP(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m19889DjtfZsNJMl(int i) {
        return this.f18680RSAaYb.m19939YbLdHgwGPDjtfZsN(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m19890x6428a58a(zyhKqkFVOX zyhkqkfvox) {
        if (this.f18679EcrQTnpuWeUzy == null) {
            this.f18679EcrQTnpuWeUzy = new com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy();
        }
        if (this.f18682lCixm && this.f18684puWeUzyhK == 1 && C2033QTnpuWeUzyhK.m24483zyhKqkFVOX(zyhkqkfvox.f18727ixm)) {
            zyhkqkfvox.f18725EcrQTnpuWeUzy = 8000;
            UB.m18949jtfZsNJMlC("using bluetooth link");
            try {
                this.f18685zyhKqkFVOX.setBluetoothScoOn(true);
            } catch (Exception unused) {
            }
        }
        this.f18679EcrQTnpuWeUzy.m19800RSAaYb(zyhkqkfvox);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m19891OXoBRSAa() {
        if (m19895sNJMlCixm()) {
            VideoEncoder videoEncoder = this.f18683ixm;
            videoEncoder.f18593EcrQTnpuWeUz = !videoEncoder.f18593EcrQTnpuWeUz;
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m19892YbLdHgwGPDjtfZsN() {
        m19893RSAaYbLdHgwGP();
        HandlerThread handlerThread = this.f18688oBRSAaY;
        if (handlerThread != null) {
            try {
                handlerThread.quitSafely();
                this.f18688oBRSAaY.join(500L);
                this.f18688oBRSAaY = null;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m19893RSAaYbLdHgwGP() {
        oBRSAaY.zyhKqkFVOX[] zyhkqkfvoxArr;
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18686jtfZsNJMlC;
        if (ecrQTnpuWeUzy != null && (zyhkqkfvoxArr = ecrQTnpuWeUzy.f18699XoBRSAaYbLdHgw) != null && ecrQTnpuWeUzy.f18703sNJMlCixm) {
            this.f18680RSAaYb.m19933Cixm(zyhkqkfvoxArr);
        }
        this.f18680RSAaYb.mo19826qkFVOXoBRSAaY();
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18679EcrQTnpuWeUzy;
        if (ecrQTnpuWeUzy2 != null) {
            ecrQTnpuWeUzy2.mo19793zyhKqkFVOX();
        }
        VideoEncoder videoEncoder = this.f18683ixm;
        if (videoEncoder != null) {
            videoEncoder.mo19793zyhKqkFVOX();
        }
        if (this.f18682lCixm) {
            try {
                if (this.f18685zyhKqkFVOX.isBluetoothScoAvailableOffCall()) {
                    this.f18685zyhKqkFVOX.setBluetoothScoOn(false);
                    this.f18685zyhKqkFVOX.stopBluetoothSco();
                }
            } catch (Exception unused) {
            }
        }
        this.f18681fZsNJMl = false;
        this.f18686jtfZsNJMlC = null;
        VideoEncoder videoEncoder2 = this.f18683ixm;
        boolean z = videoEncoder2 == null || videoEncoder2.f18676jtfZsNJMlC == jtfZsNJMlC.f18669lCixm;
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy3 = this.f18679EcrQTnpuWeUzy;
        boolean z2 = ecrQTnpuWeUzy3 == null || ecrQTnpuWeUzy3.f18676jtfZsNJMlC == jtfZsNJMlC.f18669lCixm;
        UB.m18949jtfZsNJMlC("rc1 (video) ok? ", Boolean.valueOf(z), "rc2 (audio) ok?", Boolean.valueOf(z2));
        return z && z2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m19894qkFVOXoB() {
        return this.f18683ixm.f18584EcrQTnpuWeU.f22049lCixm;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean m19895sNJMlCixm() {
        VideoEncoder videoEncoder = this.f18683ixm;
        return videoEncoder != null && videoEncoder.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean m19896Cixm() {
        return this.f18680RSAaYb.m19947hKqkFVOX(this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m19897ixm(int i) {
        return this.f18680RSAaYb.m19920DjtfZs(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m19898ixm() {
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18679EcrQTnpuWeUzy;
        return ecrQTnpuWeUzy != null && ecrQTnpuWeUzy.f18676jtfZsNJMlC == jtfZsNJMlC.f18668fZsNJMl;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m19899EcrQTnpuWeUz(int i) {
        this.f18680RSAaYb.m19943OXoBRSAaYbL(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean m19900YbLdHgw() {
        return this.f18683ixm.m19795jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String m19901puWeUzyhK() {
        return this.f18680RSAaYb.m19945oBRSAaY(this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public oBRSAaY.zyhKqkFVOX m19902zyhKqkFVOX() {
        int i;
        oBRSAaY.zyhKqkFVOX zyhkqkfvoxM19938zyhKqkFVOX = this.f18680RSAaYb.m19938zyhKqkFVOX(this.f18686jtfZsNJMlC);
        if (zyhkqkfvoxM19938zyhKqkFVOX != null) {
            if (m19873RSAaYb()) {
                i = this.f18679EcrQTnpuWeUzy.f18677qkFVOXoBRSAaY ? 1 : 0;
            } else {
                i = -1;
            }
            zyhkqkfvoxM19938zyhKqkFVOX.f18758eUzyhK = i;
        }
        return zyhkqkfvoxM19938zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m19903YbLdHgwGPDjtfZsN() {
        if (this.f18679EcrQTnpuWeUzy == null || !m19873RSAaYb()) {
            return false;
        }
        com.dev47apps.obsdroidcam.core.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18679EcrQTnpuWeUzy;
        boolean z = !ecrQTnpuWeUzy.f18677qkFVOXoBRSAaY;
        ecrQTnpuWeUzy.f18677qkFVOXoBRSAaY = z;
        return z;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int m19904LdHgwGPDjtfZsNJM(Socket socket, Handler handler) {
        int i;
        if (!m19914VOXoBRSAaYb()) {
            UB.m18950qkFVOXoBRSAaY("video encoder not ready at start");
            return R.string.e_encoder_init;
        }
        int iMo19811lCixm = this.f18680RSAaYb.mo19811lCixm(this.f18686jtfZsNJMlC);
        if (iMo19811lCixm > 0) {
            return iMo19811lCixm;
        }
        if (this.f18686jtfZsNJMlC.f18696EcrQTnpuWeU != null) {
            i = 0;
            for (int i2 = 0; i2 < this.f18686jtfZsNJMlC.f18696EcrQTnpuWeU.length(); i2++) {
                char cCharAt = this.f18686jtfZsNJMlC.f18696EcrQTnpuWeU.charAt(i2);
                if (cCharAt > ' ' && cCharAt < 127) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        if (i < 1) {
            return 1;
        }
        VideoEncoder videoEncoder = this.f18683ixm;
        oBRSAaY obrsaay = this.f18680RSAaYb;
        videoEncoder.mo19794YbLdHgwGPDjtfZsN(obrsaay, handler, obrsaay.f18745OXoBRSAaYbL, socket);
        return 0;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m19905ixm(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        EcrQTnpuWeUzy ecrQTnpuWeUzy2;
        VideoEncoder videoEncoder = this.f18683ixm;
        if (videoEncoder != null && videoEncoder.f18676jtfZsNJMlC != jtfZsNJMlC.f18669lCixm) {
            UB.m18950qkFVOXoBRSAaY("warning: init video with encoder in state: " + this.f18683ixm.f18676jtfZsNJMlC);
            this.f18683ixm.mo19793zyhKqkFVOX();
        }
        VideoEncoder videoEncoder2 = this.f18683ixm;
        if (videoEncoder2 == null || (ecrQTnpuWeUzy2 = videoEncoder2.f18598OXoBRSAaYbL) == null || ecrQTnpuWeUzy2.f18693fZsNJMl != ecrQTnpuWeUzy.f18693fZsNJMl) {
            if (ecrQTnpuWeUzy.f18693fZsNJMl == 2) {
                this.f18683ixm = new puWeUzyhK();
            } else {
                this.f18683ixm = new com.dev47apps.obsdroidcam.core.zyhKqkFVOX();
            }
        }
        this.f18683ixm.mo19796qkFVOXoBRSAaY(ecrQTnpuWeUzy);
        double dRandom = Math.random();
        Objects.requireNonNull(ecrQTnpuWeUzy);
        ecrQTnpuWeUzy.f18724hKqkFVOX = (int) (dRandom * ((double) 732));
        ecrQTnpuWeUzy.f18710EcrQTnpuWeUz = (int) (Math.random() * ((double) 525));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m19906zyhKq() {
        if (m19895sNJMlCixm()) {
            return this.f18683ixm.f18584EcrQTnpuWeU.f22049lCixm == 0 ? R.string.scale_fit : R.string.scale_fill;
        }
        return R.string.dash;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean m19907AaYbLdHgwGPDjtfZ(int i) {
        return this.f18680RSAaYb.m19944zyhKqkFVOX(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m19908jtfZsNJMlC(boolean z) {
        this.f18680RSAaYb.m19935ixm(this.f18686jtfZsNJMlC, z);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m19909xm(int i) {
        return this.f18680RSAaYb.m19940zyhKq(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m19910qkFVOXoBRSAaY() {
        this.f18680RSAaYb.m19922RSAaYb(this.f18686jtfZsNJMlC, 36);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m19911OXoBRSAaYbL(int i) {
        this.f18680RSAaYb.m19923fZsNJMl(i, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean m19912zyhKqkFVOX(float f) {
        return this.f18680RSAaYb.m19925lCixm(f, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m19913oBRSAaY() {
        return this.f18679EcrQTnpuWeUzy != null && m19873RSAaYb() && this.f18679EcrQTnpuWeUzy.f18677qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean m19914VOXoBRSAaYb() {
        VideoEncoder videoEncoder = this.f18683ixm;
        return videoEncoder != null && videoEncoder.f18676jtfZsNJMlC == jtfZsNJMlC.f18668fZsNJMl;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean m19915Cixm() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18686jtfZsNJMlC;
        return (ecrQTnpuWeUzy == null || ecrQTnpuWeUzy.f18693fZsNJMl == 2) ? false : true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m19916jtfZsNJMlC(float f, boolean z) {
        oBRSAaY obrsaay = this.f18680RSAaYb;
        if (!z) {
            f = -f;
        }
        return obrsaay.m19931DjtfZsNJMl(f, true, this.f18686jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m19917hKqkFVOX(int i) {
        return this.f18680RSAaYb.m19924EcrQTnpuWeU(i, this.f18686jtfZsNJMlC);
    }
}
