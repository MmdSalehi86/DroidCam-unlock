package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
final class zzefh implements zzhbt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzefk f37205zyhKqkFVOX;

    public zzefh(zzefk zzefkVar) {
        Objects.requireNonNull(zzefkVar);
        this.f37205zyhKqkFVOX = zzefkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        zzfkq zzfkqVar = (zzfkq) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue()) {
            zzefk zzefkVar = this.f37205zyhKqkFVOX;
            zzfki zzfkiVar = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy;
            zzefkVar.m34716ixm().m34822ixm(zzfkiVar.f39390jtfZsNJMlC);
            zzefkVar.m34716ixm().m34827oBRSAaY(zzfkiVar.f39391qkFVOXoBRSAaY);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue()) {
            Matcher matcher = zzefk.f37208puWeUzyhK.matcher(th.getMessage());
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                zzefk zzefkVar = this.f37205zyhKqkFVOX;
                zzefkVar.m34716ixm().m34822ixm(Integer.parseInt(strGroup));
            }
        }
    }
}
