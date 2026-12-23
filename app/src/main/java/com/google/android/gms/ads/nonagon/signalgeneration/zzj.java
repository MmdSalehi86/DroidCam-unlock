package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkv;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzdzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdzq f24958RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f24959ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ExecutorService f24961oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f24960zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f24957EcrQTnpuWeUzy = new HashMap();

    public zzj(Context context, zzdzq zzdzqVar, ExecutorService executorService) {
        this.f24959ixm = context;
        this.f24958RSAaYb = zzdzqVar;
        this.f24961oBRSAaY = executorService;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m27692EcrQTnpuWeUzy(final Object obj, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        final Pair pair = new Pair(queryInfoGenerationCallback, Long.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()));
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzi
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f24956hKqkFVOX.m27693RSAaYb(obj, pair);
            }
        });
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m27693RSAaYb(Object obj, Pair pair) {
        boolean zAcceptThirdPartyCookies = false;
        if (obj instanceof WebView) {
            CookieManager cookieManagerMo27329zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27329zyhKqkFVOX(this.f24959ixm);
            if (cookieManagerMo27329zyhKqkFVOX != null) {
                zAcceptThirdPartyCookies = cookieManagerMo27329zyhKqkFVOX.acceptThirdPartyCookies((WebView) obj);
            }
        }
        Map map = this.f24960zyhKqkFVOX;
        Boolean boolValueOf = Boolean.valueOf(zAcceptThirdPartyCookies);
        zzl zzlVar = (zzl) map.get(boolValueOf);
        if (zzlVar != null && !zzlVar.m27706ixm()) {
            m27694fZsNJMl(zzlVar, pair, true);
            return;
        }
        Map map2 = this.f24957EcrQTnpuWeUzy;
        List arrayList = (List) map2.get(boolValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map2.put(boolValueOf, arrayList);
        }
        arrayList.add(pair);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m27694fZsNJMl(zzl zzlVar, Pair pair, boolean z) {
        zzlVar.m27708jtfZsNJMlC();
        QueryInfo queryInfoM27707zyhKqkFVOX = zzlVar.m27707zyhKqkFVOX();
        if (queryInfoM27707zyhKqkFVOX != null) {
            ((QueryInfoGenerationCallback) pair.first).mo27685EcrQTnpuWeUzy(queryInfoM27707zyhKqkFVOX);
        } else {
            ((QueryInfoGenerationCallback) pair.first).mo27686zyhKqkFVOX(zzlVar.m27704EcrQTnpuWeUzy());
        }
        zzv.m27734oBRSAaY(this.f24958RSAaYb, null, "sgpcr", new Pair("se", "query_g"), new Pair("ad_format", AdFormat.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("lat_ms", Long.toString(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(z)), new Pair("sgpc_rs", Boolean.toString(zzlVar.m27707zyhKqkFVOX() != null)));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m27701oBRSAaY(boolean z, boolean z2) throws Throwable {
        Throwable th;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("query_info_type", "requester_type_6");
                bundle.putBoolean("accept_3p_cookie", z);
                Map map = this.f24960zyhKqkFVOX;
                Boolean boolValueOf = Boolean.valueOf(z);
                zzl zzlVar = (zzl) map.get(boolValueOf);
                int iM27705RSAaYb = 0;
                if (z2 && zzlVar != null) {
                    try {
                        iM27705RSAaYb = zzlVar.m27705RSAaYb() + 1;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                zzl zzlVar2 = (zzl) map.get(boolValueOf);
                final zzk zzkVar = new zzk(this, z, iM27705RSAaYb, zzlVar2 == null ? null : Boolean.valueOf(zzlVar2.m27709oBRSAaY()), this.f24958RSAaYb);
                final AdRequest adRequestM26383qkFVOXoB = ((AdRequest.Builder) new AdRequest.Builder().m26356ixm(AdMobAdapter.class, bundle)).m26383qkFVOXoB();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29536TnpuWeUzyhKq)).booleanValue()) {
                    this.f24961oBRSAaY.submit(new Callable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzh
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.f24953zyhKqkFVOX.m27700qkFVOXoBRSAaY(adRequestM26383qkFVOXoB, zzkVar);
                        }
                    });
                } else {
                    QueryInfo.m27762zyhKqkFVOX(this.f24959ixm, AdFormat.BANNER, adRequestM26383qkFVOXoB, zzkVar);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m27696ixm(final boolean z, zzl zzlVar) {
        try {
            Map map = this.f24960zyhKqkFVOX;
            Boolean boolValueOf = Boolean.valueOf(z);
            zzl zzlVar2 = (zzl) map.get(boolValueOf);
            if (zzlVar2 == null || zzlVar2.m27706ixm() || zzlVar2.m27707zyhKqkFVOX() == null || zzlVar.m27707zyhKqkFVOX() != null) {
                map.put(boolValueOf, zzlVar);
            }
            long jLongValue = (zzlVar.m27707zyhKqkFVOX() != null ? (Long) zzbkv.f30580jtfZsNJMlC.m31482oBRSAaY() : (Long) zzbkv.f30581qkFVOXoBRSAaY.m31482oBRSAaY()).longValue();
            final boolean z2 = zzlVar.m27707zyhKqkFVOX() == null;
            zzcfr.f31538RSAaYb.schedule(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    this.f24948hKqkFVOX.m27701oBRSAaY(z, z2);
                }
            }, jLongValue, TimeUnit.SECONDS);
            Map map2 = this.f24957EcrQTnpuWeUzy;
            List list = (List) map2.get(boolValueOf);
            map2.put(boolValueOf, new ArrayList());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m27694fZsNJMl(zzlVar, (Pair) it.next(), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m27697puWeUzyhK(final boolean z) {
        Map map = this.f24957EcrQTnpuWeUzy;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (map.containsKey(boolValueOf)) {
            return;
        }
        map.put(boolValueOf, new ArrayList());
        this.f24961oBRSAaY.submit(new Runnable() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                this.f24950hKqkFVOX.m27699jtfZsNJMlC(z);
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m27698zyhKqkFVOX() {
        m27697puWeUzyhK(true);
        m27697puWeUzyhK(false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m27699jtfZsNJMlC(boolean z) throws Throwable {
        m27701oBRSAaY(z, false);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ Object m27700qkFVOXoBRSAaY(AdRequest adRequest, zzk zzkVar) {
        QueryInfo.m27762zyhKqkFVOX(this.f24959ixm, AdFormat.BANNER, adRequest, zzkVar);
        return Boolean.TRUE;
    }
}
