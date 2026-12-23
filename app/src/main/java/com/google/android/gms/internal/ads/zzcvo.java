package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzcvo extends zzcvl {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Context f34960DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzcxr f34961EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzr f34962lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzimo f34963DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzfkg f34964RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final View f34965qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Executor f34966ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzcku f34967zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzdla f34968OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzdqd f34969zyhKqkFVOX;

    public zzcvo(zzcxs zzcxsVar, Context context, zzfkg zzfkgVar, View view, zzcku zzckuVar, zzcxr zzcxrVar, zzdqd zzdqdVar, zzdla zzdlaVar, zzimo zzimoVar, Executor executor) {
        super(zzcxsVar);
        this.f34960DjtfZs = context;
        this.f34965qkFVOXoB = view;
        this.f34967zyhKq = zzckuVar;
        this.f34964RSAaYbLdHgwGP = zzfkgVar;
        this.f34961EcrQTnpuWeU = zzcxrVar;
        this.f34969zyhKqkFVOX = zzdqdVar;
        this.f34968OXoBRSAaYbL = zzdlaVar;
        this.f34963DjtfZsNJMl = zzimoVar;
        this.f34966ixm = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzcxt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo33303EcrQTnpuWeUzy() {
        this.f34966ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcvn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f34959hKqkFVOX.m33304ixm();
            }
        });
        super.mo33303EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo33295DjtfZs(ViewGroup viewGroup, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzcku zzckuVar;
        if (viewGroup == null || (zzckuVar = this.f34967zyhKq) == null) {
            return;
        }
        zzckuVar.mo32682LdHgwGPDj(zzcne.m32851zyhKqkFVOX(zzrVar));
        viewGroup.setMinimumHeight(zzrVar.f24193VOXoBRSAa);
        viewGroup.setMinimumWidth(zzrVar.f24204jtfZsNJMlC);
        this.f34962lCixm = zzrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final zzfkg mo33296EcrQTnpuWeU() {
        return this.f34964RSAaYbLdHgwGP;
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo33297DjtfZsNJMl() {
        this.f34968OXoBRSAaYbL.m33784zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzfkg mo33298RSAaYbLdHgwGP() {
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.f34962lCixm;
        if (zzrVar != null) {
            return zzfle.m35728EcrQTnpuWeUzy(zzrVar);
        }
        zzfkf zzfkfVar = this.f35138EcrQTnpuWeUzy;
        if (zzfkfVar.f39327Cixm) {
            for (String str : zzfkfVar.f39341zyhKqkFVOX) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.f34965qkFVOXoB;
            return new zzfkg(view.getWidth(), view.getHeight(), false);
        }
        return (zzfkg) zzfkfVar.f39355OXoBRSAaYbL.get(0);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final /* synthetic */ void m33304ixm() {
        zzbnm zzbnmVarM34088RSAaYb = this.f34969zyhKqkFVOX.m34088RSAaYb();
        if (zzbnmVarM34088RSAaYb == null) {
            return;
        }
        try {
            zzbnmVarM34088RSAaYb.mo31588ZsNJMlCixm((com.google.android.gms.ads.internal.client.zzbu) this.f34963DjtfZsNJMl.m40042EcrQTnpuWeUzy(), ObjectWrapper.m28858xa7fb02d5(this.f34960DjtfZs));
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("RemoteException when notifyAdLoad is called", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final View mo33299YbLdHgwGPDjtfZsN() {
        return this.f34965qkFVOXoB;
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final com.google.android.gms.ads.internal.client.zzea mo33300zyhKq() {
        try {
            return this.f34961EcrQTnpuWeU.mo33398zyhKqkFVOX();
        } catch (zzflf unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final int mo33301OXoBRSAaYbL() {
        return this.f35144zyhKqkFVOX.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39377RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzcvl
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final int mo33302zyhKqkFVOX() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29704xc8b28940)).booleanValue() && this.f35138EcrQTnpuWeUzy.f39301Cixm) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29801SAaYbLdH)).booleanValue()) {
                return 0;
            }
        }
        return this.f35144zyhKqkFVOX.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39385ixm;
    }
}
