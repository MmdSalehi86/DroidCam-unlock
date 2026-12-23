package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt extends zzai {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzr f46916VOXoBRSAa;

    public zzt(zzr zzrVar) {
        super("internal.logger");
        this.f46916VOXoBRSAa = zzrVar;
        this.f46122EcrQTnpuWeUz.put("log", new zzs(this, false, true));
        this.f46122EcrQTnpuWeUz.put("silent", new zzp(this, "silent"));
        ((zzai) this.f46122EcrQTnpuWeUz.get("silent")).mo42282jtfZsNJMlC("log", new zzs(this, true, true));
        this.f46122EcrQTnpuWeUz.put("unmonitored", new zzq(this, "unmonitored"));
        ((zzai) this.f46122EcrQTnpuWeUz.get("unmonitored")).mo42282jtfZsNJMlC("log", new zzs(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzao mo42290zyhKqkFVOX(zzg zzgVar, List list) {
        return zzao.f46136zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzr m43900oBRSAaY() {
        return this.f46916VOXoBRSAa;
    }
}
