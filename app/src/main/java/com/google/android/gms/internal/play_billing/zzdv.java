package com.google.android.gms.internal.play_billing;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zzdv {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static volatile int f47045zyhKqkFVOX = 100;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m44071EcrQTnpuWeUzy(byte[] bArr, int i) {
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m44072DjtfZs(byte[] bArr, int i, zzdu zzduVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzduVar.f47040EcrQTnpuWeUzy = j;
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
        zzduVar.f47040EcrQTnpuWeUzy = j2;
        return i3;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m44073RSAaYb(zzgt zzgtVar, byte[] bArr, int i, int i2, zzdu zzduVar) {
        Object objMo44318ixm = zzgtVar.mo44318ixm();
        int iM44083zyhKq = m44083zyhKq(objMo44318ixm, zzgtVar, bArr, i, i2, zzduVar);
        zzgtVar.mo44321zyhKqkFVOX(objMo44318ixm);
        zzduVar.f47042ixm = objMo44318ixm;
        return iM44083zyhKq;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m44074fZsNJMl(int i, byte[] bArr, int i2, zzdu zzduVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzduVar.f47043zyhKqkFVOX = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzduVar.f47043zyhKqkFVOX = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzduVar.f47043zyhKqkFVOX = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzduVar.f47043zyhKqkFVOX = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzduVar.f47043zyhKqkFVOX = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m44075EcrQTnpuWeU(int i) throws zzfo {
        if (i >= f47045zyhKqkFVOX) {
            throw new zzfo("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m44076lCixm(byte[] bArr, int i, zzdu zzduVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m44074fZsNJMl(b, bArr, i2, zzduVar);
        }
        zzduVar.f47043zyhKqkFVOX = b;
        return i2;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static long m44077RSAaYbLdHgwGP(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m44078qkFVOXoB(Object obj, zzgt zzgtVar, byte[] bArr, int i, int i2, int i3, zzdu zzduVar) {
        int i4 = zzduVar.f47044oBRSAaY + 1;
        zzduVar.f47044oBRSAaY = i4;
        m44075EcrQTnpuWeU(i4);
        int iM44330hKqkFVOX = ((zzgm) zzgtVar).m44330hKqkFVOX(obj, bArr, i, i2, i3, zzduVar);
        zzduVar.f47044oBRSAaY--;
        zzduVar.f47042ixm = obj;
        return iM44330hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m44079ixm(zzgt zzgtVar, byte[] bArr, int i, int i2, int i3, zzdu zzduVar) {
        Object objMo44318ixm = zzgtVar.mo44318ixm();
        int iM44078qkFVOXoB = m44078qkFVOXoB(objMo44318ixm, zzgtVar, bArr, i, i2, i3, zzduVar);
        zzgtVar.mo44321zyhKqkFVOX(objMo44318ixm);
        zzduVar.f47042ixm = objMo44318ixm;
        return iM44078qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m44080puWeUzyhK(int i, byte[] bArr, int i2, int i3, zzhg zzhgVar, zzdu zzduVar) {
        if ((i >>> 3) == 0) {
            throw new zzfo("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM44072DjtfZs = m44072DjtfZs(bArr, i2, zzduVar);
            zzhgVar.m44402fZsNJMl(i, Long.valueOf(zzduVar.f47040EcrQTnpuWeUzy));
            return iM44072DjtfZs;
        }
        if (i4 == 1) {
            zzhgVar.m44402fZsNJMl(i, Long.valueOf(m44077RSAaYbLdHgwGP(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM44076lCixm = m44076lCixm(bArr, i2, zzduVar);
            int i5 = zzduVar.f47043zyhKqkFVOX;
            if (i5 < 0) {
                throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iM44076lCixm) {
                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzhgVar.m44402fZsNJMl(i, zzeg.f47059EcrQTnpuWeUz);
            } else {
                zzhgVar.m44402fZsNJMl(i, zzeg.m44105EcrQTnpuWeU(bArr, iM44076lCixm, i5));
            }
            return iM44076lCixm + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzfo("Protocol message contained an invalid tag (zero).");
            }
            zzhgVar.m44402fZsNJMl(i, Integer.valueOf(m44071EcrQTnpuWeUzy(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzhg zzhgVarM44397jtfZsNJMlC = zzhg.m44397jtfZsNJMlC();
        int i7 = zzduVar.f47044oBRSAaY + 1;
        zzduVar.f47044oBRSAaY = i7;
        m44075EcrQTnpuWeU(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iM44076lCixm2 = m44076lCixm(bArr, i2, zzduVar);
            int i9 = zzduVar.f47043zyhKqkFVOX;
            if (i9 == i6) {
                i8 = i9;
                i2 = iM44076lCixm2;
                break;
            }
            i2 = m44080puWeUzyhK(i9, bArr, iM44076lCixm2, i3, zzhgVarM44397jtfZsNJMlC, zzduVar);
            i8 = i9;
        }
        zzduVar.f47044oBRSAaY--;
        if (i2 > i3 || i8 != i6) {
            throw new zzfo("Failed to parse the message.");
        }
        zzhgVar.m44402fZsNJMl(i, zzhgVarM44397jtfZsNJMlC);
        return i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m44081zyhKqkFVOX(byte[] bArr, int i, zzdu zzduVar) {
        int iM44076lCixm = m44076lCixm(bArr, i, zzduVar);
        int i2 = zzduVar.f47043zyhKqkFVOX;
        if (i2 < 0) {
            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iM44076lCixm) {
            throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzduVar.f47042ixm = zzeg.f47059EcrQTnpuWeUz;
            return iM44076lCixm;
        }
        zzduVar.f47042ixm = zzeg.m44105EcrQTnpuWeU(bArr, iM44076lCixm, i2);
        return iM44076lCixm + i2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m44082YbLdHgwGPDjtfZsN(int i, byte[] bArr, int i2, int i3, zzfl zzflVar, zzdu zzduVar) {
        zzfh zzfhVar = (zzfh) zzflVar;
        int iM44076lCixm = m44076lCixm(bArr, i2, zzduVar);
        zzfhVar.m44256qkFVOXoBRSAaY(zzduVar.f47043zyhKqkFVOX);
        while (iM44076lCixm < i3) {
            int iM44076lCixm2 = m44076lCixm(bArr, iM44076lCixm, zzduVar);
            if (i != zzduVar.f47043zyhKqkFVOX) {
                break;
            }
            iM44076lCixm = m44076lCixm(bArr, iM44076lCixm2, zzduVar);
            zzfhVar.m44256qkFVOXoBRSAaY(zzduVar.f47043zyhKqkFVOX);
        }
        return iM44076lCixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m44083zyhKq(Object obj, zzgt zzgtVar, byte[] bArr, int i, int i2, zzdu zzduVar) {
        int iM44074fZsNJMl = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM44074fZsNJMl = m44074fZsNJMl(i3, bArr, iM44074fZsNJMl, zzduVar);
            i3 = zzduVar.f47043zyhKqkFVOX;
        }
        int i4 = iM44074fZsNJMl;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzduVar.f47044oBRSAaY + 1;
        zzduVar.f47044oBRSAaY = i5;
        m44075EcrQTnpuWeU(i5);
        int i6 = i4 + i3;
        zzgtVar.mo44326qkFVOXoBRSAaY(obj, bArr, i4, i6, zzduVar);
        zzduVar.f47044oBRSAaY--;
        zzduVar.f47042ixm = obj;
        return i6;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m44084jtfZsNJMlC(byte[] bArr, int i, zzfl zzflVar, zzdu zzduVar) {
        zzfh zzfhVar = (zzfh) zzflVar;
        int iM44076lCixm = m44076lCixm(bArr, i, zzduVar);
        int i2 = zzduVar.f47043zyhKqkFVOX + iM44076lCixm;
        while (iM44076lCixm < i2) {
            iM44076lCixm = m44076lCixm(bArr, iM44076lCixm, zzduVar);
            zzfhVar.m44256qkFVOXoBRSAaY(zzduVar.f47043zyhKqkFVOX);
        }
        if (iM44076lCixm == i2) {
            return iM44076lCixm;
        }
        throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m44085qkFVOXoBRSAaY(byte[] bArr, int i, zzdu zzduVar) {
        int i2;
        int iM44076lCixm = m44076lCixm(bArr, i, zzduVar);
        int i3 = zzduVar.f47043zyhKqkFVOX;
        if (i3 < 0) {
            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 == 0) {
            zzduVar.f47042ixm = "";
            return iM44076lCixm;
        }
        int i4 = zzhp.f47243zyhKqkFVOX;
        int length = bArr.length;
        if ((((length - iM44076lCixm) - i3) | iM44076lCixm | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM44076lCixm), Integer.valueOf(i3)));
        }
        int i5 = iM44076lCixm + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (iM44076lCixm < i5) {
            byte b = bArr[iM44076lCixm];
            if (!zzhn.m44448RSAaYb(b)) {
                break;
            }
            iM44076lCixm++;
            cArr[i6] = (char) b;
            i6++;
        }
        int i7 = i6;
        while (iM44076lCixm < i5) {
            int i8 = iM44076lCixm + 1;
            byte b2 = bArr[iM44076lCixm];
            if (zzhn.m44448RSAaYb(b2)) {
                cArr[i7] = (char) b2;
                i7++;
                iM44076lCixm = i8;
                while (iM44076lCixm < i5) {
                    byte b3 = bArr[iM44076lCixm];
                    if (!zzhn.m44448RSAaYb(b3)) {
                        break;
                    }
                    iM44076lCixm++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
            } else {
                if (b2 < -32) {
                    if (i8 >= i5) {
                        throw new zzfo("Protocol message had invalid UTF-8.");
                    }
                    i2 = i7 + 1;
                    iM44076lCixm += 2;
                    zzhn.m44449ixm(b2, bArr[i8], cArr, i7);
                } else if (b2 < -16) {
                    if (i8 >= i5 - 1) {
                        throw new zzfo("Protocol message had invalid UTF-8.");
                    }
                    i2 = i7 + 1;
                    int i9 = iM44076lCixm + 2;
                    iM44076lCixm += 3;
                    zzhn.m44447EcrQTnpuWeUzy(b2, bArr[i8], bArr[i9], cArr, i7);
                } else {
                    if (i8 >= i5 - 2) {
                        throw new zzfo("Protocol message had invalid UTF-8.");
                    }
                    byte b4 = bArr[i8];
                    int i10 = iM44076lCixm + 3;
                    byte b5 = bArr[iM44076lCixm + 2];
                    iM44076lCixm += 4;
                    zzhn.m44450zyhKqkFVOX(b2, b4, b5, bArr[i10], cArr, i7);
                    i7 += 2;
                }
                i7 = i2;
            }
        }
        zzduVar.f47042ixm = new String(cArr, 0, i7);
        return i5;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m44086oBRSAaY(zzgt zzgtVar, int i, byte[] bArr, int i2, int i3, zzfl zzflVar, zzdu zzduVar) {
        int iM44073RSAaYb = m44073RSAaYb(zzgtVar, bArr, i2, i3, zzduVar);
        zzflVar.add(zzduVar.f47042ixm);
        while (iM44073RSAaYb < i3) {
            int iM44076lCixm = m44076lCixm(bArr, iM44073RSAaYb, zzduVar);
            if (i != zzduVar.f47043zyhKqkFVOX) {
                break;
            }
            iM44073RSAaYb = m44073RSAaYb(zzgtVar, bArr, iM44076lCixm, i3, zzduVar);
            zzflVar.add(zzduVar.f47042ixm);
        }
        return iM44073RSAaYb;
    }
}
