package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzz {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TreeMap f46922zyhKqkFVOX = new TreeMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TreeMap f46921EcrQTnpuWeUzy = new TreeMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m43901ixm(zzg zzgVar, zzan zzanVar, zzao zzaoVar) {
        zzao zzaoVarMo42290zyhKqkFVOX = zzanVar.mo42290zyhKqkFVOX(zzgVar, Collections.singletonList(zzaoVar));
        if (zzaoVarMo42290zyhKqkFVOX instanceof zzah) {
            return zzh.m42599qkFVOXoBRSAaY(zzaoVarMo42290zyhKqkFVOX.mo42284qkFVOXoBRSAaY().doubleValue());
        }
        return -1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m43902EcrQTnpuWeUzy(zzg zzgVar, zzab zzabVar) {
        zzl zzlVar = new zzl(zzabVar);
        TreeMap treeMap = this.f46922zyhKqkFVOX;
        for (Integer num : treeMap.keySet()) {
            zzaa zzaaVarClone = zzabVar.m42264ixm().clone();
            int iM43901ixm = m43901ixm(zzgVar, (zzan) treeMap.get(num), zzlVar);
            if (iM43901ixm == 2 || iM43901ixm == -1) {
                zzabVar.m42263RSAaYb(zzaaVarClone);
            }
        }
        TreeMap treeMap2 = this.f46921EcrQTnpuWeUzy;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            m43901ixm(zzgVar, (zzan) treeMap2.get((Integer) it.next()), zzlVar);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m43903zyhKqkFVOX(String str, int i, zzan zzanVar, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f46921EcrQTnpuWeUzy;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f46922zyhKqkFVOX;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), zzanVar);
    }
}
