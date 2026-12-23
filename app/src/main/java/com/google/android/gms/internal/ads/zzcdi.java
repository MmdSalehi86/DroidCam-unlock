package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdi implements zzcdn {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final List f31364DjtfZs = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LinkedHashMap f31365EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zziij f31371zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f31373jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzcdk f31374qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f31375oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f31369ixm = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f31366RSAaYb = new ArrayList();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Object f31370puWeUzyhK = new Object();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public HashSet f31368lCixm = new HashSet();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f31367fZsNJMl = false;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f31372YbLdHgwGPDjtfZsN = false;

    public zzcdi(Context context, VersionInfoParcel versionInfoParcel, zzcdk zzcdkVar, String str, zzcdj zzcdjVar) {
        Preconditions.m28489zyhKq(zzcdkVar, "SafeBrowsing config is not present.");
        this.f31375oBRSAaY = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f31365EcrQTnpuWeUzy = new LinkedHashMap();
        this.f31374qkFVOXoBRSAaY = zzcdkVar;
        Iterator it = zzcdkVar.f31381LdHgwGPDjtfZsNJM.iterator();
        while (it.hasNext()) {
            this.f31368lCixm.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.f31368lCixm.remove("cookie".toLowerCase(Locale.ENGLISH));
        zziij zziijVarM39994RSAaYbLdHg = zzikn.m39994RSAaYbLdHg();
        zziijVarM39994RSAaYbLdHg.m39931Cixm(9);
        if (str != null) {
            zziijVarM39994RSAaYbLdHg.m39921XoBRSAaYbLdHgw(str);
            zziijVarM39994RSAaYbLdHg.m39922eUzyhK(str);
        }
        zziik zziikVarM39934SAaYbLdH = zziil.m39934SAaYbLdH();
        String str2 = this.f31374qkFVOXoBRSAaY.f31383hKqkFVOX;
        if (str2 != null) {
            zziikVarM39934SAaYbLdH.m39932Cixm(str2);
        }
        zziijVarM39994RSAaYbLdHg.m39927YbLdHgw((zziil) zziikVarM39934SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
        zzijz zzijzVarM39986SAaYbLdH = zzika.m39986SAaYbLdH();
        zzijzVarM39986SAaYbLdH.m39983eUzyhK(Wrappers.m28797zyhKqkFVOX(this.f31375oBRSAaY).m28795qkFVOXoBRSAaY());
        String str3 = versionInfoParcel.f24340hKqkFVOX;
        if (str3 != null) {
            zzijzVarM39986SAaYbLdH.m39984Cixm(str3);
        }
        long jM27850EcrQTnpuWeUzy = GoogleApiAvailabilityLight.m27849puWeUzyhK().m27850EcrQTnpuWeUzy(this.f31375oBRSAaY);
        if (jM27850EcrQTnpuWeUzy > 0) {
            zzijzVarM39986SAaYbLdH.m39982XoBRSAaYbLdHgw(jM27850EcrQTnpuWeUzy);
        }
        zziijVarM39994RSAaYbLdHg.m39930Cixm((zzika) zzijzVarM39986SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
        this.f31371zyhKqkFVOX = zziijVarM39994RSAaYbLdHg;
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final boolean zzc() {
        return this.f31374qkFVOXoBRSAaY.f31377VOXoBRSAa && !this.f31367fZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo32161RSAaYb() {
        synchronized (this.f31370puWeUzyhK) {
            this.f31365EcrQTnpuWeUzy.keySet();
            InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(Collections.EMPTY_MAP);
            zzhbe zzhbeVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzcde
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                    return this.f31359zyhKqkFVOX.m32164jtfZsNJMlC((Map) obj);
                }
            };
            zzhcg zzhcgVar = zzcfr.f31540puWeUzyhK;
            InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M37807zyhKqkFVOX, zzhbeVar, zzhcgVar);
            InterfaceFutureC0647g3 interfaceFutureC0647g3M37800lCixm = zzhbw.m37800lCixm(interfaceFutureC0647g3M37798fZsNJMl, 10L, TimeUnit.SECONDS, zzcfr.f31538RSAaYb);
            zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M37798fZsNJMl, new zzcdd(this, interfaceFutureC0647g3M37800lCixm), zzhcgVar);
            f31364DjtfZs.add(interfaceFutureC0647g3M37800lCixm);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo32162ixm(String str, Map map, int i) {
        synchronized (this.f31370puWeUzyhK) {
            if (i == 3) {
                try {
                    this.f31372YbLdHgwGPDjtfZsN = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            LinkedHashMap linkedHashMap = this.f31365EcrQTnpuWeUzy;
            if (linkedHashMap.containsKey(str)) {
                if (i == 3) {
                    ((zzijx) linkedHashMap.get(str)).m39968OXoBRS(4);
                }
                return;
            }
            zzijx zzijxVarM39974Cixm = zzijy.m39974Cixm();
            int iM39967zyhKqkFVOX = zzijw.m39967zyhKqkFVOX(i);
            if (iM39967zyhKqkFVOX != 0) {
                zzijxVarM39974Cixm.m39968OXoBRS(iM39967zyhKqkFVOX);
            }
            zzijxVarM39974Cixm.m39971Cixm(linkedHashMap.size());
            zzijxVarM39974Cixm.m39969XoBRSAaYbLdHgw(str);
            zziiw zziiwVarM39948SAaYbLdH = zziiz.m39948SAaYbLdH();
            if (!this.f31368lCixm.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.f31368lCixm.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zziiu zziiuVarM39942SAaYbLdH = zziiv.m39942SAaYbLdH();
                        zziiuVarM39942SAaYbLdH.m39940Cixm(zzida.m39345ZsNJMlCixm(str2));
                        zziiuVarM39942SAaYbLdH.m39939XoBRSAaYbLdHgw(zzida.m39345ZsNJMlCixm(str3));
                        zziiwVarM39948SAaYbLdH.m39945Cixm((zziiv) zziiuVarM39942SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
                    }
                }
            }
            zzijxVarM39974Cixm.m39970eUzyhK((zziiz) zziiwVarM39948SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
            linkedHashMap.put(str, zzijxVarM39974Cixm);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcdk mo32163zyhKqkFVOX() {
        return this.f31374qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo32165xm(String str) {
        synchronized (this.f31370puWeUzyhK) {
            try {
                if (str == null) {
                    this.f31371zyhKqkFVOX.m39920zyhKq();
                } else {
                    this.f31371zyhKqkFVOX.m39925sNJMlCixm(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m32166oBRSAaY(Bitmap bitmap) {
        zzicz zziczVarM39342RSAaYb = zzida.m39342RSAaYb();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zziczVarM39342RSAaYb);
        synchronized (this.f31370puWeUzyhK) {
            zziij zziijVar = this.f31371zyhKqkFVOX;
            zzijr zzijrVarM39963SAaYbLdH = zzijt.m39963SAaYbLdH();
            zzijrVarM39963SAaYbLdH.m39959XoBRSAaYbLdHgw(zziczVarM39342RSAaYb.m39340zyhKqkFVOX());
            zzijrVarM39963SAaYbLdH.m39961Cixm("image/png");
            zzijrVarM39963SAaYbLdH.m39960eUzyhK(2);
            zziijVar.m39924YbLdHgwGPDjtfZsN((zzijt) zzijrVarM39963SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo32160EcrQTnpuWeUzy(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.f31374qkFVOXoBRSAaY.f31377VOXoBRSAa && !this.f31367fZsNJMl) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e) {
                        e = e;
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e3) {
                        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb(hMPwF.QKrCbW, e3);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzcdm.m32169zyhKqkFVOX("Failed to capture the webview bitmap.");
                return;
            }
            this.f31367fZsNJMl = true;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31363hKqkFVOX.m32166oBRSAaY(bitmap);
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                zzcfr.f31541zyhKqkFVOX.execute(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m32164jtfZsNJMlC(Map map) {
        int length;
        zzijx zzijxVar;
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        Object obj = this.f31370puWeUzyhK;
                        synchronized (obj) {
                            try {
                                length = jSONArrayOptJSONArray.length();
                                synchronized (obj) {
                                    zzijxVar = (zzijx) this.f31365EcrQTnpuWeUzy.get(str);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (zzijxVar == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
                            sb.append("Cannot find the corresponding resource object for ");
                            sb.append(str);
                            zzcdm.m32169zyhKqkFVOX(sb.toString());
                        } else {
                            for (int i = 0; i < length; i++) {
                                zzijxVar.m39972YbLdHgw(jSONArrayOptJSONArray.getJSONObject(i).getString("threat_type"));
                            }
                            this.f31373jtfZsNJMlC = (length > 0) | this.f31373jtfZsNJMlC;
                        }
                    }
                }
            } catch (JSONException e) {
                if (((Boolean) zzbky.f30592zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Failed to get SafeBrowsing metadata", e);
                }
                return zzhbw.m37805ixm(new Exception(xBrkh.vEXHctQYKFqWGK));
            }
        }
        if (this.f31373jtfZsNJMlC) {
            synchronized (this.f31370puWeUzyhK) {
                this.f31371zyhKqkFVOX.m39931Cixm(10);
            }
        }
        boolean z = this.f31373jtfZsNJMlC;
        if (!(z && this.f31374qkFVOXoBRSAaY.f31379zyhKqkFVO) && (!(this.f31372YbLdHgwGPDjtfZsN && this.f31374qkFVOXoBRSAaY.f31382jtfZsNJMlC) && (z || !this.f31374qkFVOXoBRSAaY.f31378RSAaY))) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        synchronized (this.f31370puWeUzyhK) {
            try {
                Iterator it = this.f31365EcrQTnpuWeUzy.values().iterator();
                while (it.hasNext()) {
                    this.f31371zyhKqkFVOX.m39918xb13f1487((zzijy) ((zzijx) it.next()).m39587LdHgwGPDjtfZsNJM());
                }
                zziij zziijVar = this.f31371zyhKqkFVOX;
                zziijVar.m39923x6428a58a(this.f31369ixm);
                zziijVar.m39928ixm(this.f31366RSAaYb);
                if (zzcdm.m32168EcrQTnpuWeUzy()) {
                    String strM39926Cixm = zziijVar.m39926Cixm();
                    String strM39929VOXoBRSAaYb = zziijVar.m39929VOXoBRSAaYb();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strM39926Cixm).length() + 38 + String.valueOf(strM39929VOXoBRSAaYb).length() + 15);
                    sb2.append("Sending SB report\n  url: ");
                    sb2.append(strM39926Cixm);
                    sb2.append("\n  clickUrl: ");
                    sb2.append(strM39929VOXoBRSAaYb);
                    sb2.append("\n  resources: \n");
                    StringBuilder sb3 = new StringBuilder(sb2.toString());
                    for (zzijy zzijyVar : zziijVar.m39919OXoBRS()) {
                        sb3.append("    [");
                        sb3.append(zzijyVar.m39979zyhK());
                        sb3.append("] ");
                        sb3.append(zzijyVar.m39978SAaYbLdH());
                    }
                    zzcdm.m32169zyhKqkFVOX(sb3.toString());
                }
                InterfaceFutureC0647g3 interfaceFutureC0647g3M27143EcrQTnpuWeUzy = new com.google.android.gms.ads.internal.util.zzbl(this.f31375oBRSAaY).m27143EcrQTnpuWeUzy(1, this.f31374qkFVOXoBRSAaY.f31380EcrQTnpuWeUz, null, ((zzikn) zziijVar.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl());
                if (zzcdm.m32168EcrQTnpuWeUzy()) {
                    interfaceFutureC0647g3M27143EcrQTnpuWeUzy.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcdg
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            List list = zzcdi.f31364DjtfZs;
                            zzcdm.m32169zyhKqkFVOX("Pinged SB successfully.");
                        }
                    }, zzcfr.f31541zyhKqkFVOX);
                }
                interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN = zzhbw.m37808YbLdHgwGPDjtfZsN(interfaceFutureC0647g3M27143EcrQTnpuWeUzy, new zzgta() { // from class: com.google.android.gms.internal.ads.zzcdf
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj2) {
                        List list = zzcdi.f31364DjtfZs;
                        return null;
                    }
                }, zzcfr.f31540puWeUzyhK);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN;
    }
}
