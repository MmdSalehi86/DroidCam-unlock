package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewb implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bundle f38427EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f38428RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f38429ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f38430zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String f38431jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzczx f38432qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f38433oBRSAaY;

    public zzewb(Context context, Bundle bundle, String str, String str2, com.google.android.gms.ads.internal.util.zzg zzgVar, String str3, zzczx zzczxVar) {
        this.f38430zyhKqkFVOX = context;
        this.f38427EcrQTnpuWeUzy = bundle;
        this.f38429ixm = str;
        this.f38428RSAaYb = str2;
        this.f38433oBRSAaY = zzgVar;
        this.f38431jtfZsNJMlC = str3;
        this.f38432qkFVOXoBRSAaY = zzczxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBundle("quality_signals", this.f38427EcrQTnpuWeUzy);
        bundle.putString("seq_num", this.f38429ixm);
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.f38433oBRSAaY;
        if (!zzgVar.mo27216lCixm()) {
            bundle.putString("session_id", this.f38428RSAaYb);
        }
        bundle.putBoolean("client_purpose_one", !zzgVar.mo27216lCixm());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29586vIEcrQTnpu)).booleanValue()) {
            try {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                bundle.putString("_app_id", com.google.android.gms.ads.internal.util.zzs.m27291Cixm(this.f38430zyhKqkFVOX));
            } catch (RemoteException | RuntimeException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AppStatsSignal_AppId");
            }
        }
        String str = this.f38431jtfZsNJMlC;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            zzczx zzczxVar = this.f38432qkFVOXoBRSAaY;
            bundle2.putLong("dload", zzczxVar.m33493ixm(str));
            bundle2.putInt("pcc", zzczxVar.m33491EcrQTnpuWeUzy(str));
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29580uWeUzyhK)).booleanValue() || com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32288zyhKqkFVOX() <= 0) {
            return;
        }
        bundle.putInt("nrwv", com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32288zyhKqkFVOX());
    }
}
