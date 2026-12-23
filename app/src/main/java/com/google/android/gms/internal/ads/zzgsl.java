package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC0610fB;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgsl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzgsj f41689zyhKqkFVOX = new zzgsj("PhoneskyVerificationUtils");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m37346zyhKqkFVOX(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                    if (signatureArr == null || (signatureArr.length) == 0) {
                        f41689zyhKqkFVOX.m37341EcrQTnpuWeUzy("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            String strM37345zyhKqkFVOX = zzgsk.m37345zyhKqkFVOX(signature.toByteArray());
                            arrayList.add(strM37345zyhKqkFVOX);
                            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strM37345zyhKqkFVOX)) {
                                String str = Build.TAGS;
                                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strM37345zyhKqkFVOX)) {
                                }
                            }
                            return true;
                        }
                        f41689zyhKqkFVOX.m37341EcrQTnpuWeUzy(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", AbstractC0610fB.m20293zyhKqkFVOX(", ", arrayList)), new Object[0]);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    f41689zyhKqkFVOX.m37341EcrQTnpuWeUzy("Play Store package is not found.", new Object[0]);
                }
            } else {
                f41689zyhKqkFVOX.m37341EcrQTnpuWeUzy("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            f41689zyhKqkFVOX.m37341EcrQTnpuWeUzy("Play Store package is not found.", new Object[0]);
        }
        return false;
    }
}
