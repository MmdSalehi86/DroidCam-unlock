package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzm extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzo f46618VOXoBRSAa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzn zznVar, String str, zzo zzoVar) {
        super("getValue");
        this.f46618VOXoBRSAa = zzoVar;
        Objects.requireNonNull(zznVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        zzh.m42596zyhKqkFVOX("getValue", 2, list);
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
        String strMo43556EcrQTnpuWeUzy = this.f46618VOXoBRSAa.mo43556EcrQTnpuWeUzy(zzaoVarM42492zyhKqkFVOX.zzc());
        return strMo43556EcrQTnpuWeUzy != null ? new zzas(strMo43556EcrQTnpuWeUzy) : zzaoVarM42492zyhKqkFVOX2;
    }
}
