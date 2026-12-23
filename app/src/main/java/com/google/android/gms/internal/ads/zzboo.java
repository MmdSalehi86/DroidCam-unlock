package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzboo implements zzbpq {
    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzcku zzckuVar = (zzcku) obj;
        if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Missing App Id, cannot show LMD Overlay without it");
            return;
        }
        zzgrs zzgrsVarM37322DjtfZs = zzgrt.m37322DjtfZs();
        zzgrsVarM37322DjtfZs.mo37273EcrQTnpuWeUzy((String) map.get("appId"));
        zzgrsVarM37322DjtfZs.mo37280qkFVOXoBRSAaY(zzckuVar.getWidth());
        zzgrsVarM37322DjtfZs.mo37278zyhKqkFVOX(zzckuVar.mo32711ixm().getWindowToken());
        if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
            zzgrsVarM37322DjtfZs.mo37276ixm(Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY")));
        } else {
            zzgrsVarM37322DjtfZs.mo37276ixm(81);
        }
        if (map.containsKey("verticalMargin")) {
            zzgrsVarM37322DjtfZs.mo37274RSAaYb(Float.parseFloat((String) map.get("verticalMargin")));
        } else {
            zzgrsVarM37322DjtfZs.mo37274RSAaYb(0.02f);
        }
        if (map.containsKey("enifd")) {
            zzgrsVarM37322DjtfZs.mo37277puWeUzyhK((String) map.get("enifd"));
        }
        try {
            com.google.android.gms.ads.internal.zzt.m27413AaYbLdHgwGPDjtfZ().m26982ixm(zzckuVar, zzgrsVarM37322DjtfZs.mo37275lCixm());
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "DefaultGmsgHandlers.ShowLMDOverlay");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Missing parameters for LMD Overlay show request");
        }
    }
}
