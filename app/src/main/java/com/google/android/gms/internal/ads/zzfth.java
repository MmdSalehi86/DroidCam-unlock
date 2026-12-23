package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfth {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzftd f39916RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AtomicInteger f39917lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfuc f39918ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Clock f39919puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile ConnectivityManager f39921jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f39923oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AtomicBoolean f39922qkFVOXoBRSAaY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConcurrentMap f39920zyhKqkFVOX = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentMap f39915EcrQTnpuWeUzy = new ConcurrentHashMap();

    public zzfth(zzfuc zzfucVar, zzftd zzftdVar, Context context, Clock clock) {
        this.f39918ixm = zzfucVar;
        this.f39916RSAaYb = zzftdVar;
        this.f39923oBRSAaY = context;
        this.f39919puWeUzyhK = clock;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m36217puWeUzyhK(String str, AdFormat adFormat) {
        String strName = adFormat == null ? "NULL" : adFormat.name();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strName).length());
        sb.append(str);
        sb.append("#");
        sb.append(strName);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized boolean m36218EcrQTnpuWeUzy(String str) {
        return m36224RSAaYbLdHgwGP(str, AdFormat.REWARDED);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m36221fZsNJMl(boolean z) {
        try {
            if (z) {
                Iterator it = this.f39920zyhKqkFVOX.values().iterator();
                while (it.hasNext()) {
                    ((zzfub) it.next()).m36254lCixm();
                }
            } else {
                Iterator it2 = this.f39920zyhKqkFVOX.values().iterator();
                while (it2.hasNext()) {
                    ((zzfub) it2.next()).m36266zyhKqkFVO();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized boolean m36220RSAaYb(String str) {
        return m36224RSAaYbLdHgwGP(str, AdFormat.APP_OPEN_AD);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final synchronized Object m36222EcrQTnpuWeU(Class cls, String str, AdFormat adFormat) {
        zzftk zzftkVar = new zzftk(new zzftj(str, adFormat), null);
        zzftd zzftdVar = this.f39916RSAaYb;
        Clock clock = this.f39919puWeUzyhK;
        zzftdVar.m36209jtfZsNJMlC(clock.mo28736zyhKqkFVOX(), zzftkVar, -1, -1, "1");
        zzfub zzfubVarM36232zyhKqkFVOX = m36232zyhKqkFVOX(str, adFormat);
        if (zzfubVarM36232zyhKqkFVOX == null) {
            return null;
        }
        try {
            String strM36262EcrQTnpuWeU = zzfubVarM36232zyhKqkFVOX.m36262EcrQTnpuWeU();
            Object objM36285LdHgwGPDjtfZsNJM = zzfubVarM36232zyhKqkFVOX.m36285LdHgwGPDjtfZsNJM();
            Object objCast = objM36285LdHgwGPDjtfZsNJM == null ? null : cls.cast(objM36285LdHgwGPDjtfZsNJM);
            if (objCast != null) {
                zzftdVar.m36204puWeUzyhK(clock.mo28736zyhKqkFVOX(), zzfubVarM36232zyhKqkFVOX.m36257xb13f1487(), zzfubVarM36232zyhKqkFVOX.m36292VOXoBRSAaYb(), strM36262EcrQTnpuWeU, zzftkVar, "1");
            }
            return objCast;
        } catch (ClassCastException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "PreloadAdManager.pollAd");
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Unable to cast ad to the requested type:".concat(cls.getName()), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final synchronized boolean m36224RSAaYbLdHgwGP(String str, AdFormat adFormat) {
        boolean z;
        try {
            Clock clock = this.f39919puWeUzyhK;
            long jMo28736zyhKqkFVOX = clock.mo28736zyhKqkFVOX();
            zzfub zzfubVarM36232zyhKqkFVOX = m36232zyhKqkFVOX(str, adFormat);
            int iM36292VOXoBRSAaYb = 0;
            z = zzfubVarM36232zyhKqkFVOX != null && zzfubVarM36232zyhKqkFVOX.m36264RSAaY();
            Long lValueOf = z ? Long.valueOf(clock.mo28736zyhKqkFVOX()) : null;
            zzftk zzftkVar = new zzftk(new zzftj(str, adFormat), null);
            zzftd zzftdVar = this.f39916RSAaYb;
            int iM36257xb13f1487 = zzfubVarM36232zyhKqkFVOX == null ? 0 : zzfubVarM36232zyhKqkFVOX.m36257xb13f1487();
            if (zzfubVarM36232zyhKqkFVOX != null) {
                iM36292VOXoBRSAaYb = zzfubVarM36232zyhKqkFVOX.m36292VOXoBRSAaYb();
            }
            zzftdVar.m36193RSAaYb(iM36257xb13f1487, iM36292VOXoBRSAaYb, jMo28736zyhKqkFVOX, lValueOf, zzfubVarM36232zyhKqkFVOX != null ? zzfubVarM36232zyhKqkFVOX.m36262EcrQTnpuWeU() : null, zzftkVar, "1");
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f4 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:3:0x0001, B:4:0x000f, B:6:0x0015, B:8:0x0034, B:10:0x003a, B:13:0x0049, B:14:0x004f, B:16:0x0057, B:18:0x0063, B:19:0x0072, B:20:0x0076, B:21:0x007a, B:22:0x0084, B:24:0x008a, B:26:0x009c, B:27:0x00b1, B:28:0x00bb, B:30:0x00c1, B:32:0x00e2, B:35:0x00f7, B:37:0x00fd, B:34:0x00f4), top: B:43:0x0001 }] */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized List m36225qkFVOXoB(List list) {
        ArrayList arrayList;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.ads.internal.client.zzfp zzfpVar = (com.google.android.gms.ads.internal.client.zzfp) it.next();
                String strM36217puWeUzyhK = m36217puWeUzyhK(zzfpVar.f24134hKqkFVOX, AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz));
                hashSet.add(strM36217puWeUzyhK);
                ConcurrentMap concurrentMap = this.f39920zyhKqkFVOX;
                zzfub zzfubVar = (zzfub) concurrentMap.get(strM36217puWeUzyhK);
                if (zzfubVar == null) {
                    ConcurrentMap concurrentMap2 = this.f39915EcrQTnpuWeUzy;
                    if (concurrentMap2.containsKey(strM36217puWeUzyhK)) {
                        zzfub zzfubVar2 = (zzfub) concurrentMap2.get(strM36217puWeUzyhK);
                        if (zzfubVar2.m36269ZsNJMlCixm(zzfpVar)) {
                            zzfubVar2.m36283zyhKqkFVOX(zzfpVar.f24131RSAaY);
                            zzfubVar2.m36254lCixm();
                            concurrentMap.put(strM36217puWeUzyhK, zzfubVar2);
                            concurrentMap2.remove(strM36217puWeUzyhK);
                        } else {
                            arrayList.add(zzfpVar);
                        }
                    } else {
                        arrayList.add(zzfpVar);
                    }
                } else if (zzfubVar.m36269ZsNJMlCixm(zzfpVar)) {
                    zzfubVar.m36283zyhKqkFVOX(zzfpVar.f24131RSAaY);
                } else {
                    this.f39915EcrQTnpuWeUzy.put(strM36217puWeUzyhK, zzfubVar);
                    concurrentMap.remove(strM36217puWeUzyhK);
                    arrayList.add(zzfpVar);
                }
            }
            Iterator it2 = this.f39920zyhKqkFVOX.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.f39915EcrQTnpuWeUzy.put((String) entry.getKey(), (zzfub) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.f39915EcrQTnpuWeUzy.entrySet().iterator();
            while (it3.hasNext()) {
                zzfub zzfubVar3 = (zzfub) ((Map.Entry) it3.next()).getValue();
                zzfubVar3.m36294jtfZsNJMlC();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29689VOXoBRSAa)).booleanValue()) {
                    zzfubVar3.m36261zyhKq();
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29729RSAaY)).booleanValue()) {
                        zzfubVar3.m36261zyhKq();
                    }
                }
                if (!zzfubVar3.m36264RSAaY()) {
                    it3.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized zzcci m36226ixm(String str) {
        return (zzcci) m36222EcrQTnpuWeU(zzcci.class, str, AdFormat.REWARDED);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m36227zyhKqkFVOX(List list, com.google.android.gms.ads.internal.client.zzcb zzcbVar) {
        try {
            if (!this.f39922qkFVOXoBRSAaY.getAndSet(true)) {
                if (this.f39921jtfZsNJMlC == null) {
                    synchronized (this) {
                        if (this.f39921jtfZsNJMlC == null) {
                            try {
                                this.f39921jtfZsNJMlC = (ConnectivityManager) this.f39923oBRSAaY.getSystemService("connectivity");
                            } catch (ClassCastException e) {
                                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to get connectivity manager", e);
                            }
                        }
                    }
                }
                if (!PlatformVersion.m28769RSAaYb() || this.f39921jtfZsNJMlC == null) {
                    this.f39917lCixm = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29687EcrQTnpuWeU)).intValue());
                } else {
                    try {
                        this.f39921jtfZsNJMlC.registerDefaultNetworkCallback(new zzftg(this));
                    } catch (RuntimeException e2) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to register network callback", e2);
                        this.f39917lCixm = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29687EcrQTnpuWeU)).intValue());
                    }
                }
                com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(new zzftf(this));
            }
            List<com.google.android.gms.ads.internal.client.zzfp> listM36225qkFVOXoB = m36225qkFVOXoB(list);
            EnumMap enumMap = new EnumMap(AdFormat.class);
            for (com.google.android.gms.ads.internal.client.zzfp zzfpVar : listM36225qkFVOXoB) {
                String str = zzfpVar.f24134hKqkFVOX;
                AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz);
                zzfub zzfubVarM36297zyhKqkFVOX = this.f39918ixm.m36297zyhKqkFVOX(zzfpVar, zzcbVar);
                if (adFormatM26369RSAaYb != null && zzfubVarM36297zyhKqkFVOX != null) {
                    AtomicInteger atomicInteger = this.f39917lCixm;
                    if (atomicInteger != null) {
                        zzfubVarM36297zyhKqkFVOX.m36265XoBRSAaYbLdHgw(atomicInteger.get());
                    }
                    zzftd zzftdVar = this.f39916RSAaYb;
                    zzfubVarM36297zyhKqkFVOX.m36277Cixm(zzftdVar);
                    m36229zyhKq(m36217puWeUzyhK(str, adFormatM26369RSAaYb), zzfubVarM36297zyhKqkFVOX);
                    enumMap.put(adFormatM26369RSAaYb, Integer.valueOf(((Integer) com.google.android.gms.ads.internal.util.client.zzf.m27002RSAaYbLdHgwGP(enumMap, adFormatM26369RSAaYb, 0)).intValue() + 1));
                    zzftdVar.m36205zyhKqkFVOX(zzfpVar.f24131RSAaY, this.f39919puWeUzyhK.mo28736zyhKqkFVOX(), new zzftk(new zzftj(str, adFormatM26369RSAaYb), null), "1");
                }
            }
            this.f39916RSAaYb.m36191EcrQTnpuWeUzy(enumMap, this.f39919puWeUzyhK.mo28736zyhKqkFVOX(), "1");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m36223lCixm(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30366hKqkFVOX)).booleanValue()) {
            m36221fZsNJMl(z);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final synchronized void m36229zyhKq(String str, zzfub zzfubVar) {
        zzfubVar.m36280EcrQTnpuWeUz();
        this.f39920zyhKqkFVOX.put(str, zzfubVar);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized boolean m36230jtfZsNJMlC(String str) {
        return m36224RSAaYbLdHgwGP(str, AdFormat.INTERSTITIAL);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized com.google.android.gms.ads.internal.client.zzbu m36231qkFVOXoBRSAaY(String str) {
        return (com.google.android.gms.ads.internal.client.zzbu) m36222EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zzbu.class, str, AdFormat.INTERSTITIAL);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final synchronized zzfub m36232zyhKqkFVOX(String str, AdFormat adFormat) {
        return (zzfub) this.f39920zyhKqkFVOX.get(m36217puWeUzyhK(str, adFormat));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized zzbgj m36233oBRSAaY(String str) {
        return (zzbgj) m36222EcrQTnpuWeU(zzbgj.class, str, AdFormat.APP_OPEN_AD);
    }
}
