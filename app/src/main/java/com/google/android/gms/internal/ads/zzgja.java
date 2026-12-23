package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgja extends zzgix {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final DisplayMetrics f41153puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f41154jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzght f41155qkFVOXoBRSAaY;

    public zzgja(zzaxm zzaxmVar, zzght zzghtVar, Map map, DisplayMetrics displayMetrics, zzgqh zzgqhVar) {
        super("g8Hou5USbHgGLmPw1BkH9QPyVyp2SXRCRzY3yGPbL7sxfyxqHR6KXwoo/P2bI6wU", "utPmmlJBn3DsRsjWpEfYOH8JhF0hoTbnHHSBi5azvE0=", zzaxmVar, zzghtVar, zzgqhVar.m37255zyhKqkFVOX(123));
        this.f41155qkFVOXoBRSAaY = zzghtVar;
        this.f41154jtfZsNJMlC = map;
        this.f41153puWeUzyhK = displayMetrics;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m37048EcrQTnpuWeUzy(double d, DisplayMetrics displayMetrics) {
        return Math.round(d / ((double) displayMetrics.density));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m37049ixm(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == 0.0f) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzgix
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37034zyhKqkFVOX(Method method, zzaxm zzaxmVar) {
        Object[] objArr;
        Map map = this.f41154jtfZsNJMlC;
        Object obj = (MotionEvent) map.get("nv");
        DisplayMetrics displayMetrics = this.f41153puWeUzyhK;
        Object[] objArr2 = (Object[]) method.invoke("", obj, displayMetrics);
        objArr2.getClass();
        zzayi zzayiVarM30457SAaYbLdH = zzayj.m30457SAaYbLdH();
        Object obj2 = objArr2[0];
        if (obj2 != null && objArr2[1] != null) {
            zzayiVarM30457SAaYbLdH.m30449Cixm(((Long) obj2).longValue());
            zzayiVarM30457SAaYbLdH.m30443XoBRSAaYbLdHgw(((Long) objArr2[1]).longValue());
        }
        Object obj3 = objArr2[2];
        if (obj3 != null) {
            zzayiVarM30457SAaYbLdH.m30448sNJMlCixm(((Long) obj3).longValue());
        }
        Object obj4 = objArr2[3];
        if (obj4 != null) {
            zzayiVarM30457SAaYbLdH.m30439xb13f1487(((Long) obj4).longValue());
        }
        Object obj5 = objArr2[4];
        if (obj5 != null) {
            zzayiVarM30457SAaYbLdH.m30444eUzyhK(((Long) obj5).longValue());
        }
        Object obj6 = objArr2[5];
        if (obj6 != null) {
            zzayiVarM30457SAaYbLdH.m30438(((Long) obj6).longValue() != 0 ? 2 : 1);
        }
        Object obj7 = objArr2[6];
        if (obj7 != null) {
            zzayiVarM30457SAaYbLdH.m30446YbLdHgwGPDjtfZsN(((Long) obj7).longValue());
        }
        Object obj8 = objArr2[7];
        if (obj8 != null) {
            zzayiVarM30457SAaYbLdH.m30441zyhKq(((Long) obj8).longValue());
        }
        Object obj9 = objArr2[8];
        if (obj9 != null) {
            zzayiVarM30457SAaYbLdH.m30447Cixm(((Long) obj9).longValue() != 0 ? 2 : 1);
        }
        synchronized (zzaxmVar) {
            try {
                Method methodMo37025qkFVOXoBRSAaY = this.f41155qkFVOXoBRSAaY.mo37025qkFVOXoBRSAaY("RYti6RI2h2/Y2PXof3Gp1AbX+o/wefouwN7AnDg2eTa2HyxUpoBLBymHRKB/R/xV", "RPcTI+OBxtVdwgZKiN6UGH5Wjl+q93TfecmKmwPvnok=");
                if (methodMo37025qkFVOXoBRSAaY == null || (objArr = (Object[]) methodMo37025qkFVOXoBRSAaY.invoke("", (MotionEvent) map.get("nv"), displayMetrics)) == null) {
                    throw null;
                }
                Object obj10 = objArr[0];
                if (obj10 != null) {
                    zzaxmVar.m30378LdHgwGPDj(((Long) obj10).longValue());
                }
                Object obj11 = objArr[1];
                if (obj11 != null) {
                    zzaxmVar.m30416HgwGPDjtfZsNJMl(((Long) obj11).longValue());
                }
                Object obj12 = objArr[2];
                if (obj12 != null) {
                    zzaxmVar.m30415Cixm(((Long) obj12).longValue());
                }
                Object obj13 = objArr[3];
                if (obj13 != null) {
                    zzaxmVar.m30409EcrQTnpuWeUzy(((Long) obj13).longValue());
                }
                Object obj14 = objArr[4];
                if (obj14 != null) {
                    zzaxmVar.m30381kFVOXoB(((Long) obj14).longValue());
                }
                zzggn zzggnVar = (zzggn) map.get("oe");
                if (zzggnVar != null) {
                    long j = zzggnVar.f40777zyhKqkFVOX;
                    if (j > 0) {
                        zzaxmVar.m30395XoBRSAaYbLdH(j);
                    }
                    long j2 = zzggnVar.f40771EcrQTnpuWeUzy;
                    if (j2 > 0) {
                        zzaxmVar.m30410npuWeUzy(j2);
                    }
                    long j3 = zzggnVar.f40775ixm;
                    if (j3 > 0) {
                        zzaxmVar.m30393TnpuWeUzyhK(j3);
                    }
                    long j4 = zzggnVar.f40772RSAaYb;
                    if (j4 > 0) {
                        zzaxmVar.m30402Cixm(j4);
                    }
                }
                zzggn zzggnVar2 = (zzggn) map.get("oe");
                if (zzggnVar2 != null && zzggnVar2.f40777zyhKqkFVOX != 0 && m37049ixm(displayMetrics)) {
                    double d = zzggnVar2.f40780qkFVOXoBRSAaY;
                    if (displayMetrics == null) {
                        throw null;
                    }
                    zzayiVarM30457SAaYbLdH.m30445x6428a58a(m37048EcrQTnpuWeUzy(d, displayMetrics));
                    zzayiVarM30457SAaYbLdH.m30452ixm(m37048EcrQTnpuWeUzy(zzggnVar2.f40773fZsNJMl - zzggnVar2.f40776puWeUzyhK, displayMetrics));
                    zzayiVarM30457SAaYbLdH.m30455Cixm(m37048EcrQTnpuWeUzy(zzggnVar2.f40778YbLdHgwGPDjtfZsN - zzggnVar2.f40774lCixm, displayMetrics));
                    zzayiVarM30457SAaYbLdH.m30450YbLdHgwG(m37048EcrQTnpuWeUzy(zzggnVar2.f40776puWeUzyhK, displayMetrics));
                    zzayiVarM30457SAaYbLdH.m30437vIEcrQTnpuWeU(m37048EcrQTnpuWeUzy(zzggnVar2.f40774lCixm, displayMetrics));
                    MotionEvent motionEvent = (MotionEvent) map.get("nv");
                    if (motionEvent != null) {
                        long jM37048EcrQTnpuWeUzy = m37048EcrQTnpuWeUzy(((zzggnVar2.f40776puWeUzyhK - zzggnVar2.f40773fZsNJMl) + motionEvent.getRawX()) - motionEvent.getX(), displayMetrics);
                        if (jM37048EcrQTnpuWeUzy != 0) {
                            zzayiVarM30457SAaYbLdH.m30442LdHgwGPDjtfZ(jM37048EcrQTnpuWeUzy);
                        }
                        long jM37048EcrQTnpuWeUzy2 = m37048EcrQTnpuWeUzy(((zzggnVar2.f40774lCixm - zzggnVar2.f40778YbLdHgwGPDjtfZsN) + motionEvent.getRawY()) - motionEvent.getY(), displayMetrics);
                        if (jM37048EcrQTnpuWeUzy2 != 0) {
                            zzayiVarM30457SAaYbLdH.m30456tfZsNJMlCixm(jM37048EcrQTnpuWeUzy2);
                        }
                    }
                }
                zzaxmVar.m30398YbLdHgwGPDjtfZsN(zzayiVarM30457SAaYbLdH);
                zzggo[] zzggoVarArr = (zzggo[]) map.get("ro");
                if (zzggoVarArr != null && m37049ixm(displayMetrics)) {
                    for (int i = 0; i <= zzggoVarArr.length - 2; i++) {
                        zzggo zzggoVar = zzggoVarArr[i];
                        zzayi zzayiVarM30457SAaYbLdH2 = zzayj.m30457SAaYbLdH();
                        double d2 = zzggoVar.f40783zyhKqkFVOX;
                        if (displayMetrics == null) {
                            throw null;
                        }
                        zzayiVarM30457SAaYbLdH2.m30449Cixm(m37048EcrQTnpuWeUzy(d2, displayMetrics));
                        zzayiVarM30457SAaYbLdH2.m30443XoBRSAaYbLdHgw(m37048EcrQTnpuWeUzy(zzggoVar.f40782EcrQTnpuWeUzy, displayMetrics));
                        zzaxmVar.m30421Cixm((zzayj) zzayiVarM30457SAaYbLdH2.m39587LdHgwGPDjtfZsNJM());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
