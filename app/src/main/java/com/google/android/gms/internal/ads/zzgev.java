package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgev implements zzgfa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f40664zyhKqkFVOX;

    public zzgev(byte[] bArr) {
        this.f40664zyhKqkFVOX = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final /* synthetic */ Object zzc() {
        return this.f40664zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ Object mo36926EcrQTnpuWeUzy(InputStream inputStream) {
        try {
            return zzgzm.m37673zyhKqkFVOX(inputStream);
        } catch (IOException e) {
            throw new zzgew("Cannot read bytes.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void mo36927zyhKqkFVOX(Object obj, OutputStream outputStream) throws IOException {
        outputStream.write((byte[]) obj);
    }
}
