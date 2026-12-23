package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzequ implements zzels {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzely f38089EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhcg f38090RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfpk f38091ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzelu f38092zyhKqkFVOX;

    public zzequ(zzfpk zzfpkVar, zzhcg zzhcgVar, zzelu zzeluVar, zzely zzelyVar) {
        this.f38091ixm = zzfpkVar;
        this.f38090RSAaYb = zzhcgVar;
        this.f38089EcrQTnpuWeUzy = zzelyVar;
        this.f38092zyhKqkFVOX = zzeluVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String m35058oBRSAaY(String str, int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(i).length());
        sb.append("Error from: ");
        sb.append(str);
        sb.append(", code: ");
        sb.append(i);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo34930EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        return !zzfkfVar.f39333ixm.isEmpty();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Object m35059RSAaYb(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar, Void r4) {
        return this.f38089EcrQTnpuWeUzy.mo34946EcrQTnpuWeUzy(zzfkqVar, zzfkfVar, zzelvVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m35060ixm(zzfkq zzfkqVar, zzfkf zzfkfVar, zzelv zzelvVar) {
        this.f38089EcrQTnpuWeUzy.mo34947zyhKqkFVOX(zzfkqVar, zzfkfVar, zzelvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo34931zyhKqkFVOX(final zzfkq zzfkqVar, final zzfkf zzfkfVar) {
        final zzelv zzelvVarMo34932zyhKqkFVOX;
        Iterator it = zzfkfVar.f39333ixm.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzelvVarMo34932zyhKqkFVOX = null;
                break;
            }
            try {
                zzelvVarMo34932zyhKqkFVOX = this.f38092zyhKqkFVOX.mo34932zyhKqkFVOX((String) it.next(), zzfkfVar.f39353xm);
                break;
            } catch (zzflf unused) {
            }
        }
        if (zzelvVarMo34932zyhKqkFVOX == null) {
            return zzhbw.m37805ixm(new zzeol("Unable to instantiate mediation adapter class."));
        }
        zzcfw zzcfwVar = new zzcfw();
        zzelvVarMo34932zyhKqkFVOX.f37589ixm.mo33631bLdHgwGPDjt(new zzeqr(this, zzelvVarMo34932zyhKqkFVOX, zzcfwVar));
        if (zzfkfVar.f39338YbLdHgw) {
            Bundle bundle = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39441RSAaYb.f24157eUzyhK;
            Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        zzfpk zzfpkVar = this.f38091ixm;
        zzfpe zzfpeVar = zzfpe.ADAPTER_LOAD_AD_SYN;
        Objects.requireNonNull(zzfpkVar);
        return zzfov.m35884RSAaYb(new zzfoq() { // from class: com.google.android.gms.internal.ads.zzeqt
            @Override // com.google.android.gms.internal.ads.zzfoq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ void mo35057zyhKqkFVOX() {
                this.f38088zyhKqkFVOX.m35060ixm(zzfkqVar, zzfkfVar, zzelvVarMo34932zyhKqkFVOX);
            }
        }, this.f38090RSAaYb, zzfpeVar, zzfpkVar).m35889fZsNJMl(zzfpe.ADAPTER_LOAD_AD_ACK).m35896oBRSAaY(zzcfwVar).m35889fZsNJMl(zzfpe.ADAPTER_WRAP_ADAPTER).m35887EcrQTnpuWeUzy(new zzfok() { // from class: com.google.android.gms.internal.ads.zzeqs
            @Override // com.google.android.gms.internal.ads.zzfok
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ Object mo33448RSAaYb(Object obj) {
                return this.f38084zyhKqkFVOX.m35059RSAaYb(zzfkqVar, zzfkfVar, zzelvVarMo34932zyhKqkFVOX, (Void) obj);
            }
        }).m35890lCixm();
    }
}
