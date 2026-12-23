package com.google.android.gms.common.api.internal;

import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class zabb implements ResultCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ boolean f25415EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zabe f25416RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ GoogleApiClient f25417ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ StatusPendingResult f25418zyhKqkFVOX;

    public zabb(zabe zabeVar, StatusPendingResult statusPendingResult, boolean z, GoogleApiClient googleApiClient) {
        this.f25416RSAaYb = zabeVar;
        this.f25418zyhKqkFVOX = statusPendingResult;
        this.f25415EcrQTnpuWeUzy = z;
        this.f25417ixm = googleApiClient;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo27979zyhKqkFVOX(Result result) {
        Status status = (Status) result;
        Storage.m27812zyhKqkFVOX(this.f25416RSAaYb.f25438jtfZsNJMlC).m27817oBRSAaY();
        if (status.m27989sNJMlC() && this.f25416RSAaYb.m28202zyhKq()) {
            zabe zabeVar = this.f25416RSAaYb;
            zabeVar.mo27965oBRSAaY();
            zabeVar.mo27958RSAaYb();
        }
        this.f25418zyhKqkFVOX.m28012fZsNJMl(status);
        if (this.f25415EcrQTnpuWeUzy) {
            this.f25417ixm.mo27965oBRSAaY();
        }
    }
}
