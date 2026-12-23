package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbts implements zzcga {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbtt f30900zyhKqkFVOX;

    public zzbts(zzbtt zzbttVar) {
        Objects.requireNonNull(zzbttVar);
        this.f30900zyhKqkFVOX = zzbttVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcga
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo31728RSAaYb(Object obj) {
        final zzbsp zzbspVar = (zzbsp) obj;
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbtr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("maybeDestroy > Destroying engine.");
                zzbsp zzbspVar2 = zzbspVar;
                zzbspVar2.mo31727oBRSAaY("/result", zzbpp.f30735RSAaYbLdHgwGP);
                zzbspVar2.mo31715puWeUzyhK();
            }
        });
    }
}
