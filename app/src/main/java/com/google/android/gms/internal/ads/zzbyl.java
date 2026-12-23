package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyl extends NativeAd {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final NativeAd.AdChoicesInfo f31115RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbyk f31116ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbnv f31117zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f31114EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f31119oBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicLong f31118jtfZsNJMlC = new AtomicLong();

    public zzbyl(zzbnv zzbnvVar) {
        zzbyk zzbykVar;
        this.f31117zyhKqkFVOX = zzbnvVar;
        zzbyi zzbyiVar = null;
        try {
            List listMo31595RSAaYb = zzbnvVar.mo31595RSAaYb();
            if (listMo31595RSAaYb != null) {
                for (Object obj : listMo31595RSAaYb) {
                    zzbme zzbmeVarM31520hKqkFVOXoBRS = obj instanceof IBinder ? zzbmd.m31520hKqkFVOXoBRS((IBinder) obj) : null;
                    if (zzbmeVarM31520hKqkFVOXoBRS != null) {
                        this.f31114EcrQTnpuWeUzy.add(new zzbyk(zzbmeVarM31520hKqkFVOXoBRS));
                    }
                }
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        try {
            List listMo31609hKqkFVOX = this.f31117zyhKqkFVOX.mo31609hKqkFVOX();
            if (listMo31609hKqkFVOX != null) {
                for (Object obj2 : listMo31609hKqkFVOX) {
                    com.google.android.gms.ads.internal.client.zzdg zzdgVarM26701hKqkFVOXoBRS = obj2 instanceof IBinder ? com.google.android.gms.ads.internal.client.zzdf.m26701hKqkFVOXoBRS((IBinder) obj2) : null;
                    if (zzdgVarM26701hKqkFVOXoBRS != null) {
                        this.f31119oBRSAaY.add(new com.google.android.gms.ads.internal.client.zzdh(zzdgVarM26701hKqkFVOXoBRS));
                    }
                }
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
        }
        try {
            zzbme zzbmeVarMo31606jtfZsNJMlC = this.f31117zyhKqkFVOX.mo31606jtfZsNJMlC();
            zzbykVar = zzbmeVarMo31606jtfZsNJMlC != null ? new zzbyk(zzbmeVarMo31606jtfZsNJMlC) : null;
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e3);
        }
        this.f31116ixm = zzbykVar;
        try {
            if (this.f31117zyhKqkFVOX.mo31594DjtfZs() != null) {
                zzbyiVar = new zzbyi(this.f31117zyhKqkFVOX.mo31594DjtfZs());
            }
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e4);
        }
        this.f31115RSAaYb = zzbyiVar;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.f31117zyhKqkFVOX.mo31607npuWeUzyh(bundle);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to record native event", e);
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final String mo27550EcrQTnpuWeUzy() {
        try {
            return this.f31117zyhKqkFVOX.mo31602ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ Object mo27551RSAaYb() {
        try {
            return this.f31117zyhKqkFVOX.mo31599DjtfZsNJMl();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final ResponseInfo mo27552ixm() {
        com.google.android.gms.ads.internal.client.zzdx zzdxVarMo31600OXoBRSAa;
        try {
            zzdxVarMo31600OXoBRSAa = this.f31117zyhKqkFVOX.mo31600OXoBRSAa();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            zzdxVarMo31600OXoBRSAa = null;
        }
        return ResponseInfo.m26434oBRSAaY(zzdxVarMo31600OXoBRSAa);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo27553zyhKqkFVOX() {
        try {
            return this.f31117zyhKqkFVOX.mo31608oBRSAaY();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            return null;
        }
    }
}
