package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabo {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CopyOnWriteArrayList f26299zyhKqkFVOX = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m28974EcrQTnpuWeUzy(zzabp zzabpVar) {
        CopyOnWriteArrayList<zzabn> copyOnWriteArrayList = this.f26299zyhKqkFVOX;
        for (zzabn zzabnVar : copyOnWriteArrayList) {
            if (zzabnVar.m28972ixm() == zzabpVar) {
                zzabnVar.m28973zyhKqkFVOX();
                copyOnWriteArrayList.remove(zzabnVar);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m28975ixm(final int i, final long j, final long j2) {
        for (final zzabn zzabnVar : this.f26299zyhKqkFVOX) {
            if (!zzabnVar.m28971RSAaYb()) {
                zzabnVar.m28970EcrQTnpuWeUzy().post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabm
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzabnVar.m28972ixm().mo28977ixm(i, j, j2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28976zyhKqkFVOX(Handler handler, zzabp zzabpVar) {
        m28974EcrQTnpuWeUzy(zzabpVar);
        this.f26299zyhKqkFVOX.add(new zzabn(handler, zzabpVar));
    }
}
