package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmf extends NativeAd.Image {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Drawable f30683EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final double f30684RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Uri f30685ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbme f30686zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f30687jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f30688oBRSAaY;

    public zzbmf(zzbme zzbmeVar) {
        Drawable drawable;
        double dMo31501qkFVOXoBRSAaY;
        int iMo31500ixm;
        this.f30686zyhKqkFVOX = zzbmeVar;
        Uri uriZzc = null;
        try {
            IObjectWrapper iObjectWrapperMo31498EcrQTnpuWeUzy = zzbmeVar.mo31498EcrQTnpuWeUzy();
            drawable = iObjectWrapperMo31498EcrQTnpuWeUzy != null ? (Drawable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31498EcrQTnpuWeUzy) : null;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        this.f30683EcrQTnpuWeUzy = drawable;
        try {
            uriZzc = this.f30686zyhKqkFVOX.zzc();
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
        }
        this.f30685ixm = uriZzc;
        try {
            dMo31501qkFVOXoBRSAaY = this.f30686zyhKqkFVOX.mo31501qkFVOXoBRSAaY();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e3);
            dMo31501qkFVOXoBRSAaY = 1.0d;
        }
        this.f30684RSAaYb = dMo31501qkFVOXoBRSAaY;
        int iMo31499RSAaYb = -1;
        try {
            iMo31500ixm = this.f30686zyhKqkFVOX.mo31500ixm();
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e4);
            iMo31500ixm = -1;
        }
        this.f30688oBRSAaY = iMo31500ixm;
        try {
            iMo31499RSAaYb = this.f30686zyhKqkFVOX.mo31499RSAaYb();
        } catch (RemoteException e5) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e5);
        }
        this.f30687jtfZsNJMlC = iMo31499RSAaYb;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final double mo26212EcrQTnpuWeUzy() {
        return this.f30684RSAaYb;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo26472RSAaYb() {
        return this.f30688oBRSAaY;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Uri mo26213ixm() {
        return this.f30685ixm;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Drawable mo26214zyhKqkFVOX() {
        return this.f30683EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo26473oBRSAaY() {
        return this.f30687jtfZsNJMlC;
    }
}
