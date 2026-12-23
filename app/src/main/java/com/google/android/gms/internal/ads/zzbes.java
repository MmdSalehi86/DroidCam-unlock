package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.emoji2.fD.IlwauBJaofeFM;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbes implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final long f29181OXoBRS = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29655xe272e21e)).longValue();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final WeakReference f29182lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final WindowManager f29184VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final PowerManager f29185RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public WeakReference f29187zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzbfe f29189ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final DisplayMetrics f29190OXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Application f29192EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Rect f29193YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final KeyguardManager f29194LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public BroadcastReceiver f29195jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f29196hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzbu f29183EcrQTnpuWeU = new com.google.android.gms.ads.internal.util.zzbu(f29181OXoBRS);

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f29191Cixm = false;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f29186XoBRSAaYbLdHgw = -1;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final HashSet f29188eUzyhK = new HashSet();

    public zzbes(Context context, View view) {
        Context applicationContext = context.getApplicationContext();
        this.f29196hKqkFVOX = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.f29184VOXoBRSAa = windowManager;
        this.f29185RSAaY = (PowerManager) applicationContext.getSystemService("power");
        this.f29194LdHgwGPDjtfZsNJM = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f29192EcrQTnpuWeUz = (Application) applicationContext;
            this.f29189ZsNJMlCixm = new zzbfe((Application) applicationContext, this);
        }
        this.f29190OXoBRSAa = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.f29193YbLdHgw = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.f29182lCixm;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            m30935qkFVOXoB(view2);
        }
        this.f29182lCixm = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                m30931DjtfZs(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m30934lCixm(activity, 0);
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m30934lCixm(activity, 4);
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m30934lCixm(activity, 0);
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m30934lCixm(activity, 0);
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m30933fZsNJMl(2);
        m30937puWeUzyhK();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m30933fZsNJMl(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f29186XoBRSAaYbLdHgw = -1;
        m30931DjtfZs(view);
        m30933fZsNJMl(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f29186XoBRSAaYbLdHgw = -1;
        m30933fZsNJMl(3);
        m30937puWeUzyhK();
        m30935qkFVOXoB(view);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30930EcrQTnpuWeUzy(zzbeq zzbeqVar) {
        this.f29188eUzyhK.remove(zzbeqVar);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m30931DjtfZs(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f29187zyhKqkFVO = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f29195jtfZsNJMlC == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            this.f29195jtfZsNJMlC = new zzbeo(this);
            com.google.android.gms.ads.internal.zzt.m27409zyhKqkFVOX().m27191EcrQTnpuWeUzy(this.f29196hKqkFVOX, this.f29195jtfZsNJMlC, intentFilter);
        }
        Application application = this.f29192EcrQTnpuWeUz;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f29189ZsNJMlCixm);
            } catch (Exception e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error registering activity lifecycle callbacks.", e);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m30932RSAaYb(long j) {
        this.f29183EcrQTnpuWeU.m27176EcrQTnpuWeUzy(j);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m30934lCixm(Activity activity, int i) {
        Window window;
        WeakReference weakReference = this.f29182lCixm;
        if (weakReference == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = (View) weakReference.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.f29186XoBRSAaYbLdHgw = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m30935qkFVOXoB(View view) {
        try {
            WeakReference weakReference = this.f29187zyhKqkFVO;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f29187zyhKqkFVO = null;
            }
        } catch (Exception e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while unregistering listeners from the last ViewTreeObserver.", e);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e2) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error while unregistering listeners from the ViewTreeObserver.", e2);
        }
        if (this.f29195jtfZsNJMlC != null) {
            try {
                com.google.android.gms.ads.internal.zzt.m27409zyhKqkFVOX().m27193ixm(this.f29196hKqkFVOX, this.f29195jtfZsNJMlC);
            } catch (IllegalStateException e3) {
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed trying to unregister the receiver", e3);
            } catch (Exception e4) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e4, "ActiveViewUnit.stopScreenStatusMonitoring");
            }
            this.f29195jtfZsNJMlC = null;
        }
        Application application = this.f29192EcrQTnpuWeUz;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f29189ZsNJMlCixm);
            } catch (Exception e5) {
                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error registering activity lifecycle callbacks.", e5);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Rect m30936ixm(Rect rect) {
        return new Rect(m30939YbLdHgwGPDjtfZsN(rect.left), m30939YbLdHgwGPDjtfZsN(rect.top), m30939YbLdHgwGPDjtfZsN(rect.right), m30939YbLdHgwGPDjtfZsN(rect.bottom));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m30937puWeUzyhK() {
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzber
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f29180hKqkFVOX.m30940jtfZsNJMlC();
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30938zyhKqkFVOX(zzbeq zzbeqVar) {
        this.f29188eUzyhK.add(zzbeqVar);
        m30933fZsNJMl(3);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m30939YbLdHgwGPDjtfZsN(int i) {
        return (int) (i / this.f29190OXoBRSAa.density);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m30940jtfZsNJMlC() {
        m30933fZsNJMl(3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m30941qkFVOXoBRSAaY(int i) {
        m30933fZsNJMl(3);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m30942oBRSAaY() {
        this.f29183EcrQTnpuWeU.m27176EcrQTnpuWeUzy(f29181OXoBRS);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139  */
    /* JADX WARN: Code duplicated, block: B:57:0x013d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0141  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m30933fZsNJMl(int i) {
        WeakReference weakReference;
        boolean globalVisibleRect;
        boolean localVisibleRect;
        View view;
        List arrayList;
        int i2;
        int i3;
        boolean z;
        if (this.f29188eUzyhK.isEmpty() || (weakReference = this.f29182lCixm) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
            } catch (Exception e) {
                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb(IlwauBJaofeFM.mMvyW, e);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30106yhKqkFVOXoB)).booleanValue()) {
                rect.left = iArr2[0];
                rect.top = iArr2[1];
            } else {
                rect.left = iArr[0];
                rect.top = iArr[1];
            }
            rect.right = rect.left + view2.getWidth();
            rect.bottom = rect.top + view2.getHeight();
            view = view2;
        } else {
            globalVisibleRect = false;
            localVisibleRect = false;
            view = null;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29566YbLdHgwGPDjtfZ)).booleanValue() || view == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            try {
                arrayList = new ArrayList();
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        arrayList.add(m30936ixm(rect5));
                    }
                    parent = parent.getParent();
                }
            } catch (Exception e2) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e2, "PositionWatcher.getParentScrollViewRects");
                arrayList = Collections.EMPTY_LIST;
            }
        }
        List list = arrayList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i5 = this.f29186XoBRSAaYbLdHgw;
        if (i5 != -1) {
            windowVisibility = i5;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        long jM27311JMlC = com.google.android.gms.ads.internal.util.zzs.m27311JMlC(view);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29772xdc898657)).booleanValue()) {
            if (view2 != null) {
                PowerManager powerManager = this.f29185RSAaY;
                KeyguardManager keyguardManager = this.f29194LdHgwGPDjtfZsNJM;
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                if (com.google.android.gms.ads.internal.util.zzs.m27306AaYbLdHgwGPDjtfZ(view, powerManager, keyguardManager)) {
                    if (!globalVisibleRect) {
                        i2 = 0;
                        globalVisibleRect = false;
                    } else if (!localVisibleRect) {
                        globalVisibleRect = true;
                        i2 = 0;
                        localVisibleRect = false;
                    } else if (jM27311JMlC < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30019OXoB)).intValue() || windowVisibility != 0) {
                        globalVisibleRect = true;
                        localVisibleRect = true;
                    } else {
                        i2 = 1;
                        globalVisibleRect = true;
                        localVisibleRect = true;
                        windowVisibility = 0;
                    }
                }
            }
            i2 = 0;
        } else {
            if (view2 != null) {
                PowerManager powerManager2 = this.f29185RSAaY;
                KeyguardManager keyguardManager2 = this.f29194LdHgwGPDjtfZsNJM;
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                if (com.google.android.gms.ads.internal.util.zzs.m27306AaYbLdHgwGPDjtfZ(view, powerManager2, keyguardManager2)) {
                    if (!globalVisibleRect) {
                        i2 = 0;
                        globalVisibleRect = false;
                    } else if (!localVisibleRect) {
                        globalVisibleRect = true;
                        i2 = 0;
                        localVisibleRect = false;
                    } else if (windowVisibility == 0) {
                        i2 = 1;
                        globalVisibleRect = true;
                        localVisibleRect = true;
                        windowVisibility = 0;
                    } else {
                        globalVisibleRect = true;
                        localVisibleRect = true;
                    }
                }
            }
            i2 = 0;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29959zyhKqkFV)).booleanValue()) {
            PowerManager powerManager3 = this.f29185RSAaY;
            KeyguardManager keyguardManager3 = this.f29194LdHgwGPDjtfZsNJM;
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            int i6 = true != com.google.android.gms.ads.internal.util.zzs.m27306AaYbLdHgwGPDjtfZ(view, powerManager3, keyguardManager3) ? 0 : 64;
            int i7 = true != globalVisibleRect ? 0 : 8;
            int i8 = true != localVisibleRect ? 0 : 16;
            int i9 = windowVisibility == 0 ? 128 : 0;
            int i10 = jM27311JMlC >= ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30019OXoB)).intValue()) ? 32 : 0;
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27292qkFVOXoB(view, i10 | i9 | i6 | i7 | i8 | i2, null);
            i3 = 1;
        } else {
            i3 = 1;
        }
        if (i == i3 && !this.f29183EcrQTnpuWeU.m27177zyhKqkFVOX() && i2 == this.f29191Cixm) {
            return;
        }
        if (i2 != 0 || this.f29191Cixm) {
            z = true;
        } else {
            z = true;
            if (i == 1) {
                return;
            }
        }
        boolean z2 = i2;
        zzbep zzbepVar = new zzbep(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy(), this.f29185RSAaY.isScreenOn(), (view == null || !view.isAttachedToWindow()) ? false : z, view != null ? view.getWindowVisibility() : 8, m30936ixm(this.f29193YbLdHgw), m30936ixm(rect), m30936ixm(rect2), globalVisibleRect, m30936ixm(rect3), localVisibleRect, jM27311JMlC, m30936ixm(rect4), this.f29190OXoBRSAa.density, z2, list);
        Iterator it = this.f29188eUzyhK.iterator();
        while (it.hasNext()) {
            ((zzbeq) it.next()).mo30929fZsNJMl(zzbepVar);
        }
        this.f29191Cixm = z2;
    }
}
