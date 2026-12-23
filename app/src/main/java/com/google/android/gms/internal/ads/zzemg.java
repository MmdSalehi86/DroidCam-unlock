package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzemg implements zzdno {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfkf f37635EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzelv f37636zyhKqkFVOX;

    public zzemg(zzemh zzemhVar, zzelv zzelvVar, zzfkf zzfkfVar) {
        this.f37636zyhKqkFVOX = zzelvVar;
        this.f37635EcrQTnpuWeUzy = zzfkfVar;
        Objects.requireNonNull(zzemhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdno
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzfkf mo33853EcrQTnpuWeUzy() {
        return this.f37635EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzdno
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33854zyhKqkFVOX(boolean z, Context context, zzdde zzddeVar) throws zzdnn {
        try {
            zzflw zzflwVar = (zzflw) this.f37636zyhKqkFVOX.f37588EcrQTnpuWeUzy;
            zzflwVar.m35781AaYbLdHgwGPDjtfZ(z);
            zzflwVar.m35767zyhKqkFVO(context);
        } catch (zzflf e) {
            throw new zzdnn(e.getCause());
        }
    }
}
