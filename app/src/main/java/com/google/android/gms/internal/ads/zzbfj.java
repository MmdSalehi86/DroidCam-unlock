package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class zzbfj implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Runnable f29233lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public long f29234EcrQTnpuWeU;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Context f29239EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Activity f29242hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f29235VOXoBRSAa = new Object();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final AtomicBoolean f29236RSAaY = new AtomicBoolean(true);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f29240LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final List f29241jtfZsNJMlC = new ArrayList();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final List f29237zyhKqkFVO = new ArrayList();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f29238ZsNJMlCixm = false;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f29235VOXoBRSAa) {
            try {
                Activity activity2 = this.f29242hKqkFVOX;
                if (activity2 == null) {
                    return;
                }
                if (activity2.equals(activity)) {
                    this.f29242hKqkFVOX = null;
                }
                Iterator it = this.f29237zyhKqkFVO.iterator();
                while (it.hasNext()) {
                    try {
                        ((zzdwu) it.next()).m34327qkFVOXoBRSAaY(activity);
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AppActivityTracker.ActivityListener.onActivityDestroyed");
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m30980YbLdHgwGPDjtfZsN(activity);
        synchronized (this.f29235VOXoBRSAa) {
            Iterator it = this.f29237zyhKqkFVO.iterator();
            while (it.hasNext()) {
                try {
                    ((zzdwu) it.next()).m34326jtfZsNJMlC(activity);
                } catch (Exception e) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AppActivityTracker.ActivityListener.onActivityPaused");
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                }
            }
        }
        this.f29240LdHgwGPDjtfZsNJM = true;
        Runnable runnable = this.f29233lCixm;
        if (runnable != null) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.removeCallbacks(runnable);
        }
        zzgam zzgamVar = com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs;
        zzbfi zzbfiVar = new zzbfi(this);
        this.f29233lCixm = zzbfiVar;
        zzgamVar.postDelayed(zzbfiVar, this.f29234EcrQTnpuWeU);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m30980YbLdHgwGPDjtfZsN(activity);
        this.f29240LdHgwGPDjtfZsNJM = false;
        boolean andSet = this.f29236RSAaY.getAndSet(true);
        Runnable runnable = this.f29233lCixm;
        if (runnable != null) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.removeCallbacks(runnable);
        }
        synchronized (this.f29235VOXoBRSAa) {
            Iterator it = this.f29237zyhKqkFVO.iterator();
            while (it.hasNext()) {
                try {
                    ((zzdwu) it.next()).m34328oBRSAaY(activity);
                } catch (Exception e) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AppActivityTracker.ActivityListener.onActivityResumed");
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
                }
            }
            if (andSet) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("App is still foreground.");
            } else {
                Iterator it2 = this.f29241jtfZsNJMlC.iterator();
                while (it2.hasNext()) {
                    try {
                        ((zzbfk) it2.next()).mo26916AaYbLdH(true);
                    } catch (Exception e2) {
                        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m30980YbLdHgwGPDjtfZsN(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30973EcrQTnpuWeUzy(zzbfk zzbfkVar) {
        synchronized (this.f29235VOXoBRSAa) {
            this.f29241jtfZsNJMlC.add(zzbfkVar);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Activity m30974RSAaYb() {
        return this.f29242hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m30975fZsNJMl(zzdwu zzdwuVar) {
        synchronized (this.f29235VOXoBRSAa) {
            this.f29237zyhKqkFVO.add(zzdwuVar);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ List m30976lCixm() {
        return this.f29241jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30977ixm(zzbfk zzbfkVar) {
        synchronized (this.f29235VOXoBRSAa) {
            this.f29241jtfZsNJMlC.remove(zzbfkVar);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ boolean m30978puWeUzyhK() {
        return this.f29240LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30979zyhKqkFVOX(Application application, Context context) {
        if (this.f29238ZsNJMlCixm) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
        if (context instanceof Activity) {
            m30980YbLdHgwGPDjtfZsN((Activity) context);
        }
        this.f29239EcrQTnpuWeUz = application;
        this.f29234EcrQTnpuWeU = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29807Cixm)).longValue();
        this.f29238ZsNJMlCixm = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m30980YbLdHgwGPDjtfZsN(Activity activity) {
        synchronized (this.f29235VOXoBRSAa) {
            try {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.f29242hKqkFVOX = activity;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ Object m30981jtfZsNJMlC() {
        return this.f29235VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean m30982qkFVOXoBRSAaY() {
        return this.f29236RSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context m30983oBRSAaY() {
        return this.f29239EcrQTnpuWeUz;
    }
}
