package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zax implements zabz {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zaaa f25584zyhKqkFVOX;

    public /* synthetic */ zax(zaaa zaaaVar, zaw zawVar) {
        this.f25584zyhKqkFVOX = zaaaVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28198EcrQTnpuWeUzy(int i, boolean z) {
        this.f25584zyhKqkFVOX.f25349eUzyhK.lock();
        try {
            zaaa zaaaVar = this.f25584zyhKqkFVOX;
            if (zaaaVar.f25347XoBRSAaYbLdHgw || zaaaVar.f25352Cixm == null || !zaaaVar.f25352Cixm.m27824sNJMlC()) {
                this.f25584zyhKqkFVOX.f25347XoBRSAaYbLdHgw = false;
                zaaa.m28116ixm(this.f25584zyhKqkFVOX, i, z);
            } else {
                this.f25584zyhKqkFVOX.f25347XoBRSAaYbLdHgw = true;
                this.f25584zyhKqkFVOX.f25354LdHgwGPDjtfZsNJM.onConnectionSuspended(i);
            }
        } finally {
            this.f25584zyhKqkFVOX.f25349eUzyhK.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo28200ixm(ConnectionResult connectionResult) {
        this.f25584zyhKqkFVOX.f25349eUzyhK.lock();
        try {
            this.f25584zyhKqkFVOX.f25344EcrQTnpuWeU = connectionResult;
            zaaa.m28119xm(this.f25584zyhKqkFVOX);
        } finally {
            this.f25584zyhKqkFVOX.f25349eUzyhK.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28201zyhKqkFVOX(Bundle bundle) {
        this.f25584zyhKqkFVOX.f25349eUzyhK.lock();
        try {
            zaaa.m28111lCixm(this.f25584zyhKqkFVOX, bundle);
            this.f25584zyhKqkFVOX.f25344EcrQTnpuWeU = ConnectionResult.f25123jtfZsNJMlC;
            zaaa.m28119xm(this.f25584zyhKqkFVOX);
        } finally {
            this.f25584zyhKqkFVOX.f25349eUzyhK.unlock();
        }
    }
}
