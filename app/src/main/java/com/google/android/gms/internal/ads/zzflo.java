package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzflo {
    public zzflo() {
        try {
            zzhep.m37927zyhKqkFVOX();
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to Configure Aead. ".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CryptoUtils.registerAead");
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m35744EcrQTnpuWeUzy(byte[] bArr, byte[] bArr2, String str, zzdzg zzdzgVar) {
        zzheb zzhebVarM35745ixm;
        if (str != null && (zzhebVarM35745ixm = m35745ixm(str)) != null) {
            try {
                byte[] bArrMo37857zyhKqkFVOX = ((zzhdi) zzhebVarM35745ixm.m37912puWeUzyhK(zzhkt.m38159zyhKqkFVOX(), zzhdi.class)).mo37857zyhKqkFVOX(bArr, bArr2);
                zzdzgVar.m34419ixm().put("ds", "1");
                return new String(bArrMo37857zyhKqkFVOX, StandardCharsets.UTF_8);
            } catch (UnsupportedOperationException | GeneralSecurityException e) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to decrypt ".concat(e.toString()));
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CryptoUtils.decrypt");
                zzdzgVar.m34419ixm().put("dsf", e.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzheb m35745ixm(String str) {
        try {
            try {
                return zzhdm.m37863zyhKqkFVOX(zzhdk.m37858zyhKqkFVOX(Base64.decode(str, 11)));
            } catch (IOException unused) {
                throw new GeneralSecurityException("Parse keyset failed");
            }
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to get keysethandle".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CryptoUtils.getHandle");
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String m35746zyhKqkFVOX() {
        byte[] byteArray;
        try {
            zzheb zzhebVarM37909jtfZsNJMlC = zzheb.m37909jtfZsNJMlC(zzhdt.m37873EcrQTnpuWeUzy(zzhmn.m38254zyhKqkFVOX().m38257ixm("AES128_GCM")));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                zzhdm.m37862EcrQTnpuWeUzy(zzhebVarM37909jtfZsNJMlC, zzhdl.m37860EcrQTnpuWeUzy(byteArrayOutputStream));
                byteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new GeneralSecurityException("Serialize keyset failed");
            }
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Failed to generate key".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CryptoUtils.generateKey");
            byteArray = new byte[0];
        }
        return Base64.encodeToString(byteArray, 11);
    }
}
