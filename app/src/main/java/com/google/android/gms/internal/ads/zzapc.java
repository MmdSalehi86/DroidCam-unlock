package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapc {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Map f27850RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Map f27851ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Pattern f27852zyhKqkFVOX = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Pattern f27849EcrQTnpuWeUzy = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzcw m29922EcrQTnpuWeUzy(String str) {
        zzapb zzapbVar = new zzapb();
        m29929oBRSAaY(str, zzapbVar);
        return zzapbVar.m29921zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzaow m29923RSAaYb(String str, Matcher matcher, zzet zzetVar, List list) {
        zzapb zzapbVar = new zzapb();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            zzapbVar.f27844zyhKqkFVOX = zzape.m29931zyhKqkFVOX(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            zzapbVar.f27838EcrQTnpuWeUzy = zzape.m29931zyhKqkFVOX(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            m29929oBRSAaY(strGroup3, zzapbVar);
            StringBuilder sb = new StringBuilder();
            String strM35175zyhKq = zzetVar.m35175zyhKq(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strM35175zyhKq)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM35175zyhKq.trim());
                strM35175zyhKq = zzetVar.m35175zyhKq(StandardCharsets.UTF_8);
            }
            zzapbVar.f27842ixm = m29924ixm(str, sb.toString(), list);
            return new zzaow(zzapbVar.m29921zyhKqkFVOX().m33343OXoBRSAaYbL(), zzapbVar.f27844zyhKqkFVOX, zzapbVar.f27838EcrQTnpuWeUzy);
        } catch (IllegalArgumentException unused) {
            zzeg.m34738ixm("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static SpannedString m29924ixm(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            int length = i + 1;
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, length);
                int iIndexOf2 = str2.indexOf(32, length);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(length, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    spannableStringBuilder.append(' ');
                                } else {
                                    StringBuilder sb = new StringBuilder(strSubstring.length() + 33);
                                    sb.append("ignoring unsupported entity: '&");
                                    sb.append(strSubstring);
                                    sb.append(";'");
                                    zzeg.m34738ixm("WebvttCueParser", sb.toString());
                                }
                            } else if (strSubstring.equals("amp")) {
                                spannableStringBuilder.append('&');
                            } else {
                                StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                                sb2.append("ignoring unsupported entity: '&");
                                sb2.append(strSubstring);
                                sb2.append(";'");
                                zzeg.m34738ixm("WebvttCueParser", sb2.toString());
                            }
                        } else if (strSubstring.equals("lt")) {
                            spannableStringBuilder.append('<');
                        } else {
                            StringBuilder sb3 = new StringBuilder(strSubstring.length() + 33);
                            sb3.append("ignoring unsupported entity: '&");
                            sb3.append(strSubstring);
                            sb3.append(";'");
                            zzeg.m34738ixm("WebvttCueParser", sb3.toString());
                        }
                    } else if (strSubstring.equals("gt")) {
                        spannableStringBuilder.append('>');
                    } else {
                        StringBuilder sb4 = new StringBuilder(strSubstring.length() + 33);
                        sb4.append("ignoring unsupported entity: '&");
                        sb4.append(strSubstring);
                        sb4.append(";'");
                        zzeg.m34738ixm("WebvttCueParser", sb4.toString());
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (length < str2.length()) {
                char cCharAt2 = str2.charAt(length);
                int iIndexOf3 = str2.indexOf(62, length);
                length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i2 = length - 2;
                boolean z = str2.charAt(i2) == '/';
                int i3 = i + (cCharAt2 == '/' ? 2 : 1);
                if (!z) {
                    i2 = length - 1;
                }
                String strSubstring2 = str2.substring(i3, i2);
                if (!strSubstring2.trim().isEmpty()) {
                    String strTrim = strSubstring2.trim();
                    zzgtj.m37387zyhKqkFVOX(true ^ strTrim.isEmpty());
                    String str3 = zzfl.f39469zyhKqkFVOX;
                    String str4 = strTrim.split("[ \\.]", 2)[0];
                    int iHashCode2 = str4.hashCode();
                    if (iHashCode2 == 98 ? str4.equals("b") : !(iHashCode2 == 99 ? !str4.equals("c") : iHashCode2 == 105 ? !str4.equals("i") : iHashCode2 == 3650 ? !str4.equals("rt") : iHashCode2 == 3314158 ? !str4.equals("lang") : iHashCode2 == 3511770 ? !str4.equals("ruby") : iHashCode2 == 117 ? !str4.equals("u") : iHashCode2 != 118 || !str4.equals("v"))) {
                        if (cCharAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                zzaoz zzaozVar = (zzaoz) arrayDeque.pop();
                                m29927jtfZsNJMlC(str, zzaozVar, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new zzaoy(zzaozVar, spannableStringBuilder.length(), null));
                                }
                                if (zzaozVar.f27834zyhKqkFVOX.equals(str4)) {
                                    break;
                                }
                            }
                        } else if (!z) {
                            arrayDeque.push(zzaoz.m29912zyhKqkFVOX(strSubstring2, spannableStringBuilder.length()));
                        }
                    }
                }
            }
            i = length;
        }
        while (!arrayDeque.isEmpty()) {
            m29927jtfZsNJMlC(str, (zzaoz) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m29927jtfZsNJMlC(str, zzaoz.m29911EcrQTnpuWeUzy(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static List m29925puWeUzyhK(List list, String str, zzaoz zzaozVar) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzaov zzaovVar = (zzaov) list.get(i);
            int iM29900jtfZsNJMlC = zzaovVar.m29900jtfZsNJMlC(str, zzaozVar.f27834zyhKqkFVOX, zzaozVar.f27832RSAaYb, zzaozVar.f27833ixm);
            if (iM29900jtfZsNJMlC > 0) {
                arrayList.add(new zzapa(iM29900jtfZsNJMlC, zzaovVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaow m29926zyhKqkFVOX(zzet zzetVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strM35175zyhKq = zzetVar.m35175zyhKq(charset);
        if (strM35175zyhKq != null) {
            Pattern pattern = f27852zyhKqkFVOX;
            Matcher matcher = pattern.matcher(strM35175zyhKq);
            if (matcher.matches()) {
                return m29923RSAaYb(null, matcher, zzetVar, list);
            }
            String strM35175zyhKq2 = zzetVar.m35175zyhKq(charset);
            if (strM35175zyhKq2 != null) {
                Matcher matcher2 = pattern.matcher(strM35175zyhKq2);
                if (matcher2.matches()) {
                    return m29923RSAaYb(strM35175zyhKq.trim(), matcher2, zzetVar, list);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m29927jtfZsNJMlC(String str, zzaoz zzaozVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i = zzaozVar.f27831EcrQTnpuWeUzy;
        int length = spannableStringBuilder.length();
        String str2 = zzaozVar.f27834zyhKqkFVOX;
        int iHashCode = str2.hashCode();
        int i2 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int iM29928qkFVOXoBRSAaY = m29928qkFVOXoBRSAaY(list2, str, zzaozVar);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, zzaoy.f27828ixm);
                        int i3 = i;
                        int i4 = 0;
                        int length2 = 0;
                        while (i4 < arrayList.size()) {
                            if ("rt".equals(((zzaoy) arrayList.get(i4)).m29910ixm().f27834zyhKqkFVOX)) {
                                zzaoy zzaoyVar = (zzaoy) arrayList.get(i4);
                                int iM29928qkFVOXoBRSAaY2 = m29928qkFVOXoBRSAaY(list2, str, zzaoyVar.m29910ixm());
                                if (iM29928qkFVOXoBRSAaY2 == i2) {
                                    iM29928qkFVOXoBRSAaY2 = iM29928qkFVOXoBRSAaY != i2 ? iM29928qkFVOXoBRSAaY : 1;
                                }
                                int i5 = zzaoyVar.m29910ixm().f27831EcrQTnpuWeUzy - length2;
                                int iM29909RSAaYb = zzaoyVar.m29909RSAaYb() - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i5, iM29909RSAaYb);
                                spannableStringBuilder.delete(i5, iM29909RSAaYb);
                                spannableStringBuilder.setSpan(new zzdc(charSequenceSubSequence.toString(), iM29928qkFVOXoBRSAaY2), i3, i5, 33);
                                length2 += charSequenceSubSequence.length();
                                i3 = i5;
                            }
                            i4++;
                            i2 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : zzaozVar.f27832RSAaYb) {
                                Map map = f27851ixm;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i, length, 33);
                                } else {
                                    Map map2 = f27850RSAaYb;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new zzdf(zzaozVar.f27833ixm), i, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals("i")) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        List listM29925puWeUzyhK = m29925puWeUzyhK(list2, str, zzaozVar);
        for (int i6 = 0; i6 < listM29925puWeUzyhK.size(); i6++) {
            zzaov zzaovVar = ((zzapa) listM29925puWeUzyhK.get(i6)).f27836EcrQTnpuWeUz;
            if (zzaovVar != null) {
                if (zzaovVar.m29902qkFVOXoBRSAaY() != -1) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new StyleSpan(zzaovVar.m29902qkFVOXoBRSAaY()), i, length, 33);
                }
                if (zzaovVar.m29896puWeUzyhK()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                }
                if (zzaovVar.m29885EcrQTnpuWeU()) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new ForegroundColorSpan(zzaovVar.m29898zyhKq()), i, length, 33);
                }
                if (zzaovVar.m29890DjtfZsNJMl()) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new BackgroundColorSpan(zzaovVar.m29904zyhKqkFVOX()), i, length, 33);
                }
                if (zzaovVar.m29882DjtfZs() != null) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new TypefaceSpan(zzaovVar.m29882DjtfZs()), i, length, 33);
                }
                int iM29901xm = zzaovVar.m29901xm();
                if (iM29901xm == 1) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new AbsoluteSizeSpan((int) zzaovVar.m29889sNJMlCixm(), true), i, length, 33);
                } else if (iM29901xm == 2) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new RelativeSizeSpan(zzaovVar.m29889sNJMlCixm()), i, length, 33);
                } else if (iM29901xm == 3) {
                    zzdd.m33607zyhKqkFVOX(spannableStringBuilder, new RelativeSizeSpan(zzaovVar.m29889sNJMlCixm() / 100.0f), i, length, 33);
                }
                if (zzaovVar.m29887VOXoBRSAa()) {
                    spannableStringBuilder.setSpan(new zzdb(), i, length, 33);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m29928qkFVOXoBRSAaY(List list, String str, zzaoz zzaozVar) {
        List listM29925puWeUzyhK = m29925puWeUzyhK(list, str, zzaozVar);
        for (int i = 0; i < listM29925puWeUzyhK.size(); i++) {
            zzaov zzaovVar = ((zzapa) listM29925puWeUzyhK.get(i)).f27836EcrQTnpuWeUz;
            if (zzaovVar.m29906hKqkFVOX() != -1) {
                return zzaovVar.m29906hKqkFVOX();
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m29929oBRSAaY(String str, zzapb zzapbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        Matcher matcher = f27849EcrQTnpuWeUzy.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring) {
                            case "center":
                            case "middle":
                                i4 = 1;
                                break;
                            case "end":
                                i4 = 2;
                                break;
                            case "start":
                                i4 = 0;
                                break;
                            default:
                                zzeg.m34738ixm("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                i4 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                                break;
                        }
                        zzapbVar.f27847qkFVOXoBRSAaY = i4;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        zzapbVar.f27848oBRSAaY = zzape.m29930EcrQTnpuWeUzy(strGroup2);
                        zzapbVar.f27846jtfZsNJMlC = 0;
                    } else {
                        zzapbVar.f27848oBRSAaY = Integer.parseInt(strGroup2);
                        zzapbVar.f27846jtfZsNJMlC = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            if (!strGroup2.equals("center")) {
                                zzeg.m34738ixm("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            }
                            i = 2;
                            break;
                        case "end":
                            i = 3;
                            break;
                        case "left":
                            i = 4;
                            break;
                        case "right":
                            i = 5;
                            break;
                        case "start":
                            i = 1;
                            break;
                        default:
                            zzeg.m34738ixm("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                    }
                    zzapbVar.f27839RSAaYb = i;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2) {
                            case "line-left":
                                i3 = 0;
                                break;
                            case "center":
                                i3 = 1;
                                break;
                            case "line-right":
                                i3 = 2;
                                break;
                            case "middle":
                                i3 = 1;
                                break;
                            case "end":
                                i3 = 2;
                                break;
                            case "start":
                                i3 = 0;
                                break;
                            default:
                                zzeg.m34738ixm("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i3 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                                break;
                        }
                        zzapbVar.f27841lCixm = i3;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    zzapbVar.f27843puWeUzyhK = zzape.m29930EcrQTnpuWeUzy(strGroup2);
                } else if ("size".equals(strGroup)) {
                    zzapbVar.f27840fZsNJMl = zzape.m29930EcrQTnpuWeUzy(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            i2 = 1;
                        } else {
                            zzeg.m34738ixm("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i2 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                        }
                    } else if (strGroup2.equals("lr")) {
                        i2 = 2;
                    } else {
                        zzeg.m34738ixm("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                        i2 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                    }
                    zzapbVar.f27845YbLdHgwGPDjtfZsN = i2;
                } else {
                    StringBuilder sb = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb.append("Unknown cue setting ");
                    sb.append(strGroup);
                    sb.append(":");
                    sb.append(strGroup2);
                    zzeg.m34738ixm("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                zzeg.m34738ixm("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(SqRlGGiSd.ACrrRBqcIZ, Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f27851ixm = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f27850RSAaYb = Collections.unmodifiableMap(map2);
    }
}
