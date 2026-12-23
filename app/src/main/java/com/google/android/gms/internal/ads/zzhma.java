package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhma extends zzheh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhnn f42571zyhKqkFVOX;

    public zzhma(zzhnn zzhnnVar) {
        this.f42571zyhKqkFVOX = zzhnnVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhma)) {
            return false;
        }
        zzhnn zzhnnVar = ((zzhma) obj).f42571zyhKqkFVOX;
        zzhnn zzhnnVar2 = this.f42571zyhKqkFVOX;
        return zzhnnVar2.m38310ixm().m38683Cixm().equals(zzhnnVar.m38310ixm().m38683Cixm()) && zzhnnVar2.m38310ixm().m38684SAaYbLdH().equals(zzhnnVar.m38310ixm().m38684SAaYbLdH()) && zzhnnVar2.m38310ixm().m38685zyhK().equals(zzhnnVar.m38310ixm().m38685zyhK());
    }

    public final int hashCode() {
        zzhnn zzhnnVar = this.f42571zyhKqkFVOX;
        return Objects.hash(zzhnnVar.m38310ixm(), zzhnnVar.mo38303RSAaYb());
    }

    public final String toString() {
        String str;
        zzhnn zzhnnVar = this.f42571zyhKqkFVOX;
        String strM38684SAaYbLdH = zzhnnVar.m38310ixm().m38684SAaYbLdH();
        int iOrdinal = zzhnnVar.m38310ixm().m38683Cixm().ordinal();
        if (iOrdinal == 1) {
            str = "TINK";
        } else if (iOrdinal == 2) {
            str = "LEGACY";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        return String.format("(typeUrl=%s, outputPrefixType=%s)", strM38684SAaYbLdH, str);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhnn m38241EcrQTnpuWeUzy() {
        return this.f42571zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzheh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37920zyhKqkFVOX() {
        return this.f42571zyhKqkFVOX.m38310ixm().m38683Cixm() != zzhtm.RAW;
    }
}
