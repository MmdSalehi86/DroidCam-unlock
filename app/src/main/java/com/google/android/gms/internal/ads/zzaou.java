package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzaou {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f27805ixm = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f27804RSAaYb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27807zyhKqkFVOX = new zzet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final StringBuilder f27806EcrQTnpuWeUzy = new StringBuilder();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m29876EcrQTnpuWeUzy(zzet zzetVar) {
        while (true) {
            for (boolean z = true; zzetVar.m35173LdHgwGPDjtfZsNJM() > 0 && z; z = false) {
                char c = (char) zzetVar.m35148EcrQTnpuWeU()[zzetVar.m35140lCixm()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    zzetVar.m35152XoBRSAaYbLdHgw(1);
                } else {
                    int iM35140lCixm = zzetVar.m35140lCixm();
                    int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC();
                    byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
                    if (iM35140lCixm + 2 <= iM35183jtfZsNJMlC) {
                        int i = iM35140lCixm + 1;
                        if (bArrM35148EcrQTnpuWeU[iM35140lCixm] == 47) {
                            int i2 = iM35140lCixm + 2;
                            if (bArrM35148EcrQTnpuWeU[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= iM35183jtfZsNJMlC) {
                                        break;
                                    }
                                    if (((char) bArrM35148EcrQTnpuWeU[i2]) == '*' && ((char) bArrM35148EcrQTnpuWeU[i3]) == '/') {
                                        iM35183jtfZsNJMlC = i2 + 2;
                                        i2 = iM35183jtfZsNJMlC;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                zzetVar.m35152XoBRSAaYbLdHgw(iM35183jtfZsNJMlC - zzetVar.m35140lCixm());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m29877RSAaYb(zzet zzetVar, StringBuilder sb) {
        char c;
        sb.setLength(0);
        int iM35140lCixm = zzetVar.m35140lCixm();
        int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (iM35140lCixm < iM35183jtfZsNJMlC && !z) {
                    c = (char) zzetVar.m35148EcrQTnpuWeU()[iM35140lCixm];
                    if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                        break;
                    }
                    z = true;
                } else {
                    break loop0;
                }
            }
            sb.append(c);
            iM35140lCixm++;
        }
        zzetVar.m35152XoBRSAaYbLdHgw(iM35140lCixm - zzetVar.m35140lCixm());
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m29878ixm(zzet zzetVar, StringBuilder sb) {
        m29876EcrQTnpuWeUzy(zzetVar);
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() == 0) {
            return null;
        }
        String strM29877RSAaYb = m29877RSAaYb(zzetVar, sb);
        if (!strM29877RSAaYb.isEmpty()) {
            return strM29877RSAaYb;
        }
        char cM35147zyhKq = (char) zzetVar.m35147zyhKq();
        StringBuilder sb2 = new StringBuilder(String.valueOf(cM35147zyhKq).length());
        sb2.append(cM35147zyhKq);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:113:0x020f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:118:0x021f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0227  */
    /* JADX WARN: Code duplicated, block: B:121:0x022c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0234  */
    /* JADX WARN: Code duplicated, block: B:124:0x0239  */
    /* JADX WARN: Code duplicated, block: B:126:0x0241  */
    /* JADX WARN: Code duplicated, block: B:128:0x0249  */
    /* JADX WARN: Code duplicated, block: B:129:0x024e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0256  */
    /* JADX WARN: Code duplicated, block: B:133:0x025e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0263  */
    /* JADX WARN: Code duplicated, block: B:136:0x026b  */
    /* JADX WARN: Code duplicated, block: B:138:0x027b  */
    /* JADX WARN: Code duplicated, block: B:139:0x029d  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m29879zyhKqkFVOX(zzet zzetVar) {
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        boolean z;
        StringBuilder sb = this.f27806EcrQTnpuWeUzy;
        int i = 0;
        sb.setLength(0);
        int iM35140lCixm = zzetVar.m35140lCixm();
        while (!TextUtils.isEmpty(zzetVar.m35175zyhKq(StandardCharsets.UTF_8))) {
        }
        zzet zzetVar2 = this.f27807zyhKqkFVOX;
        zzetVar2.m35149VOXoBRSAa(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35140lCixm());
        zzetVar2.m35156ZsNJMlCixm(iM35140lCixm);
        ArrayList arrayList = new ArrayList();
        while (true) {
            m29876EcrQTnpuWeUzy(zzetVar2);
            if (zzetVar2.m35173LdHgwGPDjtfZsNJM() >= 5 && "::cue".equals(zzetVar2.m35172YbLdHgwGPDjtfZsN(5, StandardCharsets.UTF_8))) {
                int iM35140lCixm2 = zzetVar2.m35140lCixm();
                String strM29878ixm = m29878ixm(zzetVar2, sb);
                if (strM29878ixm == null) {
                    strTrim = null;
                } else if ("{".equals(strM29878ixm)) {
                    zzetVar2.m35156ZsNJMlCixm(iM35140lCixm2);
                    strTrim = "";
                } else {
                    if ("(".equals(strM29878ixm)) {
                        int iM35140lCixm3 = zzetVar2.m35140lCixm();
                        int iM35183jtfZsNJMlC = zzetVar2.m35183jtfZsNJMlC();
                        int i2 = i;
                        while (iM35140lCixm3 < iM35183jtfZsNJMlC && i2 == 0) {
                            int i3 = iM35140lCixm3 + 1;
                            i2 = ((char) zzetVar2.m35148EcrQTnpuWeU()[iM35140lCixm3]) == ')' ? 1 : i;
                            iM35140lCixm3 = i3;
                        }
                        strTrim = zzetVar2.m35172YbLdHgwGPDjtfZsN((iM35140lCixm3 - 1) - zzetVar2.m35140lCixm(), StandardCharsets.UTF_8).trim();
                    } else {
                        strTrim = null;
                    }
                    if (!")".equals(m29878ixm(zzetVar2, sb))) {
                        strTrim = null;
                    }
                }
            } else {
                strTrim = null;
            }
            if (strTrim == null || !"{".equals(m29878ixm(zzetVar2, sb))) {
                break;
            }
            zzaov zzaovVar = new zzaov();
            if (!strTrim.isEmpty()) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher2 = f27805ixm.matcher(strTrim.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        zzaovVar.m29905oBRSAaY(strGroup2);
                    }
                    strTrim = strTrim.substring(i, iIndexOf);
                }
                String str = zzfl.f39469zyhKqkFVOX;
                String[] strArrSplit = strTrim.split("\\.", -1);
                String str2 = strArrSplit[i];
                int iIndexOf2 = str2.indexOf(35);
                if (iIndexOf2 != -1) {
                    zzaovVar.m29894ixm(str2.substring(i, iIndexOf2));
                    zzaovVar.m29881EcrQTnpuWeUzy(str2.substring(iIndexOf2 + 1));
                } else {
                    zzaovVar.m29894ixm(str2);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    zzaovVar.m29883RSAaYb((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            int i4 = i;
            String strM29878ixm2 = null;
            while (i4 == 0) {
                int iM35140lCixm4 = zzetVar2.m35140lCixm();
                strM29878ixm2 = m29878ixm(zzetVar2, sb);
                int i5 = (strM29878ixm2 == null || "}".equals(strM29878ixm2)) ? 1 : i;
                if (i5 == 0) {
                    zzetVar2.m35156ZsNJMlCixm(iM35140lCixm4);
                    m29876EcrQTnpuWeUzy(zzetVar2);
                    String strM29877RSAaYb = m29877RSAaYb(zzetVar2, sb);
                    if (!strM29877RSAaYb.isEmpty() && ":".equals(m29878ixm(zzetVar2, sb))) {
                        m29876EcrQTnpuWeUzy(zzetVar2);
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = i;
                        while (true) {
                            if (i6 != 0) {
                                string = sb2.toString();
                                break;
                            }
                            int iM35140lCixm5 = zzetVar2.m35140lCixm();
                            String strM29878ixm3 = m29878ixm(zzetVar2, sb);
                            if (strM29878ixm3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strM29878ixm3) || ";".equals(strM29878ixm3)) {
                                zzetVar2.m35156ZsNJMlCixm(iM35140lCixm5);
                                i6 = 1;
                            } else {
                                sb2.append(strM29878ixm3);
                            }
                        }
                        if (string != null && !string.isEmpty()) {
                            int iM35140lCixm6 = zzetVar2.m35140lCixm();
                            String strM29878ixm4 = m29878ixm(zzetVar2, sb);
                            if (";".equals(strM29878ixm4)) {
                                if ("color".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29891RSAaYbLdHgwGP(zzdr.m34141EcrQTnpuWeUzy(string));
                                } else if ("background-color".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29903OXoBRSAaYbL(zzdr.m34141EcrQTnpuWeUzy(string));
                                } else if ("ruby-position".equals(strM29877RSAaYb)) {
                                    if ("over".equals(string)) {
                                        zzaovVar.m29899AaYbLdHgwGPDjtfZ(1);
                                    } else if ("under".equals(string)) {
                                        zzaovVar.m29899AaYbLdHgwGPDjtfZ(2);
                                    }
                                } else if ("text-combine-upright".equals(strM29877RSAaYb)) {
                                    if ("all".equals(string)) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                    zzaovVar.m29895EcrQTnpuWeUz(z);
                                } else if ("text-decoration".equals(strM29877RSAaYb)) {
                                    if ("underline".equals(string)) {
                                        zzaovVar.m29886lCixm(true);
                                    }
                                } else if ("font-family".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29892qkFVOXoB(string);
                                } else if ("font-weight".equals(strM29877RSAaYb)) {
                                    if ("bold".equals(string)) {
                                        zzaovVar.m29884fZsNJMl(true);
                                    }
                                } else if ("font-style".equals(strM29877RSAaYb)) {
                                    if ("italic".equals(string)) {
                                        zzaovVar.m29897YbLdHgwGPDjtfZsN(true);
                                    }
                                } else if ("font-size".equals(strM29877RSAaYb)) {
                                    matcher = f27804RSAaYb.matcher(zzgss.m37360zyhKqkFVOX(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode == 3592) {
                                                }
                                                throw new IllegalStateException();
                                            }
                                            if (strGroup.equals("em")) {
                                                throw new IllegalStateException();
                                            }
                                            zzaovVar.m29888lCixm(2);
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            zzaovVar.m29893ixm(Float.parseFloat(strGroup3));
                                        } else {
                                            if (strGroup.equals("%")) {
                                                throw new IllegalStateException();
                                            }
                                            zzaovVar.m29888lCixm(3);
                                            String strGroup4 = matcher.group(1);
                                            strGroup4.getClass();
                                            zzaovVar.m29893ixm(Float.parseFloat(strGroup4));
                                        }
                                    } else {
                                        StringBuilder sb3 = new StringBuilder(string.length() + 22);
                                        sb3.append("Invalid font-size: '");
                                        sb3.append(string);
                                        sb3.append("'.");
                                        zzeg.m34738ixm("WebvttCssParser", sb3.toString());
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("}".equals(strM29878ixm4)) {
                                zzetVar2.m35156ZsNJMlCixm(iM35140lCixm6);
                                if ("color".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29891RSAaYbLdHgwGP(zzdr.m34141EcrQTnpuWeUzy(string));
                                } else if ("background-color".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29903OXoBRSAaYbL(zzdr.m34141EcrQTnpuWeUzy(string));
                                } else if ("ruby-position".equals(strM29877RSAaYb)) {
                                    if ("over".equals(string)) {
                                        zzaovVar.m29899AaYbLdHgwGPDjtfZ(1);
                                    } else if ("under".equals(string)) {
                                        zzaovVar.m29899AaYbLdHgwGPDjtfZ(2);
                                    }
                                } else if ("text-combine-upright".equals(strM29877RSAaYb)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzaovVar.m29895EcrQTnpuWeUz(z);
                                } else if ("text-decoration".equals(strM29877RSAaYb)) {
                                    if ("underline".equals(string)) {
                                        zzaovVar.m29886lCixm(true);
                                    }
                                } else if ("font-family".equals(strM29877RSAaYb)) {
                                    zzaovVar.m29892qkFVOXoB(string);
                                } else if ("font-weight".equals(strM29877RSAaYb)) {
                                    if ("bold".equals(string)) {
                                        zzaovVar.m29884fZsNJMl(true);
                                    }
                                } else if ("font-style".equals(strM29877RSAaYb)) {
                                    if ("italic".equals(string)) {
                                        zzaovVar.m29897YbLdHgwGPDjtfZsN(true);
                                    }
                                } else if ("font-size".equals(strM29877RSAaYb)) {
                                    matcher = f27804RSAaYb.matcher(zzgss.m37360zyhKqkFVOX(string));
                                    if (matcher.matches()) {
                                        StringBuilder sb4 = new StringBuilder(string.length() + 22);
                                        sb4.append("Invalid font-size: '");
                                        sb4.append(string);
                                        sb4.append("'.");
                                        zzeg.m34738ixm("WebvttCssParser", sb4.toString());
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode == 3592 || !strGroup.equals("px")) {
                                                    throw new IllegalStateException();
                                                }
                                                zzaovVar.m29888lCixm(1);
                                                String strGroup5 = matcher.group(1);
                                                strGroup5.getClass();
                                                zzaovVar.m29893ixm(Float.parseFloat(strGroup5));
                                            } else {
                                                if (strGroup.equals("em")) {
                                                    throw new IllegalStateException();
                                                }
                                                zzaovVar.m29888lCixm(2);
                                                String strGroup6 = matcher.group(1);
                                                strGroup6.getClass();
                                                zzaovVar.m29893ixm(Float.parseFloat(strGroup6));
                                            }
                                        } else {
                                            if (strGroup.equals("%")) {
                                                throw new IllegalStateException();
                                            }
                                            zzaovVar.m29888lCixm(3);
                                            String strGroup7 = matcher.group(1);
                                            strGroup7.getClass();
                                            zzaovVar.m29893ixm(Float.parseFloat(strGroup7));
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i4 = i5;
                i = 0;
            }
            if ("}".equals(strM29878ixm2)) {
                arrayList.add(zzaovVar);
            }
            i = 0;
        }
        return arrayList;
    }
}
