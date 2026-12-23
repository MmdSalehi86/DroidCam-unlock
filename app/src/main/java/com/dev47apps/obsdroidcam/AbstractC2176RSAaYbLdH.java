package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㚍ÔᯋýㄙR㯘S㩈A㠾ÑἏaⴡêㇷãᄞæᏔYᔲÐᡒb㢭ÓⱫLᴒdᅵHⵄì, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2176RSAaYbLdH {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m25110EcrQTnpuWeUzy(int i, int i2) {
        return i & (~i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m25111RSAaYb(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m25112fZsNJMl(int i) {
        return Math.max(4, AbstractC2193LdHgwGPDjtfZsNJM.m25248zyhKqkFVOX(i + 1, 1.0d));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m25113lCixm(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m25114ixm(int i, int i2) {
        return i & i2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m25115puWeUzyhK(Object obj, int i) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Object m25116zyhKqkFVOX(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            if (i <= 256) {
                return new byte[i];
            }
            return i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m25117jtfZsNJMlC(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iM25247ixm = AbstractC2193LdHgwGPDjtfZsNJM.m25247ixm(obj);
        int i2 = iM25247ixm & i;
        int iM25115puWeUzyhK = m25115puWeUzyhK(obj3, i2);
        if (iM25115puWeUzyhK == 0) {
            return -1;
        }
        int iM25110EcrQTnpuWeUzy = m25110EcrQTnpuWeUzy(iM25247ixm, i);
        int i3 = -1;
        while (true) {
            int i4 = iM25115puWeUzyhK - 1;
            int i5 = iArr[i4];
            if (m25110EcrQTnpuWeUzy(i5, i) == iM25110EcrQTnpuWeUzy && AbstractC0254Ka.m17897zyhKqkFVOX(obj, objArr[i4]) && (objArr2 == null || AbstractC0254Ka.m17897zyhKqkFVOX(obj2, objArr2[i4]))) {
                int iM25114ixm = m25114ixm(i5, i);
                if (i3 == -1) {
                    m25113lCixm(obj3, i2, iM25114ixm);
                    return i4;
                }
                iArr[i3] = m25111RSAaYb(iArr[i3], iM25114ixm, i);
                return i4;
            }
            int iM25114ixm2 = m25114ixm(i5, i);
            if (iM25114ixm2 == 0) {
                return -1;
            }
            i3 = i4;
            iM25115puWeUzyhK = iM25114ixm2;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m25118qkFVOXoBRSAaY(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m25119oBRSAaY(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }
}
