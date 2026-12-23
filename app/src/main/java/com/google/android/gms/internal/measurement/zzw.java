package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzj f46919VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Map f46920RSAaY;

    public zzw(zzj zzjVar) {
        super("require");
        this.f46920RSAaY = new HashMap();
        this.f46919VOXoBRSAa = zzjVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        zzao zzaoVar;
        zzh.m42596zyhKqkFVOX("require", 1, list);
        String strZzc = zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc();
        Map map = this.f46920RSAaY;
        if (map.containsKey(strZzc)) {
            return (zzao) map.get(strZzc);
        }
        Map map2 = this.f46919VOXoBRSAa.f46425zyhKqkFVOX;
        if (map2.containsKey(strZzc)) {
            try {
                zzaoVar = (zzao) ((Callable) map2.get(strZzc)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strZzc)));
            }
        } else {
            zzaoVar = zzao.f46136zyhKqkFVOX;
        }
        if (zzaoVar instanceof zzai) {
            this.f46920RSAaY.put(strZzc, (zzai) zzaoVar);
        }
        return zzaoVar;
    }
}
