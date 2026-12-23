package com.dev47apps.obsdroidcam;

import android.text.TextUtils;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵙Ñᒒaⲅê㸔ã㒉æᐼYⶬÐ㬒b㣹Ó㺬Lᎌd㩻Hᱣìᾡgἂw㜋á㷃G㞡P, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class aYbLdHgwGP implements KqkFVOXoB {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Object f23400qkFVOXoB = new Object();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final ThreadFactory f23401zyhKq = new zyhKqkFVOX();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C2216oBRSA f23402EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final List f23403DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Kp f23404RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public String f23405fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ExecutorService f23406lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C0530dc f23407ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ExecutorService f23408puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final sNJMlCixm f23409zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Set f23410YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final C0194Ce f23411jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Object f23412qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C2282gwGPDjtfZsNJMl f23413oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵙Ñᒒaⲅê㸔ã㒉æᐼYⶬÐ㬒b㣹Ó㺬Lᎌd㩻Hᱣìᾡgἂw㜋á㷃G㞡P$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static /* synthetic */ class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final /* synthetic */ int[] f23414EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f23415zyhKqkFVOX;

        static {
            int[] iArr = new int[Fm.EcrQTnpuWeUzy.values().length];
            f23414EcrQTnpuWeUzy = iArr;
            try {
                iArr[Fm.EcrQTnpuWeUzy.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23414EcrQTnpuWeUzy[Fm.EcrQTnpuWeUzy.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23414EcrQTnpuWeUzy[Fm.EcrQTnpuWeUzy.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC1001o.EcrQTnpuWeUzy.values().length];
            f23415zyhKqkFVOX = iArr2;
            try {
                iArr2[AbstractC1001o.EcrQTnpuWeUzy.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23415zyhKqkFVOX[AbstractC1001o.EcrQTnpuWeUzy.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵙Ñᒒaⲅê㸔ã㒉æᐼYⶬÐ㬒b㣹Ó㺬Lᎌd㩻Hᱣìᾡgἂw㜋á㷃G㞡P$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements ThreadFactory {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final AtomicInteger f23416zyhKqkFVOX = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f23416zyhKqkFVOX.getAndIncrement())));
        }
    }

    public aYbLdHgwGP(sNJMlCixm snjmlcixm, InterfaceC0364Yd interfaceC0364Yd) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f23401zyhKq), snjmlcixm, new C2216oBRSA(snjmlcixm.m22351fZsNJMl(), interfaceC0364Yd), new C0530dc(snjmlcixm), Kp.m17975ixm(), new C2282gwGPDjtfZsNJMl(snjmlcixm), new C0194Ce());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static aYbLdHgwGP m25821DjtfZs() {
        return m25822qkFVOXoB(sNJMlCixm.m22345YbLdHgwGPDjtfZsN());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static aYbLdHgwGP m25822qkFVOXoB(sNJMlCixm snjmlcixm) {
        Preconditions.m28476EcrQTnpuWeUzy(snjmlcixm != null, "Null is not a valid value of FirebaseApp.");
        return (aYbLdHgwGP) snjmlcixm.m22352lCixm(KqkFVOXoB.class);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m25824RSAaYb(InterfaceC0850kk interfaceC0850kk) {
        synchronized (this.f23412qkFVOXoBRSAaY) {
            this.f23403DjtfZs.add(interfaceC0850kk);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized String m25825fZsNJMl() {
        return this.f23405fZsNJMl;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public String m25826EcrQTnpuWeU() {
        return this.f23409zyhKqkFVOX.m22355qkFVOXoB().m24406oBRSAaY();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String m25827lCixm() {
        return this.f23409zyhKqkFVOX.m22355qkFVOXoB().m24405ixm();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m25828lCixm(Exception exc) {
        synchronized (this.f23412qkFVOXoBRSAaY) {
            try {
                Iterator it = this.f23403DjtfZs.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC0850kk) it.next()).mo20656zyhKqkFVOX(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final synchronized void m25829sNJMlCixm(String str) {
        this.f23405fZsNJMl = str;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final String m25830DjtfZsNJMl(AbstractC0574ec abstractC0574ec) {
        if ((!this.f23409zyhKqkFVOX.m22350DjtfZs().equals("CHIME_ANDROID_SDK") && !this.f23409zyhKqkFVOX.m22356ixm()) || !abstractC0574ec.m20139qkFVOXoB()) {
            return this.f23411jtfZsNJMlC.m17179zyhKqkFVOX();
        }
        String strM25445jtfZsNJMlC = this.f23413oBRSAaY.m25445jtfZsNJMlC();
        return TextUtils.isEmpty(strM25445jtfZsNJMlC) ? this.f23411jtfZsNJMlC.m17179zyhKqkFVOX() : strM25445jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final AbstractC0574ec m25832ixm(AbstractC0574ec abstractC0574ec) throws C2294Cixm {
        AbstractC1001o abstractC1001oM25324RSAaYb = this.f23402EcrQTnpuWeUzy.m25324RSAaYb(m25834puWeUzyhK(), abstractC0574ec.mo20133RSAaYb(), m25826EcrQTnpuWeU(), m25827lCixm(), (abstractC0574ec.mo20133RSAaYb() == null || abstractC0574ec.mo20133RSAaYb().length() != 11) ? null : this.f23413oBRSAaY.m25442lCixm());
        int i = EcrQTnpuWeUzy.f23415zyhKqkFVOX[abstractC1001oM25324RSAaYb.mo20918oBRSAaY().ordinal()];
        if (i == 1) {
            return abstractC0574ec.m20137DjtfZsNJMl(abstractC1001oM25324RSAaYb.mo20916ixm(), abstractC1001oM25324RSAaYb.mo20915RSAaYb(), this.f23404RSAaYb.m17978EcrQTnpuWeUzy(), abstractC1001oM25324RSAaYb.mo20914EcrQTnpuWeUzy().mo17524ixm(), abstractC1001oM25324RSAaYb.mo20914EcrQTnpuWeUzy().mo17523RSAaYb());
        }
        if (i == 2) {
            return abstractC0574ec.m20148zyhKqkFVOX("BAD CONFIG");
        }
        throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Task m25833ixm() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m25824RSAaYb(new UzyhKqkFVO(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String m25834puWeUzyhK() {
        return this.f23409zyhKqkFVOX.m22355qkFVOXoB().m24403EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Task m25835YbLdHgwGPDjtfZsN() {
        m25841OXoBRSAaYbL();
        String strM25825fZsNJMl = m25825fZsNJMl();
        if (strM25825fZsNJMl != null) {
            return Tasks.forResult(strM25825fZsNJMl);
        }
        Task taskM25833ixm = m25833ixm();
        this.f23408puWeUzyhK.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᘂà㾜ZᒳèၔÙᐒs㒞N㜿JᘉÀ㽋ðᔻM㱻éヱúエl
            @Override // java.lang.Runnable
            public final void run() {
                this.f20958hKqkFVOX.m25838jtfZsNJMlC(false);
            }
        });
        return taskM25833ixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final AbstractC0574ec m25836zyhKq() {
        AbstractC0574ec abstractC0574ecM20004RSAaYb;
        synchronized (f23400qkFVOXoB) {
            try {
                vIEc viecM22141zyhKqkFVOX = vIEc.m22141zyhKqkFVOX(this.f23409zyhKqkFVOX.m22351fZsNJMl(), "generatefid.lock");
                try {
                    abstractC0574ecM20004RSAaYb = this.f23407ixm.m20004RSAaYb();
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                } catch (Throwable th) {
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC0574ecM20004RSAaYb;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final synchronized void m25837AaYbLdHgwGPDjtfZ(AbstractC0574ec abstractC0574ec, AbstractC0574ec abstractC0574ec2) {
        if (this.f23410YbLdHgwGPDjtfZsN.size() != 0 && !abstractC0574ec.mo20133RSAaYb().equals(abstractC0574ec2.mo20133RSAaYb())) {
            Iterator it = this.f23410YbLdHgwGPDjtfZsN.iterator();
            if (it.hasNext()) {
                AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
                abstractC0574ec2.mo20133RSAaYb();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m25838jtfZsNJMlC(final boolean z) {
        AbstractC0574ec abstractC0574ecM25831RSAaYbLdHgwGP = m25831RSAaYbLdHgwGP();
        if (z) {
            abstractC0574ecM25831RSAaYbLdHgwGP = abstractC0574ecM25831RSAaYbLdHgwGP.m20135EcrQTnpuWeU();
        }
        m25839xm(abstractC0574ecM25831RSAaYbLdHgwGP);
        this.f23406lCixm.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.㘿ð㒑Mᒚé㲰ú㨸l㞜þ㿱ù㟚ò㒠ÿ㟐Cᣀµ㰠ñ㷈åᄖiጔxᵣmዸËᆒë
            @Override // java.lang.Runnable
            public final void run() {
                this.f22766hKqkFVOX.m25843oBRSAaY(z);
            }
        });
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m25839xm(AbstractC0574ec abstractC0574ec) {
        synchronized (this.f23412qkFVOXoBRSAaY) {
            try {
                Iterator it = this.f23403DjtfZs.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC0850kk) it.next()).mo20655EcrQTnpuWeUzy(abstractC0574ec)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AbstractC0574ec m25840qkFVOXoBRSAaY(AbstractC0574ec abstractC0574ec) throws C2294Cixm {
        Fm fmM25331oBRSAaY = this.f23402EcrQTnpuWeUzy.m25331oBRSAaY(m25834puWeUzyhK(), abstractC0574ec.mo20133RSAaYb(), m25826EcrQTnpuWeU(), abstractC0574ec.mo20145jtfZsNJMlC());
        int i = EcrQTnpuWeUzy.f23414EcrQTnpuWeUzy[fmM25331oBRSAaY.mo17522EcrQTnpuWeUzy().ordinal()];
        if (i == 1) {
            return abstractC0574ec.m20138RSAaYbLdHgwGP(fmM25331oBRSAaY.mo17524ixm(), fmM25331oBRSAaY.mo17523RSAaYb(), this.f23404RSAaYb.m17978EcrQTnpuWeUzy());
        }
        if (i == 2) {
            return abstractC0574ec.m20148zyhKqkFVOX("BAD CONFIG");
        }
        if (i != 3) {
            throw new C2294Cixm("Firebase Installations Service is unavailable. Please try again later.", C2294Cixm.zyhKqkFVOX.UNAVAILABLE);
        }
        m25829sNJMlCixm(null);
        return abstractC0574ec.m20147OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m25841OXoBRSAaYbL() {
        Preconditions.m28486puWeUzyhK(m25827lCixm(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m28486puWeUzyhK(m25826EcrQTnpuWeU(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m28486puWeUzyhK(m25834puWeUzyhK(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m28476EcrQTnpuWeUzy(Kp.m17976puWeUzyhK(m25827lCixm()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m28476EcrQTnpuWeUzy(Kp.m17977qkFVOXoBRSAaY(m25834puWeUzyhK()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m25842zyhKqkFVOX(AbstractC0574ec abstractC0574ec) {
        synchronized (f23400qkFVOXoB) {
            try {
                vIEc viecM22141zyhKqkFVOX = vIEc.m22141zyhKqkFVOX(this.f23409zyhKqkFVOX.m22351fZsNJMl(), "generatefid.lock");
                try {
                    this.f23407ixm.m20003EcrQTnpuWeUzy(abstractC0574ec);
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                } catch (Throwable th) {
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m25843oBRSAaY(boolean z) {
        AbstractC0574ec abstractC0574ecM25832ixm;
        AbstractC0574ec abstractC0574ecM25836zyhKq = m25836zyhKq();
        try {
            if (abstractC0574ecM25836zyhKq.m20136lCixm() || abstractC0574ecM25836zyhKq.m20132DjtfZs()) {
                abstractC0574ecM25832ixm = m25832ixm(abstractC0574ecM25836zyhKq);
            } else {
                if (!z && !this.f23404RSAaYb.m17980jtfZsNJMlC(abstractC0574ecM25836zyhKq)) {
                    return;
                }
                abstractC0574ecM25832ixm = m25840qkFVOXoBRSAaY(abstractC0574ecM25836zyhKq);
            }
            m25842zyhKqkFVOX(abstractC0574ecM25832ixm);
            m25837AaYbLdHgwGPDjtfZ(abstractC0574ecM25836zyhKq, abstractC0574ecM25832ixm);
            if (abstractC0574ecM25832ixm.m20143YbLdHgwGPDjtfZsN()) {
                m25829sNJMlCixm(abstractC0574ecM25832ixm.mo20133RSAaYb());
            }
            if (abstractC0574ecM25832ixm.m20136lCixm()) {
                m25828lCixm(new C2294Cixm(C2294Cixm.zyhKqkFVOX.BAD_CONFIG));
            } else if (abstractC0574ecM25832ixm.m20134fZsNJMl()) {
                m25828lCixm(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m25839xm(abstractC0574ecM25832ixm);
            }
        } catch (C2294Cixm e) {
            m25828lCixm(e);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final AbstractC0574ec m25831RSAaYbLdHgwGP() {
        AbstractC0574ec abstractC0574ecM20004RSAaYb;
        synchronized (f23400qkFVOXoB) {
            try {
                vIEc viecM22141zyhKqkFVOX = vIEc.m22141zyhKqkFVOX(this.f23409zyhKqkFVOX.m22351fZsNJMl(), IlwauBJaofeFM.rXrhCTwDxmctn);
                try {
                    abstractC0574ecM20004RSAaYb = this.f23407ixm.m20004RSAaYb();
                    if (abstractC0574ecM20004RSAaYb.m20134fZsNJMl()) {
                        abstractC0574ecM20004RSAaYb = this.f23407ixm.m20003EcrQTnpuWeUzy(abstractC0574ecM20004RSAaYb.m20140ixm(m25830DjtfZsNJMl(abstractC0574ecM20004RSAaYb)));
                    }
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                } catch (Throwable th) {
                    if (viecM22141zyhKqkFVOX != null) {
                        viecM22141zyhKqkFVOX.m22142EcrQTnpuWeUzy();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC0574ecM20004RSAaYb;
    }

    public aYbLdHgwGP(ExecutorService executorService, sNJMlCixm snjmlcixm, C2216oBRSA c2216oBRSA, C0530dc c0530dc, Kp kp, C2282gwGPDjtfZsNJMl c2282gwGPDjtfZsNJMl, C0194Ce c0194Ce) {
        this.f23412qkFVOXoBRSAaY = new Object();
        this.f23410YbLdHgwGPDjtfZsN = new HashSet();
        this.f23403DjtfZs = new ArrayList();
        this.f23409zyhKqkFVOX = snjmlcixm;
        this.f23402EcrQTnpuWeUzy = c2216oBRSA;
        this.f23407ixm = c0530dc;
        this.f23404RSAaYb = kp;
        this.f23413oBRSAaY = c2282gwGPDjtfZsNJMl;
        this.f23411jtfZsNJMlC = c0194Ce;
        this.f23408puWeUzyhK = executorService;
        this.f23406lCixm = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f23401zyhKq);
    }
}
