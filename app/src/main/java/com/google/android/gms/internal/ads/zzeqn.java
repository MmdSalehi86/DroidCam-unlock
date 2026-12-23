package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqn implements zzelu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdxc f38072EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzerr f38073zyhKqkFVOX;

    public zzeqn(zzerr zzerrVar, zzdxc zzdxcVar) {
        this.f38073zyhKqkFVOX = zzerrVar;
        this.f38072EcrQTnpuWeUzy = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzelu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzelv mo34932zyhKqkFVOX(String str, JSONObject jSONObject) {
        zzbxb zzbxbVarM34343EcrQTnpuWeUzy;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30080ixm)).booleanValue()) {
            try {
                zzbxbVarM34343EcrQTnpuWeUzy = this.f38072EcrQTnpuWeUzy.m34343EcrQTnpuWeUzy(str);
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Coundn't create RTB adapter: ", e);
                zzbxbVarM34343EcrQTnpuWeUzy = null;
            }
        } else {
            zzbxbVarM34343EcrQTnpuWeUzy = this.f38073zyhKqkFVOX.m35086EcrQTnpuWeUzy(str);
        }
        if (zzbxbVarM34343EcrQTnpuWeUzy == null) {
            return null;
        }
        return new zzelv(zzbxbVarM34343EcrQTnpuWeUzy, new zzenh(), str);
    }
}
