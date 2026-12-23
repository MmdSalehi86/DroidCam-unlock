package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m28554EcrQTnpuWeUzy(Parcel parcel, int i) {
        m28561RSAaY(parcel, i);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m28555DjtfZs(Parcel parcel, int i, int i2) {
        m28569EcrQTnpuWeUz(parcel, i, 4);
        parcel.writeInt(i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m28556RSAaYb(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            m28569EcrQTnpuWeUz(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            m28569EcrQTnpuWeUz(parcel, i, 0);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m28557fZsNJMl(Parcel parcel, int i, Float f, boolean z) {
        if (f != null) {
            m28569EcrQTnpuWeUz(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            m28569EcrQTnpuWeUz(parcel, i, 0);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m28558EcrQTnpuWeU(Parcel parcel, int i, long j) {
        m28569EcrQTnpuWeUz(parcel, i, 8);
        parcel.writeLong(j);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m28559lCixm(Parcel parcel, int i, float f) {
        m28569EcrQTnpuWeUz(parcel, i, 4);
        parcel.writeFloat(f);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static int m28560VOXoBRSAa(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m28561RSAaY(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m28562lCixm(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeString(str);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m28563sNJMlCixm(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeStringList(list);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m28564DjtfZsNJMl(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m28565RSAaYbLdHgwGP(Parcel parcel, int i, Integer num, boolean z) {
        if (num != null) {
            m28569EcrQTnpuWeUz(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            m28569EcrQTnpuWeUz(parcel, i, 0);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m28566qkFVOXoB(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeIntArray(iArr);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m28567ixm(Parcel parcel, int i, short s) {
        m28569EcrQTnpuWeUz(parcel, i, 4);
        parcel.writeInt(s);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m28568ixm(Parcel parcel, int i, boolean z) {
        m28569EcrQTnpuWeUz(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m28569EcrQTnpuWeUz(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m28570puWeUzyhK(Parcel parcel, int i, Double d, boolean z) {
        if (d != null) {
            m28569EcrQTnpuWeUz(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            m28569EcrQTnpuWeUz(parcel, i, 0);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m28571zyhKqkFVOX(Parcel parcel) {
        return m28560VOXoBRSAa(parcel, 20293);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m28572YbLdHgwGPDjtfZsN(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeStrongBinder(iBinder);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m28573LdHgwGPDjtfZsNJM(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m28574zyhKq(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
                return;
            }
            return;
        }
        int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(((Integer) list.get(i2)).intValue());
        }
        m28561RSAaY(parcel, iM28560VOXoBRSAa);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m28575AaYbLdHgwGPDjtfZ(Parcel parcel, int i, Parcelable[] parcelableArr, int i2, boolean z) {
        if (parcelableArr == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
                return;
            }
            return;
        }
        int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m28573LdHgwGPDjtfZsNJM(parcel, parcelable, i2);
            }
        }
        m28561RSAaY(parcel, iM28560VOXoBRSAa);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m28576jtfZsNJMlC(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeByteArray(bArr);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m28577xm(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeStringArray(strArr);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m28578qkFVOXoBRSAaY(Parcel parcel, int i, double d) {
        m28569EcrQTnpuWeUz(parcel, i, 8);
        parcel.writeDouble(d);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m28579OXoBRSAaYbL(Parcel parcel, int i, Parcel parcel2, boolean z) {
        if (parcel2 == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m28580zyhKqkFVOX(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            m28569EcrQTnpuWeUz(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            m28569EcrQTnpuWeUz(parcel, i, 0);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m28581oBRSAaY(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
            }
        } else {
            int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
            parcel.writeBundle(bundle);
            m28561RSAaY(parcel, iM28560VOXoBRSAa);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m28582hKqkFVOX(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                m28569EcrQTnpuWeUz(parcel, i, 0);
                return;
            }
            return;
        }
        int iM28560VOXoBRSAa = m28560VOXoBRSAa(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m28573LdHgwGPDjtfZsNJM(parcel, parcelable, 0);
            }
        }
        m28561RSAaY(parcel, iM28560VOXoBRSAa);
    }
}
