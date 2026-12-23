package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcij {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f31766zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m32554zyhKqkFVOX(ByteBuffer byteBuffer) {
        zzaus zzausVar;
        zzaur zzaurVar;
        long j = this.f31766zyhKqkFVOX;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator it = new zzaun(new zzcii(byteBufferDuplicate), zzcin.f31768ixm).m40036RSAaYb().iterator();
            while (true) {
                zzausVar = null;
                if (!it.hasNext()) {
                    zzaurVar = null;
                    break;
                }
                zzaup zzaupVar = (zzaup) it.next();
                if (zzaupVar instanceof zzaur) {
                    zzaurVar = (zzaur) zzaupVar;
                    break;
                }
            }
            for (zzaup zzaupVar2 : zzaurVar.m40036RSAaYb()) {
                if (zzaupVar2 instanceof zzaus) {
                    zzausVar = (zzaus) zzaupVar2;
                    break;
                }
            }
            long jM30210lCixm = (zzausVar.m30210lCixm() * 1000) / zzausVar.m30211puWeUzyhK();
            this.f31766zyhKqkFVOX = jM30210lCixm;
            return jM30210lCixm;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
