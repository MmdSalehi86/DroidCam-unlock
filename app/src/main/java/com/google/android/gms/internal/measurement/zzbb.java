package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbb extends zzav {
    public zzbb() {
        this.f46144zyhKqkFVOX.add(zzbk.AND);
        this.f46144zyhKqkFVOX.add(zzbk.NOT);
        this.f46144zyhKqkFVOX.add(zzbk.OR);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42295zyhKqkFVOX(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.m42600oBRSAaY(str).ordinal();
        if (iOrdinal == 1) {
            zzh.m42596zyhKqkFVOX(zzbk.AND.name(), 2, list);
            zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
            return zzaoVarM42492zyhKqkFVOX.mo42278ixm().booleanValue() ? zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)) : zzaoVarM42492zyhKqkFVOX;
        }
        if (iOrdinal == 47) {
            zzh.m42596zyhKqkFVOX(zzbk.NOT.name(), 1, list);
            return new zzaf(Boolean.valueOf(!zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).mo42278ixm().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.m42296EcrQTnpuWeUzy(str);
        }
        zzh.m42596zyhKqkFVOX(zzbk.OR.name(), 2, list);
        zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
        return !zzaoVarM42492zyhKqkFVOX2.mo42278ixm().booleanValue() ? zzgVar.m42492zyhKqkFVOX((zzao) list.get(1)) : zzaoVarM42492zyhKqkFVOX2;
    }
}
