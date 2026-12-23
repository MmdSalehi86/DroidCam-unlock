package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdol implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final WeakReference f35831EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f35832zyhKqkFVOX;

    public /* synthetic */ zzdol(zzdon zzdonVar, View view, byte[] bArr) {
        this.f35832zyhKqkFVOX = new WeakReference(zzdonVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29949ixm)).booleanValue()) {
            this.f35831EcrQTnpuWeUzy = new WeakReference(view);
        } else {
            this.f35831EcrQTnpuWeUzy = new WeakReference(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzdon zzdonVar = (zzdon) this.f35832zyhKqkFVOX.get();
        if (zzdonVar == null) {
            return;
        }
        zzdonVar.m33892sNJMlCixm().m33614zyhKqkFVOX();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29949ixm)).booleanValue()) {
            zzdonVar.m33907xm((View) this.f35831EcrQTnpuWeUzy.get());
        }
    }
}
