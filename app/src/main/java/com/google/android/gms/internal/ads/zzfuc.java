package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfuc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VersionInfoParcel f39985EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfoo f39986RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f39987ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzfsn f39988puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f39989zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzflu f39990jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Clock f39991qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ClientApi f39992oBRSAaY = new ClientApi();

    public zzfuc(Context context, VersionInfoParcel versionInfoParcel, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzflu zzfluVar, Clock clock, zzfsn zzfsnVar) {
        this.f39989zyhKqkFVOX = context;
        this.f39985EcrQTnpuWeUzy = versionInfoParcel;
        this.f39987ixm = scheduledExecutorService;
        this.f39986RSAaYb = zzfooVar;
        this.f39991qkFVOXoBRSAaY = clock;
        this.f39990jtfZsNJMlC = zzfluVar;
        this.f39988puWeUzyhK = zzfsnVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfub m36295EcrQTnpuWeUzy(String str, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar) {
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz);
        if (adFormatM26369RSAaYb == null) {
            return null;
        }
        int iOrdinal = adFormatM26369RSAaYb.ordinal();
        if (iOrdinal == 1) {
            ClientApi clientApi = this.f39992oBRSAaY;
            Context context = this.f39989zyhKqkFVOX;
            VersionInfoParcel versionInfoParcel = this.f39985EcrQTnpuWeUzy;
            return new zzfta(str, clientApi, context, versionInfoParcel.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzceVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY, this.f39988puWeUzyhK);
        }
        if (iOrdinal == 2) {
            ClientApi clientApi2 = this.f39992oBRSAaY;
            Context context2 = this.f39989zyhKqkFVOX;
            VersionInfoParcel versionInfoParcel2 = this.f39985EcrQTnpuWeUzy;
            return new zzfug(str, clientApi2, context2, versionInfoParcel2.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzceVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY, this.f39988puWeUzyhK);
        }
        if (iOrdinal != 5) {
            return null;
        }
        ClientApi clientApi3 = this.f39992oBRSAaY;
        Context context3 = this.f39989zyhKqkFVOX;
        VersionInfoParcel versionInfoParcel3 = this.f39985EcrQTnpuWeUzy;
        return new zzfsv(str, clientApi3, context3, versionInfoParcel3.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzceVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY, this.f39988puWeUzyhK);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfsw m36296ixm() {
        return new zzfsw(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29570lCixm)).longValue(), 2.0d, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29814ZsNJMlCixm)).longValue(), 0.2d, this.f39991qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfub m36297zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar) {
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz);
        if (adFormatM26369RSAaYb == null) {
            return null;
        }
        int iOrdinal = adFormatM26369RSAaYb.ordinal();
        if (iOrdinal == 1) {
            ClientApi clientApi = this.f39992oBRSAaY;
            Context context = this.f39989zyhKqkFVOX;
            VersionInfoParcel versionInfoParcel = this.f39985EcrQTnpuWeUzy;
            return new zzfta(clientApi, context, versionInfoParcel.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzcbVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY);
        }
        if (iOrdinal == 2) {
            ClientApi clientApi2 = this.f39992oBRSAaY;
            Context context2 = this.f39989zyhKqkFVOX;
            VersionInfoParcel versionInfoParcel2 = this.f39985EcrQTnpuWeUzy;
            return new zzfug(clientApi2, context2, versionInfoParcel2.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzcbVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY);
        }
        if (iOrdinal != 5) {
            return null;
        }
        ClientApi clientApi3 = this.f39992oBRSAaY;
        Context context3 = this.f39989zyhKqkFVOX;
        VersionInfoParcel versionInfoParcel3 = this.f39985EcrQTnpuWeUzy;
        return new zzfsv(clientApi3, context3, versionInfoParcel3.f24336VOXoBRSAa, this.f39990jtfZsNJMlC, zzfpVar, zzcbVar, this.f39987ixm, this.f39986RSAaYb, m36296ixm(), this.f39991qkFVOXoBRSAaY);
    }
}
