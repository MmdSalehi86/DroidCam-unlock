package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzab {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f47643EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Boolean f47644RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Boolean f47645ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f47646zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Long f47647jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Long f47648oBRSAaY;

    public zzab(String str, int i) {
        this.f47646zyhKqkFVOX = str;
        this.f47643EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Boolean m44647RSAaYb(String str, int i, boolean z, String str2, List list, String str3, zzgt zzgtVar) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (zzgtVar != null) {
                        zzgtVar.m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Boolean m44648fZsNJMl(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.zzfl zzflVar, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        Preconditions.m28484qkFVOXoB(zzflVar);
        if (zzflVar.m42447lCixm()) {
            if (zzflVar.m42453YbLdHgwGPDjtfZsN() != 1) {
                if (zzflVar.m42453YbLdHgwGPDjtfZsN() == 5) {
                    if (!zzflVar.m42455YbLdHgw() || !zzflVar.m42448xb13f1487()) {
                        return null;
                    }
                } else if (!zzflVar.m42451XoBRSAaYbLdHgw()) {
                    return null;
                }
                int iM42453YbLdHgwGPDjtfZsN = zzflVar.m42453YbLdHgwGPDjtfZsN();
                if (zzflVar.m42453YbLdHgwGPDjtfZsN() == 5) {
                    if (zzpj.m45548xb13f1487(zzflVar.m42449OXoBRS()) && zzpj.m45548xb13f1487(zzflVar.m42456VOXoBRSAaYb())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(zzflVar.m42449OXoBRS());
                            bigDecimal4 = new BigDecimal(zzflVar.m42456VOXoBRSAaYb());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!zzpj.m45548xb13f1487(zzflVar.m42452eUzyhK())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(zzflVar.m42452eUzyhK());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iM42453YbLdHgwGPDjtfZsN == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = iM42453YbLdHgwGPDjtfZsN - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Boolean m44649lCixm(String str, com.google.android.gms.internal.measurement.zzfl zzflVar) {
        if (!zzpj.m45548xb13f1487(str)) {
            return null;
        }
        try {
            return m44648fZsNJMl(new BigDecimal(str), zzflVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Boolean m44650puWeUzyhK(double d, com.google.android.gms.internal.measurement.zzfl zzflVar) {
        try {
            return m44648fZsNJMl(new BigDecimal(d), zzflVar, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Boolean m44651jtfZsNJMlC(String str, com.google.android.gms.internal.measurement.zzfr zzfrVar, zzgt zzgtVar) {
        List list;
        Preconditions.m28484qkFVOXoB(zzfrVar);
        if (str == null || !zzfrVar.m42472lCixm() || zzfrVar.m42477sNJMlCixm() == 1 || (zzfrVar.m42477sNJMlCixm() != 7 ? !zzfrVar.m42474EcrQTnpuWeU() : zzfrVar.m42473OXoBRS() == 0)) {
            return null;
        }
        int iM42477sNJMlCixm = zzfrVar.m42477sNJMlCixm();
        boolean zM42476eUzyhK = zzfrVar.m42476eUzyhK();
        String strM42478Cixm = (zM42476eUzyhK || iM42477sNJMlCixm == 2 || iM42477sNJMlCixm == 7) ? zzfrVar.m42478Cixm() : zzfrVar.m42478Cixm().toUpperCase(Locale.ENGLISH);
        if (zzfrVar.m42473OXoBRS() == 0) {
            list = null;
        } else {
            List listM42479YbLdHgw = zzfrVar.m42479YbLdHgw();
            if (!zM42476eUzyhK) {
                ArrayList arrayList = new ArrayList(listM42479YbLdHgw.size());
                Iterator it = listM42479YbLdHgw.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listM42479YbLdHgw = Collections.unmodifiableList(arrayList);
            }
            list = listM42479YbLdHgw;
        }
        return m44647RSAaYb(str, iM42477sNJMlCixm, zM42476eUzyhK, strM42478Cixm, list, iM42477sNJMlCixm == 2 ? strM42478Cixm : null, zzgtVar);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Boolean m44652qkFVOXoBRSAaY(long j, com.google.android.gms.internal.measurement.zzfl zzflVar) {
        try {
            return m44648fZsNJMl(new BigDecimal(j), zzflVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Boolean m44653oBRSAaY(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract boolean mo44643EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract boolean mo44644ixm();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract int mo44645zyhKqkFVOX();
}
