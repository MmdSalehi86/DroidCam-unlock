package com.google.android.gms.measurement.internal;

import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzox extends zzay {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzpf f48759oBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzox(zzpf zzpfVar, zzjf zzjfVar) {
        super(zzjfVar);
        Objects.requireNonNull(zzpfVar);
        this.f48759oBRSAaY = zzpfVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzay
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo44792zyhKqkFVOX() {
        zzpf zzpfVar = this.f48759oBRSAaY;
        zzpfVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        String str = (String) zzpfVar.m45519Cixm().pollFirst();
        if (str != null) {
            zzpfVar.m45446yhKqkFVOX(zzpfVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy());
            zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            zzpf.m45439ixm(zzpfVar.mo45158oBRSAaY(), intent);
        }
        zzpfVar.m45492HgwGPDjtf();
    }
}
