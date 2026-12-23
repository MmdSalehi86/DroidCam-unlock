package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfsn {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ScheduledFuture f39860ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Clock f39861puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f39862zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ScheduledExecutorService f39863jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzftd f39864qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicBoolean f39858EcrQTnpuWeUzy = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f39859RSAaYb = new LinkedHashMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AtomicBoolean f39865oBRSAaY = new AtomicBoolean(false);

    public zzfsn(com.google.android.gms.ads.internal.util.zzg zzgVar, ScheduledExecutorService scheduledExecutorService, zzftd zzftdVar, Clock clock) {
        this.f39862zyhKqkFVOX = zzgVar;
        this.f39863jtfZsNJMlC = scheduledExecutorService;
        this.f39864qkFVOXoBRSAaY = zzftdVar;
        this.f39861puWeUzyhK = clock;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static String m36131DjtfZsNJMl(String str, AdFormat adFormat) {
        return String.format("%s:%s", str, adFormat);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36132EcrQTnpuWeUzy(zzfub zzfubVar) {
        int i = 1;
        if (zzfubVar.m36292VOXoBRSAaYb() <= 0 && !zzfubVar.m36273YbLdHgwGPDjtfZsN()) {
            i = 0;
        }
        m36156oBRSAaY(zzfubVar, i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36134RSAaYb(zzfub zzfubVar, boolean z) {
        if (z) {
            this.f39864qkFVOXoBRSAaY.m36202ixm(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29847x6428a58a)).longValue(), zzfubVar.m36281YbLdHgw(), zzfubVar.m36272OXoBRSAa(), zzfubVar.m36259OXoBRS());
        } else {
            this.f39864qkFVOXoBRSAaY.m36197lCixm(this.f39861puWeUzyhK.mo28736zyhKqkFVOX(), zzfubVar.m36281YbLdHgw(), zzfubVar.m36272OXoBRSAa(), zzfubVar.m36259OXoBRS());
        }
        m36137lCixm();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m36135fZsNJMl(zzfub zzfubVar) {
        m36148YbLdHgwGPDjtfZsN(zzfubVar, 1);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m36136EcrQTnpuWeU(zzfub zzfubVar) {
        m36147zyhKqkFVOX(zzfubVar);
        m36140sNJMlCixm(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30287tfZsNJMlCixm)).longValue());
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m36148YbLdHgwGPDjtfZsN(zzfub zzfubVar, int i) {
        this.f39864qkFVOXoBRSAaY.m36212OXoBRSAaYbL(this.f39861puWeUzyhK.mo28736zyhKqkFVOX(), zzfubVar.m36272OXoBRSAa(), zzfubVar.m36259OXoBRS(), zzfubVar.m36281YbLdHgw(), zzfubVar.m36257xb13f1487(), zzfubVar.m36292VOXoBRSAaYb(), i, m36146puWeUzyhK(), m36154OXoBRSAaYbL());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m36139lCixm(zzfub zzfubVar) {
        boolean z;
        AdFormat adFormatM36281YbLdHgw = zzfubVar.m36281YbLdHgw();
        if (adFormatM36281YbLdHgw == null) {
            return true;
        }
        Map map = this.f39859RSAaYb;
        synchronized (map) {
            z = !map.containsKey(m36131DjtfZsNJMl(zzfubVar.m36272OXoBRSAa(), adFormatM36281YbLdHgw));
        }
        return z;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m36140sNJMlCixm(long j) {
        if (this.f39865oBRSAaY.compareAndSet(false, true)) {
            synchronized (this) {
                try {
                    if (j > 0) {
                        this.f39860ixm = this.f39863jtfZsNJMlC.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsh
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f39849hKqkFVOX.m36142qkFVOXoB();
                            }
                        }, j, TimeUnit.MILLISECONDS);
                    } else {
                        this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsg
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f39848hKqkFVOX.m36133DjtfZs();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m36143ixm(final zzfub zzfubVar) {
        if (zzfubVar.m36292VOXoBRSAaYb() > 0 || zzfubVar.m36273YbLdHgwGPDjtfZsN()) {
            this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfse
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39844hKqkFVOX.m36135fZsNJMl(zzfubVar);
                }
            });
        }
        this.f39858EcrQTnpuWeUzy.set(true);
        synchronized (this) {
            try {
                ScheduledFuture scheduledFuture = this.f39860ixm;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f39860ixm = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f39865oBRSAaY.set(true);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m36144ixm(zzfub zzfubVar) {
        if (m36139lCixm(zzfubVar)) {
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30251Cixm)).booleanValue()) {
            m36143ixm(zzfubVar);
            return;
        }
        long jM36279ixm = zzfubVar.m36279ixm();
        if (jM36279ixm <= 0) {
            m36132EcrQTnpuWeUzy(zzfubVar);
            return;
        }
        m36143ixm(zzfubVar);
        synchronized (this) {
            this.f39860ixm = this.f39863jtfZsNJMlC.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39857hKqkFVOX.m36137lCixm();
                }
            }, jM36279ixm, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m36145EcrQTnpuWeUz() {
        int size;
        Map map = this.f39859RSAaYb;
        synchronized (map) {
            size = map.size();
        }
        this.f39864qkFVOXoBRSAaY.m36199DjtfZsNJMl(this.f39861puWeUzyhK.mo28736zyhKqkFVOX(), m36154OXoBRSAaYbL(), size);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m36146puWeUzyhK() {
        zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ;
        Map map = this.f39859RSAaYb;
        synchronized (map) {
            zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(map.values());
        }
        int size = zzgwmVarM37560AaYbLdHgwGPDjtfZ.size();
        int iM36293Cixm = 0;
        for (int i = 0; i < size; i++) {
            iM36293Cixm += ((zzfub) zzgwmVarM37560AaYbLdHgwGPDjtfZ.get(i)).m36293Cixm();
        }
        return iM36293Cixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m36147zyhKqkFVOX(zzfub zzfubVar) {
        if (this.f39858EcrQTnpuWeUzy.get() || zzfubVar.m36292VOXoBRSAaYb() != 0 || !zzfubVar.m36276sNJMlCixm()) {
            return false;
        }
        zzfubVar.m36263VOXoBRSAa();
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m36149zyhKq() {
        zzfub zzfubVar;
        zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ;
        if (this.f39858EcrQTnpuWeUzy.get()) {
            return;
        }
        synchronized (this) {
            zzfubVar = null;
            this.f39860ixm = null;
        }
        int iM36154OXoBRSAaYbL = m36154OXoBRSAaYbL();
        if (m36146puWeUzyhK() < iM36154OXoBRSAaYbL || m36152xm()) {
            Map map = this.f39859RSAaYb;
            synchronized (map) {
                zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(map.values());
            }
            int size = zzgwmVarM37560AaYbLdHgwGPDjtfZ.size();
            double d = Double.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                zzfub zzfubVar2 = (zzfub) zzgwmVarM37560AaYbLdHgwGPDjtfZ.get(i);
                if (zzfubVar2.m36276sNJMlCixm()) {
                    double dM36292VOXoBRSAaYb = ((double) zzfubVar2.m36292VOXoBRSAaYb()) / ((double) zzfubVar2.m36257xb13f1487());
                    if (dM36292VOXoBRSAaYb < d) {
                        d = dM36292VOXoBRSAaYb;
                    }
                    if (dM36292VOXoBRSAaYb < d) {
                        zzfubVar = zzfubVar2;
                    }
                }
            }
            if (zzfubVar != null) {
                zzfubVar.m36263VOXoBRSAa();
                if (zzfubVar.m36292VOXoBRSAaYb() > 0) {
                    this.f39864qkFVOXoBRSAaY.m36213zyhKqkFVOX(this.f39861puWeUzyhK.mo28736zyhKqkFVOX(), zzfubVar.m36272OXoBRSAa(), zzfubVar.m36259OXoBRS(), zzfubVar.m36281YbLdHgw(), zzfubVar.m36257xb13f1487(), zzfubVar.m36292VOXoBRSAaYb(), m36146puWeUzyhK(), iM36154OXoBRSAaYbL);
                }
            }
            if (m36146puWeUzyhK() >= iM36154OXoBRSAaYbL) {
                m36145EcrQTnpuWeUz();
            }
            if (m36146puWeUzyhK() < iM36154OXoBRSAaYbL || m36152xm()) {
                if (m36152xm()) {
                    this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsi
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f39850hKqkFVOX.m36149zyhKq();
                        }
                    });
                    return;
                }
                synchronized (this) {
                    this.f39860ixm = this.f39863jtfZsNJMlC.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsj
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f39851hKqkFVOX.m36141RSAaYbLdHgwGP();
                        }
                    }, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29935YbLdHgwG)).longValue(), TimeUnit.MILLISECONDS);
                }
                return;
            }
        } else {
            m36145EcrQTnpuWeUz();
        }
        this.f39865oBRSAaY.set(false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m36151jtfZsNJMlC(String str, AdFormat adFormat, final zzfub zzfubVar) {
        Map map = this.f39859RSAaYb;
        String strM36131DjtfZsNJMl = m36131DjtfZsNJMl(str, adFormat);
        synchronized (map) {
            if (map.containsKey(strM36131DjtfZsNJMl)) {
                return;
            }
            map.put(strM36131DjtfZsNJMl, zzfubVar);
            this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39853hKqkFVOX.m36136EcrQTnpuWeU(zzfubVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m36152xm() {
        zzgwm zzgwmVarM37560AaYbLdHgwGPDjtfZ;
        Map map = this.f39859RSAaYb;
        synchronized (map) {
            zzgwmVarM37560AaYbLdHgwGPDjtfZ = zzgwm.m37560AaYbLdHgwGPDjtfZ(map.values());
        }
        int size = zzgwmVarM37560AaYbLdHgwGPDjtfZ.size();
        for (int i = 0; i < size; i++) {
            zzfub zzfubVar = (zzfub) zzgwmVarM37560AaYbLdHgwGPDjtfZ.get(i);
            if (zzfubVar.m36292VOXoBRSAaYb() == 0 && zzfubVar.m36276sNJMlCixm()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m36153qkFVOXoBRSAaY(final zzfub zzfubVar) {
        AdFormat adFormatM36281YbLdHgw = zzfubVar.m36281YbLdHgw();
        if (adFormatM36281YbLdHgw == null) {
            return;
        }
        String strM36131DjtfZsNJMl = m36131DjtfZsNJMl(zzfubVar.m36272OXoBRSAa(), adFormatM36281YbLdHgw);
        Map map = this.f39859RSAaYb;
        synchronized (map) {
            if (map.containsKey(strM36131DjtfZsNJMl)) {
                map.remove(strM36131DjtfZsNJMl);
                final int iM36293Cixm = zzfubVar.m36293Cixm();
                this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsl
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f39856hKqkFVOX.m36155zyhKqkFVOX(iM36293Cixm, zzfubVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m36154OXoBRSAaYbL() {
        int iMo27215fZsNJMlCixm = this.f39862zyhKqkFVOX.mo27215fZsNJMlCixm();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29675OXoBRS)).booleanValue() && iMo27215fZsNJMlCixm > 0) {
            return iMo27215fZsNJMlCixm;
        }
        return ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29715LdHgwGPDjtfZ)).intValue();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m36155zyhKqkFVOX(int i, zzfub zzfubVar) {
        if (i > 0) {
            m36148YbLdHgwGPDjtfZsN(zzfubVar, i);
        }
        m36140sNJMlCixm(0L);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m36156oBRSAaY(final zzfub zzfubVar, final int i) {
        if (m36139lCixm(zzfubVar)) {
            return;
        }
        if (i > 0) {
            this.f39863jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39847hKqkFVOX.m36148YbLdHgwGPDjtfZsN(zzfubVar, i);
                }
            });
        }
        if (!m36147zyhKqkFVOX(zzfubVar)) {
            m36140sNJMlCixm(0L);
        } else {
            m36140sNJMlCixm(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30287tfZsNJMlCixm)).longValue());
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m36137lCixm() {
        this.f39858EcrQTnpuWeUzy.set(false);
        m36149zyhKq();
    }
}
