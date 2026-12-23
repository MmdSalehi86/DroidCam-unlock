package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzell {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VersionInfoParcel f37568EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcku f37569RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfkf f37570ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37571zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzfuw f37572jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdzl f37573oBRSAaY;

    public zzell(Context context, VersionInfoParcel versionInfoParcel, zzfkf zzfkfVar, zzcku zzckuVar, zzdzl zzdzlVar) {
        this.f37571zyhKqkFVOX = context;
        this.f37568EcrQTnpuWeUzy = versionInfoParcel;
        this.f37570ixm = zzfkfVar;
        this.f37569RSAaYb = zzckuVar;
        this.f37573oBRSAaY = zzdzlVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized boolean m34915EcrQTnpuWeUzy() {
        return this.f37572jtfZsNJMlC != null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m34916RSAaYb() {
        zzcku zzckuVar;
        if (this.f37572jtfZsNJMlC == null || (zzckuVar = this.f37569RSAaYb) == null) {
            return;
        }
        zzckuVar.mo31706XoBRSAaYbLdH("onSdkImpression", zzgwp.m37575zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m34917ixm() {
        zzcku zzckuVar;
        try {
            zzfuw zzfuwVar = this.f37572jtfZsNJMlC;
            if (zzfuwVar == null || (zzckuVar = this.f37569RSAaYb) == null) {
                return;
            }
            Iterator it = zzckuVar.mo32721jtfZsNJMlC().iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34914oBRSAaY(zzfuwVar, (View) it.next());
            }
            zzckuVar.mo31706XoBRSAaYbLdH(dlDaqGe.QhWvGBDhgRFEud, zzgwp.m37575zyhKqkFVOX());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized boolean m34918zyhKqkFVOX(boolean z) {
        zzcku zzckuVar;
        zzfkf zzfkfVar = this.f37570ixm;
        if (zzfkfVar.f39362Cixm) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30314Cixm)).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30331xbcfa214d)).booleanValue() && (zzckuVar = this.f37569RSAaYb) != null) {
                    if (this.f37572jtfZsNJMlC != null) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Omid javascript session service already started for ad.");
                        return false;
                    }
                    if (!com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34908Cixm(this.f37571zyhKqkFVOX)) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unable to initialize omid.");
                        return false;
                    }
                    if (zzfkfVar.f39347ixm.m35722EcrQTnpuWeUzy()) {
                        zzfuw zzfuwVarMo34906fZsNJMl = com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34906fZsNJMl(this.f37568EcrQTnpuWeUzy, zzckuVar.mo32702Cixm(), true);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29651yhKqkFVOXoB)).booleanValue()) {
                            zzdzl zzdzlVar = this.f37573oBRSAaY;
                            String str = zzfuwVarMo34906fZsNJMl != null ? "1" : "0";
                            zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
                            zzdzkVarM34439zyhKqkFVOX.m34430ixm("omid_js_session_success", str);
                            zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
                        }
                        if (zzfuwVarMo34906fZsNJMl == null) {
                            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unable to create javascript session service.");
                            return false;
                        }
                        int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Created omid javascript session service.");
                        this.f37572jtfZsNJMlC = zzfuwVarMo34906fZsNJMl;
                        zzckuVar.mo32678hKqkFVOXoB(this);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m34919jtfZsNJMlC(View view) {
        zzfuw zzfuwVar = this.f37572jtfZsNJMlC;
        if (zzfuwVar != null) {
            com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34914oBRSAaY(zzfuwVar, view);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized void m34920oBRSAaY(zzfuv zzfuvVar) {
        zzcku zzckuVar;
        zzfuw zzfuwVar = this.f37572jtfZsNJMlC;
        if (zzfuwVar == null || (zzckuVar = this.f37569RSAaYb) == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34911zyhKqkFVOX(zzfuwVar, zzfuvVar);
        this.f37572jtfZsNJMlC = null;
        zzckuVar.mo32678hKqkFVOXoB(null);
    }
}
