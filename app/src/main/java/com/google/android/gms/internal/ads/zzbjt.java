package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
final class zzbjt extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbjv f30418EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ String f30419zyhKqkFVOX;

    public zzbjt(zzbjv zzbjvVar, String str) {
        this.f30419zyhKqkFVOX = str;
        Objects.requireNonNull(zzbjvVar);
        this.f30418EcrQTnpuWeUzy = zzbjvVar;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27685EcrQTnpuWeUzy(QueryInfo queryInfo) {
        String strM27763EcrQTnpuWeUzy = queryInfo.m27763EcrQTnpuWeUzy();
        try {
            zzbjv zzbjvVar = this.f30418EcrQTnpuWeUzy;
            zzbjvVar.m31441lCixm().m1757fZsNJMl(zzbjvVar.m31446jtfZsNJMlC(this.f30419zyhKqkFVOX, strM27763EcrQTnpuWeUzy).toString(), null);
        } catch (JSONException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error creating PACT Signal Response JSON: ", e);
        }
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27686zyhKqkFVOX(String str) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
        try {
            zzbjv zzbjvVar = this.f30418EcrQTnpuWeUzy;
            zzbjvVar.m31441lCixm().m1757fZsNJMl(zzbjvVar.m31448oBRSAaY(this.f30419zyhKqkFVOX, str).toString(), null);
        } catch (JSONException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error creating PACT Error Response JSON: ", e);
        }
    }
}
