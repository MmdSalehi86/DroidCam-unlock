package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzje implements zzabl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzqf f43803EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzjg f43804ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final HashMap f43805zyhKqkFVOX;

    public zzje(zzjg zzjgVar, zzqf zzqfVar) {
        Objects.requireNonNull(zzjgVar);
        this.f43804ixm = zzjgVar;
        this.f43805zyhKqkFVOX = new HashMap();
        this.f43803EcrQTnpuWeUzy = zzqfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized void mo28966EcrQTnpuWeUzy(zzabk zzabkVar) {
        this.f43804ixm.m40167YbLdHgwGPDjtfZsN().mo28966EcrQTnpuWeUzy(zzabkVar);
        while (zzabkVar != null) {
            m40156RSAaYb(zzabkVar.mo28965qkFVOXoBRSAaY());
            zzabkVar = zzabkVar.mo28964ixm();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m40156RSAaYb(zzabj zzabjVar) {
        zzqf zzqfVar = (zzqf) this.f43805zyhKqkFVOX.remove(zzabjVar);
        zzqfVar.getClass();
        zzjf zzjfVar = (zzjf) this.f43804ixm.m40162DjtfZs().get(zzqfVar);
        if (zzjfVar != null) {
            zzjfVar.m40157EcrQTnpuWeUzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo28967ixm(zzabj zzabjVar) {
        this.f43804ixm.m40167YbLdHgwGPDjtfZsN().mo28967ixm(zzabjVar);
        m40156RSAaYb(zzabjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized zzabj mo28968zyhKqkFVOX() {
        zzabj zzabjVarMo28968zyhKqkFVOX;
        zzjg zzjgVar = this.f43804ixm;
        zzabr zzabrVarM40167YbLdHgwGPDjtfZsN = zzjgVar.m40167YbLdHgwGPDjtfZsN();
        HashMap map = this.f43805zyhKqkFVOX;
        zzabjVarMo28968zyhKqkFVOX = zzabrVarM40167YbLdHgwGPDjtfZsN.mo28968zyhKqkFVOX();
        zzqf zzqfVar = this.f43803EcrQTnpuWeUzy;
        map.put(zzabjVarMo28968zyhKqkFVOX, zzqfVar);
        zzjf zzjfVar = (zzjf) zzjgVar.m40162DjtfZs().get(zzqfVar);
        if (zzjfVar != null) {
            zzjfVar.m40159zyhKqkFVOX();
        }
        return zzabjVarMo28968zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzabl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final synchronized void mo28969qkFVOXoBRSAaY() {
        this.f43804ixm.m40167YbLdHgwGPDjtfZsN().mo28969qkFVOXoBRSAaY();
    }
}
