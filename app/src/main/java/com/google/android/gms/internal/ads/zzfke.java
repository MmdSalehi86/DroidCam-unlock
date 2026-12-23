package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfke {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdzl f39279EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Clock f39282zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f39281ixm = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile int f39283oBRSAaY = 1;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile long f39280RSAaYb = 0;

    public zzfke(Clock clock, zzdzl zzdzlVar) {
        this.f39282zyhKqkFVOX = clock;
        this.f39279EcrQTnpuWeUzy = zzdzlVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m35595EcrQTnpuWeUzy() {
        boolean z;
        synchronized (this.f39281ixm) {
            m35600oBRSAaY();
            z = this.f39283oBRSAaY == 2;
        }
        return z;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m35596RSAaYb() {
        m35599jtfZsNJMlC(2, 3);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m35597ixm() {
        boolean z;
        synchronized (this.f39281ixm) {
            m35600oBRSAaY();
            z = this.f39283oBRSAaY == 3;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35598zyhKqkFVOX(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30179kFVOXoBRSAa)).booleanValue()) {
            zzdzk zzdzkVarM34439zyhKqkFVOX = this.f39279EcrQTnpuWeUzy.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "mbs_state");
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("mbs_state", true != z ? "0" : "1");
            zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
        }
        if (z) {
            m35599jtfZsNJMlC(1, 2);
        } else {
            m35599jtfZsNJMlC(2, 1);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m35599jtfZsNJMlC(int i, int i2) {
        m35600oBRSAaY();
        Object obj = this.f39281ixm;
        long jMo28736zyhKqkFVOX = this.f39282zyhKqkFVOX.mo28736zyhKqkFVOX();
        synchronized (obj) {
            try {
                if (this.f39283oBRSAaY != i) {
                    return;
                }
                this.f39283oBRSAaY = i2;
                if (this.f39283oBRSAaY == 3) {
                    this.f39280RSAaYb = jMo28736zyhKqkFVOX;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m35600oBRSAaY() {
        long jMo28736zyhKqkFVOX = this.f39282zyhKqkFVOX.mo28736zyhKqkFVOX();
        synchronized (this.f39281ixm) {
            try {
                if (this.f39283oBRSAaY == 3) {
                    if (this.f39280RSAaYb + ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29840x8c2bc7ca)).longValue() <= jMo28736zyhKqkFVOX) {
                        this.f39283oBRSAaY = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
