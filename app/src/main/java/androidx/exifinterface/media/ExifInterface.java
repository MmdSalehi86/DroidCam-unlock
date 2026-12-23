package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.extractor.flv.ME.GTuSOo;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.applovin.shadow.okio.Segment;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public class ExifInterface {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final ExifTag[] f6221vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final ExifTag[] f6222RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final HashMap[] f6223hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final Pattern f6224fZsNJMlCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static final HashMap[] f6226EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final ExifTag[] f6227;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static final HashMap f6228x30d4d93a;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final ExifTag[] f6230Cixm;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static final Charset f6232AaYbLdH;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static final ExifTag[][] f6240kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final ExifTag[] f6243SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static SimpleDateFormat f6246x6428a58a;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final ExifTag[] f6249Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static final Pattern f6250HgwGPDjtf;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static final byte[] f6253xm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final ExifTag[] f6255YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static final Pattern f6256qkFVOXoB;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final ExifTag[] f6258zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static final Pattern f6259sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final ExifTag f6261MlCixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static final ExifTag[] f6265JMlC;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static SimpleDateFormat f6267Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static final ExifTag[] f6270tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static final byte[] f6271oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final HashSet f6272jtfZsNJMl;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public FileDescriptor f6274EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f6275DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f6276RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f6277fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f6278EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f6279lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f6280DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f6281RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f6282qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f6283ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AssetManager.AssetInputStream f6284ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ByteOrder f6285puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f6286zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f6287YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public byte[] f6288zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final HashMap[] f6289jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Set f6290qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f6291OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f6292zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f6293oBRSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final boolean f6241lCixm = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final List f6264xm = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final List f6245sNJMlCixm = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static final int[] f6263AaYbLdHgwGPDjtfZ = {8, 8, 8};

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final int[] f6273hKqkFVOX = {4};

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final int[] f6254EcrQTnpuWeUz = {8};

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final byte[] f6235VOXoBRSAa = {-1, -40, -1};

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final byte[] f6237RSAaY = {102, 116, 121, 112};

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final byte[] f6260LdHgwGPDjtfZsNJM = {109, 105, 102, 49};

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final byte[] f6268jtfZsNJMlC = {104, 101, 105, 99};

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final byte[] f6239zyhKqkFVO = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final byte[] f6225lCixm = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final byte[] f6244ZsNJMlCixm = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final byte[] f6234EcrQTnpuWeU = {101, 88, 73, 102};

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final byte[] f6252Cixm = {73, 72, 68, 82};

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final byte[] f6238XoBRSAaYbLdHgw = {73, 69, 78, 68};

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final byte[] f6242eUzyhK = {82, 73, 70, 70};

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final byte[] f6247OXoBRSAa = {87, 69, 66, 80};

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final byte[] f6257YbLdHgw = {69, 88, 73, 70};

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final byte[] f6231OXoBRS = {-99, 1, 42};

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final byte[] f6229xb13f1487 = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final byte[] f6266VOXoBRSAaYb = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static final byte[] f6251sNJMlCixm = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final byte[] f6233zyhKq = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static final byte[] f6248YbLdHgwGPDjtfZsN = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final String[] f6262ixm = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final int[] f6269Cixm = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final byte[] f6236LdHgwGPDjtfZ = {65, 83, 67, 73, 73, 0, 0, 0};

    public static class ByteOrderedDataInputStream extends InputStream implements DataInput {

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public static final ByteOrder f6297LdHgwGPDjtfZsNJM = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public static final ByteOrder f6298jtfZsNJMlC = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f6299VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public byte[] f6300RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ByteOrder f6301EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final DataInputStream f6302hKqkFVOX;

        public ByteOrderedDataInputStream(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f6302hKqkFVOX.available();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f6299VOXoBRSAa++;
            return this.f6302hKqkFVOX.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f6299VOXoBRSAa++;
            return this.f6302hKqkFVOX.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f6299VOXoBRSAa++;
            int i = this.f6302hKqkFVOX.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f6299VOXoBRSAa += 2;
            return this.f6302hKqkFVOX.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f6299VOXoBRSAa += i2;
            this.f6302hKqkFVOX.readFully(bArr, i, i2);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f6299VOXoBRSAa += 4;
            int i = this.f6302hKqkFVOX.read();
            int i2 = this.f6302hKqkFVOX.read();
            int i3 = this.f6302hKqkFVOX.read();
            int i4 = this.f6302hKqkFVOX.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f6301EcrQTnpuWeUz;
            if (byteOrder == f6297LdHgwGPDjtfZsNJM) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == f6298jtfZsNJMlC) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            throw new IOException("Invalid byte order: " + this.f6301EcrQTnpuWeUz);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f6299VOXoBRSAa += 8;
            int i = this.f6302hKqkFVOX.read();
            int i2 = this.f6302hKqkFVOX.read();
            int i3 = this.f6302hKqkFVOX.read();
            int i4 = this.f6302hKqkFVOX.read();
            int i5 = this.f6302hKqkFVOX.read();
            int i6 = this.f6302hKqkFVOX.read();
            int i7 = this.f6302hKqkFVOX.read();
            int i8 = this.f6302hKqkFVOX.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f6301EcrQTnpuWeUz;
            if (byteOrder == f6297LdHgwGPDjtfZsNJM) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (byteOrder == f6298jtfZsNJMlC) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            throw new IOException("Invalid byte order: " + this.f6301EcrQTnpuWeUz);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f6299VOXoBRSAa += 2;
            int i = this.f6302hKqkFVOX.read();
            int i2 = this.f6302hKqkFVOX.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f6301EcrQTnpuWeUz;
            if (byteOrder == f6297LdHgwGPDjtfZsNJM) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == f6298jtfZsNJMlC) {
                return (short) ((i << 8) + i2);
            }
            throw new IOException("Invalid byte order: " + this.f6301EcrQTnpuWeUz);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f6299VOXoBRSAa += 2;
            return this.f6302hKqkFVOX.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f6299VOXoBRSAa++;
            return this.f6302hKqkFVOX.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f6299VOXoBRSAa += 2;
            int i = this.f6302hKqkFVOX.read();
            int i2 = this.f6302hKqkFVOX.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f6301EcrQTnpuWeUz;
            if (byteOrder == f6297LdHgwGPDjtfZsNJM) {
                return (i2 << 8) + i;
            }
            if (byteOrder == f6298jtfZsNJMlC) {
                return (i << 8) + i2;
            }
            throw new IOException("Invalid byte order: " + this.f6301EcrQTnpuWeUz);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m6370RSAaYb(ByteOrder byteOrder) {
            this.f6301EcrQTnpuWeUz = byteOrder;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long m6371ixm() {
            return ((long) readInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m6372zyhKqkFVOX() {
            return this.f6299VOXoBRSAa;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m6373oBRSAaY(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int iSkip = (int) this.f6302hKqkFVOX.skip(i3);
                if (iSkip <= 0) {
                    if (this.f6300RSAaY == null) {
                        this.f6300RSAaY = new byte[Segment.SIZE];
                    }
                    iSkip = this.f6302hKqkFVOX.read(this.f6300RSAaY, 0, Math.min(Segment.SIZE, i3));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i + " bytes.");
                    }
                }
                i2 += iSkip;
            }
            this.f6299VOXoBRSAa += i2;
        }

        public ByteOrderedDataInputStream(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) {
            this.f6301EcrQTnpuWeUz = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f6302hKqkFVOX = dataInputStream;
            dataInputStream.mark(0);
            this.f6299VOXoBRSAa = 0;
            this.f6301EcrQTnpuWeUz = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f6302hKqkFVOX.read(bArr, i, i2);
            this.f6299VOXoBRSAa += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f6299VOXoBRSAa += bArr.length;
            this.f6302hKqkFVOX.readFully(bArr);
        }
    }

    public static class ByteOrderedDataOutputStream extends FilterOutputStream {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final OutputStream f6303hKqkFVOX;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f6303hKqkFVOX.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f6303hKqkFVOX.write(bArr, i, i2);
        }
    }

    public static class ExifAttribute {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f6304EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final byte[] f6305RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f6306ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f6307zyhKqkFVOX;

        public ExifAttribute(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static ExifAttribute m6374EcrQTnpuWeUzy(long j, ByteOrder byteOrder) {
            return m6376ixm(new long[]{j}, byteOrder);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static ExifAttribute m6375RSAaYb(Rational rational, ByteOrder byteOrder) {
            return m6380oBRSAaY(new Rational[]{rational}, byteOrder);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static ExifAttribute m6376ixm(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f6269Cixm[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new ExifAttribute(4, jArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static ExifAttribute m6377zyhKqkFVOX(String str) {
            byte[] bytes = (str + (char) 0).getBytes(ExifInterface.f6232AaYbLdH);
            return new ExifAttribute(2, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static ExifAttribute m6378jtfZsNJMlC(int i, ByteOrder byteOrder) {
            return m6379qkFVOXoBRSAaY(new int[]{i}, byteOrder);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static ExifAttribute m6379qkFVOXoBRSAaY(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f6269Cixm[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new ExifAttribute(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static ExifAttribute m6380oBRSAaY(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.f6269Cixm[5] * rationalArr.length]);
            byteBufferWrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                byteBufferWrap.putInt((int) rational.f6313zyhKqkFVOX);
                byteBufferWrap.putInt((int) rational.f6312EcrQTnpuWeUzy);
            }
            return new ExifAttribute(5, rationalArr.length, byteBufferWrap.array());
        }

        public String toString() {
            return "(" + ExifInterface.f6262ixm[this.f6307zyhKqkFVOX] + ", data length:" + this.f6305RSAaYb.length + ")";
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public String m6381fZsNJMl(ByteOrder byteOrder) throws Throwable {
            Object objM6384YbLdHgwGPDjtfZsN = m6384YbLdHgwGPDjtfZsN(byteOrder);
            if (objM6384YbLdHgwGPDjtfZsN == null) {
                return null;
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof String) {
                return (String) objM6384YbLdHgwGPDjtfZsN;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objM6384YbLdHgwGPDjtfZsN instanceof long[]) {
                long[] jArr = (long[]) objM6384YbLdHgwGPDjtfZsN;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof int[]) {
                int[] iArr = (int[]) objM6384YbLdHgwGPDjtfZsN;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof double[]) {
                double[] dArr = (double[]) objM6384YbLdHgwGPDjtfZsN;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objM6384YbLdHgwGPDjtfZsN instanceof Rational[])) {
                return null;
            }
            Rational[] rationalArr = (Rational[]) objM6384YbLdHgwGPDjtfZsN;
            while (i < rationalArr.length) {
                sb.append(rationalArr[i].f6313zyhKqkFVOX);
                sb.append('/');
                sb.append(rationalArr[i].f6312EcrQTnpuWeUzy);
                i++;
                if (i != rationalArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int m6382lCixm(ByteOrder byteOrder) throws Throwable {
            Object objM6384YbLdHgwGPDjtfZsN = m6384YbLdHgwGPDjtfZsN(byteOrder);
            if (objM6384YbLdHgwGPDjtfZsN == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof String) {
                return Integer.parseInt((String) objM6384YbLdHgwGPDjtfZsN);
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof long[]) {
                long[] jArr = (long[]) objM6384YbLdHgwGPDjtfZsN;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM6384YbLdHgwGPDjtfZsN instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM6384YbLdHgwGPDjtfZsN;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public double m6383puWeUzyhK(ByteOrder byteOrder) throws Throwable {
            Object objM6384YbLdHgwGPDjtfZsN = m6384YbLdHgwGPDjtfZsN(byteOrder);
            if (objM6384YbLdHgwGPDjtfZsN == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof String) {
                return Double.parseDouble((String) objM6384YbLdHgwGPDjtfZsN);
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof long[]) {
                long[] jArr = (long[]) objM6384YbLdHgwGPDjtfZsN;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof int[]) {
                int[] iArr = (int[]) objM6384YbLdHgwGPDjtfZsN;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM6384YbLdHgwGPDjtfZsN instanceof double[]) {
                double[] dArr = (double[]) objM6384YbLdHgwGPDjtfZsN;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM6384YbLdHgwGPDjtfZsN instanceof Rational[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            Rational[] rationalArr = (Rational[]) objM6384YbLdHgwGPDjtfZsN;
            if (rationalArr.length == 1) {
                return rationalArr[0].m6386zyhKqkFVOX();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX WARN: Code duplicated, block: B:114:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:18:0x0030 */
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Object m6384YbLdHgwGPDjtfZsN(ByteOrder byteOrder) throws Throwable {
            ByteOrderedDataInputStream byteOrderedDataInputStream;
            InputStream inputStream;
            byte b;
            byte b2;
            Object str;
            InputStream inputStream2 = null;
            try {
                try {
                    byteOrderedDataInputStream = new ByteOrderedDataInputStream(this.f6305RSAaYb);
                    try {
                        byteOrderedDataInputStream.m6370RSAaYb(byteOrder);
                        int length = 0;
                        switch (this.f6307zyhKqkFVOX) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f6305RSAaYb;
                                if (bArr.length == 1 && (b = bArr[0]) >= 0 && b <= 1) {
                                    str = new String(new char[]{(char) (b + 48)});
                                    break;
                                } else {
                                    String str2 = new String(bArr, ExifInterface.f6232AaYbLdH);
                                    try {
                                        byteOrderedDataInputStream.close();
                                        return str2;
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                        return str2;
                                    }
                                }
                                break;
                            case 2:
                            case 7:
                                if (this.f6304EcrQTnpuWeUzy >= ExifInterface.f6236LdHgwGPDjtfZ.length) {
                                    int i = 0;
                                    while (true) {
                                        byte[] bArr2 = ExifInterface.f6236LdHgwGPDjtfZ;
                                        if (i >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.f6305RSAaYb[i] == bArr2[i]) {
                                            i++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f6304EcrQTnpuWeUzy && (b2 = this.f6305RSAaYb[length]) != 0) {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                str = sb.toString();
                                break;
                            case 3:
                                int[] iArr = new int[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = iArr;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        iArr[length] = byteOrderedDataInputStream.readUnsignedShort();
                                        length++;
                                    }
                                }
                                break;
                            case 4:
                                long[] jArr = new long[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = jArr;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        jArr[length] = byteOrderedDataInputStream.m6371ixm();
                                        length++;
                                    }
                                }
                                break;
                            case 5:
                                Rational[] rationalArr = new Rational[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = rationalArr;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        rationalArr[length] = new Rational(byteOrderedDataInputStream.m6371ixm(), byteOrderedDataInputStream.m6371ixm());
                                        length++;
                                    }
                                }
                                break;
                            case 8:
                                int[] iArr2 = new int[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = iArr2;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        iArr2[length] = byteOrderedDataInputStream.readShort();
                                        length++;
                                    }
                                }
                                break;
                            case 9:
                                int[] iArr3 = new int[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = iArr3;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        iArr3[length] = byteOrderedDataInputStream.readInt();
                                        length++;
                                    }
                                }
                                break;
                            case 10:
                                Rational[] rationalArr2 = new Rational[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = rationalArr2;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        rationalArr2[length] = new Rational(byteOrderedDataInputStream.readInt(), byteOrderedDataInputStream.readInt());
                                        length++;
                                    }
                                }
                                break;
                            case 11:
                                double[] dArr = new double[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = dArr;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        dArr[length] = byteOrderedDataInputStream.readFloat();
                                        length++;
                                    }
                                }
                                break;
                            case 12:
                                double[] dArr2 = new double[this.f6304EcrQTnpuWeUzy];
                                while (true) {
                                    str = dArr2;
                                    if (length < this.f6304EcrQTnpuWeUzy) {
                                        dArr2[length] = byteOrderedDataInputStream.readDouble();
                                        length++;
                                    }
                                }
                                break;
                            default:
                                try {
                                    byteOrderedDataInputStream.close();
                                    return null;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return null;
                                }
                        }
                        try {
                            byteOrderedDataInputStream.close();
                            return str;
                        } catch (IOException e3) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                            return str;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (byteOrderedDataInputStream != null) {
                            try {
                                byteOrderedDataInputStream.close();
                            } catch (IOException e5) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
                byteOrderedDataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public ExifAttribute(int i, int i2, long j, byte[] bArr) {
            this.f6307zyhKqkFVOX = i;
            this.f6304EcrQTnpuWeUzy = i2;
            this.f6306ixm = j;
            this.f6305RSAaYb = bArr;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IfdType {
    }

    public static class Rational {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f6312EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f6313zyhKqkFVOX;

        public Rational(long j, long j2) {
            if (j2 == 0) {
                this.f6313zyhKqkFVOX = 0L;
                this.f6312EcrQTnpuWeUzy = 1L;
            } else {
                this.f6313zyhKqkFVOX = j;
                this.f6312EcrQTnpuWeUzy = j2;
            }
        }

        public String toString() {
            return this.f6313zyhKqkFVOX + "/" + this.f6312EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public double m6386zyhKqkFVOX() {
            return this.f6313zyhKqkFVOX / this.f6312EcrQTnpuWeUzy;
        }
    }

    static {
        ExifTag[] exifTagArr = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new ExifTag("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new ExifTag("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new ExifTag("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", 700, 1)};
        f6270tfZsNJMlCixm = exifTagArr;
        ExifTag[] exifTagArr2 = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag(WjRk.vGXX, 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        f6255YbLdHgwG = exifTagArr2;
        ExifTag[] exifTagArr3 = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};
        f6221vIEcrQTnpuWeU = exifTagArr3;
        ExifTag[] exifTagArr4 = {new ExifTag("InteroperabilityIndex", 1, 2)};
        f6227 = exifTagArr4;
        ExifTag[] exifTagArr5 = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new ExifTag("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new ExifTag("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new ExifTag("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        f6249Cixm = exifTagArr5;
        f6261MlCixm = new ExifTag("StripOffsets", 273, 3);
        ExifTag[] exifTagArr6 = {new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)};
        f6243SAaYbLdH = exifTagArr6;
        ExifTag[] exifTagArr7 = {new ExifTag("PreviewImageStart", 257, 4), new ExifTag("PreviewImageLength", 258, 4)};
        f6258zyhK = exifTagArr7;
        ExifTag[] exifTagArr8 = {new ExifTag("AspectFrame", 4371, 3)};
        f6230Cixm = exifTagArr8;
        ExifTag[] exifTagArr9 = {new ExifTag("ColorSpace", 55, 3)};
        f6222RSAaYbLdHg = exifTagArr9;
        ExifTag[][] exifTagArr10 = {exifTagArr, exifTagArr2, exifTagArr3, exifTagArr4, exifTagArr5, exifTagArr, exifTagArr6, exifTagArr7, exifTagArr8, exifTagArr9};
        f6240kFVOXoBRSAaY = exifTagArr10;
        f6265JMlC = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};
        f6226EcrQTnpuW = new HashMap[exifTagArr10.length];
        f6223hKqkFVOXoB = new HashMap[exifTagArr10.length];
        f6272jtfZsNJMl = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f6228x30d4d93a = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f6232AaYbLdH = charsetForName;
        f6271oBRSAaYb = "Exif\u0000\u0000".getBytes(charsetForName);
        f6253xm = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f6267Cixm = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f6246x6428a58a = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ExifTag[][] exifTagArr11 = f6240kFVOXoBRSAaY;
            if (i >= exifTagArr11.length) {
                HashMap map = f6228x30d4d93a;
                ExifTag[] exifTagArr12 = f6265JMlC;
                map.put(Integer.valueOf(exifTagArr12[0].f6311zyhKqkFVOX), 5);
                map.put(Integer.valueOf(exifTagArr12[1].f6311zyhKqkFVOX), 1);
                map.put(Integer.valueOf(exifTagArr12[2].f6311zyhKqkFVOX), 2);
                map.put(Integer.valueOf(exifTagArr12[3].f6311zyhKqkFVOX), 3);
                map.put(Integer.valueOf(exifTagArr12[4].f6311zyhKqkFVOX), 7);
                map.put(Integer.valueOf(exifTagArr12[5].f6311zyhKqkFVOX), 8);
                f6256qkFVOXoB = Pattern.compile(".*[1-9].*");
                f6224fZsNJMlCixm = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f6259sNJMlC = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f6250HgwGPDjtf = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f6226EcrQTnpuW[i] = new HashMap();
            f6223hKqkFVOXoB[i] = new HashMap();
            for (ExifTag exifTag : exifTagArr11[i]) {
                f6226EcrQTnpuW[i].put(Integer.valueOf(exifTag.f6311zyhKqkFVOX), exifTag);
                f6223hKqkFVOXoB[i].put(exifTag.f6308EcrQTnpuWeUzy, exifTag);
            }
            i++;
        }
    }

    public ExifInterface(String str) throws Throwable {
        ExifTag[][] exifTagArr = f6240kFVOXoBRSAaY;
        this.f6289jtfZsNJMlC = new HashMap[exifTagArr.length];
        this.f6290qkFVOXoBRSAaY = new HashSet(exifTagArr.length);
        this.f6285puWeUzyhK = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        m6364OXoBRSAaYbL(str);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static boolean m6328lCixm(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6235VOXoBRSAa;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m6329DjtfZsNJMl(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f6271oBRSAaYb;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = f6271oBRSAaYb;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr2[i] != bArr3[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static boolean m6330EcrQTnpuWeUz(FileDescriptor fileDescriptor) {
        try {
            ExifInterfaceUtils.Api21Impl.m6393ixm(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f6241lCixm) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static boolean m6331YbLdHgw(int i) {
        return (i == 4 || i == 9 || i == 13 || i == 14) ? false : true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m6333DjtfZs() {
        switch (m6354ixm("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m6334lCixm() {
        for (int i = 0; i < this.f6289jtfZsNJMlC.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f6289jtfZsNJMlC[i].size());
            for (Map.Entry entry : this.f6289jtfZsNJMlC[i].entrySet()) {
                ExifAttribute exifAttribute = (ExifAttribute) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + exifAttribute.toString() + ", tagValue: '" + exifAttribute.m6381fZsNJMl(this.f6285puWeUzyhK) + "'");
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ExifAttribute m6335RSAaYb(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f6240kFVOXoBRSAaY.length; i++) {
            ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[i].get(str);
            if (exifAttribute != null) {
                return exifAttribute;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m6336fZsNJMl(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        boolean z = f6241lCixm;
        if (z) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m6373oBRSAaY(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byteOrderedDataInputStream.read(bArr);
        byteOrderedDataInputStream.read(bArr2);
        byteOrderedDataInputStream.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        byteOrderedDataInputStream.m6373oBRSAaY(i - byteOrderedDataInputStream.m6372zyhKqkFVOX());
        byteOrderedDataInputStream.read(bArr4);
        m6361jtfZsNJMlC(new ByteOrderedDataInputStream(bArr4), i, 5);
        byteOrderedDataInputStream.m6373oBRSAaY(i3 - byteOrderedDataInputStream.m6372zyhKqkFVOX());
        byteOrderedDataInputStream.m6370RSAaYb(ByteOrder.BIG_ENDIAN);
        int i4 = byteOrderedDataInputStream.readInt();
        if (z) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort2 = byteOrderedDataInputStream.readUnsignedShort();
            if (unsignedShort == f6261MlCixm.f6311zyhKqkFVOX) {
                short s = byteOrderedDataInputStream.readShort();
                short s2 = byteOrderedDataInputStream.readShort();
                ExifAttribute exifAttributeM6378jtfZsNJMlC = ExifAttribute.m6378jtfZsNJMlC(s, this.f6285puWeUzyhK);
                ExifAttribute exifAttributeM6378jtfZsNJMlC2 = ExifAttribute.m6378jtfZsNJMlC(s2, this.f6285puWeUzyhK);
                this.f6289jtfZsNJMlC[0].put("ImageLength", exifAttributeM6378jtfZsNJMlC);
                this.f6289jtfZsNJMlC[0].put("ImageWidth", exifAttributeM6378jtfZsNJMlC2);
                if (f6241lCixm) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            byteOrderedDataInputStream.m6373oBRSAaY(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m6338EcrQTnpuWeU(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("JPEGInterchangeFormat");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("JPEGInterchangeFormatLength");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        int iM6382lCixm = exifAttribute.m6382lCixm(this.f6285puWeUzyhK);
        int iM6382lCixm2 = exifAttribute2.m6382lCixm(this.f6285puWeUzyhK);
        if (this.f6276RSAaYb == 7) {
            iM6382lCixm += this.f6292zyhKqkFVOX;
        }
        if (iM6382lCixm > 0 && iM6382lCixm2 > 0) {
            this.f6279lCixm = true;
            if (this.f6286zyhKqkFVOX == null && this.f6284ixm == null && this.f6274EcrQTnpuWeUzy == null) {
                byte[] bArr = new byte[iM6382lCixm2];
                byteOrderedDataInputStream.skip(iM6382lCixm);
                byteOrderedDataInputStream.read(bArr);
                this.f6288zyhKq = bArr;
            }
            this.f6275DjtfZs = iM6382lCixm;
            this.f6282qkFVOXoB = iM6382lCixm2;
        }
        if (f6241lCixm) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM6382lCixm + ", length: " + iM6382lCixm2);
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m6339OXoBRS(int i, int i2) throws Throwable {
        if (this.f6289jtfZsNJMlC[i].isEmpty() || this.f6289jtfZsNJMlC[i2].isEmpty()) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("ImageWidth");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f6289jtfZsNJMlC[i2].get("ImageLength");
        ExifAttribute exifAttribute4 = (ExifAttribute) this.f6289jtfZsNJMlC[i2].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (exifAttribute3 == null || exifAttribute4 == null) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM6382lCixm = exifAttribute.m6382lCixm(this.f6285puWeUzyhK);
        int iM6382lCixm2 = exifAttribute2.m6382lCixm(this.f6285puWeUzyhK);
        int iM6382lCixm3 = exifAttribute3.m6382lCixm(this.f6285puWeUzyhK);
        int iM6382lCixm4 = exifAttribute4.m6382lCixm(this.f6285puWeUzyhK);
        if (iM6382lCixm >= iM6382lCixm3 || iM6382lCixm2 >= iM6382lCixm4) {
            return;
        }
        HashMap[] mapArr = this.f6289jtfZsNJMlC;
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m6341EcrQTnpuWeU(byte[] bArr, int i) throws IOException {
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bArr);
        m6345zyhKqkFVO(seekableByteOrderedDataInputStream);
        m6352Cixm(seekableByteOrderedDataInputStream, i);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m6343RSAaY(HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.m6382lCixm(this.f6285puWeUzyhK) <= 512 && exifAttribute2.m6382lCixm(this.f6285puWeUzyhK) <= 512;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m6344XoBRSAaYbLdHgw(int i, String str, String str2) {
        if (this.f6289jtfZsNJMlC[i].isEmpty() || this.f6289jtfZsNJMlC[i].get(str) == null) {
            return;
        }
        HashMap map = this.f6289jtfZsNJMlC[i];
        map.put(str2, map.get(str));
        this.f6289jtfZsNJMlC[i].remove(str);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m6345zyhKqkFVO(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        ByteOrder byteOrderM6347ZsNJMlCixm = m6347ZsNJMlCixm(byteOrderedDataInputStream);
        this.f6285puWeUzyhK = byteOrderM6347ZsNJMlCixm;
        byteOrderedDataInputStream.m6370RSAaYb(byteOrderM6347ZsNJMlCixm);
        int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
        int i = this.f6276RSAaYb;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = byteOrderedDataInputStream.readInt();
        if (i2 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i2);
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            byteOrderedDataInputStream.m6373oBRSAaY(i3);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m6346eUzyhK(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            ExifAttribute exifAttribute3 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("JPEGInterchangeFormat");
            ExifAttribute exifAttribute4 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("JPEGInterchangeFormatLength");
            if (exifAttribute3 == null || exifAttribute4 == null) {
                return;
            }
            int iM6382lCixm = exifAttribute3.m6382lCixm(this.f6285puWeUzyhK);
            int iM6382lCixm2 = exifAttribute3.m6382lCixm(this.f6285puWeUzyhK);
            seekableByteOrderedDataInputStream.m6387lCixm(iM6382lCixm);
            byte[] bArr = new byte[iM6382lCixm2];
            seekableByteOrderedDataInputStream.read(bArr);
            m6361jtfZsNJMlC(new ByteOrderedDataInputStream(bArr), iM6382lCixm, i);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final ByteOrder m6347ZsNJMlCixm(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        short s = byteOrderedDataInputStream.readShort();
        if (s == 18761) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            if (f6241lCixm) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m6348sNJMlCixm(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6244ZsNJMlCixm;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m6349OXoBRSAa(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        HashMap map = this.f6289jtfZsNJMlC[4];
        ExifAttribute exifAttribute = (ExifAttribute) map.get("Compression");
        if (exifAttribute == null) {
            this.f6281RSAaYbLdHgwGP = 6;
            m6338EcrQTnpuWeU(byteOrderedDataInputStream, map);
            return;
        }
        int iM6382lCixm = exifAttribute.m6382lCixm(this.f6285puWeUzyhK);
        this.f6281RSAaYbLdHgwGP = iM6382lCixm;
        if (iM6382lCixm != 1) {
            if (iM6382lCixm == 6) {
                m6338EcrQTnpuWeU(byteOrderedDataInputStream, map);
                return;
            } else if (iM6382lCixm != 7) {
                return;
            }
        }
        if (m6342VOXoBRSAa(map)) {
            m6365zyhKqkFVOX(byteOrderedDataInputStream, map);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m6351qkFVOXoB(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        if (f6241lCixm) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + seekableByteOrderedDataInputStream);
        }
        m6357YbLdHgwGPDjtfZsN(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[0].get("JpgFromRaw");
        if (exifAttribute != null) {
            m6361jtfZsNJMlC(new ByteOrderedDataInputStream(exifAttribute.f6305RSAaYb), (int) exifAttribute.f6306ixm, 5);
        }
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[0].get("ISO");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f6289jtfZsNJMlC[1].get("PhotographicSensitivity");
        if (exifAttribute2 == null || exifAttribute3 != null) {
            return;
        }
        this.f6289jtfZsNJMlC[1].put("PhotographicSensitivity", exifAttribute2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x013c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0180  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0202  */
    /* JADX WARN: Code duplicated, block: B:73:0x0205  */
    /* JADX WARN: Code duplicated, block: B:75:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x020b  */
    /* JADX WARN: Code duplicated, block: B:78:0x020f  */
    /* JADX WARN: Code duplicated, block: B:83:0x021c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x0226  */
    /* JADX WARN: Code duplicated, block: B:87:0x022d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0248  */
    /* JADX WARN: Code duplicated, block: B:92:0x0255  */
    /* JADX WARN: Code duplicated, block: B:93:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0262  */
    /* JADX WARN: Code duplicated, block: B:95:0x0284 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0286  */
    /* JADX WARN: Code duplicated, block: B:98:0x029f  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0151, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01e2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x0262, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x0286, please report this as an issue */
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m6352Cixm(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws IOException {
        int i2;
        short s;
        long j;
        boolean z;
        Integer num;
        int unsignedShort;
        long jM6371ixm;
        int i3;
        this.f6290qkFVOXoBRSAaY.add(Integer.valueOf(seekableByteOrderedDataInputStream.f6299VOXoBRSAa));
        short s2 = seekableByteOrderedDataInputStream.readShort();
        if (f6241lCixm) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (s3 < s2) {
            int unsignedShort2 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort3 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int i4 = seekableByteOrderedDataInputStream.readInt();
            long jM6372zyhKqkFVOX = ((long) seekableByteOrderedDataInputStream.m6372zyhKqkFVOX()) + 4;
            ExifTag exifTag = (ExifTag) f6226EcrQTnpuW[i].get(Integer.valueOf(unsignedShort2));
            boolean z2 = f6241lCixm;
            if (z2) {
                i2 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), exifTag != null ? exifTag.f6308EcrQTnpuWeUzy : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i4)));
            } else {
                i2 = 4;
            }
            if (exifTag != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f6269Cixm;
                    if (unsignedShort3 < iArr.length) {
                        if (exifTag.m6385zyhKqkFVOX(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = exifTag.f6310ixm;
                            }
                            s = s3;
                            j = ((long) i4) * ((long) iArr[unsignedShort3]);
                            if (j < 0 || j > 2147483647L) {
                                if (z2) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i4);
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                        } else if (z2) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f6262ixm[unsignedShort3] + ") is unexpected for tag: " + exifTag.f6308EcrQTnpuWeUzy);
                        }
                    }
                    if (z) {
                        if (j > 4) {
                            i3 = seekableByteOrderedDataInputStream.readInt();
                            if (z2) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.f6276RSAaYb == 7) {
                                if ("MakerNote".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                                    this.f6292zyhKqkFVOX = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                                    this.f6291OXoBRSAaYbL = i3;
                                    this.f6280DjtfZsNJMl = i4;
                                    ExifAttribute exifAttributeM6378jtfZsNJMlC = ExifAttribute.m6378jtfZsNJMlC(6, this.f6285puWeUzyhK);
                                    ExifAttribute exifAttributeM6374EcrQTnpuWeUzy = ExifAttribute.m6374EcrQTnpuWeUzy(this.f6291OXoBRSAaYbL, this.f6285puWeUzyhK);
                                    ExifAttribute exifAttributeM6374EcrQTnpuWeUzy2 = ExifAttribute.m6374EcrQTnpuWeUzy(this.f6280DjtfZsNJMl, this.f6285puWeUzyhK);
                                    this.f6289jtfZsNJMlC[i2].put("Compression", exifAttributeM6378jtfZsNJMlC);
                                    this.f6289jtfZsNJMlC[i2].put("JPEGInterchangeFormat", exifAttributeM6374EcrQTnpuWeUzy);
                                    this.f6289jtfZsNJMlC[i2].put("JPEGInterchangeFormatLength", exifAttributeM6374EcrQTnpuWeUzy2);
                                }
                            }
                            seekableByteOrderedDataInputStream.m6387lCixm(i3);
                        } else {
                            unsignedShort2 = unsignedShort2;
                            i4 = i4;
                            z2 = z2;
                        }
                        num = (Integer) f6228x30d4d93a.get(Integer.valueOf(unsignedShort2));
                        if (z2) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i2) {
                                    jM6371ixm = seekableByteOrderedDataInputStream.m6371ixm();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readInt();
                                } else {
                                    jM6371ixm = -1;
                                }
                                if (z2) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                                }
                                if (jM6371ixm > 0) {
                                    if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                                        seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                                        m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                                    } else if (z2) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                                    }
                                } else if (z2) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                                }
                                seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                            }
                            jM6371ixm = unsignedShort;
                            if (z2) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                            }
                            if (jM6371ixm > 0) {
                                if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                                    seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                                    m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                                } else if (z2) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                                }
                            } else if (z2) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                            }
                            seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                        } else {
                            int iM6372zyhKqkFVOX = seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() + this.f6278EcrQTnpuWeU;
                            byte[] bArr = new byte[(int) j];
                            seekableByteOrderedDataInputStream.readFully(bArr);
                            ExifAttribute exifAttribute = new ExifAttribute(unsignedShort3, i4, iM6372zyhKqkFVOX, bArr);
                            this.f6289jtfZsNJMlC[i].put(exifTag.f6308EcrQTnpuWeUzy, exifAttribute);
                            if ("DNGVersion".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                                this.f6276RSAaYb = 3;
                            }
                            if (((!"Make".equals(exifTag.f6308EcrQTnpuWeUzy) || "Model".equals(exifTag.f6308EcrQTnpuWeUzy)) && exifAttribute.m6381fZsNJMl(this.f6285puWeUzyhK).contains("PENTAX")) || ("Compression".equals(exifTag.f6308EcrQTnpuWeUzy) && exifAttribute.m6382lCixm(this.f6285puWeUzyhK) == 65535)) {
                                this.f6276RSAaYb = 8;
                            }
                            if (seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() != jM6372zyhKqkFVOX) {
                                seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                            }
                        }
                    } else {
                        seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                        s2 = s2;
                    }
                    s3 = (short) (s + 1);
                    s2 = s2;
                }
                s = s3;
                if (z2) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j = 0;
                z = false;
                if (z) {
                    seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                    s2 = s2;
                } else {
                    if (j > 4) {
                        i3 = seekableByteOrderedDataInputStream.readInt();
                        if (z2) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.f6276RSAaYb == 7) {
                            if ("MakerNote".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                                this.f6292zyhKqkFVOX = i3;
                            } else if (i != 6) {
                            }
                        }
                        seekableByteOrderedDataInputStream.m6387lCixm(i3);
                    } else {
                        unsignedShort2 = unsignedShort2;
                        i4 = i4;
                        z2 = z2;
                    }
                    num = (Integer) f6228x30d4d93a.get(Integer.valueOf(unsignedShort2));
                    if (z2) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i2) {
                                jM6371ixm = seekableByteOrderedDataInputStream.m6371ixm();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = seekableByteOrderedDataInputStream.readInt();
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readShort();
                            }
                            if (z2) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                            }
                            if (jM6371ixm > 0) {
                                if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                                    seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                                    m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                                } else if (z2) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                                }
                            } else if (z2) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                            }
                            seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                        }
                        jM6371ixm = unsignedShort;
                        if (z2) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                        }
                        if (jM6371ixm > 0) {
                            if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                                seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                                m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                            } else if (z2) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                            }
                        } else if (z2) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                        }
                        seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                    } else {
                        int iM6372zyhKqkFVOX2 = seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() + this.f6278EcrQTnpuWeU;
                        byte[] bArr2 = new byte[(int) j];
                        seekableByteOrderedDataInputStream.readFully(bArr2);
                        ExifAttribute exifAttribute2 = new ExifAttribute(unsignedShort3, i4, iM6372zyhKqkFVOX2, bArr2);
                        this.f6289jtfZsNJMlC[i].put(exifTag.f6308EcrQTnpuWeUzy, exifAttribute2);
                        if ("DNGVersion".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                            this.f6276RSAaYb = 3;
                        }
                        if (!"Make".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                        }
                        this.f6276RSAaYb = 8;
                        if (seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() != jM6372zyhKqkFVOX) {
                            seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                        }
                    }
                }
                s3 = (short) (s + 1);
                s2 = s2;
            } else if (z2) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            s = s3;
            j = 0;
            z = false;
            if (z) {
                seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                s2 = s2;
            } else {
                if (j > 4) {
                    i3 = seekableByteOrderedDataInputStream.readInt();
                    if (z2) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.f6276RSAaYb == 7) {
                        if ("MakerNote".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                            this.f6292zyhKqkFVOX = i3;
                        } else if (i != 6) {
                        }
                    }
                    seekableByteOrderedDataInputStream.m6387lCixm(i3);
                } else {
                    unsignedShort2 = unsignedShort2;
                    i4 = i4;
                    z2 = z2;
                }
                num = (Integer) f6228x30d4d93a.get(Integer.valueOf(unsignedShort2));
                if (z2) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i2) {
                            jM6371ixm = seekableByteOrderedDataInputStream.m6371ixm();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = seekableByteOrderedDataInputStream.readInt();
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readShort();
                        }
                        if (z2) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                        }
                        if (jM6371ixm > 0) {
                            if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                                seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                                m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                            } else if (z2) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                            }
                        } else if (z2) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                        }
                        seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                    } else {
                        unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                    }
                    jM6371ixm = unsignedShort;
                    if (z2) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM6371ixm), exifTag.f6308EcrQTnpuWeUzy));
                    }
                    if (jM6371ixm > 0) {
                        if (!this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf((int) jM6371ixm))) {
                            seekableByteOrderedDataInputStream.m6387lCixm(jM6371ixm);
                            m6352Cixm(seekableByteOrderedDataInputStream, num.intValue());
                        } else if (z2) {
                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM6371ixm + ")");
                        }
                    } else if (z2) {
                        Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jM6371ixm);
                    }
                    seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                } else {
                    int iM6372zyhKqkFVOX3 = seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() + this.f6278EcrQTnpuWeU;
                    byte[] bArr3 = new byte[(int) j];
                    seekableByteOrderedDataInputStream.readFully(bArr3);
                    ExifAttribute exifAttribute3 = new ExifAttribute(unsignedShort3, i4, iM6372zyhKqkFVOX3, bArr3);
                    this.f6289jtfZsNJMlC[i].put(exifTag.f6308EcrQTnpuWeUzy, exifAttribute3);
                    if ("DNGVersion".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                        this.f6276RSAaYb = 3;
                    }
                    if (!"Make".equals(exifTag.f6308EcrQTnpuWeUzy)) {
                    }
                    this.f6276RSAaYb = 8;
                    if (seekableByteOrderedDataInputStream.m6372zyhKqkFVOX() != jM6372zyhKqkFVOX) {
                        seekableByteOrderedDataInputStream.m6387lCixm(jM6372zyhKqkFVOX);
                    }
                }
            }
            s3 = (short) (s + 1);
            s2 = s2;
        }
        int i5 = seekableByteOrderedDataInputStream.readInt();
        boolean z3 = f6241lCixm;
        if (z3) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i5)));
        }
        long j2 = i5;
        if (j2 <= 0) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i5);
                return;
            }
            return;
        }
        if (this.f6290qkFVOXoBRSAaY.contains(Integer.valueOf(i5))) {
            if (z3) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i5);
                return;
            }
            return;
        }
        seekableByteOrderedDataInputStream.m6387lCixm(j2);
        if (this.f6289jtfZsNJMlC[4].isEmpty()) {
            m6352Cixm(seekableByteOrderedDataInputStream, 4);
        } else if (this.f6289jtfZsNJMlC[5].isEmpty()) {
            m6352Cixm(seekableByteOrderedDataInputStream, 5);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m6353ixm(byte[] bArr) throws Throwable {
        long j;
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            try {
                ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
                try {
                    long length = byteOrderedDataInputStream2.readInt();
                    byte[] bArr2 = new byte[4];
                    byteOrderedDataInputStream2.read(bArr2);
                    if (!Arrays.equals(bArr2, f6237RSAaY)) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                    if (length == 1) {
                        length = byteOrderedDataInputStream2.readLong();
                        j = 16;
                        if (length < 16) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                    } else {
                        j = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j2 = length - j;
                    if (j2 < 8) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z = false;
                    boolean z2 = false;
                    for (long j3 = 0; j3 < j2 / 4; j3++) {
                        if (byteOrderedDataInputStream2.read(bArr3) != 4) {
                            byteOrderedDataInputStream2.close();
                            return false;
                        }
                        if (j3 != 1) {
                            if (Arrays.equals(bArr3, f6260LdHgwGPDjtfZsNJM)) {
                                z = true;
                            } else if (Arrays.equals(bArr3, f6268jtfZsNJMlC)) {
                                z2 = true;
                            }
                            if (z && z2) {
                                byteOrderedDataInputStream2.close();
                                return true;
                            }
                        }
                    }
                    byteOrderedDataInputStream2.close();
                } catch (Exception e) {
                    e = e;
                    byteOrderedDataInputStream = byteOrderedDataInputStream2;
                    if (f6241lCixm) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (byteOrderedDataInputStream != null) {
                        byteOrderedDataInputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    byteOrderedDataInputStream = byteOrderedDataInputStream2;
                    if (byteOrderedDataInputStream != null) {
                        byteOrderedDataInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m6354ixm(String str, int i) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttributeM6335RSAaYb = m6335RSAaYb(str);
        if (exifAttributeM6335RSAaYb != null) {
            try {
                return exifAttributeM6335RSAaYb.m6382lCixm(this.f6285puWeUzyhK);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m6355puWeUzyhK(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        int i;
        int i2;
        m6357YbLdHgwGPDjtfZsN(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[1].get("MakerNote");
        if (exifAttribute != null) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.f6305RSAaYb);
            seekableByteOrderedDataInputStream2.m6370RSAaYb(this.f6285puWeUzyhK);
            byte[] bArr = f6239zyhKqkFVO;
            byte[] bArr2 = new byte[bArr.length];
            seekableByteOrderedDataInputStream2.readFully(bArr2);
            seekableByteOrderedDataInputStream2.m6387lCixm(0L);
            byte[] bArr3 = f6225lCixm;
            byte[] bArr4 = new byte[bArr3.length];
            seekableByteOrderedDataInputStream2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                seekableByteOrderedDataInputStream2.m6387lCixm(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                seekableByteOrderedDataInputStream2.m6387lCixm(12L);
            }
            m6352Cixm(seekableByteOrderedDataInputStream2, 6);
            ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[7].get("PreviewImageStart");
            ExifAttribute exifAttribute3 = (ExifAttribute) this.f6289jtfZsNJMlC[7].get("PreviewImageLength");
            if (exifAttribute2 != null && exifAttribute3 != null) {
                this.f6289jtfZsNJMlC[5].put("JPEGInterchangeFormat", exifAttribute2);
                this.f6289jtfZsNJMlC[5].put("JPEGInterchangeFormatLength", exifAttribute3);
            }
            ExifAttribute exifAttribute4 = (ExifAttribute) this.f6289jtfZsNJMlC[8].get("AspectFrame");
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ExifAttribute exifAttributeM6378jtfZsNJMlC = ExifAttribute.m6378jtfZsNJMlC(i5, this.f6285puWeUzyhK);
                ExifAttribute exifAttributeM6378jtfZsNJMlC2 = ExifAttribute.m6378jtfZsNJMlC(i6, this.f6285puWeUzyhK);
                this.f6289jtfZsNJMlC[0].put("ImageWidth", exifAttributeM6378jtfZsNJMlC);
                this.f6289jtfZsNJMlC[0].put("ImageLength", exifAttributeM6378jtfZsNJMlC2);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m6356zyhKqkFVOX() {
        String strM6332EcrQTnpuWeUzy = m6332EcrQTnpuWeUzy("DateTimeOriginal");
        if (strM6332EcrQTnpuWeUzy != null && m6332EcrQTnpuWeUzy("DateTime") == null) {
            this.f6289jtfZsNJMlC[0].put("DateTime", ExifAttribute.m6377zyhKqkFVOX(strM6332EcrQTnpuWeUzy));
        }
        if (m6332EcrQTnpuWeUzy("ImageWidth") == null) {
            this.f6289jtfZsNJMlC[0].put("ImageWidth", ExifAttribute.m6374EcrQTnpuWeUzy(0L, this.f6285puWeUzyhK));
        }
        if (m6332EcrQTnpuWeUzy("ImageLength") == null) {
            this.f6289jtfZsNJMlC[0].put("ImageLength", ExifAttribute.m6374EcrQTnpuWeUzy(0L, this.f6285puWeUzyhK));
        }
        if (m6332EcrQTnpuWeUzy("Orientation") == null) {
            this.f6289jtfZsNJMlC[0].put("Orientation", ExifAttribute.m6374EcrQTnpuWeUzy(0L, this.f6285puWeUzyhK));
        }
        if (m6332EcrQTnpuWeUzy("LightSource") == null) {
            this.f6289jtfZsNJMlC[1].put("LightSource", ExifAttribute.m6374EcrQTnpuWeUzy(0L, this.f6285puWeUzyhK));
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m6357YbLdHgwGPDjtfZsN(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        ExifAttribute exifAttribute;
        m6345zyhKqkFVO(seekableByteOrderedDataInputStream);
        m6352Cixm(seekableByteOrderedDataInputStream, 0);
        m6337xb13f1487(seekableByteOrderedDataInputStream, 0);
        m6337xb13f1487(seekableByteOrderedDataInputStream, 5);
        m6337xb13f1487(seekableByteOrderedDataInputStream, 4);
        m6367VOXoBRSAaYb();
        if (this.f6276RSAaYb != 8 || (exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[1].get("MakerNote")) == null) {
            return;
        }
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.f6305RSAaYb);
        seekableByteOrderedDataInputStream2.m6370RSAaYb(this.f6285puWeUzyhK);
        seekableByteOrderedDataInputStream2.m6373oBRSAaY(6);
        m6352Cixm(seekableByteOrderedDataInputStream2, 9);
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[9].get("ColorSpace");
        if (exifAttribute2 != null) {
            this.f6289jtfZsNJMlC[1].put("ColorSpace", exifAttribute2);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m6358LdHgwGPDjtfZsNJM(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = f6242eUzyhK;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = f6247OXoBRSAa;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f6242eUzyhK.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m6359zyhKq(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        byte[] bArr = f6271oBRSAaYb;
        seekableByteOrderedDataInputStream.m6373oBRSAaY(bArr.length);
        byte[] bArr2 = new byte[seekableByteOrderedDataInputStream.available()];
        seekableByteOrderedDataInputStream.readFully(bArr2);
        this.f6278EcrQTnpuWeU = bArr.length;
        m6341EcrQTnpuWeU(bArr2, 0);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m6360AaYbLdHgwGPDjtfZ(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m6362xm(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
            try {
                ByteOrder byteOrderM6347ZsNJMlCixm = m6347ZsNJMlCixm(byteOrderedDataInputStream2);
                this.f6285puWeUzyhK = byteOrderM6347ZsNJMlCixm;
                byteOrderedDataInputStream2.m6370RSAaYb(byteOrderM6347ZsNJMlCixm);
                short s = byteOrderedDataInputStream2.readShort();
                boolean z = s == 20306 || s == 21330;
                byteOrderedDataInputStream2.close();
                return z;
            } catch (Exception unused) {
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m6363qkFVOXoBRSAaY(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
        byte[] bArr = new byte[Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m6328lCixm(bArr)) {
            return 4;
        }
        if (m6360AaYbLdHgwGPDjtfZ(bArr)) {
            return 9;
        }
        if (m6353ixm(bArr)) {
            return 12;
        }
        if (m6362xm(bArr)) {
            return 7;
        }
        if (m6369hKqkFVOX(bArr)) {
            return 10;
        }
        if (m6348sNJMlCixm(bArr)) {
            return 13;
        }
        return m6358LdHgwGPDjtfZsNJM(bArr) ? 14 : 0;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m6364OXoBRSAaYbL(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f6284ixm = null;
        this.f6286zyhKqkFVOX = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (m6330EcrQTnpuWeUz(fileInputStream2.getFD())) {
                    this.f6274EcrQTnpuWeUzy = fileInputStream2.getFD();
                } else {
                    this.f6274EcrQTnpuWeUzy = null;
                }
                m6368jtfZsNJMlC(fileInputStream2);
                ExifInterfaceUtils.m6388EcrQTnpuWeUzy(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                ExifInterfaceUtils.m6388EcrQTnpuWeUzy(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m6365zyhKqkFVOX(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("StripOffsets");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("StripByteCounts");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        long[] jArrM6390ixm = ExifInterfaceUtils.m6390ixm(exifAttribute.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK));
        long[] jArrM6390ixm2 = ExifInterfaceUtils.m6390ixm(exifAttribute2.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK));
        if (jArrM6390ixm == null || jArrM6390ixm.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM6390ixm2 == null || jArrM6390ixm2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM6390ixm.length != jArrM6390ixm2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j = 0;
        for (long j2 : jArrM6390ixm2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        this.f6287YbLdHgwGPDjtfZsN = true;
        this.f6277fZsNJMl = true;
        this.f6279lCixm = true;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < jArrM6390ixm.length; i4++) {
            int i5 = (int) jArrM6390ixm[i4];
            int i6 = (int) jArrM6390ixm2[i4];
            if (i4 < jArrM6390ixm.length - 1 && i5 + i6 != jArrM6390ixm[i4 + 1]) {
                this.f6287YbLdHgwGPDjtfZsN = false;
            }
            int i7 = i5 - i2;
            if (i7 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            long j3 = i7;
            if (byteOrderedDataInputStream.skip(j3) != j3) {
                Log.d("ExifInterface", "Failed to skip " + i7 + " bytes.");
                return;
            }
            int i8 = i2 + i7;
            byte[] bArr2 = new byte[i6];
            if (byteOrderedDataInputStream.read(bArr2) != i6) {
                Log.d("ExifInterface", "Failed to read " + i6 + " bytes.");
                return;
            }
            i2 = i8 + i6;
            System.arraycopy(bArr2, 0, bArr, i3, i6);
            i3 += i6;
        }
        this.f6288zyhKq = bArr;
        if (this.f6287YbLdHgwGPDjtfZsN) {
            this.f6275DjtfZs = (int) jArrM6390ixm[0];
            this.f6282qkFVOXoB = i;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m6366oBRSAaY(final SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ExifInterfaceUtils.Api23Impl.m6395zyhKqkFVOX(mediaMetadataRetriever, new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1

                    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
                    public long f6296hKqkFVOX;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }

                    @Override // android.media.MediaDataSource
                    public long getSize() {
                        return -1L;
                    }

                    @Override // android.media.MediaDataSource
                    public int readAt(long j, byte[] bArr, int i2, int i3) {
                        if (i3 == 0) {
                            return 0;
                        }
                        if (j < 0) {
                            return -1;
                        }
                        try {
                            long j2 = this.f6296hKqkFVOX;
                            if (j2 != j) {
                                if (j2 >= 0 && j >= j2 + ((long) seekableByteOrderedDataInputStream.available())) {
                                    return -1;
                                }
                                seekableByteOrderedDataInputStream.m6387lCixm(j);
                                this.f6296hKqkFVOX = j;
                            }
                            if (i3 > seekableByteOrderedDataInputStream.available()) {
                                i3 = seekableByteOrderedDataInputStream.available();
                            }
                            int i4 = seekableByteOrderedDataInputStream.read(bArr, i2, i3);
                            if (i4 >= 0) {
                                this.f6296hKqkFVOX += (long) i4;
                                return i4;
                            }
                        } catch (IOException unused) {
                        }
                        this.f6296hKqkFVOX = -1L;
                        return -1;
                    }
                });
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f6289jtfZsNJMlC[0].put("ImageWidth", ExifAttribute.m6378jtfZsNJMlC(Integer.parseInt(strExtractMetadata), this.f6285puWeUzyhK));
                }
                if (strExtractMetadata2 != null) {
                    this.f6289jtfZsNJMlC[0].put("ImageLength", ExifAttribute.m6378jtfZsNJMlC(Integer.parseInt(strExtractMetadata2), this.f6285puWeUzyhK));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    this.f6289jtfZsNJMlC[0].put("Orientation", ExifAttribute.m6378jtfZsNJMlC(i, this.f6285puWeUzyhK));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    seekableByteOrderedDataInputStream.m6387lCixm(i3);
                    byte[] bArr = new byte[6];
                    if (seekableByteOrderedDataInputStream.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, f6271oBRSAaYb)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (seekableByteOrderedDataInputStream.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.f6278EcrQTnpuWeU = i5;
                    m6341EcrQTnpuWeU(bArr2, 0);
                }
                if (f6241lCixm) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m6367VOXoBRSAaYb() throws Throwable {
        m6339OXoBRS(0, 5);
        m6339OXoBRS(0, 4);
        m6339OXoBRS(5, 4);
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[1].get("PixelXDimension");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[1].get("PixelYDimension");
        if (exifAttribute != null && exifAttribute2 != null) {
            this.f6289jtfZsNJMlC[0].put("ImageWidth", exifAttribute);
            this.f6289jtfZsNJMlC[0].put("ImageLength", exifAttribute2);
        }
        if (this.f6289jtfZsNJMlC[4].isEmpty() && m6343RSAaY(this.f6289jtfZsNJMlC[5])) {
            HashMap[] mapArr = this.f6289jtfZsNJMlC;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m6343RSAaY(this.f6289jtfZsNJMlC[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m6344XoBRSAaYbLdHgw(0, "ThumbnailOrientation", "Orientation");
        m6344XoBRSAaYbLdHgw(0, "ThumbnailImageLength", "ImageLength");
        m6344XoBRSAaYbLdHgw(0, "ThumbnailImageWidth", "ImageWidth");
        m6344XoBRSAaYbLdHgw(5, "ThumbnailOrientation", "Orientation");
        m6344XoBRSAaYbLdHgw(5, "ThumbnailImageLength", "ImageLength");
        m6344XoBRSAaYbLdHgw(5, "ThumbnailImageWidth", "ImageWidth");
        m6344XoBRSAaYbLdHgw(4, "Orientation", "ThumbnailOrientation");
        m6344XoBRSAaYbLdHgw(4, "ImageLength", "ThumbnailImageLength");
        m6344XoBRSAaYbLdHgw(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:13:0x001e, B:15:0x0022, B:16:0x0030, B:18:0x0038, B:20:0x0041, B:31:0x0061, B:21:0x0045, B:23:0x004b, B:26:0x0052, B:29:0x005a, B:30:0x005e, B:32:0x006b, B:34:0x0075, B:37:0x007d, B:40:0x0085, B:43:0x008d, B:48:0x009b, B:50:0x009f), top: B:61:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m6368jtfZsNJMlC(InputStream inputStream) {
        boolean z;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i = 0; i < f6240kFVOXoBRSAaY.length; i++) {
            try {
                try {
                    this.f6289jtfZsNJMlC[i] = new HashMap();
                } catch (Throwable th) {
                    m6356zyhKqkFVOX();
                    if (f6241lCixm) {
                        m6334lCixm();
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                z = f6241lCixm;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m6356zyhKqkFVOX();
                if (z) {
                    m6334lCixm();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e2) {
                e = e2;
                z = f6241lCixm;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m6356zyhKqkFVOX();
                if (z) {
                    m6334lCixm();
                    return;
                }
                return;
            }
        }
        if (!this.f6293oBRSAaY) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
            this.f6276RSAaYb = m6363qkFVOXoBRSAaY(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m6331YbLdHgw(this.f6276RSAaYb)) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(inputStream);
            if (this.f6293oBRSAaY) {
                m6359zyhKq(seekableByteOrderedDataInputStream);
            } else {
                int i2 = this.f6276RSAaYb;
                if (i2 == 12) {
                    m6366oBRSAaY(seekableByteOrderedDataInputStream);
                } else if (i2 == 7) {
                    m6355puWeUzyhK(seekableByteOrderedDataInputStream);
                } else if (i2 == 10) {
                    m6351qkFVOXoB(seekableByteOrderedDataInputStream);
                } else {
                    m6357YbLdHgwGPDjtfZsN(seekableByteOrderedDataInputStream);
                }
            }
            seekableByteOrderedDataInputStream.m6387lCixm(this.f6278EcrQTnpuWeU);
            m6349OXoBRSAa(seekableByteOrderedDataInputStream);
        } else {
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream);
            int i3 = this.f6276RSAaYb;
            if (i3 == 4) {
                m6361jtfZsNJMlC(byteOrderedDataInputStream, 0, 0);
            } else if (i3 == 13) {
                m6340lCixm(byteOrderedDataInputStream);
            } else if (i3 == 9) {
                m6336fZsNJMl(byteOrderedDataInputStream);
            } else if (i3 == 14) {
                m6350RSAaYbLdHgwGP(byteOrderedDataInputStream);
            }
        }
        m6356zyhKqkFVOX();
        if (f6241lCixm) {
            m6334lCixm();
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m6369hKqkFVOX(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
            try {
                ByteOrder byteOrderM6347ZsNJMlCixm = m6347ZsNJMlCixm(byteOrderedDataInputStream2);
                this.f6285puWeUzyhK = byteOrderM6347ZsNJMlCixm;
                byteOrderedDataInputStream2.m6370RSAaYb(byteOrderM6347ZsNJMlCixm);
                boolean z = byteOrderedDataInputStream2.readShort() == 85;
                byteOrderedDataInputStream2.close();
                return z;
            } catch (Exception unused) {
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
        public SeekableByteOrderedDataInputStream(byte[] bArr) {
            super(bArr);
            this.f6302hKqkFVOX.mark(Integer.MAX_VALUE);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m6387lCixm(long j) throws IOException {
            int i = this.f6299VOXoBRSAa;
            if (i > j) {
                this.f6299VOXoBRSAa = 0;
                this.f6302hKqkFVOX.reset();
            } else {
                j -= (long) i;
            }
            m6373oBRSAaY((int) j);
        }

        public SeekableByteOrderedDataInputStream(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f6302hKqkFVOX.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String m6332EcrQTnpuWeUzy(String str) {
        if (str == null) {
            throw new NullPointerException(wpHIHuNE.HuRV);
        }
        ExifAttribute exifAttributeM6335RSAaYb = m6335RSAaYb(str);
        if (exifAttributeM6335RSAaYb != null) {
            if (!f6272jtfZsNJMl.contains(str)) {
                return exifAttributeM6335RSAaYb.m6381fZsNJMl(this.f6285puWeUzyhK);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = exifAttributeM6335RSAaYb.f6307zyhKqkFVOX;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + exifAttributeM6335RSAaYb.f6307zyhKqkFVOX);
                    return null;
                }
                Rational[] rationalArr = (Rational[]) exifAttributeM6335RSAaYb.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK);
                if (rationalArr == null || rationalArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(rationalArr));
                    return null;
                }
                Rational rational = rationalArr[0];
                Integer numValueOf = Integer.valueOf((int) (rational.f6313zyhKqkFVOX / rational.f6312EcrQTnpuWeUzy));
                Rational rational2 = rationalArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (rational2.f6313zyhKqkFVOX / rational2.f6312EcrQTnpuWeUzy));
                Rational rational3 = rationalArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (rational3.f6313zyhKqkFVOX / rational3.f6312EcrQTnpuWeUzy)));
            }
            try {
                return Double.toString(exifAttributeM6335RSAaYb.m6383puWeUzyhK(this.f6285puWeUzyhK));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m6337xb13f1487(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws Throwable {
        ExifAttribute exifAttributeM6378jtfZsNJMlC;
        ExifAttribute exifAttributeM6378jtfZsNJMlC2;
        ExifAttribute exifAttribute = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("DefaultCropSize");
        ExifAttribute exifAttribute2 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("SensorTopBorder");
        ExifAttribute exifAttribute3 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get(GTuSOo.SRTIHsyEnhCqSA);
        ExifAttribute exifAttribute4 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("SensorBottomBorder");
        ExifAttribute exifAttribute5 = (ExifAttribute) this.f6289jtfZsNJMlC[i].get("SensorRightBorder");
        if (exifAttribute == null) {
            if (exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null || exifAttribute5 == null) {
                m6346eUzyhK(seekableByteOrderedDataInputStream, i);
                return;
            }
            int iM6382lCixm = exifAttribute2.m6382lCixm(this.f6285puWeUzyhK);
            int iM6382lCixm2 = exifAttribute4.m6382lCixm(this.f6285puWeUzyhK);
            int iM6382lCixm3 = exifAttribute5.m6382lCixm(this.f6285puWeUzyhK);
            int iM6382lCixm4 = exifAttribute3.m6382lCixm(this.f6285puWeUzyhK);
            if (iM6382lCixm2 <= iM6382lCixm || iM6382lCixm3 <= iM6382lCixm4) {
                return;
            }
            ExifAttribute exifAttributeM6378jtfZsNJMlC3 = ExifAttribute.m6378jtfZsNJMlC(iM6382lCixm2 - iM6382lCixm, this.f6285puWeUzyhK);
            ExifAttribute exifAttributeM6378jtfZsNJMlC4 = ExifAttribute.m6378jtfZsNJMlC(iM6382lCixm3 - iM6382lCixm4, this.f6285puWeUzyhK);
            this.f6289jtfZsNJMlC[i].put("ImageLength", exifAttributeM6378jtfZsNJMlC3);
            this.f6289jtfZsNJMlC[i].put("ImageWidth", exifAttributeM6378jtfZsNJMlC4);
            return;
        }
        if (exifAttribute.f6307zyhKqkFVOX == 5) {
            Rational[] rationalArr = (Rational[]) exifAttribute.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK);
            if (rationalArr == null || rationalArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(rationalArr));
                return;
            }
            exifAttributeM6378jtfZsNJMlC = ExifAttribute.m6375RSAaYb(rationalArr[0], this.f6285puWeUzyhK);
            exifAttributeM6378jtfZsNJMlC2 = ExifAttribute.m6375RSAaYb(rationalArr[1], this.f6285puWeUzyhK);
        } else {
            int[] iArr = (int[]) exifAttribute.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            exifAttributeM6378jtfZsNJMlC = ExifAttribute.m6378jtfZsNJMlC(iArr[0], this.f6285puWeUzyhK);
            exifAttributeM6378jtfZsNJMlC2 = ExifAttribute.m6378jtfZsNJMlC(iArr[1], this.f6285puWeUzyhK);
        }
        this.f6289jtfZsNJMlC[i].put("ImageWidth", exifAttributeM6378jtfZsNJMlC);
        this.f6289jtfZsNJMlC[i].put("ImageLength", exifAttributeM6378jtfZsNJMlC2);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m6340lCixm(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (f6241lCixm) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m6370RSAaYb(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f6244ZsNJMlCixm;
        byteOrderedDataInputStream.m6373oBRSAaY(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = byteOrderedDataInputStream.readInt();
                byte[] bArr2 = new byte[4];
                if (byteOrderedDataInputStream.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, f6252Cixm)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f6238XoBRSAaYbLdHgw)) {
                    return;
                }
                if (Arrays.equals(bArr2, f6234EcrQTnpuWeU)) {
                    byte[] bArr3 = new byte[i];
                    if (byteOrderedDataInputStream.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ExifInterfaceUtils.m6391zyhKqkFVOX(bArr2));
                    }
                    int i3 = byteOrderedDataInputStream.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.f6278EcrQTnpuWeU = i2;
                        m6341EcrQTnpuWeU(bArr3, 0);
                        m6367VOXoBRSAaYb();
                        m6349OXoBRSAa(new ByteOrderedDataInputStream(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                byteOrderedDataInputStream.m6373oBRSAaY(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException(TmKfQlOa.AdDdcbjnMLAOsSh);
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m6342VOXoBRSAa(HashMap map) {
        ExifAttribute exifAttribute;
        int iM6382lCixm;
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get(KLiisXuGtUW.OOjqLiMZFUTzJ);
        if (exifAttribute2 != null) {
            int[] iArr = (int[]) exifAttribute2.m6384YbLdHgwGPDjtfZsN(this.f6285puWeUzyhK);
            int[] iArr2 = f6263AaYbLdHgwGPDjtfZ;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f6276RSAaYb == 3 && (exifAttribute = (ExifAttribute) map.get("PhotometricInterpretation")) != null && (((iM6382lCixm = exifAttribute.m6382lCixm(this.f6285puWeUzyhK)) == 1 && Arrays.equals(iArr, f6254EcrQTnpuWeUz)) || (iM6382lCixm == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f6241lCixm) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m6350RSAaYbLdHgwGP(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (f6241lCixm) {
            Log.d("ExifInterface", IlwauBJaofeFM.hVryHHfPcvDo + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.m6370RSAaYb(ByteOrder.LITTLE_ENDIAN);
        byteOrderedDataInputStream.m6373oBRSAaY(f6242eUzyhK.length);
        int i = byteOrderedDataInputStream.readInt() + 8;
        byte[] bArr = f6247OXoBRSAa;
        byteOrderedDataInputStream.m6373oBRSAaY(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (byteOrderedDataInputStream.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = byteOrderedDataInputStream.readInt();
                int i3 = length + 8;
                if (Arrays.equals(f6257YbLdHgw, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (byteOrderedDataInputStream.read(bArr3) == i2) {
                        this.f6278EcrQTnpuWeU = i3;
                        m6341EcrQTnpuWeU(bArr3, 0);
                        m6349OXoBRSAa(new ByteOrderedDataInputStream(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ExifInterfaceUtils.m6391zyhKqkFVOX(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                byteOrderedDataInputStream.m6373oBRSAaY(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1091)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m6361jtfZsNJMlC(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.m6361jtfZsNJMlC(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int, int):void");
    }

    public static class ExifTag {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f6308EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f6309RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f6310ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f6311zyhKqkFVOX;

        public ExifTag(String str, int i, int i2) {
            this.f6308EcrQTnpuWeUzy = str;
            this.f6311zyhKqkFVOX = i;
            this.f6310ixm = i2;
            this.f6309RSAaYb = -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m6385zyhKqkFVOX(int i) {
            int i2;
            int i3 = this.f6310ixm;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f6309RSAaYb) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }

        public ExifTag(String str, int i, int i2, int i3) {
            this.f6308EcrQTnpuWeUzy = str;
            this.f6311zyhKqkFVOX = i;
            this.f6310ixm = i2;
            this.f6309RSAaYb = i3;
        }
    }

    public ExifInterface(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public ExifInterface(InputStream inputStream, int i) {
        ExifTag[][] exifTagArr = f6240kFVOXoBRSAaY;
        this.f6289jtfZsNJMlC = new HashMap[exifTagArr.length];
        this.f6290qkFVOXoBRSAaY = new HashSet(exifTagArr.length);
        this.f6285puWeUzyhK = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f6286zyhKqkFVOX = null;
            if (i == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f6271oBRSAaYb.length);
                if (!m6329DjtfZsNJMl(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f6293oBRSAaY = true;
                this.f6284ixm = null;
                this.f6274EcrQTnpuWeUzy = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f6284ixm = (AssetManager.AssetInputStream) inputStream;
                this.f6274EcrQTnpuWeUzy = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (m6330EcrQTnpuWeUz(fileInputStream.getFD())) {
                    this.f6284ixm = null;
                    this.f6274EcrQTnpuWeUzy = fileInputStream.getFD();
                } else {
                    this.f6284ixm = null;
                    this.f6274EcrQTnpuWeUzy = null;
                }
            } else {
                this.f6284ixm = null;
                this.f6274EcrQTnpuWeUzy = null;
            }
            m6368jtfZsNJMlC(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
