package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzeqj implements zzdno {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfkf f38060EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzelv f38061zyhKqkFVOX;

    public zzeqj(zzeql zzeqlVar, zzelv zzelvVar, zzfkf zzfkfVar) {
        this.f38061zyhKqkFVOX = zzelvVar;
        this.f38060EcrQTnpuWeUzy = zzfkfVar;
        Objects.requireNonNull(zzeqlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdno
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzfkf mo33853EcrQTnpuWeUzy() {
        return this.f38060EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzdno
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33854zyhKqkFVOX(boolean z, Context context, zzdde zzddeVar) throws zzdnn {
        try {
            zzflw zzflwVar = (zzflw) this.f38061zyhKqkFVOX.f37588EcrQTnpuWeUzy;
            zzflwVar.m35781AaYbLdHgwGPDjtfZ(z);
            zzflwVar.m35785OXoBRSAaYbL();
        } catch (zzflf e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot show rewarded video.", e);
            throw new zzdnn(e.getCause());
        }
    }
}
