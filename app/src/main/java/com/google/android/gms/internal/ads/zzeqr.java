package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzeqr implements zzdea {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzelv f38078EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzcfw f38079ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f38080zyhKqkFVOX;

    public zzeqr(zzequ zzequVar, zzelv zzelvVar, zzcfw zzcfwVar) {
        this.f38078EcrQTnpuWeUzy = zzelvVar;
        this.f38079ixm = zzcfwVar;
        Objects.requireNonNull(zzequVar);
        this.f38080zyhKqkFVOX = false;
    }

    @Override // com.google.android.gms.internal.ads.zzdea
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo33627EcrQTnpuWeUzy(int i) {
        if (this.f38080zyhKqkFVOX) {
            return;
        }
        this.f38080zyhKqkFVOX = true;
        m35056RSAaYb(new com.google.android.gms.ads.internal.client.zze(i, zzequ.m35058oBRSAaY(this.f38078EcrQTnpuWeUzy.f37590zyhKqkFVOX, i), "undefined", null, null));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m35056RSAaYb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        int i = 1;
        if (true == ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29684oBRSAa)).booleanValue()) {
            i = 3;
        }
        this.f38079ixm.m32325ixm(new zzelw(i, zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdea
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public final synchronized void mo33628kFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (this.f38080zyhKqkFVOX) {
            return;
        }
        this.f38080zyhKqkFVOX = true;
        m35056RSAaYb(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdea
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo33629ixm(int i, String str) {
        try {
            if (this.f38080zyhKqkFVOX) {
                return;
            }
            this.f38080zyhKqkFVOX = true;
            if (str == null) {
                str = zzequ.m35058oBRSAaY(this.f38078EcrQTnpuWeUzy.f37590zyhKqkFVOX, i);
            }
            m35056RSAaYb(new com.google.android.gms.ads.internal.client.zze(i, str, "undefined", null, null));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdea
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized void mo33630zyhKqkFVOX() {
        this.f38079ixm.m32324EcrQTnpuWeUzy(null);
    }
}
