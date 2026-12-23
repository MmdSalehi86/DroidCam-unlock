package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbbz implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final Handler f29059eUzyhK = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public WeakReference f29060lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final PowerManager f29062VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final KeyguardManager f29063RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public WeakReference f29065zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzbbh f29066ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Application f29068EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public BroadcastReceiver f29069LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzbbl f29070jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f29071hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public byte f29061EcrQTnpuWeU = -1;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f29067Cixm = -1;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f29064XoBRSAaYbLdHgw = -3;

    public zzbbz(Context context, zzbbl zzbblVar) {
        Context applicationContext = context.getApplicationContext();
        this.f29071hKqkFVOX = applicationContext;
        this.f29070jtfZsNJMlC = zzbblVar;
        this.f29062VOXoBRSAa = (PowerManager) applicationContext.getSystemService("power");
        this.f29063RSAaY = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f29068EcrQTnpuWeUz = (Application) applicationContext;
            this.f29066ZsNJMlCixm = new zzbbh((Application) applicationContext, this);
        }
        m30784zyhKqkFVOX(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m30785jtfZsNJMlC(activity, 0);
        m30780RSAaYb();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m30780RSAaYb();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m30785jtfZsNJMlC(activity, 4);
        m30780RSAaYb();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m30785jtfZsNJMlC(activity, 0);
        m30780RSAaYb();
        m30787oBRSAaY();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m30780RSAaYb();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m30785jtfZsNJMlC(activity, 0);
        m30780RSAaYb();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m30780RSAaYb();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m30780RSAaYb();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m30780RSAaYb();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f29067Cixm = -1;
        m30783puWeUzyhK(view);
        m30780RSAaYb();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f29067Cixm = -1;
        m30780RSAaYb();
        m30787oBRSAaY();
        m30781lCixm(view);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final View m30779EcrQTnpuWeUzy() {
        WeakReference weakReference = this.f29060lCixm;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m30781lCixm(View view) {
        try {
            WeakReference weakReference = this.f29065zyhKqkFVO;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f29065zyhKqkFVO = null;
            }
        } catch (Exception unused) {
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
        }
        BroadcastReceiver broadcastReceiver = this.f29069LdHgwGPDjtfZsNJM;
        if (broadcastReceiver != null) {
            try {
                this.f29071hKqkFVOX.unregisterReceiver(broadcastReceiver);
            } catch (Exception unused3) {
            }
            this.f29069LdHgwGPDjtfZsNJM = null;
        }
        Application application = this.f29068EcrQTnpuWeUz;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f29066ZsNJMlCixm);
            } catch (Exception unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m30782ixm() {
        if (this.f29064XoBRSAaYbLdHgw <= -2 && m30779EcrQTnpuWeUzy() == null) {
            this.f29064XoBRSAaYbLdHgw = -3L;
        }
        return this.f29064XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m30783puWeUzyhK(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f29065zyhKqkFVO = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f29069LdHgwGPDjtfZsNJM == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            zzbby zzbbyVar = new zzbby(this);
            this.f29069LdHgwGPDjtfZsNJM = zzbbyVar;
            this.f29071hKqkFVOX.registerReceiver(zzbbyVar, intentFilter);
        }
        Application application = this.f29068EcrQTnpuWeUz;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.f29066ZsNJMlCixm);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30784zyhKqkFVOX(View view) {
        long j;
        View viewM30779EcrQTnpuWeUzy = m30779EcrQTnpuWeUzy();
        if (viewM30779EcrQTnpuWeUzy != null) {
            viewM30779EcrQTnpuWeUzy.removeOnAttachStateChangeListener(this);
            m30781lCixm(viewM30779EcrQTnpuWeUzy);
        }
        this.f29060lCixm = new WeakReference(view);
        if (view != null) {
            if (view.getWindowToken() != null || view.getWindowVisibility() != 8) {
                m30783puWeUzyhK(view);
            }
            view.addOnAttachStateChangeListener(this);
            j = -2;
        } else {
            j = -3;
        }
        this.f29064XoBRSAaYbLdHgw = j;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m30785jtfZsNJMlC(Activity activity, int i) {
        Window window;
        if (this.f29060lCixm == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View viewM30779EcrQTnpuWeUzy = m30779EcrQTnpuWeUzy();
        if (viewM30779EcrQTnpuWeUzy == null || viewPeekDecorView == null || viewM30779EcrQTnpuWeUzy.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.f29067Cixm = i;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m30780RSAaYb() {
        Activity activity;
        if (this.f29060lCixm == null) {
            return;
        }
        View viewM30779EcrQTnpuWeUzy = m30779EcrQTnpuWeUzy();
        if (viewM30779EcrQTnpuWeUzy == null) {
            this.f29064XoBRSAaYbLdHgw = -3L;
            this.f29061EcrQTnpuWeU = (byte) -1;
            return;
        }
        int i = 0;
        int i2 = viewM30779EcrQTnpuWeUzy.getVisibility() != 0 ? 1 : 0;
        if (!viewM30779EcrQTnpuWeUzy.isShown()) {
            i2 |= 2;
        }
        PowerManager powerManager = this.f29062VOXoBRSAa;
        if (powerManager != null && !powerManager.isScreenOn()) {
            i2 |= 4;
        }
        if (!this.f29070jtfZsNJMlC.m30729zyhKqkFVOX()) {
            KeyguardManager keyguardManager = this.f29063RSAaY;
            if (keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode()) {
                i2 |= 8;
            } else {
                char[] cArr = zzbbv.f29051zyhKqkFVOX;
                View rootView = viewM30779EcrQTnpuWeUzy.getRootView();
                if (rootView == null) {
                    rootView = viewM30779EcrQTnpuWeUzy;
                }
                Context context = rootView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper) || i >= 10) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        i++;
                    }
                }
                if (activity != null) {
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
                    if (attributes == null || (attributes.flags & 524288) == 0) {
                        i2 |= 8;
                    }
                } else {
                    i2 |= 8;
                }
            }
        }
        if (!viewM30779EcrQTnpuWeUzy.getGlobalVisibleRect(new Rect())) {
            i2 |= 16;
        }
        if (!viewM30779EcrQTnpuWeUzy.getLocalVisibleRect(new Rect())) {
            i2 |= 32;
        }
        int windowVisibility = viewM30779EcrQTnpuWeUzy.getWindowVisibility();
        int i3 = this.f29067Cixm;
        if (i3 != -1) {
            windowVisibility = i3;
        }
        if (windowVisibility != 0) {
            i2 |= 64;
        }
        if (this.f29061EcrQTnpuWeU != i2) {
            this.f29061EcrQTnpuWeU = (byte) i2;
            this.f29064XoBRSAaYbLdHgw = i2 == 0 ? SystemClock.elapsedRealtime() : (-3) - ((long) i2);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m30787oBRSAaY() {
        f29059eUzyhK.post(new zzbbx(this));
    }
}
