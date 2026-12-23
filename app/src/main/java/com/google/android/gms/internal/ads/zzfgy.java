package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfgy implements zzfhw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f39096EcrQTnpuWeUzy = zzhcn.m37826zyhKqkFVOX();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzdbz f39097zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdbz m35511EcrQTnpuWeUzy() {
        return this.f39097zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m35512ixm(zzfhx zzfhxVar, zzfhv zzfhvVar, zzdbz zzdbzVar) {
        zzdby zzdbyVarMo35460zyhKqkFVOX = zzfhvVar.mo35460zyhKqkFVOX(zzfhxVar.f39143EcrQTnpuWeUzy);
        zzdbyVarMo35460zyhKqkFVOX.mo32968EcrQTnpuWeU(new zzfia(true));
        zzdbz zzdbzVar2 = (zzdbz) zzdbyVarMo35460zyhKqkFVOX.mo32972jtfZsNJMlC();
        this.f39097zyhKqkFVOX = zzdbzVar2;
        final zzcyx zzcyxVarMo33010zyhKqkFVOX = zzdbzVar2.mo33010zyhKqkFVOX();
        final zzfmw zzfmwVar = new zzfmw();
        zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(zzcyxVarMo33010zyhKqkFVOX.m33449EcrQTnpuWeUzy());
        zzhbe zzhbeVar = new zzhbe(this) { // from class: com.google.android.gms.internal.ads.zzfgx
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                zzfkq zzfkqVar = (zzfkq) obj;
                zzfmwVar.f39560EcrQTnpuWeUzy = zzfkqVar;
                Iterator it = zzfkqVar.f39408EcrQTnpuWeUzy.f39407zyhKqkFVOX.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator it2 = ((zzfkf) it.next()).f39341zyhKqkFVOX.iterator();
                    while (it2.hasNext()) {
                        if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                            return zzhbw.m37807zyhKqkFVOX(null);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return zzcyxVarMo33010zyhKqkFVOX.m33453ixm(zzhbw.m37807zyhKqkFVOX(zzfkqVar));
                }
                return zzhbw.m37807zyhKqkFVOX(null);
            }
        };
        Executor executor = this.f39096EcrQTnpuWeUzy;
        return (zzhbo) zzhbw.m37808YbLdHgwGPDjtfZsN((zzhbo) zzhbw.m37798fZsNJMl(zzhboVarM37791LdHgwGPDjtfZsNJM, zzhbeVar, executor), new zzgta() { // from class: com.google.android.gms.internal.ads.zzfgw
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                zzfmw zzfmwVar2 = zzfmwVar;
                zzfmwVar2.f39562ixm = (zzcxt) obj;
                return zzfmwVar2;
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfhw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ InterfaceFutureC0647g3 mo35513zyhKqkFVOX(zzfhx zzfhxVar, zzfhv zzfhvVar, Object obj) {
        return m35512ixm(zzfhxVar, zzfhvVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfhw
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ Object mo35514qkFVOXoBRSAaY() {
        return this.f39097zyhKqkFVOX;
    }
}
