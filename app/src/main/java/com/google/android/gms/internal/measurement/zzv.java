package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzz f46918VOXoBRSAa;

    public zzv(zzz zzzVar) {
        super("internal.registerCallback");
        this.f46918VOXoBRSAa = zzzVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        zzh.m42596zyhKqkFVOX(this.f46123hKqkFVOX, 3, list);
        String strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc();
        zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
        if (!(zzaoVarM42492zyhKqkFVOX instanceof zzan)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(2));
        if (!(zzaoVarM42492zyhKqkFVOX2 instanceof zzal)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        zzal zzalVar = (zzal) zzaoVarM42492zyhKqkFVOX2;
        if (!zzalVar.mo42277qkFVOXoBRSAaY("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f46918VOXoBRSAa.m43903zyhKqkFVOX(strZzc, zzalVar.mo42277qkFVOXoBRSAaY("priority") ? zzh.m42599qkFVOXoBRSAaY(zzalVar.mo42279MlCixm("priority").mo42284qkFVOXoBRSAaY().doubleValue()) : 1000, (zzan) zzaoVarM42492zyhKqkFVOX, zzalVar.mo42279MlCixm("type").zzc());
        return zzao.f46136zyhKqkFVOX;
    }
}
