package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgez implements zzgfa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzifp f40668zyhKqkFVOX;

    public zzgez(zzifp zzifpVar) {
        this.f40668zyhKqkFVOX = zzifpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final /* synthetic */ Object zzc() {
        return this.f40668zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo36926EcrQTnpuWeUzy(InputStream inputStream) {
        try {
            return (zzifp) this.f40668zyhKqkFVOX.mo39621lCixm().mo39291zyhKqkFVOX(inputStream, zzido.m39543zyhKqkFVOX());
        } catch (zziet e) {
            throw new zzgew("Cannot read proto.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ void mo36927zyhKqkFVOX(Object obj, OutputStream outputStream) {
        ((zzifp) obj).mo39288qkFVOXoBRSAaY(outputStream);
    }
}
