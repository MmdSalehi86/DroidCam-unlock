package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final File f41257EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzimo f41258RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SharedPreferences f41259ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File f41260zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgqh f41261oBRSAaY;

    public zzgkz(Context context, SharedPreferences sharedPreferences, zzimo zzimoVar, zzgqh zzgqhVar) {
        this.f41259ixm = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        zzfyr.m36574RSAaYb(dir, false);
        this.f41260zyhKqkFVOX = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        zzfyr.m36574RSAaYb(dir2, true);
        this.f41257EcrQTnpuWeUzy = dir2;
        this.f41258RSAaYb = zzimoVar;
        this.f41261oBRSAaY = zzgqhVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfyp m37080EcrQTnpuWeUzy(int i) {
        zzgfq zzgfqVarM37082ixm = m37082ixm(1);
        if (zzgfqVarM37082ixm == null) {
            this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15315);
            return null;
        }
        String strM30893SAaYbLdH = zzgfqVarM37082ixm.m36970SAaYbLdH().m30893SAaYbLdH();
        File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", m37081RSAaYb());
        fileM36576zyhKqkFVOX.getClass();
        if (!fileM36576zyhKqkFVOX.exists()) {
            fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam", m37081RSAaYb());
            fileM36576zyhKqkFVOX.getClass();
        }
        File fileM36576zyhKqkFVOX2 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcopt", m37081RSAaYb());
        fileM36576zyhKqkFVOX2.getClass();
        File fileM36576zyhKqkFVOX3 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", m37081RSAaYb());
        fileM36576zyhKqkFVOX3.getClass();
        return new zzfyp(zzgfqVarM37082ixm.m36970SAaYbLdH(), fileM36576zyhKqkFVOX, fileM36576zyhKqkFVOX3, fileM36576zyhKqkFVOX2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final File m37081RSAaYb() {
        File file = new File(this.f41260zyhKqkFVOX, Integer.toString(((zzbds) this.f41258RSAaYb.m40042EcrQTnpuWeUzy()).mo30856zyhKqkFVOX()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgfq m37082ixm(int i) {
        String string = i == 1 ? this.f41259ixm.getString(m37084jtfZsNJMlC(), null) : this.f41259ixm.getString(m37085oBRSAaY(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrM28759ixm = Hex.m28759ixm(string);
            zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
            zzgfq zzgfqVarM36962kFVOXoBRSAaY = zzgfq.m36962kFVOXoBRSAaY(zzida.m39347LdHgwGPDjtfZsNJM(bArrM28759ixm, 0, bArrM28759ixm.length));
            String strM30893SAaYbLdH = zzgfqVarM36962kFVOXoBRSAaY.m36970SAaYbLdH().m30893SAaYbLdH();
            File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", m37081RSAaYb());
            if (fileM36576zyhKqkFVOX == null) {
                throw null;
            }
            if (!fileM36576zyhKqkFVOX.exists() && (fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, UnvuQm.KFegYJyTbUco, m37081RSAaYb())) == null) {
                throw null;
            }
            File fileM36576zyhKqkFVOX2 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", m37081RSAaYb());
            if (fileM36576zyhKqkFVOX2 == null) {
                throw null;
            }
            if (fileM36576zyhKqkFVOX.exists() && fileM36576zyhKqkFVOX2.exists()) {
                return zzgfqVarM36962kFVOXoBRSAaY;
            }
            return null;
        } catch (zziet unused) {
            this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15317);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m37083zyhKqkFVOX(zzgfq zzgfqVar, byte[] bArr, byte[] bArr2) {
        boolean z;
        String strM30893SAaYbLdH = zzgfqVar.m36970SAaYbLdH().m30893SAaYbLdH();
        if (!TextUtils.isEmpty(strM30893SAaYbLdH) && bArr2.length != 0) {
            File file = this.f41257EcrQTnpuWeUzy;
            zzfyr.m36577oBRSAaY(file);
            file.mkdirs();
            File fileM36575ixm = zzfyr.m36575ixm(strM30893SAaYbLdH, file);
            fileM36575ixm.getClass();
            fileM36575ixm.mkdirs();
            File fileM36576zyhKqkFVOX = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcam.jar", file);
            fileM36576zyhKqkFVOX.getClass();
            if (bArr == null || bArr.length <= 0 || zzfyr.m36573EcrQTnpuWeUzy(fileM36576zyhKqkFVOX, bArr)) {
                File fileM36576zyhKqkFVOX2 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH, "pcbc", file);
                fileM36576zyhKqkFVOX2.getClass();
                if (zzfyr.m36573EcrQTnpuWeUzy(fileM36576zyhKqkFVOX2, bArr2)) {
                    String strM30893SAaYbLdH2 = zzgfqVar.m36970SAaYbLdH().m30893SAaYbLdH();
                    if (TextUtils.isEmpty(strM30893SAaYbLdH2)) {
                        z = false;
                    } else {
                        File fileM36576zyhKqkFVOX3 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcam.jar", file);
                        fileM36576zyhKqkFVOX3.getClass();
                        File fileM36576zyhKqkFVOX4 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcbc", file);
                        fileM36576zyhKqkFVOX4.getClass();
                        File fileM36576zyhKqkFVOX5 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcam.jar", m37081RSAaYb());
                        fileM36576zyhKqkFVOX5.getClass();
                        File fileM36576zyhKqkFVOX6 = zzfyr.m36576zyhKqkFVOX(strM30893SAaYbLdH2, "pcbc", m37081RSAaYb());
                        fileM36576zyhKqkFVOX6.getClass();
                        if (fileM36576zyhKqkFVOX3.exists() && !fileM36576zyhKqkFVOX3.renameTo(fileM36576zyhKqkFVOX5)) {
                            this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15318);
                        } else if (fileM36576zyhKqkFVOX4.exists() && fileM36576zyhKqkFVOX4.renameTo(fileM36576zyhKqkFVOX6)) {
                            zzgfq zzgfqVarM37082ixm = m37082ixm(1);
                            SharedPreferences.Editor editorEdit = this.f41259ixm.edit();
                            if (zzgfqVarM37082ixm != null && !zzgfqVar.m36970SAaYbLdH().m30893SAaYbLdH().equals(zzgfqVarM37082ixm.m36970SAaYbLdH().m30893SAaYbLdH())) {
                                editorEdit.putString(m37085oBRSAaY(), Hex.m28760zyhKqkFVOX(zzgfqVarM37082ixm.m39282fZsNJMl()));
                            }
                            editorEdit.putString(m37084jtfZsNJMlC(), Hex.m28760zyhKqkFVOX(zzgfqVar.m39282fZsNJMl()));
                            if (editorEdit.commit()) {
                                z = true;
                            } else {
                                this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15320);
                            }
                        } else {
                            this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15319);
                        }
                        z = false;
                    }
                    HashSet hashSet = new HashSet();
                    zzgfq zzgfqVarM37082ixm2 = m37082ixm(1);
                    if (zzgfqVarM37082ixm2 != null) {
                        hashSet.add(zzgfqVarM37082ixm2.m36970SAaYbLdH().m30893SAaYbLdH());
                    }
                    zzgfq zzgfqVarM37082ixm3 = m37082ixm(2);
                    if (zzgfqVarM37082ixm3 != null) {
                        hashSet.add(zzgfqVarM37082ixm3.m36970SAaYbLdH().m30893SAaYbLdH());
                    }
                    File[] fileArrListFiles = m37081RSAaYb().listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            if (!hashSet.contains(name)) {
                                File fileM36575ixm2 = zzfyr.m36575ixm(name, m37081RSAaYb());
                                fileM36575ixm2.getClass();
                                zzfyr.m36577oBRSAaY(fileM36575ixm2);
                            }
                        }
                    }
                    return z;
                }
            }
        }
        this.f41261oBRSAaY.m37252EcrQTnpuWeUzy(15316);
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m37084jtfZsNJMlC() {
        int iMo30856zyhKqkFVOX = ((zzbds) this.f41258RSAaYb.m40042EcrQTnpuWeUzy()).mo30856zyhKqkFVOX();
        StringBuilder sb = new StringBuilder(String.valueOf(iMo30856zyhKqkFVOX).length() + 6);
        sb.append("LATMTD");
        sb.append(iMo30856zyhKqkFVOX);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m37085oBRSAaY() {
        int iMo30856zyhKqkFVOX = ((zzbds) this.f41258RSAaYb.m40042EcrQTnpuWeUzy()).mo30856zyhKqkFVOX();
        StringBuilder sb = new StringBuilder(String.valueOf(iMo30856zyhKqkFVOX).length() + 6);
        sb.append("FBAMTD");
        sb.append(iMo30856zyhKqkFVOX);
        return sb.toString();
    }
}
