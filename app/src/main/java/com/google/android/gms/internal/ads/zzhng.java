package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhng {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f42613EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f42614zyhKqkFVOX;

    private zzhng() {
        this.f42614zyhKqkFVOX = new HashMap();
        this.f42613EcrQTnpuWeUzy = new HashMap();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhng m38291EcrQTnpuWeUzy(zzhnl zzhnlVar) throws GeneralSecurityException {
        Map map = this.f42613EcrQTnpuWeUzy;
        Class clsMo37935zyhKqkFVOX = zzhnlVar.mo37935zyhKqkFVOX();
        if (!map.containsKey(clsMo37935zyhKqkFVOX)) {
            map.put(clsMo37935zyhKqkFVOX, zzhnlVar);
            return this;
        }
        zzhnl zzhnlVar2 = (zzhnl) map.get(clsMo37935zyhKqkFVOX);
        if (zzhnlVar2.equals(zzhnlVar) && zzhnlVar.equals(zzhnlVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsMo37935zyhKqkFVOX.toString()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Map m38292RSAaYb() {
        return this.f42613EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ Map m38293ixm() {
        return this.f42614zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhng m38294zyhKqkFVOX(zzhnf zzhnfVar) throws GeneralSecurityException {
        if (zzhnfVar == null) {
            throw new NullPointerException("primitive constructor must be non-null");
        }
        zzhnh zzhnhVar = new zzhnh(zzhnfVar.m38289EcrQTnpuWeUzy(), zzhnfVar.m38290ixm(), null);
        Map map = this.f42614zyhKqkFVOX;
        if (!map.containsKey(zzhnhVar)) {
            map.put(zzhnhVar, zzhnfVar);
            return this;
        }
        zzhnf zzhnfVar2 = (zzhnf) map.get(zzhnhVar);
        if (zzhnfVar2.equals(zzhnfVar) && zzhnfVar.equals(zzhnfVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zzhnhVar.toString()));
    }

    public /* synthetic */ zzhng(zzhnj zzhnjVar, byte[] bArr) {
        this.f42614zyhKqkFVOX = new HashMap(zzhnjVar.m38297ixm());
        this.f42613EcrQTnpuWeUzy = new HashMap(zzhnjVar.m38296RSAaYb());
    }

    public /* synthetic */ zzhng(byte[] bArr) {
        this.f42614zyhKqkFVOX = new HashMap();
        this.f42613EcrQTnpuWeUzy = new HashMap();
    }
}
