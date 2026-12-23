package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdww {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdzl f36625zyhKqkFVOX;

    public zzdww(zzdzl zzdzlVar) {
        this.f36625zyhKqkFVOX = zzdzlVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m34330zyhKqkFVOX(zzgat zzgatVar) {
        if (zzgatVar.m36690xm()) {
            zzdzk zzdzkVarM34439zyhKqkFVOX = this.f36625zyhKqkFVOX.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "aq_ad_closed");
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", zzgatVar.m36686kFVOXoBRSAaY());
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("aq_ad_duration", String.valueOf(zzgatVar.m36697JMlC()));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("aq_ad_bounce_cnt", String.valueOf(zzgatVar.m36679EcrQTnpuW()));
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("aq_time_away", String.valueOf(zzgatVar.m36680x30d4d93a()));
            return zzdzkVarM34439zyhKqkFVOX.m34435oBRSAaY().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
        }
        zzdzk zzdzkVarM34439zyhKqkFVOX2 = this.f36625zyhKqkFVOX.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("action", "aq_ad_kill");
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("gqi", zzgatVar.m36686kFVOXoBRSAaY());
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("aq_ad_duration", String.valueOf(zzgatVar.m36697JMlC()));
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("aq_ad_bounce_cnt", String.valueOf(zzgatVar.m36679EcrQTnpuW()));
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("aq_time_away", String.valueOf(zzgatVar.m36680x30d4d93a()));
        zzdzkVarM34439zyhKqkFVOX2.m34430ixm("aq_is_os_kill", String.valueOf(zzgatVar.m36702jtfZsNJMl()));
        return zzdzkVarM34439zyhKqkFVOX2.m34435oBRSAaY().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
    }
}
