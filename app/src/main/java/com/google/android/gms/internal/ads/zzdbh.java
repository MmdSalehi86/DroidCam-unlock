package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdbh implements zzimu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzind f35331EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzind f35332ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f35333zyhKqkFVOX;

    public zzdbh(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        this.f35333zyhKqkFVOX = zzindVar;
        this.f35331EcrQTnpuWeUzy = zzindVar2;
        this.f35332ixm = zzindVar3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzdbh m33530zyhKqkFVOX(zzind zzindVar, zzind zzindVar2, zzind zzindVar3) {
        return new zzdbh(zzindVar, zzindVar2, zzindVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        final Context context = (Context) this.f35333zyhKqkFVOX.mo27186EcrQTnpuWeUzy();
        final VersionInfoParcel versionInfoParcelM32959zyhKqkFVOX = ((zzcoi) this.f35331EcrQTnpuWeUzy).m32959zyhKqkFVOX();
        final zzfky zzfkyVarM33588zyhKqkFVOX = ((zzdci) this.f35332ixm).m33588zyhKqkFVOX();
        return new zzgta() { // from class: com.google.android.gms.internal.ads.zzdbg
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                zzfkf zzfkfVar = (zzfkf) obj;
                com.google.android.gms.ads.internal.util.zzat zzatVar = new com.google.android.gms.ads.internal.util.zzat(context);
                zzatVar.m27104oBRSAaY(zzfkfVar.f39311RSAaY);
                zzatVar.m27100jtfZsNJMlC(zzfkfVar.f39345LdHgwGPDjtfZsNJM.toString());
                zzatVar.m27087RSAaYb(versionInfoParcelM32959zyhKqkFVOX.f24340hKqkFVOX);
                zzatVar.m27095ixm(zzfkyVarM33588zyhKqkFVOX.f39459qkFVOXoBRSAaY);
                return zzatVar;
            }
        };
    }
}
