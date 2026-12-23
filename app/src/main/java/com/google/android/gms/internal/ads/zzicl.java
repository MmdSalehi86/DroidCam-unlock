package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzicl implements zzifx {
    static {
        zzido zzidoVar = zzido.f43381EcrQTnpuWeUzy;
        int i = zzicn.f43314zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzifx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Object mo39291zyhKqkFVOX(InputStream inputStream, zzido zzidoVar) throws zziet {
        zzigs zzigsVarM39287zyhKq;
        zzide zzideVarM39405oBRSAaY = zzide.m39405oBRSAaY(inputStream, Buffer.SEGMENTING_THRESHOLD);
        zzifp zzifpVar = (zzifp) mo39592EcrQTnpuWeUzy(zzideVarM39405oBRSAaY, zzidoVar);
        zzideVarM39405oBRSAaY.mo39374qkFVOXoB(0);
        if (zzifpVar == null || zzifpVar.mo39586ixm()) {
            return zzifpVar;
        }
        if (zzifpVar instanceof zzicj) {
            zzigsVarM39287zyhKq = ((zzicj) zzifpVar).m39287zyhKq();
        } else {
            if (zzifpVar instanceof zzick) {
                throw null;
            }
            zzigsVarM39287zyhKq = new zzigs(zzifpVar);
        }
        throw zzigsVarM39287zyhKq.m39818zyhKqkFVOX();
    }
}
