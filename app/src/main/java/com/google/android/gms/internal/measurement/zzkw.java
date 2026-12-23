package com.google.android.gms.internal.measurement;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zzkw {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static volatile int f46524zyhKqkFVOX = 100;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m43235EcrQTnpuWeUzy(int i, byte[] bArr, int i2, zzkv zzkvVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzkvVar.f46522zyhKqkFVOX = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzkvVar.f46522zyhKqkFVOX = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzkvVar.f46522zyhKqkFVOX = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzkvVar.f46522zyhKqkFVOX = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzkvVar.f46522zyhKqkFVOX = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m43236DjtfZs(int i, byte[] bArr, int i2, int i3, zzmn zzmnVar, zzkv zzkvVar) {
        zzmf zzmfVar = (zzmf) zzmnVar;
        int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, i2, zzkvVar);
        zzmfVar.m43428jtfZsNJMlC(zzkvVar.f46522zyhKqkFVOX);
        while (iM43245zyhKqkFVOX < i3) {
            int iM43245zyhKqkFVOX2 = m43245zyhKqkFVOX(bArr, iM43245zyhKqkFVOX, zzkvVar);
            if (i != zzkvVar.f46522zyhKqkFVOX) {
                break;
            }
            iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, iM43245zyhKqkFVOX2, zzkvVar);
            zzmfVar.m43428jtfZsNJMlC(zzkvVar.f46522zyhKqkFVOX);
        }
        return iM43245zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m43237RSAaYb(byte[] bArr, int i) {
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m43238fZsNJMl(Object obj, zznw zznwVar, byte[] bArr, int i, int i2, zzkv zzkvVar) throws zzmq {
        int iM43235EcrQTnpuWeUzy = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM43235EcrQTnpuWeUzy = m43235EcrQTnpuWeUzy(i3, bArr, iM43235EcrQTnpuWeUzy, zzkvVar);
            i3 = zzkvVar.f46522zyhKqkFVOX;
        }
        int i4 = iM43235EcrQTnpuWeUzy;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzkvVar.f46523oBRSAaY + 1;
        zzkvVar.f46523oBRSAaY = i5;
        m43250zyhKqkFVOX(i5);
        int i6 = i4 + i3;
        zznwVar.mo43487RSAaYb(obj, bArr, i4, i6, zzkvVar);
        zzkvVar.f46523oBRSAaY--;
        zzkvVar.f46521ixm = obj;
        return i6;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m43239EcrQTnpuWeU(int i, byte[] bArr, int i2, int i3, zzkv zzkvVar) throws zzmq {
        if ((i >>> 3) == 0) {
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m43243ixm(bArr, i2, zzkvVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m43245zyhKqkFVOX(bArr, i2, zzkvVar) + zzkvVar.f46522zyhKqkFVOX;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m43245zyhKqkFVOX(bArr, i2, zzkvVar);
            i6 = zzkvVar.f46522zyhKqkFVOX;
            if (i6 == i5) {
                break;
            }
            i2 = m43239EcrQTnpuWeU(i6, bArr, i2, i3, zzkvVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw new zzmq("Failed to parse the message.");
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m43240lCixm(zznw zznwVar, byte[] bArr, int i, int i2, int i3, zzkv zzkvVar) throws zzmq {
        Object objMo43505zyhKqkFVOX = zznwVar.mo43505zyhKqkFVOX();
        int iM43246YbLdHgwGPDjtfZsN = m43246YbLdHgwGPDjtfZsN(objMo43505zyhKqkFVOX, zznwVar, bArr, i, i2, i3, zzkvVar);
        zznwVar.mo43485EcrQTnpuWeUzy(objMo43505zyhKqkFVOX);
        zzkvVar.f46521ixm = objMo43505zyhKqkFVOX;
        return iM43246YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m43241RSAaYbLdHgwGP(int i, byte[] bArr, int i2, int i3, zzoi zzoiVar, zzkv zzkvVar) throws zzmq {
        if ((i >>> 3) == 0) {
            throw new zzmq("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM43243ixm = m43243ixm(bArr, i2, zzkvVar);
            zzoiVar.m43586YbLdHgwGPDjtfZsN(i, Long.valueOf(zzkvVar.f46519EcrQTnpuWeUzy));
            return iM43243ixm;
        }
        if (i4 == 1) {
            zzoiVar.m43586YbLdHgwGPDjtfZsN(i, Long.valueOf(m43251oBRSAaY(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, i2, zzkvVar);
            int i5 = zzkvVar.f46522zyhKqkFVOX;
            if (i5 < 0) {
                throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iM43245zyhKqkFVOX) {
                throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzoiVar.m43586YbLdHgwGPDjtfZsN(i, zzlg.f46534EcrQTnpuWeUz);
            } else {
                zzoiVar.m43586YbLdHgwGPDjtfZsN(i, zzlg.m43269zyhKq(bArr, iM43245zyhKqkFVOX, i5));
            }
            return iM43245zyhKqkFVOX + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzmq("Protocol message contained an invalid tag (zero).");
            }
            zzoiVar.m43586YbLdHgwGPDjtfZsN(i, Integer.valueOf(m43237RSAaYb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzoi zzoiVarM43577EcrQTnpuWeUzy = zzoi.m43577EcrQTnpuWeUzy();
        int i7 = zzkvVar.f46523oBRSAaY + 1;
        zzkvVar.f46523oBRSAaY = i7;
        m43250zyhKqkFVOX(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iM43245zyhKqkFVOX2 = m43245zyhKqkFVOX(bArr, i2, zzkvVar);
            int i9 = zzkvVar.f46522zyhKqkFVOX;
            if (i9 == i6) {
                i8 = i9;
                i2 = iM43245zyhKqkFVOX2;
                break;
            }
            i2 = m43241RSAaYbLdHgwGP(i9, bArr, iM43245zyhKqkFVOX2, i3, zzoiVarM43577EcrQTnpuWeUzy, zzkvVar);
            i8 = i9;
        }
        zzkvVar.f46523oBRSAaY--;
        if (i2 > i3 || i8 != i6) {
            throw new zzmq("Failed to parse the message.");
        }
        zzoiVar.m43586YbLdHgwGPDjtfZsN(i, zzoiVarM43577EcrQTnpuWeUzy);
        return i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m43242qkFVOXoB(byte[] bArr, int i, zzmn zzmnVar, zzkv zzkvVar) throws zzmq {
        zzmf zzmfVar = (zzmf) zzmnVar;
        int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, i, zzkvVar);
        int i2 = zzkvVar.f46522zyhKqkFVOX + iM43245zyhKqkFVOX;
        while (iM43245zyhKqkFVOX < i2) {
            iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, iM43245zyhKqkFVOX, zzkvVar);
            zzmfVar.m43428jtfZsNJMlC(zzkvVar.f46522zyhKqkFVOX);
        }
        if (iM43245zyhKqkFVOX == i2) {
            return iM43245zyhKqkFVOX;
        }
        throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m43243ixm(byte[] bArr, int i, zzkv zzkvVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzkvVar.f46519EcrQTnpuWeUzy = j;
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
        zzkvVar.f46519EcrQTnpuWeUzy = j2;
        return i3;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m43244puWeUzyhK(zznw zznwVar, byte[] bArr, int i, int i2, zzkv zzkvVar) throws zzmq {
        Object objMo43505zyhKqkFVOX = zznwVar.mo43505zyhKqkFVOX();
        int iM43238fZsNJMl = m43238fZsNJMl(objMo43505zyhKqkFVOX, zznwVar, bArr, i, i2, zzkvVar);
        zznwVar.mo43485EcrQTnpuWeUzy(objMo43505zyhKqkFVOX);
        zzkvVar.f46521ixm = objMo43505zyhKqkFVOX;
        return iM43238fZsNJMl;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m43245zyhKqkFVOX(byte[] bArr, int i, zzkv zzkvVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m43235EcrQTnpuWeUzy(b, bArr, i2, zzkvVar);
        }
        zzkvVar.f46522zyhKqkFVOX = b;
        return i2;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m43246YbLdHgwGPDjtfZsN(Object obj, zznw zznwVar, byte[] bArr, int i, int i2, int i3, zzkv zzkvVar) throws zzmq {
        int i4 = zzkvVar.f46523oBRSAaY + 1;
        zzkvVar.f46523oBRSAaY = i4;
        m43250zyhKqkFVOX(i4);
        int iM43493VOXoBRSAa = ((zzno) zznwVar).m43493VOXoBRSAa(obj, bArr, i, i2, i3, zzkvVar);
        zzkvVar.f46523oBRSAaY--;
        zzkvVar.f46521ixm = obj;
        return iM43493VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m43247zyhKq(zznw zznwVar, int i, byte[] bArr, int i2, int i3, zzmn zzmnVar, zzkv zzkvVar) throws zzmq {
        int iM43244puWeUzyhK = m43244puWeUzyhK(zznwVar, bArr, i2, i3, zzkvVar);
        zzmnVar.add(zzkvVar.f46521ixm);
        while (iM43244puWeUzyhK < i3) {
            int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, iM43244puWeUzyhK, zzkvVar);
            if (i != zzkvVar.f46522zyhKqkFVOX) {
                break;
            }
            iM43244puWeUzyhK = m43244puWeUzyhK(zznwVar, bArr, iM43245zyhKqkFVOX, i3, zzkvVar);
            zzmnVar.add(zzkvVar.f46521ixm);
        }
        return iM43244puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m43248jtfZsNJMlC(byte[] bArr, int i, zzkv zzkvVar) throws zzmq {
        int i2;
        int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, i, zzkvVar);
        int i3 = zzkvVar.f46522zyhKqkFVOX;
        if (i3 < 0) {
            throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 == 0) {
            zzkvVar.f46521ixm = "";
            return iM43245zyhKqkFVOX;
        }
        int i4 = zzor.f46720zyhKqkFVOX;
        int length = bArr.length;
        if ((((length - iM43245zyhKqkFVOX) - i3) | iM43245zyhKqkFVOX | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM43245zyhKqkFVOX), Integer.valueOf(i3)));
        }
        int i5 = iM43245zyhKqkFVOX + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (iM43245zyhKqkFVOX < i5) {
            byte b = bArr[iM43245zyhKqkFVOX];
            if (!zzop.m43631zyhKqkFVOX(b)) {
                break;
            }
            iM43245zyhKqkFVOX++;
            cArr[i6] = (char) b;
            i6++;
        }
        int i7 = i6;
        while (iM43245zyhKqkFVOX < i5) {
            int i8 = iM43245zyhKqkFVOX + 1;
            byte b2 = bArr[iM43245zyhKqkFVOX];
            if (zzop.m43631zyhKqkFVOX(b2)) {
                cArr[i7] = (char) b2;
                i7++;
                iM43245zyhKqkFVOX = i8;
                while (iM43245zyhKqkFVOX < i5) {
                    byte b3 = bArr[iM43245zyhKqkFVOX];
                    if (!zzop.m43631zyhKqkFVOX(b3)) {
                        break;
                    }
                    iM43245zyhKqkFVOX++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
            } else {
                if (b2 < -32) {
                    if (i8 >= i5) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    i2 = i7 + 1;
                    iM43245zyhKqkFVOX += 2;
                    zzop.m43628EcrQTnpuWeUzy(b2, bArr[i8], cArr, i7);
                } else if (b2 < -16) {
                    if (i8 >= i5 - 1) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    i2 = i7 + 1;
                    int i9 = iM43245zyhKqkFVOX + 2;
                    iM43245zyhKqkFVOX += 3;
                    zzop.m43630ixm(b2, bArr[i8], bArr[i9], cArr, i7);
                } else {
                    if (i8 >= i5 - 2) {
                        throw new zzmq("Protocol message had invalid UTF-8.");
                    }
                    byte b4 = bArr[i8];
                    int i10 = iM43245zyhKqkFVOX + 3;
                    byte b5 = bArr[iM43245zyhKqkFVOX + 2];
                    iM43245zyhKqkFVOX += 4;
                    zzop.m43629RSAaYb(b2, b4, b5, bArr[i10], cArr, i7);
                    i7 += 2;
                }
                i7 = i2;
            }
        }
        zzkvVar.f46521ixm = new String(cArr, 0, i7);
        return i5;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m43249qkFVOXoBRSAaY(byte[] bArr, int i, zzkv zzkvVar) throws zzmq {
        int iM43245zyhKqkFVOX = m43245zyhKqkFVOX(bArr, i, zzkvVar);
        int i2 = zzkvVar.f46522zyhKqkFVOX;
        if (i2 < 0) {
            throw new zzmq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iM43245zyhKqkFVOX) {
            throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzkvVar.f46521ixm = zzlg.f46534EcrQTnpuWeUz;
            return iM43245zyhKqkFVOX;
        }
        zzkvVar.f46521ixm = zzlg.m43269zyhKq(bArr, iM43245zyhKqkFVOX, i2);
        return iM43245zyhKqkFVOX + i2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m43250zyhKqkFVOX(int i) throws zzmq {
        if (i >= f46524zyhKqkFVOX) {
            throw new zzmq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m43251oBRSAaY(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
