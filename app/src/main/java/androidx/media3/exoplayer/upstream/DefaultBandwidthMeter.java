package androidx.media3.exoplayer.upstream;

import android.content.Context;
import android.os.Handler;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.fragment.app.zb.TmKfQlOa;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.applovin.shadow.okio.Utf8;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static DefaultBandwidthMeter f11153xm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final BandwidthMeter.EventListener.EventDispatcher f11156EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f11157DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f11158RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f11159fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f11160lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f11161RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f11162qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Clock f11163ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f11164puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AbstractC1985TnpuWeUzyhK f11165zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f11166YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f11167zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11168jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f11169qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SlidingPercentile f11170oBRSAaY;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11149EcrQTnpuWeU = TnpuWeUzyhK.m22171jtfZsNJMlC(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11155zyhKqkFVOX = TnpuWeUzyhK.m22171jtfZsNJMlC(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11154OXoBRSAaYbL = TnpuWeUzyhK.m22171jtfZsNJMlC(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11151DjtfZsNJMl = TnpuWeUzyhK.m22171jtfZsNJMlC(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11152ixm = TnpuWeUzyhK.m22171jtfZsNJMlC(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11150lCixm = TnpuWeUzyhK.m22171jtfZsNJMlC(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Map f11171EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Clock f11172RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f11173ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f11174zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f11175oBRSAaY;

        public Builder(Context context) {
            this.f11174zyhKqkFVOX = context == null ? null : context.getApplicationContext();
            this.f11171EcrQTnpuWeUzy = m11577EcrQTnpuWeUzy(Util.m8340zyhKq(context));
            this.f11173ixm = 2000;
            this.f11172RSAaYb = Clock.f8126zyhKqkFVOX;
            this.f11175oBRSAaY = true;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Map m11577EcrQTnpuWeUzy(String str) {
            int[] iArrM11570fZsNJMl = DefaultBandwidthMeter.m11570fZsNJMl(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            TnpuWeUzyhK tnpuWeUzyhK = DefaultBandwidthMeter.f11149EcrQTnpuWeU;
            map.put(2, (Long) tnpuWeUzyhK.get(iArrM11570fZsNJMl[0]));
            map.put(3, (Long) DefaultBandwidthMeter.f11155zyhKqkFVOX.get(iArrM11570fZsNJMl[1]));
            map.put(4, (Long) DefaultBandwidthMeter.f11154OXoBRSAaYbL.get(iArrM11570fZsNJMl[2]));
            map.put(5, (Long) DefaultBandwidthMeter.f11151DjtfZsNJMl.get(iArrM11570fZsNJMl[3]));
            map.put(10, (Long) DefaultBandwidthMeter.f11152ixm.get(iArrM11570fZsNJMl[4]));
            map.put(9, (Long) DefaultBandwidthMeter.f11150lCixm.get(iArrM11570fZsNJMl[5]));
            map.put(7, (Long) tnpuWeUzyhK.get(iArrM11570fZsNJMl[0]));
            return map;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public DefaultBandwidthMeter m11578zyhKqkFVOX() {
            return new DefaultBandwidthMeter(this.f11174zyhKqkFVOX, this.f11171EcrQTnpuWeUzy, this.f11173ixm, this.f11172RSAaYb, this.f11175oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static synchronized DefaultBandwidthMeter m11569DjtfZs(Context context) {
        try {
            if (f11153xm == null) {
                f11153xm = new Builder(context).m11578zyhKqkFVOX();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11153xm;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int[] m11570fZsNJMl(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 2083:
                if (str.equals("AD")) {
                    b = 0;
                }
                break;
            case 2084:
                if (str.equals("AE")) {
                    b = 1;
                }
                break;
            case 2085:
                if (str.equals("AF")) {
                    b = 2;
                }
                break;
            case 2086:
                if (str.equals("AG")) {
                    b = 3;
                }
                break;
            case 2088:
                if (str.equals("AI")) {
                    b = 4;
                }
                break;
            case 2091:
                if (str.equals("AL")) {
                    b = 5;
                }
                break;
            case 2092:
                if (str.equals("AM")) {
                    b = 6;
                }
                break;
            case 2094:
                if (str.equals("AO")) {
                    b = 7;
                }
                break;
            case 2096:
                if (str.equals("AQ")) {
                    b = 8;
                }
                break;
            case 2097:
                if (str.equals("AR")) {
                    b = 9;
                }
                break;
            case 2098:
                if (str.equals("AS")) {
                    b = 10;
                }
                break;
            case 2099:
                if (str.equals("AT")) {
                    b = 11;
                }
                break;
            case 2100:
                if (str.equals("AU")) {
                    b = 12;
                }
                break;
            case 2102:
                if (str.equals("AW")) {
                    b = 13;
                }
                break;
            case 2103:
                if (str.equals("AX")) {
                    b = 14;
                }
                break;
            case 2105:
                if (str.equals("AZ")) {
                    b = 15;
                }
                break;
            case 2111:
                if (str.equals("BA")) {
                    b = 16;
                }
                break;
            case 2112:
                if (str.equals("BB")) {
                    b = 17;
                }
                break;
            case 2114:
                if (str.equals("BD")) {
                    b = 18;
                }
                break;
            case 2115:
                if (str.equals("BE")) {
                    b = 19;
                }
                break;
            case 2116:
                if (str.equals("BF")) {
                    b = 20;
                }
                break;
            case 2117:
                if (str.equals("BG")) {
                    b = 21;
                }
                break;
            case 2118:
                if (str.equals("BH")) {
                    b = 22;
                }
                break;
            case 2119:
                if (str.equals(SnuEYR.isEzEzP)) {
                    b = 23;
                }
                break;
            case 2120:
                if (str.equals("BJ")) {
                    b = 24;
                }
                break;
            case 2122:
                if (str.equals("BL")) {
                    b = 25;
                }
                break;
            case 2123:
                if (str.equals("BM")) {
                    b = 26;
                }
                break;
            case 2124:
                if (str.equals("BN")) {
                    b = 27;
                }
                break;
            case 2125:
                if (str.equals("BO")) {
                    b = 28;
                }
                break;
            case 2127:
                if (str.equals("BQ")) {
                    b = 29;
                }
                break;
            case 2128:
                if (str.equals("BR")) {
                    b = 30;
                }
                break;
            case 2129:
                if (str.equals("BS")) {
                    b = 31;
                }
                break;
            case 2130:
                if (str.equals("BT")) {
                    b = 32;
                }
                break;
            case 2133:
                if (str.equals("BW")) {
                    b = 33;
                }
                break;
            case 2135:
                if (str.equals("BY")) {
                    b = 34;
                }
                break;
            case 2136:
                if (str.equals("BZ")) {
                    b = 35;
                }
                break;
            case 2142:
                if (str.equals("CA")) {
                    b = 36;
                }
                break;
            case 2145:
                if (str.equals("CD")) {
                    b = 37;
                }
                break;
            case 2147:
                if (str.equals("CF")) {
                    b = 38;
                }
                break;
            case 2148:
                if (str.equals("CG")) {
                    b = 39;
                }
                break;
            case 2149:
                if (str.equals("CH")) {
                    b = 40;
                }
                break;
            case 2150:
                if (str.equals("CI")) {
                    b = 41;
                }
                break;
            case 2152:
                if (str.equals("CK")) {
                    b = 42;
                }
                break;
            case 2153:
                if (str.equals("CL")) {
                    b = 43;
                }
                break;
            case 2154:
                if (str.equals("CM")) {
                    b = 44;
                }
                break;
            case 2155:
                if (str.equals("CN")) {
                    b = 45;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    b = 46;
                }
                break;
            case 2159:
                if (str.equals("CR")) {
                    b = 47;
                }
                break;
            case 2162:
                if (str.equals("CU")) {
                    b = 48;
                }
                break;
            case 2163:
                if (str.equals("CV")) {
                    b = 49;
                }
                break;
            case 2164:
                if (str.equals("CW")) {
                    b = 50;
                }
                break;
            case 2165:
                if (str.equals("CX")) {
                    b = 51;
                }
                break;
            case 2166:
                if (str.equals("CY")) {
                    b = 52;
                }
                break;
            case 2167:
                if (str.equals("CZ")) {
                    b = 53;
                }
                break;
            case 2177:
                if (str.equals("DE")) {
                    b = 54;
                }
                break;
            case 2182:
                if (str.equals("DJ")) {
                    b = 55;
                }
                break;
            case 2183:
                if (str.equals("DK")) {
                    b = 56;
                }
                break;
            case 2185:
                if (str.equals("DM")) {
                    b = 57;
                }
                break;
            case 2187:
                if (str.equals("DO")) {
                    b = 58;
                }
                break;
            case 2198:
                if (str.equals("DZ")) {
                    b = 59;
                }
                break;
            case 2206:
                if (str.equals("EC")) {
                    b = 60;
                }
                break;
            case 2208:
                if (str.equals("EE")) {
                    b = 61;
                }
                break;
            case 2210:
                if (str.equals("EG")) {
                    b = 62;
                }
                break;
            case 2221:
                if (str.equals("ER")) {
                    b = Utf8.REPLACEMENT_BYTE;
                }
                break;
            case 2222:
                if (str.equals("ES")) {
                    b = 64;
                }
                break;
            case 2223:
                if (str.equals("ET")) {
                    b = 65;
                }
                break;
            case 2243:
                if (str.equals("FI")) {
                    b = 66;
                }
                break;
            case 2244:
                if (str.equals("FJ")) {
                    b = 67;
                }
                break;
            case 2245:
                if (str.equals("FK")) {
                    b = 68;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    b = 69;
                }
                break;
            case 2249:
                if (str.equals("FO")) {
                    b = 70;
                }
                break;
            case 2252:
                if (str.equals("FR")) {
                    b = 71;
                }
                break;
            case 2266:
                if (str.equals("GA")) {
                    b = 72;
                }
                break;
            case 2267:
                if (str.equals("GB")) {
                    b = 73;
                }
                break;
            case 2269:
                if (str.equals("GD")) {
                    b = 74;
                }
                break;
            case 2270:
                if (str.equals("GE")) {
                    b = 75;
                }
                break;
            case 2271:
                if (str.equals("GF")) {
                    b = 76;
                }
                break;
            case 2272:
                if (str.equals("GG")) {
                    b = 77;
                }
                break;
            case 2273:
                if (str.equals("GH")) {
                    b = 78;
                }
                break;
            case 2274:
                if (str.equals("GI")) {
                    b = 79;
                }
                break;
            case 2277:
                if (str.equals("GL")) {
                    b = 80;
                }
                break;
            case 2278:
                if (str.equals("GM")) {
                    b = 81;
                }
                break;
            case 2279:
                if (str.equals(OinyKsWeRKQE.VZnSoKVnBCNcOY)) {
                    b = 82;
                }
                break;
            case 2281:
                if (str.equals("GP")) {
                    b = 83;
                }
                break;
            case 2282:
                if (str.equals("GQ")) {
                    b = 84;
                }
                break;
            case 2283:
                if (str.equals("GR")) {
                    b = 85;
                }
                break;
            case 2285:
                if (str.equals("GT")) {
                    b = 86;
                }
                break;
            case 2286:
                if (str.equals("GU")) {
                    b = 87;
                }
                break;
            case 2288:
                if (str.equals("GW")) {
                    b = 88;
                }
                break;
            case 2290:
                if (str.equals("GY")) {
                    b = 89;
                }
                break;
            case 2307:
                if (str.equals("HK")) {
                    b = 90;
                }
                break;
            case 2314:
                if (str.equals("HR")) {
                    b = 91;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    b = 92;
                }
                break;
            case 2317:
                if (str.equals("HU")) {
                    b = 93;
                }
                break;
            case 2331:
                if (str.equals("ID")) {
                    b = 94;
                }
                break;
            case 2332:
                if (str.equals("IE")) {
                    b = 95;
                }
                break;
            case 2339:
                if (str.equals("IL")) {
                    b = 96;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    b = 97;
                }
                break;
            case 2341:
                if (str.equals("IN")) {
                    b = 98;
                }
                break;
            case 2342:
                if (str.equals("IO")) {
                    b = 99;
                }
                break;
            case 2344:
                if (str.equals("IQ")) {
                    b = 100;
                }
                break;
            case 2345:
                if (str.equals("IR")) {
                    b = 101;
                }
                break;
            case 2346:
                if (str.equals("IS")) {
                    b = 102;
                }
                break;
            case 2347:
                if (str.equals(pMSxj.ZWNAQaGZbYNFXGw)) {
                    b = 103;
                }
                break;
            case 2363:
                if (str.equals("JE")) {
                    b = 104;
                }
                break;
            case 2371:
                if (str.equals("JM")) {
                    b = 105;
                }
                break;
            case 2373:
                if (str.equals("JO")) {
                    b = 106;
                }
                break;
            case 2374:
                if (str.equals("JP")) {
                    b = 107;
                }
                break;
            case 2394:
                if (str.equals("KE")) {
                    b = 108;
                }
                break;
            case 2396:
                if (str.equals("KG")) {
                    b = 109;
                }
                break;
            case 2397:
                if (str.equals("KH")) {
                    b = 110;
                }
                break;
            case 2398:
                if (str.equals("KI")) {
                    b = 111;
                }
                break;
            case 2402:
                if (str.equals("KM")) {
                    b = 112;
                }
                break;
            case 2403:
                if (str.equals(TmKfQlOa.wwciTokb)) {
                    b = 113;
                }
                break;
            case 2407:
                if (str.equals("KR")) {
                    b = 114;
                }
                break;
            case 2412:
                if (str.equals("KW")) {
                    b = 115;
                }
                break;
            case 2414:
                if (str.equals("KY")) {
                    b = 116;
                }
                break;
            case 2415:
                if (str.equals("KZ")) {
                    b = 117;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b = 118;
                }
                break;
            case 2422:
                if (str.equals("LB")) {
                    b = 119;
                }
                break;
            case 2423:
                if (str.equals("LC")) {
                    b = 120;
                }
                break;
            case 2429:
                if (str.equals("LI")) {
                    b = 121;
                }
                break;
            case 2431:
                if (str.equals("LK")) {
                    b = 122;
                }
                break;
            case 2438:
                if (str.equals("LR")) {
                    b = 123;
                }
                break;
            case 2439:
                if (str.equals(FVRkcAUBdBL.KwdnfW)) {
                    b = 124;
                }
                break;
            case 2440:
                if (str.equals("LT")) {
                    b = 125;
                }
                break;
            case 2441:
                if (str.equals("LU")) {
                    b = 126;
                }
                break;
            case 2442:
                if (str.equals("LV")) {
                    b = 127;
                }
                break;
            case 2445:
                if (str.equals("LY")) {
                    b = 128;
                }
                break;
            case 2452:
                if (str.equals("MA")) {
                    b = 129;
                }
                break;
            case 2454:
                if (str.equals("MC")) {
                    b = 130;
                }
                break;
            case 2455:
                if (str.equals("MD")) {
                    b = 131;
                }
                break;
            case 2456:
                if (str.equals("ME")) {
                    b = 132;
                }
                break;
            case 2457:
                if (str.equals("MF")) {
                    b = 133;
                }
                break;
            case 2458:
                if (str.equals("MG")) {
                    b = 134;
                }
                break;
            case 2459:
                if (str.equals("MH")) {
                    b = 135;
                }
                break;
            case 2462:
                if (str.equals("MK")) {
                    b = 136;
                }
                break;
            case 2463:
                if (str.equals("ML")) {
                    b = 137;
                }
                break;
            case 2464:
                if (str.equals("MM")) {
                    b = 138;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    b = 139;
                }
                break;
            case 2466:
                if (str.equals("MO")) {
                    b = 140;
                }
                break;
            case 2467:
                if (str.equals("MP")) {
                    b = 141;
                }
                break;
            case 2468:
                if (str.equals("MQ")) {
                    b = 142;
                }
                break;
            case 2469:
                if (str.equals("MR")) {
                    b = 143;
                }
                break;
            case 2470:
                if (str.equals("MS")) {
                    b = 144;
                }
                break;
            case 2471:
                if (str.equals("MT")) {
                    b = 145;
                }
                break;
            case 2472:
                if (str.equals("MU")) {
                    b = 146;
                }
                break;
            case 2473:
                if (str.equals("MV")) {
                    b = 147;
                }
                break;
            case 2474:
                if (str.equals("MW")) {
                    b = 148;
                }
                break;
            case 2475:
                if (str.equals("MX")) {
                    b = 149;
                }
                break;
            case 2476:
                if (str.equals("MY")) {
                    b = 150;
                }
                break;
            case 2477:
                if (str.equals("MZ")) {
                    b = 151;
                }
                break;
            case 2483:
                if (str.equals("NA")) {
                    b = 152;
                }
                break;
            case 2485:
                if (str.equals("NC")) {
                    b = 153;
                }
                break;
            case 2487:
                if (str.equals("NE")) {
                    b = 154;
                }
                break;
            case 2488:
                if (str.equals("NF")) {
                    b = 155;
                }
                break;
            case 2489:
                if (str.equals("NG")) {
                    b = 156;
                }
                break;
            case 2491:
                if (str.equals("NI")) {
                    b = 157;
                }
                break;
            case 2494:
                if (str.equals("NL")) {
                    b = 158;
                }
                break;
            case 2497:
                if (str.equals("NO")) {
                    b = 159;
                }
                break;
            case 2498:
                if (str.equals("NP")) {
                    b = 160;
                }
                break;
            case 2500:
                if (str.equals("NR")) {
                    b = 161;
                }
                break;
            case 2503:
                if (str.equals("NU")) {
                    b = 162;
                }
                break;
            case 2508:
                if (str.equals("NZ")) {
                    b = 163;
                }
                break;
            case 2526:
                if (str.equals("OM")) {
                    b = 164;
                }
                break;
            case 2545:
                if (str.equals("PA")) {
                    b = 165;
                }
                break;
            case 2549:
                if (str.equals("PE")) {
                    b = 166;
                }
                break;
            case 2550:
                if (str.equals("PF")) {
                    b = 167;
                }
                break;
            case 2551:
                if (str.equals("PG")) {
                    b = 168;
                }
                break;
            case 2552:
                if (str.equals("PH")) {
                    b = 169;
                }
                break;
            case 2555:
                if (str.equals("PK")) {
                    b = 170;
                }
                break;
            case 2556:
                if (str.equals("PL")) {
                    b = 171;
                }
                break;
            case 2557:
                if (str.equals("PM")) {
                    b = 172;
                }
                break;
            case 2562:
                if (str.equals("PR")) {
                    b = 173;
                }
                break;
            case 2563:
                if (str.equals("PS")) {
                    b = 174;
                }
                break;
            case 2564:
                if (str.equals("PT")) {
                    b = 175;
                }
                break;
            case 2567:
                if (str.equals("PW")) {
                    b = 176;
                }
                break;
            case 2569:
                if (str.equals("PY")) {
                    b = 177;
                }
                break;
            case 2576:
                if (str.equals("QA")) {
                    b = 178;
                }
                break;
            case 2611:
                if (str.equals("RE")) {
                    b = 179;
                }
                break;
            case 2621:
                if (str.equals("RO")) {
                    b = 180;
                }
                break;
            case 2625:
                if (str.equals("RS")) {
                    b = 181;
                }
                break;
            case 2627:
                if (str.equals("RU")) {
                    b = 182;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    b = 183;
                }
                break;
            case 2638:
                if (str.equals("SA")) {
                    b = 184;
                }
                break;
            case 2639:
                if (str.equals("SB")) {
                    b = 185;
                }
                break;
            case 2640:
                if (str.equals("SC")) {
                    b = 186;
                }
                break;
            case 2641:
                if (str.equals("SD")) {
                    b = 187;
                }
                break;
            case 2642:
                if (str.equals("SE")) {
                    b = 188;
                }
                break;
            case 2644:
                if (str.equals("SG")) {
                    b = 189;
                }
                break;
            case 2645:
                if (str.equals("SH")) {
                    b = 190;
                }
                break;
            case 2646:
                if (str.equals("SI")) {
                    b = 191;
                }
                break;
            case 2647:
                if (str.equals("SJ")) {
                    b = 192;
                }
                break;
            case 2648:
                if (str.equals("SK")) {
                    b = 193;
                }
                break;
            case 2649:
                if (str.equals("SL")) {
                    b = 194;
                }
                break;
            case 2650:
                if (str.equals("SM")) {
                    b = 195;
                }
                break;
            case 2651:
                if (str.equals("SN")) {
                    b = 196;
                }
                break;
            case 2652:
                if (str.equals("SO")) {
                    b = 197;
                }
                break;
            case 2655:
                if (str.equals("SR")) {
                    b = 198;
                }
                break;
            case 2656:
                if (str.equals("SS")) {
                    b = 199;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    b = 200;
                }
                break;
            case 2659:
                if (str.equals("SV")) {
                    b = 201;
                }
                break;
            case 2661:
                if (str.equals("SX")) {
                    b = 202;
                }
                break;
            case 2662:
                if (str.equals("SY")) {
                    b = 203;
                }
                break;
            case 2663:
                if (str.equals(tyUi.YBqL)) {
                    b = 204;
                }
                break;
            case 2671:
                if (str.equals("TC")) {
                    b = 205;
                }
                break;
            case 2672:
                if (str.equals("TD")) {
                    b = 206;
                }
                break;
            case 2675:
                if (str.equals("TG")) {
                    b = 207;
                }
                break;
            case 2676:
                if (str.equals("TH")) {
                    b = 208;
                }
                break;
            case 2678:
                if (str.equals(Rmgpdv.eOqoFlH)) {
                    b = 209;
                }
                break;
            case 2680:
                if (str.equals("TL")) {
                    b = 210;
                }
                break;
            case 2681:
                if (str.equals("TM")) {
                    b = 211;
                }
                break;
            case 2682:
                if (str.equals("TN")) {
                    b = 212;
                }
                break;
            case 2683:
                if (str.equals("TO")) {
                    b = 213;
                }
                break;
            case 2686:
                if (str.equals("TR")) {
                    b = 214;
                }
                break;
            case 2688:
                if (str.equals("TT")) {
                    b = 215;
                }
                break;
            case 2690:
                if (str.equals("TV")) {
                    b = 216;
                }
                break;
            case 2691:
                if (str.equals("TW")) {
                    b = 217;
                }
                break;
            case 2694:
                if (str.equals("TZ")) {
                    b = 218;
                }
                break;
            case 2700:
                if (str.equals("UA")) {
                    b = 219;
                }
                break;
            case 2706:
                if (str.equals("UG")) {
                    b = 220;
                }
                break;
            case 2718:
                if (str.equals("US")) {
                    b = 221;
                }
                break;
            case 2724:
                if (str.equals("UY")) {
                    b = 222;
                }
                break;
            case 2725:
                if (str.equals("UZ")) {
                    b = 223;
                }
                break;
            case 2731:
                if (str.equals("VA")) {
                    b = 224;
                }
                break;
            case 2733:
                if (str.equals("VC")) {
                    b = 225;
                }
                break;
            case 2735:
                if (str.equals("VE")) {
                    b = 226;
                }
                break;
            case 2737:
                if (str.equals("VG")) {
                    b = 227;
                }
                break;
            case 2739:
                if (str.equals("VI")) {
                    b = 228;
                }
                break;
            case 2744:
                if (str.equals("VN")) {
                    b = 229;
                }
                break;
            case 2751:
                if (str.equals("VU")) {
                    b = 230;
                }
                break;
            case 2767:
                if (str.equals("WF")) {
                    b = 231;
                }
                break;
            case 2780:
                if (str.equals("WS")) {
                    b = 232;
                }
                break;
            case 2803:
                if (str.equals("XK")) {
                    b = 233;
                }
                break;
            case 2828:
                if (str.equals("YE")) {
                    b = 234;
                }
                break;
            case 2843:
                if (str.equals("YT")) {
                    b = 235;
                }
                break;
            case 2855:
                if (str.equals("ZA")) {
                    b = 236;
                }
                break;
            case 2867:
                if (str.equals("ZM")) {
                    b = 237;
                }
                break;
            case 2877:
                if (str.equals("ZW")) {
                    b = 238;
                }
                break;
        }
        switch (b) {
            case 0:
            case 4:
            case 17:
            case 29:
            case 50:
            case 57:
            case 113:
            case 116:
            case AD_CONSUMED_VALUE:
            case AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 2, 3, 4, 1};
            case 2:
            case 204:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 3:
            case 41:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 5:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 6:
            case 165:
                return new int[]{2, 3, 2, 3, 2, 2};
            case 7:
                return new int[]{3, 4, 4, 3, 2, 2};
            case 8:
            case 63:
            case 162:
            case 186:
            case 190:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 2, 2, 2, 1, 2};
            case 10:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 11:
            case 61:
            case 93:
            case 102:
            case 127:
            case 145:
            case 188:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 3, 1, 1, 3, 0};
            case 13:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 14:
            case 51:
            case 121:
            case 144:
            case 172:
            case 195:
            case AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case 55:
            case 128:
            case 194:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 16:
            case 106:
            case INVALID_GZIP_BID_PAYLOAD_VALUE:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 18:
                return new int[]{2, 1, 3, 2, 4, 2};
            case 19:
                return new int[]{0, 0, 1, 0, 1, 2};
            case 20:
            case 187:
            case AD_IS_LOADING_VALUE:
            case AD_ALREADY_FAILED_VALUE:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 21:
            case 175:
            case 191:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 3, 1, 3, 4, 2};
            case 23:
            case 84:
            case 92:
            case 154:
            case PRIVACY_ICON_FALLBACK_ERROR_VALUE:
            case 234:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 2, 3, 2, 2};
            case 25:
            case 141:
            case 177:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 26:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 27:
                return new int[]{3, 2, 0, 0, 2, 2};
            case 28:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 30:
                return new int[]{1, 1, 1, 1, 2, 4};
            case 31:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 32:
                return new int[]{3, 1, 2, 2, 3, 2};
            case 33:
                return new int[]{3, 2, 1, 0, 2, 2};
            case 34:
                return new int[]{1, 2, 3, 3, 2, 2};
            case 35:
            case 42:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 36:
            case MRAID_JS_COPY_FAILED_VALUE:
                return new int[]{0, 2, 1, 2, 3, 3};
            case 37:
            case TPAT_RETRY_FAILED_VALUE:
                return new int[]{3, 3, 2, 2, 2, 2};
            case 38:
                return new int[]{4, 2, 4, 2, 2, 2};
            case 39:
            case 62:
            case STORE_REGION_CODE_ERROR_VALUE:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 40:
                return new int[]{0, 1, 0, 0, 0, 2};
            case 43:
            case INVALID_BID_PAYLOAD_VALUE:
                return new int[]{0, 1, 2, 2, 2, 2};
            case 44:
            case 143:
                return new int[]{4, 3, 3, 4, 2, 2};
            case 45:
                return new int[]{2, 0, 1, 1, 3, 1};
            case 46:
                return new int[]{2, 3, 3, 2, 2, 2};
            case 47:
            case 157:
                return new int[]{2, 4, 4, 4, 2, 2};
            case 48:
            case 111:
            case 161:
            case AD_NOT_LOADED_VALUE:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 49:
                return new int[]{2, 3, 0, 1, 2, 2};
            case 52:
                return new int[]{1, 0, 1, 0, 0, 2};
            case 53:
                return new int[]{0, 0, 2, 0, 1, 2};
            case 54:
                return new int[]{0, 1, 4, 2, 2, 1};
            case 56:
                return new int[]{0, 0, 2, 0, 0, 2};
            case 58:
            case 123:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 59:
            case INVALID_JSON_BID_PAYLOAD_VALUE:
                return new int[]{3, 3, 4, 4, 2, 2};
            case 60:
                return new int[]{1, 3, 2, 1, 2, 2};
            case 64:
                return new int[]{0, 0, 0, 0, 1, 0};
            case 65:
                return new int[]{4, 3, 4, 4, 4, 2};
            case 66:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 67:
                return new int[]{3, 2, 2, 3, 2, 2};
            case 68:
            case 155:
            case 192:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 69:
                return new int[]{4, 2, 4, 0, 2, 2};
            case 70:
                return new int[]{0, 2, 2, 0, 2, 2};
            case 71:
                return new int[]{1, 1, 1, 1, 0, 2};
            case 72:
                return new int[]{3, 4, 0, 0, 2, 2};
            case 73:
                return new int[]{1, 1, 3, 2, 2, 2};
            case 74:
                return new int[]{2, 2, 0, 0, 2, 2};
            case 75:
                return new int[]{1, 1, 0, 2, 2, 2};
            case 76:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 77:
                return new int[]{0, 2, 1, 1, 2, 2};
            case 78:
                return new int[]{3, 3, 3, 2, 2, 2};
            case 79:
            case 97:
            case 104:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 80:
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                return new int[]{1, 2, 2, 0, 2, 2};
            case 81:
            case 199:
                return new int[]{4, 3, 2, 4, 2, 2};
            case 82:
                return new int[]{3, 4, 4, 2, 2, 2};
            case 83:
                return new int[]{2, 1, 1, 3, 2, 2};
            case 85:
                return new int[]{1, 0, 0, 0, 1, 2};
            case 86:
                return new int[]{2, 1, 2, 1, 2, 2};
            case 87:
                return new int[]{2, 2, 4, 3, 3, 2};
            case 88:
                return new int[]{4, 4, 1, 2, 2, 2};
            case 89:
                return new int[]{3, 1, 1, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 0, 1, 1, 0};
            case 91:
            case 115:
                return new int[]{1, 0, 0, 0, 0, 2};
            case 94:
                return new int[]{3, 1, 3, 3, 2, 4};
            case 95:
                return new int[]{1, 1, 1, 1, 1, 2};
            case 96:
                return new int[]{1, 2, 2, 3, 4, 2};
            case 98:
                return new int[]{1, 1, 3, 2, 2, 3};
            case 99:
                return new int[]{3, 2, 2, 0, 2, 2};
            case 100:
                return new int[]{3, 2, 3, 2, 2, 2};
            case 101:
                return new int[]{4, 2, 3, 3, 4, 3};
            case 103:
                return new int[]{0, 1, 1, 2, 1, 2};
            case 105:
                return new int[]{2, 4, 3, 1, 2, 2};
            case 107:
                return new int[]{0, 3, 2, 3, 4, 2};
            case 108:
                return new int[]{3, 2, 1, 1, 1, 2};
            case 109:
                return new int[]{2, 1, 1, 2, 2, 2};
            case 110:
                return new int[]{1, 0, 4, 2, 2, 2};
            case 112:
            case 230:
                return new int[]{4, 3, 3, 2, 2, 2};
            case 114:
                return new int[]{0, 2, 2, 4, 4, 4};
            case 117:
                return new int[]{2, 1, 2, 2, 3, 2};
            case 118:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 119:
                return new int[]{3, 1, 1, 2, 2, 2};
            case 120:
                return new int[]{2, 2, 1, 1, 2, 2};
            case 122:
            case CONFIG_REFRESH_FAILED_VALUE:
                return new int[]{3, 2, 3, 3, 4, 2};
            case 124:
            case 168:
                return new int[]{4, 3, 3, 3, 2, 2};
            case 125:
                return new int[]{0, 1, 0, 1, 0, 2};
            case 126:
                return new int[]{4, 0, 3, 2, 1, 3};
            case EMPTY_TPAT_ERROR_VALUE:
                return new int[]{3, 3, 1, 1, 2, 2};
            case MRAID_JS_WRITE_FAILED_VALUE:
                return new int[]{1, 0, 0, 0, 2, 2};
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                return new int[]{2, 0, 0, 1, 3, 2};
            case OMSDK_JS_WRITE_FAILED_VALUE:
                return new int[]{1, 2, 2, 3, 2, 2};
            case INVALID_CONFIG_RESPONSE_VALUE:
            case 211:
            case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
            case 231:
                return new int[]{4, 2, 2, 4, 2, 2};
            case PRIVACY_URL_ERROR_VALUE:
                return new int[]{1, 0, 0, 1, 3, 2};
            case 139:
                return new int[]{2, 0, 2, 2, 2, 2};
            case 140:
                return new int[]{0, 2, 4, 4, 3, 1};
            case 142:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 146:
                return new int[]{3, 1, 0, 2, 2, 2};
            case 147:
                return new int[]{3, 2, 1, 3, 4, 2};
            case 148:
                return new int[]{3, 2, 2, 1, 2, 2};
            case 149:
                return new int[]{2, 4, 4, 4, 3, 2};
            case 150:
                return new int[]{1, 0, 4, 1, 1, 0};
            case 151:
            case 232:
                return new int[]{3, 1, 2, 2, 2, 2};
            case ModuleDescriptor.MODULE_VERSION /* 152 */:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 153:
            case 235:
                return new int[]{2, 3, 3, 4, 2, 2};
            case 156:
                return new int[]{3, 4, 2, 1, 2, 2};
            case 158:
                return new int[]{2, 1, 4, 3, 0, 4};
            case 159:
                return new int[]{0, 0, 3, 0, 0, 2};
            case 160:
                return new int[]{2, 2, 4, 3, 2, 2};
            case 163:
                return new int[]{0, 0, 1, 2, 4, 2};
            case 164:
                return new int[]{2, 3, 1, 2, 4, 2};
            case 166:
                return new int[]{1, 2, 4, 4, 3, 2};
            case 167:
                return new int[]{2, 2, 3, 1, 2, 2};
            case 169:
                return new int[]{2, 1, 2, 3, 2, 1};
            case 170:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 171:
                return new int[]{1, 0, 2, 2, 4, 4};
            case 173:
                return new int[]{2, 0, 2, 1, 2, 0};
            case 174:
                return new int[]{3, 4, 1, 3, 2, 2};
            case 176:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 178:
                return new int[]{1, 4, 4, 4, 4, 2};
            case 179:
                return new int[]{0, 3, 2, 3, 1, 2};
            case 180:
                return new int[]{0, 0, 1, 1, 3, 2};
            case 181:
                return new int[]{1, 0, 0, 1, 2, 2};
            case 182:
                return new int[]{1, 0, 0, 1, 3, 3};
            case 183:
                return new int[]{3, 3, 2, 0, 2, 2};
            case 184:
                return new int[]{3, 1, 1, 2, 2, 0};
            case 185:
            case 238:
                return new int[]{4, 2, 4, 3, 2, 2};
            case 189:
                return new int[]{2, 3, 3, 3, 1, 1};
            case 193:
                return new int[]{0, 1, 1, 1, 2, 2};
            case 196:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 197:
                return new int[]{2, 2, 3, 4, 4, 2};
            case 198:
                return new int[]{2, 4, 4, 1, 2, 2};
            case 200:
                return new int[]{2, 2, 1, 2, 2, 2};
            case 201:
                return new int[]{2, 3, 2, 1, 2, 2};
            case AD_IS_PLAYING_VALUE:
                return new int[]{3, 2, 1, 2, 2, 2};
            case PLACEMENT_AD_TYPE_MISMATCH_VALUE:
                return new int[]{3, 4, 1, 0, 2, 2};
            case PLACEMENT_SLEEP_VALUE:
                return new int[]{3, 1, 1, 1, 2, 2};
            case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                return new int[]{3, 2, 4, 3, 2, 2};
            case AD_RESPONSE_EMPTY_VALUE:
                return new int[]{2, 4, 1, 0, 2, 2};
            case AD_RESPONSE_TIMED_OUT_VALUE:
                return new int[]{0, 0, 0, 0, 0, 0};
            case MRAID_JS_DOES_NOT_EXIST_VALUE:
                return new int[]{3, 4, 2, 1, 3, 2};
            case AD_RESPONSE_RETRY_AFTER_VALUE:
                return new int[]{3, 3, 2, 3, 4, 2};
            case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                return new int[]{2, 2, 4, 1, 3, 1};
            case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                return new int[]{2, 1, 1, 2, 1, 2};
            case STALE_CACHED_RESPONSE_VALUE:
                return new int[]{1, 2, 3, 4, 3, 2};
            case INVALID_CSB_DATA_VALUE:
                return new int[]{2, 2, 1, 1, 2, 4};
            case 228:
                return new int[]{0, 2, 1, 2, 2, 2};
            case 229:
                return new int[]{0, 0, 1, 2, 2, 2};
            case 233:
                return new int[]{1, 2, 1, 1, 2, 2};
            case 236:
                return new int[]{2, 4, 2, 1, 1, 2};
            case 237:
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m11572qkFVOXoB(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.m8506RSAaYb(8);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo10580EcrQTnpuWeUzy(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.m8066oBRSAaY(handler);
        Assertions.m8066oBRSAaY(eventListener);
        this.f11156EcrQTnpuWeUzy.m11556EcrQTnpuWeUzy(handler, eventListener);
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public synchronized void mo8603RSAaYb(DataSource dataSource, DataSpec dataSpec, boolean z) {
        try {
            if (m11572qkFVOXoB(dataSpec, z)) {
                if (this.f11168jtfZsNJMlC == 0) {
                    this.f11169qkFVOXoBRSAaY = this.f11163ixm.mo8075EcrQTnpuWeUzy();
                }
                this.f11168jtfZsNJMlC++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final synchronized void m11574RSAaYbLdHgwGP(int i) throws Throwable {
        Throwable th;
        try {
            try {
                int i2 = this.f11162qkFVOXoB;
                if (i2 != 0) {
                    try {
                        if (!this.f11158RSAaYb) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (this.f11167zyhKq) {
                    i = this.f11161RSAaYbLdHgwGP;
                }
                if (i2 == i) {
                    return;
                }
                this.f11162qkFVOXoB = i;
                if (i == 1 || i == 0 || i == 8) {
                    return;
                }
                this.f11166YbLdHgwGPDjtfZsN = m11575YbLdHgwGPDjtfZsN(i);
                long jMo8075EcrQTnpuWeUzy = this.f11163ixm.mo8075EcrQTnpuWeUzy();
                m11576zyhKq(this.f11168jtfZsNJMlC > 0 ? (int) (jMo8075EcrQTnpuWeUzy - this.f11169qkFVOXoBRSAaY) : 0, this.f11164puWeUzyhK, this.f11166YbLdHgwGPDjtfZsN);
                this.f11169qkFVOXoBRSAaY = jMo8075EcrQTnpuWeUzy;
                this.f11164puWeUzyhK = 0L;
                this.f11159fZsNJMl = 0L;
                this.f11160lCixm = 0L;
                this.f11170oBRSAaY.m11612qkFVOXoBRSAaY();
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized void mo8604ixm(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (m11572qkFVOXoB(dataSpec, z)) {
            this.f11164puWeUzyhK += (long) i;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10581zyhKqkFVOX(BandwidthMeter.EventListener eventListener) {
        this.f11156EcrQTnpuWeUzy.m11557RSAaYb(eventListener);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final long m11575YbLdHgwGPDjtfZsN(int i) {
        Long l = (Long) this.f11165zyhKqkFVOX.get(Integer.valueOf(i));
        if (l == null) {
            l = (Long) this.f11165zyhKqkFVOX.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m11576zyhKq(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.f11157DjtfZs) {
            return;
        }
        this.f11157DjtfZs = j2;
        this.f11156EcrQTnpuWeUzy.m11558ixm(i, j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public synchronized void mo8605jtfZsNJMlC(DataSource dataSource, DataSpec dataSpec, boolean z) throws Throwable {
        Throwable th;
        DefaultBandwidthMeter defaultBandwidthMeter;
        try {
            try {
                if (m11572qkFVOXoB(dataSpec, z)) {
                    Assertions.m8065qkFVOXoBRSAaY(this.f11168jtfZsNJMlC > 0);
                    long jMo8075EcrQTnpuWeUzy = this.f11163ixm.mo8075EcrQTnpuWeUzy();
                    int i = (int) (jMo8075EcrQTnpuWeUzy - this.f11169qkFVOXoBRSAaY);
                    this.f11160lCixm += (long) i;
                    long j = this.f11159fZsNJMl;
                    long j2 = this.f11164puWeUzyhK;
                    this.f11159fZsNJMl = j + j2;
                    if (i > 0) {
                        this.f11170oBRSAaY.m11610ixm((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                        if (this.f11160lCixm < 2000) {
                            try {
                                if (this.f11159fZsNJMl >= 524288) {
                                    this.f11166YbLdHgwGPDjtfZsN = (long) this.f11170oBRSAaY.m11611jtfZsNJMlC(0.5f);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            this.f11166YbLdHgwGPDjtfZsN = (long) this.f11170oBRSAaY.m11611jtfZsNJMlC(0.5f);
                        }
                        defaultBandwidthMeter = this;
                        defaultBandwidthMeter.m11576zyhKq(i, this.f11164puWeUzyhK, this.f11166YbLdHgwGPDjtfZsN);
                        defaultBandwidthMeter.f11169qkFVOXoBRSAaY = jMo8075EcrQTnpuWeUzy;
                        defaultBandwidthMeter.f11164puWeUzyhK = 0L;
                    } else {
                        defaultBandwidthMeter = this;
                    }
                    defaultBandwidthMeter.f11168jtfZsNJMlC--;
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo8606qkFVOXoBRSAaY(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public TransferListener mo10582oBRSAaY() {
        return this;
    }

    public DefaultBandwidthMeter(Context context, Map map, int i, Clock clock, boolean z) {
        this.f11165zyhKqkFVOX = AbstractC1985TnpuWeUzyhK.m24369ixm(map);
        this.f11156EcrQTnpuWeUzy = new BandwidthMeter.EventListener.EventDispatcher();
        this.f11170oBRSAaY = new SlidingPercentile(i);
        this.f11163ixm = clock;
        this.f11158RSAaYb = z;
        if (context == null) {
            this.f11162qkFVOXoB = 0;
            this.f11166YbLdHgwGPDjtfZsN = m11575YbLdHgwGPDjtfZsN(0);
            return;
        }
        NetworkTypeObserver networkTypeObserverM8195RSAaYb = NetworkTypeObserver.m8195RSAaYb(context);
        int iM8203jtfZsNJMlC = networkTypeObserverM8195RSAaYb.m8203jtfZsNJMlC();
        this.f11162qkFVOXoB = iM8203jtfZsNJMlC;
        this.f11166YbLdHgwGPDjtfZsN = m11575YbLdHgwGPDjtfZsN(iM8203jtfZsNJMlC);
        networkTypeObserverM8195RSAaYb.m8202puWeUzyhK(new NetworkTypeObserver.Listener() { // from class: com.dev47apps.obsdroidcam.㛅õ㙴eᢋUⶑÈᇠÉ㮈Úᔓzᯆû㞧yጅÅ㠉Ã㰵Äㄒï㩄Ý㱯h㠁ôᠶKᘠÏᒕÂጋq㵾ÍቦkᗅFㆼVᗫçⵯOᾰÕゾØᖋXㄥÞ㸛ö
            @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo8205zyhKqkFVOX(int i2) throws Throwable {
                this.f22852zyhKqkFVOX.m11574RSAaYbLdHgwGP(i2);
            }
        });
    }
}
