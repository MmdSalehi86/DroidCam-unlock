package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzh {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m42589EcrQTnpuWeUzy(String str, int i, List list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m42590DjtfZs(zzg zzgVar) {
        int iM42599qkFVOXoBRSAaY = m42599qkFVOXoBRSAaY(zzgVar.m42491puWeUzyhK("runtime.counter").mo42284qkFVOXoBRSAaY().doubleValue() + 1.0d);
        if (iM42599qkFVOXoBRSAaY > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        zzgVar.m42495oBRSAaY("runtime.counter", new zzah(Double.valueOf(iM42599qkFVOXoBRSAaY)));
        return iM42599qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m42591RSAaYb(zzao zzaoVar) {
        if (zzaoVar == null) {
            return false;
        }
        Double dMo42284qkFVOXoBRSAaY = zzaoVar.mo42284qkFVOXoBRSAaY();
        return !dMo42284qkFVOXoBRSAaY.isNaN() && dMo42284qkFVOXoBRSAaY.doubleValue() >= 0.0d && dMo42284qkFVOXoBRSAaY.equals(Double.valueOf(Math.floor(dMo42284qkFVOXoBRSAaY.doubleValue())));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Object m42592fZsNJMl(zzao zzaoVar) {
        if (zzao.f46135OXoBRSAaYbL.equals(zzaoVar)) {
            return null;
        }
        if (zzao.f46136zyhKqkFVOX.equals(zzaoVar)) {
            return "";
        }
        if (zzaoVar instanceof zzal) {
            return m42597YbLdHgwGPDjtfZsN((zzal) zzaoVar);
        }
        if (!(zzaoVar instanceof zzae)) {
            return !zzaoVar.mo42284qkFVOXoBRSAaY().isNaN() ? zzaoVar.mo42284qkFVOXoBRSAaY() : zzaoVar.zzc();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((zzae) zzaoVar).iterator();
        while (it.hasNext()) {
            Object objM42592fZsNJMl = m42592fZsNJMl((zzao) it.next());
            if (objM42592fZsNJMl != null) {
                arrayList.add(objM42592fZsNJMl);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static double m42593lCixm(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return ((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m42594ixm(String str, int i, List list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static long m42595puWeUzyhK(double d) {
        return ((long) m42599qkFVOXoBRSAaY(d)) & 4294967295L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m42596zyhKqkFVOX(String str, int i, List list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Map m42597YbLdHgwGPDjtfZsN(zzal zzalVar) {
        HashMap map = new HashMap();
        for (String str : zzalVar.m42291zyhKqkFVOX()) {
            Object objM42592fZsNJMl = m42592fZsNJMl(zzalVar.mo42279MlCixm(str));
            if (objM42592fZsNJMl != null) {
                map.put(str, objM42592fZsNJMl);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m42598jtfZsNJMlC(zzao zzaoVar, zzao zzaoVar2) {
        if (!zzaoVar.getClass().equals(zzaoVar2.getClass())) {
            return false;
        }
        if ((zzaoVar instanceof zzat) || (zzaoVar instanceof zzam)) {
            return true;
        }
        if (zzaoVar instanceof zzah) {
            if (Double.isNaN(zzaoVar.mo42284qkFVOXoBRSAaY().doubleValue()) || Double.isNaN(zzaoVar2.mo42284qkFVOXoBRSAaY().doubleValue())) {
                return false;
            }
            return zzaoVar.mo42284qkFVOXoBRSAaY().equals(zzaoVar2.mo42284qkFVOXoBRSAaY());
        }
        if (zzaoVar instanceof zzas) {
            return zzaoVar.zzc().equals(zzaoVar2.zzc());
        }
        if (zzaoVar instanceof zzaf) {
            return zzaoVar.mo42278ixm().equals(zzaoVar2.mo42278ixm());
        }
        return zzaoVar == zzaoVar2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m42599qkFVOXoBRSAaY(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzbk m42600oBRSAaY(String str) {
        zzbk zzbkVarM42310RSAaYb = null;
        if (str != null && !str.isEmpty()) {
            zzbkVarM42310RSAaYb = zzbk.m42310RSAaYb(Integer.parseInt(str));
        }
        if (zzbkVarM42310RSAaYb != null) {
            return zzbkVarM42310RSAaYb;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }
}
