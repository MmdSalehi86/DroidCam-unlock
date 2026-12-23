package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyx {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Object f40267jtfZsNJMlC = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SharedPreferences f40268EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfye f40269RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f40270ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f40271zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f40272oBRSAaY;

    public zzfyx(Context context, zzbds zzbdsVar, zzfye zzfyeVar, boolean z) {
        this.f40272oBRSAaY = false;
        this.f40271zyhKqkFVOX = context;
        this.f40270ixm = Integer.toString(zzbdsVar.mo30856zyhKqkFVOX());
        this.f40268EcrQTnpuWeUzy = context.getSharedPreferences("pcvmspf", 0);
        this.f40269RSAaYb = zzfyeVar;
        this.f40272oBRSAaY = z;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m36578puWeUzyhK(zzbdu zzbduVar) {
        zzbea zzbeaVarM30883hKqkFVOXoB = zzbeb.m30883hKqkFVOXoB();
        zzbeaVarM30883hKqkFVOXoB.m30881Cixm(zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH());
        zzbeaVarM30883hKqkFVOXoB.m30879XoBRSAaYbLdHgw(zzbduVar.m30861SAaYbLdH().m30896zyhK());
        zzbeaVarM30883hKqkFVOXoB.m30882YbLdHgw(zzbduVar.m30861SAaYbLdH().m30888RSAaYbLdHg());
        zzbeaVarM30883hKqkFVOXoB.m30878OXoBRS(zzbduVar.m30861SAaYbLdH().m30892kFVOXoBRSAaY());
        zzbeaVarM30883hKqkFVOXoB.m30880eUzyhK(zzbduVar.m30861SAaYbLdH().m30890Cixm());
        return Hex.m28760zyhKqkFVOX(((zzbeb) zzbeaVarM30883hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m36579EcrQTnpuWeUzy(zzbdu zzbduVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f40267jtfZsNJMlC) {
            try {
                if (!zzfyr.m36573EcrQTnpuWeUzy(new File(m36588oBRSAaY(zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH()), "pcbc"), zzbduVar.m30860Cixm().m39353ixm())) {
                    m36582lCixm(4020, jCurrentTimeMillis);
                    return false;
                }
                String strM36578puWeUzyhK = m36578puWeUzyhK(zzbduVar);
                SharedPreferences.Editor editorEdit = this.f40268EcrQTnpuWeUzy.edit();
                editorEdit.putString(m36587qkFVOXoBRSAaY(), strM36578puWeUzyhK);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    m36582lCixm(5015, jCurrentTimeMillis);
                } else {
                    m36582lCixm(4021, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m36580RSAaYb(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f40267jtfZsNJMlC) {
            try {
                zzbeb zzbebVarM36585YbLdHgwGPDjtfZsN = m36585YbLdHgwGPDjtfZsN(1);
                if (zzbebVarM36585YbLdHgwGPDjtfZsN == null) {
                    m36582lCixm(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileM36588oBRSAaY = m36588oBRSAaY(zzbebVarM36585YbLdHgwGPDjtfZsN.m30893SAaYbLdH());
                if (!new File(fileM36588oBRSAaY, "pcam.jar").exists()) {
                    m36582lCixm(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileM36588oBRSAaY, "pcbc").exists()) {
                    m36582lCixm(5019, jCurrentTimeMillis);
                    return true;
                }
                m36582lCixm(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m36581fZsNJMl(int i, long j, String str) {
        this.f40269RSAaYb.mo27355zyhKqkFVOX(i, j, str);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m36582lCixm(int i, long j) {
        this.f40269RSAaYb.mo27354EcrQTnpuWeUzy(i, j);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m36584zyhKqkFVOX(zzbdu zzbduVar, zzfyw zzfywVar) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f40267jtfZsNJMlC) {
            try {
                zzbeb zzbebVarM36585YbLdHgwGPDjtfZsN = m36585YbLdHgwGPDjtfZsN(1);
                String strM30893SAaYbLdH = zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH();
                if (zzbebVarM36585YbLdHgwGPDjtfZsN != null && zzbebVarM36585YbLdHgwGPDjtfZsN.m30893SAaYbLdH().equals(strM30893SAaYbLdH)) {
                    m36582lCixm(4014, jCurrentTimeMillis);
                    return false;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File fileM36588oBRSAaY = m36588oBRSAaY(strM30893SAaYbLdH);
                if (fileM36588oBRSAaY.exists()) {
                    String str = true != fileM36588oBRSAaY.isDirectory() ? "0" : "1";
                    String str2 = true != fileM36588oBRSAaY.isFile() ? "0" : "1";
                    z = false;
                    StringBuilder sb = new StringBuilder(7);
                    sb.append("d:");
                    sb.append(str);
                    sb.append(",f:");
                    sb.append(str2);
                    m36581fZsNJMl(4023, jCurrentTimeMillis2, sb.toString());
                    m36582lCixm(4015, jCurrentTimeMillis2);
                } else {
                    z = false;
                    if (!fileM36588oBRSAaY.mkdirs()) {
                        m36581fZsNJMl(4024, jCurrentTimeMillis2, "cw:".concat(true != fileM36588oBRSAaY.canWrite() ? "0" : "1"));
                        m36582lCixm(4015, jCurrentTimeMillis2);
                        return false;
                    }
                }
                File fileM36588oBRSAaY2 = m36588oBRSAaY(strM30893SAaYbLdH);
                File file = new File(fileM36588oBRSAaY2, "pcam.jar");
                File file2 = new File(fileM36588oBRSAaY2, "pcbc");
                if (!zzfyr.m36573EcrQTnpuWeUzy(file, zzbduVar.m30862zyhK().m39353ixm())) {
                    m36582lCixm(4016, jCurrentTimeMillis);
                    return z;
                }
                if (!zzfyr.m36573EcrQTnpuWeUzy(file2, zzbduVar.m30860Cixm().m39353ixm())) {
                    m36582lCixm(4017, jCurrentTimeMillis);
                    return z;
                }
                if (zzfywVar != null && !zzfywVar.mo30652zyhKqkFVOX(file)) {
                    m36582lCixm(4018, jCurrentTimeMillis);
                    zzfyr.m36577oBRSAaY(fileM36588oBRSAaY2);
                    return z;
                }
                String strM36578puWeUzyhK = m36578puWeUzyhK(zzbduVar);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                SharedPreferences sharedPreferences = this.f40268EcrQTnpuWeUzy;
                String string = sharedPreferences.getString(m36587qkFVOXoBRSAaY(), null);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(m36587qkFVOXoBRSAaY(), strM36578puWeUzyhK);
                if (string != null) {
                    editorEdit.putString(m36586jtfZsNJMlC(), string);
                }
                if (!editorEdit.commit()) {
                    m36582lCixm(4019, jCurrentTimeMillis3);
                    return z;
                }
                HashSet hashSet = new HashSet();
                zzbeb zzbebVarM36585YbLdHgwGPDjtfZsN2 = m36585YbLdHgwGPDjtfZsN(1);
                if (zzbebVarM36585YbLdHgwGPDjtfZsN2 != null) {
                    hashSet.add(zzbebVarM36585YbLdHgwGPDjtfZsN2.m30893SAaYbLdH());
                }
                zzbeb zzbebVarM36585YbLdHgwGPDjtfZsN3 = m36585YbLdHgwGPDjtfZsN(2);
                if (zzbebVarM36585YbLdHgwGPDjtfZsN3 != null) {
                    hashSet.add(zzbebVarM36585YbLdHgwGPDjtfZsN3.m30893SAaYbLdH());
                }
                boolean z2 = z;
                File[] fileArrListFiles = new File(this.f40271zyhKqkFVOX.getDir("pccache", z2 ? 1 : 0), this.f40270ixm).listFiles();
                int length = fileArrListFiles.length;
                for (int i = z2 ? 1 : 0; i < length; i++) {
                    File file3 = fileArrListFiles[i];
                    if (!hashSet.contains(file3.getName())) {
                        zzfyr.m36577oBRSAaY(file3);
                    }
                }
                m36582lCixm(5014, jCurrentTimeMillis);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzbeb m36585YbLdHgwGPDjtfZsN(int i) {
        String string = i == 1 ? this.f40268EcrQTnpuWeUzy.getString(m36587qkFVOXoBRSAaY(), null) : this.f40268EcrQTnpuWeUzy.getString(m36586jtfZsNJMlC(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrM28759ixm = Hex.m28759ixm(string);
            zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
            return zzbeb.m30885EcrQTnpuW(zzida.m39347LdHgwGPDjtfZsNJM(bArrM28759ixm, 0, bArrM28759ixm.length), this.f40272oBRSAaY ? zzido.m39543zyhKqkFVOX() : zzido.m39542EcrQTnpuWeUzy());
        } catch (zziet unused) {
            return null;
        } catch (NullPointerException unused2) {
            m36582lCixm(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            m36582lCixm(2032, jCurrentTimeMillis);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m36586jtfZsNJMlC() {
        return "FBAMTD".concat(String.valueOf(this.f40270ixm));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m36587qkFVOXoBRSAaY() {
        return "LATMTD".concat(String.valueOf(this.f40270ixm));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final File m36588oBRSAaY(String str) {
        return new File(new File(this.f40271zyhKqkFVOX.getDir("pccache", 0), this.f40270ixm), str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfyp m36583ixm(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f40267jtfZsNJMlC) {
            try {
                zzbeb zzbebVarM36585YbLdHgwGPDjtfZsN = m36585YbLdHgwGPDjtfZsN(1);
                if (zzbebVarM36585YbLdHgwGPDjtfZsN == null) {
                    m36582lCixm(4022, jCurrentTimeMillis);
                    return null;
                }
                File fileM36588oBRSAaY = m36588oBRSAaY(zzbebVarM36585YbLdHgwGPDjtfZsN.m30893SAaYbLdH());
                File file = new File(fileM36588oBRSAaY, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileM36588oBRSAaY, "pcam");
                }
                File file2 = new File(fileM36588oBRSAaY, "pcbc");
                File file3 = new File(fileM36588oBRSAaY, JmghxPSwNM.mRIKeoFAzjAb);
                m36582lCixm(5016, jCurrentTimeMillis);
                return new zzfyp(zzbebVarM36585YbLdHgwGPDjtfZsN, file, file2, file3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
