package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzaik extends zzaim {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f26931EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long[] f26932RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long[] f26933ixm;

    public zzaik() {
        super(new zzafv());
        this.f26931EcrQTnpuWeUzy = -9223372036854775807L;
        this.f26933ixm = new long[0];
        this.f26932RSAaYb = new long[0];
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Object m29496fZsNJMl(zzet zzetVar, int i) {
        if (i == 0) {
            return m29499qkFVOXoBRSAaY(zzetVar);
        }
        if (i == 1) {
            return Boolean.valueOf(zzetVar.m35147zyhKq() == 1);
        }
        if (i == 2) {
            return m29498puWeUzyhK(zzetVar);
        }
        if (i != 3) {
            if (i == 8) {
                return m29497lCixm(zzetVar);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) m29499qkFVOXoBRSAaY(zzetVar).doubleValue());
                zzetVar.m35152XoBRSAaYbLdHgw(2);
                return date;
            }
            int iM35170puWeUzyhK = zzetVar.m35170puWeUzyhK();
            ArrayList arrayList = new ArrayList(iM35170puWeUzyhK);
            for (int i2 = 0; i2 < iM35170puWeUzyhK; i2++) {
                Object objM29496fZsNJMl = m29496fZsNJMl(zzetVar, zzetVar.m35147zyhKq());
                if (objM29496fZsNJMl != null) {
                    arrayList.add(objM29496fZsNJMl);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strM29498puWeUzyhK = m29498puWeUzyhK(zzetVar);
            int iM35147zyhKq = zzetVar.m35147zyhKq();
            if (iM35147zyhKq == 9) {
                return map;
            }
            Object objM29496fZsNJMl2 = m29496fZsNJMl(zzetVar, iM35147zyhKq);
            if (objM29496fZsNJMl2 != null) {
                map.put(strM29498puWeUzyhK, objM29496fZsNJMl2);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static HashMap m29497lCixm(zzet zzetVar) {
        int iM35170puWeUzyhK = zzetVar.m35170puWeUzyhK();
        HashMap map = new HashMap(iM35170puWeUzyhK);
        for (int i = 0; i < iM35170puWeUzyhK; i++) {
            String strM29498puWeUzyhK = m29498puWeUzyhK(zzetVar);
            Object objM29496fZsNJMl = m29496fZsNJMl(zzetVar, zzetVar.m35147zyhKq());
            if (objM29496fZsNJMl != null) {
                map.put(strM29498puWeUzyhK, objM29496fZsNJMl);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m29498puWeUzyhK(zzet zzetVar) {
        int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
        int iM35140lCixm = zzetVar.m35140lCixm();
        zzetVar.m35152XoBRSAaYbLdHgw(iM35161YbLdHgwGPDjtfZsN);
        return new String(zzetVar.m35148EcrQTnpuWeU(), iM35140lCixm, iM35161YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Double m29499qkFVOXoBRSAaY(zzet zzetVar) {
        return Double.valueOf(Double.longBitsToDouble(zzetVar.m35141RSAaYb()));
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29492EcrQTnpuWeUzy(zzet zzetVar, long j) {
        if (zzetVar.m35147zyhKq() == 2 && "onMetaData".equals(m29498puWeUzyhK(zzetVar)) && zzetVar.m35173LdHgwGPDjtfZsNJM() != 0 && zzetVar.m35147zyhKq() == 8) {
            HashMap mapM29497lCixm = m29497lCixm(zzetVar);
            Object obj = mapM29497lCixm.get("duration");
            if (obj instanceof Double) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.f26931EcrQTnpuWeUzy = (long) (dDoubleValue * 1000000.0d);
                }
            }
            Object obj2 = mapM29497lCixm.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.f26933ixm = new long[size];
                    this.f26932RSAaYb = new long[size];
                    for (int i = 0; i < size; i++) {
                        Object obj5 = list.get(i);
                        Object obj6 = list2.get(i);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.f26933ixm = new long[0];
                            this.f26932RSAaYb = new long[0];
                            break;
                        }
                        this.f26933ixm[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f26932RSAaYb[i] = ((Double) obj5).longValue();
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m29500RSAaYb() {
        return this.f26931EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo29493zyhKqkFVOX(zzet zzetVar) {
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long[] m29501jtfZsNJMlC() {
        return this.f26932RSAaYb;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long[] m29502oBRSAaY() {
        return this.f26933ixm;
    }
}
