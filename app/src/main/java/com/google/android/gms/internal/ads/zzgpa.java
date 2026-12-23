package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.N;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzgpa implements zzgox {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f41524EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgqh f41525zyhKqkFVOX;

    public zzgpa(zzgcn zzgcnVar, zzgqh zzgqhVar, long j) {
        this.f41525zyhKqkFVOX = zzgqhVar;
        this.f41524EcrQTnpuWeUzy = j;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m37206ixm(zzgfq zzgfqVar) {
        int iM30900SAaYbLdH = zzgfqVar.m36971zyhK().m30874SAaYbLdH().m30900SAaYbLdH();
        int iM30901zyhK = zzgfqVar.m36971zyhK().m30874SAaYbLdH().m30901zyhK();
        byte[] bArrM30220zyhKqkFVOX = zzava.m30220zyhKqkFVOX();
        N.m18278jtfZsNJMlC(bArrM30220zyhKqkFVOX, "versionArray");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        N.m18281oBRSAaY(byteBufferAllocate, "allocate(...)");
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort((short) iM30900SAaYbLdH);
        byteBufferAllocate.putInt(iM30901zyhK);
        byte[] bArrArray = byteBufferAllocate.array();
        N.m18281oBRSAaY(bArrArray, "array(...)");
        return Arrays.equals(bArrArray, bArrM30220zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzgox
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo37186EcrQTnpuWeUzy(zzgfq zzgfqVar) {
        if (zzgfqVar == null || zzgfqVar.equals(zzgfq.m36961EcrQTnpuW())) {
            this.f41525zyhKqkFVOX.m37252EcrQTnpuWeUzy(20204);
            return false;
        }
        if (m37206ixm(zzgfqVar)) {
            return true;
        }
        this.f41525zyhKqkFVOX.m37252EcrQTnpuWeUzy(20206);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgox
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37187zyhKqkFVOX(zzgfq zzgfqVar) {
        if (zzgfqVar == null || zzgfqVar.equals(zzgfq.m36961EcrQTnpuW())) {
            this.f41525zyhKqkFVOX.m37252EcrQTnpuWeUzy(20202);
            return true;
        }
        if (!m37206ixm(zzgfqVar)) {
            this.f41525zyhKqkFVOX.m37252EcrQTnpuWeUzy(20205);
            return true;
        }
        boolean z = zzgfqVar.m36971zyhK().m30873Cixm() - System.currentTimeMillis() <= this.f41524EcrQTnpuWeUzy;
        if (z) {
            this.f41525zyhKqkFVOX.m37252EcrQTnpuWeUzy(20203);
        }
        return z;
    }
}
