package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagr {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f26745ixm = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f26747zyhKqkFVOX = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f26746EcrQTnpuWeUzy = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29434EcrQTnpuWeUzy() {
        return (this.f26747zyhKqkFVOX == -1 || this.f26746EcrQTnpuWeUzy == -1) ? false : true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m29435ixm(String str) {
        Matcher matcher = f26745ixm.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = zzfl.f39469zyhKqkFVOX;
            int i = Integer.parseInt(strGroup, 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.f26747zyhKqkFVOX = i;
            this.f26746EcrQTnpuWeUzy = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m29436zyhKqkFVOX(zzap zzapVar) {
        zzgwm zzgwmVarM29920oBRSAaY = zzapVar.m29920oBRSAaY(zzaji.class, new zzgtk() { // from class: com.google.android.gms.internal.ads.zzagq
            @Override // com.google.android.gms.internal.ads.zzgtk
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ boolean mo28890RSAaYb(Object obj) {
                return ((zzaji) obj).f27020ixm.equals("iTunSMPB");
            }
        });
        int size = zzgwmVarM29920oBRSAaY.size();
        int i = 0;
        while (i < size) {
            boolean zM29435ixm = m29435ixm(((zzaji) zzgwmVarM29920oBRSAaY.get(i)).f27019RSAaYb);
            i++;
            if (zM29435ixm) {
                return true;
            }
        }
        zzgwm zzgwmVarM29920oBRSAaY2 = zzapVar.m29920oBRSAaY(zzajq.class, new zzgtk() { // from class: com.google.android.gms.internal.ads.zzagp
            @Override // com.google.android.gms.internal.ads.zzgtk
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ boolean mo28890RSAaYb(Object obj) {
                zzajq zzajqVar = (zzajq) obj;
                return zzajqVar.f27032EcrQTnpuWeUzy.equals("com.apple.iTunes") && zzajqVar.f27034ixm.equals("iTunSMPB");
            }
        });
        int size2 = zzgwmVarM29920oBRSAaY2.size();
        int i2 = 0;
        while (i2 < size2) {
            boolean zM29435ixm2 = m29435ixm(((zzajq) zzgwmVarM29920oBRSAaY2.get(i2)).f27033RSAaYb);
            i2++;
            if (zM29435ixm2) {
                return true;
            }
        }
        return false;
    }
}
