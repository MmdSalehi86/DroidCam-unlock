package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.vungle.ads.internal.util.fsu.Rmgpdv;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevy implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f38412EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f38413zyhKqkFVOX;

    public zzevy(String str, int i) {
        this.f38413zyhKqkFVOX = str;
        this.f38412EcrQTnpuWeUzy = i;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        int i;
        String str = this.f38413zyhKqkFVOX;
        Bundle bundle = (Bundle) obj;
        if (TextUtils.isEmpty(str) || (i = this.f38412EcrQTnpuWeUzy) == -1) {
            return;
        }
        String str2 = Rmgpdv.hohyQ;
        Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, str2);
        bundle.putBundle(str2, bundleM35740zyhKqkFVOX);
        bundleM35740zyhKqkFVOX.putString("pvid", str);
        bundleM35740zyhKqkFVOX.putInt("pvid_s", i);
    }
}
