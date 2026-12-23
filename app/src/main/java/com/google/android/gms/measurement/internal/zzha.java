package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zzha extends BroadcastReceiver {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f48125EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f48126ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzpf f48127zyhKqkFVOX;

    public zzha(zzpf zzpfVar) {
        Preconditions.m28484qkFVOXoB(zzpfVar);
        this.f48127zyhKqkFVOX = zzpfVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzpf zzpfVar = this.f48127zyhKqkFVOX;
        zzpfVar.m45504EcrQTnpuWeUzy();
        String action = intent.getAction();
        zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            zzpfVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM44936qkFVOXoB = zzpfVar.m45469fZsNJMlCix().m44936qkFVOXoB();
        if (this.f48126ixm != zM44936qkFVOXoB) {
            this.f48126ixm = zM44936qkFVOXoB;
            zzpfVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzgz(this, zM44936qkFVOXoB));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45028EcrQTnpuWeUzy() {
        zzpf zzpfVar = this.f48127zyhKqkFVOX;
        zzpfVar.m45504EcrQTnpuWeUzy();
        zzpfVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        zzpfVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        if (this.f48125EcrQTnpuWeUzy) {
            zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Unregistering connectivity change receiver");
            this.f48125EcrQTnpuWeUzy = false;
            this.f48126ixm = false;
            try {
                zzpfVar.mo45158oBRSAaY().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f48127zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzpf m45029ixm() {
        return this.f48127zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45030zyhKqkFVOX() {
        zzpf zzpfVar = this.f48127zyhKqkFVOX;
        zzpfVar.m45504EcrQTnpuWeUzy();
        zzpfVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        if (this.f48125EcrQTnpuWeUzy) {
            return;
        }
        zzpfVar.mo45158oBRSAaY().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f48126ixm = zzpfVar.m45469fZsNJMlCix().m44936qkFVOXoB();
        zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f48126ixm));
        this.f48125EcrQTnpuWeUzy = true;
    }
}
