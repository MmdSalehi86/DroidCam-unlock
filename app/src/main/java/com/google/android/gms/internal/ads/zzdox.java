package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdox implements zzimu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f35907zyhKqkFVOX;

    public zzdox(zzind zzindVar, zzind zzindVar2) {
        this.f35907zyhKqkFVOX = zzindVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzdox m33932zyhKqkFVOX(zzind zzindVar, zzind zzindVar2) {
        return new zzdox(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        VersionInfoParcel versionInfoParcelM32959zyhKqkFVOX = ((zzcoi) this.f35907zyhKqkFVOX).m32959zyhKqkFVOX();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        return new zzben(UUID.randomUUID().toString(), versionInfoParcelM32959zyhKqkFVOX, "native", new JSONObject(), false, true);
    }
}
