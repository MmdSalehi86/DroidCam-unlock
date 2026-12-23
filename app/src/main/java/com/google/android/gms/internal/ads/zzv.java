package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv {

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static final /* synthetic */ int f44831sNJMlCixm = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f44832EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzap f44833DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzi f44834lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f44835RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f44836fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int f44837xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final String f44838EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final int f44839OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f44840lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int f44841EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final float f44842VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f44843RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int f44844XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f44845zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final long f44846lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int f44847eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int f44848ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int f44849sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final List f44850DjtfZsNJMl;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final int f44851OXoBRSAa;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final String f44852RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Object f44853qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f44854Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzq f44855ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f44856ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f44857EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int f44858YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f44859puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f44860zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String f44861YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final float f44862LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String f44863zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int f44864AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f44865jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean f44866xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f44867qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int f44868OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int f44869zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f44870oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f44871VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final byte[] f44872jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f44873hKqkFVOX;

    static {
        new zzv(new zzt());
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(36, 36);
        Integer.toString(37, 36);
    }

    public /* synthetic */ zzv(zzt zztVar, byte[] bArr) {
        this(zztVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m41074oBRSAaY(zzv zzvVar) {
        String str;
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(zzvVar.f44860zyhKqkFVOX);
        sb.append(", mimeType=");
        sb.append(zzvVar.f44838EcrQTnpuWeU);
        String str2 = zzvVar.f44852RSAaYbLdHgwGP;
        if (str2 != null) {
            sb.append(", container=");
            sb.append(str2);
        }
        String str3 = zzvVar.f44863zyhKq;
        if (str3 != null) {
            sb.append(", primaryGroupId=");
            sb.append(str3);
        }
        int i3 = zzvVar.f44836fZsNJMl;
        if (i3 != -1) {
            sb.append(", bitrate=");
            sb.append(i3);
        }
        String str4 = zzvVar.f44861YbLdHgwGPDjtfZsN;
        if (str4 != null) {
            sb.append(", codecs=");
            sb.append(str4);
        }
        zzq zzqVar = zzvVar.f44855ixm;
        if (zzqVar != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i4 = 0; i4 < zzqVar.f44345RSAaY; i4++) {
                UUID uuid = zzqVar.m40612zyhKqkFVOX(i4).f44284EcrQTnpuWeUz;
                if (uuid.equals(zzg.f40303EcrQTnpuWeUzy)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(zzg.f40305ixm)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(zzg.f40307oBRSAaY)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(zzg.f40304RSAaYb)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(zzg.f40306zyhKqkFVOX)) {
                    linkedHashSet.add("universal");
                } else {
                    String string = uuid.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 10);
                    sb2.append("unknown (");
                    sb2.append(string);
                    sb2.append(")");
                    linkedHashSet.add(sb2.toString());
                }
            }
            sb.append(", drm=[");
            zzgtd.m37367EcrQTnpuWeUzy(sb, linkedHashSet, ",");
            sb.append(']');
        }
        int i5 = zzvVar.f44849sNJMlCixm;
        if (i5 != -1 && (i2 = zzvVar.f44864AaYbLdHgwGPDjtfZ) != -1) {
            sb.append(", res=");
            sb.append(i5);
            sb.append("x");
            sb.append(i2);
        }
        int i6 = zzvVar.f44873hKqkFVOX;
        if (i6 != -1 && (i = zzvVar.f44857EcrQTnpuWeUz) != -1) {
            sb.append(", decRes=");
            sb.append(i6);
            sb.append("x");
            sb.append(i);
        }
        float f = zzvVar.f44862LdHgwGPDjtfZsNJM;
        int i7 = zzgzw.f41985zyhKqkFVOX;
        double d = f;
        if (Math.copySign((-1.0d) + d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f)};
            String str5 = zzfl.f39469zyhKqkFVOX;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        zzi zziVar = zzvVar.f44834lCixm;
        if (zziVar != null && (zziVar.m39154oBRSAaY() || zziVar.m39152jtfZsNJMlC())) {
            sb.append(", color=");
            sb.append(zziVar.m39153qkFVOXoBRSAaY());
        }
        float f2 = zzvVar.f44842VOXoBRSAa;
        if (f2 != -1.0f) {
            sb.append(", fps=");
            sb.append(f2);
        }
        int i8 = zzvVar.f44848ZsNJMlCixm;
        if (i8 != -1) {
            sb.append(", maxSubLayers=");
            sb.append(i8);
        }
        int i9 = zzvVar.f44841EcrQTnpuWeU;
        if (i9 != -1) {
            sb.append(", channels=");
            sb.append(i9);
        }
        int i10 = zzvVar.f44854Cixm;
        if (i10 != -1) {
            sb.append(", sample_rate=");
            sb.append(i10);
        }
        String str6 = zzvVar.f44835RSAaYb;
        if (str6 != null) {
            sb.append(", language=");
            sb.append(str6);
        }
        List list = zzvVar.f44856ixm;
        if (!list.isEmpty()) {
            sb.append(", labels=[");
            zzgtd.m37367EcrQTnpuWeUzy(sb, zzgxm.m37615ixm(list, new zzgta() { // from class: com.google.android.gms.internal.ads.zzu
                @Override // com.google.android.gms.internal.ads.zzgta
                public final /* synthetic */ Object apply(Object obj) {
                    zzx zzxVar = (zzx) obj;
                    int i11 = zzv.f44831sNJMlCixm;
                    String str7 = zzxVar.f45040zyhKqkFVOX;
                    String str8 = zzxVar.f45039EcrQTnpuWeUzy;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 2 + String.valueOf(str8).length());
                    sb3.append(str7);
                    sb3.append(": ");
                    sb3.append(str8);
                    return sb3.toString();
                }
            }), ",");
            sb.append("]");
        }
        int i11 = zzvVar.f44870oBRSAaY;
        if (i11 != 0) {
            sb.append(", selectionFlags=[");
            String str7 = zzfl.f39469zyhKqkFVOX;
            ArrayList arrayList = new ArrayList();
            if ((i11 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i11 & 2) != 0) {
                arrayList.add("forced");
            }
            zzgtd.m37367EcrQTnpuWeUzy(sb, arrayList, ",");
            sb.append("]");
        }
        int i12 = zzvVar.f44865jtfZsNJMlC;
        if (i12 != 0) {
            sb.append(", roleFlags=[");
            int i13 = i12 & 32768;
            String str8 = zzfl.f39469zyhKqkFVOX;
            ArrayList arrayList2 = new ArrayList();
            if ((i12 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i12 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i12 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i12 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i12 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i12 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i12 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i12 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i12 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i12 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i12 & Segment.SHARE_MINIMUM) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i12 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i12 & Buffer.SEGMENTING_THRESHOLD) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i12 & Segment.SIZE) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i12 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                arrayList2.add("trick-play");
            }
            if (i13 != 0) {
                arrayList2.add("auxiliary");
            }
            zzgtd.m37367EcrQTnpuWeUzy(sb, arrayList2, ",");
            sb.append("]");
        }
        if ((i12 & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i14 = zzvVar.f44867qkFVOXoBRSAaY;
            String str9 = zzfl.f39469zyhKqkFVOX;
            if (i14 == 0) {
                str = "undefined";
            } else if (i14 == 1) {
                str = "original";
            } else if (i14 == 2) {
                str = "depth-linear";
            } else if (i14 == 3) {
                str = "depth-inverse";
            } else {
                if (i14 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && zzv.class == obj.getClass()) {
            zzv zzvVar = (zzv) obj;
            int i2 = this.f44871VOXoBRSAaYb;
            if ((i2 == 0 || (i = zzvVar.f44871VOXoBRSAaYb) == 0 || i2 == i) && this.f44870oBRSAaY == zzvVar.f44870oBRSAaY && this.f44865jtfZsNJMlC == zzvVar.f44865jtfZsNJMlC && this.f44867qkFVOXoBRSAaY == zzvVar.f44867qkFVOXoBRSAaY && this.f44859puWeUzyhK == zzvVar.f44859puWeUzyhK && this.f44840lCixm == zzvVar.f44840lCixm && this.f44869zyhKqkFVOX == zzvVar.f44869zyhKqkFVOX && this.f44846lCixm == zzvVar.f44846lCixm && this.f44849sNJMlCixm == zzvVar.f44849sNJMlCixm && this.f44864AaYbLdHgwGPDjtfZ == zzvVar.f44864AaYbLdHgwGPDjtfZ && this.f44873hKqkFVOX == zzvVar.f44873hKqkFVOX && this.f44857EcrQTnpuWeUz == zzvVar.f44857EcrQTnpuWeUz && this.f44843RSAaY == zzvVar.f44843RSAaY && this.f44845zyhKqkFVO == zzvVar.f44845zyhKqkFVO && this.f44848ZsNJMlCixm == zzvVar.f44848ZsNJMlCixm && this.f44841EcrQTnpuWeU == zzvVar.f44841EcrQTnpuWeU && this.f44854Cixm == zzvVar.f44854Cixm && this.f44844XoBRSAaYbLdHgw == zzvVar.f44844XoBRSAaYbLdHgw && this.f44847eUzyhK == zzvVar.f44847eUzyhK && this.f44851OXoBRSAa == zzvVar.f44851OXoBRSAa && this.f44858YbLdHgw == zzvVar.f44858YbLdHgw && this.f44837xb13f1487 == zzvVar.f44837xb13f1487 && Float.compare(this.f44842VOXoBRSAa, zzvVar.f44842VOXoBRSAa) == 0 && Float.compare(this.f44862LdHgwGPDjtfZsNJM, zzvVar.f44862LdHgwGPDjtfZsNJM) == 0 && Objects.equals(this.f44860zyhKqkFVOX, zzvVar.f44860zyhKqkFVOX) && Objects.equals(this.f44832EcrQTnpuWeUzy, zzvVar.f44832EcrQTnpuWeUzy) && this.f44856ixm.equals(zzvVar.f44856ixm) && Objects.equals(this.f44861YbLdHgwGPDjtfZsN, zzvVar.f44861YbLdHgwGPDjtfZsN) && Objects.equals(this.f44863zyhKq, zzvVar.f44863zyhKq) && Objects.equals(this.f44852RSAaYbLdHgwGP, zzvVar.f44852RSAaYbLdHgwGP) && Objects.equals(this.f44838EcrQTnpuWeU, zzvVar.f44838EcrQTnpuWeU) && Objects.equals(this.f44835RSAaYb, zzvVar.f44835RSAaYb) && Arrays.equals(this.f44872jtfZsNJMlC, zzvVar.f44872jtfZsNJMlC) && Objects.equals(this.f44833DjtfZs, zzvVar.f44833DjtfZs) && Objects.equals(this.f44834lCixm, zzvVar.f44834lCixm) && Objects.equals(this.f44855ixm, zzvVar.f44855ixm) && m41076RSAaYb(zzvVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f44871VOXoBRSAaYb;
        if (i != 0) {
            return i;
        }
        String str = this.f44860zyhKqkFVOX;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f44832EcrQTnpuWeUzy;
        int iHashCode2 = ((((iHashCode + 527) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f44856ixm.hashCode();
        String str3 = this.f44835RSAaYb;
        int iHashCode3 = ((((((((((((iHashCode2 * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f44870oBRSAaY) * 31) + this.f44865jtfZsNJMlC) * 31) + this.f44867qkFVOXoBRSAaY) * 31) + this.f44859puWeUzyhK) * 31) + this.f44840lCixm) * 31;
        String str4 = this.f44861YbLdHgwGPDjtfZsN;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zzap zzapVar = this.f44833DjtfZs;
        int iHashCode5 = iHashCode4 + (zzapVar == null ? 0 : zzapVar.hashCode());
        String str5 = this.f44863zyhKq;
        int iHashCode6 = ((iHashCode5 * 961) + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f44852RSAaYbLdHgwGP;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f44838EcrQTnpuWeU;
        int iHashCode8 = ((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f44869zyhKqkFVOX) * 31) + ((int) this.f44846lCixm)) * 31) + this.f44849sNJMlCixm) * 31) + this.f44864AaYbLdHgwGPDjtfZ) * 31) + this.f44873hKqkFVOX) * 31) + this.f44857EcrQTnpuWeUz) * 31) + Float.floatToIntBits(this.f44842VOXoBRSAa)) * 31) + this.f44843RSAaY) * 31) + Float.floatToIntBits(this.f44862LdHgwGPDjtfZsNJM)) * 31) + this.f44845zyhKqkFVO) * 31) + this.f44848ZsNJMlCixm) * 31) + this.f44841EcrQTnpuWeU) * 31) + this.f44854Cixm) * 31) + this.f44844XoBRSAaYbLdHgw) * 31) + this.f44847eUzyhK) * 31) + this.f44851OXoBRSAa) * 31) + this.f44858YbLdHgw) * 31) - 1) * 31) - 1) * 31) + this.f44837xb13f1487;
        this.f44871VOXoBRSAaYb = iHashCode8;
        return iHashCode8;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f44834lCixm);
        String str = this.f44860zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f44832EcrQTnpuWeUzy;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f44852RSAaYbLdHgwGP;
        int length3 = String.valueOf(str3).length();
        String str4 = this.f44838EcrQTnpuWeU;
        int length4 = String.valueOf(str4).length();
        String str5 = this.f44861YbLdHgwGPDjtfZsN;
        int length5 = String.valueOf(str5).length();
        int i = this.f44836fZsNJMl;
        int length6 = String.valueOf(i).length();
        String str6 = this.f44835RSAaYb;
        int length7 = String.valueOf(str6).length();
        int i2 = this.f44849sNJMlCixm;
        int length8 = String.valueOf(i2).length();
        int i3 = this.f44864AaYbLdHgwGPDjtfZ;
        int length9 = String.valueOf(i3).length();
        float f = this.f44842VOXoBRSAa;
        int length10 = String.valueOf(f).length();
        int length11 = strValueOf.length();
        int i4 = this.f44841EcrQTnpuWeU;
        int length12 = String.valueOf(i4).length();
        int i5 = this.f44854Cixm;
        StringBuilder sb = new StringBuilder(length + 9 + length2 + 2 + length3 + 2 + length4 + 2 + length5 + 2 + length6 + 2 + length7 + 3 + length8 + 2 + length9 + 2 + length10 + 2 + length11 + 4 + length12 + 2 + String.valueOf(i5).length() + 2);
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(f);
        sb.append(", ");
        sb.append(strValueOf);
        sb.append("], [");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append("])");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzv m41075EcrQTnpuWeUzy(int i) {
        zzt zztVar = new zzt(this, null);
        zztVar.m40879zyhKq(i);
        return new zzv(zztVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m41076RSAaYb(zzv zzvVar) {
        List list = this.f44850DjtfZsNJMl;
        int size = list.size();
        List list2 = zzvVar.f44850DjtfZsNJMl;
        if (size != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m41077ixm() {
        int i;
        int i2 = this.f44849sNJMlCixm;
        if (i2 == -1 || (i = this.f44864AaYbLdHgwGPDjtfZ) == -1) {
            return -1;
        }
        return i2 * i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzt m41078zyhKqkFVOX() {
        return new zzt(this, null);
    }

    public zzv(zzt zztVar) {
        boolean z;
        String str;
        this.f44860zyhKqkFVOX = zztVar.m40835EcrQTnpuWeU();
        String strM35680EcrQTnpuWeU = zzfl.m35680EcrQTnpuWeU(zztVar.m40854DjtfZsNJMl());
        this.f44835RSAaYb = strM35680EcrQTnpuWeU;
        if (zztVar.m40885OXoBRSAaYbL().isEmpty() && zztVar.m40889zyhKqkFVOX() != null) {
            this.f44856ixm = zzgwm.m37563zyhKqkFVOX(new zzx(strM35680EcrQTnpuWeU, zztVar.m40889zyhKqkFVOX()));
            this.f44832EcrQTnpuWeUzy = zztVar.m40889zyhKqkFVOX();
        } else if (zztVar.m40885OXoBRSAaYbL().isEmpty() || zztVar.m40889zyhKqkFVOX() != null) {
            if (!zztVar.m40885OXoBRSAaYbL().isEmpty() || zztVar.m40889zyhKqkFVOX() != null) {
                int i = 0;
                while (true) {
                    if (i >= zztVar.m40885OXoBRSAaYbL().size()) {
                        z = false;
                        break;
                    } else {
                        if (((zzx) zztVar.m40885OXoBRSAaYbL().get(i)).f45039EcrQTnpuWeUzy.equals(zztVar.m40889zyhKqkFVOX())) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            zzgtj.m37382lCixm(z);
            this.f44856ixm = zztVar.m40885OXoBRSAaYbL();
            this.f44832EcrQTnpuWeUzy = zztVar.m40889zyhKqkFVOX();
        } else {
            this.f44856ixm = zztVar.m40885OXoBRSAaYbL();
            List listM40885OXoBRSAaYbL = zztVar.m40885OXoBRSAaYbL();
            Iterator it = listM40885OXoBRSAaYbL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((zzx) listM40885OXoBRSAaYbL.get(0)).f45039EcrQTnpuWeUzy;
                    break;
                }
                zzx zzxVar = (zzx) it.next();
                if (TextUtils.equals(zzxVar.f45040zyhKqkFVOX, strM35680EcrQTnpuWeU)) {
                    str = zzxVar.f45039EcrQTnpuWeUzy;
                    break;
                }
            }
            this.f44832EcrQTnpuWeUzy = str;
        }
        this.f44870oBRSAaY = zztVar.m40865ixm();
        zzgtj.m37380fZsNJMl(zztVar.m40883xm() == 0 || (zztVar.m40849lCixm() & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f44865jtfZsNJMlC = zztVar.m40849lCixm();
        this.f44867qkFVOXoBRSAaY = zztVar.m40883xm();
        int iM40853sNJMlCixm = zztVar.m40853sNJMlCixm();
        this.f44859puWeUzyhK = iM40853sNJMlCixm;
        int iM40880AaYbLdHgwGPDjtfZ = zztVar.m40880AaYbLdHgwGPDjtfZ();
        this.f44840lCixm = iM40880AaYbLdHgwGPDjtfZ;
        this.f44836fZsNJMl = iM40880AaYbLdHgwGPDjtfZ != -1 ? iM40880AaYbLdHgwGPDjtfZ : iM40853sNJMlCixm;
        this.f44861YbLdHgwGPDjtfZsN = zztVar.m40899hKqkFVOX();
        this.f44833DjtfZs = zztVar.m40867EcrQTnpuWeUz();
        this.f44853qkFVOXoB = null;
        this.f44863zyhKq = zztVar.m40893jtfZsNJMlC();
        this.f44852RSAaYbLdHgwGP = zztVar.m40847zyhKqkFVO();
        this.f44838EcrQTnpuWeU = zztVar.m40828lCixm();
        this.f44869zyhKqkFVOX = zztVar.m40852ZsNJMlCixm();
        this.f44868OXoBRSAaYbL = zztVar.m40842EcrQTnpuWeU();
        this.f44850DjtfZsNJMl = zztVar.m40863Cixm() == null ? Collections.EMPTY_LIST : zztVar.m40863Cixm();
        zzq zzqVarM40846XoBRSAaYbLdHgw = zztVar.m40846XoBRSAaYbLdHgw();
        this.f44855ixm = zzqVarM40846XoBRSAaYbLdHgw;
        this.f44846lCixm = zztVar.m40850eUzyhK();
        this.f44866xm = zztVar.m40856OXoBRSAa();
        this.f44849sNJMlCixm = zztVar.m40870YbLdHgw();
        this.f44864AaYbLdHgwGPDjtfZ = zztVar.m40838OXoBRS();
        this.f44873hKqkFVOX = zztVar.m40834xb13f1487();
        this.f44857EcrQTnpuWeUz = zztVar.m40891VOXoBRSAaYb();
        this.f44842VOXoBRSAa = zztVar.m40862sNJMlCixm();
        this.f44843RSAaY = zztVar.m40841zyhKq() == -1 ? 0 : zztVar.m40841zyhKq();
        this.f44862LdHgwGPDjtfZsNJM = zztVar.m40857YbLdHgwGPDjtfZsN() == -1.0f ? 1.0f : zztVar.m40857YbLdHgwGPDjtfZsN();
        this.f44872jtfZsNJMlC = zztVar.m40892Cixm();
        this.f44845zyhKqkFVO = zztVar.m40855x6428a58a();
        this.f44834lCixm = zztVar.m40878ixm();
        this.f44848ZsNJMlCixm = zztVar.m40894Cixm();
        this.f44841EcrQTnpuWeU = zztVar.m40844LdHgwGPDjtfZ();
        this.f44854Cixm = zztVar.m40895tfZsNJMlCixm();
        this.f44844XoBRSAaYbLdHgw = zztVar.m40868YbLdHgwG();
        this.f44847eUzyhK = zztVar.m40821vIEcrQTnpuWeU() == -1 ? 0 : zztVar.m40821vIEcrQTnpuWeU();
        this.f44851OXoBRSAa = zztVar.m40831() != -1 ? zztVar.m40831() : 0;
        this.f44858YbLdHgw = zztVar.m40859Cixm();
        this.f44839OXoBRS = zztVar.m40845RSAaY();
        if (zztVar.m40876LdHgwGPDjtfZsNJM() != 0 || zzqVarM40846XoBRSAaYbLdHgw == null) {
            this.f44837xb13f1487 = zztVar.m40876LdHgwGPDjtfZsNJM();
        } else {
            this.f44837xb13f1487 = 1;
        }
    }
}
