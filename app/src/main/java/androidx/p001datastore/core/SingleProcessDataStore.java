package androidx.p001datastore.core;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC0627fk;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2213DjtfZsNJMlCixm;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0344Ve;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2326xm;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.T8;
import com.dev47apps.obsdroidcam.U8;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 T*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003UVWBr\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00120\b\u0002\u0010\u000e\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t0\b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0016\u001a\u00028\u00002\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010$J\u0013\u0010&\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u0013\u0010'\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010$J\u0013\u0010(\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b(\u0010$J?\u0010+\u001a\u00028\u00002\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t2\u0006\u0010*\u001a\u00020)H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u0010;\u001a\b\u0012\u0004\u0012\u00028\u0000068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR&\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000F0E8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bG\u0010H\u0012\u0004\bI\u0010JRC\u0010N\u001a,\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bL\u0010MR \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006X"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore;", "T", "Landroidx/datastore/core/DataStore;", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/Serializer;", "serializer", "", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "Lcom/dev47apps/obsdroidcam/Ho;", "", "initTasksList", "Landroidx/datastore/core/CorruptionHandler;", "corruptionHandler", "Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "scope", "<init>", "(Lcom/dev47apps/obsdroidcam/ᢷì㻓g㭗w㞽á㔅GጎPᲹD㕶j㐢ÇᶥtゝâⶂÛ㟧f㐑Áᎂà㘯Z㒡è㑾Ù;Landroidx/datastore/core/Serializer;Ljava/util/List;Landroidx/datastore/core/CorruptionHandler;Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;)V", "transform", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "newData", "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz", "(Ljava/lang/Object;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "read", "㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L", "(Landroidx/datastore/core/SingleProcessDataStore$Message$Read;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "update", "ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ", "(Landroidx/datastore/core/SingleProcessDataStore$Message$Update;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿", "(Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖", "Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾", "㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è", "Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ", "Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;", "callerContext", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "(Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;)Ljava/lang/Object;", "ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ", "(Ljava/io/File;)V", "Lcom/dev47apps/obsdroidcam/ᢷì㻓g㭗w㞽á㔅GጎPᲹD㕶j㐢ÇᶥtゝâⶂÛ㟧f㐑Áᎂà㘯Z㒡è㑾Ù;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Landroidx/datastore/core/Serializer;", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "Landroidx/datastore/core/CorruptionHandler;", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "Lcom/dev47apps/obsdroidcam/㝁ìᐗgぜwᣂáⅎG㫂P㽘D㿚jᣰÇᲨtᒬâᣳÛⰤfᦵÁᆝàᘌZ㭡èᕚÙᣋsᎹN㘾J㯧À㭮ð㬹M㭆éㅬú;", "Lcom/dev47apps/obsdroidcam/ᝉcᘥrづî㽀QၯøᩎTᔱn㡲Ì㦛pₒuᯅWዠõጟe㺖U㧅ÈᡅÉạÚ㬲z㼩ûⱄyⲊÅᓆÃ㒷ÄⶭïᚔÝᒣh;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "Lcom/dev47apps/obsdroidcam/ᝉcᘥrづî㽀QၯøᩎTᔱn㡲Ì㦛pₒuᯅWዠõጟe㺖U㧅ÈᡅÉạÚ㬲z㼩ûⱄyⲊÅᓆÃ㒷ÄⶭïᚔÝᒣh;", "getData", "()Lcom/dev47apps/obsdroidcam/ᝉcᘥrづî㽀QၯøᩎTᔱn㡲Ì㦛pₒuᯅWዠõጟe㺖U㧅ÈᡅÉạÚ㬲z㼩ûⱄyⲊÅᓆÃ㒷ÄⶭïᚔÝᒣh;", "data", "", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "Ljava/lang/String;", "SCRATCH_SUFFIX", "㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY", "Lcom/dev47apps/obsdroidcam/p2;", "㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ", "()Ljava/io/File;", "file", "Lcom/dev47apps/obsdroidcam/T8;", "Landroidx/datastore/core/State;", "㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K", "Lcom/dev47apps/obsdroidcam/T8;", "getDownstreamFlow$annotations", "()V", "downstreamFlow", "ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎", "Ljava/util/List;", "initTasks", "Landroidx/datastore/core/SimpleActor;", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò", "Landroidx/datastore/core/SimpleActor;", "actor", "㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N", "Companion", "Message", "UncloseableOutputStream", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SingleProcessDataStore<T> implements DataStore<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final Serializer serializer;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC2206gwGPDjtfZsNJM scope;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and from kotlin metadata */
    public final SimpleActor actor;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and from kotlin metadata */
    public List initTasks;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
    public final CorruptionHandler corruptionHandler;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and from kotlin metadata */
    public final T8 downstreamFlow;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public final gwGPDjtfZ produceFile;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and from kotlin metadata */
    public final String SCRATCH_SUFFIX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC1049p2 file;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and from kotlin metadata */
    public final crQTnpuWeUzyh data;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Set f5775DjtfZs = new LinkedHashSet();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Object f5776qkFVOXoB = new Object();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Companion;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "()Ljava/lang/Object;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Object m5885EcrQTnpuWeUzy() {
            return SingleProcessDataStore.f5776qkFVOXoB;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Set m5886zyhKqkFVOX() {
            return SingleProcessDataStore.f5775DjtfZs;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message;", "T", "", "<init>", "()V", "Read", "Update", "Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class Message<T> {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Landroidx/datastore/core/State;", "lastState", "<init>", "(Landroidx/datastore/core/State;)V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Read<T> extends Message<T> {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
            public final State lastState;

            public Read(State state) {
                super(null);
                this.lastState = state;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from getter */
            public State getLastState() {
                return this.lastState;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002BT\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR6\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "T", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Lkotlin/Function2;", "Lcom/dev47apps/obsdroidcam/ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn;", "", "transform", "Lcom/dev47apps/obsdroidcam/㧳xᮽm㽑Ëㅡë㲡㹱ᝫ㨒ᴏᝈ㣎Ⱋ㬭ᕈၮᡋ㗈ሼ㺭უḉၺጡፇᤃបဟ㷩ᰇ;", "ack", "Landroidx/datastore/core/State;", "lastState", "Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;", "callerContext", "<init>", "(Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;Lcom/dev47apps/obsdroidcam/㧳xᮽm㽑Ëㅡë㲡㹱ᝫ㨒ᴏᝈ㣎Ⱋ㬭ᕈၮᡋ㗈ሼ㺭უḉၺጡፇᤃបဟ㷩ᰇ;Landroidx/datastore/core/State;Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;)V", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "()Lcom/dev47apps/obsdroidcam/ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "Lcom/dev47apps/obsdroidcam/㧳xᮽm㽑Ëㅡë㲡㹱ᝫ㨒ᴏᝈ㣎Ⱋ㬭ᕈၮᡋ㗈ሼ㺭უḉၺጡፇᤃបဟ㷩ᰇ;", "()Lcom/dev47apps/obsdroidcam/㧳xᮽm㽑Ëㅡë㲡㹱ᝫ㨒ᴏᝈ㣎Ⱋ㬭ᕈၮᡋ㗈ሼ㺭უḉၺጡፇᤃបဟ㷩ᰇ;", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;", "()Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Update<T> extends Message<T> {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
            public final InterfaceC2326xm ack;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
            public final InterfaceC2263LdHgwGPDjt callerContext;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
            public final State lastState;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
            public final InterfaceC1999vIEcrQ transform;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Update(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, InterfaceC2326xm interfaceC2326xm, State state, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
                super(null);
                N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "transform");
                N.m18278jtfZsNJMlC(interfaceC2326xm, "ack");
                N.m18278jtfZsNJMlC(interfaceC2263LdHgwGPDjt, "callerContext");
                this.transform = interfaceC1999vIEcrQ;
                this.ack = interfaceC2326xm;
                this.lastState = state;
                this.callerContext = interfaceC2263LdHgwGPDjt;
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from getter */
            public final InterfaceC2263LdHgwGPDjt getCallerContext() {
                return this.callerContext;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from getter */
            public final InterfaceC1999vIEcrQ getTransform() {
                return this.transform;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from getter */
            public State getLastState() {
                return this.lastState;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from getter */
            public final InterfaceC2326xm getAck() {
                return this.ack;
            }
        }

        public /* synthetic */ Message(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        private Message() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/datastore/core/SingleProcessDataStore$UncloseableOutputStream;", "Ljava/io/OutputStream;", "Ljava/io/FileOutputStream;", "fileOutputStream", "<init>", "(Ljava/io/FileOutputStream;)V", "", "b", "Lcom/dev47apps/obsdroidcam/Ho;", "write", "(I)V", "", "([B)V", "bytes", "off", "len", "([BII)V", "close", "()V", "flush", "㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ", "Ljava/io/FileOutputStream;", "getFileOutputStream", "()Ljava/io/FileOutputStream;", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class UncloseableOutputStream extends OutputStream {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and from kotlin metadata */
        public final FileOutputStream fileOutputStream;

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            N.m18278jtfZsNJMlC(fileOutputStream, "fileOutputStream");
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(int b) throws IOException {
            this.fileOutputStream.write(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b) throws IOException {
            N.m18278jtfZsNJMlC(b, "b");
            this.fileOutputStream.write(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int off, int len) throws IOException {
            N.m18278jtfZsNJMlC(bytes, "bytes");
            this.fileOutputStream.write(bytes, off, len);
        }
    }

    public SingleProcessDataStore(gwGPDjtfZ gwgpdjtfz, Serializer serializer, List list, CorruptionHandler corruptionHandler, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "produceFile");
        N.m18278jtfZsNJMlC(serializer, "serializer");
        N.m18278jtfZsNJMlC(list, "initTasksList");
        N.m18278jtfZsNJMlC(corruptionHandler, "corruptionHandler");
        N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "scope");
        this.produceFile = gwgpdjtfz;
        this.serializer = serializer;
        this.corruptionHandler = corruptionHandler;
        this.scope = interfaceC2206gwGPDjtfZsNJM;
        this.data = jtfZsNJMl.m22694zyhKq(new SingleProcessDataStore$data$1(this, null));
        this.SCRATCH_SUFFIX = ".tmp";
        this.file = AbstractC1274u2.m21561zyhKqkFVOX(new SingleProcessDataStore$file$2(this));
        this.downstreamFlow = AbstractC0627fk.m20307zyhKqkFVOX(UnInitialized.f5874zyhKqkFVOX);
        this.initTasks = AbstractC2183aYbLdHgw.m25145EcrQTnpuW(list);
        this.actor = new SimpleActor(interfaceC2206gwGPDjtfZsNJM, new SingleProcessDataStore$actor$1(this), SingleProcessDataStore$actor$2.f5795hKqkFVOX, new SingleProcessDataStore$actor$3(this, null));
    }

    @Override // androidx.p001datastore.core.DataStore
    public crQTnpuWeUzyh getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m5874EcrQTnpuWeU(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(N.m18266DjtfZs("Unable to create parent directories of ", file));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Object m5875lCixm(vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        if (viecrqtn instanceof SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) viecrqtn;
            int i = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5839RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5839RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, viecrqtn);
        }
        Object obj = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5840EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5839RSAaY;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5841hKqkFVOX;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                return Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                th = th;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                throw th;
            }
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5841hKqkFVOX = this;
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f5839RSAaY = 1;
            if (m5878ixm(singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            return Ho.f16996zyhKqkFVOX;
        } catch (Throwable th2) {
            th = th2;
            singleProcessDataStore = this;
            singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readData$1, com.dev47apps.obsdroidcam.ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮Tⴝn] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.datastore.core.Serializer] */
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
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Object m5876sNJMlCixm(vIEcrQTn viecrqtn) throws Throwable {
        ?? singleProcessDataStore$readData$1;
        ?? fileInputStream;
        Throwable th;
        ?? r2;
        if (viecrqtn instanceof SingleProcessDataStore$readData$1) {
            SingleProcessDataStore$readData$1 singleProcessDataStore$readData$2 = (SingleProcessDataStore$readData$1) viecrqtn;
            int i = singleProcessDataStore$readData$2.f5850jtfZsNJMlC;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readData$2.f5850jtfZsNJMlC = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                singleProcessDataStore$readData$1 = singleProcessDataStore$readData$2;
            } else {
                singleProcessDataStore$readData$1 = new SingleProcessDataStore$readData$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readData$1 = new SingleProcessDataStore$readData$1(this, viecrqtn);
        }
        Object objMo5850EcrQTnpuWeUzy = singleProcessDataStore$readData$1.f5847RSAaY;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readData$1.f5850jtfZsNJMlC;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) singleProcessDataStore$readData$1.f5846VOXoBRSAa;
                fileInputStream = (Closeable) singleProcessDataStore$readData$1.f5848EcrQTnpuWeUz;
                singleProcessDataStore$readData$1 = (SingleProcessDataStore) singleProcessDataStore$readData$1.f5851hKqkFVOX;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objMo5850EcrQTnpuWeUzy);
                    r2 = fileInputStream;
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(r2, th);
                    return objMo5850EcrQTnpuWeUzy;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileInputStream, th);
                        throw th3;
                    }
                }
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objMo5850EcrQTnpuWeUzy);
            try {
                fileInputStream = new FileInputStream(m5883zyhKqkFVOX());
                try {
                    ?? r6 = this.serializer;
                    singleProcessDataStore$readData$1.f5851hKqkFVOX = this;
                    singleProcessDataStore$readData$1.f5848EcrQTnpuWeUz = fileInputStream;
                    singleProcessDataStore$readData$1.f5846VOXoBRSAa = null;
                    singleProcessDataStore$readData$1.f5850jtfZsNJMlC = 1;
                    objMo5850EcrQTnpuWeUzy = r6.mo5850EcrQTnpuWeUzy(fileInputStream, singleProcessDataStore$readData$1);
                    if (objMo5850EcrQTnpuWeUzy == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                    th = null;
                    r2 = fileInputStream;
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(r2, th);
                    return objMo5850EcrQTnpuWeUzy;
                } catch (Throwable th4) {
                    th = th4;
                    singleProcessDataStore$readData$1 = this;
                    throw th;
                }
            } catch (FileNotFoundException e) {
                e = e;
                singleProcessDataStore$readData$1 = this;
                if (singleProcessDataStore$readData$1.m5883zyhKqkFVOX().exists()) {
                    throw e;
                }
                return singleProcessDataStore$readData$1.serializer.mo5852zyhKqkFVOX();
            }
        } catch (FileNotFoundException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b6, code lost:
    
        if (r9 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.dev47apps.obsdroidcam.㧳xᮽm㽑Ëㅡë㲡㹱ᝫ㨒ᴏᝈ㣎Ⱋ㬭ᕈၮᡋ㗈ሼ㺭უḉၺጡፇᤃបဟ㷩ᰇ] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5877DjtfZsNJMl(Message.Update update, vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$handleUpdate$1 singleProcessDataStore$handleUpdate$1;
        Object objM17575EcrQTnpuWeUzy;
        ?? r9;
        InterfaceC2326xm ack;
        SingleProcessDataStore<T> singleProcessDataStore;
        Object objM5884hKqkFVOX;
        ?? r10;
        if (viecrqtn instanceof SingleProcessDataStore$handleUpdate$1) {
            singleProcessDataStore$handleUpdate$1 = (SingleProcessDataStore$handleUpdate$1) viecrqtn;
            int i = singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(this, viecrqtn);
        }
        Object obj = singleProcessDataStore$handleUpdate$1.f5812RSAaY;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC;
        boolean z = true;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        InterfaceC2326xm interfaceC2326xm = (InterfaceC2326xm) singleProcessDataStore$handleUpdate$1.f5811VOXoBRSAa;
                        singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$handleUpdate$1.f5813EcrQTnpuWeUz;
                        Message.Update update2 = (Message.Update) singleProcessDataStore$handleUpdate$1.f5816hKqkFVOX;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                        ack = interfaceC2326xm;
                        r10 = update2;
                    } else if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                InterfaceC2326xm interfaceC2326xm2 = (InterfaceC2326xm) singleProcessDataStore$handleUpdate$1.f5816hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                update = interfaceC2326xm2;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(obj);
                r9 = update;
                AbstractC2213DjtfZsNJMlCixm.m25307RSAaYb(r9, objM17575EcrQTnpuWeUzy);
                return Ho.f16996zyhKqkFVOX;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            ack = update.getAck();
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                State state = (State) this.downstreamFlow.getValue();
                if (state instanceof Data) {
                    InterfaceC1999vIEcrQ transform = update.getTransform();
                    InterfaceC2263LdHgwGPDjt callerContext = update.getCallerContext();
                    singleProcessDataStore$handleUpdate$1.f5816hKqkFVOX = ack;
                    singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC = 1;
                    objM5884hKqkFVOX = m5884hKqkFVOX(transform, callerContext, singleProcessDataStore$handleUpdate$1);
                    if (objM5884hKqkFVOX == objM18390jtfZsNJMlC) {
                    }
                    InterfaceC2326xm interfaceC2326xm3 = ack;
                    obj = objM5884hKqkFVOX;
                    update = interfaceC2326xm3;
                    objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(obj);
                    r9 = update;
                    AbstractC2213DjtfZsNJMlCixm.m25307RSAaYb(r9, objM17575EcrQTnpuWeUzy);
                    return Ho.f16996zyhKqkFVOX;
                }
                if (!(state instanceof ReadException)) {
                    z = state instanceof UnInitialized;
                }
                if (!z) {
                    if (state instanceof Final) {
                        throw ((Final) state).getFinalException();
                    }
                    throw new C0572ea();
                }
                if (state != update.getLastState()) {
                    throw ((ReadException) state).getReadException();
                }
                singleProcessDataStore$handleUpdate$1.f5816hKqkFVOX = update;
                singleProcessDataStore$handleUpdate$1.f5813EcrQTnpuWeUz = this;
                singleProcessDataStore$handleUpdate$1.f5811VOXoBRSAa = ack;
                singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC = 2;
                if (m5875lCixm(singleProcessDataStore$handleUpdate$1) != objM18390jtfZsNJMlC) {
                    singleProcessDataStore = this;
                    r10 = update;
                }
                return objM18390jtfZsNJMlC;
            } catch (Throwable th) {
                th = th;
                update = ack;
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                r9 = update;
            }
            InterfaceC1999vIEcrQ transform2 = r10.getTransform();
            InterfaceC2263LdHgwGPDjt callerContext2 = r10.getCallerContext();
            singleProcessDataStore$handleUpdate$1.f5816hKqkFVOX = ack;
            singleProcessDataStore$handleUpdate$1.f5813EcrQTnpuWeUz = null;
            singleProcessDataStore$handleUpdate$1.f5811VOXoBRSAa = null;
            singleProcessDataStore$handleUpdate$1.f5815jtfZsNJMlC = 3;
            objM5884hKqkFVOX = singleProcessDataStore.m5884hKqkFVOX(transform2, callerContext2, singleProcessDataStore$handleUpdate$1);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:34:0x00d7->B:60:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Object m5878ixm(vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$1;
        U8 u8M19649EcrQTnpuWeUzy;
        C0365Ye c0365Ye;
        SingleProcessDataStore<T> singleProcessDataStore;
        C0365Ye c0365Ye2;
        SingleProcessDataStore<T> singleProcessDataStore2;
        C0365Ye c0365Ye3;
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1;
        Iterator<T> it;
        U8 u8;
        C0344Ve c0344Ve;
        C0344Ve c0344Ve2;
        SingleProcessDataStore<T> singleProcessDataStore3;
        C0365Ye c0365Ye4;
        U8 u9;
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ;
        if (viecrqtn instanceof SingleProcessDataStore$readAndInit$1) {
            singleProcessDataStore$readAndInit$1 = (SingleProcessDataStore$readAndInit$1) viecrqtn;
            int i = singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, viecrqtn);
        }
        Object objM5880AaYbLdHgwGPDjtfZ = singleProcessDataStore$readAndInit$1.f5820zyhKqkFVO;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM5880AaYbLdHgwGPDjtfZ);
            if (!(N.m18265EcrQTnpuWeUzy(this.downstreamFlow.getValue(), UnInitialized.f5874zyhKqkFVOX) || (this.downstreamFlow.getValue() instanceof ReadException))) {
                throw new IllegalStateException("Check failed.");
            }
            u8M19649EcrQTnpuWeUzy = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
            c0365Ye = new C0365Ye();
            singleProcessDataStore$readAndInit$1.f5825hKqkFVOX = this;
            singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz = u8M19649EcrQTnpuWeUzy;
            singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa = c0365Ye;
            singleProcessDataStore$readAndInit$1.f5819RSAaY = c0365Ye;
            singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = 1;
            objM5880AaYbLdHgwGPDjtfZ = m5880AaYbLdHgwGPDjtfZ(singleProcessDataStore$readAndInit$1);
            if (objM5880AaYbLdHgwGPDjtfZ != objM18390jtfZsNJMlC) {
                singleProcessDataStore = this;
                c0365Ye2 = c0365Ye;
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            c0365Ye = (C0365Ye) singleProcessDataStore$readAndInit$1.f5819RSAaY;
            c0365Ye2 = (C0365Ye) singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa;
            u8M19649EcrQTnpuWeUzy = (U8) singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz;
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f5825hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM5880AaYbLdHgwGPDjtfZ);
        } else {
            if (i2 == 2) {
                it = (Iterator) singleProcessDataStore$readAndInit$1.f5824jtfZsNJMlC;
                singleProcessDataStore$readAndInit$api$1 = (SingleProcessDataStore$readAndInit$api$1) singleProcessDataStore$readAndInit$1.f5823LdHgwGPDjtfZsNJM;
                c0344Ve = (C0344Ve) singleProcessDataStore$readAndInit$1.f5819RSAaY;
                c0365Ye3 = (C0365Ye) singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa;
                u8 = (U8) singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz;
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f5825hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM5880AaYbLdHgwGPDjtfZ);
                while (it.hasNext()) {
                    interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) it.next();
                    singleProcessDataStore$readAndInit$1.f5825hKqkFVOX = singleProcessDataStore2;
                    singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz = u8;
                    singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa = c0365Ye3;
                    singleProcessDataStore$readAndInit$1.f5819RSAaY = c0344Ve;
                    singleProcessDataStore$readAndInit$1.f5823LdHgwGPDjtfZsNJM = singleProcessDataStore$readAndInit$api$1;
                    singleProcessDataStore$readAndInit$1.f5824jtfZsNJMlC = it;
                    singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = 2;
                    if (interfaceC1999vIEcrQ.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                }
                c0344Ve2 = c0344Ve;
                c0365Ye2 = c0365Ye3;
                u8M19649EcrQTnpuWeUzy = u8;
                singleProcessDataStore3 = singleProcessDataStore2;
                singleProcessDataStore3.initTasks = null;
                singleProcessDataStore$readAndInit$1.f5825hKqkFVOX = singleProcessDataStore3;
                singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz = c0365Ye2;
                singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa = c0344Ve2;
                singleProcessDataStore$readAndInit$1.f5819RSAaY = u8M19649EcrQTnpuWeUzy;
                singleProcessDataStore$readAndInit$1.f5823LdHgwGPDjtfZsNJM = null;
                singleProcessDataStore$readAndInit$1.f5824jtfZsNJMlC = null;
                singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = 3;
                if (u8M19649EcrQTnpuWeUzy.mo18936EcrQTnpuWeUzy(null, singleProcessDataStore$readAndInit$1) != objM18390jtfZsNJMlC) {
                    c0365Ye4 = c0365Ye2;
                    u9 = u8M19649EcrQTnpuWeUzy;
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u9 = (U8) singleProcessDataStore$readAndInit$1.f5819RSAaY;
            c0344Ve2 = (C0344Ve) singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa;
            c0365Ye4 = (C0365Ye) singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz;
            singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f5825hKqkFVOX;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM5880AaYbLdHgwGPDjtfZ);
        }
        try {
            c0344Ve2.f18051hKqkFVOX = true;
            Ho ho = Ho.f16996zyhKqkFVOX;
            u9.mo18937zyhKqkFVOX(null);
            T8 t8 = singleProcessDataStore3.downstreamFlow;
            Object obj = c0365Ye4.f18220hKqkFVOX;
            t8.setValue(new Data(obj, obj != null ? obj.hashCode() : 0));
            return Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            u9.mo18937zyhKqkFVOX(null);
            throw th;
        }
        c0365Ye.f18220hKqkFVOX = objM5880AaYbLdHgwGPDjtfZ;
        C0344Ve c0344Ve3 = new C0344Ve();
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$2 = new SingleProcessDataStore$readAndInit$api$1(u8M19649EcrQTnpuWeUzy, c0344Ve3, c0365Ye2, singleProcessDataStore);
        List list = singleProcessDataStore.initTasks;
        if (list == null) {
            c0344Ve2 = c0344Ve3;
            singleProcessDataStore3 = singleProcessDataStore;
        } else {
            singleProcessDataStore2 = singleProcessDataStore;
            c0365Ye3 = c0365Ye2;
            singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$api$2;
            it = list.iterator();
            u8 = u8M19649EcrQTnpuWeUzy;
            c0344Ve = c0344Ve3;
            while (it.hasNext()) {
                interfaceC1999vIEcrQ = (InterfaceC1999vIEcrQ) it.next();
                singleProcessDataStore$readAndInit$1.f5825hKqkFVOX = singleProcessDataStore2;
                singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz = u8;
                singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa = c0365Ye3;
                singleProcessDataStore$readAndInit$1.f5819RSAaY = c0344Ve;
                singleProcessDataStore$readAndInit$1.f5823LdHgwGPDjtfZsNJM = singleProcessDataStore$readAndInit$api$1;
                singleProcessDataStore$readAndInit$1.f5824jtfZsNJMlC = it;
                singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = 2;
                if (interfaceC1999vIEcrQ.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            c0344Ve2 = c0344Ve;
            c0365Ye2 = c0365Ye3;
            u8M19649EcrQTnpuWeUzy = u8;
            singleProcessDataStore3 = singleProcessDataStore2;
        }
        singleProcessDataStore3.initTasks = null;
        singleProcessDataStore$readAndInit$1.f5825hKqkFVOX = singleProcessDataStore3;
        singleProcessDataStore$readAndInit$1.f5822EcrQTnpuWeUz = c0365Ye2;
        singleProcessDataStore$readAndInit$1.f5818VOXoBRSAa = c0344Ve2;
        singleProcessDataStore$readAndInit$1.f5819RSAaY = u8M19649EcrQTnpuWeUzy;
        singleProcessDataStore$readAndInit$1.f5823LdHgwGPDjtfZsNJM = null;
        singleProcessDataStore$readAndInit$1.f5824jtfZsNJMlC = null;
        singleProcessDataStore$readAndInit$1.f5821ZsNJMlCixm = 3;
        if (u8M19649EcrQTnpuWeUzy.mo18936EcrQTnpuWeUzy(null, singleProcessDataStore$readAndInit$1) != objM18390jtfZsNJMlC) {
            c0365Ye4 = c0365Ye2;
            u9 = u8M19649EcrQTnpuWeUzy;
            c0344Ve2.f18051hKqkFVOX = true;
            Ho ho2 = Ho.f16996zyhKqkFVOX;
            u9.mo18937zyhKqkFVOX(null);
            T8 t9 = singleProcessDataStore3.downstreamFlow;
            Object obj2 = c0365Ye4.f18220hKqkFVOX;
            t9.setValue(new Data(obj2, obj2 != null ? obj2.hashCode() : 0));
            return Ho.f16996zyhKqkFVOX;
        }
        return objM18390jtfZsNJMlC;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object m5879EcrQTnpuWeUz(Object obj, vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$writeData$1 singleProcessDataStore$writeData$1;
        ?? file;
        ?? fileOutputStream;
        SingleProcessDataStore<T> singleProcessDataStore;
        ?? r8;
        Throwable th;
        if (viecrqtn instanceof SingleProcessDataStore$writeData$1) {
            singleProcessDataStore$writeData$1 = (SingleProcessDataStore$writeData$1) viecrqtn;
            int i = singleProcessDataStore$writeData$1.f5866lCixm;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$writeData$1.f5866lCixm = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, viecrqtn);
        }
        Object obj2 = singleProcessDataStore$writeData$1.f5872jtfZsNJMlC;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$writeData$1.f5866lCixm;
        ?? r3 = 1;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                m5874EcrQTnpuWeU(m5883zyhKqkFVOX());
                file = new File(N.m18266DjtfZs(m5883zyhKqkFVOX().getAbsolutePath(), this.SCRATCH_SUFFIX));
                try {
                    fileOutputStream = new FileOutputStream((File) file);
                    try {
                        Serializer serializer = this.serializer;
                        UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream);
                        singleProcessDataStore$writeData$1.f5873hKqkFVOX = this;
                        singleProcessDataStore$writeData$1.f5870EcrQTnpuWeUz = file;
                        singleProcessDataStore$writeData$1.f5867VOXoBRSAa = fileOutputStream;
                        singleProcessDataStore$writeData$1.f5868RSAaY = null;
                        singleProcessDataStore$writeData$1.f5871LdHgwGPDjtfZsNJM = fileOutputStream;
                        singleProcessDataStore$writeData$1.f5866lCixm = 1;
                        if (serializer.mo5851ixm(obj, uncloseableOutputStream, singleProcessDataStore$writeData$1) == objM18390jtfZsNJMlC) {
                            return objM18390jtfZsNJMlC;
                        }
                        singleProcessDataStore = this;
                        r3 = file;
                        r8 = fileOutputStream;
                        th = null;
                        fileOutputStream = fileOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = file;
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FileOutputStream fileOutputStream2 = (FileOutputStream) singleProcessDataStore$writeData$1.f5871LdHgwGPDjtfZsNJM;
                th = (Throwable) singleProcessDataStore$writeData$1.f5868RSAaY;
                fileOutputStream = (Closeable) singleProcessDataStore$writeData$1.f5867VOXoBRSAa;
                r3 = (File) singleProcessDataStore$writeData$1.f5870EcrQTnpuWeUz;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$writeData$1.f5873hKqkFVOX;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                    fileOutputStream = fileOutputStream;
                    r3 = r3;
                    r8 = fileOutputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileOutputStream, th);
                        throw th4;
                    }
                }
            }
            r8.getFD().sync();
            Ho ho = Ho.f16996zyhKqkFVOX;
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(fileOutputStream, th);
            if (r3.renameTo(singleProcessDataStore.m5883zyhKqkFVOX())) {
                return Ho.f16996zyhKqkFVOX;
            }
            throw new IOException("Unable to rename " + r3 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
        } catch (IOException e2) {
            e = e2;
            file = r3;
            if (file.exists()) {
                file.delete();
            }
            throw e;
        }
    }

    @Override // androidx.p001datastore.core.DataStore
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Object mo5844zyhKqkFVOX(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        InterfaceC2326xm interfaceC2326xmM25308ixm = AbstractC2213DjtfZsNJMlCixm.m25308ixm(null, 1, null);
        this.actor.m5857oBRSAaY(new Message.Update(interfaceC1999vIEcrQ, interfaceC2326xmM25308ixm, (State) this.downstreamFlow.getValue(), viecrqtn.getContext()));
        return interfaceC2326xmM25308ixm.mo22120RSAaY(viecrqtn);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Object m5880AaYbLdHgwGPDjtfZ(vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$readDataOrHandleCorruption$1 singleProcessDataStore$readDataOrHandleCorruption$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        Object objMo5832zyhKqkFVOX;
        CorruptionException corruptionException;
        SingleProcessDataStore<T> singleProcessDataStore2;
        CorruptionException corruptionException2;
        if (viecrqtn instanceof SingleProcessDataStore$readDataOrHandleCorruption$1) {
            singleProcessDataStore$readDataOrHandleCorruption$1 = (SingleProcessDataStore$readDataOrHandleCorruption$1) viecrqtn;
            int i = singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, viecrqtn);
        }
        Object obj = singleProcessDataStore$readDataOrHandleCorruption$1.f5852VOXoBRSAa;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            try {
                singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = this;
                singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 1;
                Object objM5876sNJMlCixm = m5876sNJMlCixm(singleProcessDataStore$readDataOrHandleCorruption$1);
                if (objM5876sNJMlCixm == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                return objM5876sNJMlCixm;
            } catch (CorruptionException e) {
                e = e;
                singleProcessDataStore = this;
                CorruptionHandler corruptionHandler = singleProcessDataStore.corruptionHandler;
                singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = singleProcessDataStore;
                singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz = e;
                singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 2;
                objMo5832zyhKqkFVOX = corruptionHandler.mo5832zyhKqkFVOX(e, singleProcessDataStore$readDataOrHandleCorruption$1);
                if (objMo5832zyhKqkFVOX != objM18390jtfZsNJMlC) {
                    SingleProcessDataStore<T> singleProcessDataStore3 = singleProcessDataStore;
                    corruptionException = e;
                    obj = objMo5832zyhKqkFVOX;
                    singleProcessDataStore2 = singleProcessDataStore3;
                    singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = corruptionException;
                    singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz = obj;
                    singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 3;
                    if (singleProcessDataStore2.m5879EcrQTnpuWeUz(obj, singleProcessDataStore$readDataOrHandleCorruption$1) == objM18390jtfZsNJMlC) {
                        return obj;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    corruptionException = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz;
                    singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX;
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    try {
                        singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = corruptionException;
                        singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz = obj;
                        singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 3;
                        if (singleProcessDataStore2.m5879EcrQTnpuWeUz(obj, singleProcessDataStore$readDataOrHandleCorruption$1) == objM18390jtfZsNJMlC) {
                            return objM18390jtfZsNJMlC;
                        }
                        return obj;
                    } catch (IOException e2) {
                        e = e2;
                        corruptionException2 = corruptionException;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz;
                    corruptionException2 = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX;
                    try {
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                        return obj2;
                    } catch (IOException e3) {
                        e = e3;
                    }
                }
                AbstractC2015x88314b18.m24459zyhKqkFVOX(corruptionException2, e);
                throw corruptionException2;
            }
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                return obj;
            } catch (CorruptionException e4) {
                e = e4;
            }
        }
        CorruptionHandler corruptionHandler2 = singleProcessDataStore.corruptionHandler;
        singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = singleProcessDataStore;
        singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz = e;
        singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 2;
        objMo5832zyhKqkFVOX = corruptionHandler2.mo5832zyhKqkFVOX(e, singleProcessDataStore$readDataOrHandleCorruption$1);
        if (objMo5832zyhKqkFVOX != objM18390jtfZsNJMlC) {
            SingleProcessDataStore<T> singleProcessDataStore4 = singleProcessDataStore;
            corruptionException = e;
            obj = objMo5832zyhKqkFVOX;
            singleProcessDataStore2 = singleProcessDataStore4;
            singleProcessDataStore$readDataOrHandleCorruption$1.f5856hKqkFVOX = corruptionException;
            singleProcessDataStore$readDataOrHandleCorruption$1.f5854EcrQTnpuWeUz = obj;
            singleProcessDataStore$readDataOrHandleCorruption$1.f5855LdHgwGPDjtfZsNJM = 3;
            if (singleProcessDataStore2.m5879EcrQTnpuWeUz(obj, singleProcessDataStore$readDataOrHandleCorruption$1) == objM18390jtfZsNJMlC) {
                return obj;
            }
        }
        return objM18390jtfZsNJMlC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Object m5881xm(vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$readAndInitOrPropagateFailure$1 singleProcessDataStore$readAndInitOrPropagateFailure$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        if (viecrqtn instanceof SingleProcessDataStore$readAndInitOrPropagateFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateFailure$1) viecrqtn;
            int i = singleProcessDataStore$readAndInitOrPropagateFailure$1.f5843RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f5843RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, viecrqtn);
        }
        Object obj = singleProcessDataStore$readAndInitOrPropagateFailure$1.f5844EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$readAndInitOrPropagateFailure$1.f5843RSAaY;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            try {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f5845hKqkFVOX = this;
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f5843RSAaY = 1;
                if (m5878ixm(singleProcessDataStore$readAndInitOrPropagateFailure$1) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } catch (Throwable th) {
                th = th;
                singleProcessDataStore = this;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInitOrPropagateFailure$1.f5845hKqkFVOX;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } catch (Throwable th2) {
                th = th2;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Object m5882OXoBRSAaYbL(Message.Read read, vIEcrQTn viecrqtn) throws Throwable {
        State state = (State) this.downstreamFlow.getValue();
        if (!(state instanceof Data)) {
            if (state instanceof ReadException) {
                if (state == read.getLastState()) {
                    Object objM5881xm = m5881xm(viecrqtn);
                    return objM5881xm == P.m18390jtfZsNJMlC() ? objM5881xm : Ho.f16996zyhKqkFVOX;
                }
            } else {
                if (N.m18265EcrQTnpuWeUzy(state, UnInitialized.f5874zyhKqkFVOX)) {
                    Object objM5881xm2 = m5881xm(viecrqtn);
                    return objM5881xm2 == P.m18390jtfZsNJMlC() ? objM5881xm2 : Ho.f16996zyhKqkFVOX;
                }
                if (state instanceof Final) {
                    throw new IllegalStateException("Can't read in final state.");
                }
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final File m5883zyhKqkFVOX() {
        return (File) this.file.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object m5884hKqkFVOX(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, vIEcrQTn viecrqtn) throws Throwable {
        SingleProcessDataStore$transformAndWrite$1 singleProcessDataStore$transformAndWrite$1;
        Data data;
        Object obj;
        SingleProcessDataStore<T> singleProcessDataStore;
        Object obj2;
        SingleProcessDataStore<T> singleProcessDataStore2;
        int iHashCode;
        if (viecrqtn instanceof SingleProcessDataStore$transformAndWrite$1) {
            singleProcessDataStore$transformAndWrite$1 = (SingleProcessDataStore$transformAndWrite$1) viecrqtn;
            int i = singleProcessDataStore$transformAndWrite$1.f5861jtfZsNJMlC;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                singleProcessDataStore$transformAndWrite$1.f5861jtfZsNJMlC = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, viecrqtn);
            }
        } else {
            singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, viecrqtn);
        }
        Object obj3 = singleProcessDataStore$transformAndWrite$1.f5858RSAaY;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = singleProcessDataStore$transformAndWrite$1.f5861jtfZsNJMlC;
        if (i2 != 0) {
            if (i2 == 1) {
                obj = singleProcessDataStore$transformAndWrite$1.f5857VOXoBRSAa;
                data = (Data) singleProcessDataStore$transformAndWrite$1.f5859EcrQTnpuWeUz;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.f5862hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj3);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = singleProcessDataStore$transformAndWrite$1.f5859EcrQTnpuWeUz;
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.f5862hKqkFVOX;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj3);
            }
            T8 t8 = singleProcessDataStore2.downstreamFlow;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            t8.setValue(new Data(obj2, iHashCode));
            return obj2;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj3);
        Data data2 = (Data) this.downstreamFlow.getValue();
        data2.m5834zyhKqkFVOX();
        Object value = data2.getValue();
        SingleProcessDataStore$transformAndWrite$newData$1 singleProcessDataStore$transformAndWrite$newData$1 = new SingleProcessDataStore$transformAndWrite$newData$1(interfaceC1999vIEcrQ, value, null);
        singleProcessDataStore$transformAndWrite$1.f5862hKqkFVOX = this;
        singleProcessDataStore$transformAndWrite$1.f5859EcrQTnpuWeUz = data2;
        singleProcessDataStore$transformAndWrite$1.f5857VOXoBRSAa = value;
        singleProcessDataStore$transformAndWrite$1.f5861jtfZsNJMlC = 1;
        Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(interfaceC2263LdHgwGPDjt, singleProcessDataStore$transformAndWrite$newData$1, singleProcessDataStore$transformAndWrite$1);
        if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
            data = data2;
            obj3 = objM23873qkFVOXoBRSAaY;
            obj = value;
            singleProcessDataStore = this;
        }
        return objM18390jtfZsNJMlC;
        data.m5834zyhKqkFVOX();
        if (N.m18265EcrQTnpuWeUzy(obj, obj3)) {
            return obj;
        }
        singleProcessDataStore$transformAndWrite$1.f5862hKqkFVOX = singleProcessDataStore;
        singleProcessDataStore$transformAndWrite$1.f5859EcrQTnpuWeUz = obj3;
        singleProcessDataStore$transformAndWrite$1.f5857VOXoBRSAa = null;
        singleProcessDataStore$transformAndWrite$1.f5861jtfZsNJMlC = 2;
        if (singleProcessDataStore.m5879EcrQTnpuWeUz(obj3, singleProcessDataStore$transformAndWrite$1) != objM18390jtfZsNJMlC) {
            obj2 = obj3;
            singleProcessDataStore2 = singleProcessDataStore;
            T8 t9 = singleProcessDataStore2.downstreamFlow;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            t9.setValue(new Data(obj2, iHashCode));
            return obj2;
        }
        return objM18390jtfZsNJMlC;
    }
}
