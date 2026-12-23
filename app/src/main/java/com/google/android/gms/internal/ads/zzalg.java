package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzalg implements zzald {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27285EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzet f27286ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f27287zyhKqkFVOX;

    public zzalg(zzfy zzfyVar, zzv zzvVar) {
        zzet zzetVar = zzfyVar.f40234EcrQTnpuWeUzy;
        this.f27286ixm = zzetVar;
        zzetVar.m35156ZsNJMlCixm(12);
        int iM35170puWeUzyhK = zzetVar.m35170puWeUzyhK();
        if ("audio/raw".equals(zzvVar.f44838EcrQTnpuWeU)) {
            int iM35711qkFVOXoBRSAaY = zzfl.m35711qkFVOXoBRSAaY(zzvVar.f44844XoBRSAaYbLdHgw) * zzvVar.f44841EcrQTnpuWeU;
            if (iM35170puWeUzyhK % iM35711qkFVOXoBRSAaY != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(iM35711qkFVOXoBRSAaY).length() + 66 + String.valueOf(iM35170puWeUzyhK).length());
                sb.append("Audio sample size mismatch. stsd sample size: ");
                sb.append(iM35711qkFVOXoBRSAaY);
                sb.append(", stsz sample size: ");
                sb.append(iM35170puWeUzyhK);
                zzeg.m34738ixm("BoxParsers", sb.toString());
                iM35170puWeUzyhK = iM35711qkFVOXoBRSAaY;
            }
        }
        this.f27287zyhKqkFVOX = iM35170puWeUzyhK == 0 ? -1 : iM35170puWeUzyhK;
        this.f27285EcrQTnpuWeUzy = zzetVar.m35170puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final int zzc() {
        int i = this.f27287zyhKqkFVOX;
        return i == -1 ? this.f27286ixm.m35170puWeUzyhK() : i;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo29611EcrQTnpuWeUzy() {
        return this.f27287zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo29612zyhKqkFVOX() {
        return this.f27285EcrQTnpuWeUzy;
    }
}
