package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeoj implements zzely {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdoc f37818EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f37819RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzbvr f37820ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37821zyhKqkFVOX;

    public zzeoj(Context context, zzdoc zzdocVar, VersionInfoParcel versionInfoParcel) {
        this.f37821zyhKqkFVOX = context;
        this.f37818EcrQTnpuWeUzy = zzdocVar;
        this.f37819RSAaYb = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo34946EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) throws zzeph {
        ArrayList arrayList = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39452puWeUzyhK;
        if (!arrayList.contains(Integer.toString(6))) {
            throw new zzeph(2, "Unified must be used for RTB.");
        }
        zzdpt zzdptVarM34001ZsNJMlCixm = zzdpt.m34001ZsNJMlCixm(this.f37820ixm);
        if (!arrayList.contains(Integer.toString(zzdptVarM34001ZsNJMlCixm.m34011EcrQTnpuW()))) {
            throw new zzeph(1, "No corresponding native ad listener");
        }
        zzdpv zzdpvVarMo32981oBRSAaY = this.f37818EcrQTnpuWeUzy.mo32981oBRSAaY(new zzcyj(zzfkqVar, zzfkfVar, zzelvVar.f37590zyhKqkFVOX), new zzdqe(zzdptVarM34001ZsNJMlCixm), new zzdrx(null, null, this.f37820ixm));
        ((zzenh) zzelvVar.f37589ixm).m34971gwGPDjtfZsNJMl(zzdpvVarMo32981oBRSAaY.mo32997qkFVOXoBRSAaY());
        return zzdpvVarMo32981oBRSAaY.mo33051puWeUzyhK();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m34989ixm(zzbvr zzbvrVar) {
        this.f37820ixm = zzbvrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34947zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) throws zzflf {
        try {
            zzbxb zzbxbVar = (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy;
            zzbxbVar.mo31938kFVOXoB(zzfkfVar.f39336YbLdHgwG);
            if (this.f37819RSAaYb.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30034GPDjtfZsNJ)).intValue()) {
                zzbxbVar.mo31940x1954e33a(zzfkfVar.f39323x6428a58a, zzfkfVar.f39353xm.toString(), zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37821zyhKqkFVOX), new zzeoi(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm);
                return;
            }
            String str = zzfkfVar.f39323x6428a58a;
            String string = zzfkfVar.f39353xm.toString();
            zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
            zzbxbVar.mo31942oBRSA(str, string, zzfkyVar.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37821zyhKqkFVOX), new zzeoi(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm, zzfkyVar.f39442fZsNJMl);
        } catch (RemoteException e) {
            throw new zzflf(e);
        }
    }
}
