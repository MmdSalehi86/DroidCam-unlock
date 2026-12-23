package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC0436bF;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdi {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m30821zyhKqkFVOX(Context context, String str, List list, Executor executor) throws PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final zzhcp zzhcpVarM37831LdHgwGPDjtfZsNJM = zzhcp.m37831LdHgwGPDjtfZsNJM();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzbdh
            public final /* synthetic */ void onChecksumsReady(List list2) {
                zzhcp zzhcpVar = zzhcpVarM37831LdHgwGPDjtfZsNJM;
                if (list2 == null) {
                    zzhcpVar.mo36787fZsNJMl(null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ApkChecksum apkChecksumM19700zyhKqkFVOX = AbstractC0436bF.m19700zyhKqkFVOX(list2.get(i));
                        if (apkChecksumM19700zyhKqkFVOX.getType() == 8) {
                            zzhcpVar.mo36787fZsNJMl(zzbbv.m30775zyhKqkFVOX(apkChecksumM19700zyhKqkFVOX.getValue()));
                            return;
                        }
                    }
                    zzhcpVar.mo36787fZsNJMl(null);
                } catch (Throwable unused) {
                    zzhcpVar.mo36787fZsNJMl(null);
                }
            }
        });
        return (String) zzhcpVarM37831LdHgwGPDjtfZsNJM.get();
    }
}
