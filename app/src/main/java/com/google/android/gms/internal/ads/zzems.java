package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzems implements zzels {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f37656EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfky f37657RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdwi f37658ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcwq f37659zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgta f37660jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdzg f37661qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Executor f37662oBRSAaY;

    public zzems(zzcwq zzcwqVar, Context context, Executor executor, zzdwi zzdwiVar, zzfky zzfkyVar, zzgta zzgtaVar, zzdzg zzdzgVar) {
        this.f37656EcrQTnpuWeUzy = context;
        this.f37659zyhKqkFVOX = zzcwqVar;
        this.f37662oBRSAaY = executor;
        this.f37658ixm = zzdwiVar;
        this.f37657RSAaYb = zzfkyVar;
        this.f37660jtfZsNJMlC = zzgtaVar;
        this.f37661qkFVOXoBRSAaY = zzdzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo34930EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        zzfkk zzfkkVar = zzfkfVar.f39322DjtfZsNJMl;
        return (zzfkkVar == null || zzfkkVar.f39398zyhKqkFVOX == null) ? false : true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m34953RSAaYb(zzcku zzckuVar) {
        zzckuVar.mo32697x6428a58a();
        zzfky zzfkyVar = this.f37657RSAaYb;
        zzcma zzcmaVarMo32498jtfZsNJMlC = zzckuVar.mo32498jtfZsNJMlC();
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzfkyVar.f39453zyhKqkFVOX;
        if (zzfwVar != null && zzcmaVarMo32498jtfZsNJMlC != null) {
            zzcmaVarMo32498jtfZsNJMlC.m32830gwGPDjtfZsNJMl(zzfwVar);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29657npuWeUzy)).booleanValue() || zzckuVar.isAttachedToWindow()) {
            return;
        }
        zzckuVar.onPause();
        zzckuVar.mo32672GPDjtfZsNJMl(true);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34954ixm(zzfkq zzfkqVar, zzfkf zzfkfVar, Object obj) throws zzclj {
        zzbih zzbihVar = zzbiq.f29722TnpuWeUzyh;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            this.f37661qkFVOXoBRSAaY.m34422jtfZsNJMlC(zzdyu.RENDERING_WEBVIEW_CREATION_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        Context context = this.f37656EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.client.zzr zzrVarM35729zyhKqkFVOX = zzfle.m35729zyhKqkFVOX(context, zzfkfVar.f39315lCixm);
        final zzcku zzckuVarM34313zyhKqkFVOX = this.f37658ixm.m34313zyhKqkFVOX(zzrVarM35729zyhKqkFVOX, zzfkfVar, zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy);
        zzckuVarM34313zyhKqkFVOX.mo32724OXoBRSAaYbLdHg(zzfkfVar.f39364Cixm);
        View viewM33377zyhKqkFVOX = (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && zzfkfVar.f39301Cixm) ? zzcxf.m33377zyhKqkFVOX(context, zzckuVarM34313zyhKqkFVOX.mo32711ixm(), zzfkfVar) : new zzdwl(context, zzckuVarM34313zyhKqkFVOX.mo32711ixm(), (com.google.android.gms.ads.internal.util.zzat) this.f37660jtfZsNJMlC.apply(zzfkfVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            this.f37661qkFVOXoBRSAaY.m34422jtfZsNJMlC(zzdyu.RENDERING_WEBVIEW_CREATION_END.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        zzcwq zzcwqVar = this.f37659zyhKqkFVOX;
        final zzcvm zzcvmVarMo33039oBRSAaY = zzcwqVar.mo33039oBRSAaY(new zzcyj(zzfkqVar, zzfkfVar, null), new zzcvs(viewM33377zyhKqkFVOX, zzckuVarM34313zyhKqkFVOX, new zzcxr() { // from class: com.google.android.gms.internal.ads.zzemn
            @Override // com.google.android.gms.internal.ads.zzcxr
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea mo33398zyhKqkFVOX() {
                return zzckuVarM34313zyhKqkFVOX.mo32498jtfZsNJMlC();
            }
        }, zzfle.m35728EcrQTnpuWeUzy(zzrVarM35729zyhKqkFVOX)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            this.f37661qkFVOXoBRSAaY.m34422jtfZsNJMlC(zzdyu.RENDERING_AD_COMPONENT_CREATION_END.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        zzdwh zzdwhVarMo33019lCixm = zzcvmVarMo33039oBRSAaY.mo33019lCixm();
        zzdzg zzdzgVar = this.f37661qkFVOXoBRSAaY;
        zzdwhVarMo33019lCixm.m34305lCixm(zzckuVarM34313zyhKqkFVOX, false, null, zzdzgVar);
        zzddj zzddjVarMo32990RSAaYb = zzcvmVarMo33039oBRSAaY.mo32990RSAaYb();
        zzddl zzddlVar = new zzddl() { // from class: com.google.android.gms.internal.ads.zzemo
            @Override // com.google.android.gms.internal.ads.zzddl
            /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
            public final /* synthetic */ void mo33236OXoBRSAaYbL() {
                zzcku zzckuVar = zzckuVarM34313zyhKqkFVOX;
                if (zzckuVar.mo32722tfZsNJMlCixm() != null) {
                    zzckuVar.mo32722tfZsNJMlCixm().mo32732DjtfZs();
                }
            }
        };
        zzhcg zzhcgVar = zzcfr.f31540puWeUzyhK;
        zzddjVarMo32990RSAaYb.m33687xad4fce11(zzddlVar, zzhcgVar);
        zzfkk zzfkkVar = zzfkfVar.f39322DjtfZsNJMl;
        String strM32835zyhKqkFVOX = zzfkkVar.f39398zyhKqkFVOX;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30331xbcfa214d)).booleanValue() && zzcvmVarMo33039oBRSAaY.mo33017DjtfZs().m34918zyhKqkFVOX(true)) {
            strM32835zyhKqkFVOX = zzcml.m32835zyhKqkFVOX(strM32835zyhKqkFVOX, zzcml.m32834EcrQTnpuWeUzy(zzfkfVar));
        }
        zzcvmVarMo33039oBRSAaY.mo33019lCixm();
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34302fZsNJMl = zzdwh.m34302fZsNJMl(zzckuVarM34313zyhKqkFVOX, zzfkkVar.f39395EcrQTnpuWeUzy, strM32835zyhKqkFVOX, zzdzgVar, zzcwqVar.mo33032RSAaYb());
        if (zzfkfVar.f39338YbLdHgw) {
            interfaceFutureC0647g3M34302fZsNJMl.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzckuVarM34313zyhKqkFVOX.mo32689LdHgwGPDjtfZ();
                }
            }, this.f37662oBRSAaY);
        }
        interfaceFutureC0647g3M34302fZsNJMl.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzemp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f37651hKqkFVOX.m34953RSAaYb(zzckuVarM34313zyhKqkFVOX);
            }
        }, this.f37662oBRSAaY);
        return zzhbw.m37808YbLdHgwGPDjtfZsN(interfaceFutureC0647g3M34302fZsNJMl, new zzgta() { // from class: com.google.android.gms.internal.ads.zzemq
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj2) {
                return zzcvmVarMo33039oBRSAaY.mo33021puWeUzyhK();
            }
        }, zzhcgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo34931zyhKqkFVOX(final zzfkq zzfkqVar, final zzfkf zzfkfVar) {
        return zzhbw.m37798fZsNJMl(zzhbw.m37807zyhKqkFVOX(null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzemr
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37655zyhKqkFVOX.m34954ixm(zzfkqVar, zzfkfVar, obj);
            }
        }, this.f37662oBRSAaY);
    }
}
