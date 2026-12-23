package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzjt extends zzay {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzli f48385oBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzjt(zzli zzliVar, zzjf zzjfVar) {
        super(zzjfVar);
        Objects.requireNonNull(zzliVar);
        this.f48385oBRSAaY = zzliVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzay
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo44792zyhKqkFVOX() {
        final zzli zzliVarM45136RSAaY = this.f48385oBRSAaY.f48345zyhKqkFVOX.m45136RSAaY();
        Objects.requireNonNull(zzliVarM45136RSAaY);
        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjs
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzliVarM45136RSAaY.m45259sNJMlC();
            }
        }).start();
    }
}
