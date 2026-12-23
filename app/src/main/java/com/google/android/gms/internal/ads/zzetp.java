package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzetp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzetc f38284EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdcu f38285ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdqd f38286zyhKqkFVOX;

    public zzetp(zzdqd zzdqdVar, zzdzl zzdzlVar) {
        this.f38286zyhKqkFVOX = zzdqdVar;
        final zzetc zzetcVar = new zzetc(zzdzlVar);
        this.f38284EcrQTnpuWeUzy = zzetcVar;
        final zzbsk zzbskVarM34095oBRSAaY = zzdqdVar.m34095oBRSAaY();
        this.f38285ixm = new zzdcu() { // from class: com.google.android.gms.internal.ads.zzeto
            @Override // com.google.android.gms.internal.ads.zzdcu
            /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
            public final /* synthetic */ void mo33219EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zze zzeVar) {
                zzetcVar.mo33219EcrQTnpuWeU(zzeVar);
                zzbsk zzbskVar = zzbskVarM34095oBRSAaY;
                if (zzbskVar != null) {
                    try {
                        zzbskVar.mo31703AaYbLdHgwGPDjtfZ(zzeVar);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
                    }
                }
                if (zzbskVar != null) {
                    try {
                        zzbskVar.mo31702EcrQTnpuWeUz(zzeVar.f24039hKqkFVOX);
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e2);
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdnx m35209EcrQTnpuWeUzy() {
        return new zzdnx(this.f38286zyhKqkFVOX, this.f38284EcrQTnpuWeUzy.m35193qkFVOXoBRSAaY());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdef m35210RSAaYb() {
        return this.f38284EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzetc m35211ixm() {
        return this.f38284EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35212zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        this.f38284EcrQTnpuWeUzy.m35192YbLdHgwGPDjtfZsN(zzbhVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdcu m35213oBRSAaY() {
        return this.f38285ixm;
    }
}
