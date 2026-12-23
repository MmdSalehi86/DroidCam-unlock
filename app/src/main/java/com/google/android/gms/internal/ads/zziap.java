package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zziap implements zzheg {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final byte[] f43211oBRSAaY = {0};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f43212EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43213RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43214ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhqd f43215zyhKqkFVOX;

    public zziap(zzhob zzhobVar) {
        this.f43215zyhKqkFVOX = zziam.m39160EcrQTnpuWeUzy(zzhqb.m38403ixm(zzhqc.m38405EcrQTnpuWeUzy(zzhobVar.m38345jtfZsNJMlC().m38358ixm()), zzhobVar.m38346oBRSAaY()));
        this.f43212EcrQTnpuWeUzy = zzhobVar.m38345jtfZsNJMlC().m38357RSAaYb();
        this.f43214ixm = zzhobVar.mo38344ixm().m39183ixm();
        if (zzhobVar.m38345jtfZsNJMlC().m38359jtfZsNJMlC().equals(zzhoh.f42662RSAaYb)) {
            this.f43213RSAaYb = Arrays.copyOf(f43211oBRSAaY, 1);
        } else {
            this.f43213RSAaYb = new byte[0];
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzheg m39164EcrQTnpuWeUzy(zzhom zzhomVar) {
        return new zziap(zzhomVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzheg m39165zyhKqkFVOX(zzhob zzhobVar) {
        return new zziap(zzhobVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] m39166ixm(byte[] bArr) {
        byte[] bArr2 = this.f43213RSAaYb;
        return bArr2.length > 0 ? zzhzl.m39129zyhKqkFVOX(this.f43214ixm, this.f43215zyhKqkFVOX.mo38407zyhKqkFVOX(zzhzl.m39129zyhKqkFVOX(bArr, bArr2), this.f43212EcrQTnpuWeUzy)) : zzhzl.m39129zyhKqkFVOX(this.f43214ixm, this.f43215zyhKqkFVOX.mo38407zyhKqkFVOX(bArr, this.f43212EcrQTnpuWeUzy));
    }

    public zziap(zzhom zzhomVar) {
        String strValueOf = String.valueOf(zzhomVar.m38367jtfZsNJMlC().m38379qkFVOXoBRSAaY());
        this.f43215zyhKqkFVOX = new zziao("HMAC".concat(strValueOf), new SecretKeySpec(zzhomVar.m38368oBRSAaY().m39189ixm(zzhdo.m37865zyhKqkFVOX()), "HMAC"));
        this.f43212EcrQTnpuWeUzy = zzhomVar.m38367jtfZsNJMlC().m38376RSAaYb();
        this.f43214ixm = zzhomVar.mo38344ixm().m39183ixm();
        if (zzhomVar.m38367jtfZsNJMlC().m38378jtfZsNJMlC().equals(zzhou.f42698RSAaYb)) {
            this.f43213RSAaYb = Arrays.copyOf(f43211oBRSAaY, 1);
        } else {
            this.f43213RSAaYb = new byte[0];
        }
    }

    public zziap(zzhqd zzhqdVar, int i) {
        this.f43215zyhKqkFVOX = zzhqdVar;
        this.f43212EcrQTnpuWeUzy = i;
        this.f43214ixm = new byte[0];
        this.f43213RSAaYb = new byte[0];
        zzhqdVar.mo38407zyhKqkFVOX(new byte[0], i);
    }
}
