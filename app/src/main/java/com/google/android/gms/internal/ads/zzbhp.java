package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbhv.zzt.zza f29362EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f29363ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbhu f29364zyhKqkFVOX;

    private zzbhp() {
        this.f29362EcrQTnpuWeUzy = zzbhv.zzt.m31299bLdHgwGPDjtfZs();
        this.f29363ixm = false;
        this.f29364zyhKqkFVOX = new zzbhu();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzbhp m31075zyhKqkFVOX() {
        return new zzbhp();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m31076EcrQTnpuWeUzy(zzbho zzbhoVar) {
        if (this.f29363ixm) {
            try {
                zzbhoVar.mo31074zyhKqkFVOX(this.f29362EcrQTnpuWeUzy);
            } catch (NullPointerException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdMobClearcutLogger.modify");
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m31077RSAaYb(int i) {
        zzbhv.zzt.zza zzaVar = this.f29362EcrQTnpuWeUzy;
        zzaVar.m31323XoBRSAaYbLdHgw();
        zzaVar.m31327Cixm(com.google.android.gms.ads.internal.util.zzs.m27288x6428a58a());
        zzbht zzbhtVar = new zzbht(this.f29364zyhKqkFVOX, ((zzbhv.zzt) zzaVar.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), null);
        int i2 = i - 1;
        zzbhtVar.m31081EcrQTnpuWeUzy(i2);
        zzbhtVar.m31084zyhKqkFVOX();
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i2, 10))));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m31078ixm(int i) {
        if (this.f29363ixm) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30035vIEcrQT)).booleanValue()) {
                m31080oBRSAaY(i);
            } else {
                m31077RSAaYb(i);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized String m31079jtfZsNJMlC(int i) {
        zzbhv.zzt.zza zzaVar;
        zzaVar = this.f29362EcrQTnpuWeUzy;
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", zzaVar.m31325YbLdHgwGPDjtfZsN(), Long.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy()), Integer.valueOf(i - 1), Base64.encodeToString(((zzbhv.zzt) zzaVar.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 3));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m31080oBRSAaY(int i) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(externalStorageDirectory, "clearcut_events.txt")), true);
            try {
                fileOutputStream.write(m31079jtfZsNJMlC(i).getBytes());
            } catch (IOException unused) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Could not write Clearcut to file.");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused3) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Could not find file for Clearcut");
        }
    }

    public zzbhp(zzbhu zzbhuVar) {
        this.f29362EcrQTnpuWeUzy = zzbhv.zzt.m31299bLdHgwGPDjtfZs();
        this.f29364zyhKqkFVOX = zzbhuVar;
        this.f29363ixm = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29615yhK)).booleanValue();
    }
}
