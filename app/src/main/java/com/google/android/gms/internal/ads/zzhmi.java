package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhmi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhln f42576EcrQTnpuWeUzy = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhmh
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhln zzhlnVar = zzhmi.f42576EcrQTnpuWeUzy;
            zzhst zzhstVarM38310ixm = ((zzhma) zzhehVar).m38241EcrQTnpuWeUzy().m38310ixm();
            zzhdr zzhdrVarM38222RSAaYb = zzhlo.m38220zyhKqkFVOX().m38222RSAaYb(zzhstVarM38310ixm.m38684SAaYbLdH());
            if (!zzhlo.m38220zyhKqkFVOX().m38227oBRSAaY(zzhstVarM38310ixm.m38684SAaYbLdH())) {
                throw new GeneralSecurityException("Creating new keys is not allowed.");
            }
            zzhsq zzhsqVarMo37872zyhKqkFVOX = zzhdrVarM38222RSAaYb.mo37872zyhKqkFVOX(zzhstVarM38310ixm.m38685zyhK());
            return new zzhlz(zzhnm.m38301zyhKqkFVOX(zzhsqVarMo37872zyhKqkFVOX.m38669SAaYbLdH(), zzhsqVarMo37872zyhKqkFVOX.m38670zyhK(), zzhsqVarMo37872zyhKqkFVOX.m38668Cixm(), zzhstVarM38310ixm.m38683Cixm(), num), zzhdo.m37865zyhKqkFVOX());
        }
    };

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhmi f42577ixm = m38245RSAaYb();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f42578zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhmi m38245RSAaYb() {
        zzhmi zzhmiVar = new zzhmi();
        try {
            zzhmiVar.m38247EcrQTnpuWeUzy(f42576EcrQTnpuWeUzy, zzhma.class);
            return zzhmiVar;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhmi m38246zyhKqkFVOX() {
        return f42577ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m38247EcrQTnpuWeUzy(zzhln zzhlnVar, Class cls) {
        try {
            Map map = this.f42578zyhKqkFVOX;
            zzhln zzhlnVar2 = (zzhln) map.get(cls);
            if (zzhlnVar2 != null && !zzhlnVar2.equals(zzhlnVar)) {
                String string = cls.toString();
                StringBuilder sb = new StringBuilder(string.length() + 60);
                sb.append("Different key creator for parameters class ");
                sb.append(string);
                sb.append(" already inserted");
                throw new GeneralSecurityException(sb.toString());
            }
            map.put(cls, zzhlnVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhdq m38248ixm(zzheh zzhehVar, Integer num) {
        return m38249oBRSAaY(zzhehVar, num);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized zzhdq m38249oBRSAaY(zzheh zzhehVar, Integer num) {
        zzhln zzhlnVar;
        zzhlnVar = (zzhln) this.f42578zyhKqkFVOX.get(zzhehVar.getClass());
        if (zzhlnVar == null) {
            String string = zzhehVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 86);
            sb.append("Cannot create a new key for parameters ");
            sb.append(string);
            sb.append(": no key creator for this class was registered.");
            throw new GeneralSecurityException(sb.toString());
        }
        return zzhlnVar.mo37945zyhKqkFVOX(zzhehVar, num);
    }
}
