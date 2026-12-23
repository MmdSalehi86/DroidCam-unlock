package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.n8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0965n8 implements InterfaceC0346Vg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object[] f19586EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int f19587DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f19588RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int[] f19589fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final AaYbLdHgwGPDjt f19590EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f19591lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Ko f19592RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final InterfaceC1146r9 f19593qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f19594ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final EnumC0281Nd f19595puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int[] f19596zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int f19597YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final AbstractC0513d3 f19598zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f19599jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f19600qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final L4 f19601zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceC0830k8 f19602oBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final int[] f19585OXoBRSAaYbL = new int[0];

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final Unsafe f19584DjtfZsNJMl = Uo.m19100EcrQTnpuWeU();

    public C0965n8(int[] iArr, Object[] objArr, int i, int i2, InterfaceC0830k8 interfaceC0830k8, EnumC0281Nd enumC0281Nd, boolean z, int[] iArr2, int i3, int i4, InterfaceC1146r9 interfaceC1146r9, AbstractC0513d3 abstractC0513d3, Ko ko, AaYbLdHgwGPDjt aaYbLdHgwGPDjt, L4 l4) {
        this.f19596zyhKqkFVOX = iArr;
        this.f19586EcrQTnpuWeUzy = objArr;
        this.f19594ixm = i;
        this.f19588RSAaYb = i2;
        this.f19600qkFVOXoBRSAaY = interfaceC0830k8 instanceof BRSAaYbLdHgw;
        this.f19595puWeUzyhK = enumC0281Nd;
        this.f19599jtfZsNJMlC = aaYbLdHgwGPDjt != null && aaYbLdHgwGPDjt.mo24845oBRSAaY(interfaceC0830k8);
        this.f19591lCixm = z;
        this.f19589fZsNJMl = iArr2;
        this.f19597YbLdHgwGPDjtfZsN = i3;
        this.f19587DjtfZs = i4;
        this.f19593qkFVOXoB = interfaceC1146r9;
        this.f19598zyhKq = abstractC0513d3;
        this.f19592RSAaYbLdHgwGP = ko;
        this.f19590EcrQTnpuWeU = aaYbLdHgwGPDjt;
        this.f19602oBRSAaY = interfaceC0830k8;
        this.f19601zyhKqkFVOX = l4;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static int m20830vIEcrQTnpuWeU(Object obj, long j) {
        return ((Integer) Uo.m19108ZsNJMlCixm(obj, j)).intValue();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m20831DjtfZs(Object obj, long j) {
        return Uo.m19118ixm(obj, j);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static long m20832(Object obj, long j) {
        return ((Long) Uo.m19108ZsNJMlCixm(obj, j)).longValue();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static Field m20833x30d4d93a(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static boolean m20834LdHgwGPDjtfZ(Object obj, long j) {
        return ((Boolean) Uo.m19108ZsNJMlCixm(obj, j)).booleanValue();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static boolean m20835XoBRSAaYbLdHgw(int i) {
        return (i & 268435456) != 0;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static long m20836eUzyhK(Object obj, long j) {
        return Uo.m19105zyhKqkFVO(obj, j);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m20837ZsNJMlCixm(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof BRSAaYbLdHgw) {
            return ((BRSAaYbLdHgw) obj).isMutable();
        }
        return true;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static Lo m20838sNJMlCixm(Object obj) {
        BRSAaYbLdHgw bRSAaYbLdHgw = (BRSAaYbLdHgw) obj;
        Lo lo = bRSAaYbLdHgw.unknownFields;
        if (lo != Lo.m18074ixm()) {
            return lo;
        }
        Lo loM18073RSAaYbLdHgwGP = Lo.m18073RSAaYbLdHgwGP();
        bRSAaYbLdHgw.unknownFields = loM18073RSAaYbLdHgwGP;
        return loM18073RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static float m20839DjtfZsNJMl(Object obj, long j) {
        return Uo.m19103RSAaY(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static C0965n8 m20840x6428a58a(C0226Ge c0226Ge, InterfaceC1146r9 interfaceC1146r9, AbstractC0513d3 abstractC0513d3, Ko ko, AaYbLdHgwGPDjt aaYbLdHgwGPDjt, L4 l4) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        int i22;
        Field fieldM20833x30d4d93a;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldM20833x30d4d93a2;
        int i26;
        Object obj2;
        Field fieldM20833x30d4d93a3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        String strM17574oBRSAaY = c0226Ge.m17574oBRSAaY();
        int length = strM17574oBRSAaY.length();
        char c = 55296;
        if (strM17574oBRSAaY.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (strM17574oBRSAaY.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = strM17574oBRSAaY.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = strM17574oBRSAaY.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            iCharAt = 0;
            i3 = 0;
            i7 = 0;
            i2 = 0;
            i6 = 0;
            iArr = f19585OXoBRSAaYbL;
            i5 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = strM17574oBRSAaY.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt8 = strM17574oBRSAaY.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt4 = strM17574oBRSAaY.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = strM17574oBRSAaY.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt5 = strM17574oBRSAaY.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = strM17574oBRSAaY.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt6 = strM17574oBRSAaY.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = strM17574oBRSAaY.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = strM17574oBRSAaY.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = strM17574oBRSAaY.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt7 = strM17574oBRSAaY.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = strM17574oBRSAaY.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strM17574oBRSAaY.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = strM17574oBRSAaY.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strM17574oBRSAaY.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt = strM17574oBRSAaY.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i2 = (iCharAt3 * 2) + iCharAt4;
            int i59 = iCharAt7;
            i3 = iCharAt5;
            i4 = i59;
            i5 = iCharAt3;
            iArr = iArr2;
            i6 = iCharAt9;
            i32 = i56;
            i7 = iCharAt6;
        }
        Unsafe unsafe = f19584DjtfZsNJMl;
        Object[] objArrM17571RSAaYb = c0226Ge.m17571RSAaYb();
        Class<?> cls = c0226Ge.mo17570EcrQTnpuWeUzy().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i60 = i6 + i4;
        int i61 = i60;
        int i62 = i6;
        int i63 = 0;
        int i64 = 0;
        while (i32 < length) {
            int i65 = i32 + 1;
            int iCharAt10 = strM17574oBRSAaY.charAt(i32);
            if (iCharAt10 >= c) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i29 = i67 + 1;
                    cCharAt12 = strM17574oBRSAaY.charAt(i67);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i29;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i16 = i29;
            } else {
                i16 = i65;
            }
            int i69 = i16 + 1;
            int iCharAt11 = strM17574oBRSAaY.charAt(i16);
            if (iCharAt11 >= c) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i28 = i71 + 1;
                    cCharAt11 = strM17574oBRSAaY.charAt(i71);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i28;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i17 = i28;
            } else {
                i17 = i69;
            }
            int i73 = iCharAt11 & 255;
            int i74 = length;
            if ((iCharAt11 & Segment.SHARE_MINIMUM) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int[] iArr4 = iArr3;
            if (i73 >= 51) {
                int i75 = i17 + 1;
                int iCharAt12 = strM17574oBRSAaY.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = 13;
                    while (true) {
                        i27 = i75 + 1;
                        cCharAt10 = strM17574oBRSAaY.charAt(i75);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i76 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i75 = i27;
                        c2 = 55296;
                    }
                    iCharAt12 = i76 | (cCharAt10 << i77);
                    i75 = i27;
                }
                int i78 = i73 - 51;
                int i79 = i75;
                if (i78 == 9 || i78 == 17) {
                    i24 = i2 + 1;
                    objArr[((i64 / 3) * 2) + 1] = objArrM17571RSAaYb[i2];
                } else {
                    if (i78 == 12 && (c0226Ge.mo17572ixm().equals(EnumC0281Nd.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i24 = i2 + 1;
                        objArr[((i64 / 3) * 2) + 1] = objArrM17571RSAaYb[i2];
                    }
                    i25 = iCharAt12 * 2;
                    obj = objArrM17571RSAaYb[i25];
                    if (obj instanceof Field) {
                        fieldM20833x30d4d93a2 = (Field) obj;
                    } else {
                        fieldM20833x30d4d93a2 = m20833x30d4d93a(cls, (String) obj);
                        objArrM17571RSAaYb[i25] = fieldM20833x30d4d93a2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a2);
                    i26 = i25 + 1;
                    obj2 = objArrM17571RSAaYb[i26];
                    if (obj2 instanceof Field) {
                        fieldM20833x30d4d93a3 = (Field) obj2;
                    } else {
                        fieldM20833x30d4d93a3 = m20833x30d4d93a(cls, (String) obj2);
                        objArrM17571RSAaYb[i26] = fieldM20833x30d4d93a3;
                    }
                    strM17574oBRSAaY = strM17574oBRSAaY;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a3);
                    i22 = iObjectFieldOffset4;
                    i21 = 0;
                    i18 = iCharAt10;
                    i32 = i79;
                }
                i2 = i24;
                i25 = iCharAt12 * 2;
                obj = objArrM17571RSAaYb[i25];
                if (obj instanceof Field) {
                    fieldM20833x30d4d93a2 = (Field) obj;
                } else {
                    fieldM20833x30d4d93a2 = m20833x30d4d93a(cls, (String) obj);
                    objArrM17571RSAaYb[i25] = fieldM20833x30d4d93a2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a2);
                i26 = i25 + 1;
                obj2 = objArrM17571RSAaYb[i26];
                if (obj2 instanceof Field) {
                    fieldM20833x30d4d93a3 = (Field) obj2;
                } else {
                    fieldM20833x30d4d93a3 = m20833x30d4d93a(cls, (String) obj2);
                    objArrM17571RSAaYb[i26] = fieldM20833x30d4d93a3;
                }
                strM17574oBRSAaY = strM17574oBRSAaY;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a3);
                i22 = iObjectFieldOffset5;
                i21 = 0;
                i18 = iCharAt10;
                i32 = i79;
            } else {
                int i80 = i2 + 1;
                Field fieldM20833x30d4d93a4 = m20833x30d4d93a(cls, (String) objArrM17571RSAaYb[i2]);
                if (i73 == 9 || i73 == 17) {
                    i18 = iCharAt10;
                    objArr[((i64 / 3) * 2) + 1] = fieldM20833x30d4d93a4.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i18 = iCharAt10;
                        i23 = i2 + 2;
                        objArr[((i64 / 3) * 2) + 1] = objArrM17571RSAaYb[i80];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i18 = iCharAt10;
                        if (c0226Ge.mo17572ixm() == EnumC0281Nd.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i23 = i2 + 2;
                            objArr[((i64 / 3) * 2) + 1] = objArrM17571RSAaYb[i80];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a4);
                        if ((iCharAt11 & Buffer.SEGMENTING_THRESHOLD) != 0 || i73 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        } else {
                            int i81 = i17 + 1;
                            int iCharAt13 = strM17574oBRSAaY.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i82 = iCharAt13 & 8191;
                                int i83 = 13;
                                while (true) {
                                    i20 = i81 + 1;
                                    cCharAt9 = strM17574oBRSAaY.charAt(i81);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i82 |= (cCharAt9 & 8191) << i83;
                                    i83 += 13;
                                    i81 = i20;
                                }
                                iCharAt13 = i82 | (cCharAt9 << i83);
                            } else {
                                i20 = i81;
                            }
                            int i84 = (i5 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM17571RSAaYb[i84];
                            if (obj3 instanceof Field) {
                                fieldM20833x30d4d93a = (Field) obj3;
                            } else {
                                fieldM20833x30d4d93a = m20833x30d4d93a(cls, (String) obj3);
                                objArrM17571RSAaYb[i84] = fieldM20833x30d4d93a;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a);
                            i21 = iCharAt13 % 32;
                        }
                        int i85 = iObjectFieldOffset2;
                        if (i73 >= 18 && i73 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        iObjectFieldOffset3 = i85;
                        i22 = iObjectFieldOffset;
                        i2 = i19;
                        i32 = i20;
                    } else {
                        if (i73 == 50) {
                            int i86 = i62 + 1;
                            iArr[i62] = i64;
                            int i87 = (i64 / 3) * 2;
                            int i88 = i2 + 2;
                            objArr[i87] = objArrM17571RSAaYb[i80];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i2 + 3;
                                objArr[i87 + 1] = objArrM17571RSAaYb[i88];
                                i18 = iCharAt10;
                                i62 = i86;
                            } else {
                                i19 = i88;
                                i62 = i86;
                                i18 = iCharAt10;
                            }
                        } else {
                            i18 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a4);
                        if ((iCharAt11 & Buffer.SEGMENTING_THRESHOLD) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        }
                        int i89 = iObjectFieldOffset2;
                        if (i73 >= 18) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        iObjectFieldOffset3 = i89;
                        i22 = iObjectFieldOffset;
                        i2 = i19;
                        i32 = i20;
                    }
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a4);
                    if ((iCharAt11 & Buffer.SEGMENTING_THRESHOLD) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    }
                    int i810 = iObjectFieldOffset2;
                    if (i73 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    iObjectFieldOffset3 = i810;
                    i22 = iObjectFieldOffset;
                    i2 = i19;
                    i32 = i20;
                }
                i19 = i80;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM20833x30d4d93a4);
                if ((iCharAt11 & Buffer.SEGMENTING_THRESHOLD) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i17;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i17;
                    i21 = 0;
                }
                int i811 = iObjectFieldOffset2;
                if (i73 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                iObjectFieldOffset3 = i811;
                i22 = iObjectFieldOffset;
                i2 = i19;
                i32 = i20;
            }
            int i90 = i64 + 1;
            iArr4[i64] = i18;
            int i91 = i64 + 2;
            int i92 = iObjectFieldOffset3;
            iArr4[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? BRSAaYbLdHgw.MUTABLE_FLAG_MASK : 0) | (i73 << 20) | i22;
            i64 += 3;
            iArr4[i91] = (i21 << 20) | i92;
            length = i74;
            iArr3 = iArr4;
            strM17574oBRSAaY = strM17574oBRSAaY;
            c = 55296;
        }
        return new C0965n8(iArr3, objArr, i3, i7, c0226Ge.mo17570EcrQTnpuWeUzy(), c0226Ge.mo17572ixm(), false, iArr, i6, i60, interfaceC1146r9, abstractC0513d3, ko, aaYbLdHgwGPDjt, l4);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static C0965n8 m20841YbLdHgwGPDjtfZsN(Class cls, InterfaceC0742i8 interfaceC0742i8, InterfaceC1146r9 interfaceC1146r9, AbstractC0513d3 abstractC0513d3, Ko ko, AaYbLdHgwGPDjt aaYbLdHgwGPDjt, L4 l4) {
        if (interfaceC0742i8 instanceof C0226Ge) {
            return m20840x6428a58a((C0226Ge) interfaceC0742i8, interfaceC1146r9, abstractC0513d3, ko, aaYbLdHgwGPDjt, l4);
        }
        AbstractC2092ixm.m24710zyhKqkFVOX(interfaceC0742i8);
        return m20848Cixm(null, interfaceC1146r9, abstractC0513d3, ko, aaYbLdHgwGPDjt, l4);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static double m20842RSAaYbLdHgwGP(Object obj, long j) {
        return Uo.m19101VOXoBRSAa(obj, j);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m20843qkFVOXoB(Object obj) {
        if (m20837ZsNJMlCixm(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static boolean m20844EcrQTnpuWeUz(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static float m20845YbLdHgwG(Object obj, long j) {
        return ((Float) Uo.m19108ZsNJMlCixm(obj, j)).floatValue();
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static int m20846sNJMlC(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m20847LdHgwGPDjtfZsNJM(Object obj, int i, InterfaceC0346Vg interfaceC0346Vg) {
        return interfaceC0346Vg.mo19231RSAaYb(Uo.m19108ZsNJMlCixm(obj, m20850Cixm(i)));
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static C0965n8 m20848Cixm(Sk sk, InterfaceC1146r9 interfaceC1146r9, AbstractC0513d3 abstractC0513d3, Ko ko, AaYbLdHgwGPDjt aaYbLdHgwGPDjt, L4 l4) {
        throw null;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m20849jtfZsNJMlC(int i) {
        return (i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static long m20850Cixm(int i) {
        return i & 1048575;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static double m20851tfZsNJMlCixm(Object obj, long j) {
        return ((Double) Uo.m19108ZsNJMlCixm(obj, j)).doubleValue();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m20852hKqkFVOX(Object obj, long j) {
        return Uo.m19125LdHgwGPDjtfZsNJM(obj, j);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo19230EcrQTnpuWeUzy(Object obj, InterfaceC0258Ke interfaceC0258Ke, C1927fZsNJM c1927fZsNJM) throws Throwable {
        c1927fZsNJM.getClass();
        m20843qkFVOXoB(obj);
        m20873OXoBRSAa(this.f19592RSAaYbLdHgwGP, this.f19590EcrQTnpuWeU, obj, interfaceC0258Ke, c1927fZsNJM);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m20853yhKqkFVOX(int i, Object obj, InterfaceC0769is interfaceC0769is) {
        if (obj instanceof String) {
            interfaceC0769is.mo20523qkFVOXoB(i, (String) obj);
        } else {
            interfaceC0769is.mo20522RSAaYbLdHgwGP(i, (EcrQTnpuWeUzyhK) obj);
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final int m20854RSAaYbLdHg(int i, int i2) {
        if (i < this.f19594ixm || i > this.f19588RSAaYb) {
            return -1;
        }
        return m20878xm(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m20855yhKqkFVOXoB(Object obj, InterfaceC0769is interfaceC0769is) {
        Iterator itM25915EcrQTnpuWeUzy;
        Map.Entry entry;
        m20892bLdHgwGPDjtfZs(this.f19592RSAaYbLdHgwGP, obj, interfaceC0769is);
        if (this.f19599jtfZsNJMlC) {
            AbstractC2504fZsNJMlCix abstractC2504fZsNJMlCixMo24840ixm = this.f19590EcrQTnpuWeU.mo24840ixm(obj);
            if (abstractC2504fZsNJMlCixMo24840ixm.m25923jtfZsNJMlC()) {
                itM25915EcrQTnpuWeUzy = null;
                entry = null;
            } else {
                itM25915EcrQTnpuWeUzy = abstractC2504fZsNJMlCixMo24840ixm.m25915EcrQTnpuWeUzy();
                entry = (Map.Entry) itM25915EcrQTnpuWeUzy.next();
            }
        } else {
            itM25915EcrQTnpuWeUzy = null;
            entry = null;
        }
        for (int length = this.f19596zyhKqkFVOX.length - 3; length >= 0; length -= 3) {
            int iM20875HgwGPDjtf = m20875HgwGPDjtf(length);
            int iM20885ixm = m20885ixm(length);
            while (entry != null && this.f19590EcrQTnpuWeU.mo24842zyhKqkFVOX(entry) > iM20885ixm) {
                this.f19590EcrQTnpuWeU.mo24838fZsNJMl(interfaceC0769is, entry);
                entry = itM25915EcrQTnpuWeUzy.hasNext() ? (Map.Entry) itM25915EcrQTnpuWeUzy.next() : null;
            }
            switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
                case 0:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20540oBRSAaY(iM20885ixm, m20842RSAaYbLdHgwGP(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 1:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20515zyhKqkFVO(iM20885ixm, m20839DjtfZsNJMl(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 2:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20539zyhKqkFVOX(iM20885ixm, m20836eUzyhK(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 3:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20533zyhKq(iM20885ixm, m20836eUzyhK(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 4:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20536xm(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 5:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20510lCixm(iM20885ixm, m20836eUzyhK(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 6:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20505RSAaYb(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 7:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20538OXoBRSAaYbL(iM20885ixm, m20831DjtfZs(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 8:
                    if (m20867VOXoBRSAa(obj, length)) {
                        m20853yhKqkFVOX(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is);
                    }
                    break;
                case 9:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20521OXoBRSAa(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), m20888xm(length));
                    }
                    break;
                case 10:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20522RSAaYbLdHgwGP(iM20885ixm, (EcrQTnpuWeUzyhK) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 11:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20502EcrQTnpuWeUzy(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 12:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20524Cixm(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 13:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20520DjtfZsNJMl(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 14:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20542hKqkFVOX(iM20885ixm, m20836eUzyhK(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 15:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20509OXoBRS(iM20885ixm, m20852hKqkFVOX(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 16:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20541jtfZsNJMlC(iM20885ixm, m20836eUzyhK(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 17:
                    if (m20867VOXoBRSAa(obj, length)) {
                        interfaceC0769is.mo20516lCixm(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), m20888xm(length));
                    }
                    break;
                case 18:
                    AbstractC0579eh.m20181xb13f1487(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 19:
                    AbstractC0579eh.m20199YbLdHgwGPDjtfZsN(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 20:
                    AbstractC0579eh.m20215ixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 21:
                    AbstractC0579eh.m20214MlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 22:
                    AbstractC0579eh.m20197x6428a58a(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 23:
                    AbstractC0579eh.m20185zyhKq(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 24:
                    AbstractC0579eh.m20203sNJMlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 25:
                    AbstractC0579eh.m20209YbLdHgw(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 26:
                    AbstractC0579eh.m20179(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is);
                    break;
                case 27:
                    AbstractC0579eh.m20227Cixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, m20888xm(length));
                    break;
                case 28:
                    AbstractC0579eh.m20183OXoBRS(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is);
                    break;
                case 29:
                    AbstractC0579eh.m20201Cixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 30:
                    AbstractC0579eh.m20224VOXoBRSAaYb(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 31:
                    AbstractC0579eh.m20188LdHgwGPDjtfZ(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 32:
                    AbstractC0579eh.m20228tfZsNJMlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 33:
                    AbstractC0579eh.m20208YbLdHgwG(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 34:
                    AbstractC0579eh.m20175vIEcrQTnpuWeU(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, false);
                    break;
                case 35:
                    AbstractC0579eh.m20181xb13f1487(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 36:
                    AbstractC0579eh.m20199YbLdHgwGPDjtfZsN(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 37:
                    AbstractC0579eh.m20215ixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 38:
                    AbstractC0579eh.m20214MlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 39:
                    AbstractC0579eh.m20197x6428a58a(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 40:
                    AbstractC0579eh.m20185zyhKq(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 41:
                    AbstractC0579eh.m20203sNJMlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 42:
                    AbstractC0579eh.m20209YbLdHgw(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 43:
                    AbstractC0579eh.m20201Cixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 44:
                    AbstractC0579eh.m20224VOXoBRSAaYb(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 45:
                    AbstractC0579eh.m20188LdHgwGPDjtfZ(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 46:
                    AbstractC0579eh.m20228tfZsNJMlCixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 47:
                    AbstractC0579eh.m20208YbLdHgwG(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 48:
                    AbstractC0579eh.m20175vIEcrQTnpuWeU(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, true);
                    break;
                case 49:
                    AbstractC0579eh.m20225Cixm(m20885ixm(length), (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is, m20888xm(length));
                    break;
                case 50:
                    m20891Cixm(interfaceC0769is, iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), length);
                    break;
                case 51:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20540oBRSAaY(iM20885ixm, m20851tfZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 52:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20515zyhKqkFVO(iM20885ixm, m20845YbLdHgwG(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 53:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20539zyhKqkFVOX(iM20885ixm, m20832(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 54:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20533zyhKq(iM20885ixm, m20832(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 55:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20536xm(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 56:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20510lCixm(iM20885ixm, m20832(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 57:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20505RSAaYb(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 58:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20538OXoBRSAaYbL(iM20885ixm, m20834LdHgwGPDjtfZ(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 59:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        m20853yhKqkFVOX(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), interfaceC0769is);
                    }
                    break;
                case 60:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20521OXoBRSAa(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), m20888xm(length));
                    }
                    break;
                case 61:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20522RSAaYbLdHgwGP(iM20885ixm, (EcrQTnpuWeUzyhK) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 62:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20502EcrQTnpuWeUzy(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 63:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20524Cixm(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 64:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20520DjtfZsNJMl(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 65:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20542hKqkFVOX(iM20885ixm, m20832(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 66:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20509OXoBRS(iM20885ixm, m20830vIEcrQTnpuWeU(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 67:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20541jtfZsNJMlC(iM20885ixm, m20832(obj, m20850Cixm(iM20875HgwGPDjtf)));
                    }
                    break;
                case 68:
                    if (m20877Cixm(obj, iM20885ixm, length)) {
                        interfaceC0769is.mo20516lCixm(iM20885ixm, Uo.m19108ZsNJMlCixm(obj, m20850Cixm(iM20875HgwGPDjtf)), m20888xm(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f19590EcrQTnpuWeU.mo24838fZsNJMl(interfaceC0769is, entry);
            entry = itM25915EcrQTnpuWeUzy.hasNext() ? (Map.Entry) itM25915EcrQTnpuWeUzy.next() : null;
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void m20856hKqkFVOXoB(Object obj, int i, InterfaceC0258Ke interfaceC0258Ke) {
        if (m20844EcrQTnpuWeUz(i)) {
            Uo.m19126ixm(obj, m20850Cixm(i), interfaceC0258Ke.mo17908OXoBRS());
        } else if (this.f19600qkFVOXoBRSAaY) {
            Uo.m19126ixm(obj, m20850Cixm(i), interfaceC0258Ke.mo17912RSAaY());
        } else {
            Uo.m19126ixm(obj, m20850Cixm(i), interfaceC0258Ke.mo17903lCixm());
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m20857fZsNJMlCixm(Object obj, int i, int i2, Object obj2) {
        f19584DjtfZsNJMl.putObject(obj, m20850Cixm(m20875HgwGPDjtf(i2)), obj2);
        m20896oBRSAaYb(obj, i, i2);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m20858lCixm(Object obj, int i, int i2) {
        if (this.f19601zyhKqkFVOX.mo18002puWeUzyhK(Uo.m19108ZsNJMlCixm(obj, m20850Cixm(i))).isEmpty()) {
            return true;
        }
        this.f19601zyhKqkFVOX.mo18001ixm(m20871lCixm(i2));
        throw null;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m20859EcrQTnpuW(Object obj, int i, InterfaceC0258Ke interfaceC0258Ke, InterfaceC0346Vg interfaceC0346Vg, C1927fZsNJM c1927fZsNJM) {
        interfaceC0258Ke.mo17918sNJMlCixm(this.f19598zyhKq.mo19979oBRSAaY(obj, m20850Cixm(i)), interfaceC0346Vg, c1927fZsNJM);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo19231RSAaYb(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.f19597YbLdHgwGPDjtfZsN) {
            int i6 = this.f19589fZsNJMl[i4];
            int iM20885ixm = m20885ixm(i6);
            int iM20875HgwGPDjtf = m20875HgwGPDjtf(i6);
            int i7 = this.f19596zyhKqkFVOX[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = f19584DjtfZsNJMl.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            Object obj2 = obj;
            if (m20835XoBRSAaYbLdHgw(iM20875HgwGPDjtf) && !m20868RSAaY(obj2, i6, i, i2, i9)) {
                return false;
            }
            int iM20846sNJMlC = m20846sNJMlC(iM20875HgwGPDjtf);
            if (iM20846sNJMlC == 9 || iM20846sNJMlC == 17) {
                if (m20868RSAaY(obj2, i6, i, i2, i9) && !m20847LdHgwGPDjtfZsNJM(obj2, iM20875HgwGPDjtf, m20888xm(i6))) {
                    return false;
                }
            } else if (iM20846sNJMlC == 27) {
                if (!m20869zyhKqkFVO(obj2, iM20875HgwGPDjtf, i6)) {
                    return false;
                }
            } else if (iM20846sNJMlC == 60 || iM20846sNJMlC == 68) {
                if (m20877Cixm(obj2, iM20885ixm, i6) && !m20847LdHgwGPDjtfZsNJM(obj2, iM20875HgwGPDjtf, m20888xm(i6))) {
                    return false;
                }
            } else if (iM20846sNJMlC != 49) {
                if (iM20846sNJMlC == 50 && !m20858lCixm(obj2, iM20875HgwGPDjtf, i6)) {
                    return false;
                }
            } else if (!m20869zyhKqkFVO(obj2, iM20875HgwGPDjtf, i6)) {
                return false;
            }
            i4++;
            obj = obj2;
            i3 = i;
            i5 = i2;
        }
        return !this.f19599jtfZsNJMlC || this.f19590EcrQTnpuWeU.mo24840ixm(obj).m25924qkFVOXoBRSAaY();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo19232fZsNJMl(Object obj) {
        int i;
        int iM17742jtfZsNJMlC;
        int length = this.f19596zyhKqkFVOX.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iM20875HgwGPDjtf = m20875HgwGPDjtf(i3);
            int iM20885ixm = m20885ixm(i3);
            long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
            int iHashCode = 37;
            switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
                case 0:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Double.doubleToLongBits(Uo.m19101VOXoBRSAa(obj, jM20850Cixm)));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 1:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Float.floatToIntBits(Uo.m19103RSAaY(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 2:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Uo.m19105zyhKqkFVO(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 3:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Uo.m19105zyhKqkFVO(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 4:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 5:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Uo.m19105zyhKqkFVO(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 6:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 7:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17739ixm(Uo.m19118ixm(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 8:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = ((String) Uo.m19108ZsNJMlCixm(obj, jM20850Cixm)).hashCode();
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 9:
                    Object objM19108ZsNJMlCixm = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm);
                    if (objM19108ZsNJMlCixm != null) {
                        iHashCode = objM19108ZsNJMlCixm.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 11:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 12:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 13:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 14:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Uo.m19105zyhKqkFVO(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 15:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm);
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 16:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Uo.m19105zyhKqkFVO(obj, jM20850Cixm));
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 17:
                    Object objM19108ZsNJMlCixm2 = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm);
                    if (objM19108ZsNJMlCixm2 != null) {
                        iHashCode = objM19108ZsNJMlCixm2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 50:
                    i = i2 * 53;
                    iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                    i2 = i + iM17742jtfZsNJMlC;
                    break;
                case 51:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(Double.doubleToLongBits(m20851tfZsNJMlCixm(obj, jM20850Cixm)));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 52:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = Float.floatToIntBits(m20845YbLdHgwG(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 53:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(m20832(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 54:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(m20832(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 55:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 56:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(m20832(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 57:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 58:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17739ixm(m20834LdHgwGPDjtfZ(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 59:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = ((String) Uo.m19108ZsNJMlCixm(obj, jM20850Cixm)).hashCode();
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 60:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 61:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 62:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 63:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 64:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 65:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(m20832(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 66:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = m20830vIEcrQTnpuWeU(obj, jM20850Cixm);
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 67:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = J.m17742jtfZsNJMlC(m20832(obj, jM20850Cixm));
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
                case 68:
                    if (m20877Cixm(obj, iM20885ixm, i3)) {
                        i = i2 * 53;
                        iM17742jtfZsNJMlC = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm).hashCode();
                        i2 = i + iM17742jtfZsNJMlC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.f19592RSAaYbLdHgwGP.mo17970qkFVOXoBRSAaY(obj).hashCode();
        return this.f19599jtfZsNJMlC ? (iHashCode2 * 53) + this.f19590EcrQTnpuWeU.mo24840ixm(obj).hashCode() : iHashCode2;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m20860xb13f1487(Object obj, Object obj2, int i) {
        int iM20885ixm = m20885ixm(i);
        if (m20877Cixm(obj2, iM20885ixm, i)) {
            long jM20850Cixm = m20850Cixm(m20875HgwGPDjtf(i));
            Unsafe unsafe = f19584DjtfZsNJMl;
            Object object = unsafe.getObject(obj2, jM20850Cixm);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m20885ixm(i) + " is present but null: " + obj2);
            }
            InterfaceC0346Vg interfaceC0346VgM20888xm = m20888xm(i);
            if (!m20877Cixm(obj, iM20885ixm, i)) {
                if (m20837ZsNJMlCixm(object)) {
                    Object objMo19233lCixm = interfaceC0346VgM20888xm.mo19233lCixm();
                    interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm, object);
                    unsafe.putObject(obj, jM20850Cixm, objMo19233lCixm);
                } else {
                    unsafe.putObject(obj, jM20850Cixm, object);
                }
                m20896oBRSAaYb(obj, iM20885ixm, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM20850Cixm);
            if (!m20837ZsNJMlCixm(object2)) {
                Object objMo19233lCixm2 = interfaceC0346VgM20888xm.mo19233lCixm();
                interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm2, object2);
                unsafe.putObject(obj, jM20850Cixm, objMo19233lCixm2);
                object2 = objMo19233lCixm2;
            }
            interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(object2, object);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m20861EcrQTnpuWeU(Object obj, Object obj2, int i) {
        int iM20875HgwGPDjtf = m20875HgwGPDjtf(i);
        long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
        switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
            case 0:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Double.doubleToLongBits(Uo.m19101VOXoBRSAa(obj, jM20850Cixm)) == Double.doubleToLongBits(Uo.m19101VOXoBRSAa(obj2, jM20850Cixm));
            case 1:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Float.floatToIntBits(Uo.m19103RSAaY(obj, jM20850Cixm)) == Float.floatToIntBits(Uo.m19103RSAaY(obj2, jM20850Cixm));
            case 2:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19105zyhKqkFVO(obj, jM20850Cixm) == Uo.m19105zyhKqkFVO(obj2, jM20850Cixm);
            case 3:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19105zyhKqkFVO(obj, jM20850Cixm) == Uo.m19105zyhKqkFVO(obj2, jM20850Cixm);
            case 4:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 5:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19105zyhKqkFVO(obj, jM20850Cixm) == Uo.m19105zyhKqkFVO(obj2, jM20850Cixm);
            case 6:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 7:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19118ixm(obj, jM20850Cixm) == Uo.m19118ixm(obj2, jM20850Cixm);
            case 8:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 9:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 10:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 11:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 12:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 13:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 14:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19105zyhKqkFVO(obj, jM20850Cixm) == Uo.m19105zyhKqkFVO(obj2, jM20850Cixm);
            case 15:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm);
            case 16:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && Uo.m19105zyhKqkFVO(obj, jM20850Cixm) == Uo.m19105zyhKqkFVO(obj2, jM20850Cixm);
            case 17:
                return m20883YbLdHgwGPDjtfZsN(obj, obj2, i) && AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 50:
                return AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return m20866EcrQTnpuWeU(obj, obj2, i) && AbstractC0579eh.m20204Cixm(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm), Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final int m20862Cixm(int i) {
        if (i < this.f19594ixm || i > this.f19588RSAaYb) {
            return -1;
        }
        return m20878xm(i, 0);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m20863OXoBRS(Object obj, Object obj2, int i) {
        if (m20867VOXoBRSAa(obj2, i)) {
            long jM20850Cixm = m20850Cixm(m20875HgwGPDjtf(i));
            Unsafe unsafe = f19584DjtfZsNJMl;
            Object object = unsafe.getObject(obj2, jM20850Cixm);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m20885ixm(i) + " is present but null: " + obj2);
            }
            InterfaceC0346Vg interfaceC0346VgM20888xm = m20888xm(i);
            if (!m20867VOXoBRSAa(obj, i)) {
                if (m20837ZsNJMlCixm(object)) {
                    Object objMo19233lCixm = interfaceC0346VgM20888xm.mo19233lCixm();
                    interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm, object);
                    unsafe.putObject(obj, jM20850Cixm, objMo19233lCixm);
                } else {
                    unsafe.putObject(obj, jM20850Cixm, object);
                }
                m20864AaYbLdH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM20850Cixm);
            if (!m20837ZsNJMlCixm(object2)) {
                Object objMo19233lCixm2 = interfaceC0346VgM20888xm.mo19233lCixm();
                interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm2, object2);
                unsafe.putObject(obj, jM20850Cixm, objMo19233lCixm2);
                object2 = objMo19233lCixm2;
            }
            interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(object2, object);
        }
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Object mo19233lCixm() {
        return this.f19593qkFVOXoB.mo21301zyhKqkFVOX(this.f19602oBRSAaY);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m20864AaYbLdH(Object obj, int i) {
        int iM20870kFVOXoBRSAaY = m20870kFVOXoBRSAaY(i);
        long j = 1048575 & iM20870kFVOXoBRSAaY;
        if (j == 1048575) {
            return;
        }
        Uo.m19136Cixm(obj, j, (1 << (iM20870kFVOXoBRSAaY >>> 20)) | Uo.m19125LdHgwGPDjtfZsNJM(obj, j));
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final Object m20865zyhKq(Object obj, int i, int i2) {
        InterfaceC0346Vg interfaceC0346VgM20888xm = m20888xm(i2);
        if (!m20877Cixm(obj, i, i2)) {
            return interfaceC0346VgM20888xm.mo19233lCixm();
        }
        Object object = f19584DjtfZsNJMl.getObject(obj, m20850Cixm(m20875HgwGPDjtf(i2)));
        if (m20837ZsNJMlCixm(object)) {
            return object;
        }
        Object objMo19233lCixm = interfaceC0346VgM20888xm.mo19233lCixm();
        if (object != null) {
            interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm, object);
        }
        return objMo19233lCixm;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean m20866EcrQTnpuWeU(Object obj, Object obj2, int i) {
        long jM20870kFVOXoBRSAaY = m20870kFVOXoBRSAaY(i) & 1048575;
        return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20870kFVOXoBRSAaY) == Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20870kFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m20867VOXoBRSAa(Object obj, int i) {
        boolean zEquals;
        int iM20870kFVOXoBRSAaY = m20870kFVOXoBRSAaY(i);
        long j = 1048575 & iM20870kFVOXoBRSAaY;
        if (j != 1048575) {
            return (Uo.m19125LdHgwGPDjtfZsNJM(obj, j) & (1 << (iM20870kFVOXoBRSAaY >>> 20))) != 0;
        }
        int iM20875HgwGPDjtf = m20875HgwGPDjtf(i);
        long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
        switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
            case 0:
                return Double.doubleToRawLongBits(Uo.m19101VOXoBRSAa(obj, jM20850Cixm)) != 0;
            case 1:
                return Float.floatToRawIntBits(Uo.m19103RSAaY(obj, jM20850Cixm)) != 0;
            case 2:
                return Uo.m19105zyhKqkFVO(obj, jM20850Cixm) != 0;
            case 3:
                return Uo.m19105zyhKqkFVO(obj, jM20850Cixm) != 0;
            case 4:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 5:
                return Uo.m19105zyhKqkFVO(obj, jM20850Cixm) != 0;
            case 6:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 7:
                return Uo.m19118ixm(obj, jM20850Cixm);
            case 8:
                Object objM19108ZsNJMlCixm = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm);
                if (objM19108ZsNJMlCixm instanceof String) {
                    zEquals = ((String) objM19108ZsNJMlCixm).isEmpty();
                } else {
                    if (!(objM19108ZsNJMlCixm instanceof EcrQTnpuWeUzyhK)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = EcrQTnpuWeUzyhK.f21615EcrQTnpuWeUz.equals(objM19108ZsNJMlCixm);
                }
                break;
            case 9:
                return Uo.m19108ZsNJMlCixm(obj, jM20850Cixm) != null;
            case 10:
                zEquals = EcrQTnpuWeUzyhK.f21615EcrQTnpuWeUz.equals(Uo.m19108ZsNJMlCixm(obj, jM20850Cixm));
                break;
            case 11:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 12:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 13:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 14:
                return Uo.m19105zyhKqkFVO(obj, jM20850Cixm) != 0;
            case 15:
                return Uo.m19125LdHgwGPDjtfZsNJM(obj, jM20850Cixm) != 0;
            case 16:
                return Uo.m19105zyhKqkFVO(obj, jM20850Cixm) != 0;
            case 17:
                return Uo.m19108ZsNJMlCixm(obj, jM20850Cixm) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m20868RSAaY(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m20867VOXoBRSAa(obj, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m20869zyhKqkFVO(Object obj, int i, int i2) {
        List list = (List) Uo.m19108ZsNJMlCixm(obj, m20850Cixm(i));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC0346Vg interfaceC0346VgM20888xm = m20888xm(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!interfaceC0346VgM20888xm.mo19231RSAaYb(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final int m20870kFVOXoBRSAaY(int i) {
        return this.f19596zyhKqkFVOX[i + 2];
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Object m20871lCixm(int i) {
        return this.f19586EcrQTnpuWeUzy[(i / 3) * 2];
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final int m20872SAaYbLdH(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, YbLdHgwGPDjtfZs.zyhKqkFVOX zyhkqkfvox) throws T {
        Unsafe unsafe = f19584DjtfZsNJMl;
        long j2 = this.f19596zyhKqkFVOX[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(YbLdHgwGPDjtfZs.m23248oBRSAaY(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(YbLdHgwGPDjtfZs.m23211DjtfZs(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM23229OXoBRSAa = YbLdHgwGPDjtfZs.m23229OXoBRSAa(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, Long.valueOf(zyhkqkfvox.f21337EcrQTnpuWeUzy));
                unsafe.putInt(obj, j2, i4);
                return iM23229OXoBRSAa;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iM23232Cixm = YbLdHgwGPDjtfZs.m23232Cixm(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, Integer.valueOf(zyhkqkfvox.f21340zyhKqkFVOX));
                unsafe.putInt(obj, j2, i4);
                return iM23232Cixm;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(YbLdHgwGPDjtfZs.m23214fZsNJMl(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(YbLdHgwGPDjtfZs.m23237puWeUzyhK(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM23229OXoBRSAa2 = YbLdHgwGPDjtfZs.m23229OXoBRSAa(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, Boolean.valueOf(zyhkqkfvox.f21337EcrQTnpuWeUzy != 0));
                unsafe.putInt(obj, j2, i4);
                return iM23229OXoBRSAa2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iM23232Cixm2 = YbLdHgwGPDjtfZs.m23232Cixm(bArr, i, zyhkqkfvox);
                int i13 = zyhkqkfvox.f21340zyhKqkFVOX;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !AbstractC1395wp.m21745ixm(bArr, iM23232Cixm2, iM23232Cixm2 + i13)) {
                        throw T.m18878RSAaYb();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iM23232Cixm2, i13, J.f17061EcrQTnpuWeUzy));
                    iM23232Cixm2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return iM23232Cixm2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objM20865zyhKq = m20865zyhKq(obj, i4, i8);
                int iM23215xb13f1487 = YbLdHgwGPDjtfZs.m23215xb13f1487(objM20865zyhKq, m20888xm(i8), bArr, i, i2, zyhkqkfvox);
                m20857fZsNJMlCixm(obj, i4, i8, objM20865zyhKq);
                return iM23215xb13f1487;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iM23234ixm = YbLdHgwGPDjtfZs.m23234ixm(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, zyhkqkfvox.f21339ixm);
                unsafe.putInt(obj, j2, i4);
                return iM23234ixm;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iM23232Cixm3 = YbLdHgwGPDjtfZs.m23232Cixm(bArr, i, zyhkqkfvox);
                int i14 = zyhkqkfvox.f21340zyhKqkFVOX;
                J.oBRSAaY obrsaayM20879ixm = m20879ixm(i8);
                if (obrsaayM20879ixm != null && !obrsaayM20879ixm.isInRange(i14)) {
                    m20838sNJMlCixm(obj).m18089OXoBRSAaYbL(i3, Long.valueOf(i14));
                    return iM23232Cixm3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return iM23232Cixm3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iM23232Cixm4 = YbLdHgwGPDjtfZs.m23232Cixm(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, Integer.valueOf(QTnpuWeUzyhKqkFV.m22373ixm(zyhkqkfvox.f21340zyhKqkFVOX)));
                unsafe.putInt(obj, j2, i4);
                return iM23232Cixm4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM23229OXoBRSAa3 = YbLdHgwGPDjtfZs.m23229OXoBRSAa(bArr, i, zyhkqkfvox);
                unsafe.putObject(obj, j, Long.valueOf(QTnpuWeUzyhKqkFV.m22369RSAaYb(zyhkqkfvox.f21337EcrQTnpuWeUzy)));
                unsafe.putInt(obj, j2, i4);
                return iM23229OXoBRSAa3;
            case 68:
                if (i5 == 3) {
                    Object objM20865zyhKq2 = m20865zyhKq(obj, i4, i8);
                    int iM23217OXoBRS = YbLdHgwGPDjtfZs.m23217OXoBRS(objM20865zyhKq2, m20888xm(i8), bArr, i, i2, (i3 & (-8)) | 4, zyhkqkfvox);
                    m20857fZsNJMlCixm(obj, i4, i8, objM20865zyhKq2);
                    return iM23217OXoBRS;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x0728 A[Catch: all -> 0x074c, TRY_LEAVE, TryCatch #26 {all -> 0x074c, blocks: (B:256:0x0722, B:258:0x0728), top: B:316:0x0722 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0735 A[LOOP:2: B:261:0x0731->B:263:0x0735, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:269:0x074f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0767 A[LOOP:3: B:277:0x0763->B:279:0x0767, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:289:0x078c A[LOOP:4: B:287:0x0788->B:289:0x078c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:291:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:324:0x0752 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x072e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0760 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m20873OXoBRSAa(Ko ko, AaYbLdHgwGPDjt aaYbLdHgwGPDjt, Object obj, InterfaceC0258Ke interfaceC0258Ke, C1927fZsNJM c1927fZsNJM) throws Throwable {
        Ko ko2;
        Object obj2;
        int i;
        Object objM20893zyhKqkFVOX;
        C0965n8 c0965n8;
        AaYbLdHgwGPDjt aaYbLdHgwGPDjt2;
        Object objMo24836EcrQTnpuWeUzy;
        Object obj3;
        C1927fZsNJM c1927fZsNJM2;
        int i2;
        Object objM20893zyhKqkFVOX2;
        int i3;
        C0965n8 c0965n9;
        InterfaceC0258Ke interfaceC0258Ke2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        C0965n8 c0965n10 = this;
        C1927fZsNJM c1927fZsNJM3 = c1927fZsNJM;
        Object objMo24844qkFVOXoBRSAaY = null;
        while (true) {
            try {
                int iMo17931LdHgwGPDjtfZsNJM = interfaceC0258Ke.mo17931LdHgwGPDjtfZsNJM();
                int iM20862Cixm = c0965n10.m20862Cixm(iMo17931LdHgwGPDjtfZsNJM);
                if (iM20862Cixm >= 0) {
                    ko2 = ko;
                    Object obj8 = obj;
                    C1927fZsNJM c1927fZsNJM4 = c1927fZsNJM3;
                    obj3 = objMo24844qkFVOXoBRSAaY;
                    InterfaceC0258Ke interfaceC0258Ke3 = interfaceC0258Ke;
                    try {
                        int iM20875HgwGPDjtf = c0965n10.m20875HgwGPDjtf(iM20862Cixm);
                        try {
                            switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
                                case 0:
                                    ko = ko2;
                                    Uo.m19099zyhKq(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.readDouble());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 1:
                                    ko = ko2;
                                    Uo.m19113YbLdHgwGPDjtfZsN(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.readFloat());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 2:
                                    ko = ko2;
                                    Uo.m19111x6428a58a(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17927YbLdHgw());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 3:
                                    ko = ko2;
                                    Uo.m19111x6428a58a(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17901EcrQTnpuWeUzy());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 4:
                                    ko = ko2;
                                    Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17910EcrQTnpuWeU());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 5:
                                    ko = ko2;
                                    Uo.m19111x6428a58a(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17925ixm());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 6:
                                    ko = ko2;
                                    Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17909lCixm());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 7:
                                    ko = ko2;
                                    Uo.m19112OXoBRSAa(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17905fZsNJMl());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 8:
                                    ko = ko2;
                                    c0965n10.m20856hKqkFVOXoB(obj8, iM20875HgwGPDjtf, interfaceC0258Ke3);
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 9:
                                    ko = ko2;
                                    InterfaceC0830k8 interfaceC0830k8 = (InterfaceC0830k8) c0965n10.m20876sNJMlCixm(obj8, iM20862Cixm);
                                    interfaceC0258Ke3.mo17922qkFVOXoB(interfaceC0830k8, c0965n10.m20888xm(iM20862Cixm), c1927fZsNJM4);
                                    c0965n10.m20880qkFVOXoB(obj8, iM20862Cixm, interfaceC0830k8);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 10:
                                    ko = ko2;
                                    Uo.m19126ixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17903lCixm());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 11:
                                    ko = ko2;
                                    Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17932zyhKq());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 12:
                                    ko = ko2;
                                    int iMo17924ixm = interfaceC0258Ke3.mo17924ixm();
                                    J.oBRSAaY obrsaayM20879ixm = c0965n10.m20879ixm(iM20862Cixm);
                                    if (obrsaayM20879ixm == null || obrsaayM20879ixm.isInRange(iMo17924ixm)) {
                                        Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), iMo17924ixm);
                                        c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    } else {
                                        objMo24844qkFVOXoBRSAaY = AbstractC0579eh.m20190XoBRSAaYbLdHgw(obj8, iMo17931LdHgwGPDjtfZsNJM, iMo17924ixm, obj3, ko);
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 13:
                                    ko = ko2;
                                    Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17913XoBRSAaYbLdHgw());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 14:
                                    ko = ko2;
                                    Uo.m19111x6428a58a(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17930YbLdHgwGPDjtfZsN());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 15:
                                    ko = ko2;
                                    Uo.m19136Cixm(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17933AaYbLdHgwGPDjtfZ());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 16:
                                    ko = ko2;
                                    Uo.m19111x6428a58a(obj8, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17926EcrQTnpuWeUz());
                                    c0965n10.m20864AaYbLdH(obj8, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 17:
                                    ko = ko2;
                                    InterfaceC0830k8 interfaceC0830k9 = (InterfaceC0830k8) c0965n10.m20876sNJMlCixm(obj8, iM20862Cixm);
                                    interfaceC0258Ke3.mo17942hKqkFVOX(interfaceC0830k9, c0965n10.m20888xm(iM20862Cixm), c1927fZsNJM4);
                                    c0965n10.m20880qkFVOXoB(obj8, iM20862Cixm, interfaceC0830k9);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 18:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17920OXoBRSAa(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 19:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17917ZsNJMlCixm(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 20:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17907EcrQTnpuWeU(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 21:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17902DjtfZs(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 22:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17937OXoBRSAaYbL(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 23:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17906xb13f1487(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 24:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17935xm(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 25:
                                    ko = ko2;
                                    interfaceC0258Ke3.mo17911VOXoBRSAa(c0965n10.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 26:
                                    obj2 = obj8;
                                    ko = ko2;
                                    try {
                                        c0965n10.m20897jtfZsNJMl(obj2, iM20875HgwGPDjtf, interfaceC0258Ke3);
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    } catch (T.zyhKqkFVOX unused) {
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        try {
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    try {
                                                        objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                    }
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    for (i2 = c0965n10.f19597YbLdHgwGPDjtfZsN; i2 < c0965n10.f19587DjtfZs; i2++) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko3 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko3, obj);
                                                    i3++;
                                                    ko = ko3;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            ko2 = ko;
                                        }
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 27:
                                    C0965n8 c0965n11 = c0965n10;
                                    obj2 = obj8;
                                    ko = ko2;
                                    try {
                                        c0965n10 = c0965n11;
                                        try {
                                            try {
                                                c0965n10.m20859EcrQTnpuW(obj2, iM20875HgwGPDjtf, interfaceC0258Ke3, c0965n11.m20888xm(iM20862Cixm), c1927fZsNJM);
                                                c1927fZsNJM4 = c1927fZsNJM;
                                                objMo24844qkFVOXoBRSAaY = obj3;
                                            } catch (T.zyhKqkFVOX unused2) {
                                                c1927fZsNJM4 = c1927fZsNJM;
                                                objMo24844qkFVOXoBRSAaY = obj3;
                                                if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                    ko2 = ko;
                                                    if (objMo24844qkFVOXoBRSAaY == null) {
                                                        objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                    }
                                                    if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                        objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                        while (i2 < c0965n10.f19587DjtfZs) {
                                                            objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                            ko2 = ko;
                                                        }
                                                        if (objM20893zyhKqkFVOX2 == null) {
                                                            return;
                                                        }
                                                    }
                                                    c1927fZsNJM3 = c1927fZsNJM4;
                                                    break;
                                                } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                    i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i3 < c0965n10.f19587DjtfZs) {
                                                        Ko ko4 = ko;
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko4, obj);
                                                        i3++;
                                                        ko = ko4;
                                                    }
                                                    ko2 = ko;
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                                return;
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            ko2 = ko;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                            while (i < c0965n10.f19587DjtfZs) {
                                                objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                                ko2 = ko;
                                                i++;
                                                c0965n10 = this;
                                            }
                                            if (objM20893zyhKqkFVOX != null) {
                                                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                            }
                                            throw th;
                                        }
                                    } catch (T.zyhKqkFVOX unused3) {
                                        c0965n10 = c0965n11;
                                        interfaceC0258Ke3 = interfaceC0258Ke3;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else {
                                            if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko5 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko5, obj);
                                                    i3++;
                                                    ko = ko5;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    }
                                    break;
                                case 28:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    ko = ko2;
                                    interfaceC0258Ke2.mo17916eUzyhK(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 29:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj2 = obj8;
                                    ko = ko2;
                                    try {
                                        try {
                                            interfaceC0258Ke2.mo17936qkFVOXoBRSAaY(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj2, m20850Cixm(iM20875HgwGPDjtf)));
                                            c0965n10 = c0965n9;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                        } catch (T.zyhKqkFVOX unused4) {
                                            c0965n10 = c0965n9;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            interfaceC0258Ke3 = interfaceC0258Ke2;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i2 < c0965n10.f19587DjtfZs) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko6 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko6, obj);
                                                    i3++;
                                                    ko = ko6;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        }
                                        c1927fZsNJM3 = c1927fZsNJM4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj2 = obj8;
                                    try {
                                        List listMo19979oBRSAaY = c0965n9.f19598zyhKq.mo19979oBRSAaY(obj2, m20850Cixm(iM20875HgwGPDjtf));
                                        interfaceC0258Ke2.mo17919DjtfZsNJMl(listMo19979oBRSAaY);
                                        obj4 = obj2;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        ko2 = ko;
                                        try {
                                            objMo24844qkFVOXoBRSAaY = AbstractC0579eh.m20187VOXoBRSAa(obj4, iMo17931LdHgwGPDjtfZsNJM, listMo19979oBRSAaY, c0965n9.m20879ixm(iM20862Cixm), objMo24844qkFVOXoBRSAaY, ko2);
                                            ko = ko2;
                                            c0965n10 = c0965n9;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                        } catch (T.zyhKqkFVOX unused5) {
                                            ko = ko2;
                                            obj2 = obj4;
                                            c0965n10 = c0965n9;
                                            interfaceC0258Ke3 = interfaceC0258Ke2;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i2 < c0965n10.f19587DjtfZs) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko7 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko7, obj);
                                                    i3++;
                                                    ko = ko7;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj2 = obj4;
                                            c0965n10 = c0965n9;
                                        }
                                    } catch (T.zyhKqkFVOX unused6) {
                                        ko = ko;
                                        obj3 = obj3;
                                        c0965n10 = c0965n9;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        interfaceC0258Ke3 = interfaceC0258Ke2;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko8 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko8, obj);
                                                i3++;
                                                ko = ko8;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        ko = ko;
                                        obj3 = obj3;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 31:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17904RSAaYb(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 32:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17938zyhKqkFVOX(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 33:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17929zyhKqkFVOX(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 34:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17939oBRSAaY(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 35:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17920OXoBRSAa(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 36:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17917ZsNJMlCixm(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 37:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17907EcrQTnpuWeU(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 38:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17902DjtfZs(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 39:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17937OXoBRSAaYbL(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 40:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17906xb13f1487(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 41:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17935xm(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 42:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj5 = obj3;
                                    interfaceC0258Ke2.mo17911VOXoBRSAa(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj8, m20850Cixm(iM20875HgwGPDjtf)));
                                    ko = ko;
                                    obj3 = obj5;
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 43:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj2 = obj8;
                                    obj5 = obj3;
                                    try {
                                        interfaceC0258Ke2.mo17936qkFVOXoBRSAaY(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj2, m20850Cixm(iM20875HgwGPDjtf)));
                                        ko = ko;
                                        obj3 = obj5;
                                        c0965n10 = c0965n9;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    } catch (T.zyhKqkFVOX unused7) {
                                        objMo24844qkFVOXoBRSAaY = obj5;
                                        c0965n10 = c0965n9;
                                        interfaceC0258Ke3 = interfaceC0258Ke2;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko9 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko9, obj);
                                                i3++;
                                                ko = ko9;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        objMo24844qkFVOXoBRSAaY = obj5;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 44:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj4 = obj8;
                                    try {
                                        List listMo19979oBRSAaY2 = c0965n9.f19598zyhKq.mo19979oBRSAaY(obj4, m20850Cixm(iM20875HgwGPDjtf));
                                        interfaceC0258Ke2.mo17919DjtfZsNJMl(listMo19979oBRSAaY2);
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        try {
                                            objMo24844qkFVOXoBRSAaY = AbstractC0579eh.m20187VOXoBRSAa(obj4, iMo17931LdHgwGPDjtfZsNJM, listMo19979oBRSAaY2, c0965n9.m20879ixm(iM20862Cixm), objMo24844qkFVOXoBRSAaY, ko2);
                                            ko = ko;
                                            c0965n10 = c0965n9;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                        } catch (T.zyhKqkFVOX unused8) {
                                            ko = ko;
                                            obj2 = obj4;
                                            c0965n10 = c0965n9;
                                            interfaceC0258Ke3 = interfaceC0258Ke2;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i2 < c0965n10.f19587DjtfZs) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko10 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko10, obj);
                                                    i3++;
                                                    ko = ko10;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            c0965n10 = c0965n9;
                                            ko2 = ko;
                                            i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                            while (i < c0965n10.f19587DjtfZs) {
                                                objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                                ko2 = ko;
                                                i++;
                                                c0965n10 = this;
                                            }
                                            if (objM20893zyhKqkFVOX != null) {
                                                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                            }
                                            throw th;
                                        }
                                    } catch (T.zyhKqkFVOX unused9) {
                                        obj5 = obj3;
                                        obj2 = obj4;
                                        objMo24844qkFVOXoBRSAaY = obj5;
                                        c0965n10 = c0965n9;
                                        interfaceC0258Ke3 = interfaceC0258Ke2;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko11 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko11, obj);
                                                i3++;
                                                ko = ko11;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj4;
                                        obj5 = obj3;
                                        objMo24844qkFVOXoBRSAaY = obj5;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 45:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj6 = obj8;
                                    ko = ko2;
                                    interfaceC0258Ke2.mo17904RSAaYb(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj6, m20850Cixm(iM20875HgwGPDjtf)));
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 46:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj6 = obj8;
                                    ko = ko2;
                                    interfaceC0258Ke2.mo17938zyhKqkFVOX(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj6, m20850Cixm(iM20875HgwGPDjtf)));
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 47:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj6 = obj8;
                                    ko = ko2;
                                    interfaceC0258Ke2.mo17929zyhKqkFVOX(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj6, m20850Cixm(iM20875HgwGPDjtf)));
                                    c0965n10 = c0965n9;
                                    c1927fZsNJM4 = c1927fZsNJM;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 48:
                                    c0965n9 = c0965n10;
                                    interfaceC0258Ke2 = interfaceC0258Ke3;
                                    obj6 = obj8;
                                    ko = ko2;
                                    try {
                                        interfaceC0258Ke2.mo17939oBRSAaY(c0965n9.f19598zyhKq.mo19979oBRSAaY(obj6, m20850Cixm(iM20875HgwGPDjtf)));
                                        c0965n10 = c0965n9;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    } catch (T.zyhKqkFVOX unused10) {
                                        obj2 = obj6;
                                        c0965n10 = c0965n9;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        interfaceC0258Ke3 = interfaceC0258Ke2;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko12 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko12, obj);
                                                i3++;
                                                ko = ko12;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj6;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 49:
                                    ko = ko2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            c0965n10.m20890JMlC(obj2, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke, c0965n10.m20888xm(iM20862Cixm), c1927fZsNJM);
                                            c0965n9 = c0965n10;
                                            obj6 = obj2;
                                            interfaceC0258Ke2 = interfaceC0258Ke;
                                            c0965n10 = c0965n9;
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                        } catch (T.zyhKqkFVOX unused11) {
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            interfaceC0258Ke3 = interfaceC0258Ke;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i2 < c0965n10.f19587DjtfZs) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i3 < c0965n10.f19587DjtfZs) {
                                                    Ko ko13 = ko;
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko13, obj);
                                                    i3++;
                                                    ko = ko13;
                                                }
                                                ko2 = ko;
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            c0965n9 = c0965n10;
                                            c0965n10 = c0965n9;
                                            ko2 = ko;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                            while (i < c0965n10.f19587DjtfZs) {
                                                objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                                ko2 = ko;
                                                i++;
                                                c0965n10 = this;
                                            }
                                            if (objM20893zyhKqkFVOX != null) {
                                                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                            }
                                            throw th;
                                        }
                                        c1927fZsNJM3 = c1927fZsNJM4;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        c0965n9 = c0965n10;
                                        obj6 = obj;
                                        obj2 = obj6;
                                        c0965n10 = c0965n9;
                                        ko2 = ko;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    ko = ko2;
                                    try {
                                        try {
                                            c0965n10.m20881YbLdHgw(obj8, iM20862Cixm, c0965n10.m20871lCixm(iM20862Cixm), c1927fZsNJM4, interfaceC0258Ke);
                                            c1927fZsNJM4 = c1927fZsNJM;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                        } catch (Throwable th13) {
                                            th = th13;
                                            obj2 = obj;
                                            ko2 = ko;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                            while (i < c0965n10.f19587DjtfZs) {
                                                objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                                ko2 = ko;
                                                i++;
                                                c0965n10 = this;
                                            }
                                            if (objM20893zyhKqkFVOX != null) {
                                                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                            }
                                            throw th;
                                        }
                                    } catch (T.zyhKqkFVOX unused12) {
                                        obj2 = obj;
                                        interfaceC0258Ke3 = interfaceC0258Ke;
                                        c1927fZsNJM4 = c1927fZsNJM;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko14 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko14, obj);
                                                i3++;
                                                ko = ko14;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 51:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Double.valueOf(interfaceC0258Ke3.readDouble()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 52:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Float.valueOf(interfaceC0258Ke3.readFloat()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 53:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Long.valueOf(interfaceC0258Ke3.mo17927YbLdHgw()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 54:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Long.valueOf(interfaceC0258Ke3.mo17901EcrQTnpuWeUzy()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 55:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(interfaceC0258Ke3.mo17910EcrQTnpuWeU()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 56:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Long.valueOf(interfaceC0258Ke3.mo17925ixm()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 57:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(interfaceC0258Ke3.mo17909lCixm()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 58:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Boolean.valueOf(interfaceC0258Ke3.mo17905fZsNJMl()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 59:
                                    ko = ko2;
                                    obj7 = obj8;
                                    c0965n10.m20856hKqkFVOXoB(obj7, iM20875HgwGPDjtf, interfaceC0258Ke3);
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 60:
                                    ko = ko2;
                                    obj7 = obj8;
                                    InterfaceC0830k8 interfaceC0830k10 = (InterfaceC0830k8) c0965n10.m20865zyhKq(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    interfaceC0258Ke3.mo17922qkFVOXoB(interfaceC0830k10, c0965n10.m20888xm(iM20862Cixm), c1927fZsNJM4);
                                    c0965n10.m20857fZsNJMlCixm(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm, interfaceC0830k10);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 61:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), interfaceC0258Ke3.mo17903lCixm());
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 62:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(interfaceC0258Ke3.mo17932zyhKq()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 63:
                                    ko = ko2;
                                    obj7 = obj8;
                                    int iMo17924ixm2 = interfaceC0258Ke3.mo17924ixm();
                                    J.oBRSAaY obrsaayM20879ixm2 = c0965n10.m20879ixm(iM20862Cixm);
                                    if (obrsaayM20879ixm2 != null && !obrsaayM20879ixm2.isInRange(iMo17924ixm2)) {
                                        objMo24844qkFVOXoBRSAaY = AbstractC0579eh.m20190XoBRSAaYbLdHgw(obj7, iMo17931LdHgwGPDjtfZsNJM, iMo17924ixm2, obj3, ko);
                                        c1927fZsNJM3 = c1927fZsNJM4;
                                    }
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(iMo17924ixm2));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 64:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(interfaceC0258Ke3.mo17913XoBRSAaYbLdHgw()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 65:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Long.valueOf(interfaceC0258Ke3.mo17930YbLdHgwGPDjtfZsN()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 66:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Integer.valueOf(interfaceC0258Ke3.mo17933AaYbLdHgwGPDjtfZ()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 67:
                                    ko = ko2;
                                    obj7 = obj8;
                                    Uo.m19126ixm(obj7, m20850Cixm(iM20875HgwGPDjtf), Long.valueOf(interfaceC0258Ke3.mo17926EcrQTnpuWeUz()));
                                    c0965n10.m20896oBRSAaYb(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                case 68:
                                    ko = ko2;
                                    obj7 = obj8;
                                    try {
                                        InterfaceC0830k8 interfaceC0830k11 = (InterfaceC0830k8) c0965n10.m20865zyhKq(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm);
                                        interfaceC0258Ke3.mo17942hKqkFVOX(interfaceC0830k11, c0965n10.m20888xm(iM20862Cixm), c1927fZsNJM4);
                                        c0965n10.m20857fZsNJMlCixm(obj7, iMo17931LdHgwGPDjtfZsNJM, iM20862Cixm, interfaceC0830k11);
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    } catch (T.zyhKqkFVOX unused13) {
                                        obj2 = obj7;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko15 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko15, obj);
                                                i3++;
                                                ko = ko15;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        obj2 = obj7;
                                        ko2 = ko;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    c1927fZsNJM3 = c1927fZsNJM4;
                                    break;
                                default:
                                    if (obj3 == null) {
                                        try {
                                            objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj8);
                                        } catch (T.zyhKqkFVOX unused14) {
                                            obj2 = obj8;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                            ko = ko2;
                                            if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                                ko2 = ko;
                                                if (objMo24844qkFVOXoBRSAaY == null) {
                                                    objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                                }
                                                if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i2 < c0965n10.f19587DjtfZs) {
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                        ko2 = ko;
                                                    }
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            } else {
                                                if (!interfaceC0258Ke3.mo17923Cixm()) {
                                                    i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                                    objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                    while (i3 < c0965n10.f19587DjtfZs) {
                                                        Ko ko16 = ko;
                                                        objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko16, obj);
                                                        i3++;
                                                        ko = ko16;
                                                    }
                                                    ko2 = ko;
                                                    if (objM20893zyhKqkFVOX2 == null) {
                                                        return;
                                                    }
                                                }
                                                c1927fZsNJM3 = c1927fZsNJM4;
                                                break;
                                            }
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                            return;
                                        }
                                    } else {
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                    }
                                    try {
                                        if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                            int i4 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            Object objM20893zyhKqkFVOX3 = objMo24844qkFVOXoBRSAaY;
                                            while (i4 < c0965n10.f19587DjtfZs) {
                                                Object obj9 = obj8;
                                                objM20893zyhKqkFVOX3 = c0965n10.m20893zyhKqkFVOX(obj9, c0965n10.f19589fZsNJMl[i4], objM20893zyhKqkFVOX3, ko, obj);
                                                i4++;
                                                obj8 = obj9;
                                                ko2 = ko;
                                            }
                                            Object obj10 = obj8;
                                            Ko ko17 = ko2;
                                            if (objM20893zyhKqkFVOX3 != null) {
                                                ko17.mo17961RSAaYbLdHgwGP(obj10, objM20893zyhKqkFVOX3);
                                                return;
                                            }
                                            return;
                                        }
                                        ko = ko2;
                                        obj7 = obj8;
                                        c1927fZsNJM3 = c1927fZsNJM4;
                                    } catch (T.zyhKqkFVOX unused15) {
                                        ko = ko2;
                                        obj2 = obj8;
                                        if (!ko.mo17972zyhKqkFVOX(interfaceC0258Ke3)) {
                                            ko2 = ko;
                                            if (objMo24844qkFVOXoBRSAaY == null) {
                                                objMo24844qkFVOXoBRSAaY = ko2.mo17969jtfZsNJMlC(obj2);
                                            }
                                            if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke3, 0)) {
                                                objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                                while (i2 < c0965n10.f19587DjtfZs) {
                                                    objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i2], objM20893zyhKqkFVOX2, ko, obj);
                                                    ko2 = ko;
                                                }
                                                if (objM20893zyhKqkFVOX2 == null) {
                                                    return;
                                                }
                                            }
                                            c1927fZsNJM3 = c1927fZsNJM4;
                                            break;
                                        } else if (!interfaceC0258Ke3.mo17923Cixm()) {
                                            i3 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                            objM20893zyhKqkFVOX2 = objMo24844qkFVOXoBRSAaY;
                                            while (i3 < c0965n10.f19587DjtfZs) {
                                                Ko ko18 = ko;
                                                objM20893zyhKqkFVOX2 = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i3], objM20893zyhKqkFVOX2, ko18, obj);
                                                i3++;
                                                ko = ko18;
                                            }
                                            ko2 = ko;
                                            if (objM20893zyhKqkFVOX2 == null) {
                                                return;
                                            }
                                        }
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX2);
                                        return;
                                    } catch (Throwable th15) {
                                        th = th15;
                                        ko = ko2;
                                        obj2 = obj8;
                                        ko2 = ko;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (T.zyhKqkFVOX unused16) {
                            obj2 = obj8;
                            ko = ko2;
                        } catch (Throwable th16) {
                            th = th16;
                            obj2 = obj8;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        obj2 = obj8;
                    }
                } else {
                    if (iMo17931LdHgwGPDjtfZsNJM == Integer.MAX_VALUE) {
                        int i5 = c0965n10.f19597YbLdHgwGPDjtfZsN;
                        Object objM20893zyhKqkFVOX4 = objMo24844qkFVOXoBRSAaY;
                        while (i5 < c0965n10.f19587DjtfZs) {
                            objM20893zyhKqkFVOX4 = c0965n10.m20893zyhKqkFVOX(obj, c0965n10.f19589fZsNJMl[i5], objM20893zyhKqkFVOX4, ko, obj);
                            i5++;
                            c0965n10 = c0965n10;
                        }
                        if (objM20893zyhKqkFVOX4 != null) {
                            ko.mo17961RSAaYbLdHgwGP(obj, objM20893zyhKqkFVOX4);
                        }
                        return;
                    }
                    ko2 = ko;
                    c0965n8 = c0965n10;
                    try {
                        if (c0965n8.f19599jtfZsNJMlC) {
                            aaYbLdHgwGPDjt2 = aaYbLdHgwGPDjt;
                            objMo24836EcrQTnpuWeUzy = aaYbLdHgwGPDjt2.mo24836EcrQTnpuWeUzy(c1927fZsNJM3, c0965n8.f19602oBRSAaY, iMo17931LdHgwGPDjtfZsNJM);
                        } else {
                            aaYbLdHgwGPDjt2 = aaYbLdHgwGPDjt;
                            objMo24836EcrQTnpuWeUzy = null;
                        }
                        if (objMo24836EcrQTnpuWeUzy != null) {
                            Object obj11 = objMo24844qkFVOXoBRSAaY;
                            try {
                                try {
                                    objMo24844qkFVOXoBRSAaY = aaYbLdHgwGPDjt2.mo24844qkFVOXoBRSAaY(obj, interfaceC0258Ke, objMo24836EcrQTnpuWeUzy, c1927fZsNJM3, aaYbLdHgwGPDjt.mo24837RSAaYb(obj), obj11, ko);
                                    c1927fZsNJM2 = c1927fZsNJM3;
                                    c1927fZsNJM3 = c1927fZsNJM2;
                                    c0965n10 = c0965n8;
                                } catch (Throwable th18) {
                                    th = th18;
                                    obj2 = obj;
                                    obj3 = obj11;
                                    ko2 = ko;
                                    c0965n10 = c0965n8;
                                    objMo24844qkFVOXoBRSAaY = obj3;
                                    i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                    objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                    while (i < c0965n10.f19587DjtfZs) {
                                        objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                        ko2 = ko;
                                        i++;
                                        c0965n10 = this;
                                    }
                                    if (objM20893zyhKqkFVOX != null) {
                                        ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                obj2 = obj;
                                obj3 = obj11;
                                ko2 = ko;
                            }
                        } else {
                            obj2 = obj;
                            c1927fZsNJM2 = c1927fZsNJM3;
                            obj3 = objMo24844qkFVOXoBRSAaY;
                            try {
                                if (ko2.mo17972zyhKqkFVOX(interfaceC0258Ke)) {
                                    try {
                                        if (interfaceC0258Ke.mo17923Cixm()) {
                                            c1927fZsNJM3 = c1927fZsNJM2;
                                            c0965n10 = c0965n8;
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                        } else {
                                            objMo24844qkFVOXoBRSAaY = obj3;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        c0965n10 = c0965n8;
                                        objMo24844qkFVOXoBRSAaY = obj3;
                                        i = c0965n10.f19597YbLdHgwGPDjtfZsN;
                                        objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
                                        while (i < c0965n10.f19587DjtfZs) {
                                            objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                                            ko2 = ko;
                                            i++;
                                            c0965n10 = this;
                                        }
                                        if (objM20893zyhKqkFVOX != null) {
                                            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
                                        }
                                        throw th;
                                    }
                                } else {
                                    objMo24844qkFVOXoBRSAaY = obj3 == null ? ko2.mo17969jtfZsNJMlC(obj2) : obj3;
                                    try {
                                        if (!ko2.m17962qkFVOXoB(objMo24844qkFVOXoBRSAaY, interfaceC0258Ke, 0)) {
                                        }
                                        c1927fZsNJM3 = c1927fZsNJM2;
                                        c0965n10 = c0965n8;
                                    } catch (Throwable th21) {
                                        th = th21;
                                        c0965n10 = c0965n8;
                                    }
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                c0965n10 = c0965n8;
                                objMo24844qkFVOXoBRSAaY = obj3;
                            }
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        c0965n10 = c0965n8;
                        obj2 = obj;
                    }
                }
            } catch (Throwable th24) {
                th = th24;
                ko2 = ko;
                obj2 = obj;
            }
            i = c0965n10.f19597YbLdHgwGPDjtfZsN;
            objM20893zyhKqkFVOX = objMo24844qkFVOXoBRSAaY;
            while (i < c0965n10.f19587DjtfZs) {
                objM20893zyhKqkFVOX = c0965n10.m20893zyhKqkFVOX(obj2, c0965n10.f19589fZsNJMl[i], objM20893zyhKqkFVOX, ko, obj);
                ko2 = ko;
                i++;
                c0965n10 = this;
            }
            if (objM20893zyhKqkFVOX != null) {
                ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX);
            }
            throw th;
        }
        int i6 = c0965n8.f19597YbLdHgwGPDjtfZsN;
        Object objM20893zyhKqkFVOX5 = objMo24844qkFVOXoBRSAaY;
        while (i6 < c0965n8.f19587DjtfZs) {
            C0965n8 c0965n12 = c0965n8;
            objM20893zyhKqkFVOX5 = c0965n12.m20893zyhKqkFVOX(obj2, c0965n8.f19589fZsNJMl[i6], objM20893zyhKqkFVOX5, ko, obj);
            ko2 = ko;
            i6++;
            c0965n8 = c0965n12;
        }
        if (objM20893zyhKqkFVOX5 != null) {
            ko2.mo17961RSAaYbLdHgwGP(obj2, objM20893zyhKqkFVOX5);
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final int m20874Cixm(Object obj, byte[] bArr, int i, int i2, int i3, long j, YbLdHgwGPDjtfZs.zyhKqkFVOX zyhkqkfvox) {
        Unsafe unsafe = f19584DjtfZsNJMl;
        Object objM20871lCixm = m20871lCixm(i3);
        Object object = unsafe.getObject(obj, j);
        if (this.f19601zyhKqkFVOX.mo18005qkFVOXoBRSAaY(object)) {
            Object objMo18006oBRSAaY = this.f19601zyhKqkFVOX.mo18006oBRSAaY(objM20871lCixm);
            this.f19601zyhKqkFVOX.mo18003zyhKqkFVOX(objMo18006oBRSAaY, object);
            unsafe.putObject(obj, j, objMo18006oBRSAaY);
            object = objMo18006oBRSAaY;
        }
        this.f19601zyhKqkFVOX.mo18001ixm(objM20871lCixm);
        return m20886zyhKq(bArr, i, i2, null, this.f19601zyhKqkFVOX.mo18000RSAaYb(object), zyhkqkfvox);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final int m20875HgwGPDjtf(int i) {
        return this.f19596zyhKqkFVOX[i + 1];
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final Object m20876sNJMlCixm(Object obj, int i) {
        InterfaceC0346Vg interfaceC0346VgM20888xm = m20888xm(i);
        long jM20850Cixm = m20850Cixm(m20875HgwGPDjtf(i));
        if (!m20867VOXoBRSAa(obj, i)) {
            return interfaceC0346VgM20888xm.mo19233lCixm();
        }
        Object object = f19584DjtfZsNJMl.getObject(obj, jM20850Cixm);
        if (m20837ZsNJMlCixm(object)) {
            return object;
        }
        Object objMo19233lCixm = interfaceC0346VgM20888xm.mo19233lCixm();
        if (object != null) {
            interfaceC0346VgM20888xm.mo19236zyhKqkFVOX(objMo19233lCixm, object);
        }
        return objMo19233lCixm;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m20877Cixm(Object obj, int i, int i2) {
        return Uo.m19125LdHgwGPDjtfZsNJM(obj, (long) (m20870kFVOXoBRSAaY(i2) & 1048575)) == i;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final int m20878xm(int i, int i2) {
        int length = (this.f19596zyhKqkFVOX.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iM20885ixm = m20885ixm(i4);
            if (i == iM20885ixm) {
                return i4;
            }
            if (i < iM20885ixm) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final J.oBRSAaY m20879ixm(int i) {
        return (J.oBRSAaY) this.f19586EcrQTnpuWeUzy[((i / 3) * 2) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo19234ixm(Object obj) {
        if (m20837ZsNJMlCixm(obj)) {
            if (obj instanceof BRSAaYbLdHgw) {
                BRSAaYbLdHgw bRSAaYbLdHgw = (BRSAaYbLdHgw) obj;
                bRSAaYbLdHgw.clearMemoizedSerializedSize();
                bRSAaYbLdHgw.clearMemoizedHashCode();
                bRSAaYbLdHgw.markImmutable();
            }
            int length = this.f19596zyhKqkFVOX.length;
            for (int i = 0; i < length; i += 3) {
                int iM20875HgwGPDjtf = m20875HgwGPDjtf(i);
                long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
                int iM20846sNJMlC = m20846sNJMlC(iM20875HgwGPDjtf);
                if (iM20846sNJMlC != 9) {
                    if (iM20846sNJMlC != 60 && iM20846sNJMlC != 68) {
                        switch (iM20846sNJMlC) {
                            case 17:
                                if (m20867VOXoBRSAa(obj, i)) {
                                    m20888xm(i).mo19234ixm(f19584DjtfZsNJMl.getObject(obj, jM20850Cixm));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f19598zyhKq.mo19978ixm(obj, jM20850Cixm);
                                break;
                            case 50:
                                Unsafe unsafe = f19584DjtfZsNJMl;
                                Object object = unsafe.getObject(obj, jM20850Cixm);
                                if (object != null) {
                                    unsafe.putObject(obj, jM20850Cixm, this.f19601zyhKqkFVOX.mo17999EcrQTnpuWeUzy(object));
                                }
                                break;
                        }
                    } else if (m20877Cixm(obj, m20885ixm(i), i)) {
                        m20888xm(i).mo19234ixm(f19584DjtfZsNJMl.getObject(obj, jM20850Cixm));
                    }
                } else if (m20867VOXoBRSAa(obj, i)) {
                    m20888xm(i).mo19234ixm(f19584DjtfZsNJMl.getObject(obj, jM20850Cixm));
                }
            }
            this.f19592RSAaYbLdHgwGP.mo17957fZsNJMl(obj);
            if (this.f19599jtfZsNJMlC) {
                this.f19590EcrQTnpuWeU.mo24843jtfZsNJMlC(obj);
            }
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m20880qkFVOXoB(Object obj, int i, Object obj2) {
        f19584DjtfZsNJMl.putObject(obj, m20850Cixm(m20875HgwGPDjtf(i)), obj2);
        m20864AaYbLdH(obj, i);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m20881YbLdHgw(Object obj, int i, Object obj2, C1927fZsNJM c1927fZsNJM, InterfaceC0258Ke interfaceC0258Ke) {
        long jM20850Cixm = m20850Cixm(m20875HgwGPDjtf(i));
        Object objM19108ZsNJMlCixm = Uo.m19108ZsNJMlCixm(obj, jM20850Cixm);
        if (objM19108ZsNJMlCixm == null) {
            objM19108ZsNJMlCixm = this.f19601zyhKqkFVOX.mo18006oBRSAaY(obj2);
            Uo.m19126ixm(obj, jM20850Cixm, objM19108ZsNJMlCixm);
        } else if (this.f19601zyhKqkFVOX.mo18005qkFVOXoBRSAaY(objM19108ZsNJMlCixm)) {
            Object objMo18006oBRSAaY = this.f19601zyhKqkFVOX.mo18006oBRSAaY(obj2);
            this.f19601zyhKqkFVOX.mo18003zyhKqkFVOX(objMo18006oBRSAaY, objM19108ZsNJMlCixm);
            Uo.m19126ixm(obj, jM20850Cixm, objMo18006oBRSAaY);
            objM19108ZsNJMlCixm = objMo18006oBRSAaY;
        }
        Map mapMo18000RSAaYb = this.f19601zyhKqkFVOX.mo18000RSAaYb(objM19108ZsNJMlCixm);
        this.f19601zyhKqkFVOX.mo18001ixm(obj2);
        interfaceC0258Ke.mo17928puWeUzyhK(mapMo18000RSAaYb, null, c1927fZsNJM);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v2 com.dev47apps.obsdroidcam.n8) = 
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v24 com.dev47apps.obsdroidcam.n8)
  (r0v30 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
  (r0v1 com.dev47apps.obsdroidcam.n8)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0552: PHI (r1v4 java.lang.Object) = 
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v5 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public int mo19235puWeUzyhK(Object obj) {
        int i;
        int iM23478lCixm;
        int iM23511zyhKqkFVOX;
        int iM23489sNJMlCixm;
        int iM20184lCixm;
        int iM23477OXoBRS;
        int iM23513VOXoBRSAaYb;
        C0965n8 c0965n8 = this;
        Object obj2 = obj;
        Unsafe unsafe = f19584DjtfZsNJMl;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i3 < c0965n8.f19596zyhKqkFVOX.length) {
            int iM20875HgwGPDjtf = c0965n8.m20875HgwGPDjtf(i3);
            int iM20846sNJMlC = m20846sNJMlC(iM20875HgwGPDjtf);
            int iM20885ixm = c0965n8.m20885ixm(i3);
            int i7 = c0965n8.f19596zyhKqkFVOX[i3 + 2];
            int i8 = i7 & i2;
            if (iM20846sNJMlC <= 17) {
                if (i8 != i6) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj2, i8);
                    i6 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i5;
            long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
            if (iM20846sNJMlC < EnumC2355kFVOXoB.f23196jtfZsNJMl.m25597RSAaYb() || iM20846sNJMlC > EnumC2355kFVOXoB.f23188bLdHgwGPDjtfZs.m25597RSAaYb()) {
                i8 = 0;
            }
            switch (iM20846sNJMlC) {
                case 0:
                    if (!c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23478lCixm(iM20885ixm, 0.0d);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 1:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23511zyhKqkFVOX(iM20885ixm, 0.0f);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 2:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23489sNJMlCixm(iM20885ixm, unsafe.getLong(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 3:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23495sNJMlCixm(iM20885ixm, unsafe.getLong(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 4:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23486lCixm(iM20885ixm, unsafe.getInt(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 5:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23493RSAaYbLdHgwGP(iM20885ixm, 0L);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 6:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23494qkFVOXoB(iM20885ixm, 0);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 7:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23512oBRSAaY(iM20885ixm, true);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 8:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        Object object = unsafe.getObject(obj2, jM20850Cixm);
                        iM23489sNJMlCixm = object instanceof EcrQTnpuWeUzyhK ? AbstractC1792zyhKqkFVOX.m23509qkFVOXoBRSAaY(iM20885ixm, (EcrQTnpuWeUzyhK) object) : AbstractC1792zyhKqkFVOX.m23491OXoBRSAa(iM20885ixm, (String) object);
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 9:
                    if (!c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC0579eh.m20200RSAaYbLdHgwGP(iM20885ixm, unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 10:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23509qkFVOXoBRSAaY(iM20885ixm, (EcrQTnpuWeUzyhK) unsafe.getObject(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 11:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23475xb13f1487(iM20885ixm, unsafe.getInt(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 12:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23503YbLdHgwGPDjtfZsN(iM20885ixm, unsafe.getInt(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 13:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23515jtfZsNJMlC(iM20885ixm, 0);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 14:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23511zyhKqkFVOX = AbstractC1792zyhKqkFVOX.m23473lCixm(iM20885ixm, 0L);
                        i5 = i9 + iM23511zyhKqkFVOX;
                        c0965n8 = this;
                        obj2 = obj;
                    }
                    c0965n8 = this;
                    obj2 = obj;
                    i5 = i9;
                    break;
                case 15:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23480EcrQTnpuWeU(iM20885ixm, unsafe.getInt(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 16:
                    if (c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        iM23489sNJMlCixm = AbstractC1792zyhKqkFVOX.m23484XoBRSAaYbLdHgw(iM20885ixm, unsafe.getLong(obj2, jM20850Cixm));
                        i5 = i9 + iM23489sNJMlCixm;
                        c0965n8 = this;
                    }
                    c0965n8 = this;
                    i5 = i9;
                    break;
                case 17:
                    if (!c0965n8.m20868RSAaY(obj2, i3, i6, i4, i)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23490DjtfZsNJMl(iM20885ixm, (InterfaceC0830k8) unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 18:
                    iM23478lCixm = AbstractC0579eh.m20210puWeUzyhK(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 19:
                    iM23478lCixm = AbstractC0579eh.m20218jtfZsNJMlC(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 20:
                    iM23478lCixm = AbstractC0579eh.m20202qkFVOXoB(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 21:
                    iM23478lCixm = AbstractC0579eh.m20217AaYbLdHgwGPDjtfZ(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 22:
                    iM23478lCixm = AbstractC0579eh.m20212YbLdHgwGPDjtfZsN(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 23:
                    iM23478lCixm = AbstractC0579eh.m20210puWeUzyhK(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 24:
                    iM23478lCixm = AbstractC0579eh.m20218jtfZsNJMlC(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 25:
                    iM23478lCixm = AbstractC0579eh.m20211zyhKqkFVOX(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 26:
                    iM23478lCixm = AbstractC0579eh.m20192lCixm(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm));
                    i5 = i9 + iM23478lCixm;
                    break;
                case 27:
                    iM23478lCixm = AbstractC0579eh.m20182EcrQTnpuWeU(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                    i5 = i9 + iM23478lCixm;
                    break;
                case 28:
                    iM23478lCixm = AbstractC0579eh.m20206ixm(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm));
                    i5 = i9 + iM23478lCixm;
                    break;
                case 29:
                    iM23478lCixm = AbstractC0579eh.m20219xm(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 30:
                    iM23478lCixm = AbstractC0579eh.m20178RSAaYb(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 31:
                    iM23478lCixm = AbstractC0579eh.m20218jtfZsNJMlC(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 32:
                    iM23478lCixm = AbstractC0579eh.m20210puWeUzyhK(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 33:
                    iM23478lCixm = AbstractC0579eh.m20222zyhKqkFVOX(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 34:
                    iM23478lCixm = AbstractC0579eh.m20196DjtfZsNJMl(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), false);
                    i5 = i9 + iM23478lCixm;
                    break;
                case 35:
                    iM20184lCixm = AbstractC0579eh.m20184lCixm((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 36:
                    iM20184lCixm = AbstractC0579eh.m20220qkFVOXoBRSAaY((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 37:
                    iM20184lCixm = AbstractC0579eh.m20216zyhKq((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 38:
                    iM20184lCixm = AbstractC0579eh.m20229hKqkFVOX((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 39:
                    iM20184lCixm = AbstractC0579eh.m20176DjtfZs((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 40:
                    iM20184lCixm = AbstractC0579eh.m20184lCixm((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 41:
                    iM20184lCixm = AbstractC0579eh.m20220qkFVOXoBRSAaY((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 42:
                    iM20184lCixm = AbstractC0579eh.m20174EcrQTnpuWeUzy((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 43:
                    iM20184lCixm = AbstractC0579eh.m20195sNJMlCixm((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 44:
                    iM20184lCixm = AbstractC0579eh.m20223oBRSAaY((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 45:
                    iM20184lCixm = AbstractC0579eh.m20220qkFVOXoBRSAaY((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 46:
                    iM20184lCixm = AbstractC0579eh.m20184lCixm((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 47:
                    iM20184lCixm = AbstractC0579eh.m20221OXoBRSAaYbL((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 48:
                    iM20184lCixm = AbstractC0579eh.m20205ixm((List) unsafe.getObject(obj2, jM20850Cixm));
                    if (iM20184lCixm <= 0) {
                        i5 = i9;
                    } else {
                        if (c0965n8.f19591lCixm) {
                            unsafe.putInt(obj2, i8, iM20184lCixm);
                        }
                        iM23477OXoBRS = AbstractC1792zyhKqkFVOX.m23477OXoBRS(iM20885ixm);
                        iM23513VOXoBRSAaYb = AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(iM20184lCixm);
                        i5 = i9 + iM23477OXoBRS + iM23513VOXoBRSAaYb + iM20184lCixm;
                    }
                    break;
                case 49:
                    iM23478lCixm = AbstractC0579eh.m20180fZsNJMl(iM20885ixm, (List) unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                    i5 = i9 + iM23478lCixm;
                    break;
                case 50:
                    iM23478lCixm = c0965n8.f19601zyhKqkFVOX.mo18004jtfZsNJMlC(iM20885ixm, unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20871lCixm(i3));
                    i5 = i9 + iM23478lCixm;
                    break;
                case 51:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23478lCixm(iM20885ixm, 0.0d);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 52:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23511zyhKqkFVOX(iM20885ixm, 0.0f);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 53:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23489sNJMlCixm(iM20885ixm, m20832(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 54:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23495sNJMlCixm(iM20885ixm, m20832(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 55:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23486lCixm(iM20885ixm, m20830vIEcrQTnpuWeU(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 56:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23493RSAaYbLdHgwGP(iM20885ixm, 0L);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 57:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23494qkFVOXoB(iM20885ixm, 0);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 58:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23512oBRSAaY(iM20885ixm, true);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 59:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jM20850Cixm);
                        iM23478lCixm = object2 instanceof EcrQTnpuWeUzyhK ? AbstractC1792zyhKqkFVOX.m23509qkFVOXoBRSAaY(iM20885ixm, (EcrQTnpuWeUzyhK) object2) : AbstractC1792zyhKqkFVOX.m23491OXoBRSAa(iM20885ixm, (String) object2);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 60:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC0579eh.m20200RSAaYbLdHgwGP(iM20885ixm, unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 61:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23509qkFVOXoBRSAaY(iM20885ixm, (EcrQTnpuWeUzyhK) unsafe.getObject(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 62:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23475xb13f1487(iM20885ixm, m20830vIEcrQTnpuWeU(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 63:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23503YbLdHgwGPDjtfZsN(iM20885ixm, m20830vIEcrQTnpuWeU(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 64:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23515jtfZsNJMlC(iM20885ixm, 0);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 65:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23473lCixm(iM20885ixm, 0L);
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 66:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23480EcrQTnpuWeU(iM20885ixm, m20830vIEcrQTnpuWeU(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 67:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23484XoBRSAaYbLdHgw(iM20885ixm, m20832(obj2, jM20850Cixm));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                case 68:
                    if (!c0965n8.m20877Cixm(obj2, iM20885ixm, i3)) {
                        i5 = i9;
                    } else {
                        iM23478lCixm = AbstractC1792zyhKqkFVOX.m23490DjtfZsNJMl(iM20885ixm, (InterfaceC0830k8) unsafe.getObject(obj2, jM20850Cixm), c0965n8.m20888xm(i3));
                        i5 = i9 + iM23478lCixm;
                    }
                    break;
                default:
                    i5 = i9;
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        int iM20887AaYbLdHgwGPDjtfZ = i5 + c0965n8.m20887AaYbLdHgwGPDjtfZ(c0965n8.f19592RSAaYbLdHgwGP, obj2);
        return c0965n8.f19599jtfZsNJMlC ? iM20887AaYbLdHgwGPDjtfZ + c0965n8.f19590EcrQTnpuWeU.mo24840ixm(obj2).m25925oBRSAaY() : iM20887AaYbLdHgwGPDjtfZ;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo19236zyhKqkFVOX(Object obj, Object obj2) {
        m20843qkFVOXoB(obj);
        obj2.getClass();
        for (int i = 0; i < this.f19596zyhKqkFVOX.length; i += 3) {
            m20894VOXoBRSAaYb(obj, obj2, i);
        }
        AbstractC0579eh.m20194ZsNJMlCixm(this.f19592RSAaYbLdHgwGP, obj, obj2);
        if (this.f19599jtfZsNJMlC) {
            AbstractC0579eh.m20191zyhKqkFVO(this.f19590EcrQTnpuWeU, obj, obj2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final int m20882zyhK(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, YbLdHgwGPDjtfZs.zyhKqkFVOX zyhkqkfvox) throws T {
        int iM23222XoBRSAaYbLdHgw;
        Unsafe unsafe = f19584DjtfZsNJMl;
        J.lCixm lcixmMo17745oBRSAaY = (J.lCixm) unsafe.getObject(obj, j2);
        if (!lcixmMo17745oBRSAaY.mo17747zyhK()) {
            int size = lcixmMo17745oBRSAaY.size();
            lcixmMo17745oBRSAaY = lcixmMo17745oBRSAaY.mo17745oBRSAaY(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, lcixmMo17745oBRSAaY);
        }
        J.lCixm lcixm = lcixmMo17745oBRSAaY;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23228DjtfZsNJMl(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 1) {
                    return YbLdHgwGPDjtfZs.m23243jtfZsNJMlC(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23244xm(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 5) {
                    return YbLdHgwGPDjtfZs.m23231qkFVOXoB(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23235EcrQTnpuWeUz(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 0) {
                    return YbLdHgwGPDjtfZs.m23236YbLdHgw(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23250hKqkFVOX(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 0) {
                    return YbLdHgwGPDjtfZs.m23222XoBRSAaYbLdHgw(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23224lCixm(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 1) {
                    return YbLdHgwGPDjtfZs.m23239YbLdHgwGPDjtfZsN(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23233ixm(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 5) {
                    return YbLdHgwGPDjtfZs.m23218lCixm(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23246OXoBRSAaYbL(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 0) {
                    return YbLdHgwGPDjtfZs.m23210EcrQTnpuWeUzy(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? YbLdHgwGPDjtfZs.m23249jtfZsNJMlC(i3, bArr, i, i2, lcixm, zyhkqkfvox) : YbLdHgwGPDjtfZs.m23223zyhKqkFVO(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23247zyhKqkFVOX(m20888xm(i6), i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23213RSAaYb(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iM23222XoBRSAaYbLdHgw = YbLdHgwGPDjtfZs.m23222XoBRSAaYbLdHgw(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                    }
                    return i;
                }
                iM23222XoBRSAaYbLdHgw = YbLdHgwGPDjtfZs.m23250hKqkFVOX(bArr, i, lcixm, zyhkqkfvox);
                AbstractC0579eh.m20187VOXoBRSAa(obj, i4, lcixm, m20879ixm(i6), null, this.f19592RSAaYbLdHgwGP);
                return iM23222XoBRSAaYbLdHgw;
            case 33:
            case 47:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23227sNJMlCixm(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 0) {
                    return YbLdHgwGPDjtfZs.m23220VOXoBRSAa(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return YbLdHgwGPDjtfZs.m23242AaYbLdHgwGPDjtfZ(bArr, i, lcixm, zyhkqkfvox);
                }
                if (i5 == 0) {
                    return YbLdHgwGPDjtfZs.m23221RSAaY(i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return YbLdHgwGPDjtfZs.m23230RSAaYbLdHgwGP(m20888xm(i6), i3, bArr, i, i2, lcixm, zyhkqkfvox);
                }
                return i;
            default:
                return i;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m20883YbLdHgwGPDjtfZsN(Object obj, Object obj2, int i) {
        return m20867VOXoBRSAa(obj, i) == m20867VOXoBRSAa(obj2, i);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int m20884MlCixm(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.dev47apps.obsdroidcam.YbLdHgwGPDjtfZs.zyhKqkFVOX r32) {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dev47apps.obsdroidcam.C0965n8.m20884MlCixm(java.lang.Object, byte[], int, int, int, com.dev47apps.obsdroidcam.ᠢã㵰æペYቾÐᔬb㟻Ó㪈Lレd㡕H㳐ìㆵg㠜w㬿áḌGᮆP㨥DῤjᓬÇ㑃tᥴâᄁÛ㐝fᛯÁẲà㴭Z㼌è㠒Ù㬣s$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò):int");
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final int m20885ixm(int i) {
        return this.f19596zyhKqkFVOX[i];
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m20886zyhKq(byte[] bArr, int i, int i2, I4.zyhKqkFVOX zyhkqkfvox, Map map, YbLdHgwGPDjtfZs.zyhKqkFVOX zyhkqkfvox2) throws T {
        int iM23232Cixm = YbLdHgwGPDjtfZs.m23232Cixm(bArr, i, zyhkqkfvox2);
        int i3 = zyhkqkfvox2.f21340zyhKqkFVOX;
        if (i3 < 0 || i3 > i2 - iM23232Cixm) {
            throw T.m18880qkFVOXoB();
        }
        throw null;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m20887AaYbLdHgwGPDjtfZ(Ko ko, Object obj) {
        return ko.mo17965puWeUzyhK(ko.mo17970qkFVOXoBRSAaY(obj));
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo19237jtfZsNJMlC(Object obj, byte[] bArr, int i, int i2, YbLdHgwGPDjtfZs.zyhKqkFVOX zyhkqkfvox) {
        m20884MlCixm(obj, bArr, i, i2, 0, zyhkqkfvox);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final InterfaceC0346Vg m20888xm(int i) {
        int i2 = (i / 3) * 2;
        InterfaceC0346Vg interfaceC0346Vg = (InterfaceC0346Vg) this.f19586EcrQTnpuWeUzy[i2];
        if (interfaceC0346Vg != null) {
            return interfaceC0346Vg;
        }
        InterfaceC0346Vg interfaceC0346VgM18451ixm = C0297Pd.m18448zyhKqkFVOX().m18451ixm((Class) this.f19586EcrQTnpuWeUzy[i2 + 1]);
        this.f19586EcrQTnpuWeUzy[i2] = interfaceC0346VgM18451ixm;
        return interfaceC0346VgM18451ixm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo19238qkFVOXoBRSAaY(Object obj, Object obj2) {
        int length = this.f19596zyhKqkFVOX.length;
        for (int i = 0; i < length; i += 3) {
            if (!m20861EcrQTnpuWeU(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.f19592RSAaYbLdHgwGP.mo17970qkFVOXoBRSAaY(obj).equals(this.f19592RSAaYbLdHgwGP.mo17970qkFVOXoBRSAaY(obj2))) {
            return false;
        }
        if (this.f19599jtfZsNJMlC) {
            return this.f19590EcrQTnpuWeU.mo24840ixm(obj).equals(this.f19590EcrQTnpuWeU.mo24840ixm(obj2));
        }
        return true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Object m20889OXoBRSAaYbL(int i, int i2, Map map, J.oBRSAaY obrsaay, Object obj, Ko ko, Object obj2) {
        this.f19601zyhKqkFVOX.mo18001ixm(m20871lCixm(i));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!obrsaay.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = ko.mo17969jtfZsNJMlC(obj2);
                }
                EcrQTnpuWeUzyhK.puWeUzyhK puweuzyhkM23744ixm = EcrQTnpuWeUzyhK.m23744ixm(I4.m17674zyhKqkFVOX(null, entry.getKey(), entry.getValue()));
                try {
                    I4.m17673EcrQTnpuWeUzy(puweuzyhkM23744ixm.m23759EcrQTnpuWeUzy(), null, entry.getKey(), entry.getValue());
                    ko.mo17956RSAaYb(obj, i2, puweuzyhkM23744ixm.m23760zyhKqkFVOX());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m20890JMlC(Object obj, long j, InterfaceC0258Ke interfaceC0258Ke, InterfaceC0346Vg interfaceC0346Vg, C1927fZsNJM c1927fZsNJM) {
        interfaceC0258Ke.mo17940VOXoBRSAaYb(this.f19598zyhKq.mo19979oBRSAaY(obj, j), interfaceC0346Vg, c1927fZsNJM);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final void m20891Cixm(InterfaceC0769is interfaceC0769is, int i, Object obj, int i2) {
        if (obj != null) {
            this.f19601zyhKqkFVOX.mo18001ixm(m20871lCixm(i2));
            interfaceC0769is.mo20537qkFVOXoBRSAaY(i, null, this.f19601zyhKqkFVOX.mo18002puWeUzyhK(obj));
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m20892bLdHgwGPDjtfZs(Ko ko, Object obj, InterfaceC0769is interfaceC0769is) {
        ko.mo17963ixm(ko.mo17970qkFVOXoBRSAaY(obj), interfaceC0769is);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Object m20893zyhKqkFVOX(Object obj, int i, Object obj2, Ko ko, Object obj3) {
        J.oBRSAaY obrsaayM20879ixm;
        int iM20885ixm = m20885ixm(i);
        Object objM19108ZsNJMlCixm = Uo.m19108ZsNJMlCixm(obj, m20850Cixm(m20875HgwGPDjtf(i)));
        return (objM19108ZsNJMlCixm == null || (obrsaayM20879ixm = m20879ixm(i)) == null) ? obj2 : m20889OXoBRSAaYbL(i, iM20885ixm, this.f19601zyhKqkFVOX.mo18000RSAaYb(objM19108ZsNJMlCixm), obrsaayM20879ixm, obj2, ko, obj3);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0346Vg
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19239oBRSAaY(Object obj, InterfaceC0769is interfaceC0769is) {
        if (interfaceC0769is.mo20531YbLdHgwGPDjtfZsN() == InterfaceC0769is.zyhKqkFVOX.DESCENDING) {
            m20855yhKqkFVOXoB(obj, interfaceC0769is);
        } else {
            m20895oBRSAaYbLdHgwGPD(obj, interfaceC0769is);
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m20894VOXoBRSAaYb(Object obj, Object obj2, int i) {
        int iM20875HgwGPDjtf = m20875HgwGPDjtf(i);
        long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
        int iM20885ixm = m20885ixm(i);
        switch (m20846sNJMlC(iM20875HgwGPDjtf)) {
            case 0:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19099zyhKq(obj, jM20850Cixm, Uo.m19101VOXoBRSAa(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 1:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19113YbLdHgwGPDjtfZsN(obj, jM20850Cixm, Uo.m19103RSAaY(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 2:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19111x6428a58a(obj, jM20850Cixm, Uo.m19105zyhKqkFVO(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 3:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19111x6428a58a(obj, jM20850Cixm, Uo.m19105zyhKqkFVO(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 4:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 5:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19111x6428a58a(obj, jM20850Cixm, Uo.m19105zyhKqkFVO(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 6:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 7:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19112OXoBRSAa(obj, jM20850Cixm, Uo.m19118ixm(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 8:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19126ixm(obj, jM20850Cixm, Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 9:
                m20863OXoBRS(obj, obj2, i);
                break;
            case 10:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19126ixm(obj, jM20850Cixm, Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 11:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 12:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 13:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 14:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19111x6428a58a(obj, jM20850Cixm, Uo.m19105zyhKqkFVO(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 15:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19136Cixm(obj, jM20850Cixm, Uo.m19125LdHgwGPDjtfZsNJM(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 16:
                if (m20867VOXoBRSAa(obj2, i)) {
                    Uo.m19111x6428a58a(obj, jM20850Cixm, Uo.m19105zyhKqkFVO(obj2, jM20850Cixm));
                    m20864AaYbLdH(obj, i);
                }
                break;
            case 17:
                m20863OXoBRS(obj, obj2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f19598zyhKq.mo19977RSAaYb(obj, obj2, jM20850Cixm);
                break;
            case 50:
                AbstractC0579eh.m20177lCixm(this.f19601zyhKqkFVOX, obj, obj2, jM20850Cixm);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m20877Cixm(obj2, iM20885ixm, i)) {
                    Uo.m19126ixm(obj, jM20850Cixm, Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
                    m20896oBRSAaYb(obj, iM20885ixm, i);
                }
                break;
            case 60:
                m20860xb13f1487(obj, obj2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (m20877Cixm(obj2, iM20885ixm, i)) {
                    Uo.m19126ixm(obj, jM20850Cixm, Uo.m19108ZsNJMlCixm(obj2, jM20850Cixm));
                    m20896oBRSAaYb(obj, iM20885ixm, i);
                }
                break;
            case 68:
                m20860xb13f1487(obj, obj2, i);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m20895oBRSAaYbLdHgwGPD(Object obj, InterfaceC0769is interfaceC0769is) {
        Map.Entry entry;
        Iterator it;
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        C0965n8 c0965n8 = this;
        if (c0965n8.f19599jtfZsNJMlC) {
            AbstractC2504fZsNJMlCix abstractC2504fZsNJMlCixMo24840ixm = c0965n8.f19590EcrQTnpuWeU.mo24840ixm(obj);
            if (abstractC2504fZsNJMlCixMo24840ixm.m25923jtfZsNJMlC()) {
                entry = null;
                it = null;
            } else {
                Iterator itM25920puWeUzyhK = abstractC2504fZsNJMlCixMo24840ixm.m25920puWeUzyhK();
                entry = (Map.Entry) itM25920puWeUzyhK.next();
                it = itM25920puWeUzyhK;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = c0965n8.f19596zyhKqkFVOX.length;
        Unsafe unsafe = f19584DjtfZsNJMl;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iM20875HgwGPDjtf = c0965n8.m20875HgwGPDjtf(i5);
            int iM20885ixm = c0965n8.m20885ixm(i5);
            int iM20846sNJMlC = m20846sNJMlC(iM20875HgwGPDjtf);
            if (iM20846sNJMlC <= 17) {
                int i7 = c0965n8.f19596zyhKqkFVOX[i5 + 2];
                z = true;
                int i8 = i7 & 1048575;
                if (i8 != i4) {
                    i6 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                i = i4;
                i2 = i6;
                i3 = 1 << (i7 >>> 20);
            } else {
                z = true;
                i = i4;
                i2 = i6;
                i3 = 0;
            }
            while (entry != null && c0965n8.f19590EcrQTnpuWeU.mo24842zyhKqkFVOX(entry) <= iM20885ixm) {
                c0965n8.f19590EcrQTnpuWeU.mo24838fZsNJMl(interfaceC0769is, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM20850Cixm = m20850Cixm(iM20875HgwGPDjtf);
            switch (iM20846sNJMlC) {
                case 0:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20540oBRSAaY(iM20885ixm, m20842RSAaYbLdHgwGP(obj, jM20850Cixm));
                    }
                    break;
                case 1:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20515zyhKqkFVO(iM20885ixm, m20839DjtfZsNJMl(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 2:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20539zyhKqkFVOX(iM20885ixm, unsafe.getLong(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 3:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20533zyhKq(iM20885ixm, unsafe.getLong(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 4:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20536xm(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 5:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20510lCixm(iM20885ixm, unsafe.getLong(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 6:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20505RSAaYb(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 7:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20538OXoBRSAaYbL(iM20885ixm, m20831DjtfZs(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 8:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        c0965n8.m20853yhKqkFVOX(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), interfaceC0769is);
                    }
                    break;
                case 9:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20521OXoBRSAa(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), c0965n8.m20888xm(i5));
                    }
                    break;
                case 10:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20522RSAaYbLdHgwGP(iM20885ixm, (EcrQTnpuWeUzyhK) unsafe.getObject(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 11:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20502EcrQTnpuWeUzy(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 12:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20524Cixm(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 13:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20520DjtfZsNJMl(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 14:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20542hKqkFVOX(iM20885ixm, unsafe.getLong(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 15:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20509OXoBRS(iM20885ixm, unsafe.getInt(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 16:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20541jtfZsNJMlC(iM20885ixm, unsafe.getLong(obj, jM20850Cixm));
                    }
                    c0965n8 = this;
                    break;
                case 17:
                    if (c0965n8.m20868RSAaY(obj, i5, i, i2, i3)) {
                        interfaceC0769is.mo20516lCixm(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), c0965n8.m20888xm(i5));
                    }
                    break;
                case 18:
                    AbstractC0579eh.m20181xb13f1487(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 19:
                    AbstractC0579eh.m20199YbLdHgwGPDjtfZsN(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 20:
                    AbstractC0579eh.m20215ixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 21:
                    AbstractC0579eh.m20214MlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 22:
                    AbstractC0579eh.m20197x6428a58a(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 23:
                    AbstractC0579eh.m20185zyhKq(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 24:
                    AbstractC0579eh.m20203sNJMlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 25:
                    AbstractC0579eh.m20209YbLdHgw(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 26:
                    AbstractC0579eh.m20179(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is);
                    break;
                case 27:
                    AbstractC0579eh.m20227Cixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, c0965n8.m20888xm(i5));
                    break;
                case 28:
                    AbstractC0579eh.m20183OXoBRS(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is);
                    break;
                case 29:
                    z2 = false;
                    AbstractC0579eh.m20201Cixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 30:
                    z2 = false;
                    AbstractC0579eh.m20224VOXoBRSAaYb(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 31:
                    z2 = false;
                    AbstractC0579eh.m20188LdHgwGPDjtfZ(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 32:
                    z2 = false;
                    AbstractC0579eh.m20228tfZsNJMlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 33:
                    z2 = false;
                    AbstractC0579eh.m20208YbLdHgwG(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 34:
                    z2 = false;
                    AbstractC0579eh.m20175vIEcrQTnpuWeU(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, false);
                    break;
                case 35:
                    AbstractC0579eh.m20181xb13f1487(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 36:
                    AbstractC0579eh.m20199YbLdHgwGPDjtfZsN(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 37:
                    AbstractC0579eh.m20215ixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 38:
                    AbstractC0579eh.m20214MlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 39:
                    AbstractC0579eh.m20197x6428a58a(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 40:
                    AbstractC0579eh.m20185zyhKq(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 41:
                    AbstractC0579eh.m20203sNJMlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 42:
                    AbstractC0579eh.m20209YbLdHgw(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 43:
                    AbstractC0579eh.m20201Cixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 44:
                    AbstractC0579eh.m20224VOXoBRSAaYb(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 45:
                    AbstractC0579eh.m20188LdHgwGPDjtfZ(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 46:
                    AbstractC0579eh.m20228tfZsNJMlCixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 47:
                    AbstractC0579eh.m20208YbLdHgwG(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 48:
                    AbstractC0579eh.m20175vIEcrQTnpuWeU(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, z);
                    break;
                case 49:
                    AbstractC0579eh.m20225Cixm(c0965n8.m20885ixm(i5), (List) unsafe.getObject(obj, jM20850Cixm), interfaceC0769is, c0965n8.m20888xm(i5));
                    break;
                case 50:
                    c0965n8.m20891Cixm(interfaceC0769is, iM20885ixm, unsafe.getObject(obj, jM20850Cixm), i5);
                    break;
                case 51:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20540oBRSAaY(iM20885ixm, m20851tfZsNJMlCixm(obj, jM20850Cixm));
                    }
                    break;
                case 52:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20515zyhKqkFVO(iM20885ixm, m20845YbLdHgwG(obj, jM20850Cixm));
                    }
                    break;
                case 53:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20539zyhKqkFVOX(iM20885ixm, m20832(obj, jM20850Cixm));
                    }
                    break;
                case 54:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20533zyhKq(iM20885ixm, m20832(obj, jM20850Cixm));
                    }
                    break;
                case 55:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20536xm(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 56:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20510lCixm(iM20885ixm, m20832(obj, jM20850Cixm));
                    }
                    break;
                case 57:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20505RSAaYb(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 58:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20538OXoBRSAaYbL(iM20885ixm, m20834LdHgwGPDjtfZ(obj, jM20850Cixm));
                    }
                    break;
                case 59:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        c0965n8.m20853yhKqkFVOX(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), interfaceC0769is);
                    }
                    break;
                case 60:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20521OXoBRSAa(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), c0965n8.m20888xm(i5));
                    }
                    break;
                case 61:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20522RSAaYbLdHgwGP(iM20885ixm, (EcrQTnpuWeUzyhK) unsafe.getObject(obj, jM20850Cixm));
                    }
                    break;
                case 62:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20502EcrQTnpuWeUzy(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 63:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20524Cixm(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 64:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20520DjtfZsNJMl(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 65:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20542hKqkFVOX(iM20885ixm, m20832(obj, jM20850Cixm));
                    }
                    break;
                case 66:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20509OXoBRS(iM20885ixm, m20830vIEcrQTnpuWeU(obj, jM20850Cixm));
                    }
                    break;
                case 67:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20541jtfZsNJMlC(iM20885ixm, m20832(obj, jM20850Cixm));
                    }
                    break;
                case 68:
                    if (c0965n8.m20877Cixm(obj, iM20885ixm, i5)) {
                        interfaceC0769is.mo20516lCixm(iM20885ixm, unsafe.getObject(obj, jM20850Cixm), c0965n8.m20888xm(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i6 = i2;
            i4 = i;
            entry = entry;
        }
        while (entry != null) {
            c0965n8.f19590EcrQTnpuWeU.mo24838fZsNJMl(interfaceC0769is, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        c0965n8.m20892bLdHgwGPDjtfZs(c0965n8.f19592RSAaYbLdHgwGP, obj, interfaceC0769is);
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m20896oBRSAaYb(Object obj, int i, int i2) {
        Uo.m19136Cixm(obj, m20870kFVOXoBRSAaY(i2) & 1048575, i);
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m20897jtfZsNJMl(Object obj, int i, InterfaceC0258Ke interfaceC0258Ke) {
        if (m20844EcrQTnpuWeUz(i)) {
            interfaceC0258Ke.mo17914zyhKqkFVO(this.f19598zyhKq.mo19979oBRSAaY(obj, m20850Cixm(i)));
        } else {
            interfaceC0258Ke.mo17941jtfZsNJMlC(this.f19598zyhKq.mo19979oBRSAaY(obj, m20850Cixm(i)));
        }
    }
}
