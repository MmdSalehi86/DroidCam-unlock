package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zznx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzob f48705EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zznw f48706zyhKqkFVOX;

    public zznx(zzob zzobVar) {
        Objects.requireNonNull(zzobVar);
        this.f48705EcrQTnpuWeUzy = zzobVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45376EcrQTnpuWeUzy(long j) {
        zzob zzobVar = this.f48705EcrQTnpuWeUzy;
        this.f48706zyhKqkFVOX = new zznw(this, zzobVar.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), j);
        zzobVar.m45389ixm().postDelayed(this.f48706zyhKqkFVOX, 2000L);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45377zyhKqkFVOX() {
        zzob zzobVar = this.f48705EcrQTnpuWeUzy;
        zzobVar.mo44836puWeUzyhK();
        zznw zznwVar = this.f48706zyhKqkFVOX;
        if (zznwVar != null) {
            zzobVar.m45389ixm().removeCallbacks(zznwVar);
        }
        zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48162ixm.m45031EcrQTnpuWeUzy(false);
        zzobVar.m45388RSAaYbLdHgwGP(false);
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47948RSAaYbLdHgwGPDjt)) {
            zzib zzibVar2 = zzobVar.f48345zyhKqkFVOX;
            if (zzibVar2.m45136RSAaY().m45249HgwGPDjtf()) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Retrying trigger URI registration in foreground");
                zzibVar2.m45136RSAaY().m45218yhKqkFVOXoB();
            }
        }
    }
}
