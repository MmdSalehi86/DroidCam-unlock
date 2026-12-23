package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbh extends zzav {
    public zzbh() {
        this.f46144zyhKqkFVOX.add(zzbk.ADD);
        this.f46144zyhKqkFVOX.add(zzbk.f46189x6428a58a);
        this.f46144zyhKqkFVOX.add(zzbk.MODULUS);
        this.f46144zyhKqkFVOX.add(zzbk.MULTIPLY);
        this.f46144zyhKqkFVOX.add(zzbk.NEGATE);
        this.f46144zyhKqkFVOX.add(zzbk.POST_DECREMENT);
        this.f46144zyhKqkFVOX.add(zzbk.POST_INCREMENT);
        this.f46144zyhKqkFVOX.add(zzbk.PRE_DECREMENT);
        this.f46144zyhKqkFVOX.add(zzbk.PRE_INCREMENT);
        this.f46144zyhKqkFVOX.add(zzbk.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        if (iOrdinal == 0) {
            zzh.m42596zyhKqkFVOX(zzbk.ADD.name(), 2, list);
            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            if (!(zzaoVarM42492zyhKqkFVOX instanceof zzak) && !(zzaoVarM42492zyhKqkFVOX instanceof zzas) && !(zzaoVarM42492zyhKqkFVOX2 instanceof zzak) && !(zzaoVarM42492zyhKqkFVOX2 instanceof zzas)) {
                return new zzah(Double.valueOf(zzaoVarM42492zyhKqkFVOX.mo42284qkFVOXoBRSAaY().doubleValue() + zzaoVarM42492zyhKqkFVOX2.mo42284qkFVOXoBRSAaY().doubleValue()));
            }
            return new zzas(String.valueOf(zzaoVarM42492zyhKqkFVOX.zzc()).concat(String.valueOf(zzaoVarM42492zyhKqkFVOX2.zzc())));
        }
        if (iOrdinal == 21) {
            zzh.m42596zyhKqkFVOX(zzbk.f46189x6428a58a.name(), 2, list);
            return new zzah(Double.valueOf(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue() / zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()));
        }
        if (iOrdinal == 59) {
            zzh.m42596zyhKqkFVOX(zzbk.SUBTRACT.name(), 2, list);
            return new zzah(Double.valueOf(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue() + new zzah(Double.valueOf(-zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue())).mo42284qkFVOXoBRSAaY().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            zzh.m42596zyhKqkFVOX(str, 2, list);
            zzao zzaoVarM42492zyhKqkFVOX3 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
            return zzaoVarM42492zyhKqkFVOX3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            zzh.m42596zyhKqkFVOX(str, 1, list);
            return zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                zzh.m42596zyhKqkFVOX(zzbk.MODULUS.name(), 2, list);
                return new zzah(Double.valueOf(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue() % zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()));
            case 45:
                zzh.m42596zyhKqkFVOX(zzbk.MULTIPLY.name(), 2, list);
                return new zzah(Double.valueOf(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue() * zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()));
            case 46:
                zzh.m42596zyhKqkFVOX(zzbk.NEGATE.name(), 1, list);
                return new zzah(Double.valueOf(-zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()));
            default:
                return super.m42296EcrQTnpuWeUzy(str);
        }
    }
}
