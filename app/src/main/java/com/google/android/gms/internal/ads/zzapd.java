package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapd implements zzanl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27854zyhKqkFVOX = new zzet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzaou f27853EcrQTnpuWeUzy = new zzaou();

    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzet zzetVar = this.f27854zyhKqkFVOX;
        zzetVar.m35149VOXoBRSAa(bArr, i2 + i);
        zzetVar.m35156ZsNJMlCixm(i);
        ArrayList arrayList = new ArrayList();
        try {
            int iM35140lCixm = zzetVar.m35140lCixm();
            Charset charset = StandardCharsets.UTF_8;
            String strM35175zyhKq = zzetVar.m35175zyhKq(charset);
            if (strM35175zyhKq == null || !strM35175zyhKq.startsWith("WEBVTT")) {
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                throw zzat.m30124EcrQTnpuWeUzy("Expected WEBVTT. Got ".concat(String.valueOf(zzetVar.m35175zyhKq(charset))), null);
            }
            while (!TextUtils.isEmpty(zzetVar.m35175zyhKq(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                byte b = -1;
                int iM35140lCixm2 = 0;
                while (b == -1) {
                    iM35140lCixm2 = zzetVar.m35140lCixm();
                    String strM35175zyhKq2 = zzetVar.m35175zyhKq(StandardCharsets.UTF_8);
                    if (strM35175zyhKq2 == null) {
                        b = 0;
                    } else if ("STYLE".equals(strM35175zyhKq2)) {
                        b = 2;
                    } else {
                        b = strM35175zyhKq2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm2);
                if (b == 0) {
                    zzanf.m29767zyhKqkFVOX(new zzapg(arrayList2), zzankVar, zzdtVar);
                    return;
                }
                if (b == 1) {
                    while (!TextUtils.isEmpty(zzetVar.m35175zyhKq(StandardCharsets.UTF_8))) {
                    }
                } else if (b != 2) {
                    zzaow zzaowVarM29926zyhKqkFVOX = zzapc.m29926zyhKqkFVOX(zzetVar, arrayList);
                    if (zzaowVarM29926zyhKqkFVOX != null) {
                        arrayList2.add(zzaowVarM29926zyhKqkFVOX);
                    }
                } else {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    zzetVar.m35175zyhKq(StandardCharsets.UTF_8);
                    arrayList.addAll(this.f27853EcrQTnpuWeUzy.m29879zyhKqkFVOX(zzetVar));
                }
            }
        } catch (zzat e) {
            throw new IllegalArgumentException(e);
        }
    }
}
