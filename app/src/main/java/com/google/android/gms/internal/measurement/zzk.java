package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzab f46468VOXoBRSAa;

    public zzk(zzab zzabVar) {
        super("internal.eventLogger");
        this.f46468VOXoBRSAa = zzabVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        zzh.m42596zyhKqkFVOX(this.f46123hKqkFVOX, 3, list);
        String strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc();
        long jM42593lCixm = (long) zzh.m42593lCixm(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue());
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
        this.f46468VOXoBRSAa.m42267oBRSAaY(strZzc, jM42593lCixm, zzaoVarM42492zyhKqkFVOX instanceof zzal ? zzh.m42597YbLdHgwGPDjtfZsN((zzal) zzaoVarM42492zyhKqkFVOX) : new HashMap());
        return zzao.f46136zyhKqkFVOX;
    }
}
