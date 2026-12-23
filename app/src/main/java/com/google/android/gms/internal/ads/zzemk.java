package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemk implements zzely {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcuz f37643EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37644zyhKqkFVOX;

    public zzemk(Context context, zzcuz zzcuzVar) {
        this.f37644zyhKqkFVOX = context;
        this.f37643EcrQTnpuWeUzy = zzcuzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo34946EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) {
        zzenq zzenqVar = new zzenq(zzfkfVar, (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy, AdFormat.APP_OPEN_AD);
        zzcuw zzcuwVarMo33008RSAaYb = this.f37643EcrQTnpuWeUzy.mo33008RSAaYb(new zzcyj(zzfkqVar, zzfkfVar, zzelvVar.f37590zyhKqkFVOX), new zzdmd(zzenqVar, null), new zzcux(zzfkfVar.f39285vIEcrQTnpuWeU));
        zzenqVar.m34976ixm(zzcuwVarMo33008RSAaYb.mo32990RSAaYb());
        ((zzenh) zzelvVar.f37589ixm).m34971gwGPDjtfZsNJMl(zzcuwVarMo33008RSAaYb.mo32997qkFVOXoBRSAaY());
        return zzcuwVarMo33008RSAaYb.mo32993puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34947zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) throws zzflf {
        try {
            zzbxb zzbxbVar = (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy;
            zzbxbVar.mo31938kFVOXoB(zzfkfVar.f39336YbLdHgwG);
            zzbxbVar.mo31950LdHgwGPDjtfZsNJ(zzfkfVar.f39323x6428a58a, zzfkfVar.f39353xm.toString(), zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37644zyhKqkFVOX), new zzemj(zzelvVar, null), (zzbvi) zzelvVar.f37589ixm);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Remote exception loading an app open RTB ad", e);
            throw new zzflf(e);
        }
    }
}
