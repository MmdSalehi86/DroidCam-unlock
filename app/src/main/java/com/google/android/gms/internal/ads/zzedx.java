package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzedx implements zzasa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzedy f37123zyhKqkFVOX;

    public zzedx(zzedy zzedyVar) {
        Objects.requireNonNull(zzedyVar);
        this.f37123zyhKqkFVOX = zzedyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasa
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public final void mo30072ZsNJMlCixm(int i) {
        zzasb zzasbVarM34664RSAaYb;
        try {
            zzfqt zzfqtVarM36075SAaYbLdH = zzfqu.m36075SAaYbLdH();
            int i2 = 3;
            if (i != 0) {
                if (i == 1) {
                    i2 = 4;
                } else if (i != 2) {
                    i2 = i != 3 ? 7 : 6;
                } else {
                    i2 = 5;
                }
            }
            zzfqtVarM36075SAaYbLdH.m36071sNJMlCixm(i2);
            if (i == 0 && (zzasbVarM34664RSAaYb = this.f37123zyhKqkFVOX.m34670ixm().m34664RSAaYb()) != null) {
                zzfqtVarM36075SAaYbLdH.m36069XoBRSAaYbLdHgw(zzasbVarM34664RSAaYb.m30073EcrQTnpuWeUzy());
                zzfqtVarM36075SAaYbLdH.m36070eUzyhK(zzasbVarM34664RSAaYb.m30075ixm());
                zzfqtVarM36075SAaYbLdH.m36073YbLdHgw(zzasbVarM34664RSAaYb.m30074RSAaYb());
                zzfqtVarM36075SAaYbLdH.m36068OXoBRS(zzasbVarM34664RSAaYb.m30079oBRSAaY());
                zzfqtVarM36075SAaYbLdH.m36067xb13f1487(zzasbVarM34664RSAaYb.m30077jtfZsNJMlC());
                if (!TextUtils.isEmpty(zzasbVarM34664RSAaYb.m30076zyhKqkFVOX())) {
                    zzfqtVarM36075SAaYbLdH.m36072Cixm(zzasbVarM34664RSAaYb.m30076zyhKqkFVOX());
                }
                if (!TextUtils.isEmpty(zzasbVarM34664RSAaYb.m30078qkFVOXoBRSAaY())) {
                    zzfqtVarM36075SAaYbLdH.m36074VOXoBRSAaYb(zzasbVarM34664RSAaYb.m30078qkFVOXoBRSAaY());
                }
            }
            zzedy zzedyVar = this.f37123zyhKqkFVOX;
            zzedyVar.m34670ixm().m34665ixm();
            zzdzl zzdzlVarM34669RSAaYb = zzedyVar.m34669RSAaYb();
            String strEncodeToString = Base64.encodeToString(((zzfqu) zzfqtVarM36075SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 1);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29690qkFVOXoBRSAa)).booleanValue()) {
                zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVarM34669RSAaYb.m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "irda");
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("irdd", strEncodeToString);
                zzdzkVarM34439zyhKqkFVOX.m34433jtfZsNJMlC();
            }
            zzedyVar.m34672oBRSAaY().mo27227XoBRSAaYbLdH(true);
        } catch (Exception e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29851OXoBRSAa)).booleanValue()) {
                zzedy zzedyVar2 = this.f37123zyhKqkFVOX;
                if (zzedyVar2.f37128jtfZsNJMlC == null) {
                    zzedyVar2.f37128jtfZsNJMlC = zzbzy.m32032oBRSAaY(zzedyVar2.m34668EcrQTnpuWeUzy());
                }
                zzedyVar2.f37128jtfZsNJMlC.mo32036zyhKqkFVOX(e, "InstallReferrerUnsampled.onInstallReferrerSetupFinished");
                return;
            }
            zzedy zzedyVar3 = this.f37123zyhKqkFVOX;
            if (zzedyVar3.f37129oBRSAaY == null) {
                zzedyVar3.f37129oBRSAaY = zzbzy.m32028ixm(zzedyVar3.m34668EcrQTnpuWeUzy());
            }
            zzedyVar3.f37129oBRSAaY.mo32036zyhKqkFVOX(e, "InstallReferrer.onInstallReferrerSetupFinished");
        }
    }
}
