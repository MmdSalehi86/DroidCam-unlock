package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyd {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzbds m36546EcrQTnpuWeUzy(Context context, zzfxg zzfxgVar) {
        zzbds zzbdsVar;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new zzgzu(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (zzfxgVar != null) {
                    zzfxgVar.mo36493oBRSAaY(5017, "No .so");
                } else {
                    zzfxgVar = null;
                }
                zzbdsVar = zzbds.UNKNOWN;
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                m36548ixm(bArr, null, context, zzfxgVar);
                                zzbdsVar = zzbds.f29140EcrQTnpuWeUz;
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s = ByteBuffer.wrap(bArr2).getShort();
                                if (s == 3) {
                                    zzbdsVar = zzbds.X86;
                                } else if (s == 40) {
                                    zzbdsVar = zzbds.ARM7;
                                } else if (s == 62) {
                                    zzbdsVar = zzbds.X86_64;
                                } else if (s == 183) {
                                    zzbdsVar = zzbds.ARM64;
                                } else if (s != 243) {
                                    m36548ixm(bArr, null, context, zzfxgVar);
                                    zzbdsVar = zzbds.f29140EcrQTnpuWeUz;
                                } else {
                                    zzbdsVar = zzbds.RISCV64;
                                }
                            }
                            fileInputStream.close();
                        } else {
                            fileInputStream.close();
                            zzbdsVar = zzbds.f29140EcrQTnpuWeUz;
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    m36548ixm(null, e.toString(), context, zzfxgVar);
                }
            }
        } else {
            if (zzfxgVar != null) {
                zzfxgVar.mo36493oBRSAaY(5017, "No lib/");
            } else {
                zzfxgVar = null;
            }
            zzbdsVar = zzbds.UNKNOWN;
        }
        if (zzbdsVar == zzbds.UNKNOWN) {
            String strM36547RSAaYb = m36547RSAaYb(context, zzfxgVar);
            if (TextUtils.isEmpty(strM36547RSAaYb)) {
                m36548ixm(null, "Empty dev arch", context, zzfxgVar);
                zzbdsVar = zzbds.f29140EcrQTnpuWeUz;
            } else if (strM36547RSAaYb.equalsIgnoreCase("i686") || strM36547RSAaYb.equalsIgnoreCase("x86")) {
                zzbdsVar = zzbds.X86;
            } else if (strM36547RSAaYb.equalsIgnoreCase("x86_64")) {
                zzbdsVar = zzbds.X86_64;
            } else if (strM36547RSAaYb.equalsIgnoreCase("arm64-v8a")) {
                zzbdsVar = zzbds.ARM64;
            } else if (strM36547RSAaYb.equalsIgnoreCase("armeabi-v7a") || strM36547RSAaYb.equalsIgnoreCase("armv71")) {
                zzbdsVar = zzbds.ARM7;
            } else if (strM36547RSAaYb.equalsIgnoreCase("riscv64")) {
                zzbdsVar = zzbds.RISCV64;
            } else {
                m36548ixm(null, strM36547RSAaYb, context, zzfxgVar);
                zzbdsVar = zzbds.f29140EcrQTnpuWeUz;
            }
        }
        if (zzfxgVar != null) {
            zzfxgVar.mo36493oBRSAaY(5018, zzbdsVar.name());
        }
        return zzbdsVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String m36547RSAaYb(Context context, zzfxg zzfxgVar) {
        HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
        String strM37405RSAaYb = zzgtz.OS_ARCH.m37405RSAaYb();
        if (!TextUtils.isEmpty(strM37405RSAaYb) && hashSet.contains(strM37405RSAaYb)) {
            return strM37405RSAaYb;
        }
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null && strArr.length > 0) {
                return strArr[0];
            }
        } catch (IllegalAccessException e) {
            if (zzfxgVar != null) {
                zzfxgVar.mo36490ixm(2024, 0L, e);
            }
        } catch (NoSuchFieldException e2) {
            if (zzfxgVar != null) {
                zzfxgVar.mo36490ixm(2024, 0L, e2);
            }
        }
        String str = Build.CPU_ABI;
        return str != null ? str : Build.CPU_ABI2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m36548ixm(byte[] bArr, String str, Context context, zzfxg zzfxgVar) {
        if (zzfxgVar == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("os.arch:");
        sb.append(zzgtz.OS_ARCH.m37405RSAaYb());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        zzfxgVar.mo36493oBRSAaY(4007, sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m36549zyhKqkFVOX(zzbds zzbdsVar) {
        int iOrdinal = zzbdsVar.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5;
    }
}
