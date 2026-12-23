package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaof implements zzanl {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Pattern f27704RSAaYb = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Pattern f27705oBRSAaY = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final StringBuilder f27708zyhKqkFVOX = new StringBuilder();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f27706EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzet f27707ixm = new zzet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static float m29802EcrQTnpuWeUzy(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m29803ixm(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i + 2);
        strGroup2.getClass();
        long j2 = j + (Long.parseLong(strGroup2) * 60000);
        String strGroup3 = matcher.group(i + 3);
        strGroup3.getClass();
        long j3 = j2 + (Long.parseLong(strGroup3) * 1000);
        String strGroup4 = matcher.group(i + 4);
        if (strGroup4 != null) {
            j3 += Long.parseLong(strGroup4);
        }
        return j3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzet zzetVar;
        String str;
        zzcx zzcxVarM33343OXoBRSAaYbL;
        zzaof zzaofVar = this;
        zzet zzetVar2 = zzaofVar.f27707ixm;
        zzetVar2.m35149VOXoBRSAa(bArr, i + i2);
        zzetVar2.m35156ZsNJMlCixm(i);
        Charset charsetM35178OXoBRSAaYbL = zzetVar2.m35178OXoBRSAaYbL();
        if (charsetM35178OXoBRSAaYbL == null) {
            charsetM35178OXoBRSAaYbL = StandardCharsets.UTF_8;
        }
        while (true) {
            String strM35175zyhKq = zzetVar2.m35175zyhKq(charsetM35178OXoBRSAaYbL);
            if (strM35175zyhKq == null) {
                return;
            }
            if (strM35175zyhKq.isEmpty()) {
                zzetVar = zzetVar2;
            } else {
                try {
                    Integer.parseInt(strM35175zyhKq);
                    zzet zzetVar3 = zzaofVar.f27707ixm;
                    String strM35175zyhKq2 = zzetVar3.m35175zyhKq(charsetM35178OXoBRSAaYbL);
                    if (strM35175zyhKq2 == null) {
                        zzeg.m34738ixm("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = f27704RSAaYb.matcher(strM35175zyhKq2);
                    if (matcher.matches()) {
                        long jM29803ixm = m29803ixm(matcher, 1);
                        long jM29803ixm2 = m29803ixm(matcher, 6);
                        StringBuilder sb = zzaofVar.f27708zyhKqkFVOX;
                        int i3 = 0;
                        sb.setLength(0);
                        ArrayList arrayList = zzaofVar.f27706EcrQTnpuWeUzy;
                        arrayList.clear();
                        String strM35175zyhKq3 = zzetVar3.m35175zyhKq(charsetM35178OXoBRSAaYbL);
                        while (!TextUtils.isEmpty(strM35175zyhKq3)) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strM35175zyhKq3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = f27705oBRSAaY.matcher(strTrim);
                            int i4 = i3;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i4;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i4 += length;
                                zzetVar2 = zzetVar2;
                            }
                            sb.append(sb2.toString());
                            strM35175zyhKq3 = zzetVar3.m35175zyhKq(charsetM35178OXoBRSAaYbL);
                            i3 = 0;
                        }
                        zzetVar = zzetVar2;
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                str = (String) arrayList.get(i5);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        zzcw zzcwVar = new zzcw();
                        zzcwVar.m33338zyhKqkFVOX(spannedFromHtml);
                        if (str == null) {
                            zzcxVarM33343OXoBRSAaYbL = zzcwVar.m33343OXoBRSAaYbL();
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(0);
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(2);
                                    }
                                    break;
                                case -685620617:
                                    if (!str.equals("{\\an4}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(0);
                                    }
                                    break;
                                case -685620555:
                                    if (!str.equals("{\\an6}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(2);
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(0);
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        zzcwVar.m33331fZsNJMl(1);
                                    } else {
                                        zzcwVar.m33331fZsNJMl(2);
                                    }
                                    break;
                                default:
                                    zzcwVar.m33331fZsNJMl(1);
                                    break;
                            }
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(2);
                                    }
                                    break;
                                case -685620679:
                                    if (!str.equals("{\\an2}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(2);
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(2);
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(0);
                                    }
                                    break;
                                case -685620493:
                                    if (!str.equals("{\\an8}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(0);
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    } else {
                                        zzcwVar.m33342qkFVOXoBRSAaY(0);
                                    }
                                    break;
                                default:
                                    zzcwVar.m33342qkFVOXoBRSAaY(1);
                                    break;
                            }
                            zzcwVar.m33333lCixm(m29802EcrQTnpuWeUzy(zzcwVar.m33339YbLdHgwGPDjtfZsN()));
                            zzcwVar.m33341jtfZsNJMlC(m29802EcrQTnpuWeUzy(zzcwVar.m33337puWeUzyhK()), 0);
                            zzcxVarM33343OXoBRSAaYbL = zzcwVar.m33343OXoBRSAaYbL();
                        }
                        zzdtVar.mo29002RSAaYb(new zzand(zzgwm.m37563zyhKqkFVOX(zzcxVarM33343OXoBRSAaYbL), jM29803ixm, jM29803ixm2 - jM29803ixm));
                    } else {
                        zzetVar = zzetVar2;
                        zzeg.m34738ixm("SubripParser", "Skipping invalid timing: ".concat(strM35175zyhKq2));
                    }
                } catch (NumberFormatException unused) {
                    zzetVar = zzetVar2;
                    zzeg.m34738ixm("SubripParser", "Skipping invalid index: ".concat(strM35175zyhKq));
                }
            }
            zzaofVar = this;
            zzetVar2 = zzetVar;
        }
    }
}
