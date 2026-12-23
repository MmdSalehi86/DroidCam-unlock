package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfzj extends zzfzp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f40293EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f40294RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f40295ixm;

    public /* synthetic */ zzfzj(String str, boolean z, int i, zzfzh zzfzhVar, int i2, byte[] bArr) {
        this.f40293EcrQTnpuWeUzy = str;
        this.f40295ixm = i;
        this.f40294RSAaYb = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfzp) {
            zzfzp zzfzpVar = (zzfzp) obj;
            if (this.f40293EcrQTnpuWeUzy.equals(zzfzpVar.mo36615zyhKqkFVOX())) {
                zzfzpVar.mo36612EcrQTnpuWeUzy();
                int i = this.f40295ixm;
                int iMo36613RSAaYb = zzfzpVar.mo36613RSAaYb();
                if (i == 0) {
                    throw null;
                }
                if (i == iMo36613RSAaYb) {
                    zzfzpVar.mo36614ixm();
                    int i2 = this.f40294RSAaYb;
                    int iMo36616oBRSAaY = zzfzpVar.mo36616oBRSAaY();
                    if (i2 == 0) {
                        throw null;
                    }
                    if (iMo36616oBRSAaY == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f40293EcrQTnpuWeUzy.hashCode() ^ 1000003;
        int i = this.f40295ixm;
        if (i == 0) {
            throw null;
        }
        int i2 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i;
        if (this.f40294RSAaYb != 0) {
            return (i2 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i = this.f40295ixm;
        if (i == 1) {
            str = "ALL_CHECKS";
        } else if (i == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i != 3) {
            str = i != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.f40294RSAaYb == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f40293EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 52 + str2.length() + 1);
        sb.append("FileComplianceOptions{fileOwner=");
        sb.append(str3);
        sb.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb.append(str);
        sb.append(", multipleProductIdGroupsResolver=null, filePurpose=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo36612EcrQTnpuWeUzy() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo36613RSAaYb() {
        return this.f40295ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfzh mo36614ixm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String mo36615zyhKqkFVOX() {
        return this.f40293EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int mo36616oBRSAaY() {
        return this.f40294RSAaYb;
    }
}
