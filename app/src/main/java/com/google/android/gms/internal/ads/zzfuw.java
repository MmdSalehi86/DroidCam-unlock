package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfuw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final WebView f40062EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final HashMap f40063RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzfwz f40064ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfuy f40065zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfvm f40066oBRSAaY;

    public zzfuw(zzfuy zzfuyVar, WebView webView, boolean z) {
        HashMap map = new HashMap();
        this.f40063RSAaYb = map;
        this.f40066oBRSAaY = new zzfvm();
        zzfwi.m36440zyhKqkFVOX();
        this.f40065zyhKqkFVOX = zzfuyVar;
        this.f40062EcrQTnpuWeUzy = webView;
        if (m36331ixm() != webView) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((zzfuk) it.next()).mo36307EcrQTnpuWeUzy(webView);
            }
            this.f40064ixm = new zzfwz(webView);
        }
        if (!WebViewFeature.m15540zyhKqkFVOX("WEB_MESSAGE_LISTENER")) {
            throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
        }
        m36335oBRSAaY();
        WebViewCompat.m15526EcrQTnpuWeUzy(this.f40062EcrQTnpuWeUzy, "omidJsSessionService", new HashSet(Arrays.asList("*")), new zzfuu(this));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzfuw m36328zyhKqkFVOX(zzfuy zzfuyVar, WebView webView, boolean z) {
        return new zzfuw(zzfuyVar, webView, true);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36329EcrQTnpuWeUzy(zzfuv zzfuvVar) {
        Iterator it = this.f40063RSAaYb.values().iterator();
        while (it.hasNext()) {
            ((zzfuk) it.next()).mo36309ixm();
        }
        Timer timer = new Timer();
        timer.schedule(new zzfut(this, zzfuvVar, timer), 1000L);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36330RSAaYb(View view, zzfur zzfurVar, String str) {
        Iterator it = this.f40063RSAaYb.values().iterator();
        while (it.hasNext()) {
            ((zzfuk) it.next()).mo36308RSAaYb(view, zzfurVar, "Ad overlay");
        }
        this.f40066oBRSAaY.m36372EcrQTnpuWeUzy(view, zzfurVar, "Ad overlay");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final View m36331ixm() {
        zzfwz zzfwzVar = this.f40064ixm;
        if (zzfwzVar == null) {
            return null;
        }
        return (View) zzfwzVar.get();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m36335oBRSAaY() {
        WebViewCompat.m15527DjtfZs(this.f40062EcrQTnpuWeUzy, "omidJsSessionService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m36333jtfZsNJMlC(String str) {
        zzfup zzfupVar = zzfup.DEFINED_BY_JAVASCRIPT;
        zzfus zzfusVar = zzfus.DEFINED_BY_JAVASCRIPT;
        zzfux zzfuxVar = zzfux.JAVASCRIPT;
        zzfuo zzfuoVar = new zzfuo(zzful.m36311zyhKqkFVOX(zzfupVar, zzfusVar, zzfuxVar, zzfuxVar, false), zzfum.m36314zyhKqkFVOX(this.f40065zyhKqkFVOX, this.f40062EcrQTnpuWeUzy, null, null), str);
        this.f40063RSAaYb.put(str, zzfuoVar);
        zzfuoVar.mo36307EcrQTnpuWeUzy(m36331ixm());
        for (zzfvl zzfvlVar : this.f40066oBRSAaY.m36374zyhKqkFVOX()) {
            zzfuoVar.mo36308RSAaYb((View) zzfvlVar.m36371zyhKqkFVOX().get(), zzfvlVar.m36370ixm(), zzfvlVar.m36369RSAaYb());
        }
        zzfuoVar.mo36310zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m36334qkFVOXoBRSAaY(String str) {
        HashMap map = this.f40063RSAaYb;
        zzfuk zzfukVar = (zzfuk) map.get(str);
        if (zzfukVar != null) {
            zzfukVar.mo36309ixm();
            map.remove(str);
        }
    }
}
