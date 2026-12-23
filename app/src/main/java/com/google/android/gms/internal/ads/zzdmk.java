package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdmk implements zzimu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzind f35741EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzind f35742RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzind f35743ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f35744zyhKqkFVOX;

    public zzdmk(zzdmd zzdmdVar, zzind zzindVar, zzind zzindVar2, zzind zzindVar3, zzind zzindVar4) {
        this.f35744zyhKqkFVOX = zzindVar;
        this.f35741EcrQTnpuWeUzy = zzindVar2;
        this.f35743ixm = zzindVar3;
        this.f35742RSAaYb = zzindVar4;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzdmk m33823zyhKqkFVOX(zzdmd zzdmdVar, zzind zzindVar, zzind zzindVar2, zzind zzindVar3, zzind zzindVar4) {
        return new zzdmk(zzdmdVar, zzindVar, zzindVar2, zzindVar3, zzindVar4);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        final Context context = (Context) this.f35744zyhKqkFVOX.mo27186EcrQTnpuWeUzy();
        final VersionInfoParcel versionInfoParcelM32959zyhKqkFVOX = ((zzcoi) this.f35741EcrQTnpuWeUzy).m32959zyhKqkFVOX();
        final zzfkf zzfkfVarM33435zyhKqkFVOX = ((zzcyk) this.f35743ixm).m33435zyhKqkFVOX();
        final zzfky zzfkyVarM33588zyhKqkFVOX = ((zzdci) this.f35742RSAaYb).m33588zyhKqkFVOX();
        return new zzdkq(new zzdef() { // from class: com.google.android.gms.internal.ads.zzdmc
            @Override // com.google.android.gms.internal.ads.zzdef
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
            public final /* synthetic */ void mo33238oBRSAaY() {
                zzfky zzfkyVar = zzfkyVarM33588zyhKqkFVOX;
                JSONObject jSONObject = zzfkfVarM33435zyhKqkFVOX.f39345LdHgwGPDjtfZsNJM;
                com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27119qkFVOXoBRSAaY(context, versionInfoParcelM32959zyhKqkFVOX.f24340hKqkFVOX, jSONObject.toString(), zzfkyVar.f39459qkFVOXoBRSAaY);
            }
        }, zzcfr.f31540puWeUzyhK);
    }
}
