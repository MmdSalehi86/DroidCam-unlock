package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemw implements zzely {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcwq f37674EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f37675ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37676zyhKqkFVOX;

    public zzemw(Context context, zzcwq zzcwqVar, Executor executor) {
        this.f37676zyhKqkFVOX = context;
        this.f37674EcrQTnpuWeUzy = zzcwqVar;
        this.f37675ixm = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo34946EcrQTnpuWeUzy(zzfkq zzfkqVar, final zzfkf zzfkfVar, zzelv zzelvVar) throws zzflf {
        final View viewM35782jtfZsNJMlC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) {
            zzbvl zzbvlVarM35776puWeUzyhK = ((zzflw) zzelvVar.f37588EcrQTnpuWeUzy).m35776puWeUzyhK();
            if (zzbvlVarM35776puWeUzyhK == null) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzflf(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                viewM35782jtfZsNJMlC = (View) ObjectWrapper.m28859DjtfZsNJ(zzbvlVarM35776puWeUzyhK.mo31837ixm());
                boolean zMo31836RSAaYb = zzbvlVarM35776puWeUzyhK.mo31836RSAaYb();
                if (viewM35782jtfZsNJMlC == null) {
                    throw new zzflf(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zMo31836RSAaYb) {
                    try {
                        viewM35782jtfZsNJMlC = (View) zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzemu
                            @Override // com.google.android.gms.internal.ads.zzhbe
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                return this.f37672zyhKqkFVOX.m34957ixm(viewM35782jtfZsNJMlC, zzfkfVar, obj);
                            }
                        }, zzcfr.f31542jtfZsNJMlC).get();
                    } catch (InterruptedException | ExecutionException e) {
                        throw new zzflf(e);
                    }
                }
            } catch (RemoteException e2) {
                throw new zzflf(e2);
            }
        } else {
            viewM35782jtfZsNJMlC = ((zzflw) zzelvVar.f37588EcrQTnpuWeUzy).m35782jtfZsNJMlC();
        }
        zzcwq zzcwqVar = this.f37674EcrQTnpuWeUzy;
        zzcyj zzcyjVar = new zzcyj(zzfkqVar, zzfkfVar, zzelvVar.f37590zyhKqkFVOX);
        final zzflw zzflwVar = (zzflw) zzelvVar.f37588EcrQTnpuWeUzy;
        Objects.requireNonNull(zzflwVar);
        zzcvm zzcvmVarMo33039oBRSAaY = zzcwqVar.mo33039oBRSAaY(zzcyjVar, new zzcvs(viewM35782jtfZsNJMlC, null, new zzcxr() { // from class: com.google.android.gms.internal.ads.zzemv
            @Override // com.google.android.gms.internal.ads.zzcxr
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea mo33398zyhKqkFVOX() {
                return zzflwVar.m35789hKqkFVOX();
            }
        }, (zzfkg) zzfkfVar.f39315lCixm.get(0)));
        zzcvmVarMo33039oBRSAaY.mo33018fZsNJMl().m33779GPDjtfZsNJ(viewM35782jtfZsNJMlC);
        zzcvmVarMo33039oBRSAaY.mo32994zyhKqkFVOX().m33687xad4fce11(new zzcsz(zzflwVar), this.f37675ixm);
        ((zzenh) zzelvVar.f37589ixm).m34971gwGPDjtfZsNJMl(zzcvmVarMo33039oBRSAaY.mo32996jtfZsNJMlC());
        return zzcvmVarMo33039oBRSAaY.mo33021puWeUzyhK();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34957ixm(View view, zzfkf zzfkfVar, Object obj) {
        return zzhbw.m37807zyhKqkFVOX(zzcxf.m33377zyhKqkFVOX(this.f37676zyhKqkFVOX, view, zzfkfVar));
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34947zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) throws zzflf {
        com.google.android.gms.ads.internal.client.zzr zzrVar;
        zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
        com.google.android.gms.ads.internal.client.zzr zzrVar2 = zzfkyVar.f39457jtfZsNJMlC;
        if (zzrVar2.f24199OXoBRSAa) {
            zzrVar = new com.google.android.gms.ads.internal.client.zzr(this.f37676zyhKqkFVOX, com.google.android.gms.ads.zzc.m27774EcrQTnpuWeUzy(zzrVar2.f24203LdHgwGPDjtfZsNJM, zzrVar2.f24201EcrQTnpuWeUz));
        } else {
            zzrVar = (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) ? new com.google.android.gms.ads.internal.client.zzr(this.f37676zyhKqkFVOX, com.google.android.gms.ads.zzc.m27777ixm(zzrVar2.f24203LdHgwGPDjtfZsNJM, zzrVar2.f24201EcrQTnpuWeUz)) : zzfle.m35729zyhKqkFVOX(this.f37676zyhKqkFVOX, zzfkfVar.f39315lCixm);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar3 = zzrVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) {
            ((zzflw) zzelvVar.f37588EcrQTnpuWeUzy).m35784qkFVOXoBRSAaY(this.f37676zyhKqkFVOX, zzrVar3, zzfkyVar.f39441RSAaYb, zzfkfVar.f39353xm.toString(), com.google.android.gms.ads.internal.util.zzbp.m27151qkFVOXoB(zzfkfVar.f39322DjtfZsNJMl), (zzbvi) zzelvVar.f37589ixm);
        } else {
            ((zzflw) zzelvVar.f37588EcrQTnpuWeUzy).m35760DjtfZs(this.f37676zyhKqkFVOX, zzrVar3, zzfkyVar.f39441RSAaYb, zzfkfVar.f39353xm.toString(), com.google.android.gms.ads.internal.util.zzbp.m27151qkFVOXoB(zzfkfVar.f39322DjtfZsNJMl), (zzbvi) zzelvVar.f37589ixm);
        }
    }
}
