package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaob implements zzanl {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Pattern f27670qkFVOXoBRSAaY = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzaoa f27671EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Map f27672RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzet f27673ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f27674zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f27675jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float f27676oBRSAaY;

    public zzaob() {
        this(null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static float m29790RSAaYb(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m29791ixm(String str) {
        Matcher matcher = f27670qkFVOXoBRSAaY.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = zzfl.f39469zyhKqkFVOX;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j2 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m29792oBRSAaY(long j, List list, List list2) {
        int i;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i - 1)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:143:0x030e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzaoa zzaoaVarM29789zyhKqkFVOX;
        zzaoa zzaoaVar;
        int i3;
        Layout.Alignment alignment;
        int i4;
        int i5;
        int i6;
        Integer num;
        int i7;
        zzaob zzaobVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        zzet zzetVar = zzaobVar.f27673ixm;
        zzetVar.m35149VOXoBRSAa(bArr, i + i2);
        zzetVar.m35156ZsNJMlCixm(i);
        Charset charsetM35178OXoBRSAaYbL = zzetVar.m35178OXoBRSAaYbL();
        if (charsetM35178OXoBRSAaYbL == null) {
            charsetM35178OXoBRSAaYbL = StandardCharsets.UTF_8;
        }
        if (zzaobVar.f27674zyhKqkFVOX) {
            zzaoaVarM29789zyhKqkFVOX = zzaobVar.f27671EcrQTnpuWeUzy;
        } else {
            zzaobVar.m29793EcrQTnpuWeUzy(zzetVar, charsetM35178OXoBRSAaYbL);
            zzaoaVarM29789zyhKqkFVOX = null;
        }
        while (true) {
            String strM35175zyhKq = zzetVar.m35175zyhKq(charsetM35178OXoBRSAaYbL);
            if (strM35175zyhKq == null) {
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    List list = (List) arrayList.get(i8);
                    if (!list.isEmpty()) {
                        if (i8 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i8)).longValue();
                        zzdtVar.mo29002RSAaYb(new zzand(list, jLongValue, ((Long) arrayList2.get(i8 + 1)).longValue() - jLongValue));
                    } else if (i8 == 0) {
                        i8 = 0;
                        if (i8 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue2 = ((Long) arrayList2.get(i8)).longValue();
                        zzdtVar.mo29002RSAaYb(new zzand(list, jLongValue2, ((Long) arrayList2.get(i8 + 1)).longValue() - jLongValue2));
                    }
                    i8++;
                }
                return;
            }
            if (strM35175zyhKq.startsWith("Format:")) {
                zzaoaVarM29789zyhKqkFVOX = zzaoa.m29789zyhKqkFVOX(strM35175zyhKq);
            } else {
                if (strM35175zyhKq.startsWith("Dialogue:")) {
                    if (zzaoaVarM29789zyhKqkFVOX == null) {
                        zzeg.m34738ixm("SsaParser", "Skipping dialogue line before complete format: ".concat(strM35175zyhKq));
                    } else {
                        zzgtj.m37387zyhKqkFVOX(strM35175zyhKq.startsWith("Dialogue:"));
                        String strSubstring = strM35175zyhKq.substring(9);
                        int i9 = zzaoaVarM29789zyhKqkFVOX.f27668jtfZsNJMlC;
                        String[] strArrSplit = strSubstring.split(",", i9);
                        if (strArrSplit.length != i9) {
                            zzeg.m34738ixm("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strM35175zyhKq));
                        } else {
                            int i10 = zzaoaVarM29789zyhKqkFVOX.f27667zyhKqkFVOX;
                            if (i10 != -1) {
                                try {
                                    i3 = Integer.parseInt(strArrSplit[i10].trim());
                                } catch (RuntimeException unused) {
                                    zzeg.m34738ixm("SsaParser", "Fail to parse layer: ".concat(String.valueOf(strArrSplit[zzaoaVarM29789zyhKqkFVOX.f27667zyhKqkFVOX])));
                                    i3 = 0;
                                }
                            } else {
                                i3 = 0;
                            }
                            long jM29791ixm = m29791ixm(strArrSplit[zzaoaVarM29789zyhKqkFVOX.f27664EcrQTnpuWeUzy]);
                            if (jM29791ixm == -9223372036854775807L) {
                                zzeg.m34738ixm("SsaParser", "Skipping invalid timing: ".concat(strM35175zyhKq));
                            } else {
                                long jM29791ixm2 = m29791ixm(strArrSplit[zzaoaVarM29789zyhKqkFVOX.f27666ixm]);
                                if (jM29791ixm2 == -9223372036854775807L || jM29791ixm2 <= jM29791ixm) {
                                    zzaoaVar = zzaoaVarM29789zyhKqkFVOX;
                                    zzetVar = zzetVar;
                                    zzeg.m34738ixm("SsaParser", "Skipping invalid timing: ".concat(strM35175zyhKq));
                                } else {
                                    Map map = zzaobVar.f27672RSAaYb;
                                    zzaoe zzaoeVar = (map == null || (i7 = zzaoaVarM29789zyhKqkFVOX.f27665RSAaYb) == -1) ? null : (zzaoe) map.get(strArrSplit[i7].trim());
                                    String str = strArrSplit[zzaoaVarM29789zyhKqkFVOX.f27669oBRSAaY];
                                    zzaod zzaodVarM29796zyhKqkFVOX = zzaod.m29796zyhKqkFVOX(str);
                                    String strReplace = zzaod.m29795EcrQTnpuWeUzy(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f = zzaobVar.f27676oBRSAaY;
                                    float f2 = zzaobVar.f27675jtfZsNJMlC;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    zzcw zzcwVar = new zzcw();
                                    zzcwVar.m33338zyhKqkFVOX(spannableString);
                                    zzcwVar.m33344zyhKqkFVOX(i3);
                                    if (zzaoeVar != null) {
                                        Integer num2 = zzaoeVar.f27698ixm;
                                        zzaoaVar = zzaoaVarM29789zyhKqkFVOX;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (zzaoeVar.f27696fZsNJMl == 3 && (num = zzaoeVar.f27695RSAaYb) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f3 = zzaoeVar.f27703oBRSAaY;
                                        if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                                            zzcwVar.m33329DjtfZs(f3 / f2, 1);
                                        }
                                        boolean z = zzaoeVar.f27701jtfZsNJMlC;
                                        if (z && zzaoeVar.f27702qkFVOXoBRSAaY) {
                                            i5 = 0;
                                            i6 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i5 = 0;
                                            i6 = 33;
                                            if (z) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (zzaoeVar.f27702qkFVOXoBRSAaY) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (zzaoeVar.f27699puWeUzyhK) {
                                            spannableString.setSpan(new UnderlineSpan(), i5, spannableString.length(), i6);
                                        }
                                        if (zzaoeVar.f27697lCixm) {
                                            spannableString.setSpan(new StrikethroughSpan(), i5, spannableString.length(), i6);
                                        }
                                    } else {
                                        zzaoaVar = zzaoaVarM29789zyhKqkFVOX;
                                        zzetVar = zzetVar;
                                        f = f;
                                    }
                                    int i11 = zzaodVarM29796zyhKqkFVOX.f27693zyhKqkFVOX;
                                    if (i11 == -1) {
                                        i11 = zzaoeVar != null ? zzaoeVar.f27694EcrQTnpuWeUzy : -1;
                                    }
                                    switch (i11) {
                                        case 0:
                                        default:
                                            StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 19);
                                            sb.append("Unknown alignment: ");
                                            sb.append(i11);
                                            zzeg.m34738ixm("SsaParser", sb.toString());
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    zzcwVar.m33330RSAaYb(alignment);
                                    int i12 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                                    switch (i11) {
                                        case 0:
                                        default:
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 19);
                                            sb2.append("Unknown alignment: ");
                                            sb2.append(i11);
                                            zzeg.m34738ixm("SsaParser", sb2.toString());
                                        case -1:
                                            i4 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i4 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i4 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i4 = 2;
                                            break;
                                    }
                                    zzcwVar.m33331fZsNJMl(i4);
                                    switch (i11) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 19);
                                            sb3.append("Unknown alignment: ");
                                            sb3.append(i11);
                                            zzeg.m34738ixm("SsaParser", sb3.toString());
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i12 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i12 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i12 = 0;
                                            break;
                                    }
                                    zzcwVar.m33342qkFVOXoBRSAaY(i12);
                                    PointF pointF = zzaodVarM29796zyhKqkFVOX.f27692EcrQTnpuWeUzy;
                                    if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                        zzcwVar.m33333lCixm(m29790RSAaYb(zzcwVar.m33339YbLdHgwGPDjtfZsN()));
                                        zzcwVar.m33341jtfZsNJMlC(m29790RSAaYb(zzcwVar.m33337puWeUzyhK()), 0);
                                    } else {
                                        zzcwVar.m33333lCixm(pointF.x / f);
                                        zzcwVar.m33341jtfZsNJMlC(pointF.y / f2, 0);
                                    }
                                    zzcx zzcxVarM33343OXoBRSAaYbL = zzcwVar.m33343OXoBRSAaYbL();
                                    int iM29792oBRSAaY = m29792oBRSAaY(jM29791ixm2, arrayList2, arrayList);
                                    for (int iM29792oBRSAaY2 = m29792oBRSAaY(jM29791ixm, arrayList2, arrayList); iM29792oBRSAaY2 < iM29792oBRSAaY; iM29792oBRSAaY2++) {
                                        ((List) arrayList.get(iM29792oBRSAaY2)).add(zzcxVarM33343OXoBRSAaYbL);
                                    }
                                }
                            }
                        }
                    }
                    zzaoaVar = zzaoaVarM29789zyhKqkFVOX;
                    zzetVar = zzetVar;
                } else {
                    zzaoaVar = zzaoaVarM29789zyhKqkFVOX;
                    zzetVar = zzetVar;
                }
                zzaobVar = this;
                charsetM35178OXoBRSAaYbL = charsetM35178OXoBRSAaYbL;
                zzaoaVarM29789zyhKqkFVOX = zzaoaVar;
                zzetVar = zzetVar;
            }
        }
    }

    public zzaob(List list) {
        this.f27676oBRSAaY = -3.4028235E38f;
        this.f27675jtfZsNJMlC = -3.4028235E38f;
        this.f27673ixm = new zzet();
        if (list == null || list.isEmpty()) {
            this.f27674zyhKqkFVOX = false;
            this.f27671EcrQTnpuWeUzy = null;
            return;
        }
        this.f27674zyhKqkFVOX = true;
        String strM35697Cixm = zzfl.m35697Cixm((byte[]) list.get(0));
        zzgtj.m37387zyhKqkFVOX(strM35697Cixm.startsWith("Format:"));
        zzaoa zzaoaVarM29789zyhKqkFVOX = zzaoa.m29789zyhKqkFVOX(strM35697Cixm);
        zzaoaVarM29789zyhKqkFVOX.getClass();
        this.f27671EcrQTnpuWeUzy = zzaoaVarM29789zyhKqkFVOX;
        m29793EcrQTnpuWeUzy(new zzet((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29793EcrQTnpuWeUzy(zzet zzetVar, Charset charset) {
        while (true) {
            String strM35175zyhKq = zzetVar.m35175zyhKq(charset);
            if (strM35175zyhKq != null) {
                if ("[Script Info]".equalsIgnoreCase(strM35175zyhKq)) {
                    while (true) {
                        String strM35175zyhKq2 = zzetVar.m35175zyhKq(charset);
                        if (strM35175zyhKq2 == null || (zzetVar.m35173LdHgwGPDjtfZsNJM() != 0 && zzetVar.m35143xb13f1487(charset) == 91)) {
                            break;
                        }
                        String[] strArrSplit = strM35175zyhKq2.split(":");
                        if (strArrSplit.length == 2) {
                            String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(strArrSplit[0].trim());
                            switch (strM37360zyhKqkFVOX.hashCode()) {
                                case 1879649548:
                                    if (strM37360zyhKqkFVOX.equals(UnvuQm.fPedJLbADGR)) {
                                        this.f27676oBRSAaY = Float.parseFloat(strArrSplit[1].trim());
                                    }
                                    break;
                                case 1879649549:
                                    if (strM37360zyhKqkFVOX.equals("playresy")) {
                                        try {
                                            this.f27675jtfZsNJMlC = Float.parseFloat(strArrSplit[1].trim());
                                        } catch (NumberFormatException unused) {
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                } else if ("[V4+ Styles]".equalsIgnoreCase(strM35175zyhKq)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    zzaoc zzaocVarM29794zyhKqkFVOX = null;
                    while (true) {
                        String strM35175zyhKq3 = zzetVar.m35175zyhKq(charset);
                        if (strM35175zyhKq3 != null && (zzetVar.m35173LdHgwGPDjtfZsNJM() == 0 || zzetVar.m35143xb13f1487(charset) != 91)) {
                            if (strM35175zyhKq3.startsWith("Format:")) {
                                zzaocVarM29794zyhKqkFVOX = zzaoc.m29794zyhKqkFVOX(strM35175zyhKq3);
                            } else if (strM35175zyhKq3.startsWith("Style:")) {
                                if (zzaocVarM29794zyhKqkFVOX == null) {
                                    zzeg.m34738ixm("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strM35175zyhKq3));
                                } else {
                                    zzaoe zzaoeVarM29800zyhKqkFVOX = zzaoe.m29800zyhKqkFVOX(strM35175zyhKq3, zzaocVarM29794zyhKqkFVOX);
                                    if (zzaoeVarM29800zyhKqkFVOX != null) {
                                        linkedHashMap.put(zzaoeVarM29800zyhKqkFVOX.f27700zyhKqkFVOX, zzaoeVarM29800zyhKqkFVOX);
                                    }
                                }
                            }
                        }
                    }
                    this.f27672RSAaYb = linkedHashMap;
                } else if ("[V4 Styles]".equalsIgnoreCase(strM35175zyhKq)) {
                    zzeg.m34736EcrQTnpuWeUzy("SsaParser", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strM35175zyhKq)) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
