package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfss {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfuc f39870EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f39871RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f39872fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzfsn f39873lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzftd f39874ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AtomicInteger f39875puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f39876zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicBoolean f39877jtfZsNJMlC = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Clock f39878qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile ConnectivityManager f39879oBRSAaY;

    public zzfss(zzfuc zzfucVar, zzftd zzftdVar, Context context, Clock clock, zzfsn zzfsnVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        HashMap map = new HashMap();
        this.f39876zyhKqkFVOX = map;
        map.put(AdFormat.APP_OPEN_AD, new HashMap());
        map.put(AdFormat.INTERSTITIAL, new HashMap());
        map.put(AdFormat.REWARDED, new HashMap());
        this.f39870EcrQTnpuWeUzy = zzfucVar;
        this.f39874ixm = zzftdVar;
        this.f39871RSAaYb = context;
        this.f39878qkFVOXoBRSAaY = clock;
        this.f39873lCixm = zzfsnVar;
        this.f39872fZsNJMl = zzgVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m36160EcrQTnpuWeUzy(AdFormat adFormat, String str) {
        zzftk zzftkVar;
        Clock clock = this.f39878qkFVOXoBRSAaY;
        long jMo28736zyhKqkFVOX = clock.mo28736zyhKqkFVOX();
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (!map.containsKey(adFormat)) {
                    return false;
                }
                zzfub zzfubVar = (zzfub) ((Map) map.get(adFormat)).get(str);
                String strM36262EcrQTnpuWeU = zzfubVar == null ? null : zzfubVar.m36262EcrQTnpuWeU();
                boolean z = strM36262EcrQTnpuWeU != null && adFormat.equals(zzfubVar.m36281YbLdHgw());
                Long lValueOf = z ? Long.valueOf(clock.mo28736zyhKqkFVOX()) : null;
                if (zzfubVar == null) {
                    zzftkVar = null;
                } else {
                    zzftj zzftjVar = new zzftj(zzfubVar.m36259OXoBRS(), adFormat);
                    zzftjVar.m36238zyhKqkFVOX(str);
                    zzftkVar = new zzftk(zzftjVar, null);
                }
                this.f39874ixm.m36193RSAaYb(zzfubVar == null ? 0 : zzfubVar.m36257xb13f1487(), zzfubVar != null ? zzfubVar.m36292VOXoBRSAaYb() : 0, jMo28736zyhKqkFVOX, lValueOf, strM36262EcrQTnpuWeU, zzftkVar, "2");
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbgj m36162RSAaYb(String str) {
        return (zzbgj) m36171zyhKq(zzbgj.class, AdFormat.APP_OPEN_AD, str);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m36163fZsNJMl(int i) {
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(i);
        if (adFormatM26369RSAaYb == null) {
            return;
        }
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (map.containsKey(adFormatM26369RSAaYb)) {
                    Map map2 = (Map) map.get(adFormatM26369RSAaYb);
                    int size = map2.size();
                    if (size == 0) {
                        return;
                    }
                    zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(map2.values());
                    map2.clear();
                    int size2 = zzgwmVarM37560AaYbLdHgwGPDjtfZ.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        zzfub zzfubVar = (zzfub) zzgwmVarM37560AaYbLdHgwGPDjtfZ.get(i2);
                        if (zzfubVar != null) {
                            zzfubVar.m36294jtfZsNJMlC();
                            zzfsn zzfsnVar = this.f39873lCixm;
                            if (zzfsnVar != null) {
                                zzfsnVar.m36153qkFVOXoBRSAaY(zzfubVar);
                            }
                            zzfubVar.m36261zyhKq();
                            String strValueOf = String.valueOf(zzfubVar.m36272OXoBRSAa());
                            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Destroyed ad preloader for preloadId: ".concat(strValueOf));
                        }
                    }
                    String strConcat = "Destroyed all ad preloaders for ad format: ".concat(adFormatM26369RSAaYb.toString());
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(strConcat);
                    this.f39874ixm.m36192DjtfZs(this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), adFormatM26369RSAaYb, size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m36164lCixm(AdFormat adFormat, String str) {
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (!map.containsKey(adFormat)) {
                    return false;
                }
                zzfub zzfubVar = (zzfub) ((Map) map.get(adFormat)).remove(str);
                if (zzfubVar == null) {
                    return false;
                }
                zzfubVar.m36294jtfZsNJMlC();
                zzfsn zzfsnVar = this.f39873lCixm;
                if (zzfsnVar != null) {
                    zzfsnVar.m36153qkFVOXoBRSAaY(zzfubVar);
                }
                int iM36292VOXoBRSAaYb = zzfubVar.m36292VOXoBRSAaYb();
                zzfubVar.m36261zyhKq();
                this.f39874ixm.m36201qkFVOXoB(this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), str, zzfubVar.m36259OXoBRS(), adFormat, zzfubVar.m36257xb13f1487(), iM36292VOXoBRSAaYb);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m36165RSAaYbLdHgwGP(AdFormat adFormat) {
        int iMax;
        Map map = this.f39876zyhKqkFVOX;
        int size = map.containsKey(adFormat) ? ((Map) map.get(adFormat)).size() : 0;
        int iOrdinal = adFormat.ordinal();
        if (iOrdinal == 1) {
            iMax = Math.max(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29936YbLdHgwGPDjtfZsNJM)).intValue(), 1);
        } else if (iOrdinal == 2) {
            iMax = Math.max(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29504OXoB)).intValue(), 1);
        } else if (iOrdinal != 5) {
            iMax = 0;
        } else {
            iMax = Math.max(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29619RSAaYbLdH)).intValue(), 1);
        }
        return size < iMax;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m36161DjtfZs(boolean z) {
        ArrayList arrayList = new ArrayList();
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((Map) it.next()).values());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zzfub zzfubVar = (zzfub) arrayList.get(i);
            if (z) {
                zzfubVar.m36254lCixm();
            } else {
                zzfubVar.m36266zyhKqkFVO();
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzcci m36167ixm(String str) {
        return (zzcci) m36171zyhKq(zzcci.class, AdFormat.REWARDED, str);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Map m36168puWeUzyhK(int i) {
        HashMap map = new HashMap();
        Map map2 = this.f39876zyhKqkFVOX;
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(i);
        synchronized (map2) {
            if (adFormatM26369RSAaYb != null) {
                try {
                    if (map2.containsKey(adFormatM26369RSAaYb)) {
                        for (zzfub zzfubVar : ((Map) map2.get(adFormatM26369RSAaYb)).values()) {
                            map.put(zzfubVar.m36272OXoBRSAa(), zzfubVar.m36268eUzyhK());
                        }
                        this.f39874ixm.m36207zyhKq(adFormatM26369RSAaYb, this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), map.size());
                        return map;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m36169zyhKqkFVOX(String str, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar) {
        int iMo27246MlCixm;
        if (!this.f39877jtfZsNJMlC.getAndSet(true)) {
            if (this.f39879oBRSAaY == null) {
                synchronized (this) {
                    if (this.f39879oBRSAaY == null) {
                        try {
                            this.f39879oBRSAaY = (ConnectivityManager) this.f39871RSAaYb.getSystemService("connectivity");
                        } catch (ClassCastException e) {
                            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to get connectivity manager", e);
                        }
                    }
                }
            }
            if (!PlatformVersion.m28769RSAaYb() || this.f39879oBRSAaY == null) {
                this.f39875puWeUzyhK = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29687EcrQTnpuWeU)).intValue());
            } else {
                try {
                    this.f39879oBRSAaY.registerDefaultNetworkCallback(new zzfsq(this));
                } catch (RuntimeException e2) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to register network callback", e2);
                    this.f39875puWeUzyhK = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29687EcrQTnpuWeU)).intValue());
                }
            }
            com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(new zzfsr(this));
        }
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz);
        if (adFormatM26369RSAaYb == null) {
            return false;
        }
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (map.containsKey(adFormatM26369RSAaYb)) {
                    if (!((Map) map.get(adFormatM26369RSAaYb)).containsKey(str)) {
                        if (m36165RSAaYbLdHgwGP(adFormatM26369RSAaYb)) {
                            if (zzfpVar.f24133LdHgwGPDjtfZsNJM) {
                                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29625xb13f1487)).booleanValue() && (iMo27246MlCixm = this.f39872fZsNJMl.mo27246MlCixm()) > 0) {
                                    zzfpVar = zzfpVar.m26869x30d4d93a(iMo27246MlCixm);
                                }
                            }
                            zzfub zzfubVarM36295EcrQTnpuWeUzy = this.f39870EcrQTnpuWeUzy.m36295EcrQTnpuWeUzy(str, zzfpVar, zzceVar);
                            if (zzfubVarM36295EcrQTnpuWeUzy != null) {
                                AtomicInteger atomicInteger = this.f39875puWeUzyhK;
                                if (atomicInteger != null) {
                                    zzfubVarM36295EcrQTnpuWeUzy.m36265XoBRSAaYbLdHgw(atomicInteger.get());
                                }
                                zzftd zzftdVar = this.f39874ixm;
                                zzfubVarM36295EcrQTnpuWeUzy.m36277Cixm(zzftdVar);
                                synchronized (map) {
                                    if (!((Map) map.get(adFormatM26369RSAaYb)).containsKey(str) && m36165RSAaYbLdHgwGP(adFormatM26369RSAaYb)) {
                                        ((Map) map.get(adFormatM26369RSAaYb)).put(str, zzfubVarM36295EcrQTnpuWeUzy);
                                        zzfsn zzfsnVar = this.f39873lCixm;
                                        if (zzfsnVar != null) {
                                            zzfsnVar.m36151jtfZsNJMlC(str, adFormatM26369RSAaYb, zzfubVarM36295EcrQTnpuWeUzy);
                                        } else {
                                            zzfubVarM36295EcrQTnpuWeUzy.m36280EcrQTnpuWeUz();
                                        }
                                        zzftj zzftjVar = new zzftj(zzfpVar.f24134hKqkFVOX, adFormatM26369RSAaYb);
                                        zzftjVar.m36238zyhKqkFVOX(str);
                                        zzftdVar.m36205zyhKqkFVOX(zzfpVar.f24131RSAaY, this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), new zzftk(zzftjVar, null), "2");
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m36170YbLdHgwGPDjtfZsN(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30366hKqkFVOX)).booleanValue()) {
            m36161DjtfZs(z);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Object m36171zyhKq(Class cls, AdFormat adFormat, String str) {
        zzftd zzftdVar = this.f39874ixm;
        Clock clock = this.f39878qkFVOXoBRSAaY;
        zzftdVar.m36214oBRSAaY(clock.mo28736zyhKqkFVOX(), "2");
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (!map.containsKey(adFormat)) {
                    return null;
                }
                zzfub zzfubVar = (zzfub) ((Map) map.get(adFormat)).get(str);
                if (zzfubVar != null && adFormat.equals(zzfubVar.m36281YbLdHgw())) {
                    zzftj zzftjVar = new zzftj(zzfubVar.m36259OXoBRS(), zzfubVar.m36281YbLdHgw());
                    zzftjVar.m36238zyhKqkFVOX(str);
                    zzftk zzftkVar = new zzftk(zzftjVar, null);
                    zzftdVar.m36209jtfZsNJMlC(clock.mo28736zyhKqkFVOX(), zzftkVar, zzfubVar.m36257xb13f1487(), zzfubVar.m36292VOXoBRSAaYb(), "2");
                    try {
                        String strM36262EcrQTnpuWeU = zzfubVar.m36262EcrQTnpuWeU();
                        Object objM36285LdHgwGPDjtfZsNJM = zzfubVar.m36285LdHgwGPDjtfZsNJM();
                        Object objCast = objM36285LdHgwGPDjtfZsNJM == null ? null : cls.cast(objM36285LdHgwGPDjtfZsNJM);
                        if (objCast == null) {
                            return objCast;
                        }
                        zzftdVar.m36204puWeUzyhK(clock.mo28736zyhKqkFVOX(), zzfubVar.m36257xb13f1487(), zzfubVar.m36292VOXoBRSAaYb(), strM36262EcrQTnpuWeU, zzftkVar, "2");
                        return objCast;
                    } catch (ClassCastException e) {
                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "PreloadAdManager.pollAd");
                        com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Unable to cast ad to the requested type:".concat(cls.getName()), e);
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzfp m36172jtfZsNJMlC(AdFormat adFormat, String str) {
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (map.containsKey(adFormat)) {
                    zzfub zzfubVar = (zzfub) ((Map) map.get(adFormat)).get(str);
                    this.f39874ixm.m36200RSAaYbLdHgwGP(this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), str, zzfubVar == null ? null : zzfubVar.m36259OXoBRS(), adFormat, zzfubVar == null ? -1 : zzfubVar.m36257xb13f1487(), zzfubVar != null ? zzfubVar.m36292VOXoBRSAaYb() : -1);
                    if (zzfubVar != null) {
                        return zzfubVar.m36268eUzyhK();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m36173qkFVOXoBRSAaY(AdFormat adFormat, String str) {
        Map map = this.f39876zyhKqkFVOX;
        synchronized (map) {
            try {
                if (!map.containsKey(adFormat)) {
                    return 0;
                }
                zzfub zzfubVar = (zzfub) ((Map) map.get(adFormat)).get(str);
                int iM36292VOXoBRSAaYb = zzfubVar != null ? zzfubVar.m36292VOXoBRSAaYb() : 0;
                this.f39874ixm.m36195EcrQTnpuWeU(iM36292VOXoBRSAaYb, this.f39878qkFVOXoBRSAaY.mo28736zyhKqkFVOX(), str, zzfubVar == null ? null : zzfubVar.m36259OXoBRS(), adFormat, zzfubVar == null ? -1 : zzfubVar.m36257xb13f1487());
                return iM36292VOXoBRSAaYb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzbu m36174oBRSAaY(String str) {
        return (com.google.android.gms.ads.internal.client.zzbu) m36171zyhKq(com.google.android.gms.ads.internal.client.zzbu.class, AdFormat.INTERSTITIAL, str);
    }
}
