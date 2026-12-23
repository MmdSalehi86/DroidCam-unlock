package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzenb implements zzely {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcwq f37689EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzbvl f37690RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public View f37691ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37692zyhKqkFVOX;

    public zzenb(Context context, zzcwq zzcwqVar) {
        this.f37692zyhKqkFVOX = context;
        this.f37689EcrQTnpuWeUzy = zzcwqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo34946EcrQTnpuWeUzy(zzfkq zzfkqVar, final zzfkf zzfkfVar, final zzelv zzelvVar) throws zzflf {
        final View view;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) {
            try {
                view = (View) ObjectWrapper.m28859DjtfZsNJ(this.f37690RSAaYb.mo31837ixm());
                boolean zMo31836RSAaYb = this.f37690RSAaYb.mo31836RSAaYb();
                if (view == null) {
                    throw new zzflf(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zMo31836RSAaYb) {
                    try {
                        view = (View) zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzemy
                            @Override // com.google.android.gms.internal.ads.zzhbe
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                return this.f37682zyhKqkFVOX.m34963ixm(view, zzfkfVar, obj);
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
            view = this.f37691ixm;
        }
        zzcvm zzcvmVarMo33039oBRSAaY = this.f37689EcrQTnpuWeUzy.mo33039oBRSAaY(new zzcyj(zzfkqVar, zzfkfVar, zzelvVar.f37590zyhKqkFVOX), new zzcvs(view, null, new zzcxr() { // from class: com.google.android.gms.internal.ads.zzemz
            @Override // com.google.android.gms.internal.ads.zzcxr
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea mo33398zyhKqkFVOX() throws zzflf {
                try {
                    return ((zzbxb) zzelvVar.f37588EcrQTnpuWeUzy).mo31945jtfZsNJMlC();
                } catch (RemoteException e3) {
                    throw new zzflf(e3);
                }
            }
        }, (zzfkg) zzfkfVar.f39315lCixm.get(0)));
        zzcvmVarMo33039oBRSAaY.mo33018fZsNJMl().m33779GPDjtfZsNJ(view);
        ((zzenh) zzelvVar.f37589ixm).m34971gwGPDjtfZsNJMl(zzcvmVarMo33039oBRSAaY.mo32997qkFVOXoBRSAaY());
        return zzcvmVarMo33039oBRSAaY.mo33021puWeUzyhK();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m34962RSAaYb(View view) {
        this.f37691ixm = view;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34963ixm(View view, zzfkf zzfkfVar, Object obj) {
        return zzhbw.m37807zyhKqkFVOX(zzcxf.m33377zyhKqkFVOX(this.f37692zyhKqkFVOX, view, zzfkfVar));
    }

    @Override // com.google.android.gms.internal.ads.zzely
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34947zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) throws zzflf {
        try {
            zzbxb zzbxbVar = (zzbxb) zzelvVar.f37588EcrQTnpuWeUzy;
            zzbxbVar.mo31938kFVOXoB(zzfkfVar.f39336YbLdHgwG);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) {
                String str = zzfkfVar.f39323x6428a58a;
                String string = zzfkfVar.f39353xm.toString();
                zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
                zzbxbVar.mo31947oBR(str, string, zzfkyVar.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37692zyhKqkFVOX), new zzena(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm, zzfkyVar.f39457jtfZsNJMlC);
                return;
            }
            String str2 = zzfkfVar.f39323x6428a58a;
            String string2 = zzfkfVar.f39353xm.toString();
            zzfky zzfkyVar2 = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
            zzbxbVar.mo31944ixm(str2, string2, zzfkyVar2.f39441RSAaYb, ObjectWrapper.m28858xa7fb02d5(this.f37692zyhKqkFVOX), new zzena(this, zzelvVar, null), (zzbvi) zzelvVar.f37589ixm, zzfkyVar2.f39457jtfZsNJMlC);
        } catch (RemoteException e) {
            throw new zzflf(e);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m34964oBRSAaY(zzbvl zzbvlVar) {
        this.f37690RSAaYb = zzbvlVar;
    }
}
