package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes.dex */
public class DrawableContainerCompat extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f544lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public long f545EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Drawable f546VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Drawable f547RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public BlockInvalidateCallback f548XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Runnable f550ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public long f551Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Rect f552EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f554jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public DrawableContainerState f555hKqkFVOX;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f553LdHgwGPDjtfZsNJM = 255;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f549zyhKqkFVO = -1;

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m594EcrQTnpuWeUzy(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Resources m595ixm(Resources.Theme theme) {
            return theme.getResources();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m596zyhKqkFVOX(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }
    }

    public static class BlockInvalidateCallback implements Drawable.Callback {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Drawable.Callback f557hKqkFVOX;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.f557hKqkFVOX;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f557hKqkFVOX;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public BlockInvalidateCallback m597EcrQTnpuWeUzy(Drawable.Callback callback) {
            this.f557hKqkFVOX = callback;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Drawable.Callback m598zyhKqkFVOX() {
            Drawable.Callback callback = this.f557hKqkFVOX;
            this.f557hKqkFVOX = null;
            return callback;
        }
    }

    public static abstract class DrawableContainerState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Resources f558EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f559DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public ColorStateList f560lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f561RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f562fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f563EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f564lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public boolean f565EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f566VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f567RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean f568zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public boolean f569lCixm;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public PorterDuff.Mode f570ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public boolean f571sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f572DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f573RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f574qkFVOXoB;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public boolean f575Cixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public boolean f576ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f577ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f578EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f579puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final DrawableContainerCompat f580zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Rect f581YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f582LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f583zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public boolean f584AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public SparseArray f585jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public boolean f586xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Drawable[] f587qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean f588OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f589zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f590oBRSAaY;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public ColorFilter f591jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f592hKqkFVOX;

        public DrawableContainerState(DrawableContainerState drawableContainerState, DrawableContainerCompat drawableContainerCompat, Resources resources) {
            this.f564lCixm = false;
            this.f559DjtfZs = false;
            this.f584AaYbLdHgwGPDjtfZ = true;
            this.f566VOXoBRSAa = 0;
            this.f567RSAaY = 0;
            this.f580zyhKqkFVOX = drawableContainerCompat;
            this.f558EcrQTnpuWeUzy = resources != null ? resources : drawableContainerState != null ? drawableContainerState.f558EcrQTnpuWeUzy : null;
            int iM587jtfZsNJMlC = DrawableContainerCompat.m587jtfZsNJMlC(resources, drawableContainerState != null ? drawableContainerState.f577ixm : 0);
            this.f577ixm = iM587jtfZsNJMlC;
            if (drawableContainerState == null) {
                this.f587qkFVOXoBRSAaY = new Drawable[10];
                this.f579puWeUzyhK = 0;
                return;
            }
            this.f561RSAaYb = drawableContainerState.f561RSAaYb;
            this.f590oBRSAaY = drawableContainerState.f590oBRSAaY;
            this.f586xm = true;
            this.f571sNJMlCixm = true;
            this.f564lCixm = drawableContainerState.f564lCixm;
            this.f559DjtfZs = drawableContainerState.f559DjtfZs;
            this.f584AaYbLdHgwGPDjtfZ = drawableContainerState.f584AaYbLdHgwGPDjtfZ;
            this.f592hKqkFVOX = drawableContainerState.f592hKqkFVOX;
            this.f578EcrQTnpuWeUz = drawableContainerState.f578EcrQTnpuWeUz;
            this.f566VOXoBRSAa = drawableContainerState.f566VOXoBRSAa;
            this.f567RSAaY = drawableContainerState.f567RSAaY;
            this.f582LdHgwGPDjtfZsNJM = drawableContainerState.f582LdHgwGPDjtfZsNJM;
            this.f591jtfZsNJMlC = drawableContainerState.f591jtfZsNJMlC;
            this.f568zyhKqkFVO = drawableContainerState.f568zyhKqkFVO;
            this.f560lCixm = drawableContainerState.f560lCixm;
            this.f570ZsNJMlCixm = drawableContainerState.f570ZsNJMlCixm;
            this.f565EcrQTnpuWeU = drawableContainerState.f565EcrQTnpuWeU;
            this.f575Cixm = drawableContainerState.f575Cixm;
            if (drawableContainerState.f577ixm == iM587jtfZsNJMlC) {
                if (drawableContainerState.f562fZsNJMl) {
                    this.f581YbLdHgwGPDjtfZsN = drawableContainerState.f581YbLdHgwGPDjtfZsN != null ? new Rect(drawableContainerState.f581YbLdHgwGPDjtfZsN) : null;
                    this.f562fZsNJMl = true;
                }
                if (drawableContainerState.f574qkFVOXoB) {
                    this.f583zyhKq = drawableContainerState.f583zyhKq;
                    this.f573RSAaYbLdHgwGP = drawableContainerState.f573RSAaYbLdHgwGP;
                    this.f563EcrQTnpuWeU = drawableContainerState.f563EcrQTnpuWeU;
                    this.f589zyhKqkFVOX = drawableContainerState.f589zyhKqkFVOX;
                    this.f574qkFVOXoB = true;
                }
            }
            if (drawableContainerState.f588OXoBRSAaYbL) {
                this.f572DjtfZsNJMl = drawableContainerState.f572DjtfZsNJMl;
                this.f588OXoBRSAaYbL = true;
            }
            if (drawableContainerState.f576ixm) {
                this.f569lCixm = drawableContainerState.f569lCixm;
                this.f576ixm = true;
            }
            Drawable[] drawableArr = drawableContainerState.f587qkFVOXoBRSAaY;
            this.f587qkFVOXoBRSAaY = new Drawable[drawableArr.length];
            this.f579puWeUzyhK = drawableContainerState.f579puWeUzyhK;
            SparseArray sparseArray = drawableContainerState.f585jtfZsNJMlC;
            if (sparseArray != null) {
                this.f585jtfZsNJMlC = sparseArray.clone();
            } else {
                this.f585jtfZsNJMlC = new SparseArray(this.f579puWeUzyhK);
            }
            int i = this.f579puWeUzyhK;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f585jtfZsNJMlC.put(i2, constantState);
                    } else {
                        this.f587qkFVOXoBRSAaY[i2] = drawableArr[i2];
                    }
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f585jtfZsNJMlC.get(i2);
                    if (constantState != null && Api21Impl.m596zyhKqkFVOX(constantState)) {
                        return true;
                    }
                } else if (DrawableCompat.m4330EcrQTnpuWeUzy(drawable)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f561RSAaYb | this.f590oBRSAaY;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m599EcrQTnpuWeUzy(Resources.Theme theme) {
            if (theme != null) {
                m622oBRSAaY();
                int i = this.f579puWeUzyhK;
                Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
                for (int i2 = 0; i2 < i; i2++) {
                    Drawable drawable = drawableArr[i2];
                    if (drawable != null && DrawableCompat.m4330EcrQTnpuWeUzy(drawable)) {
                        DrawableCompat.m4340zyhKqkFVOX(drawableArr[i2], theme);
                        this.f590oBRSAaY |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                m611EcrQTnpuWeUz(Api21Impl.m595ixm(theme));
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final Rect m600DjtfZs() {
            Rect rect = null;
            if (this.f564lCixm) {
                return null;
            }
            Rect rect2 = this.f581YbLdHgwGPDjtfZsN;
            if (rect2 != null || this.f562fZsNJMl) {
                return rect2;
            }
            m622oBRSAaY();
            Rect rect3 = new Rect();
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.f562fZsNJMl = true;
            this.f581YbLdHgwGPDjtfZsN = rect;
            return rect;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m601RSAaYb() {
            this.f574qkFVOXoB = true;
            m622oBRSAaY();
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            this.f573RSAaYbLdHgwGP = -1;
            this.f583zyhKq = -1;
            this.f589zyhKqkFVOX = 0;
            this.f563EcrQTnpuWeU = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f583zyhKq) {
                    this.f583zyhKq = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f573RSAaYbLdHgwGP) {
                    this.f573RSAaYbLdHgwGP = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f563EcrQTnpuWeU) {
                    this.f563EcrQTnpuWeU = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f589zyhKqkFVOX) {
                    this.f589zyhKqkFVOX = minimumHeight;
                }
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int m602fZsNJMl() {
            if (!this.f574qkFVOXoB) {
                m601RSAaYb();
            }
            return this.f589zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m603EcrQTnpuWeU() {
            this.f588OXoBRSAaYbL = false;
            this.f576ixm = false;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m604lCixm() {
            if (!this.f574qkFVOXoB) {
                m601RSAaYb();
            }
            return this.f573RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final void m605lCixm(boolean z) {
            this.f559DjtfZs = z;
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public final void m606sNJMlCixm(int i) {
            this.f567RSAaY = i;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public void mo579DjtfZsNJMl() {
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.f592hKqkFVOX = true;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void mo607RSAaYbLdHgwGP(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.f587qkFVOXoBRSAaY;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.f587qkFVOXoBRSAaY = drawableArr;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final int m608qkFVOXoB() {
            if (!this.f574qkFVOXoB) {
                m601RSAaYb();
            }
            return this.f583zyhKq;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final Drawable m609ixm(Drawable drawable) {
            DrawableCompat.m4337qkFVOXoB(drawable, this.f578EcrQTnpuWeUz);
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f580zyhKqkFVOX);
            return drawableMutate;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m610ixm() {
            if (this.f586xm) {
                return this.f571sNJMlCixm;
            }
            m622oBRSAaY();
            this.f586xm = true;
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.f571sNJMlCixm = false;
                    return false;
                }
            }
            this.f571sNJMlCixm = true;
            return true;
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final void m611EcrQTnpuWeUz(Resources resources) {
            if (resources != null) {
                this.f558EcrQTnpuWeUzy = resources;
                int iM587jtfZsNJMlC = DrawableContainerCompat.m587jtfZsNJMlC(resources, this.f577ixm);
                int i = this.f577ixm;
                this.f577ixm = iM587jtfZsNJMlC;
                if (i != iM587jtfZsNJMlC) {
                    this.f574qkFVOXoB = false;
                    this.f562fZsNJMl = false;
                }
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int m612puWeUzyhK() {
            return this.f579puWeUzyhK;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int m613zyhKqkFVOX(Drawable drawable) {
            int i = this.f579puWeUzyhK;
            if (i >= this.f587qkFVOXoBRSAaY.length) {
                mo607RSAaYbLdHgwGP(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f580zyhKqkFVOX);
            this.f587qkFVOXoBRSAaY[i] = drawable;
            this.f579puWeUzyhK++;
            this.f590oBRSAaY = drawable.getChangingConfigurations() | this.f590oBRSAaY;
            m603EcrQTnpuWeU();
            this.f581YbLdHgwGPDjtfZsN = null;
            this.f562fZsNJMl = false;
            this.f574qkFVOXoB = false;
            this.f586xm = false;
            return i;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int m614YbLdHgwGPDjtfZsN() {
            if (!this.f574qkFVOXoB) {
                m601RSAaYb();
            }
            return this.f563EcrQTnpuWeU;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final int m615zyhKq() {
            if (this.f588OXoBRSAaYbL) {
                return this.f572DjtfZsNJMl;
            }
            m622oBRSAaY();
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.f572DjtfZsNJMl = opacity;
            this.f588OXoBRSAaYbL = true;
            return opacity;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final boolean m616AaYbLdHgwGPDjtfZ(int i, int i2) {
            int i3 = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    boolean zM4337qkFVOXoB = DrawableCompat.m4337qkFVOXoB(drawable, i);
                    if (i4 == i2) {
                        z = zM4337qkFVOXoB;
                    }
                }
            }
            this.f578EcrQTnpuWeUz = i;
            return z;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int m617jtfZsNJMlC() {
            return this.f587qkFVOXoBRSAaY.length;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final void m618xm(int i) {
            this.f566VOXoBRSAa = i;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Drawable m619qkFVOXoBRSAaY(int i) {
            int iIndexOfKey;
            Drawable drawable = this.f587qkFVOXoBRSAaY[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f585jtfZsNJMlC;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableM609ixm = m609ixm(((Drawable.ConstantState) this.f585jtfZsNJMlC.valueAt(iIndexOfKey)).newDrawable(this.f558EcrQTnpuWeUzy));
            this.f587qkFVOXoBRSAaY[i] = drawableM609ixm;
            this.f585jtfZsNJMlC.removeAt(iIndexOfKey);
            if (this.f585jtfZsNJMlC.size() == 0) {
                this.f585jtfZsNJMlC = null;
            }
            return drawableM609ixm;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final boolean m620OXoBRSAaYbL() {
            if (this.f576ixm) {
                return this.f569lCixm;
            }
            m622oBRSAaY();
            int i = this.f579puWeUzyhK;
            Drawable[] drawableArr = this.f587qkFVOXoBRSAaY;
            boolean z = false;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].isStateful()) {
                    z = true;
                    break;
                }
            }
            this.f569lCixm = z;
            this.f576ixm = true;
            return z;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final boolean m621zyhKqkFVOX() {
            return this.f559DjtfZs;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m622oBRSAaY() {
            SparseArray sparseArray = this.f585jtfZsNJMlC;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.f587qkFVOXoBRSAaY[this.f585jtfZsNJMlC.keyAt(i)] = m609ixm(((Drawable.ConstantState) this.f585jtfZsNJMlC.valueAt(i)).newDrawable(this.f558EcrQTnpuWeUzy));
                }
                this.f585jtfZsNJMlC = null;
            }
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final void m623hKqkFVOX(boolean z) {
            this.f564lCixm = z;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m587jtfZsNJMlC(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f555hKqkFVOX.m599EcrQTnpuWeUzy(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f555hKqkFVOX.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f547RSAaY;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f553LdHgwGPDjtfZsNJM;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f555hKqkFVOX.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f555hKqkFVOX.m610ixm()) {
            return null;
        }
        this.f555hKqkFVOX.f561RSAaYb = getChangingConfigurations();
        return this.f555hKqkFVOX;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f546VOXoBRSAa;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f552EcrQTnpuWeUz;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f555hKqkFVOX.m621zyhKqkFVOX()) {
            return this.f555hKqkFVOX.m604lCixm();
        }
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f555hKqkFVOX.m621zyhKqkFVOX()) {
            return this.f555hKqkFVOX.m608qkFVOXoB();
        }
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f555hKqkFVOX.m621zyhKqkFVOX()) {
            return this.f555hKqkFVOX.m602fZsNJMl();
        }
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f555hKqkFVOX.m621zyhKqkFVOX()) {
            return this.f555hKqkFVOX.m614YbLdHgwGPDjtfZsN();
        }
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f555hKqkFVOX.m615zyhKq();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            Api21Impl.m594EcrQTnpuWeUzy(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM600DjtfZs = this.f555hKqkFVOX.m600DjtfZs();
        if (rectM600DjtfZs != null) {
            rect.set(rectM600DjtfZs);
            padding = (rectM600DjtfZs.right | ((rectM600DjtfZs.left | rectM600DjtfZs.top) | rectM600DjtfZs.bottom)) != 0;
        } else {
            Drawable drawable = this.f546VOXoBRSAa;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m593oBRSAaY()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        if (drawableContainerState != null) {
            drawableContainerState.m603EcrQTnpuWeU();
        }
        if (drawable != this.f546VOXoBRSAa || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f555hKqkFVOX.f582LdHgwGPDjtfZsNJM;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f555hKqkFVOX.m620OXoBRSAaYbL();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f547RSAaY;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f547RSAaY = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f554jtfZsNJMlC) {
                this.f546VOXoBRSAa.setAlpha(this.f553LdHgwGPDjtfZsNJM);
            }
        }
        if (this.f551Cixm != 0) {
            this.f551Cixm = 0L;
            z = true;
        }
        if (this.f545EcrQTnpuWeU != 0) {
            this.f545EcrQTnpuWeU = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f544lCixm && super.mutate() == this) {
            DrawableContainerState drawableContainerStateMo562EcrQTnpuWeUzy = mo562EcrQTnpuWeUzy();
            drawableContainerStateMo562EcrQTnpuWeUzy.mo579DjtfZsNJMl();
            mo568puWeUzyhK(drawableContainerStateMo562EcrQTnpuWeUzy);
            this.f544lCixm = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f547RSAaY;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.f555hKqkFVOX.m616AaYbLdHgwGPDjtfZ(i, m590ixm());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f547RSAaY;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f547RSAaY;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f546VOXoBRSAa || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f554jtfZsNJMlC && this.f553LdHgwGPDjtfZsNJM == i) {
            return;
        }
        this.f554jtfZsNJMlC = true;
        this.f553LdHgwGPDjtfZsNJM = i;
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            if (this.f545EcrQTnpuWeU == 0) {
                drawable.setAlpha(i);
            } else {
                m591zyhKqkFVOX(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        if (drawableContainerState.f582LdHgwGPDjtfZsNJM != z) {
            drawableContainerState.f582LdHgwGPDjtfZsNJM = z;
            Drawable drawable = this.f546VOXoBRSAa;
            if (drawable != null) {
                DrawableCompat.m4333fZsNJMl(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        drawableContainerState.f568zyhKqkFVO = true;
        if (drawableContainerState.f591jtfZsNJMlC != colorFilter) {
            drawableContainerState.f591jtfZsNJMlC = colorFilter;
            Drawable drawable = this.f546VOXoBRSAa;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        if (drawableContainerState.f584AaYbLdHgwGPDjtfZ != z) {
            drawableContainerState.f584AaYbLdHgwGPDjtfZ = z;
            Drawable drawable = this.f546VOXoBRSAa;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            DrawableCompat.m4341YbLdHgwGPDjtfZsN(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.f552EcrQTnpuWeUz;
        if (rect == null) {
            this.f552EcrQTnpuWeUz = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.f546VOXoBRSAa;
        if (drawable != null) {
            DrawableCompat.m4331DjtfZs(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        drawableContainerState.f565EcrQTnpuWeU = true;
        if (drawableContainerState.f560lCixm != colorStateList) {
            drawableContainerState.f560lCixm = colorStateList;
            DrawableCompat.m4336RSAaYbLdHgwGP(this.f546VOXoBRSAa, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
        drawableContainerState.f575Cixm = true;
        if (drawableContainerState.f570ZsNJMlCixm != mode) {
            drawableContainerState.f570ZsNJMlCixm = mode;
            DrawableCompat.m4334EcrQTnpuWeU(this.f546VOXoBRSAa, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f547RSAaY;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f546VOXoBRSAa || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public DrawableContainerState mo562EcrQTnpuWeUzy() {
        return this.f555hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m588RSAaYb(Drawable drawable) {
        if (this.f548XoBRSAaYbLdHgw == null) {
            this.f548XoBRSAaYbLdHgw = new BlockInvalidateCallback();
        }
        drawable.setCallback(this.f548XoBRSAaYbLdHgw.m597EcrQTnpuWeUzy(drawable.getCallback()));
        try {
            if (this.f555hKqkFVOX.f566VOXoBRSAa <= 0 && this.f554jtfZsNJMlC) {
                drawable.setAlpha(this.f553LdHgwGPDjtfZsNJM);
            }
            DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
            if (drawableContainerState.f568zyhKqkFVO) {
                drawable.setColorFilter(drawableContainerState.f591jtfZsNJMlC);
            } else {
                if (drawableContainerState.f565EcrQTnpuWeU) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawable, drawableContainerState.f560lCixm);
                }
                DrawableContainerState drawableContainerState2 = this.f555hKqkFVOX;
                if (drawableContainerState2.f575Cixm) {
                    DrawableCompat.m4334EcrQTnpuWeU(drawable, drawableContainerState2.f570ZsNJMlCixm);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f555hKqkFVOX.f584AaYbLdHgwGPDjtfZ);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            DrawableCompat.m4337qkFVOXoB(drawable, DrawableCompat.m4343jtfZsNJMlC(this));
            DrawableCompat.m4333fZsNJMl(drawable, this.f555hKqkFVOX.f582LdHgwGPDjtfZsNJM);
            Rect rect = this.f552EcrQTnpuWeUz;
            if (rect != null) {
                DrawableCompat.m4331DjtfZs(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f548XoBRSAaYbLdHgw.m598zyhKqkFVOX());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m589lCixm(Resources resources) {
        this.f555hKqkFVOX.m611EcrQTnpuWeUz(resources);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m590ixm() {
        return this.f549zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo568puWeUzyhK(DrawableContainerState drawableContainerState) {
        this.f555hKqkFVOX = drawableContainerState;
        int i = this.f549zyhKqkFVO;
        if (i >= 0) {
            Drawable drawableM619qkFVOXoBRSAaY = drawableContainerState.m619qkFVOXoBRSAaY(i);
            this.f546VOXoBRSAa = drawableM619qkFVOXoBRSAaY;
            if (drawableM619qkFVOXoBRSAaY != null) {
                m588RSAaYb(drawableM619qkFVOXoBRSAaY);
            }
        }
        this.f547RSAaY = null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m591zyhKqkFVOX(boolean z) {
        boolean z2;
        Drawable drawable;
        long j;
        boolean z3 = true;
        this.f554jtfZsNJMlC = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f546VOXoBRSAa;
        if (drawable2 != null) {
            long j2 = this.f545EcrQTnpuWeU;
            if (j2 != 0) {
                if (j2 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f553LdHgwGPDjtfZsNJM);
                    this.f545EcrQTnpuWeU = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j2 - jUptimeMillis) * 255)) / this.f555hKqkFVOX.f566VOXoBRSAa)) * this.f553LdHgwGPDjtfZsNJM) / 255);
                    z2 = true;
                }
            }
            drawable = this.f547RSAaY;
            if (drawable != null) {
                j = this.f551Cixm;
                if (j == 0) {
                    if (j <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f547RSAaY = null;
                        this.f551Cixm = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j - jUptimeMillis) * 255)) / this.f555hKqkFVOX.f567RSAaY) * this.f553LdHgwGPDjtfZsNJM) / 255);
                    }
                }
                if (z || !z3) {
                }
                scheduleSelf(this.f550ZsNJMlCixm, jUptimeMillis + 16);
                return;
            }
            this.f551Cixm = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.f545EcrQTnpuWeU = 0L;
        z2 = false;
        drawable = this.f547RSAaY;
        if (drawable != null) {
            j = this.f551Cixm;
            if (j == 0) {
                if (j <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f547RSAaY = null;
                    this.f551Cixm = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j - jUptimeMillis) * 255)) / this.f555hKqkFVOX.f567RSAaY) * this.f553LdHgwGPDjtfZsNJM) / 255);
                }
            }
            if (z) {
            }
        }
        this.f551Cixm = 0L;
        z3 = z2;
        if (z) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m592qkFVOXoBRSAaY(int i) {
        if (i == this.f549zyhKqkFVO) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f555hKqkFVOX.f567RSAaY > 0) {
            Drawable drawable = this.f547RSAaY;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f546VOXoBRSAa;
            if (drawable2 != null) {
                this.f547RSAaY = drawable2;
                this.f551Cixm = ((long) this.f555hKqkFVOX.f567RSAaY) + jUptimeMillis;
            } else {
                this.f547RSAaY = null;
                this.f551Cixm = 0L;
            }
        } else {
            Drawable drawable3 = this.f546VOXoBRSAa;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            DrawableContainerState drawableContainerState = this.f555hKqkFVOX;
            if (i < drawableContainerState.f579puWeUzyhK) {
                Drawable drawableM619qkFVOXoBRSAaY = drawableContainerState.m619qkFVOXoBRSAaY(i);
                this.f546VOXoBRSAa = drawableM619qkFVOXoBRSAaY;
                this.f549zyhKqkFVO = i;
                if (drawableM619qkFVOXoBRSAaY != null) {
                    int i2 = this.f555hKqkFVOX.f566VOXoBRSAa;
                    if (i2 > 0) {
                        this.f545EcrQTnpuWeU = jUptimeMillis + ((long) i2);
                    }
                    m588RSAaYb(drawableM619qkFVOXoBRSAaY);
                }
            } else {
                this.f546VOXoBRSAa = null;
                this.f549zyhKqkFVO = -1;
            }
        } else {
            this.f546VOXoBRSAa = null;
            this.f549zyhKqkFVO = -1;
        }
        if (this.f545EcrQTnpuWeU != 0 || this.f551Cixm != 0) {
            Runnable runnable = this.f550ZsNJMlCixm;
            if (runnable == null) {
                this.f550ZsNJMlCixm = new Runnable() { // from class: androidx.appcompat.graphics.drawable.DrawableContainerCompat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DrawableContainerCompat.this.m591zyhKqkFVOX(true);
                        DrawableContainerCompat.this.invalidateSelf();
                    }
                };
            } else {
                unscheduleSelf(runnable);
            }
            m591zyhKqkFVOX(true);
        }
        invalidateSelf();
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m593oBRSAaY() {
        return isAutoMirrored() && DrawableCompat.m4343jtfZsNJMlC(this) == 1;
    }
}
