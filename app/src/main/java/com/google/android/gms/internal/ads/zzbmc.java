package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmc extends zzbee implements zzbme {
    public zzbmc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    public final Uri zzc() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        Uri uri = (Uri) zzbeg.m30906EcrQTnpuWeUzy(parcelM30903AaYbLdH, Uri.CREATOR);
        parcelM30903AaYbLdH.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final IObjectWrapper mo31498EcrQTnpuWeUzy() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, m30905Cixm());
        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return iObjectWrapperM28857AaYbLdH;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo31499RSAaYb() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(5, m30905Cixm());
        int i = parcelM30903AaYbLdH.readInt();
        parcelM30903AaYbLdH.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo31500ixm() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(4, m30905Cixm());
        int i = parcelM30903AaYbLdH.readInt();
        parcelM30903AaYbLdH.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final double mo31501qkFVOXoBRSAaY() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, m30905Cixm());
        double d = parcelM30903AaYbLdH.readDouble();
        parcelM30903AaYbLdH.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbme
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final Map mo31502oBRSAaY() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(6, m30905Cixm());
        HashMap mapM30912qkFVOXoBRSAaY = zzbeg.m30912qkFVOXoBRSAaY(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return mapM30912qkFVOXoBRSAaY;
    }
}
