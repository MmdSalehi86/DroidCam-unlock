package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfcx implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f38880EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f38881RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f38882ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f38883zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f38884jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f38885oBRSAaY;

    public zzfcx(String str, int i, int i2, int i3, boolean z, int i4) {
        this.f38883zyhKqkFVOX = str;
        this.f38880EcrQTnpuWeUzy = i;
        this.f38882ixm = i2;
        this.f38881RSAaYb = i3;
        this.f38885oBRSAaY = z;
        this.f38884jtfZsNJMlC = i4;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        String str = this.f38883zyhKqkFVOX;
        Bundle bundle = (Bundle) obj;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "carrier", str, !TextUtils.isEmpty(str));
        int i = this.f38880EcrQTnpuWeUzy;
        zzfln.m35738ixm(bundle, "cnt", i, i != -2);
        bundle.putInt("gnt", this.f38882ixm);
        bundle.putInt("pt", this.f38881RSAaYb);
        Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, "device");
        bundle.putBundle("device", bundleM35740zyhKqkFVOX);
        Bundle bundleM35740zyhKqkFVOX2 = zzfln.m35740zyhKqkFVOX(bundleM35740zyhKqkFVOX, "network");
        bundleM35740zyhKqkFVOX.putBundle("network", bundleM35740zyhKqkFVOX2);
        bundleM35740zyhKqkFVOX2.putInt("active_network_state", this.f38884jtfZsNJMlC);
        bundleM35740zyhKqkFVOX2.putBoolean("active_network_metered", this.f38885oBRSAaY);
    }
}
