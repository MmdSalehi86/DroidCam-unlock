package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbz implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f38803EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f38804RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f38805ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f38806puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f38807zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f38808jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f38809qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f38810oBRSAaY;

    public zzfbz(boolean z, boolean z2, String str, boolean z3, int i, int i2, int i3, String str2) {
        this.f38807zyhKqkFVOX = z;
        this.f38803EcrQTnpuWeUzy = z2;
        this.f38805ixm = str;
        this.f38804RSAaYb = z3;
        this.f38810oBRSAaY = i;
        this.f38808jtfZsNJMlC = i2;
        this.f38809qkFVOXoBRSAaY = i3;
        this.f38806puWeUzyhK = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.f38805ixm);
        bundle.putBoolean("is_nonagon", true);
        bundle.putString("extra_caps", (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30219ixm));
        bundle.putInt("target_api", this.f38810oBRSAaY);
        bundle.putInt(xBrkh.vXQnScDhHrdsrji, this.f38808jtfZsNJMlC);
        bundle.putInt("lv", this.f38809qkFVOXoBRSAaY);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29584x3c94de76)).booleanValue()) {
            String str = this.f38806puWeUzyhK;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle bundleM35740zyhKqkFVOX = zzfln.m35740zyhKqkFVOX(bundle, "sdk_env");
        bundleM35740zyhKqkFVOX.putBoolean("mf", ((Boolean) zzbkq.f30566qkFVOXoBRSAaY.m31482oBRSAaY()).booleanValue());
        bundleM35740zyhKqkFVOX.putBoolean("instant_app", this.f38807zyhKqkFVOX);
        bundleM35740zyhKqkFVOX.putBoolean("lite", this.f38803EcrQTnpuWeUzy);
        bundleM35740zyhKqkFVOX.putBoolean("is_privileged_process", this.f38804RSAaYb);
        bundle.putBundle("sdk_env", bundleM35740zyhKqkFVOX);
        Bundle bundleM35740zyhKqkFVOX2 = zzfln.m35740zyhKqkFVOX(bundleM35740zyhKqkFVOX, "build_meta");
        bundleM35740zyhKqkFVOX2.putString("cl", "885195211");
        bundleM35740zyhKqkFVOX2.putString("rapid_rc", "dev");
        bundleM35740zyhKqkFVOX2.putString("rapid_rollup", "HEAD");
        bundleM35740zyhKqkFVOX.putBundle("build_meta", bundleM35740zyhKqkFVOX2);
    }
}
