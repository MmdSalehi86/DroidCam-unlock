package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwc extends zzfvy {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Long f40132jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map f40133qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public WebView f40134oBRSAaY;

    public zzfwc(String str, Map map, String str2) {
        super(str);
        this.f40132jtfZsNJMlC = null;
        this.f40133qkFVOXoBRSAaY = map;
    }

    @Override // com.google.android.gms.internal.ads.zzfvy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo36406EcrQTnpuWeUzy() {
        super.mo36406EcrQTnpuWeUzy();
        new Handler().postDelayed(new zzfwb(this), Math.max(4000 - (this.f40132jtfZsNJMlC == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f40132jtfZsNJMlC.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f40134oBRSAaY = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfvy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo36416zyhKqkFVOX() {
        WebView webView = new WebView(zzfvn.m36375zyhKqkFVOX().m36376EcrQTnpuWeUzy());
        this.f40134oBRSAaY = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f40134oBRSAaY.getSettings().setAllowContentAccess(false);
        this.f40134oBRSAaY.getSettings().setAllowFileAccess(false);
        this.f40134oBRSAaY.setWebViewClient(new zzfwa(this));
        m36414ixm(this.f40134oBRSAaY);
        zzfvp.m36379YbLdHgwGPDjtfZsN(this.f40134oBRSAaY, null);
        Map map = this.f40133qkFVOXoBRSAaY;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.f40132jtfZsNJMlC = Long.valueOf(System.nanoTime());
    }

    @Override // com.google.android.gms.internal.ads.zzfvy
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo36417YbLdHgwGPDjtfZsN(zzfuo zzfuoVar, zzfum zzfumVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapM36321oBRSAaY = zzfumVar.m36321oBRSAaY();
        Iterator it = mapM36321oBRSAaY.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        m36407DjtfZs(zzfuoVar, zzfumVar, jSONObject);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ WebView m36422zyhKqkFVOX() {
        return this.f40134oBRSAaY;
    }
}
