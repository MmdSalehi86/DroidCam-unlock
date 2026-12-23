package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class OptionalPendingResultImpl<R extends Result> extends OptionalPendingResult<R> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final BasePendingResult f25318zyhKqkFVOX;

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27971EcrQTnpuWeUzy(PendingResult.StatusListener statusListener) {
        this.f25318zyhKqkFVOX.mo27971EcrQTnpuWeUzy(statusListener);
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27924RSAaYb() {
        this.f25318zyhKqkFVOX.mo27924RSAaYb();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Result mo27972ixm(long j, TimeUnit timeUnit) {
        return this.f25318zyhKqkFVOX.mo27972ixm(j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27973oBRSAaY(ResultCallback resultCallback) {
        this.f25318zyhKqkFVOX.mo27973oBRSAaY(resultCallback);
    }
}
