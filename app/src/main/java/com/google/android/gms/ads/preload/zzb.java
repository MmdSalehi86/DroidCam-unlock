package com.google.android.gms.ads.preload;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzch;
import com.google.android.gms.ads.internal.util.client.zzo;

/* JADX INFO: loaded from: classes2.dex */
public class zzb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AdFormat f25032EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f25033ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzch f25034zyhKqkFVOX;

    public zzb(Context context, AdFormat adFormat) {
        this.f25034zyhKqkFVOX = com.google.android.gms.ads.zzb.m27773zyhKqkFVOX(context);
        this.f25033ixm = context.getApplicationContext();
        this.f25032EcrQTnpuWeUzy = adFormat;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27760zyhKqkFVOX() {
        try {
            this.f25034zyhKqkFVOX.mo26657bLdHgwGPDjtfZs(this.f25032EcrQTnpuWeUzy.m26370oBRSAaY());
        } catch (RemoteException e) {
            zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
