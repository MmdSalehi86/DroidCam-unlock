package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Cue {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Layout.Alignment f8068EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean f8069DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Bitmap f8070RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final float f8071fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int f8072EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f8073lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final float f8074RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f8075qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Layout.Alignment f8076ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final float f8077puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CharSequence f8078zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final float f8079YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int f8080zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f8081jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f8082qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final float f8083zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f8084oBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final Cue f8065OXoBRSAaYbL = new Builder().m8035RSAaYbLdHgwGP("").m8039zyhKqkFVOX();

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final String f8058DjtfZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final String f8060ixm = Util.m8424oBRSAaYbLdHgwGPD(17);

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final String f8054lCixm = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final String f8064xm = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final String f8057sNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(3);

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static final String f8063AaYbLdHgwGPDjtfZ = Util.m8424oBRSAaYbLdHgwGPD(18);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final String f8067hKqkFVOX = Util.m8424oBRSAaYbLdHgwGPD(4);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final String f8061EcrQTnpuWeUz = Util.m8424oBRSAaYbLdHgwGPD(5);

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final String f8050VOXoBRSAa = Util.m8424oBRSAaYbLdHgwGPD(6);

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String f8051RSAaY = Util.m8424oBRSAaYbLdHgwGPD(7);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final String f8062LdHgwGPDjtfZsNJM = Util.m8424oBRSAaYbLdHgwGPD(8);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final String f8066jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(9);

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String f8053zyhKqkFVO = Util.m8424oBRSAaYbLdHgwGPD(10);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final String f8048lCixm = Util.m8424oBRSAaYbLdHgwGPD(11);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final String f8056ZsNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(12);

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final String f8049EcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(13);

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String f8059Cixm = Util.m8424oBRSAaYbLdHgwGPD(14);

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final String f8052XoBRSAaYbLdHgw = Util.m8424oBRSAaYbLdHgwGPD(15);

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final String f8055eUzyhK = Util.m8424oBRSAaYbLdHgwGPD(16);

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Bitmap f8085EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f8086DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Layout.Alignment f8087RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f8088fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f8089EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f8090lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f8091RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public float f8092qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Layout.Alignment f8093ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float f8094puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public CharSequence f8095zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f8096YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean f8097zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f8098jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f8099qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public float f8100zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f8101oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m8028EcrQTnpuWeUzy() {
            this.f8097zyhKq = false;
            return this;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Builder m8029DjtfZs(int i) {
            this.f8090lCixm = i;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m8030RSAaYb() {
            return this.f8090lCixm;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Builder m8031fZsNJMl(Layout.Alignment alignment) {
            this.f8087RSAaYb = alignment;
            return this;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Builder m8032EcrQTnpuWeU(Layout.Alignment alignment) {
            this.f8093ixm = alignment;
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Builder m8033lCixm(int i) {
            this.f8099qkFVOXoBRSAaY = i;
            return this;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public Builder m8034DjtfZsNJMl(int i) {
            this.f8091RSAaYbLdHgwGP = i;
            this.f8097zyhKq = true;
            return this;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Builder m8035RSAaYbLdHgwGP(CharSequence charSequence) {
            this.f8095zyhKqkFVOX = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Builder m8036qkFVOXoB(float f) {
            this.f8100zyhKqkFVOX = f;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m8037ixm() {
            return this.f8099qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Builder m8038puWeUzyhK(float f, int i) {
            this.f8101oBRSAaY = f;
            this.f8098jtfZsNJMlC = i;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Cue m8039zyhKqkFVOX() {
            return new Cue(this.f8095zyhKqkFVOX, this.f8093ixm, this.f8087RSAaYb, this.f8085EcrQTnpuWeUzy, this.f8101oBRSAaY, this.f8098jtfZsNJMlC, this.f8099qkFVOXoBRSAaY, this.f8094puWeUzyhK, this.f8090lCixm, this.f8088fZsNJMl, this.f8096YbLdHgwGPDjtfZsN, this.f8086DjtfZs, this.f8092qkFVOXoB, this.f8097zyhKq, this.f8091RSAaYbLdHgwGP, this.f8089EcrQTnpuWeU, this.f8100zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Builder m8040YbLdHgwGPDjtfZsN(float f) {
            this.f8094puWeUzyhK = f;
            return this;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Builder m8041zyhKq(float f) {
            this.f8086DjtfZs = f;
            return this;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m8042jtfZsNJMlC(Bitmap bitmap) {
            this.f8085EcrQTnpuWeUzy = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Builder m8043qkFVOXoBRSAaY(float f) {
            this.f8092qkFVOXoB = f;
            return this;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Builder m8044OXoBRSAaYbL(int i) {
            this.f8089EcrQTnpuWeU = i;
            return this;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public Builder m8045zyhKqkFVOX(float f, int i) {
            this.f8096YbLdHgwGPDjtfZsN = f;
            this.f8088fZsNJMl = i;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public CharSequence m8046oBRSAaY() {
            return this.f8095zyhKqkFVOX;
        }

        public Builder() {
            this.f8095zyhKqkFVOX = null;
            this.f8085EcrQTnpuWeUzy = null;
            this.f8093ixm = null;
            this.f8087RSAaYb = null;
            this.f8101oBRSAaY = -3.4028235E38f;
            this.f8098jtfZsNJMlC = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f8099qkFVOXoBRSAaY = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f8094puWeUzyhK = -3.4028235E38f;
            this.f8090lCixm = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f8088fZsNJMl = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            this.f8096YbLdHgwGPDjtfZsN = -3.4028235E38f;
            this.f8086DjtfZs = -3.4028235E38f;
            this.f8092qkFVOXoB = -3.4028235E38f;
            this.f8097zyhKq = false;
            this.f8091RSAaYbLdHgwGP = -16777216;
            this.f8089EcrQTnpuWeU = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        }

        public Builder(Cue cue) {
            this.f8095zyhKqkFVOX = cue.f8078zyhKqkFVOX;
            this.f8085EcrQTnpuWeUzy = cue.f8070RSAaYb;
            this.f8093ixm = cue.f8068EcrQTnpuWeUzy;
            this.f8087RSAaYb = cue.f8076ixm;
            this.f8101oBRSAaY = cue.f8084oBRSAaY;
            this.f8098jtfZsNJMlC = cue.f8081jtfZsNJMlC;
            this.f8099qkFVOXoBRSAaY = cue.f8082qkFVOXoBRSAaY;
            this.f8094puWeUzyhK = cue.f8077puWeUzyhK;
            this.f8090lCixm = cue.f8073lCixm;
            this.f8088fZsNJMl = cue.f8080zyhKq;
            this.f8096YbLdHgwGPDjtfZsN = cue.f8074RSAaYbLdHgwGP;
            this.f8086DjtfZs = cue.f8071fZsNJMl;
            this.f8092qkFVOXoB = cue.f8079YbLdHgwGPDjtfZsN;
            this.f8097zyhKq = cue.f8069DjtfZs;
            this.f8091RSAaYbLdHgwGP = cue.f8075qkFVOXoB;
            this.f8089EcrQTnpuWeU = cue.f8072EcrQTnpuWeU;
            this.f8100zyhKqkFVOX = cue.f8083zyhKqkFVOX;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalType {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Cue m8024EcrQTnpuWeUzy(Bundle bundle) {
        Builder builder = new Builder();
        CharSequence charSequence = bundle.getCharSequence(f8058DjtfZsNJMl);
        if (charSequence != null) {
            builder.m8035RSAaYbLdHgwGP(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f8060ixm);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                int size = parcelableArrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = parcelableArrayList.get(i);
                    i++;
                    CustomSpanBundler.m8048ixm((Bundle) obj, spannableStringValueOf);
                }
                builder.m8035RSAaYbLdHgwGP(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f8054lCixm);
        if (alignment != null) {
            builder.m8032EcrQTnpuWeU(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f8064xm);
        if (alignment2 != null) {
            builder.m8031fZsNJMl(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f8057sNJMlCixm);
        if (bitmap != null) {
            builder.m8042jtfZsNJMlC(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f8063AaYbLdHgwGPDjtfZ);
            if (byteArray != null) {
                builder.m8042jtfZsNJMlC(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f8067hKqkFVOX;
        if (bundle.containsKey(str)) {
            String str2 = f8061EcrQTnpuWeUz;
            if (bundle.containsKey(str2)) {
                builder.m8038puWeUzyhK(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f8050VOXoBRSAa;
        if (bundle.containsKey(str3)) {
            builder.m8033lCixm(bundle.getInt(str3));
        }
        String str4 = f8051RSAaY;
        if (bundle.containsKey(str4)) {
            builder.m8040YbLdHgwGPDjtfZsN(bundle.getFloat(str4));
        }
        String str5 = f8062LdHgwGPDjtfZsNJM;
        if (bundle.containsKey(str5)) {
            builder.m8029DjtfZs(bundle.getInt(str5));
        }
        String str6 = f8053zyhKqkFVO;
        if (bundle.containsKey(str6)) {
            String str7 = f8066jtfZsNJMlC;
            if (bundle.containsKey(str7)) {
                builder.m8045zyhKqkFVOX(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f8048lCixm;
        if (bundle.containsKey(str8)) {
            builder.m8041zyhKq(bundle.getFloat(str8));
        }
        String str9 = f8056ZsNJMlCixm;
        if (bundle.containsKey(str9)) {
            builder.m8043qkFVOXoBRSAaY(bundle.getFloat(str9));
        }
        String str10 = f8049EcrQTnpuWeU;
        if (bundle.containsKey(str10)) {
            builder.m8034DjtfZsNJMl(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f8059Cixm, false)) {
            builder.m8028EcrQTnpuWeUzy();
        }
        String str11 = f8052XoBRSAaYbLdHgw;
        if (bundle.containsKey(str11)) {
            builder.m8044OXoBRSAaYbL(bundle.getInt(str11));
        }
        String str12 = f8055eUzyhK;
        if (bundle.containsKey(str12)) {
            builder.m8036qkFVOXoB(bundle.getFloat(str12));
        }
        return builder.m8039zyhKqkFVOX();
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && Cue.class == obj.getClass()) {
            Cue cue = (Cue) obj;
            if (TextUtils.equals(this.f8078zyhKqkFVOX, cue.f8078zyhKqkFVOX) && this.f8068EcrQTnpuWeUzy == cue.f8068EcrQTnpuWeUzy && this.f8076ixm == cue.f8076ixm && ((bitmap = this.f8070RSAaYb) != null ? !((bitmap2 = cue.f8070RSAaYb) == null || !bitmap.sameAs(bitmap2)) : cue.f8070RSAaYb == null) && this.f8084oBRSAaY == cue.f8084oBRSAaY && this.f8081jtfZsNJMlC == cue.f8081jtfZsNJMlC && this.f8082qkFVOXoBRSAaY == cue.f8082qkFVOXoBRSAaY && this.f8077puWeUzyhK == cue.f8077puWeUzyhK && this.f8073lCixm == cue.f8073lCixm && this.f8071fZsNJMl == cue.f8071fZsNJMl && this.f8079YbLdHgwGPDjtfZsN == cue.f8079YbLdHgwGPDjtfZsN && this.f8069DjtfZs == cue.f8069DjtfZs && this.f8075qkFVOXoB == cue.f8075qkFVOXoB && this.f8080zyhKq == cue.f8080zyhKq && this.f8074RSAaYbLdHgwGP == cue.f8074RSAaYbLdHgwGP && this.f8072EcrQTnpuWeU == cue.f8072EcrQTnpuWeU && this.f8083zyhKqkFVOX == cue.f8083zyhKqkFVOX) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(this.f8078zyhKqkFVOX, this.f8068EcrQTnpuWeUzy, this.f8076ixm, this.f8070RSAaYb, Float.valueOf(this.f8084oBRSAaY), Integer.valueOf(this.f8081jtfZsNJMlC), Integer.valueOf(this.f8082qkFVOXoBRSAaY), Float.valueOf(this.f8077puWeUzyhK), Integer.valueOf(this.f8073lCixm), Float.valueOf(this.f8071fZsNJMl), Float.valueOf(this.f8079YbLdHgwGPDjtfZsN), Boolean.valueOf(this.f8069DjtfZs), Integer.valueOf(this.f8075qkFVOXoB), Integer.valueOf(this.f8080zyhKq), Float.valueOf(this.f8074RSAaYbLdHgwGP), Integer.valueOf(this.f8072EcrQTnpuWeU), Float.valueOf(this.f8083zyhKqkFVOX));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Bundle m8025RSAaYb() {
        Bundle bundleM8026ixm = m8026ixm();
        if (this.f8070RSAaYb != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Assertions.m8065qkFVOXoBRSAaY(this.f8070RSAaYb.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleM8026ixm.putByteArray(f8063AaYbLdHgwGPDjtfZ, byteArrayOutputStream.toByteArray());
        }
        return bundleM8026ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Bundle m8026ixm() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f8078zyhKqkFVOX;
        if (charSequence != null) {
            bundle.putCharSequence(f8058DjtfZsNJMl, charSequence);
            CharSequence charSequence2 = this.f8078zyhKqkFVOX;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListM8049zyhKqkFVOX = CustomSpanBundler.m8049zyhKqkFVOX((Spanned) charSequence2);
                if (!arrayListM8049zyhKqkFVOX.isEmpty()) {
                    bundle.putParcelableArrayList(f8060ixm, arrayListM8049zyhKqkFVOX);
                }
            }
        }
        bundle.putSerializable(f8054lCixm, this.f8068EcrQTnpuWeUzy);
        bundle.putSerializable(f8064xm, this.f8076ixm);
        bundle.putFloat(f8067hKqkFVOX, this.f8084oBRSAaY);
        bundle.putInt(f8061EcrQTnpuWeUz, this.f8081jtfZsNJMlC);
        bundle.putInt(f8050VOXoBRSAa, this.f8082qkFVOXoBRSAaY);
        bundle.putFloat(f8051RSAaY, this.f8077puWeUzyhK);
        bundle.putInt(f8062LdHgwGPDjtfZsNJM, this.f8073lCixm);
        bundle.putInt(f8066jtfZsNJMlC, this.f8080zyhKq);
        bundle.putFloat(f8053zyhKqkFVO, this.f8074RSAaYbLdHgwGP);
        bundle.putFloat(f8048lCixm, this.f8071fZsNJMl);
        bundle.putFloat(f8056ZsNJMlCixm, this.f8079YbLdHgwGPDjtfZsN);
        bundle.putBoolean(f8059Cixm, this.f8069DjtfZs);
        bundle.putInt(f8049EcrQTnpuWeU, this.f8075qkFVOXoB);
        bundle.putInt(f8052XoBRSAaYbLdHgw, this.f8072EcrQTnpuWeU);
        bundle.putFloat(f8055eUzyhK, this.f8083zyhKqkFVOX);
        return bundle;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Builder m8027zyhKqkFVOX() {
        return new Builder();
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        if (charSequence == null) {
            Assertions.m8066oBRSAaY(bitmap);
        } else {
            Assertions.m8063zyhKqkFVOX(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f8078zyhKqkFVOX = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f8078zyhKqkFVOX = charSequence.toString();
        } else {
            this.f8078zyhKqkFVOX = null;
        }
        this.f8068EcrQTnpuWeUzy = alignment;
        this.f8076ixm = alignment2;
        this.f8070RSAaYb = bitmap;
        this.f8084oBRSAaY = f;
        this.f8081jtfZsNJMlC = i;
        this.f8082qkFVOXoBRSAaY = i2;
        this.f8077puWeUzyhK = f2;
        this.f8073lCixm = i3;
        this.f8071fZsNJMl = f4;
        this.f8079YbLdHgwGPDjtfZsN = f5;
        this.f8069DjtfZs = z;
        this.f8075qkFVOXoB = i5;
        this.f8080zyhKq = i4;
        this.f8074RSAaYbLdHgwGP = f3;
        this.f8072EcrQTnpuWeU = i6;
        this.f8083zyhKqkFVOX = f6;
    }
}
