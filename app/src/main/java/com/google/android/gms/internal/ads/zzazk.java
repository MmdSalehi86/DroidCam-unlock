package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import com.dev47apps.obsdroidcam.AbstractC0436bF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazk implements PackageManager$OnChecksumsReadyListener {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcp f28679zyhKqkFVOX = zzhcp.m37831LdHgwGPDjtfZsNJM();

    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.f28679zyhKqkFVOX.mo36787fZsNJMl("");
            return;
        }
        try {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ApkChecksum apkChecksumM19700zyhKqkFVOX = AbstractC0436bF.m19700zyhKqkFVOX(list.get(i));
                if (apkChecksumM19700zyhKqkFVOX.getType() == 8) {
                    zzhcp zzhcpVar = this.f28679zyhKqkFVOX;
                    zzgzh zzgzhVarMo37663qkFVOXoBRSAaY = zzgzh.m37665DjtfZs().mo37663qkFVOXoBRSAaY();
                    byte[] value = apkChecksumM19700zyhKqkFVOX.getValue();
                    zzhcpVar.mo36787fZsNJMl(zzgzhVarMo37663qkFVOXoBRSAaY.m37669puWeUzyhK(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.f28679zyhKqkFVOX.mo36787fZsNJMl("");
    }
}
