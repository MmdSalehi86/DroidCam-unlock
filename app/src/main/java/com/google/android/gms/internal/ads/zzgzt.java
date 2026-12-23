package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.Segment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgzt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m37678EcrQTnpuWeUzy(File file) throws IOException {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException("Unable to create parent directories of ".concat(file.toString()));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m37679ixm(File file, File file2) throws Throwable {
        file.getClass();
        file2.getClass();
        zzgtj.m37386puWeUzyhK(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        if (file.renameTo(file2)) {
            return;
        }
        zzgtj.m37386puWeUzyhK(!file.equals(file2), "Source %s and destination %s must be different", file, file2);
        zzgzs zzgzsVar = new zzgzs(file, null);
        zzgzi zzgziVar = new zzgzi();
        zzgww zzgwwVarM37597AaYbLdHgwGPDjtfZ = zzgww.m37597AaYbLdHgwGPDjtfZ(new zzgzq[0]);
        zzgzp zzgzpVarM37674zyhKqkFVOX = zzgzp.m37674zyhKqkFVOX();
        try {
            InputStream inputStreamMo37670zyhKqkFVOX = zzgzsVar.mo37670zyhKqkFVOX();
            zzgzpVarM37674zyhKqkFVOX.m37676ixm(inputStreamMo37670zyhKqkFVOX);
            FileOutputStream fileOutputStreamM37677zyhKqkFVOX = zzgzr.m37677zyhKqkFVOX(file2, zzgwwVarM37597AaYbLdHgwGPDjtfZ, zzgziVar);
            zzgzpVarM37674zyhKqkFVOX.m37676ixm(fileOutputStreamM37677zyhKqkFVOX);
            int i = zzgzm.f41974zyhKqkFVOX;
            byte[] bArr = new byte[Segment.SIZE];
            while (true) {
                int i2 = inputStreamMo37670zyhKqkFVOX.read(bArr);
                if (i2 == -1) {
                    break;
                } else {
                    fileOutputStreamM37677zyhKqkFVOX.write(bArr, 0, i2);
                }
            }
            zzgzpVarM37674zyhKqkFVOX.close();
            if (file.delete()) {
                return;
            }
            if (!file2.delete()) {
                throw new IOException("Unable to delete ".concat(file2.toString()));
            }
            throw new IOException("Unable to delete ".concat(file.toString()));
        } catch (Throwable th) {
            try {
                throw zzgzpVarM37674zyhKqkFVOX.m37675RSAaYb(th);
            } catch (Throwable th2) {
                zzgzpVarM37674zyhKqkFVOX.close();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m37680zyhKqkFVOX(byte[] bArr, File file) throws IOException {
        zzgzi zzgziVar = new zzgzi();
        file.getClass();
        FileOutputStream fileOutputStreamM37677zyhKqkFVOX = zzgzr.m37677zyhKqkFVOX(file, zzgww.m37597AaYbLdHgwGPDjtfZ(new zzgzq[0]), zzgziVar);
        try {
            fileOutputStreamM37677zyhKqkFVOX.write(bArr);
            fileOutputStreamM37677zyhKqkFVOX.close();
        } catch (Throwable th) {
            try {
                fileOutputStreamM37677zyhKqkFVOX.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
