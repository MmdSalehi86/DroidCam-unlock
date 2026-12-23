package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoe {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27694EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Integer f27695RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f27696fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f27697lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Integer f27698ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f27699puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f27700zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f27701jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f27702qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f27703oBRSAaY;

    public zzaoe(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.f27700zyhKqkFVOX = str;
        this.f27694EcrQTnpuWeUzy = i;
        this.f27698ixm = num;
        this.f27695RSAaYb = num2;
        this.f27703oBRSAaY = f;
        this.f27701jtfZsNJMlC = z;
        this.f27702qkFVOXoBRSAaY = z2;
        this.f27699puWeUzyhK = z3;
        this.f27697lCixm = z4;
        this.f27696fZsNJMl = i2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Integer m29797EcrQTnpuWeUzy(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzgtj.m37387zyhKqkFVOX(j <= 4294967295L);
            return Integer.valueOf(Color.argb(zzhah.m37723zyhKqkFVOX(((j >> 24) & 255) ^ 255), zzhah.m37723zyhKqkFVOX(j & 255), zzhah.m37723zyhKqkFVOX((j >> 8) & 255), zzhah.m37723zyhKqkFVOX((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            zzeg.m34737RSAaYb("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m29798RSAaYb(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i;
                default:
                    zzeg.m34738ixm("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(str)));
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaoe m29800zyhKqkFVOX(String str, zzaoc zzaocVar) {
        zzaoe zzaoeVar;
        boolean z;
        boolean z2;
        int i;
        zzgtj.m37387zyhKqkFVOX(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i2 = zzaocVar.f27684YbLdHgwGPDjtfZsN;
        if (length != i2) {
            Object[] objArr = {Integer.valueOf(i2), Integer.valueOf(length), str};
            String str2 = zzfl.f39469zyhKqkFVOX;
            zzeg.m34738ixm("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
            return null;
        }
        try {
            String strTrim = strArrSplit[zzaocVar.f27683zyhKqkFVOX].trim();
            int i3 = zzaocVar.f27677EcrQTnpuWeUzy;
            int iM29798RSAaYb = i3 != -1 ? m29798RSAaYb(strArrSplit[i3].trim()) : -1;
            int i4 = zzaocVar.f27681ixm;
            Integer numM29797EcrQTnpuWeUzy = i4 != -1 ? m29797EcrQTnpuWeUzy(strArrSplit[i4].trim()) : null;
            int i5 = zzaocVar.f27678RSAaYb;
            Integer numM29797EcrQTnpuWeUzy2 = i5 != -1 ? m29797EcrQTnpuWeUzy(strArrSplit[i5].trim()) : null;
            int i6 = zzaocVar.f27687oBRSAaY;
            float f = -3.4028235E38f;
            if (i6 != -1) {
                zzaoeVar = null;
                try {
                    String strTrim2 = strArrSplit[i6].trim();
                    try {
                        f = Float.parseFloat(strTrim2);
                    } catch (NumberFormatException e) {
                        StringBuilder sb = new StringBuilder(String.valueOf(strTrim2).length() + 29);
                        sb.append("Failed to parse font size: '");
                        sb.append(strTrim2);
                        sb.append("'");
                        zzeg.m34737RSAaYb("SsaStyle", sb.toString(), e);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    StringBuilder sb2 = new StringBuilder(str.length() + 36);
                    sb2.append("Skipping malformed 'Style:' line: '");
                    sb2.append(str);
                    sb2.append("'");
                    zzeg.m34737RSAaYb("SsaStyle", sb2.toString(), e);
                    return zzaoeVar;
                }
            } else {
                zzaoeVar = null;
            }
            int i7 = zzaocVar.f27685jtfZsNJMlC;
            boolean z3 = i7 != -1 && m29801oBRSAaY(strArrSplit[i7].trim());
            int i8 = zzaocVar.f27686qkFVOXoBRSAaY;
            boolean z4 = i8 != -1 && m29801oBRSAaY(strArrSplit[i8].trim());
            int i9 = zzaocVar.f27682puWeUzyhK;
            if (i9 == -1 || !m29801oBRSAaY(strArrSplit[i9].trim())) {
                z = false;
                z2 = false;
            } else {
                z = false;
                z2 = true;
            }
            int i10 = zzaocVar.f27680lCixm;
            if (i10 != -1 && m29801oBRSAaY(strArrSplit[i10].trim())) {
                z = true;
            }
            int i11 = zzaocVar.f27679fZsNJMl;
            if (i11 != -1) {
                String strTrim3 = strArrSplit[i11].trim();
                try {
                    int i12 = Integer.parseInt(strTrim3.trim());
                    if (i12 == 1 || i12 == 3) {
                        i = i12;
                    } else {
                        zzeg.m34738ixm("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim3)));
                        i = -1;
                    }
                } catch (NumberFormatException unused) {
                }
            } else {
                i = -1;
            }
            new zzaoe(strTrim, iM29798RSAaYb, numM29797EcrQTnpuWeUzy, numM29797EcrQTnpuWeUzy2, f, z3, z4, z2, z, i);
            return r5;
        } catch (RuntimeException e3) {
            e = e3;
            zzaoeVar = null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m29801oBRSAaY(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            zzeg.m34737RSAaYb("SsaStyle", sb.toString(), e);
            return false;
        }
    }
}
