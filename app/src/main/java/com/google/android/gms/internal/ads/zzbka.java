package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzbka {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f30465EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f30466ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f30467zyhKqkFVOX;

    public zzbka(String str, Object obj, int i) {
        this.f30467zyhKqkFVOX = str;
        this.f30465EcrQTnpuWeUzy = obj;
        this.f30466ixm = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzbka m31478EcrQTnpuWeUzy(String str, long j) {
        return new zzbka(str, Long.valueOf(j), 2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzbka m31479RSAaYb(String str, String str2) {
        return new zzbka("gad:dynamite_module:experiment_id", "", 4);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzbka m31480ixm(String str, double d) {
        return new zzbka(str, Double.valueOf(d), 3);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzbka m31481zyhKqkFVOX(String str, boolean z) {
        return new zzbka(str, Boolean.valueOf(z), 1);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m31482oBRSAaY() {
        zzblg zzblgVarM31487zyhKqkFVOX = zzbli.m31487zyhKqkFVOX();
        if (zzblgVarM31487zyhKqkFVOX == null) {
            if (zzbli.m31485EcrQTnpuWeUzy() != null) {
                zzbli.m31485EcrQTnpuWeUzy().m31484zyhKqkFVOX();
            }
            return this.f30465EcrQTnpuWeUzy;
        }
        int i = this.f30466ixm - 1;
        if (i == 0) {
            return zzblgVarM31487zyhKqkFVOX.mo31373RSAaYb(this.f30467zyhKqkFVOX, ((Boolean) this.f30465EcrQTnpuWeUzy).booleanValue());
        }
        if (i != 1) {
            return i != 2 ? zzblgVarM31487zyhKqkFVOX.mo31375zyhKqkFVOX(this.f30467zyhKqkFVOX, (String) this.f30465EcrQTnpuWeUzy) : zzblgVarM31487zyhKqkFVOX.mo31374ixm(this.f30467zyhKqkFVOX, ((Double) this.f30465EcrQTnpuWeUzy).doubleValue());
        }
        return zzblgVarM31487zyhKqkFVOX.mo31372EcrQTnpuWeUzy(this.f30467zyhKqkFVOX, ((Long) this.f30465EcrQTnpuWeUzy).longValue());
    }
}
