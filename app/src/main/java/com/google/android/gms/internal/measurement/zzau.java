package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzau extends zzav {
    public zzau() {
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_AND);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_LEFT_SHIFT);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_NOT);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_OR);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_RIGHT_SHIFT);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f46144zyhKqkFVOX.add(zzbk.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        switch (zzh.m42600oBRSAaY(str).ordinal()) {
            case 4:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_AND.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) & zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue())));
            case 5:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) << ((int) (zzh.m42595puWeUzyhK(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()) & 31))));
            case 6:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_NOT.name(), 1, list);
                return new zzah(Double.valueOf(~zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue())));
            case 7:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_OR.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) | zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue())));
            case 8:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) >> ((int) (zzh.m42595puWeUzyhK(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()) & 31))));
            case 9:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42595puWeUzyhK(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) >>> ((int) (zzh.m42595puWeUzyhK(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue()) & 31))));
            case 10:
                zzh.m42596zyhKqkFVOX(zzbk.BITWISE_XOR.name(), 2, list);
                return new zzah(Double.valueOf(zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42284qkFVOXoBRSAaY().doubleValue()) ^ zzh.m42599qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)).mo42284qkFVOXoBRSAaY().doubleValue())));
            default:
                return super.m42296EcrQTnpuWeUzy(str);
        }
    }
}
