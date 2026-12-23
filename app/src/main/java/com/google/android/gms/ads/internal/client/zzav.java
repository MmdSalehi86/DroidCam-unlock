package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbmh;
import com.google.android.gms.internal.ads.zzbmk;
import com.google.android.gms.internal.ads.zzbml;
import com.google.android.gms.internal.ads.zzbzy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzav extends zzax {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ FrameLayout f24002EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Context f24003RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ FrameLayout f24004ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzaw f24005oBRSAaY;

    public zzav(zzaw zzawVar, FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
        this.f24002EcrQTnpuWeUzy = frameLayout;
        this.f24004ixm = frameLayout2;
        this.f24003RSAaYb = context;
        Objects.requireNonNull(zzawVar);
        this.f24005oBRSAaY = zzawVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ Object mo26529EcrQTnpuWeUzy() {
        Context context = this.f24003RSAaYb;
        zzbiq.m31383zyhKqkFVOX(context);
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29800x8b6b0206)).booleanValue()) {
            zzaw zzawVar = this.f24005oBRSAaY;
            return zzawVar.m26537EcrQTnpuWeU().m31628ixm(this.f24003RSAaYb, this.f24002EcrQTnpuWeUzy, this.f24004ixm);
        }
        try {
            return zzbmh.m31521hKqkFVOXoBRS(((zzbml) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context, "com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.ads.internal.client.zzau
                @Override // com.google.android.gms.ads.internal.util.client.zzq
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                    return zzbmk.m31523hKqkFVOXoBRS((IBinder) obj);
                }
            })).mo31522OXoBRSA(ObjectWrapper.m28858xa7fb02d5(context), ObjectWrapper.m28858xa7fb02d5(this.f24002EcrQTnpuWeUzy), ObjectWrapper.m28858xa7fb02d5(this.f24004ixm), ModuleDescriptor.MODULE_VERSION));
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e) {
            zzaw zzawVar2 = this.f24005oBRSAaY;
            zzawVar2.m26539DjtfZsNJMl(zzbzy.m32028ixm(this.f24003RSAaYb));
            zzawVar2.m26550OXoBRSAaYbL().mo32036zyhKqkFVOX(e, "ClientApiBroker.createNativeAdViewDelegate");
            return null;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final /* bridge */ /* synthetic */ Object mo26530ixm(zzco zzcoVar) {
        return zzcoVar.mo26524sNJMlCi(ObjectWrapper.m28858xa7fb02d5(this.f24002EcrQTnpuWeUzy), ObjectWrapper.m28858xa7fb02d5(this.f24004ixm));
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ Object mo26531zyhKqkFVOX() {
        zzaw.m26533DjtfZs(this.f24003RSAaYb, "native_ad_view_delegate");
        return new zzfk();
    }
}
