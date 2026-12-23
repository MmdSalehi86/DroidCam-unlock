package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgto extends zzgth {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f41729hKqkFVOX;

    public zzgto(Object obj) {
        this.f41729hKqkFVOX = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgto) {
            return this.f41729hKqkFVOX.equals(((zzgto) obj).f41729hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41729hKqkFVOX.hashCode() + 1502476572;
    }

    public final String toString() {
        String string = this.f41729hKqkFVOX.toString();
        StringBuilder sb = new StringBuilder(string.length() + 13);
        sb.append("Optional.of(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgth
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzgth mo37353EcrQTnpuWeUzy(zzgta zzgtaVar) {
        Object objApply = zzgtaVar.apply(this.f41729hKqkFVOX);
        zzgtj.m37388YbLdHgwGPDjtfZsN(objApply, "the Function passed to Optional.transform() must not return null.");
        return new zzgto(objApply);
    }

    @Override // com.google.android.gms.internal.ads.zzgth
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo37354zyhKqkFVOX(Object obj) {
        return this.f41729hKqkFVOX;
    }
}
