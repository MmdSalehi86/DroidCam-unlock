package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyk extends NativeAd.Image {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbme f31108EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Uri f31109RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Drawable f31110ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f31111jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f31112qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final double f31113oBRSAaY;

    public zzbyk(zzbme zzbmeVar) {
        Drawable drawable;
        Uri uriZzc;
        double dMo31501qkFVOXoBRSAaY;
        int iMo31500ixm;
        this.f31108EcrQTnpuWeUzy = zzbmeVar;
        Map mapMo31502oBRSAaY = null;
        try {
            IObjectWrapper iObjectWrapperMo31498EcrQTnpuWeUzy = zzbmeVar.mo31498EcrQTnpuWeUzy();
            drawable = iObjectWrapperMo31498EcrQTnpuWeUzy != null ? (Drawable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31498EcrQTnpuWeUzy) : null;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
        }
        this.f31110ixm = drawable;
        try {
            uriZzc = this.f31108EcrQTnpuWeUzy.zzc();
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
            uriZzc = null;
        }
        this.f31109RSAaYb = uriZzc;
        try {
            dMo31501qkFVOXoBRSAaY = this.f31108EcrQTnpuWeUzy.mo31501qkFVOXoBRSAaY();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e3);
            dMo31501qkFVOXoBRSAaY = 1.0d;
        }
        this.f31113oBRSAaY = dMo31501qkFVOXoBRSAaY;
        int iMo31499RSAaYb = -1;
        try {
            iMo31500ixm = this.f31108EcrQTnpuWeUzy.mo31500ixm();
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e4);
            iMo31500ixm = -1;
        }
        this.f31111jtfZsNJMlC = iMo31500ixm;
        try {
            iMo31499RSAaYb = this.f31108EcrQTnpuWeUzy.mo31499RSAaYb();
        } catch (RemoteException e5) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e5);
        }
        this.f31112qkFVOXoBRSAaY = iMo31499RSAaYb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30162puWeUzyhKqkFV)).booleanValue()) {
            try {
                mapMo31502oBRSAaY = this.f31108EcrQTnpuWeUzy.mo31502oBRSAaY();
            } catch (RemoteException unused) {
            }
        }
        this.f24745zyhKqkFVOX = mapMo31502oBRSAaY;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final double mo27554EcrQTnpuWeUzy() {
        return this.f31113oBRSAaY;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo27555RSAaYb() {
        return this.f31111jtfZsNJMlC;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Uri mo27556ixm() {
        return this.f31109RSAaYb;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Drawable mo27557zyhKqkFVOX() {
        return this.f31110ixm;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo27558oBRSAaY() {
        return this.f31112qkFVOXoBRSAaY;
    }
}
