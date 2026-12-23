package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.common.zzah;
import com.google.android.gms.internal.common.zzal;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class GoogleSignatureVerifier {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static GoogleSignatureVerifier f25154ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile String f25155EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f25156zyhKqkFVOX;

    public GoogleSignatureVerifier(Context context) {
        this.f25156zyhKqkFVOX = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean m27872RSAaYb(PackageInfo packageInfo, boolean z) {
        zzah zzahVarM41458zyhKqkFVOX;
        if (packageInfo == null) {
            return false;
        }
        if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE) == 0) ? false : true;
        }
        try {
            zzah zzahVar = z ? zzn.f26089ixm : zzn.f26088EcrQTnpuWeUzy;
            Object obj = AndroidUtilsLight.f26022zyhKqkFVOX;
            int i = Build.VERSION.SDK_INT;
            if (i < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                zzahVarM41458zyhKqkFVOX = byteArray != null ? zzah.m41457OXoBRSAaYbL(byteArray) : zzah.m41458zyhKqkFVOX();
            } else {
                com.google.android.gms.internal.common.zzr.m41482zyhKqkFVOX(i >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    zzahVarM41458zyhKqkFVOX = zzah.m41458zyhKqkFVOX();
                } else {
                    zzal zzalVar = zzah.f45390EcrQTnpuWeUz;
                    com.google.android.gms.internal.common.zzad zzadVar = new com.google.android.gms.internal.common.zzad();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        zzadVar.m41446EcrQTnpuWeUzy(signature.toByteArray());
                    }
                    zzahVarM41458zyhKqkFVOX = zzadVar.m41447ixm();
                }
            }
            if (zzahVarM41458zyhKqkFVOX.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            zzah zzahVarMo41450RSAaYbLdHgwGP = zzahVarM41458zyhKqkFVOX.mo41450RSAaYbLdHgwGP();
            int size = zzahVarMo41450RSAaYbLdHgwGP.size();
            int i2 = 0;
            while (i2 < size) {
                byte[] bArr = (byte[]) zzahVarMo41450RSAaYbLdHgwGP.get(i2);
                zzal zzalVarListIterator = zzahVar.listIterator(0);
                do {
                    int i3 = i2 + 1;
                    if (!zzalVarListIterator.hasNext()) {
                        i2 = i3;
                    }
                } while (!Arrays.equals(bArr, (byte[]) zzalVarListIterator.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            Log.i("GoogleSignatureVerifier", "package info is not set correctly");
            return (z ? m27874jtfZsNJMlC(packageInfo, zzn.f26090zyhKqkFVOX) : m27874jtfZsNJMlC(packageInfo, zzn.f26090zyhKqkFVOX[0])) != null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static GoogleSignatureVerifier m27873zyhKqkFVOX(Context context) {
        Preconditions.m28484qkFVOXoB(context);
        synchronized (GoogleSignatureVerifier.class) {
            try {
                if (f25154ixm == null) {
                    zzo.m28811zyhKqkFVOX(context);
                    f25154ixm = new GoogleSignatureVerifier(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f25154ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzj m27874jtfZsNJMlC(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < zzjVarArr.length; i++) {
                if (zzjVarArr[i].equals(zzkVar)) {
                    return zzjVarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m27875EcrQTnpuWeUzy(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m27872RSAaYb(packageInfo, false)) {
            return true;
        }
        if (m27872RSAaYb(packageInfo, true)) {
            if (GooglePlayServicesUtilLight.m27870qkFVOXoBRSAaY(this.f25156zyhKqkFVOX)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m27876ixm(int i) {
        zzy zzyVarM28826ixm;
        String[] packagesForUid = this.f25156zyhKqkFVOX.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            zzyVarM28826ixm = zzy.m28826ixm("no pkgs");
        } else {
            zzyVarM28826ixm = null;
            for (String str : packagesForUid) {
                zzyVarM28826ixm = m27877oBRSAaY(str, false, false);
                if (!zzyVarM28826ixm.f26127zyhKqkFVOX) {
                }
            }
            Preconditions.m28484qkFVOXoB(zzyVarM28826ixm);
        }
        zzyVarM28826ixm.m28829oBRSAaY();
        return zzyVarM28826ixm.f26127zyhKqkFVOX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzy m27877oBRSAaY(String str, boolean z, boolean z2) {
        zzy zzyVarM28826ixm;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return zzy.m28826ixm("null pkg");
        }
        if (str.equals(this.f25155EcrQTnpuWeUzy)) {
            return zzy.m28824EcrQTnpuWeUzy();
        }
        zzm zzmVar = zzo.f26096zyhKqkFVOX;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                zzo.m28808EcrQTnpuWeUzy();
                boolean zMo28622oBRSAaY = zzo.f26098qkFVOXoBRSAaY.mo28622oBRSAaY();
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                if (zMo28622oBRSAaY) {
                    zzv zzvVar = new zzv(null);
                    zzvVar.m28820zyhKqkFVOX(str);
                    zzvVar.m28817EcrQTnpuWeUzy(GooglePlayServicesUtilLight.m27870qkFVOXoBRSAaY(this.f25156zyhKqkFVOX));
                    zzvVar.m28819ixm(true);
                    zzyVarM28826ixm = zzo.m28810ixm(zzvVar.m28818RSAaYb());
                } else {
                    threadPolicyAllowThreadDiskReads = Build.VERSION.SDK_INT;
                    try {
                        PackageInfo packageInfo = this.f25156zyhKqkFVOX.getPackageManager().getPackageInfo(str, threadPolicyAllowThreadDiskReads >= 28 ? 134217792 : 64);
                        boolean zM27870qkFVOXoBRSAaY = GooglePlayServicesUtilLight.m27870qkFVOXoBRSAaY(this.f25156zyhKqkFVOX);
                        if (packageInfo == null) {
                            zzyVarM28826ixm = zzy.m28826ixm("null pkg");
                        } else {
                            Signature[] signatureArr = packageInfo.signatures;
                            if (signatureArr == null || signatureArr.length != 1) {
                                zzyVarM28826ixm = zzy.m28826ixm("single cert required");
                            } else {
                                zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
                                String str2 = packageInfo.packageName;
                                zzy zzyVarM28809RSAaYb = zzo.m28809RSAaYb(str2, zzkVar, zM27870qkFVOXoBRSAaY, false);
                                zzyVarM28826ixm = (!zzyVarM28809RSAaYb.f26127zyhKqkFVOX || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !zzo.m28809RSAaYb(str2, zzkVar, false, true).f26127zyhKqkFVOX) ? zzyVarM28809RSAaYb : zzy.m28826ixm("debuggable release cert app rejected");
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        return zzy.m28825RSAaYb("no pkg ".concat(str), e);
                    }
                }
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        } catch (RemoteException | DynamiteModule.LoadingException e2) {
            Log.e(KLiisXuGtUW.teYsiBGZDWBf, "Failed to get Google certificates from remote", e2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
        if (zzyVarM28826ixm.f26127zyhKqkFVOX) {
            this.f25155EcrQTnpuWeUzy = str;
        }
        return zzyVarM28826ixm;
    }
}
