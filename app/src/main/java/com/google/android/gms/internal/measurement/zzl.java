package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl extends zzal {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzab f46531EcrQTnpuWeUz;

    public zzl(zzab zzabVar) {
        this.f46531EcrQTnpuWeUz = zzabVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.zzal, com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final zzao mo42268DjtfZs(String str, zzg zzgVar, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    zzh.m42596zyhKqkFVOX("getEventName", 0, list);
                    return new zzas(this.f46531EcrQTnpuWeUz.m42264ixm().m42255EcrQTnpuWeUzy());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    zzh.m42596zyhKqkFVOX("getTimestamp", 0, list);
                    return new zzah(Double.valueOf(this.f46531EcrQTnpuWeUz.m42264ixm().m42258zyhKqkFVOX()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    zzh.m42596zyhKqkFVOX("getParamValue", 1, list);
                    return zzi.m42798zyhKqkFVOX(this.f46531EcrQTnpuWeUz.m42264ixm().m42261oBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    zzh.m42596zyhKqkFVOX("getParams", 0, list);
                    Map mapM42259jtfZsNJMlC = this.f46531EcrQTnpuWeUz.m42264ixm().m42259jtfZsNJMlC();
                    zzal zzalVar = new zzal();
                    for (String str2 : mapM42259jtfZsNJMlC.keySet()) {
                        zzalVar.mo42282jtfZsNJMlC(str2, zzi.m42798zyhKqkFVOX(mapM42259jtfZsNJMlC.get(str2)));
                    }
                    return zzalVar;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    zzh.m42596zyhKqkFVOX("setParamValue", 2, list);
                    String strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc();
                    zzao zzaoVarM42492zyhKqkFVOX = zzgVar.m42492zyhKqkFVOX((zzao) list.get(1));
                    this.f46531EcrQTnpuWeUz.m42264ixm().m42256RSAaYb(strZzc, zzh.m42592fZsNJMl(zzaoVarM42492zyhKqkFVOX));
                    return zzaoVarM42492zyhKqkFVOX;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    zzh.m42596zyhKqkFVOX("setEventName", 1, list);
                    zzao zzaoVarM42492zyhKqkFVOX2 = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0));
                    if (zzao.f46136zyhKqkFVOX.equals(zzaoVarM42492zyhKqkFVOX2) || zzao.f46135OXoBRSAaYbL.equals(zzaoVarM42492zyhKqkFVOX2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f46531EcrQTnpuWeUz.m42264ixm().m42257ixm(zzaoVarM42492zyhKqkFVOX2.zzc());
                    return new zzas(zzaoVarM42492zyhKqkFVOX2.zzc());
                }
                break;
        }
        return super.mo42268DjtfZs(str, zzgVar, list);
    }
}
