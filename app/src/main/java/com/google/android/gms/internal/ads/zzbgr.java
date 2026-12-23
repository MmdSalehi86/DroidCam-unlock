package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f29308EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzeh f29309RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f29310ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzbu f29311zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbuy f29312jtfZsNJMlC = new zzbuy();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzq f29313qkFVOXoBRSAaY = com.google.android.gms.ads.internal.client.zzq.f24189zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AppOpenAd.AppOpenAdLoadCallback f29314oBRSAaY;

    public zzbgr(Context context, String str, com.google.android.gms.ads.internal.client.zzeh zzehVar, AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback) {
        this.f29308EcrQTnpuWeUzy = context;
        this.f29310ixm = str;
        this.f29309RSAaYb = zzehVar;
        this.f29314oBRSAaY = appOpenAdLoadCallback;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31035zyhKqkFVOX() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.google.android.gms.ads.internal.client.zzr zzrVarM26889xm = com.google.android.gms.ads.internal.client.zzr.m26889xm();
            com.google.android.gms.ads.internal.client.zzaw zzawVarM26556EcrQTnpuWeUzy = com.google.android.gms.ads.internal.client.zzay.m26556EcrQTnpuWeUzy();
            Context context = this.f29308EcrQTnpuWeUzy;
            String str = this.f29310ixm;
            com.google.android.gms.ads.internal.client.zzbu zzbuVarM26545zyhKqkFVOX = zzawVarM26556EcrQTnpuWeUzy.m26545zyhKqkFVOX(context, zzrVarM26889xm, str, this.f29312jtfZsNJMlC);
            this.f29311zyhKqkFVOX = zzbuVarM26545zyhKqkFVOX;
            if (zzbuVarM26545zyhKqkFVOX != null) {
                com.google.android.gms.ads.internal.client.zzeh zzehVar = this.f29309RSAaYb;
                zzehVar.m26773RSAaYbLdHgwGP(jCurrentTimeMillis);
                this.f29311zyhKqkFVOX.mo26628xm(new zzbge(this.f29314oBRSAaY, str));
                this.f29311zyhKqkFVOX.mo26615puWeUzyh(this.f29313qkFVOXoBRSAaY.m26886zyhKqkFVOX(context, zzehVar));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
