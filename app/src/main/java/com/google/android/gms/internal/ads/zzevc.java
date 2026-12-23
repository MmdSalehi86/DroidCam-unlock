package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevc implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdxc f38374EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzeve f38375RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzebw f38376ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38377zyhKqkFVOX;

    public zzevc(zzhcg zzhcgVar, zzdxc zzdxcVar, zzebw zzebwVar, zzeve zzeveVar) {
        this.f38377zyhKqkFVOX = zzhcgVar;
        this.f38374EcrQTnpuWeUzy = zzdxcVar;
        this.f38376ixm = zzebwVar;
        this.f38375RSAaYb = zzeveVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzevd m35243ixm() {
        List<String> listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30325XoB)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : listAsList) {
            try {
                zzflw zzflwVarM34346zyhKqkFVOX = this.f38374EcrQTnpuWeUzy.m34346zyhKqkFVOX(str, new JSONObject());
                zzflwVarM34346zyhKqkFVOX.m35770DjtfZsNJMl();
                boolean zM34558oBRSAaY = this.f38376ixm.m34558oBRSAaY();
                Bundle bundle2 = new Bundle();
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29727hKqkFVO)).booleanValue() || zM34558oBRSAaY) {
                    try {
                        zzbxq zzbxqVarM35774ixm = zzflwVarM34346zyhKqkFVOX.m35774ixm();
                        if (zzbxqVarM35774ixm != null) {
                            bundle2.putString("sdk_version", zzbxqVarM35774ixm.toString());
                        }
                    } catch (zzflf unused) {
                    }
                }
                try {
                    zzbxq zzbxqVarM35759EcrQTnpuWeUzy = zzflwVarM34346zyhKqkFVOX.m35759EcrQTnpuWeUzy();
                    if (zzbxqVarM35759EcrQTnpuWeUzy != null) {
                        bundle2.putString("adapter_version", zzbxqVarM35759EcrQTnpuWeUzy.toString());
                    }
                } catch (zzflf unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (zzflf unused3) {
            }
        }
        zzevd zzevdVar = new zzevd(bundle);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29727hKqkFVO)).booleanValue()) {
            this.f38375RSAaYb.m35246ixm(zzevdVar);
        }
        return zzevdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        zzbih zzbihVar = zzbiq.f29727hKqkFVO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            zzeve zzeveVar = this.f38375RSAaYb;
            if (zzeveVar.m35245RSAaYb() != null) {
                zzevd zzevdVarM35245RSAaYb = zzeveVar.m35245RSAaYb();
                zzevdVarM35245RSAaYb.getClass();
                return zzhbw.m37807zyhKqkFVOX(zzevdVarM35245RSAaYb);
            }
        }
        if (zzgua.m37410ixm((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30325XoB)) || (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue() && (this.f38375RSAaYb.m35244EcrQTnpuWeUzy() || !this.f38376ixm.m34558oBRSAaY()))) {
            return zzhbw.m37807zyhKqkFVOX(new zzevd(new Bundle()));
        }
        this.f38375RSAaYb.m35247zyhKqkFVOX(true);
        return this.f38377zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzevb
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38373zyhKqkFVOX.m35243ixm();
            }
        });
    }
}
