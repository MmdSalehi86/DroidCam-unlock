package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC0751iH;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class zzqq {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgwm m40660zyhKqkFVOX(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new Function() { // from class: com.google.android.gms.internal.ads.zzqp
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
            }
        }).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorM20465zyhKqkFVOX = AbstractC0751iH.m20465zyhKqkFVOX(it.next());
            if (audioDescriptorM20465zyhKqkFVOX.getStandard() == 1) {
                byte[] descriptor = audioDescriptorM20465zyhKqkFVOX.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 20);
                    sb.append("Invalid SAD length: ");
                    sb.append(length);
                    zzeg.m34738ixm("AudioDescriptorUtil", sb.toString());
                } else {
                    byte b = descriptor[0];
                    int i = (b & 7) + 1;
                    if (((b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(zzfl.m35714oBRSAaY(i)));
                    }
                }
            }
        }
        return zzgwm.m37560AaYbLdHgwGPDjtfZ(treeSet);
    }
}
