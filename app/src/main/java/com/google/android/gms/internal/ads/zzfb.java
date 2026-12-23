package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f38723EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f38724RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f38725ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f38726zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzfc f38727oBRSAaY;

    public zzfb(zzfc zzfcVar, int i) {
        Objects.requireNonNull(zzfcVar);
        this.f38727oBRSAaY = zzfcVar;
        this.f38726zyhKqkFVOX = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m35367zyhKqkFVOX() {
        zzfc zzfcVar = this.f38727oBRSAaY;
        int iMo30717YbLdHgwGPDjtfZsN = zzfcVar.m35386RSAaYb().mo30717YbLdHgwGPDjtfZsN();
        if (!zzfcVar.m35386RSAaYb().mo30701fZsNJMl() || zzfcVar.m35386RSAaYb().mo30720jtfZsNJMlC() == 1 || zzfcVar.m35386RSAaYb().mo30720jtfZsNJMlC() == 4 || iMo30717YbLdHgwGPDjtfZsN == 0 || iMo30717YbLdHgwGPDjtfZsN == 1) {
            if (this.f38725ixm) {
                zzfcVar.m35390qkFVOXoBRSAaY().mo34402OXoBRS(4);
            }
            this.f38725ixm = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f38725ixm && this.f38723EcrQTnpuWeUzy == iMo30717YbLdHgwGPDjtfZsN) {
            long j = jElapsedRealtime - this.f38724RSAaYb;
            int i = this.f38726zyhKqkFVOX;
            if (j >= i) {
                zzfcVar.m35391oBRSAaY().mo35258lCixm(new zzfd(4, i));
                return;
            }
            return;
        }
        this.f38725ixm = true;
        this.f38724RSAaYb = jElapsedRealtime;
        this.f38723EcrQTnpuWeUzy = iMo30717YbLdHgwGPDjtfZsN;
        zzfcVar.m35390qkFVOXoBRSAaY().mo34402OXoBRS(4);
        zzfcVar.m35390qkFVOXoBRSAaY().mo34406ixm(4, this.f38726zyhKqkFVOX);
    }
}
