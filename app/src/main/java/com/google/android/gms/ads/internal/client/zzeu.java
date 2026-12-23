package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbrp;
import com.google.android.gms.internal.ads.zzbrx;
import com.google.android.gms.internal.ads.zzbry;
import com.google.android.gms.internal.ads.zzbuy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeu {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Set f24096qkFVOXoB = new HashSet(Arrays.asList(AdFormat.APP_OPEN_AD, AdFormat.INTERSTITIAL, AdFormat.REWARDED));

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static zzeu f24097zyhKq;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzey f24098EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzcy f24101fZsNJMl;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzel f24103ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzem f24105zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f24100RSAaYb = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object f24109oBRSAaY = new Object();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f24108qkFVOXoBRSAaY = false;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f24104puWeUzyhK = false;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Object f24102lCixm = new Object();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public OnAdInspectorClosedListener f24106YbLdHgwGPDjtfZsN = null;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public RequestConfiguration f24099DjtfZs = new RequestConfiguration.Builder().m26431zyhKqkFVOX();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayList f24107jtfZsNJMlC = new ArrayList();

    private zzeu() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InitializationStatus m26815EcrQTnpuWeUzy(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzbrp zzbrpVar = (zzbrp) it.next();
            map.put(zzbrpVar.f30825hKqkFVOX, new zzbrx(zzbrpVar.f30824EcrQTnpuWeUz ? AdapterStatus.State.READY : AdapterStatus.State.NOT_READY, zzbrpVar.f30823RSAaY, zzbrpVar.f30822VOXoBRSAa));
        }
        return new zzbry(map);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static zzeu m26817jtfZsNJMlC() {
        zzeu zzeuVar;
        synchronized (zzeu.class) {
            try {
                if (f24097zyhKq == null) {
                    f24097zyhKq = new zzeu();
                }
                zzeuVar = f24097zyhKq;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzeuVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m26818DjtfZs(String str) {
        synchronized (this.f24102lCixm) {
            m26832oBRSAaY(null);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m26819RSAaYb(Context context) {
        if (this.f24101fZsNJMl == null) {
            this.f24101fZsNJMl = (zzcy) new zzat(zzay.m26556EcrQTnpuWeUzy(), context).m26553RSAaYb(context, false);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final RequestConfiguration m26820fZsNJMl() {
        return this.f24099DjtfZs;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList m26821EcrQTnpuWeU() {
        return this.f24107jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final InitializationStatus m26822lCixm() {
        synchronized (this.f24102lCixm) {
            Preconditions.m28492OXoBRSAaYbL(this.f24101fZsNJMl != null, "MobileAds.initialize() must be called prior to getting initialization status.");
            zzcy zzcyVar = this.f24101fZsNJMl;
            if (zzcyVar == null) {
                return new InitializationStatus() { // from class: com.google.android.gms.ads.internal.client.zzeq
                };
            }
            try {
                return m26815EcrQTnpuWeUzy(zzcyVar.mo26677DjtfZs());
            } catch (RemoteException unused) {
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Unable to get Initialization status.");
                return new InitializationStatus() { // from class: com.google.android.gms.ads.internal.client.zzeq
                };
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ Object m26823RSAaYbLdHgwGP() {
        return this.f24100RSAaYb;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ void m26824qkFVOXoB(String str) {
        synchronized (this.f24102lCixm) {
            m26832oBRSAaY(null);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m26825ixm(RequestConfiguration requestConfiguration) {
        zzcy zzcyVar = this.f24101fZsNJMl;
        if (zzcyVar == null) {
            return;
        }
        try {
            zzcyVar.mo26682m(new zzfr(requestConfiguration));
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to set request configuration parcel.", e);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m26826puWeUzyhK() {
        synchronized (this.f24100RSAaYb) {
            this.f24104puWeUzyhK = false;
            this.f24108qkFVOXoBRSAaY = false;
            this.f24107jtfZsNJMlC.clear();
        }
        synchronized (this.f24102lCixm) {
            try {
                zzcy zzcyVar = this.f24101fZsNJMl;
                if (zzcyVar != null) {
                    zzcyVar.mo26681zyhKqkFVO();
                }
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to stop the SDK.", e);
            }
            this.f24101fZsNJMl = null;
            zzem zzemVar = this.f24105zyhKqkFVOX;
            if (zzemVar != null) {
                zzemVar.m27760zyhKqkFVOX();
                this.f24105zyhKqkFVOX = null;
            }
            zzey zzeyVar = this.f24098EcrQTnpuWeUzy;
            if (zzeyVar != null) {
                zzeyVar.m27760zyhKqkFVOX();
                this.f24098EcrQTnpuWeUzy = null;
            }
            zzel zzelVar = this.f24103ixm;
            if (zzelVar != null) {
                zzelVar.m27760zyhKqkFVOX();
                this.f24103ixm = null;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ OnAdInspectorClosedListener m26827zyhKqkFVOX() {
        return this.f24106YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m26828YbLdHgwGPDjtfZsN(String str) {
        synchronized (this.f24102lCixm) {
            Preconditions.m28492OXoBRSAaYbL(this.f24101fZsNJMl != null, "MobileAds.initialize() must be called prior to setting the plugin.");
            zzcy zzcyVar = this.f24101fZsNJMl;
            if (zzcyVar == null) {
                return;
            }
            try {
                zzcyVar.mo26679Cixm(str);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to set plugin.", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a2 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:26:0x0034, B:28:0x003b, B:33:0x0053, B:35:0x005c, B:40:0x006f, B:42:0x0080, B:44:0x0092, B:51:0x00d5, B:52:0x00ea, B:45:0x00a2, B:47:0x00b0, B:49:0x00c2, B:50:0x00cd, B:37:0x0064, B:39:0x006a), top: B:60:0x0034, inners: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m26829qkFVOXoBRSAaY(Context context, String str, OnInitializationCompleteListener onInitializationCompleteListener) {
        synchronized (this.f24100RSAaYb) {
            try {
                if (this.f24108qkFVOXoBRSAaY) {
                    if (onInitializationCompleteListener != null) {
                        this.f24107jtfZsNJMlC.add(onInitializationCompleteListener);
                    }
                    return;
                }
                if (this.f24104puWeUzyhK) {
                    if (onInitializationCompleteListener != null) {
                        onInitializationCompleteListener.mo22713zyhKqkFVOX(m26822lCixm());
                    }
                    return;
                }
                this.f24108qkFVOXoBRSAaY = true;
                if (onInitializationCompleteListener != null) {
                    this.f24107jtfZsNJMlC.add(onInitializationCompleteListener);
                }
                if (context == null) {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
                synchronized (this.f24102lCixm) {
                    byte[] bArr = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    try {
                        try {
                            m26819RSAaYb(context);
                            zzcy zzcyVar = this.f24101fZsNJMl;
                            if (zzcyVar != null) {
                                zzcyVar.mo26678fZsNJMlCixm(new zzet(this, bArr));
                                this.f24101fZsNJMl.mo26680x7af84746(new zzbuy());
                            }
                            if (this.f24099DjtfZs.m26428ixm() != -1 || this.f24099DjtfZs.m26427RSAaYb() != -1) {
                                m26825ixm(this.f24099DjtfZs);
                            }
                        } catch (RemoteException e) {
                            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("MobileAdsSettingManager initialization failed", e);
                        }
                        zzbiq.m31383zyhKqkFVOX(context);
                        if (((Boolean) zzbko.f30538zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
                            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30020puWeUzy)).booleanValue()) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Initializing on bg thread");
                                ThreadPoolExecutor threadPoolExecutor = com.google.android.gms.ads.internal.util.client.zzb.f24344zyhKqkFVOX;
                                final Object[] objArr3 = objArr2 == true ? 1 : 0;
                                threadPoolExecutor.execute(new Runnable(objArr3) { // from class: com.google.android.gms.ads.internal.client.zzer
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f24094hKqkFVOX.m26818DjtfZs(null);
                                    }
                                });
                            } else if (((Boolean) zzbko.f30532EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
                                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30020puWeUzy)).booleanValue()) {
                                    ExecutorService executorService = com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy;
                                    final Object[] objArr4 = objArr == true ? 1 : 0;
                                    executorService.execute(new Runnable(objArr4) { // from class: com.google.android.gms.ads.internal.client.zzep
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            this.f24092hKqkFVOX.m26824qkFVOXoB(null);
                                        }
                                    });
                                } else {
                                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Initializing on calling thread");
                                    m26832oBRSAaY(null);
                                }
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Initializing on calling thread");
                                m26832oBRSAaY(null);
                            }
                        } else if (((Boolean) zzbko.f30532EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
                            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30020puWeUzy)).booleanValue()) {
                                ExecutorService executorService2 = com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy;
                                final String objArr5 = objArr == true ? 1 : 0;
                                executorService2.execute(new Runnable(objArr5) { // from class: com.google.android.gms.ads.internal.client.zzep
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f24092hKqkFVOX.m26824qkFVOXoB(null);
                                    }
                                });
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Initializing on calling thread");
                                m26832oBRSAaY(null);
                            }
                        } else {
                            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Initializing on calling thread");
                            m26832oBRSAaY(null);
                        }
                        this.f24105zyhKqkFVOX = new zzem(context);
                        this.f24098EcrQTnpuWeUzy = new zzey(context);
                        this.f24103ixm = new zzel(context);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m26830OXoBRSAaYbL(boolean z) {
        this.f24104puWeUzyhK = true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m26831zyhKqkFVOX(boolean z) {
        this.f24108qkFVOXoBRSAaY = false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m26832oBRSAaY(String str) {
        zzcy zzcyVar = this.f24101fZsNJMl;
        if (zzcyVar == null) {
            return;
        }
        try {
            zzcyVar.mo26683ixm();
            this.f24101fZsNJMl.mo26684fZsNJMl(null, ObjectWrapper.m28858xa7fb02d5(null));
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("MobileAdsSettingManager initialization failed", e);
        }
    }
}
