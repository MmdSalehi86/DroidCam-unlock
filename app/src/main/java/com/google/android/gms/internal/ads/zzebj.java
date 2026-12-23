package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzebj implements zzeau {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeay f36898EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfjw f36899ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f36900zyhKqkFVOX;

    public zzebj(long j, Context context, zzeay zzeayVar, zzcnj zzcnjVar, String str) {
        this.f36900zyhKqkFVOX = j;
        this.f36898EcrQTnpuWeUzy = zzeayVar;
        zzfjy zzfjyVarMo32899hKqkFVOX = zzcnjVar.mo32899hKqkFVOX();
        zzfjyVarMo32899hKqkFVOX.mo33094qkFVOXoBRSAaY(context);
        zzfjyVarMo32899hKqkFVOX.mo33093xm(str);
        this.f36899ixm = zzfjyVarMo32899hKqkFVOX.mo33092zyhKqkFVOX().mo33095EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzeau
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzeau
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo34499EcrQTnpuWeUzy() {
        try {
            zzfjw zzfjwVar = this.f36899ixm;
            zzfjwVar.mo26866vIEcr(new zzebi(this));
            zzfjwVar.mo26856lCixm(ObjectWrapper.m28858xa7fb02d5(null));
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzeay m34534RSAaYb() {
        return this.f36898EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ long m34535ixm() {
        return this.f36900zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzeau
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34500zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            this.f36899ixm.mo26855YbLdHgwGPDjtfZ(zzmVar, new zzebh(this));
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
