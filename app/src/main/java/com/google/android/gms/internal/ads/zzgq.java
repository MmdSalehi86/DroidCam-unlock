package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f41583zyhKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    public zzgq(zzgt zzgtVar, zzgs zzgsVar) throws zzgr {
        int i = zzgsVar.f41667zyhKqkFVOX;
        boolean z = false;
        zzgtj.m37387zyhKqkFVOX(i == 6 || i == 3);
        int iMin = Math.min(4, zzgsVar.f41666EcrQTnpuWeUzy.remaining());
        byte[] bArr = new byte[iMin];
        zzgsVar.f41666EcrQTnpuWeUzy.asReadOnlyBuffer().get(bArr);
        zzes zzesVar = new zzes(bArr, iMin);
        zzgu.m37406EcrQTnpuWeUzy(zzgtVar.f41711zyhKqkFVOX);
        if (!zzesVar.m35114lCixm()) {
            int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(2);
            boolean zM35114lCixm = zzesVar.m35114lCixm();
            zzgu.m37406EcrQTnpuWeUzy(zzgtVar.f41703EcrQTnpuWeUzy);
            if (zM35114lCixm) {
                boolean zM35114lCixm2 = (iM35112fZsNJMl == 3 || iM35112fZsNJMl == 0) ? true : zzesVar.m35114lCixm();
                zzesVar.m35123qkFVOXoBRSAaY();
                zzgu.m37406EcrQTnpuWeUzy(!zzgtVar.f41705RSAaYb);
                if (zzesVar.m35114lCixm()) {
                    zzgu.m37406EcrQTnpuWeUzy(!zzgtVar.f41715oBRSAaY);
                    zzesVar.m35123qkFVOXoBRSAaY();
                }
                zzgu.m37406EcrQTnpuWeUzy(zzgtVar.f41709ixm);
                if (iM35112fZsNJMl != 3) {
                    zzesVar.m35123qkFVOXoBRSAaY();
                }
                zzesVar.m35118puWeUzyhK(zzgtVar.f41713jtfZsNJMlC);
                if (iM35112fZsNJMl != 2 && iM35112fZsNJMl != 0 && !zM35114lCixm2) {
                    zzesVar.m35118puWeUzyhK(3);
                }
                if (iM35112fZsNJMl == 3 || iM35112fZsNJMl == 0 || zzesVar.m35112fZsNJMl(8) != 0) {
                    z = true;
                }
            } else {
                z = true;
            }
        }
        this.f41583zyhKqkFVOX = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzgq m37239EcrQTnpuWeUzy(zzgt zzgtVar, zzgs zzgsVar) {
        try {
            return new zzgq(zzgtVar, zzgsVar);
        } catch (zzgr unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m37240zyhKqkFVOX() {
        return this.f41583zyhKqkFVOX;
    }
}
