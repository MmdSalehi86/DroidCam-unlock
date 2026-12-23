package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfq extends Thread {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int f29259lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int f29260EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Object f29261VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzbfh f29262RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final int f29263XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f29264zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final String f29265eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int f29266ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean f29267OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f29268Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f29269EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean f29270YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f29271LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f29272jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f29273hKqkFVOX;

    public zzbfq() {
        zzbfh zzbfhVar = new zzbfh();
        this.f29273hKqkFVOX = false;
        this.f29269EcrQTnpuWeUz = false;
        this.f29262RSAaY = zzbfhVar;
        this.f29261VOXoBRSAa = new Object();
        this.f29272jtfZsNJMlC = ((Long) zzbkh.f30485RSAaYb.m31482oBRSAaY()).intValue();
        this.f29264zyhKqkFVO = ((Long) zzbkh.f30487zyhKqkFVOX.m31482oBRSAaY()).intValue();
        this.f29259lCixm = ((Long) zzbkh.f30489oBRSAaY.m31482oBRSAaY()).intValue();
        this.f29266ZsNJMlCixm = ((Long) zzbkh.f30486ixm.m31482oBRSAaY()).intValue();
        this.f29260EcrQTnpuWeU = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29970EcrQTnpuWeUzyhK)).intValue();
        this.f29268Cixm = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30341x9b5a29ab)).intValue();
        this.f29263XoBRSAaYbLdHgw = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29833zyhKq)).intValue();
        this.f29271LdHgwGPDjtfZsNJM = ((Long) zzbkh.f30488jtfZsNJMlC.m31482oBRSAaY()).intValue();
        this.f29265eUzyhK = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30044qkFVOXoBRSAaY);
        this.f29267OXoBRSAa = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29745tfZsNJ)).booleanValue();
        this.f29270YbLdHgw = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29609lCixm)).booleanValue();
        ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30304fZsNJMl)).getClass();
        setName("ContentFetchTask");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00f7 */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8 A[EXC_TOP_SPLITTER, LOOP:1: B:64:0x00e8->B:73:0x00e8, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        while (true) {
            try {
                Context contextM30990oBRSAaY = com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30990oBRSAaY();
                try {
                    if (contextM30990oBRSAaY != null) {
                        ActivityManager activityManager = (ActivityManager) contextM30990oBRSAaY.getSystemService("activity");
                        KeyguardManager keyguardManager = (KeyguardManager) contextM30990oBRSAaY.getSystemService("keyguard");
                        if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (Process.myPid() == next.pid) {
                                        if (next.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) contextM30990oBRSAaY.getSystemService("power")) != null && powerManager.isScreenOn()) {
                                            Activity activityM30985RSAaYb = com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30985RSAaYb();
                                            if (activityM30985RSAaYb == null) {
                                                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("ContentFetchThread: no activity. Sleeping.");
                                                m30995oBRSAaY();
                                            } else {
                                                View viewFindViewById = null;
                                                try {
                                                    if (activityM30985RSAaYb.getWindow() != null && activityM30985RSAaYb.getWindow().getDecorView() != null) {
                                                        viewFindViewById = activityM30985RSAaYb.getWindow().getDecorView().findViewById(R.id.content);
                                                    }
                                                } catch (Exception e) {
                                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "ContentFetchTask.extractContent");
                                                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Failed getting root view of activity. Content not extracted.");
                                                }
                                                if (viewFindViewById != null) {
                                                    viewFindViewById.post(new zzbfm(this, viewFindViewById));
                                                }
                                            }
                                        }
                                        Thread.sleep(this.f29271LdHgwGPDjtfZsNJM * 1000);
                                    }
                                }
                            }
                        }
                        obj = this.f29261VOXoBRSAa;
                        synchronized (obj) {
                            while (this.f29269EcrQTnpuWeUz) {
                                try {
                                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("ContentFetchTask: waiting");
                                    obj.wait();
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("ContentFetchTask: sleeping");
                    m30995oBRSAaY();
                    Thread.sleep(this.f29271LdHgwGPDjtfZsNJM * 1000);
                } catch (InterruptedException e2) {
                    int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error in ContentFetchTask", e2);
                } catch (Exception e3) {
                    int i6 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error in ContentFetchTask", e3);
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e3, "ContentFetchTask.run");
                }
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "ContentFetchTask.isInForeground");
            }
            obj = this.f29261VOXoBRSAa;
            synchronized (obj) {
                while (this.f29269EcrQTnpuWeUz) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("ContentFetchTask: waiting");
                    obj.wait();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30991EcrQTnpuWeUzy(View view) {
        try {
            zzbfg zzbfgVar = new zzbfg(this.f29272jtfZsNJMlC, this.f29264zyhKqkFVO, this.f29259lCixm, this.f29266ZsNJMlCixm, this.f29260EcrQTnpuWeU, this.f29268Cixm, this.f29263XoBRSAaYbLdHgw, this.f29270YbLdHgw);
            Context contextM30990oBRSAaY = com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30990oBRSAaY();
            if (contextM30990oBRSAaY != null) {
                String str = this.f29265eUzyhK;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) view.getTag(contextM30990oBRSAaY.getResources().getIdentifier((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29701JMlC), "id", contextM30990oBRSAaY.getPackageName()));
                    if (str2 != null && str2.equals(str)) {
                        return;
                    }
                }
            }
            zzbfp zzbfpVarM30993ixm = m30993ixm(view, zzbfgVar);
            zzbfgVar.m30961lCixm();
            if (zzbfpVarM30993ixm.f29258zyhKqkFVOX == 0 && zzbfpVarM30993ixm.f29257EcrQTnpuWeUzy == 0) {
                return;
            }
            int i = zzbfpVarM30993ixm.f29257EcrQTnpuWeUzy;
            if (i == 0 && zzbfgVar.m30958DjtfZs() == 0) {
                return;
            }
            if (i == 0 && this.f29262RSAaY.m30972zyhKqkFVOX(zzbfgVar)) {
                return;
            }
            this.f29262RSAaY.m30971ixm(zzbfgVar);
        } catch (Exception e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Exception in fetchContentOnUIThread", e);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "ContentFetchTask.fetchContent");
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m30992RSAaYb(zzbfg zzbfgVar, WebView webView, String str, boolean z) {
        zzbfg zzbfgVar2;
        zzbfgVar.m30959RSAaYb();
        try {
            if (TextUtils.isEmpty(str)) {
                zzbfgVar2 = zzbfgVar;
            } else {
                String strOptString = new JSONObject(str).optString("text");
                if (this.f29267OXoBRSAa || TextUtils.isEmpty(webView.getTitle())) {
                    zzbfgVar2 = zzbfgVar;
                    zzbfgVar2.m30967jtfZsNJMlC(strOptString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(strOptString);
                    zzbfgVar.m30967jtfZsNJMlC(sb.toString(), z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                    zzbfgVar2 = zzbfgVar;
                }
            }
            if (zzbfgVar2.m30965zyhKqkFVOX()) {
                this.f29262RSAaY.m30970EcrQTnpuWeUzy(zzbfgVar2);
            }
        } catch (JSONException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Json string may be malformed.");
        } catch (Throwable th) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Failed to get webview content.", th);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "ContentFetchTask.processWebViewContent");
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbfp m30993ixm(View view, zzbfg zzbfgVar) {
        if (view == null) {
            return new zzbfp(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zzbfp(this, 0, 0);
            }
            zzbfgVar.m30968qkFVOXoBRSAaY(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zzbfp(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof zzcku)) {
            WebView webView = (WebView) view;
            zzbfgVar.m30969oBRSAaY();
            webView.post(new zzbfo(this, zzbfgVar, webView, globalVisibleRect));
            return new zzbfp(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new zzbfp(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            zzbfp zzbfpVarM30993ixm = m30993ixm(viewGroup.getChildAt(i3), zzbfgVar);
            i += zzbfpVarM30993ixm.f29258zyhKqkFVOX;
            i2 += zzbfpVarM30993ixm.f29257EcrQTnpuWeUzy;
        }
        return new zzbfp(this, i, i2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30994zyhKqkFVOX() {
        synchronized (this.f29261VOXoBRSAa) {
            try {
                if (this.f29273hKqkFVOX) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Content hash thread already started, quitting...");
                } else {
                    this.f29273hKqkFVOX = true;
                    start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m30995oBRSAaY() {
        synchronized (this.f29261VOXoBRSAa) {
            this.f29269EcrQTnpuWeUz = true;
            StringBuilder sb = new StringBuilder(40);
            sb.append("ContentFetchThread: paused, pause = ");
            sb.append(true);
            String string = sb.toString();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
        }
    }
}
