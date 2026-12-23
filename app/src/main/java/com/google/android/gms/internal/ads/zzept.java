package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzept implements zzely {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdvr f37992EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37993zyhKqkFVOX;

    public zzept(Context context, zzdvr zzdvrVar) {
        this.f37993zyhKqkFVOX = context;
        this.f37992EcrQTnpuWeUzy = zzdvrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo34946EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) {
        zzenq zzenqVar = new zzenq(zzfkfVar, (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy, AdFormat.REWARDED);
        zzdvn zzdvnVarMo33128RSAaYb = this.f37992EcrQTnpuWeUzy.mo33128RSAaYb(new zzcyj(zzfkqVar, zzfkfVar, zzelvVar.f37590zyhKqkFVOX), new zzdvo(zzenqVar));
        zzenqVar.m34976ixm(zzdvnVarMo33128RSAaYb.mo32990RSAaYb());
        ((zzenh) zzelvVar.f37589ixm).m34971gwGPDjtfZsNJMl(zzdvnVarMo33128RSAaYb.mo33105zyhKq());
        return zzdvnVarMo33128RSAaYb.mo33103puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34947zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) {
        try {
            zzbxb zzbxbVar = (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy;
            zzbxbVar.mo31938kFVOXoB(zzfkfVar.f39336YbLdHgwG);
            zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
            if (zzfkyVar.f39443EcrQTnpuWeU.f39400zyhKqkFVOX == 3) {
                zzbxbVar.mo31948BRSAaYb(zzfkfVar.f39323x6428a58a, zzfkfVar.f39353xm.toString(), zzfkyVar.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37993zyhKqkFVOX), new zzeps(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm);
            } else {
                zzbxbVar.mo31935hKqkFVOX(zzfkfVar.f39323x6428a58a, zzfkfVar.f39353xm.toString(), zzfkyVar.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37993zyhKqkFVOX), new zzeps(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Remote exception loading a rewarded RTB ad", e);
        }
    }
}
