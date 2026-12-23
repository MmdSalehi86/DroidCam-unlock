package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhlz extends zzhdq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhnm f42564zyhKqkFVOX;

    public zzhlz(zzhnm zzhnmVar, zzhel zzhelVar) {
        m38238oBRSAaY(zzhnmVar, zzhelVar);
        this.f42564zyhKqkFVOX = zzhnmVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m38238oBRSAaY(zzhnm zzhnmVar, zzhel zzhelVar) {
        int i = zzhlx.f42560EcrQTnpuWeUzy[zzhnmVar.m38304ixm().ordinal()];
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42564zyhKqkFVOX.m38305jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zziaz m38239RSAaYb() throws GeneralSecurityException {
        zzhnm zzhnmVar = this.f42564zyhKqkFVOX;
        if (zzhnmVar.m38307oBRSAaY().equals(zzhtm.RAW)) {
            return zziaz.m39181zyhKqkFVOX(new byte[0]);
        }
        if (zzhnmVar.m38307oBRSAaY().equals(zzhtm.TINK)) {
            return zzhms.m38274EcrQTnpuWeUzy(zzhnmVar.m38305jtfZsNJMlC().intValue());
        }
        if (zzhnmVar.m38307oBRSAaY().equals(zzhtm.LEGACY) || zzhnmVar.m38307oBRSAaY().equals(zzhtm.CRUNCHY)) {
            return zzhms.m38275zyhKqkFVOX(zzhnmVar.m38305jtfZsNJMlC().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhnm m38240ixm(zzhel zzhelVar) {
        zzhnm zzhnmVar = this.f42564zyhKqkFVOX;
        m38238oBRSAaY(zzhnmVar, zzhelVar);
        return zzhnmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzheh mo37869zyhKqkFVOX() {
        zzhnm zzhnmVar = this.f42564zyhKqkFVOX;
        return new zzhly(zzhnmVar.m38306qkFVOXoBRSAaY(), zzhnmVar.m38307oBRSAaY(), null);
    }
}
