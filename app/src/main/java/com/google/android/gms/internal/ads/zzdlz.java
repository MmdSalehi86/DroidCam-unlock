package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdlz extends zzcxt {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Context f35713DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzcyo f35714EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f35715lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzcfi f35716DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzdno f35717RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final WeakReference f35718qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzdzl f35719ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzdkc f35720zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzdde f35721OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzfxq f35722zyhKqkFVOX;

    public zzdlz(zzcxs zzcxsVar, Context context, zzcku zzckuVar, zzdkc zzdkcVar, zzdno zzdnoVar, zzcyo zzcyoVar, zzfxq zzfxqVar, zzdde zzddeVar, zzcfi zzcfiVar, zzdzl zzdzlVar) {
        super(zzcxsVar);
        this.f35715lCixm = false;
        this.f35713DjtfZs = context;
        this.f35718qkFVOXoB = new WeakReference(zzckuVar);
        this.f35720zyhKq = zzdkcVar;
        this.f35717RSAaYbLdHgwGP = zzdnoVar;
        this.f35714EcrQTnpuWeU = zzcyoVar;
        this.f35722zyhKqkFVOX = zzfxqVar;
        this.f35721OXoBRSAaYbL = zzddeVar;
        this.f35716DjtfZsNJMl = zzcfiVar;
        this.f35719ixm = zzdzlVar;
    }

    public final void finalize() throws Throwable {
        try {
            final zzcku zzckuVar = (zzcku) this.f35718qkFVOXoB.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30164Cixm)).booleanValue()) {
                if (!this.f35715lCixm && zzckuVar != null) {
                    zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdly
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzckuVar.destroy();
                        }
                    });
                }
            } else if (zzckuVar != null) {
                zzckuVar.destroy();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m33798DjtfZs() {
        return this.f35714EcrQTnpuWeU.m33444zyhKqkFVOX();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m33799YbLdHgwGPDjtfZsN(boolean z, Activity activity) {
        Context context;
        zzfkf zzfkfVarMo32669eUzyhK;
        zzdkc zzdkcVar = this.f35720zyhKq;
        zzdkcVar.m33771zyhKqkFVOX();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        zzdno zzdnoVar = this.f35717RSAaYbLdHgwGP;
        if (com.google.android.gms.ads.internal.util.zzs.m27310OXoBRSAaYbL(zzdnoVar.mo33853EcrQTnpuWeUzy())) {
            zzcku zzckuVar = (zzcku) this.f35718qkFVOXoB.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29966tfZsNJMlCi)).booleanValue()) {
                if (this.f35715lCixm) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial ad has been shown.");
                    this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(10, null, null));
                }
                context = activity;
                if (!this.f35715lCixm) {
                    if (activity == null) {
                        context = this.f35713DjtfZs;
                    }
                    zzdnoVar.mo33854zyhKqkFVOX(z, context, this.f35721OXoBRSAaYbL);
                    zzdkcVar.m33770GPDjtfZsNJ();
                    this.f35715lCixm = true;
                    return true;
                }
            } else {
                if (this.f35715lCixm) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial ad has been shown.");
                    this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(10, null, null));
                }
                context = activity;
                if (!this.f35715lCixm) {
                    if (activity == null) {
                        context = this.f35713DjtfZs;
                    }
                    zzdnoVar.mo33854zyhKqkFVOX(z, context, this.f35721OXoBRSAaYbL);
                    zzdkcVar.m33770GPDjtfZsNJ();
                    this.f35715lCixm = true;
                    return true;
                }
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30313)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27312zyhKqkFVOX(this.f35713DjtfZs, this.f35138EcrQTnpuWeUzy, this.f35719ixm);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30289VOXoBRSAa)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                if (com.google.android.gms.ads.internal.util.zzs.m27272fZsNJMl(this.f35713DjtfZs)) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                    this.f35721OXoBRSAaYbL.mo33604ixm();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30356ixm)).booleanValue()) {
                        this.f35722zyhKqkFVOX.m36524zyhKqkFVOX(this.f35144zyhKqkFVOX.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39375EcrQTnpuWeUzy);
                    }
                } else {
                    zzcku zzckuVar2 = (zzcku) this.f35718qkFVOXoB.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29966tfZsNJMlCi)).booleanValue() || zzckuVar2 == null || (zzfkfVarMo32669eUzyhK = zzckuVar2.mo32669eUzyhK()) == null || !zzfkfVarMo32669eUzyhK.f39337qkFVOXoB || zzfkfVarMo32669eUzyhK.f39291fZsNJMlCixm == this.f35716DjtfZsNJMl.m32307lCixm()) {
                        if (this.f35715lCixm) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial ad has been shown.");
                            this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(10, null, null));
                        }
                        context = activity;
                        if (!this.f35715lCixm) {
                            if (activity == null) {
                                context = this.f35713DjtfZs;
                            }
                            try {
                                zzdnoVar.mo33854zyhKqkFVOX(z, context, this.f35721OXoBRSAaYbL);
                                zzdkcVar.m33770GPDjtfZsNJ();
                                this.f35715lCixm = true;
                                return true;
                            } catch (zzdnn e) {
                                this.f35721OXoBRSAaYbL.mo33603ixm(e);
                            }
                        }
                    } else {
                        int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial consent form has been shown.");
                        this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(12, "The consent form has already been shown.", null));
                    }
                }
            } else {
                zzcku zzckuVar3 = (zzcku) this.f35718qkFVOXoB.get();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29966tfZsNJMlCi)).booleanValue()) {
                    if (this.f35715lCixm) {
                        int i6 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial ad has been shown.");
                        this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(10, null, null));
                    }
                    context = activity;
                    if (!this.f35715lCixm) {
                        if (activity == null) {
                            context = this.f35713DjtfZs;
                        }
                        zzdnoVar.mo33854zyhKqkFVOX(z, context, this.f35721OXoBRSAaYbL);
                        zzdkcVar.m33770GPDjtfZsNJ();
                        this.f35715lCixm = true;
                        return true;
                    }
                } else {
                    if (this.f35715lCixm) {
                        int i7 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The interstitial ad has been shown.");
                        this.f35721OXoBRSAaYbL.mo33602XoBRSAaYbLdH(zzfma.m35795RSAaYb(10, null, null));
                    }
                    context = activity;
                    if (!this.f35715lCixm) {
                        if (activity == null) {
                            context = this.f35713DjtfZs;
                        }
                        zzdnoVar.mo33854zyhKqkFVOX(z, context, this.f35721OXoBRSAaYbL);
                        zzdkcVar.m33770GPDjtfZsNJ();
                        this.f35715lCixm = true;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
