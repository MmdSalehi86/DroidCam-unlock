package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcez extends com.google.android.gms.ads.internal.util.zzb {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzcfd f31473ixm;

    public zzcez(zzcfd zzcfdVar) {
        Objects.requireNonNull(zzcfdVar);
        this.f31473ixm = zzcfdVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo26929zyhKqkFVOX() {
        zzcfd zzcfdVar = this.f31473ixm;
        zzbit zzbitVar = new zzbit(zzcfdVar.m32281LdHgwGPDjtfZsNJM(), zzcfdVar.m32279zyhKqkFVOX().f24340hKqkFVOX);
        synchronized (zzcfdVar.m32269RSAaY()) {
            try {
                com.google.android.gms.ads.internal.zzt.m27418zyhKqkFVOX();
                zzbiw.m31399zyhKqkFVOX(zzcfdVar.m32262EcrQTnpuWeUzy(), zzbitVar);
            } catch (IllegalArgumentException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot config CSI reporter.", e);
            }
        }
    }
}
