package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okio.Utf8;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1395wp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f20245zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static abstract class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static int m21756fZsNJMl(ByteBuffer byteBuffer, int i, int i2) {
            int iM21737DjtfZs = i + AbstractC1395wp.m21737DjtfZs(byteBuffer, i, i2);
            while (iM21737DjtfZs < i2) {
                int i3 = iM21737DjtfZs + 1;
                byte b = byteBuffer.get(iM21737DjtfZs);
                if (b >= 0) {
                    iM21737DjtfZs = i3;
                } else if (b < -32) {
                    if (i3 >= i2) {
                        return b;
                    }
                    if (b < -62 || byteBuffer.get(i3) > -65) {
                        return -1;
                    }
                    iM21737DjtfZs += 2;
                } else {
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return AbstractC1395wp.m21740EcrQTnpuWeU(byteBuffer, b, i3, i2 - i3);
                        }
                        int i4 = iM21737DjtfZs + 2;
                        byte b2 = byteBuffer.get(i3);
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = iM21737DjtfZs + 3;
                            if (byteBuffer.get(i4) <= -65) {
                                iM21737DjtfZs += 4;
                                if (byteBuffer.get(i5) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return AbstractC1395wp.m21740EcrQTnpuWeU(byteBuffer, b, i3, i2 - i3);
                    }
                    int i6 = iM21737DjtfZs + 2;
                    byte b3 = byteBuffer.get(i3);
                    if (b3 > -65 || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || byteBuffer.get(i6) > -65))) {
                        return -1;
                    }
                    iM21737DjtfZs += 3;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract String mo21757EcrQTnpuWeUzy(byte[] bArr, int i, int i2);

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public abstract int mo21758DjtfZs(int i, ByteBuffer byteBuffer, int i2, int i3);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract String mo21759RSAaYb(ByteBuffer byteBuffer, int i, int i2);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public abstract int mo21760lCixm(int i, byte[] bArr, int i2, int i3);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String m21761ixm(ByteBuffer byteBuffer, int i, int i2) throws T {
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!zyhKqkFVOX.m21782zyhKq(b)) {
                    break;
                }
                i++;
                zyhKqkFVOX.m21775lCixm(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (zyhKqkFVOX.m21782zyhKq(b2)) {
                    int i7 = i5 + 1;
                    zyhKqkFVOX.m21775lCixm(b2, cArr, i5);
                    while (i6 < i3) {
                        byte b3 = byteBuffer.get(i6);
                        if (!zyhKqkFVOX.m21782zyhKq(b3)) {
                            break;
                        }
                        i6++;
                        zyhKqkFVOX.m21775lCixm(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i6;
                } else if (zyhKqkFVOX.m21774EcrQTnpuWeU(b2)) {
                    if (i6 >= i3) {
                        throw T.m18878RSAaYb();
                    }
                    i += 2;
                    zyhKqkFVOX.m21781YbLdHgwGPDjtfZsN(b2, byteBuffer.get(i6), cArr, i5);
                    i5++;
                } else if (zyhKqkFVOX.m21776RSAaYbLdHgwGP(b2)) {
                    if (i6 >= i3 - 1) {
                        throw T.m18878RSAaYb();
                    }
                    int i8 = i + 2;
                    i += 3;
                    zyhKqkFVOX.m21773fZsNJMl(b2, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw T.m18878RSAaYb();
                    }
                    byte b4 = byteBuffer.get(i6);
                    int i9 = i + 3;
                    byte b5 = byteBuffer.get(i + 2);
                    i += 4;
                    zyhKqkFVOX.m21779puWeUzyhK(b2, b4, b5, byteBuffer.get(i9), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int m21762puWeUzyhK(int i, ByteBuffer byteBuffer, int i2, int i3) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? mo21758DjtfZs(i, byteBuffer, i2, i3) : m21764YbLdHgwGPDjtfZsN(i, byteBuffer, i2, i3);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return mo21760lCixm(i, byteBuffer.array(), i2 + iArrayOffset, iArrayOffset + i3);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m21763zyhKqkFVOX(ByteBuffer byteBuffer, int i, int i2) {
            if (byteBuffer.hasArray()) {
                return mo21757EcrQTnpuWeUzy(byteBuffer.array(), byteBuffer.arrayOffset() + i, i2);
            }
            return byteBuffer.isDirect() ? mo21759RSAaYb(byteBuffer, i, i2) : m21761ixm(byteBuffer, i, i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int m21764YbLdHgwGPDjtfZsN(int i, ByteBuffer byteBuffer, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = byteBuffer.get(i2);
                        if (i6 >= i3) {
                            return AbstractC1395wp.m21750zyhKq(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = byteBuffer.get(i2);
                    if (i4 >= i3) {
                        return AbstractC1395wp.m21750zyhKq(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = byteBuffer.get(i4);
                    if (i7 >= i3) {
                        return AbstractC1395wp.m21743RSAaYbLdHgwGP(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return m21756fZsNJMl(byteBuffer, i2, i3);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final boolean m21765jtfZsNJMlC(ByteBuffer byteBuffer, int i, int i2) {
            return m21762puWeUzyhK(0, byteBuffer, i, i2) == 0;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean m21766qkFVOXoBRSAaY(byte[] bArr, int i, int i2) {
            return mo21760lCixm(0, bArr, i, i2) == 0;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public abstract int mo21767oBRSAaY(CharSequence charSequence, byte[] bArr, int i, int i2);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb extends IllegalArgumentException {
        public RSAaYb(int i, int i2) {
            super("Unpaired surrogate at index " + i + " of " + i2);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm extends EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static int m21768qkFVOXoB(byte[] bArr, int i, int i2) {
            while (i < i2 && bArr[i] >= 0) {
                i++;
            }
            if (i >= i2) {
                return 0;
            }
            return m21769zyhKq(bArr, i, i2);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static int m21769zyhKq(byte[] bArr, int i, int i2) {
            while (i < i2) {
                int i3 = i + 1;
                byte b = bArr[i];
                if (b < 0) {
                    if (b < -32) {
                        if (i3 >= i2) {
                            return b;
                        }
                        if (b >= -62) {
                            i += 2;
                            if (bArr[i3] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b >= -16) {
                        if (i3 >= i2 - 2) {
                            return AbstractC1395wp.m21754zyhKqkFVOX(bArr, i3, i2);
                        }
                        int i4 = i + 2;
                        byte b2 = bArr[i3];
                        if (b2 <= -65 && (((b << 28) + (b2 + 112)) >> 30) == 0) {
                            int i5 = i + 3;
                            if (bArr[i4] <= -65) {
                                i += 4;
                                if (bArr[i5] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i3 >= i2 - 1) {
                        return AbstractC1395wp.m21754zyhKqkFVOX(bArr, i3, i2);
                    }
                    int i6 = i + 2;
                    byte b3 = bArr[i3];
                    if (b3 <= -65 && ((b != -32 || b3 >= -96) && (b != -19 || b3 < -96))) {
                        i += 3;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                i = i3;
            }
            return 0;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public String mo21757EcrQTnpuWeUzy(byte[] bArr, int i, int i2) throws T {
            if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (!zyhKqkFVOX.m21782zyhKq(b)) {
                    break;
                }
                i++;
                zyhKqkFVOX.m21775lCixm(b, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (zyhKqkFVOX.m21782zyhKq(b2)) {
                    int i7 = i5 + 1;
                    zyhKqkFVOX.m21775lCixm(b2, cArr, i5);
                    while (i6 < i3) {
                        byte b3 = bArr[i6];
                        if (!zyhKqkFVOX.m21782zyhKq(b3)) {
                            break;
                        }
                        i6++;
                        zyhKqkFVOX.m21775lCixm(b3, cArr, i7);
                        i7++;
                    }
                    i5 = i7;
                    i = i6;
                } else if (zyhKqkFVOX.m21774EcrQTnpuWeU(b2)) {
                    if (i6 >= i3) {
                        throw T.m18878RSAaYb();
                    }
                    i += 2;
                    zyhKqkFVOX.m21781YbLdHgwGPDjtfZsN(b2, bArr[i6], cArr, i5);
                    i5++;
                } else if (zyhKqkFVOX.m21776RSAaYbLdHgwGP(b2)) {
                    if (i6 >= i3 - 1) {
                        throw T.m18878RSAaYb();
                    }
                    int i8 = i + 2;
                    i += 3;
                    zyhKqkFVOX.m21773fZsNJMl(b2, bArr[i6], bArr[i8], cArr, i5);
                    i5++;
                } else {
                    if (i6 >= i3 - 2) {
                        throw T.m18878RSAaYb();
                    }
                    byte b4 = bArr[i6];
                    int i9 = i + 3;
                    byte b5 = bArr[i + 2];
                    i += 4;
                    zyhKqkFVOX.m21779puWeUzyhK(b2, b4, b5, bArr[i9], cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public int mo21758DjtfZs(int i, ByteBuffer byteBuffer, int i2, int i3) {
            return m21764YbLdHgwGPDjtfZsN(i, byteBuffer, i2, i3);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public String mo21759RSAaYb(ByteBuffer byteBuffer, int i, int i2) {
            return m21761ixm(byteBuffer, i, i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo21760lCixm(int i, byte[] bArr, int i2, int i3) {
            byte b;
            int i4;
            int i5;
            if (i != 0) {
                if (i2 >= i3) {
                    return i;
                }
                byte b2 = (byte) i;
                if (b2 < -32) {
                    if (b2 >= -62) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                if (b2 < -16) {
                    byte b3 = (byte) (~(i >> 8));
                    if (b3 == 0) {
                        int i6 = i2 + 1;
                        byte b4 = bArr[i2];
                        if (i6 >= i3) {
                            return AbstractC1395wp.m21750zyhKq(b2, b4);
                        }
                        i2 = i6;
                        b3 = b4;
                    }
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i5 = i2 + 1;
                    }
                    return -1;
                }
                byte b5 = (byte) (~(i >> 8));
                if (b5 == 0) {
                    i4 = i2 + 1;
                    b5 = bArr[i2];
                    if (i4 >= i3) {
                        return AbstractC1395wp.m21750zyhKq(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i >> 16);
                    i4 = i2;
                }
                if (b == 0) {
                    int i7 = i4 + 1;
                    byte b6 = bArr[i4];
                    if (i7 >= i3) {
                        return AbstractC1395wp.m21743RSAaYbLdHgwGP(b2, b5, b6);
                    }
                    b = b6;
                    i4 = i7;
                }
                if (b5 <= -65 && (((b2 << 28) + (b5 + 112)) >> 30) == 0 && b <= -65) {
                    i2 = i4 + 1;
                }
                return -1;
                i2 = i5;
            }
            return m21768qkFVOXoB(bArr, i2, i3);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo21767oBRSAaY(CharSequence charSequence, byte[] bArr, int i, int i2) {
            int i3;
            int i4;
            char cCharAt;
            int length = charSequence.length();
            int i5 = i2 + i;
            int i6 = 0;
            while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = charSequence.charAt(i6)) < 128) {
                bArr[i4] = (byte) cCharAt;
                i6++;
            }
            if (i6 == length) {
                return i + length;
            }
            int i7 = i + i6;
            while (i6 < length) {
                char cCharAt2 = charSequence.charAt(i6);
                if (cCharAt2 < 128 && i7 < i5) {
                    bArr[i7] = (byte) cCharAt2;
                    i7++;
                } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                    int i8 = i7 + 1;
                    bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                    i7 += 2;
                    bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                        if (i7 > i5 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i6 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new RSAaYb(i6, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i7);
                        }
                        int i9 = i6 + 1;
                        if (i9 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i10 = i7 + 3;
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i7 += 4;
                                bArr[i10] = (byte) ((codePoint & 63) | 128);
                                i6 = i9;
                            } else {
                                i6 = i9;
                            }
                        }
                        throw new RSAaYb(i6 - 1, length);
                    }
                    bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i11 = i7 + 2;
                    bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i7 += 3;
                    bArr[i11] = (byte) ((cCharAt2 & '?') | 128);
                }
                i6++;
            }
            return i7;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX {
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static char m21771DjtfZs(int i) {
            return (char) ((i >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static void m21773fZsNJMl(byte b, byte b2, byte b3, char[] cArr, int i) throws T {
            if (m21777qkFVOXoB(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m21777qkFVOXoB(b3)))) {
                throw T.m18878RSAaYb();
            }
            cArr[i] = (char) (((b & 15) << 12) | (m21785OXoBRSAaYbL(b2) << 6) | m21785OXoBRSAaYbL(b3));
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static boolean m21774EcrQTnpuWeU(byte b) {
            return b < -32;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static void m21775lCixm(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static boolean m21776RSAaYbLdHgwGP(byte b) {
            return b < -16;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static boolean m21777qkFVOXoB(byte b) {
            return b > -65;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static void m21779puWeUzyhK(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws T {
            if (m21777qkFVOXoB(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m21777qkFVOXoB(b3) || m21777qkFVOXoB(b4)) {
                throw T.m18878RSAaYb();
            }
            int iM21785OXoBRSAaYbL = ((b & 7) << 18) | (m21785OXoBRSAaYbL(b2) << 12) | (m21785OXoBRSAaYbL(b3) << 6) | m21785OXoBRSAaYbL(b4);
            cArr[i] = m21771DjtfZs(iM21785OXoBRSAaYbL);
            cArr[i + 1] = m21786zyhKqkFVOX(iM21785OXoBRSAaYbL);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static void m21781YbLdHgwGPDjtfZsN(byte b, byte b2, char[] cArr, int i) throws T {
            if (b < -62 || m21777qkFVOXoB(b2)) {
                throw T.m18878RSAaYb();
            }
            cArr[i] = (char) (((b & 31) << 6) | m21785OXoBRSAaYbL(b2));
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static boolean m21782zyhKq(byte b) {
            return b >= 0;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public static int m21785OXoBRSAaYbL(byte b) {
            return b & Utf8.REPLACEMENT_BYTE;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static char m21786zyhKqkFVOX(int i) {
            return (char) ((i & 1023) + Utf8.LOG_SURROGATE_HEADER);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wp$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static final class oBRSAaY extends EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static int m21788EcrQTnpuWeU(long j, int i) {
            if (i < 16) {
                return 0;
            }
            int i2 = (int) ((-j) & 7);
            int i3 = i2;
            while (i3 > 0) {
                long j2 = 1 + j;
                if (Uo.m19109sNJMlCixm(j) < 0) {
                    return i2 - i3;
                }
                i3--;
                j = j2;
            }
            int i4 = i - i2;
            while (i4 >= 8 && (Uo.m19137jtfZsNJMlC(j) & (-9187201950435737472L)) == 0) {
                j += 8;
                i4 -= 8;
            }
            return i - i4;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public static int m21789DjtfZsNJMl(byte[] bArr, int i, long j, int i2) {
            if (i2 == 0) {
                return AbstractC1395wp.m21744qkFVOXoB(i);
            }
            if (i2 == 1) {
                return AbstractC1395wp.m21750zyhKq(i, Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j));
            }
            if (i2 == 2) {
                return AbstractC1395wp.m21743RSAaYbLdHgwGP(i, Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j), Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j + 1));
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static int m21790RSAaYbLdHgwGP(byte[] bArr, long j, int i) {
            int iM21794zyhKqkFVOX = m21794zyhKqkFVOX(bArr, j, i);
            int i2 = i - iM21794zyhKqkFVOX;
            long j2 = j + ((long) iM21794zyhKqkFVOX);
            while (true) {
                byte bM19128AaYbLdHgwGPDjtfZ = 0;
                while (i2 > 0) {
                    long j3 = j2 + 1;
                    bM19128AaYbLdHgwGPDjtfZ = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                    if (bM19128AaYbLdHgwGPDjtfZ < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bM19128AaYbLdHgwGPDjtfZ < -32) {
                    if (i3 == 0) {
                        return bM19128AaYbLdHgwGPDjtfZ;
                    }
                    i2 -= 2;
                    if (bM19128AaYbLdHgwGPDjtfZ >= -62) {
                        long j4 = 1 + j2;
                        if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (bM19128AaYbLdHgwGPDjtfZ >= -16) {
                    if (i3 < 3) {
                        return m21789DjtfZsNJMl(bArr, bM19128AaYbLdHgwGPDjtfZ, j2, i3);
                    }
                    i2 -= 4;
                    long j5 = 1 + j2;
                    byte bM19128AaYbLdHgwGPDjtfZ2 = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                    if (bM19128AaYbLdHgwGPDjtfZ2 <= -65 && (((bM19128AaYbLdHgwGPDjtfZ << 28) + (bM19128AaYbLdHgwGPDjtfZ2 + 112)) >> 30) == 0) {
                        long j6 = 2 + j2;
                        if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j5) <= -65) {
                            j2 += 3;
                            if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j6) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i3 < 2) {
                    return m21789DjtfZsNJMl(bArr, bM19128AaYbLdHgwGPDjtfZ, j2, i3);
                }
                i2 -= 3;
                long j7 = 1 + j2;
                byte bM19128AaYbLdHgwGPDjtfZ3 = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                if (bM19128AaYbLdHgwGPDjtfZ3 <= -65 && ((bM19128AaYbLdHgwGPDjtfZ != -32 || bM19128AaYbLdHgwGPDjtfZ3 >= -96) && (bM19128AaYbLdHgwGPDjtfZ != -19 || bM19128AaYbLdHgwGPDjtfZ3 < -96))) {
                    j2 += 2;
                    if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j7) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static boolean m21791qkFVOXoB() {
            return Uo.m19117Cixm() && Uo.m19104XoBRSAaYbLdHgw();
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static int m21792zyhKq(long j, int i) {
            int iM21788EcrQTnpuWeU = m21788EcrQTnpuWeU(j, i);
            long j2 = j + ((long) iM21788EcrQTnpuWeU);
            int i2 = i - iM21788EcrQTnpuWeU;
            while (true) {
                byte bM19109sNJMlCixm = 0;
                while (i2 > 0) {
                    long j3 = j2 + 1;
                    bM19109sNJMlCixm = Uo.m19109sNJMlCixm(j2);
                    if (bM19109sNJMlCixm < 0) {
                        j2 = j3;
                        break;
                    }
                    i2--;
                    j2 = j3;
                }
                if (i2 == 0) {
                    return 0;
                }
                int i3 = i2 - 1;
                if (bM19109sNJMlCixm < -32) {
                    if (i3 == 0) {
                        return bM19109sNJMlCixm;
                    }
                    i2 -= 2;
                    if (bM19109sNJMlCixm >= -62) {
                        long j4 = 1 + j2;
                        if (Uo.m19109sNJMlCixm(j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (bM19109sNJMlCixm >= -16) {
                    if (i3 < 3) {
                        return m21793OXoBRSAaYbL(j2, bM19109sNJMlCixm, i3);
                    }
                    i2 -= 4;
                    long j5 = 1 + j2;
                    byte bM19109sNJMlCixm2 = Uo.m19109sNJMlCixm(j2);
                    if (bM19109sNJMlCixm2 <= -65 && (((bM19109sNJMlCixm << 28) + (bM19109sNJMlCixm2 + 112)) >> 30) == 0) {
                        long j6 = 2 + j2;
                        if (Uo.m19109sNJMlCixm(j5) <= -65) {
                            j2 += 3;
                            if (Uo.m19109sNJMlCixm(j6) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i3 < 2) {
                    return m21793OXoBRSAaYbL(j2, bM19109sNJMlCixm, i3);
                }
                i2 -= 3;
                long j7 = 1 + j2;
                byte bM19109sNJMlCixm3 = Uo.m19109sNJMlCixm(j2);
                if (bM19109sNJMlCixm3 <= -65 && ((bM19109sNJMlCixm != -32 || bM19109sNJMlCixm3 >= -96) && (bM19109sNJMlCixm != -19 || bM19109sNJMlCixm3 < -96))) {
                    j2 += 2;
                    if (Uo.m19109sNJMlCixm(j7) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public static int m21793OXoBRSAaYbL(long j, int i, int i2) {
            if (i2 == 0) {
                return AbstractC1395wp.m21744qkFVOXoB(i);
            }
            if (i2 == 1) {
                return AbstractC1395wp.m21750zyhKq(i, Uo.m19109sNJMlCixm(j));
            }
            if (i2 == 2) {
                return AbstractC1395wp.m21743RSAaYbLdHgwGP(i, Uo.m19109sNJMlCixm(j), Uo.m19109sNJMlCixm(j + 1));
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static int m21794zyhKqkFVOX(byte[] bArr, long j, int i) {
            int i2 = 0;
            if (i < 16) {
                return 0;
            }
            int i3 = 8 - (((int) j) & 7);
            while (i2 < i3) {
                long j2 = 1 + j;
                if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j2;
            }
            while (true) {
                int i4 = i2 + 8;
                if (i4 > i || (Uo.m19105zyhKqkFVO(bArr, Uo.f17985puWeUzyhK + j) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j += 8;
                i2 = i4;
            }
            while (i2 < i) {
                long j3 = j + 1;
                if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j) < 0) {
                    return i2;
                }
                i2++;
                j = j3;
            }
            return i;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public String mo21757EcrQTnpuWeUzy(byte[] bArr, int i, int i2) throws T {
            Charset charset = J.f17061EcrQTnpuWeUzy;
            String str = new String(bArr, i, i2, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                throw T.m18878RSAaYb();
            }
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        
            if (com.dev47apps.obsdroidcam.Uo.m19109sNJMlCixm(r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
        
            if (com.dev47apps.obsdroidcam.Uo.m19109sNJMlCixm(r2) > (-65)) goto L59;
         */
        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo21758DjtfZs(int i, ByteBuffer byteBuffer, int i2, int i3) {
            long j;
            byte bM19109sNJMlCixm = 0;
            if ((i2 | i3 | (byteBuffer.limit() - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long jM19124YbLdHgwGPDjtfZsN = Uo.m19124YbLdHgwGPDjtfZsN(byteBuffer) + ((long) i2);
            long j2 = ((long) (i3 - i2)) + jM19124YbLdHgwGPDjtfZsN;
            if (i != 0) {
                if (jM19124YbLdHgwGPDjtfZsN >= j2) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j3 = 1 + jM19124YbLdHgwGPDjtfZsN;
                        if (Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN) <= -65) {
                            jM19124YbLdHgwGPDjtfZsN = j3;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bM19109sNJMlCixm2 = (byte) (~(i >> 8));
                    if (bM19109sNJMlCixm2 == 0) {
                        long j4 = jM19124YbLdHgwGPDjtfZsN + 1;
                        bM19109sNJMlCixm2 = Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN);
                        if (j4 >= j2) {
                            return AbstractC1395wp.m21750zyhKq(b, bM19109sNJMlCixm2);
                        }
                        jM19124YbLdHgwGPDjtfZsN = j4;
                    }
                    if (bM19109sNJMlCixm2 <= -65 && ((b != -32 || bM19109sNJMlCixm2 >= -96) && (b != -19 || bM19109sNJMlCixm2 < -96))) {
                        j = jM19124YbLdHgwGPDjtfZsN + 1;
                    }
                    return -1;
                }
                byte bM19109sNJMlCixm3 = (byte) (~(i >> 8));
                if (bM19109sNJMlCixm3 == 0) {
                    long j5 = jM19124YbLdHgwGPDjtfZsN + 1;
                    bM19109sNJMlCixm3 = Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN);
                    if (j5 >= j2) {
                        return AbstractC1395wp.m21750zyhKq(b, bM19109sNJMlCixm3);
                    }
                    jM19124YbLdHgwGPDjtfZsN = j5;
                } else {
                    bM19109sNJMlCixm = (byte) (i >> 16);
                }
                if (bM19109sNJMlCixm == 0) {
                    long j6 = jM19124YbLdHgwGPDjtfZsN + 1;
                    bM19109sNJMlCixm = Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN);
                    if (j6 >= j2) {
                        return AbstractC1395wp.m21743RSAaYbLdHgwGP(b, bM19109sNJMlCixm3, bM19109sNJMlCixm);
                    }
                    jM19124YbLdHgwGPDjtfZsN = j6;
                }
                if (bM19109sNJMlCixm3 <= -65 && (((b << 28) + (bM19109sNJMlCixm3 + 112)) >> 30) == 0 && bM19109sNJMlCixm <= -65) {
                    j = jM19124YbLdHgwGPDjtfZsN + 1;
                }
                return -1;
                jM19124YbLdHgwGPDjtfZsN = j;
            }
            return m21792zyhKq(jM19124YbLdHgwGPDjtfZsN, (int) (j2 - jM19124YbLdHgwGPDjtfZsN));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public String mo21759RSAaYb(ByteBuffer byteBuffer, int i, int i2) throws T {
            int i3;
            if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long jM19124YbLdHgwGPDjtfZsN = Uo.m19124YbLdHgwGPDjtfZsN(byteBuffer) + ((long) i);
            long j = ((long) i2) + jM19124YbLdHgwGPDjtfZsN;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (jM19124YbLdHgwGPDjtfZsN < j) {
                byte bM19109sNJMlCixm = Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN);
                if (!zyhKqkFVOX.m21782zyhKq(bM19109sNJMlCixm)) {
                    break;
                }
                jM19124YbLdHgwGPDjtfZsN++;
                zyhKqkFVOX.m21775lCixm(bM19109sNJMlCixm, cArr, i4);
                i4++;
            }
            int i5 = i4;
            while (jM19124YbLdHgwGPDjtfZsN < j) {
                long j2 = jM19124YbLdHgwGPDjtfZsN + 1;
                byte bM19109sNJMlCixm2 = Uo.m19109sNJMlCixm(jM19124YbLdHgwGPDjtfZsN);
                if (zyhKqkFVOX.m21782zyhKq(bM19109sNJMlCixm2)) {
                    i3 = i5 + 1;
                    zyhKqkFVOX.m21775lCixm(bM19109sNJMlCixm2, cArr, i5);
                    while (j2 < j) {
                        byte bM19109sNJMlCixm3 = Uo.m19109sNJMlCixm(j2);
                        if (!zyhKqkFVOX.m21782zyhKq(bM19109sNJMlCixm3)) {
                            break;
                        }
                        j2++;
                        zyhKqkFVOX.m21775lCixm(bM19109sNJMlCixm3, cArr, i3);
                        i3++;
                    }
                    jM19124YbLdHgwGPDjtfZsN = j2;
                } else if (zyhKqkFVOX.m21774EcrQTnpuWeU(bM19109sNJMlCixm2)) {
                    if (j2 >= j) {
                        throw T.m18878RSAaYb();
                    }
                    jM19124YbLdHgwGPDjtfZsN += 2;
                    zyhKqkFVOX.m21781YbLdHgwGPDjtfZsN(bM19109sNJMlCixm2, Uo.m19109sNJMlCixm(j2), cArr, i5);
                    i5++;
                } else if (zyhKqkFVOX.m21776RSAaYbLdHgwGP(bM19109sNJMlCixm2)) {
                    if (j2 >= j - 1) {
                        throw T.m18878RSAaYb();
                    }
                    long j3 = 2 + jM19124YbLdHgwGPDjtfZsN;
                    jM19124YbLdHgwGPDjtfZsN += 3;
                    i3 = i5 + 1;
                    zyhKqkFVOX.m21773fZsNJMl(bM19109sNJMlCixm2, Uo.m19109sNJMlCixm(j2), Uo.m19109sNJMlCixm(j3), cArr, i5);
                } else {
                    if (j2 >= j - 2) {
                        throw T.m18878RSAaYb();
                    }
                    byte bM19109sNJMlCixm4 = Uo.m19109sNJMlCixm(j2);
                    long j4 = jM19124YbLdHgwGPDjtfZsN + 3;
                    byte bM19109sNJMlCixm5 = Uo.m19109sNJMlCixm(2 + jM19124YbLdHgwGPDjtfZsN);
                    jM19124YbLdHgwGPDjtfZsN += 4;
                    zyhKqkFVOX.m21779puWeUzyhK(bM19109sNJMlCixm2, bM19109sNJMlCixm4, bM19109sNJMlCixm5, Uo.m19109sNJMlCixm(j4), cArr, i5);
                    i5 += 2;
                }
                i5 = i3;
            }
            return new String(cArr, 0, i5);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.dev47apps.obsdroidcam.Uo.m19128AaYbLdHgwGPDjtfZ(r13, r2) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.dev47apps.obsdroidcam.Uo.m19128AaYbLdHgwGPDjtfZ(r13, r2) > (-65)) goto L59;
         */
        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo21760lCixm(int i, byte[] bArr, int i2, int i3) {
            long j;
            byte bM19128AaYbLdHgwGPDjtfZ = 0;
            if ((i2 | i3 | (bArr.length - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            long j2 = i2;
            long j3 = i3;
            if (i != 0) {
                if (j2 >= j3) {
                    return i;
                }
                byte b = (byte) i;
                if (b < -32) {
                    if (b >= -62) {
                        long j4 = 1 + j2;
                        if (Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2) <= -65) {
                            j2 = j4;
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    byte bM19128AaYbLdHgwGPDjtfZ2 = (byte) (~(i >> 8));
                    if (bM19128AaYbLdHgwGPDjtfZ2 == 0) {
                        long j5 = j2 + 1;
                        bM19128AaYbLdHgwGPDjtfZ2 = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                        if (j5 >= j3) {
                            return AbstractC1395wp.m21750zyhKq(b, bM19128AaYbLdHgwGPDjtfZ2);
                        }
                        j2 = j5;
                    }
                    if (bM19128AaYbLdHgwGPDjtfZ2 <= -65 && ((b != -32 || bM19128AaYbLdHgwGPDjtfZ2 >= -96) && (b != -19 || bM19128AaYbLdHgwGPDjtfZ2 < -96))) {
                        j = j2 + 1;
                    }
                    return -1;
                }
                byte bM19128AaYbLdHgwGPDjtfZ3 = (byte) (~(i >> 8));
                if (bM19128AaYbLdHgwGPDjtfZ3 == 0) {
                    long j6 = j2 + 1;
                    bM19128AaYbLdHgwGPDjtfZ3 = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                    if (j6 >= j3) {
                        return AbstractC1395wp.m21750zyhKq(b, bM19128AaYbLdHgwGPDjtfZ3);
                    }
                    j2 = j6;
                } else {
                    bM19128AaYbLdHgwGPDjtfZ = (byte) (i >> 16);
                }
                if (bM19128AaYbLdHgwGPDjtfZ == 0) {
                    long j7 = j2 + 1;
                    bM19128AaYbLdHgwGPDjtfZ = Uo.m19128AaYbLdHgwGPDjtfZ(bArr, j2);
                    if (j7 >= j3) {
                        return AbstractC1395wp.m21743RSAaYbLdHgwGP(b, bM19128AaYbLdHgwGPDjtfZ3, bM19128AaYbLdHgwGPDjtfZ);
                    }
                    j2 = j7;
                }
                if (bM19128AaYbLdHgwGPDjtfZ3 <= -65 && (((b << 28) + (bM19128AaYbLdHgwGPDjtfZ3 + 112)) >> 30) == 0 && bM19128AaYbLdHgwGPDjtfZ <= -65) {
                    j = j2 + 1;
                }
                return -1;
                j2 = j;
            }
            return m21790RSAaYbLdHgwGP(bArr, j2, (int) (j3 - j2));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1395wp.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo21767oBRSAaY(CharSequence charSequence, byte[] bArr, int i, int i2) {
            long j;
            long j2;
            long j3;
            int i3;
            char cCharAt;
            long j4 = i;
            long j5 = ((long) i2) + j4;
            int length = charSequence.length();
            if (length > i2 || bArr.length - i2 < i) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i + i2));
            }
            int i4 = 0;
            while (true) {
                j = 1;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                Uo.m19095xb13f1487(bArr, j4, (byte) cCharAt);
                i4++;
                j4 = 1 + j4;
            }
            if (i4 == length) {
                return (int) j4;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 < 128 && j4 < j5) {
                    Uo.m19095xb13f1487(bArr, j4, (byte) cCharAt2);
                    j3 = j5;
                    j2 = j;
                    j4 += j;
                } else if (cCharAt2 >= 2048 || j4 > j5 - 2) {
                    j2 = j;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j4 > j5 - 3) {
                        j3 = j5;
                        if (j4 > j3 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                throw new RSAaYb(i4, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j4);
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt3 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                Uo.m19095xb13f1487(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                Uo.m19095xb13f1487(bArr, j4 + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j4 + 3;
                                Uo.m19095xb13f1487(bArr, j4 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j4 += 4;
                                Uo.m19095xb13f1487(bArr, j6, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new RSAaYb(i4 - 1, length);
                    }
                    Uo.m19095xb13f1487(bArr, j4, (byte) ((cCharAt2 >>> '\f') | 480));
                    j3 = j5;
                    long j7 = j4 + 2;
                    Uo.m19095xb13f1487(bArr, j4 + j2, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j4 += 3;
                    Uo.m19095xb13f1487(bArr, j7, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j2 = j;
                    long j8 = j4 + j2;
                    Uo.m19095xb13f1487(bArr, j4, (byte) ((cCharAt2 >>> 6) | 960));
                    j4 += 2;
                    Uo.m19095xb13f1487(bArr, j8, (byte) ((cCharAt2 & '?') | 128));
                    j3 = j5;
                }
                i4++;
                j = j2;
                j5 = j3;
            }
            return (int) j4;
        }
    }

    static {
        f20245zyhKqkFVOX = (!oBRSAaY.m21791qkFVOXoB() || oBRSAaYb.m22734ixm()) ? new ixm() : new oBRSAaY();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m21737DjtfZs(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i2 - 7;
        int i4 = i;
        while (i4 < i3 && (byteBuffer.getLong(i4) & (-9187201950435737472L)) == 0) {
            i4 += 8;
        }
        return i4 - i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m21739fZsNJMl(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iM21749YbLdHgwGPDjtfZsN = length;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt >= 2048) {
                iM21749YbLdHgwGPDjtfZsN += m21749YbLdHgwGPDjtfZsN(charSequence, i);
                break;
            }
            iM21749YbLdHgwGPDjtfZsN += (127 - cCharAt) >>> 31;
            i++;
        }
        if (iM21749YbLdHgwGPDjtfZsN >= length) {
            return iM21749YbLdHgwGPDjtfZsN;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM21749YbLdHgwGPDjtfZsN) + 4294967296L));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m21740EcrQTnpuWeU(ByteBuffer byteBuffer, int i, int i2, int i3) {
        if (i3 == 0) {
            return m21744qkFVOXoB(i);
        }
        if (i3 == 1) {
            return m21750zyhKq(i, byteBuffer.get(i2));
        }
        if (i3 == 2) {
            return m21743RSAaYbLdHgwGP(i, byteBuffer.get(i2), byteBuffer.get(i2 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m21741lCixm(CharSequence charSequence, byte[] bArr, int i, int i2) {
        return f20245zyhKqkFVOX.mo21767oBRSAaY(charSequence, bArr, i, i2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m21742DjtfZsNJMl(byte[] bArr) {
        return f20245zyhKqkFVOX.m21766qkFVOXoBRSAaY(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m21743RSAaYbLdHgwGP(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m21744qkFVOXoB(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m21745ixm(byte[] bArr, int i, int i2) {
        return f20245zyhKqkFVOX.m21766qkFVOXoBRSAaY(bArr, i, i2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m21747puWeUzyhK(byte[] bArr, int i, int i2) {
        return f20245zyhKqkFVOX.mo21757EcrQTnpuWeUzy(bArr, i, i2);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m21749YbLdHgwGPDjtfZsN(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        throw new RSAaYb(i, length);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m21750zyhKq(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m21752qkFVOXoBRSAaY(ByteBuffer byteBuffer, int i, int i2) {
        return f20245zyhKqkFVOX.m21763zyhKqkFVOX(byteBuffer, i, i2);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m21753OXoBRSAaYbL(ByteBuffer byteBuffer) {
        return f20245zyhKqkFVOX.m21765jtfZsNJMlC(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m21754zyhKqkFVOX(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return m21744qkFVOXoB(b);
        }
        if (i3 == 1) {
            return m21750zyhKq(b, bArr[i]);
        }
        if (i3 == 2) {
            return m21743RSAaYbLdHgwGP(b, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }
}
