package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zzicp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static volatile int f43320zyhKqkFVOX = 100;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m39295EcrQTnpuWeUzy(int i, byte[] bArr, int i2, zzico zzicoVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzicoVar.f43318zyhKqkFVOX = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzicoVar.f43318zyhKqkFVOX = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzicoVar.f43318zyhKqkFVOX = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzicoVar.f43318zyhKqkFVOX = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzicoVar.f43318zyhKqkFVOX = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m39296DjtfZs(int i, byte[] bArr, int i2, int i3, zzieq zzieqVar, zzico zzicoVar) {
        zzief zziefVar = (zzief) zzieqVar;
        int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, i2, zzicoVar);
        zziefVar.mo39640LdHgwGPDjtfZ(zzicoVar.f43318zyhKqkFVOX);
        while (iM39305zyhKqkFVOX < i3) {
            int iM39305zyhKqkFVOX2 = m39305zyhKqkFVOX(bArr, iM39305zyhKqkFVOX, zzicoVar);
            if (i != zzicoVar.f43318zyhKqkFVOX) {
                break;
            }
            iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, iM39305zyhKqkFVOX2, zzicoVar);
            zziefVar.mo39640LdHgwGPDjtfZ(zzicoVar.f43318zyhKqkFVOX);
        }
        return iM39305zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m39297RSAaYb(byte[] bArr, int i) {
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m39298fZsNJMl(Object obj, zzigh zzighVar, byte[] bArr, int i, int i2, zzico zzicoVar) {
        int iM39295EcrQTnpuWeUzy = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM39295EcrQTnpuWeUzy = m39295EcrQTnpuWeUzy(i3, bArr, iM39295EcrQTnpuWeUzy, zzicoVar);
            i3 = zzicoVar.f43318zyhKqkFVOX;
        }
        int i4 = iM39295EcrQTnpuWeUzy;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzicoVar.f43319oBRSAaY + 1;
        zzicoVar.f43319oBRSAaY = i5;
        m39310zyhKqkFVOX(i5);
        int i6 = i4 + i3;
        zzighVar.mo39721qkFVOXoB(obj, bArr, i4, i6, zzicoVar);
        zzicoVar.f43319oBRSAaY--;
        zzicoVar.f43317ixm = obj;
        return i6;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m39299EcrQTnpuWeU(int i, byte[] bArr, int i2, int i3, zzico zzicoVar) {
        if ((i >>> 3) == 0) {
            throw new zziet("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m39303ixm(bArr, i2, zzicoVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m39305zyhKqkFVOX(bArr, i2, zzicoVar) + zzicoVar.f43318zyhKqkFVOX;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zziet("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m39305zyhKqkFVOX(bArr, i2, zzicoVar);
            i6 = zzicoVar.f43318zyhKqkFVOX;
            if (i6 == i5) {
                break;
            }
            i2 = m39299EcrQTnpuWeU(i6, bArr, i2, i3, zzicoVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw new zziet("Failed to parse the message.");
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m39300lCixm(zzigh zzighVar, byte[] bArr, int i, int i2, int i3, zzico zzicoVar) {
        Object objMo39729zyhKqkFVOX = zzighVar.mo39729zyhKqkFVOX();
        int iM39306YbLdHgwGPDjtfZsN = m39306YbLdHgwGPDjtfZsN(objMo39729zyhKqkFVOX, zzighVar, bArr, i, i2, i3, zzicoVar);
        zzighVar.mo39735oBRSAaY(objMo39729zyhKqkFVOX);
        zzicoVar.f43317ixm = objMo39729zyhKqkFVOX;
        return iM39306YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m39301RSAaYbLdHgwGP(int i, byte[] bArr, int i2, int i3, zzigu zziguVar, zzico zzicoVar) {
        if ((i >>> 3) == 0) {
            throw new zziet("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM39303ixm = m39303ixm(bArr, i2, zzicoVar);
            zziguVar.m39839YbLdHgwGPDjtfZsN(i, Long.valueOf(zzicoVar.f43315EcrQTnpuWeUzy));
            return iM39303ixm;
        }
        if (i4 == 1) {
            zziguVar.m39839YbLdHgwGPDjtfZsN(i, Long.valueOf(m39311oBRSAaY(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, i2, zzicoVar);
            int i5 = zzicoVar.f43318zyhKqkFVOX;
            if (i5 < 0) {
                throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iM39305zyhKqkFVOX) {
                throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zziguVar.m39839YbLdHgwGPDjtfZsN(i, zzida.f43338EcrQTnpuWeUz);
            } else {
                zziguVar.m39839YbLdHgwGPDjtfZsN(i, zzida.m39347LdHgwGPDjtfZsNJM(bArr, iM39305zyhKqkFVOX, i5));
            }
            return iM39305zyhKqkFVOX + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zziet("Protocol message contained an invalid tag (zero).");
            }
            zziguVar.m39839YbLdHgwGPDjtfZsN(i, Integer.valueOf(m39297RSAaYb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzigu zziguVarM39830EcrQTnpuWeUzy = zzigu.m39830EcrQTnpuWeUzy();
        int i7 = zzicoVar.f43319oBRSAaY + 1;
        zzicoVar.f43319oBRSAaY = i7;
        m39310zyhKqkFVOX(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iM39305zyhKqkFVOX2 = m39305zyhKqkFVOX(bArr, i2, zzicoVar);
            int i9 = zzicoVar.f43318zyhKqkFVOX;
            if (i9 == i6) {
                i8 = i9;
                i2 = iM39305zyhKqkFVOX2;
                break;
            }
            i2 = m39301RSAaYbLdHgwGP(i9, bArr, iM39305zyhKqkFVOX2, i3, zziguVarM39830EcrQTnpuWeUzy, zzicoVar);
            i8 = i9;
        }
        zzicoVar.f43319oBRSAaY--;
        if (i2 > i3 || i8 != i6) {
            throw new zziet("Failed to parse the message.");
        }
        zziguVar.m39839YbLdHgwGPDjtfZsN(i, zziguVarM39830EcrQTnpuWeUzy);
        return i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m39302qkFVOXoB(byte[] bArr, int i, zzieq zzieqVar, zzico zzicoVar) {
        zzief zziefVar = (zzief) zzieqVar;
        int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, i, zzicoVar);
        int i2 = zzicoVar.f43318zyhKqkFVOX + iM39305zyhKqkFVOX;
        while (iM39305zyhKqkFVOX < i2) {
            iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, iM39305zyhKqkFVOX, zzicoVar);
            zziefVar.mo39640LdHgwGPDjtfZ(zzicoVar.f43318zyhKqkFVOX);
        }
        if (iM39305zyhKqkFVOX == i2) {
            return iM39305zyhKqkFVOX;
        }
        throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m39303ixm(byte[] bArr, int i, zzico zzicoVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzicoVar.f43315EcrQTnpuWeUzy = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzicoVar.f43315EcrQTnpuWeUzy = j2;
        return i3;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m39304puWeUzyhK(zzigh zzighVar, byte[] bArr, int i, int i2, zzico zzicoVar) {
        Object objMo39729zyhKqkFVOX = zzighVar.mo39729zyhKqkFVOX();
        int iM39298fZsNJMl = m39298fZsNJMl(objMo39729zyhKqkFVOX, zzighVar, bArr, i, i2, zzicoVar);
        zzighVar.mo39735oBRSAaY(objMo39729zyhKqkFVOX);
        zzicoVar.f43317ixm = objMo39729zyhKqkFVOX;
        return iM39298fZsNJMl;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m39305zyhKqkFVOX(byte[] bArr, int i, zzico zzicoVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m39295EcrQTnpuWeUzy(b, bArr, i2, zzicoVar);
        }
        zzicoVar.f43318zyhKqkFVOX = b;
        return i2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m39306YbLdHgwGPDjtfZsN(Object obj, zzigh zzighVar, byte[] bArr, int i, int i2, int i3, zzico zzicoVar) {
        int i4 = zzicoVar.f43319oBRSAaY + 1;
        zzicoVar.f43319oBRSAaY = i4;
        m39310zyhKqkFVOX(i4);
        int iM39714zyhKqkFVO = ((zzifs) zzighVar).m39714zyhKqkFVO(obj, bArr, i, i2, i3, zzicoVar);
        zzicoVar.f43319oBRSAaY--;
        zzicoVar.f43317ixm = obj;
        return iM39714zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m39307zyhKq(zzigh zzighVar, int i, byte[] bArr, int i2, int i3, zzieq zzieqVar, zzico zzicoVar) {
        int iM39304puWeUzyhK = m39304puWeUzyhK(zzighVar, bArr, i2, i3, zzicoVar);
        zzieqVar.add(zzicoVar.f43317ixm);
        while (iM39304puWeUzyhK < i3) {
            int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, iM39304puWeUzyhK, zzicoVar);
            if (i != zzicoVar.f43318zyhKqkFVOX) {
                break;
            }
            iM39304puWeUzyhK = m39304puWeUzyhK(zzighVar, bArr, iM39305zyhKqkFVOX, i3, zzicoVar);
            zzieqVar.add(zzicoVar.f43317ixm);
        }
        return iM39304puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m39308jtfZsNJMlC(byte[] bArr, int i, zzico zzicoVar) {
        int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, i, zzicoVar);
        int i2 = zzicoVar.f43318zyhKqkFVOX;
        if (i2 < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            zzicoVar.f43317ixm = "";
            return iM39305zyhKqkFVOX;
        }
        zzicoVar.f43317ixm = zzihf.m39892RSAaYb(bArr, iM39305zyhKqkFVOX, i2);
        return iM39305zyhKqkFVOX + i2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m39309qkFVOXoBRSAaY(byte[] bArr, int i, zzico zzicoVar) {
        int iM39305zyhKqkFVOX = m39305zyhKqkFVOX(bArr, i, zzicoVar);
        int i2 = zzicoVar.f43318zyhKqkFVOX;
        if (i2 < 0) {
            throw new zziet("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iM39305zyhKqkFVOX) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzicoVar.f43317ixm = zzida.f43338EcrQTnpuWeUz;
            return iM39305zyhKqkFVOX;
        }
        zzicoVar.f43317ixm = zzida.m39347LdHgwGPDjtfZsNJM(bArr, iM39305zyhKqkFVOX, i2);
        return iM39305zyhKqkFVOX + i2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m39311oBRSAaY(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m39310zyhKqkFVOX(int i) throws zziet {
        if (i >= f43320zyhKqkFVOX) {
            throw new zziet(QoFXof.vnCVNUrPXqHtRpq);
        }
    }
}
