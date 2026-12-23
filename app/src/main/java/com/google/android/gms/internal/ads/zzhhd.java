package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhhd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f42319EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzheu f42320RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzhhe f42321ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhhf f42322zyhKqkFVOX;

    private zzhhd() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhhd m38038EcrQTnpuWeUzy(String str) {
        this.f42319EcrQTnpuWeUzy = str;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhhd m38039RSAaYb(zzheu zzheuVar) {
        this.f42320RSAaYb = zzheuVar;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhhd m38040ixm(zzhhe zzhheVar) {
        this.f42321ixm = zzhheVar;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhhd m38041zyhKqkFVOX(zzhhf zzhhfVar) {
        this.f42322zyhKqkFVOX = zzhhfVar;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhhg m38042oBRSAaY() throws GeneralSecurityException {
        if (this.f42322zyhKqkFVOX == null) {
            this.f42322zyhKqkFVOX = zzhhf.f42331ixm;
        }
        if (this.f42319EcrQTnpuWeUzy == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        zzhhe zzhheVar = this.f42321ixm;
        if (zzhheVar == null) {
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        }
        zzheu zzheuVar = this.f42320RSAaYb;
        if (zzheuVar == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        if (zzheuVar.mo37920zyhKqkFVOX()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((zzhheVar.equals(zzhhe.f42323EcrQTnpuWeUzy) && (zzheuVar instanceof zzhfx)) || ((zzhheVar.equals(zzhhe.f42324RSAaYb) && (zzheuVar instanceof zzhgm)) || ((zzhheVar.equals(zzhhe.f42325ixm) && (zzheuVar instanceof zzhii)) || ((zzhheVar.equals(zzhhe.f42328oBRSAaY) && (zzheuVar instanceof zzhfg)) || ((zzhheVar.equals(zzhhe.f42326jtfZsNJMlC) && (zzheuVar instanceof zzhfo)) || (zzhheVar.equals(zzhhe.f42327qkFVOXoBRSAaY) && (zzheuVar instanceof zzhgg))))))) {
            return new zzhhg(this.f42322zyhKqkFVOX, this.f42319EcrQTnpuWeUzy, this.f42321ixm, this.f42320RSAaYb, null);
        }
        String string = this.f42321ixm.toString();
        String strValueOf = String.valueOf(this.f42320RSAaYb);
        StringBuilder sb = new StringBuilder(string.length() + 67 + strValueOf.length() + 1);
        sb.append("Cannot use parsing strategy ");
        sb.append(string);
        sb.append(" when new keys are picked according to ");
        sb.append(strValueOf);
        sb.append(".");
        throw new GeneralSecurityException(sb.toString());
    }

    public /* synthetic */ zzhhd(byte[] bArr) {
    }
}
