package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzepf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdwz f37941EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdzl f37942ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzflr f37943zyhKqkFVOX;

    public zzepf(zzflr zzflrVar, zzdwz zzdwzVar, zzdzl zzdzlVar) {
        this.f37943zyhKqkFVOX = zzflrVar;
        this.f37941EcrQTnpuWeUzy = zzdwzVar;
        this.f37942ixm = zzdzlVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35032zyhKqkFVOX(zzfki zzfkiVar, zzfkf zzfkfVar, int i, zzelw zzelwVar, long j) {
        zzdwy zzdwyVarM34334ixm;
        zzdzk zzdzkVarM34439zyhKqkFVOX = this.f37942ixm.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34432zyhKqkFVOX(zzfkiVar);
        zzdzkVarM34439zyhKqkFVOX.m34426EcrQTnpuWeUzy(zzfkfVar);
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "adapter_status");
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("adapter_l", String.valueOf(j));
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("sc", Integer.toString(i));
        if (zzelwVar != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("arec", Integer.toString(zzelwVar.m34933EcrQTnpuWeUzy().f24039hKqkFVOX));
            String strM35748zyhKqkFVOX = this.f37943zyhKqkFVOX.m35748zyhKqkFVOX(zzelwVar.getMessage());
            if (strM35748zyhKqkFVOX != null) {
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("areec", strM35748zyhKqkFVOX);
            }
        }
        zzdwz zzdwzVar = this.f37941EcrQTnpuWeUzy;
        Iterator it = zzfkfVar.f39333ixm.iterator();
        do {
            if (!it.hasNext()) {
                zzdwyVarM34334ixm = null;
                break;
            }
            zzdwyVarM34334ixm = zzdwzVar.m34334ixm((String) it.next());
        } while (zzdwyVarM34334ixm == null);
        if (zzdwyVarM34334ixm != null) {
            zzdzkVarM34439zyhKqkFVOX.m34430ixm(OinyKsWeRKQE.UnkjB, zzdwyVarM34334ixm.f36630zyhKqkFVOX);
            zzbxq zzbxqVar = zzdwyVarM34334ixm.f36627EcrQTnpuWeUzy;
            if (zzbxqVar != null) {
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("adapter_v", zzbxqVar.toString());
            }
            zzbxq zzbxqVar2 = zzdwyVarM34334ixm.f36629ixm;
            if (zzbxqVar2 != null) {
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("adapter_sv", zzbxqVar2.toString());
            }
        }
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }
}
