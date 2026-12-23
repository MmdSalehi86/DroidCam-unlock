package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmt extends zzbee implements zzbmv {
    public zzbmt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean mo31558SAaYbLdH(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(10, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final IObjectWrapper mo31559qkFVOXoB() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(9, m30905Cixm());
        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return iObjectWrapperM28857AaYbLdH;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final boolean mo31560sNJMlC(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(17, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String mo31561jtfZsNJMlC() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(4, m30905Cixm());
        String string = parcelM30903AaYbLdH.readString();
        parcelM30903AaYbLdH.recycle();
        return string;
    }
}
