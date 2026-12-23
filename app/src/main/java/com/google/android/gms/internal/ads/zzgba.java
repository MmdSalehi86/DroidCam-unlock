package com.google.android.gms.internal.ads;

import androidx.p001datastore.core.Serializer;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgba implements Serializer {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzgax f40334EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzgba f40335zyhKqkFVOX = new zzgba();

    static {
        zzgax zzgaxVarM36712RSAaYbLdHg = zzgax.m36712RSAaYbLdHg();
        N.m18281oBRSAaY(zzgaxVarM36712RSAaYbLdHg, "getDefaultInstance(...)");
        f40334EcrQTnpuWeUzy = zzgaxVarM36712RSAaYbLdHg;
    }

    private zzgba() {
    }

    @Override // androidx.p001datastore.core.Serializer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Object mo5850EcrQTnpuWeUzy(InputStream inputStream, vIEcrQTn viecrqtn) {
        try {
            zzgax zzgaxVarM36713Cixm = zzgax.m36713Cixm(inputStream);
            N.m18273ixm(zzgaxVarM36713Cixm);
            return zzgaxVarM36713Cixm;
        } catch (Exception unused) {
            return f40334EcrQTnpuWeUzy;
        }
    }

    @Override // androidx.p001datastore.core.Serializer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* synthetic */ Object mo5851ixm(Object obj, OutputStream outputStream, vIEcrQTn viecrqtn) {
        ((zzgax) obj).mo39288qkFVOXoBRSAaY(outputStream);
        return Ho.f16996zyhKqkFVOX;
    }

    @Override // androidx.p001datastore.core.Serializer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ Object mo5852zyhKqkFVOX() {
        return f40334EcrQTnpuWeUzy;
    }
}
