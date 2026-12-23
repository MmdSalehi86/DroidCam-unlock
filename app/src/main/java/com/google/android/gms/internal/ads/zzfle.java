package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfle {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzfkg m35728EcrQTnpuWeUzy(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        return zzrVar.f24198ZsNJMlCixm ? new zzfkg(-3, 0, true) : new zzfkg(zzrVar.f24203LdHgwGPDjtfZsNJM, zzrVar.f24201EcrQTnpuWeUz, false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static com.google.android.gms.ads.internal.client.zzr m35729zyhKqkFVOX(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzfkg zzfkgVar = (zzfkg) it.next();
            if (zzfkgVar.f39372ixm) {
                arrayList.add(AdSize.f23871zyhKqkFVOX);
            } else {
                arrayList.add(new AdSize(zzfkgVar.f39373zyhKqkFVOX, zzfkgVar.f39371EcrQTnpuWeUzy));
            }
        }
        return new com.google.android.gms.ads.internal.client.zzr(context, (AdSize[]) arrayList.toArray(new AdSize[arrayList.size()]));
    }
}
