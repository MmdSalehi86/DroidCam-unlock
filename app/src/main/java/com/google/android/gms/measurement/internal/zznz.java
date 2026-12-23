package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zznz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f48708EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzob f48709RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzay f48710ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f48711zyhKqkFVOX;

    public zznz(zzob zzobVar) {
        Objects.requireNonNull(zzobVar);
        this.f48709RSAaYb = zzobVar;
        this.f48710ixm = new zzny(this, zzobVar.f48345zyhKqkFVOX);
        long jMo28735EcrQTnpuWeUzy = zzobVar.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
        this.f48711zyhKqkFVOX = jMo28735EcrQTnpuWeUzy;
        this.f48708EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45378EcrQTnpuWeUzy(long j) {
        this.f48710ixm.m44790RSAaYb();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m45379RSAaYb(boolean z, boolean z2, long j) {
        zzob zzobVar = this.f48709RSAaYb;
        zzobVar.mo44836puWeUzyhK();
        zzobVar.m44865fZsNJMl();
        if (zzobVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY()) {
            zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48173zyhKqkFVOX.m45035EcrQTnpuWeUzy(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
        }
        long j2 = j - this.f48711zyhKqkFVOX;
        if (!z && j2 < 1000) {
            zzobVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.f48708EcrQTnpuWeUzy;
            this.f48708EcrQTnpuWeUzy = j;
        }
        zzib zzibVar2 = zzobVar.f48345zyhKqkFVOX;
        zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !zzibVar2.m45141sNJMlCixm().m44670OXoBRS();
        zzib zzibVar3 = zzobVar.f48345zyhKqkFVOX;
        zzpo.m45591EcrQTnpuW(zzibVar3.m45145Cixm().m45304zyhKqkFVOX(z3), bundle, true);
        if (!z2) {
            zzibVar3.m45136RSAaY().m45253ixm("auto", "_e", bundle);
        }
        this.f48711zyhKqkFVOX = j;
        zzay zzayVar = this.f48710ixm;
        zzayVar.m44790RSAaYb();
        zzayVar.m44789EcrQTnpuWeUzy(((Long) zzfx.f47962qkFVOXoB.m44837EcrQTnpuWeUzy(null)).longValue());
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45380ixm() {
        this.f48710ixm.m44790RSAaYb();
        long jMo28735EcrQTnpuWeUzy = this.f48709RSAaYb.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
        this.f48711zyhKqkFVOX = jMo28735EcrQTnpuWeUzy;
        this.f48708EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45381zyhKqkFVOX(long j) {
        this.f48709RSAaYb.mo44836puWeUzyhK();
        this.f48710ixm.m44790RSAaYb();
        this.f48711zyhKqkFVOX = j;
        this.f48708EcrQTnpuWeUzy = j;
    }
}
