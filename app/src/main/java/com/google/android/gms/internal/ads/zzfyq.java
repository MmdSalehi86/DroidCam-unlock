package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final File f40255EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbds f40256RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SharedPreferences f40257ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File f40258zyhKqkFVOX;

    public zzfyq(Context context, zzbds zzbdsVar) {
        this.f40257ixm = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzfyr.m36574RSAaYb(dir, false);
        this.f40258zyhKqkFVOX = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzfyr.m36574RSAaYb(dir2, true);
        this.f40255EcrQTnpuWeUzy = dir2;
        this.f40256RSAaYb = zzbdsVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfyp m36567EcrQTnpuWeUzy(int i) {
        zzbeb zzbebVarM36569ixm = m36569ixm(1);
        if (zzbebVarM36569ixm == null) {
            return null;
        }
        String strM30893SAaYbLdH = zzbebVarM36569ixm.m30893SAaYbLdH();
        File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", m36568RSAaYb());
        if (!fileM36576zyhKqkFVOX.exists()) {
            fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam", m36568RSAaYb());
        }
        return new zzfyp(zzbebVarM36569ixm, fileM36576zyhKqkFVOX, zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", m36568RSAaYb()), zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcopt", m36568RSAaYb()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final File m36568RSAaYb() {
        File file = new File(this.f40258zyhKqkFVOX, Integer.toString(this.f40256RSAaYb.mo30856zyhKqkFVOX()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbeb m36569ixm(int i) {
        String string = i == 1 ? this.f40257ixm.getString(m36571jtfZsNJMlC(), null) : this.f40257ixm.getString(m36572oBRSAaY(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrM28759ixm = Hex.m28759ixm(string);
            zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
            zzbeb zzbebVarM30886JMlC = zzbeb.m30886JMlC(zzida.m39347LdHgwGPDjtfZsNJM(bArrM28759ixm, 0, bArrM28759ixm.length));
            String strM30893SAaYbLdH = zzbebVarM30886JMlC.m30893SAaYbLdH();
            File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", m36568RSAaYb());
            if (!fileM36576zyhKqkFVOX.exists()) {
                fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam", m36568RSAaYb());
            }
            File fileM36576zyhKqkFVOX2 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", m36568RSAaYb());
            if (fileM36576zyhKqkFVOX.exists() && fileM36576zyhKqkFVOX2.exists()) {
                return zzbebVarM30886JMlC;
            }
            return null;
        } catch (zziet unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m36570zyhKqkFVOX(zzbdu zzbduVar, zzfyw zzfywVar) {
        boolean z;
        String strM30893SAaYbLdH = zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH();
        byte[] bArrM39353ixm = zzbduVar.m30862zyhK().m39353ixm();
        byte[] bArrM39353ixm2 = zzbduVar.m30860Cixm().m39353ixm();
        if (!TextUtils.isEmpty(strM30893SAaYbLdH) && bArrM39353ixm2.length != 0) {
            File file = this.f40255EcrQTnpuWeUzy;
            zzfyr.m36577oBRSAaY(file);
            file.mkdirs();
            zzfyr.m36575ixm(strM30893SAaYbLdH, file).mkdirs();
            File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", file);
            if ((bArrM39353ixm.length <= 0 || zzfyr.m36573EcrQTnpuWeUzy(fileM36576zyhKqkFVOX, bArrM39353ixm)) && zzfyr.m36573EcrQTnpuWeUzy(zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", file), bArrM39353ixm2)) {
                File fileM36576zyhKqkFVOX2 = zzfyr.m36576zyhKqkFVOX(zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH(), "pcam.jar", file);
                if (fileM36576zyhKqkFVOX2.exists() && zzfywVar != null && !zzfywVar.mo30652zyhKqkFVOX(fileM36576zyhKqkFVOX2)) {
                    return false;
                }
                String strM30893SAaYbLdH2 = zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH();
                if (TextUtils.isEmpty(strM30893SAaYbLdH2)) {
                    z = false;
                } else {
                    File fileM36576zyhKqkFVOX3 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcam.jar", file);
                    File fileM36576zyhKqkFVOX4 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcbc", file);
                    File fileM36576zyhKqkFVOX5 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcam.jar", m36568RSAaYb());
                    File fileM36576zyhKqkFVOX6 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcbc", m36568RSAaYb());
                    if ((!fileM36576zyhKqkFVOX3.exists() || fileM36576zyhKqkFVOX3.renameTo(fileM36576zyhKqkFVOX5)) && fileM36576zyhKqkFVOX4.exists() && fileM36576zyhKqkFVOX4.renameTo(fileM36576zyhKqkFVOX6)) {
                        zzbea zzbeaVarM30883hKqkFVOXoB = zzbeb.m30883hKqkFVOXoB();
                        zzbeaVarM30883hKqkFVOXoB.m30881Cixm(zzbduVar.m30861SAaYbLdH().m30893SAaYbLdH());
                        zzbeaVarM30883hKqkFVOXoB.m30879XoBRSAaYbLdHgw(zzbduVar.m30861SAaYbLdH().m30896zyhK());
                        zzbeaVarM30883hKqkFVOXoB.m30882YbLdHgw(zzbduVar.m30861SAaYbLdH().m30888RSAaYbLdHg());
                        zzbeaVarM30883hKqkFVOXoB.m30878OXoBRS(zzbduVar.m30861SAaYbLdH().m30892kFVOXoBRSAaY());
                        zzbeaVarM30883hKqkFVOXoB.m30880eUzyhK(zzbduVar.m30861SAaYbLdH().m30890Cixm());
                        zzbeb zzbebVar = (zzbeb) zzbeaVarM30883hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM();
                        zzbeb zzbebVarM36569ixm = m36569ixm(1);
                        SharedPreferences.Editor editorEdit = this.f40257ixm.edit();
                        if (zzbebVarM36569ixm != null && !zzbebVar.m30893SAaYbLdH().equals(zzbebVarM36569ixm.m30893SAaYbLdH())) {
                            editorEdit.putString(m36572oBRSAaY(), Hex.m28760zyhKqkFVOX(zzbebVarM36569ixm.m39282fZsNJMl()));
                        }
                        editorEdit.putString(m36571jtfZsNJMlC(), Hex.m28760zyhKqkFVOX(zzbebVar.m39282fZsNJMl()));
                        if (editorEdit.commit()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                HashSet hashSet = new HashSet();
                zzbeb zzbebVarM36569ixm2 = m36569ixm(1);
                if (zzbebVarM36569ixm2 != null) {
                    hashSet.add(zzbebVarM36569ixm2.m30893SAaYbLdH());
                }
                zzbeb zzbebVarM36569ixm3 = m36569ixm(2);
                if (zzbebVarM36569ixm3 != null) {
                    hashSet.add(zzbebVarM36569ixm3.m30893SAaYbLdH());
                }
                for (File file2 : m36568RSAaYb().listFiles()) {
                    String name = file2.getName();
                    if (!hashSet.contains(name)) {
                        zzfyr.m36577oBRSAaY(zzfyr.m36575ixm(name, m36568RSAaYb()));
                    }
                }
                return z;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m36571jtfZsNJMlC() {
        int iMo30856zyhKqkFVOX = this.f40256RSAaYb.mo30856zyhKqkFVOX();
        StringBuilder sb = new StringBuilder(String.valueOf(iMo30856zyhKqkFVOX).length() + 6);
        sb.append("LATMTD");
        sb.append(iMo30856zyhKqkFVOX);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m36572oBRSAaY() {
        int iMo30856zyhKqkFVOX = this.f40256RSAaYb.mo30856zyhKqkFVOX();
        StringBuilder sb = new StringBuilder(String.valueOf(iMo30856zyhKqkFVOX).length() + 6);
        sb.append("FBAMTD");
        sb.append(iMo30856zyhKqkFVOX);
        return sb.toString();
    }
}
