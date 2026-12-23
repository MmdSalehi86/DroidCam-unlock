package com.google.android.material.carousel;

import androidx.core.math.MathUtils;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.InterfaceC1995aYbLdHgw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.material.carousel.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class RSAaYb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f49206EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float[] f49207RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f49208ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ixm f49209zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final float f49210jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final float f49211qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float[] f49212oBRSAaY;

    /* JADX INFO: renamed from: com.google.android.material.carousel.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f49213zyhKqkFVOX;

        static {
            int[] iArr = new int[com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX.values().length];
            f49213zyhKqkFVOX = iArr;
            try {
                iArr[com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public RSAaYb(ixm ixmVar, List list, List list2) {
        this.f49209zyhKqkFVOX = ixmVar;
        this.f49206EcrQTnpuWeUzy = Collections.unmodifiableList(list);
        this.f49208ixm = Collections.unmodifiableList(list2);
        float f = ((ixm) list.get(list.size() - 1)).m46006RSAaYb().f49233zyhKqkFVOX - ixmVar.m46006RSAaYb().f49233zyhKqkFVOX;
        this.f49210jtfZsNJMlC = f;
        float f2 = ixmVar.m46013YbLdHgwGPDjtfZsN().f49233zyhKqkFVOX - ((ixm) list2.get(list2.size() - 1)).m46013YbLdHgwGPDjtfZsN().f49233zyhKqkFVOX;
        this.f49211qkFVOXoBRSAaY = f2;
        this.f49207RSAaYb = m45985qkFVOXoB(f, list, true);
        this.f49212oBRSAaY = m45985qkFVOXoB(f2, list2, false);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m45978EcrQTnpuWeUzy(ixm ixmVar, float f) {
        for (int iM46007fZsNJMl = ixmVar.m46007fZsNJMl(); iM46007fZsNJMl < ixmVar.m46011puWeUzyhK().size(); iM46007fZsNJMl++) {
            if (f == ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(iM46007fZsNJMl)).f49231ixm) {
                return iM46007fZsNJMl;
            }
        }
        return ixmVar.m46011puWeUzyhK().size() - 1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m45979RSAaYb(ixm ixmVar, float f) {
        for (int iM46010ixm = ixmVar.m46010ixm() - 1; iM46010ixm >= 0; iM46010ixm--) {
            if (f == ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(iM46010ixm)).f49231ixm) {
                return iM46010ixm;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static List m45980EcrQTnpuWeU(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, ixm ixmVar, float f, float f2, com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX enumC0118zyhKqkFVOX) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ixmVar);
        int iM45987ixm = m45987ixm(ixmVar);
        int iMo24430zyhKqkFVOX = interfaceC1995aYbLdHgw.mo24432qkFVOXoBRSAaY() ? interfaceC1995aYbLdHgw.mo24430zyhKqkFVOX() : interfaceC1995aYbLdHgw.mo24429EcrQTnpuWeUzy();
        if (!m45993zyhKqkFVOX(ixmVar) && iM45987ixm != -1) {
            int iM46010ixm = ixmVar.m46010ixm() - iM45987ixm;
            float f3 = ixmVar.m46006RSAaYb().f49229EcrQTnpuWeUzy - (ixmVar.m46006RSAaYb().f49230RSAaYb / 2.0f);
            if (iM46010ixm <= 0 && ixmVar.m46004EcrQTnpuWeUzy().f49234jtfZsNJMlC > 0.0f) {
                arrayList.add(m45989AaYbLdHgwGPDjtfZ(ixmVar, f3 + ixmVar.m46004EcrQTnpuWeUzy().f49234jtfZsNJMlC + f2, iMo24430zyhKqkFVOX));
                return arrayList;
            }
            float f4 = 0.0f;
            for (int i = 0; i < iM46010ixm; i++) {
                ixm ixmVar2 = (ixm) arrayList.get(arrayList.size() - 1);
                int i2 = iM45987ixm + i;
                int size = ixmVar.m46011puWeUzyhK().size() - 1;
                f4 += ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(i2)).f49234jtfZsNJMlC;
                int i3 = i2 - 1;
                if (i3 >= 0) {
                    size = m45978EcrQTnpuWeUzy(ixmVar2, ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(i3)).f49231ixm) - 1;
                }
                int i4 = iMo24430zyhKqkFVOX;
                ixm ixmVarM45986ixm = m45986ixm(ixmVar2, iM45987ixm, size, f3 + f4, (ixmVar.m46010ixm() - i) - 1, (ixmVar.m46007fZsNJMl() - i) - 1, i4);
                iMo24430zyhKqkFVOX = i4;
                if (i == iM46010ixm - 1 && f2 > 0.0f) {
                    ixmVarM45986ixm = m45981lCixm(ixmVarM45986ixm, f2, iMo24430zyhKqkFVOX, true, f, enumC0118zyhKqkFVOX);
                }
                arrayList.add(ixmVarM45986ixm);
            }
        } else if (f2 > 0.0f) {
            arrayList.add(m45981lCixm(ixmVar, f2, iMo24430zyhKqkFVOX, true, f, enumC0118zyhKqkFVOX));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static ixm m45981lCixm(ixm ixmVar, float f, int i, boolean z, float f2, com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX enumC0118zyhKqkFVOX) {
        return zyhKqkFVOX.f49213zyhKqkFVOX[enumC0118zyhKqkFVOX.ordinal()] != 1 ? m45982sNJMlCixm(ixmVar, f, i, z) : m45991xm(ixmVar, f, i, z, f2);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static ixm m45982sNJMlCixm(ixm ixmVar, float f, int i, boolean z) {
        ArrayList arrayList = new ArrayList(ixmVar.m46011puWeUzyhK());
        ixm.EcrQTnpuWeUzy ecrQTnpuWeUzy = new ixm.EcrQTnpuWeUzy(ixmVar.m46016qkFVOXoBRSAaY(), i);
        boolean z2 = true;
        int size = z ? 0 : arrayList.size() - 1;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ixm.C0117ixm c0117ixm = (ixm.C0117ixm) arrayList.get(i2);
            if (c0117ixm.f49236oBRSAaY && i2 == size) {
                ecrQTnpuWeUzy.m46027oBRSAaY(c0117ixm.f49229EcrQTnpuWeUzy, c0117ixm.f49231ixm, c0117ixm.f49230RSAaYb, false, true, c0117ixm.f49234jtfZsNJMlC);
            } else {
                float f2 = c0117ixm.f49229EcrQTnpuWeUzy;
                float f3 = z ? f2 + f : f2 - f;
                float f4 = z ? f : 0.0f;
                float f5 = z ? 0.0f : f;
                boolean z3 = (i2 < ixmVar.m46010ixm() || i2 > ixmVar.m46007fZsNJMl()) ? false : z2;
                float f6 = f3;
                float f7 = c0117ixm.f49231ixm;
                float f8 = c0117ixm.f49230RSAaYb;
                ecrQTnpuWeUzy.m46025jtfZsNJMlC(f6, f7, f8, z3, c0117ixm.f49236oBRSAaY, Math.abs(z ? Math.max(0.0f, ((f8 / 2.0f) + f6) - i) : Math.min(0.0f, f6 - (f8 / 2.0f))), f4, f5);
            }
            i2++;
            z2 = true;
        }
        return ecrQTnpuWeUzy.m46021lCixm();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static ixm m45983DjtfZsNJMl(List list, float f, float[] fArr) {
        float[] fArrM45984RSAaYbLdHgwGP = m45984RSAaYbLdHgwGP(list, f, fArr);
        return ixm.m46003RSAaYbLdHgwGP((ixm) list.get((int) fArrM45984RSAaYbLdHgwGP[1]), (ixm) list.get((int) fArrM45984RSAaYbLdHgwGP[2]), fArrM45984RSAaYbLdHgwGP[0]);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static float[] m45984RSAaYbLdHgwGP(List list, float f, float[] fArr) {
        int size = list.size();
        float f2 = fArr[0];
        int i = 1;
        while (i < size) {
            float f3 = fArr[i];
            if (f <= f3) {
                return new float[]{AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(0.0f, 1.0f, f2, f3, f), i - 1, i};
            }
            i++;
            f2 = f3;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static float[] m45985qkFVOXoB(float f, List list, boolean z) {
        int size = list.size();
        float[] fArr = new float[size];
        int i = 1;
        while (i < size) {
            int i2 = i - 1;
            ixm ixmVar = (ixm) list.get(i2);
            ixm ixmVar2 = (ixm) list.get(i);
            fArr[i] = i == size + (-1) ? 1.0f : fArr[i2] + ((z ? ixmVar2.m46006RSAaYb().f49233zyhKqkFVOX - ixmVar.m46006RSAaYb().f49233zyhKqkFVOX : ixmVar.m46013YbLdHgwGPDjtfZsN().f49233zyhKqkFVOX - ixmVar2.m46013YbLdHgwGPDjtfZsN().f49233zyhKqkFVOX) / f);
            i++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static ixm m45986ixm(ixm ixmVar, int i, int i2, float f, int i3, int i4, int i5) {
        ArrayList arrayList = new ArrayList(ixmVar.m46011puWeUzyhK());
        arrayList.add(i2, (ixm.C0117ixm) arrayList.remove(i));
        ixm.EcrQTnpuWeUzy ecrQTnpuWeUzy = new ixm.EcrQTnpuWeUzy(ixmVar.m46016qkFVOXoBRSAaY(), i5);
        int i6 = 0;
        while (i6 < arrayList.size()) {
            ixm.C0117ixm c0117ixm = (ixm.C0117ixm) arrayList.get(i6);
            float f2 = c0117ixm.f49230RSAaYb;
            ecrQTnpuWeUzy.m46027oBRSAaY(f + (f2 / 2.0f), c0117ixm.f49231ixm, f2, i6 >= i3 && i6 <= i4, c0117ixm.f49236oBRSAaY, c0117ixm.f49234jtfZsNJMlC);
            f += c0117ixm.f49230RSAaYb;
            i6++;
        }
        return ecrQTnpuWeUzy.m46021lCixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m45987ixm(ixm ixmVar) {
        for (int i = 0; i < ixmVar.m46011puWeUzyhK().size(); i++) {
            if (!((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(i)).f49236oBRSAaY) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static List m45988zyhKq(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, ixm ixmVar, float f, float f2, com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX enumC0118zyhKqkFVOX) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ixmVar);
        int iM45994oBRSAaY = m45994oBRSAaY(ixmVar);
        int iMo24430zyhKqkFVOX = interfaceC1995aYbLdHgw.mo24432qkFVOXoBRSAaY() ? interfaceC1995aYbLdHgw.mo24430zyhKqkFVOX() : interfaceC1995aYbLdHgw.mo24429EcrQTnpuWeUzy();
        if (!m45992OXoBRSAaYbL(interfaceC1995aYbLdHgw, ixmVar) && iM45994oBRSAaY != -1) {
            int iM46007fZsNJMl = iM45994oBRSAaY - ixmVar.m46007fZsNJMl();
            float f3 = ixmVar.m46006RSAaYb().f49229EcrQTnpuWeUzy - (ixmVar.m46006RSAaYb().f49230RSAaYb / 2.0f);
            if (iM46007fZsNJMl <= 0 && ixmVar.m46008lCixm().f49234jtfZsNJMlC > 0.0f) {
                arrayList.add(m45989AaYbLdHgwGPDjtfZ(ixmVar, (f3 - ixmVar.m46008lCixm().f49234jtfZsNJMlC) - f2, iMo24430zyhKqkFVOX));
                return arrayList;
            }
            float f4 = 0.0f;
            int i = 0;
            while (i < iM46007fZsNJMl) {
                ixm ixmVar2 = (ixm) arrayList.get(arrayList.size() - 1);
                int i2 = iM45994oBRSAaY - i;
                float f5 = f4 + ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(i2)).f49234jtfZsNJMlC;
                int i3 = i2 + 1;
                int i4 = iMo24430zyhKqkFVOX;
                ixm ixmVarM45986ixm = m45986ixm(ixmVar2, iM45994oBRSAaY, i3 < ixmVar.m46011puWeUzyhK().size() ? m45979RSAaYb(ixmVar2, ((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(i3)).f49231ixm) + 1 : 0, f3 - f5, ixmVar.m46010ixm() + i + 1, ixmVar.m46007fZsNJMl() + i + 1, i4);
                if (i == iM46007fZsNJMl - 1 && f2 > 0.0f) {
                    ixmVarM45986ixm = m45981lCixm(ixmVarM45986ixm, f2, i4, false, f, enumC0118zyhKqkFVOX);
                    i4 = i4;
                }
                arrayList.add(ixmVarM45986ixm);
                i++;
                iMo24430zyhKqkFVOX = i4;
                f4 = f5;
            }
        } else if (f2 > 0.0f) {
            arrayList.add(m45981lCixm(ixmVar, f2, iMo24430zyhKqkFVOX, false, f, enumC0118zyhKqkFVOX));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static ixm m45989AaYbLdHgwGPDjtfZ(ixm ixmVar, float f, int i) {
        return m45986ixm(ixmVar, 0, 0, f, ixmVar.m46010ixm(), ixmVar.m46007fZsNJMl(), i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static RSAaYb m45990jtfZsNJMlC(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, ixm ixmVar, float f, float f2, float f3, com.google.android.material.carousel.zyhKqkFVOX.EnumC0118zyhKqkFVOX enumC0118zyhKqkFVOX) {
        return new RSAaYb(ixmVar, m45980EcrQTnpuWeU(interfaceC1995aYbLdHgw, ixmVar, f, f2, enumC0118zyhKqkFVOX), m45988zyhKq(interfaceC1995aYbLdHgw, ixmVar, f, f3, enumC0118zyhKqkFVOX));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static ixm m45991xm(ixm ixmVar, float f, int i, boolean z, float f2) {
        ArrayList arrayList = new ArrayList(ixmVar.m46011puWeUzyhK());
        ixm.EcrQTnpuWeUzy ecrQTnpuWeUzy = new ixm.EcrQTnpuWeUzy(ixmVar.m46016qkFVOXoBRSAaY(), i);
        float fM46009qkFVOXoB = f / ixmVar.m46009qkFVOXoB();
        float f3 = z ? f : 0.0f;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ixm.C0117ixm c0117ixm = (ixm.C0117ixm) arrayList.get(i2);
            if (c0117ixm.f49236oBRSAaY) {
                ecrQTnpuWeUzy.m46027oBRSAaY(c0117ixm.f49229EcrQTnpuWeUzy, c0117ixm.f49231ixm, c0117ixm.f49230RSAaYb, false, true, c0117ixm.f49234jtfZsNJMlC);
            } else {
                boolean z2 = i2 >= ixmVar.m46010ixm() && i2 <= ixmVar.m46007fZsNJMl();
                float f4 = c0117ixm.f49230RSAaYb - fM46009qkFVOXoB;
                float fM46029EcrQTnpuWeUzy = com.google.android.material.carousel.zyhKqkFVOX.m46029EcrQTnpuWeUzy(f4, ixmVar.m46016qkFVOXoBRSAaY(), f2);
                float f5 = (f4 / 2.0f) + f3;
                float fAbs = Math.abs(f5 - c0117ixm.f49229EcrQTnpuWeUzy);
                ecrQTnpuWeUzy.m46025jtfZsNJMlC(f5, fM46029EcrQTnpuWeUzy, f4, z2, false, c0117ixm.f49234jtfZsNJMlC, z ? fAbs : 0.0f, z ? 0.0f : fAbs);
                f3 += f4;
            }
            i2++;
        }
        return ecrQTnpuWeUzy.m46021lCixm();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m45992OXoBRSAaYbL(InterfaceC1995aYbLdHgw interfaceC1995aYbLdHgw, ixm ixmVar) {
        int iMo24429EcrQTnpuWeUzy = interfaceC1995aYbLdHgw.mo24429EcrQTnpuWeUzy();
        if (interfaceC1995aYbLdHgw.mo24432qkFVOXoBRSAaY()) {
            iMo24429EcrQTnpuWeUzy = interfaceC1995aYbLdHgw.mo24430zyhKqkFVOX();
        }
        return ixmVar.m46008lCixm().f49229EcrQTnpuWeUzy + (ixmVar.m46008lCixm().f49230RSAaYb / 2.0f) <= ((float) iMo24429EcrQTnpuWeUzy) && ixmVar.m46008lCixm() == ixmVar.m46005DjtfZs();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m45993zyhKqkFVOX(ixm ixmVar) {
        return ixmVar.m46004EcrQTnpuWeUzy().f49229EcrQTnpuWeUzy - (ixmVar.m46004EcrQTnpuWeUzy().f49230RSAaYb / 2.0f) >= 0.0f && ixmVar.m46004EcrQTnpuWeUzy() == ixmVar.m46017oBRSAaY();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m45994oBRSAaY(ixm ixmVar) {
        for (int size = ixmVar.m46011puWeUzyhK().size() - 1; size >= 0; size--) {
            if (!((ixm.C0117ixm) ixmVar.m46011puWeUzyhK().get(size)).f49236oBRSAaY) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public ixm m45995DjtfZs() {
        List list = this.f49206EcrQTnpuWeUzy;
        return (ixm) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ixm m45996fZsNJMl(float f, float f2, float f3) {
        return m46000YbLdHgwGPDjtfZsN(f, f2, f3, false);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Map m45997lCixm(int i, int i2, int i3, boolean z) {
        float fM46016qkFVOXoBRSAaY = this.f49209zyhKqkFVOX.m46016qkFVOXoBRSAaY();
        HashMap map = new HashMap();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= i) {
                break;
            }
            int i6 = z ? (i - i4) - 1 : i4;
            if (i6 * fM46016qkFVOXoBRSAaY * (z ? -1 : 1) > i3 - this.f49211qkFVOXoBRSAaY || i4 >= i - this.f49208ixm.size()) {
                Integer numValueOf = Integer.valueOf(i6);
                List list = this.f49208ixm;
                map.put(numValueOf, (ixm) list.get(MathUtils.m4519EcrQTnpuWeUzy(i5, 0, list.size() - 1)));
                i5++;
            }
            i4++;
        }
        int i7 = 0;
        for (int i8 = i - 1; i8 >= 0; i8--) {
            int i9 = z ? (i - i8) - 1 : i8;
            if (i9 * fM46016qkFVOXoBRSAaY * (z ? -1 : 1) < i2 + this.f49210jtfZsNJMlC || i8 < this.f49206EcrQTnpuWeUzy.size()) {
                Integer numValueOf2 = Integer.valueOf(i9);
                List list2 = this.f49206EcrQTnpuWeUzy;
                map.put(numValueOf2, (ixm) list2.get(MathUtils.m4519EcrQTnpuWeUzy(i7, 0, list2.size() - 1)));
                i7++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ixm m45998puWeUzyhK() {
        List list = this.f49208ixm;
        return (ixm) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ixm m45999zyhKqkFVOX(List list, float f, float[] fArr) {
        float[] fArrM45984RSAaYbLdHgwGP = m45984RSAaYbLdHgwGP(list, f, fArr);
        return fArrM45984RSAaYbLdHgwGP[0] >= 0.5f ? (ixm) list.get((int) fArrM45984RSAaYbLdHgwGP[2]) : (ixm) list.get((int) fArrM45984RSAaYbLdHgwGP[1]);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ixm m46000YbLdHgwGPDjtfZsN(float f, float f2, float f3, boolean z) {
        float fM25377EcrQTnpuWeUzy;
        List list;
        float[] fArr;
        float f4 = this.f49210jtfZsNJMlC + f2;
        float f5 = f3 - this.f49211qkFVOXoBRSAaY;
        float f6 = m45995DjtfZs().m46004EcrQTnpuWeUzy().f49235qkFVOXoBRSAaY;
        float f7 = m45998puWeUzyhK().m46004EcrQTnpuWeUzy().f49232puWeUzyhK;
        if (this.f49210jtfZsNJMlC == f6) {
            f4 += f6;
        }
        if (this.f49211qkFVOXoBRSAaY == f7) {
            f5 -= f7;
        }
        if (f < f4) {
            fM25377EcrQTnpuWeUzy = AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(1.0f, 0.0f, f2, f4, f);
            list = this.f49206EcrQTnpuWeUzy;
            fArr = this.f49207RSAaYb;
        } else {
            if (f <= f5) {
                return this.f49209zyhKqkFVOX;
            }
            fM25377EcrQTnpuWeUzy = AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(0.0f, 1.0f, f5, f3, f);
            list = this.f49208ixm;
            fArr = this.f49212oBRSAaY;
        }
        return z ? m45999zyhKqkFVOX(list, fM25377EcrQTnpuWeUzy, fArr) : m45983DjtfZsNJMl(list, fM25377EcrQTnpuWeUzy, fArr);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ixm m46001qkFVOXoBRSAaY() {
        return this.f49209zyhKqkFVOX;
    }
}
