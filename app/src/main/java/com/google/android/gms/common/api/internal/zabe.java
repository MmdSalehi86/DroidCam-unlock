package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import com.google.android.gms.common.util.ClientLibraryUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final class zabe extends GoogleApiClient implements zabz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Lock f25421EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zabc f25422DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f25424fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Set f25425EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile boolean f25426lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final ArrayList f25427lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Set f25428sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Api.AbstractClientBuilder f25429DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Map f25430RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final GoogleApiAvailability f25431qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final ListenerHolders f25432ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final com.google.android.gms.common.internal.zak f25433ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f25435YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zabx f25436zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zadc f25437AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Context f25438jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Integer f25439xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Looper f25440qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Map f25441OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final ClientSettings f25442zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f25443oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final com.google.android.gms.common.internal.zaj f25444hKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zaca f25423RSAaYb = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Queue f25434puWeUzyhK = new LinkedList();

    public zabe(Context context, Lock lock, Looper looper, ClientSettings clientSettings, GoogleApiAvailability googleApiAvailability, Api.AbstractClientBuilder abstractClientBuilder, Map map, List list, List list2, Map map2, int i, int i2, ArrayList arrayList) {
        this.f25424fZsNJMl = true != ClientLibraryUtils.m28734zyhKqkFVOX() ? 120000L : 10000L;
        this.f25435YbLdHgwGPDjtfZsN = 5000L;
        this.f25425EcrQTnpuWeU = new HashSet();
        this.f25432ixm = new ListenerHolders();
        this.f25439xm = null;
        this.f25428sNJMlCixm = null;
        zaay zaayVar = new zaay(this);
        this.f25444hKqkFVOX = zaayVar;
        this.f25438jtfZsNJMlC = context;
        this.f25421EcrQTnpuWeUzy = lock;
        this.f25433ixm = new com.google.android.gms.common.internal.zak(looper, zaayVar);
        this.f25440qkFVOXoBRSAaY = looper;
        this.f25422DjtfZs = new zabc(this, looper);
        this.f25431qkFVOXoB = googleApiAvailability;
        this.f25443oBRSAaY = i;
        if (i >= 0) {
            this.f25439xm = Integer.valueOf(i2);
        }
        this.f25441OXoBRSAaYbL = map;
        this.f25430RSAaYbLdHgwGP = map2;
        this.f25427lCixm = arrayList;
        this.f25437AaYbLdHgwGPDjtfZ = new zadc();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f25433ixm.m28606jtfZsNJMlC((GoogleApiClient.ConnectionCallbacks) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.f25433ixm.m28607qkFVOXoBRSAaY((GoogleApiClient.OnConnectionFailedListener) it2.next());
        }
        this.f25442zyhKqkFVOX = clientSettings;
        this.f25429DjtfZsNJMl = abstractClientBuilder;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28193lCixm(zabe zabeVar) {
        zabeVar.f25421EcrQTnpuWeUzy.lock();
        try {
            if (zabeVar.m28204xm()) {
                zabeVar.m28206hKqkFVOX();
            }
        } finally {
            zabeVar.f25421EcrQTnpuWeUzy.unlock();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m28195RSAaYbLdHgwGP(Iterable iterable, boolean z) {
        Iterator it = iterable.iterator();
        boolean zMo27898ixm = false;
        boolean zMo27891EcrQTnpuWeUzy = false;
        while (it.hasNext()) {
            Api.Client client = (Api.Client) it.next();
            zMo27898ixm |= client.mo27898ixm();
            zMo27891EcrQTnpuWeUzy |= client.mo27891EcrQTnpuWeUzy();
        }
        if (zMo27898ixm) {
            return (zMo27891EcrQTnpuWeUzy && z) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28196ixm(zabe zabeVar) {
        zabeVar.f25421EcrQTnpuWeUzy.lock();
        try {
            if (zabeVar.f25426lCixm) {
                zabeVar.m28206hKqkFVOX();
            }
        } finally {
            zabeVar.f25421EcrQTnpuWeUzy.unlock();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static String m28197OXoBRSAaYbL(int i) {
        if (i == 1) {
            return "SIGN_IN_MODE_REQUIRED";
        }
        if (i != 2) {
            return i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
        }
        return "SIGN_IN_MODE_OPTIONAL";
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo28198EcrQTnpuWeUzy(int i, boolean z) {
        if (i == 1) {
            if (!z && !this.f25426lCixm) {
                this.f25426lCixm = true;
                if (this.f25436zyhKq == null && !ClientLibraryUtils.m28734zyhKqkFVOX()) {
                    try {
                        this.f25436zyhKq = this.f25431qkFVOXoB.m27844xm(this.f25438jtfZsNJMlC.getApplicationContext(), new zabd(this));
                    } catch (SecurityException unused) {
                    }
                }
                zabc zabcVar = this.f25422DjtfZs;
                zabcVar.sendMessageDelayed(zabcVar.obtainMessage(1), this.f25424fZsNJMl);
                zabc zabcVar2 = this.f25422DjtfZs;
                zabcVar2.sendMessageDelayed(zabcVar2.obtainMessage(2), this.f25435YbLdHgwGPDjtfZsN);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f25437AaYbLdHgwGPDjtfZ.f25551zyhKqkFVOX.toArray(new BasePendingResult[0])) {
            basePendingResult.m28018qkFVOXoBRSAaY(zadc.f25549ixm);
        }
        this.f25433ixm.m28608oBRSAaY(i);
        this.f25433ixm.m28605zyhKqkFVOX();
        if (i == 2) {
            m28206hKqkFVOX();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo27957DjtfZs(zada zadaVar) {
        this.f25421EcrQTnpuWeUzy.lock();
        try {
            Set set = this.f25428sNJMlCixm;
            if (set == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (set.remove(zadaVar)) {
                this.f25421EcrQTnpuWeUzy.lock();
                try {
                    Set set2 = this.f25428sNJMlCixm;
                    if (set2 == null) {
                        this.f25421EcrQTnpuWeUzy.unlock();
                    } else {
                        boolean zIsEmpty = set2.isEmpty();
                        this.f25421EcrQTnpuWeUzy.unlock();
                        if (zIsEmpty) {
                        }
                    }
                    zaca zacaVar = this.f25423RSAaYb;
                    if (zacaVar != null) {
                        zacaVar.mo28123RSAaYb();
                    }
                } finally {
                    this.f25421EcrQTnpuWeUzy.unlock();
                }
            } else {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            }
        } catch (Throwable th) {
            this.f25421EcrQTnpuWeUzy.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27958RSAaYb() {
        this.f25421EcrQTnpuWeUzy.lock();
        try {
            int i = 2;
            boolean z = false;
            if (this.f25443oBRSAaY >= 0) {
                Preconditions.m28492OXoBRSAaYbL(this.f25439xm != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f25439xm;
                if (num == null) {
                    this.f25439xm = Integer.valueOf(m28195RSAaYbLdHgwGP(this.f25430RSAaYbLdHgwGP.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            int iIntValue = ((Integer) Preconditions.m28484qkFVOXoB(this.f25439xm)).intValue();
            this.f25421EcrQTnpuWeUzy.lock();
            try {
                if (iIntValue != 3 && iIntValue != 1) {
                    if (iIntValue != 2) {
                        i = iIntValue;
                    }
                    Preconditions.m28476EcrQTnpuWeUzy(z, "Illegal sign-in mode: " + i);
                    m28199sNJMlCixm(i);
                    m28206hKqkFVOX();
                    this.f25421EcrQTnpuWeUzy.unlock();
                    return;
                }
                i = iIntValue;
                Preconditions.m28476EcrQTnpuWeUzy(z, "Illegal sign-in mode: " + i);
                m28199sNJMlCixm(i);
                m28206hKqkFVOX();
                this.f25421EcrQTnpuWeUzy.unlock();
                return;
            } finally {
                this.f25421EcrQTnpuWeUzy.unlock();
            }
            z = true;
        } catch (Throwable th) {
            this.f25421EcrQTnpuWeUzy.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo27959fZsNJMl(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f25433ixm.m28604puWeUzyhK(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo27960lCixm(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f25433ixm.m28607qkFVOXoBRSAaY(onConnectionFailedListener);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m28199sNJMlCixm(int i) {
        Integer num = this.f25439xm;
        if (num == null) {
            this.f25439xm = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            throw new IllegalStateException("Cannot use sign-in mode: " + m28197OXoBRSAaYbL(i) + ". Mode was already set to " + m28197OXoBRSAaYbL(this.f25439xm.intValue()));
        }
        if (this.f25423RSAaYb != null) {
            return;
        }
        boolean zMo27898ixm = false;
        boolean zMo27891EcrQTnpuWeUzy = false;
        for (Api.Client client : this.f25430RSAaYbLdHgwGP.values()) {
            zMo27898ixm |= client.mo27898ixm();
            zMo27891EcrQTnpuWeUzy |= client.mo27891EcrQTnpuWeUzy();
        }
        int iIntValue = this.f25439xm.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2 && zMo27898ixm) {
                this.f25423RSAaYb = zaaa.m28115qkFVOXoB(this.f25438jtfZsNJMlC, this, this.f25421EcrQTnpuWeUzy, this.f25440qkFVOXoBRSAaY, this.f25431qkFVOXoB, this.f25430RSAaYbLdHgwGP, this.f25442zyhKqkFVOX, this.f25441OXoBRSAaYbL, this.f25429DjtfZsNJMl, this.f25427lCixm);
                return;
            }
        } else {
            if (!zMo27898ixm) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }
            if (zMo27891EcrQTnpuWeUzy) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        }
        this.f25423RSAaYb = new zabi(this.f25438jtfZsNJMlC, this, this.f25421EcrQTnpuWeUzy, this.f25440qkFVOXoBRSAaY, this.f25431qkFVOXoB, this.f25430RSAaYbLdHgwGP, this.f25442zyhKqkFVOX, this.f25441OXoBRSAaYbL, this.f25429DjtfZsNJMl, this.f25427lCixm, this);
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo28200ixm(ConnectionResult connectionResult) {
        if (!this.f25431qkFVOXoB.m27854YbLdHgwGPDjtfZsN(this.f25438jtfZsNJMlC, connectionResult.m27821AaYbLdH())) {
            m28204xm();
        }
        if (this.f25426lCixm) {
            return;
        }
        this.f25433ixm.m28603ixm(connectionResult);
        this.f25433ixm.m28605zyhKqkFVOX();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Looper mo27961puWeUzyhK() {
        return this.f25440qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28201zyhKqkFVOX(Bundle bundle) {
        while (!this.f25434puWeUzyhK.isEmpty()) {
            mo27964qkFVOXoBRSAaY((BaseImplementation.ApiMethodImpl) this.f25434puWeUzyhK.remove());
        }
        this.f25433ixm.m28602RSAaYb(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo27962YbLdHgwGPDjtfZsN(zada zadaVar) {
        this.f25421EcrQTnpuWeUzy.lock();
        try {
            if (this.f25428sNJMlCixm == null) {
                this.f25428sNJMlCixm = new HashSet();
            }
            this.f25428sNJMlCixm.add(zadaVar);
        } finally {
            this.f25421EcrQTnpuWeUzy.unlock();
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m28202zyhKq() {
        zaca zacaVar = this.f25423RSAaYb;
        return zacaVar != null && zacaVar.mo28122EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m28203AaYbLdHgwGPDjtfZ(GoogleApiClient googleApiClient, StatusPendingResult statusPendingResult, boolean z) {
        Common.f25786RSAaYb.m28585zyhKqkFVOX(googleApiClient).mo27973oBRSAaY(new zabb(this, statusPendingResult, z, googleApiClient));
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo27963jtfZsNJMlC(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f25438jtfZsNJMlC);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f25426lCixm);
        printWriter.append(" mWorkQueue.size()=").print(this.f25434puWeUzyhK.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f25437AaYbLdHgwGPDjtfZ.f25551zyhKqkFVOX.size());
        zaca zacaVar = this.f25423RSAaYb;
        if (zacaVar != null) {
            zacaVar.mo28130jtfZsNJMlC(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m28204xm() {
        if (!this.f25426lCixm) {
            return false;
        }
        this.f25426lCixm = false;
        this.f25422DjtfZs.removeMessages(2);
        this.f25422DjtfZs.removeMessages(1);
        zabx zabxVar = this.f25436zyhKq;
        if (zabxVar != null) {
            zabxVar.m28268EcrQTnpuWeUzy();
            this.f25436zyhKq = null;
        }
        return true;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final BaseImplementation.ApiMethodImpl mo27964qkFVOXoBRSAaY(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        Map map = this.f25430RSAaYbLdHgwGP;
        Api apiM28003DjtfZsNJMl = apiMethodImpl.m28003DjtfZsNJMl();
        Preconditions.m28476EcrQTnpuWeUzy(map.containsKey(apiMethodImpl.m28004ixm()), "GoogleApiClient is not configured to use " + (apiM28003DjtfZsNJMl != null ? apiM28003DjtfZsNJMl.m27882RSAaYb() : "the API") + " required for this call.");
        this.f25421EcrQTnpuWeUzy.lock();
        try {
            zaca zacaVar = this.f25423RSAaYb;
            if (zacaVar == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (this.f25426lCixm) {
                this.f25434puWeUzyhK.add(apiMethodImpl);
                while (!this.f25434puWeUzyhK.isEmpty()) {
                    BaseImplementation.ApiMethodImpl apiMethodImpl2 = (BaseImplementation.ApiMethodImpl) this.f25434puWeUzyhK.remove();
                    this.f25437AaYbLdHgwGPDjtfZ.m28300zyhKqkFVOX(apiMethodImpl2);
                    apiMethodImpl2.m28006AaYbLdHgwGPDjtfZ(Status.f25237lCixm);
                }
            } else {
                apiMethodImpl = zacaVar.mo28126ixm(apiMethodImpl);
            }
            this.f25421EcrQTnpuWeUzy.unlock();
            return apiMethodImpl;
        } catch (Throwable th) {
            this.f25421EcrQTnpuWeUzy.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final String m28205zyhKqkFVOX() {
        StringWriter stringWriter = new StringWriter();
        mo27963jtfZsNJMlC("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27965oBRSAaY() {
        this.f25421EcrQTnpuWeUzy.lock();
        try {
            this.f25437AaYbLdHgwGPDjtfZ.m28299EcrQTnpuWeUzy();
            zaca zacaVar = this.f25423RSAaYb;
            if (zacaVar != null) {
                zacaVar.mo28132oBRSAaY();
            }
            this.f25432ixm.m28072ixm();
            for (BaseImplementation.ApiMethodImpl apiMethodImpl : this.f25434puWeUzyhK) {
                apiMethodImpl.m28019zyhKqkFVOX(null);
                apiMethodImpl.mo27924RSAaYb();
            }
            this.f25434puWeUzyhK.clear();
            if (this.f25423RSAaYb != null) {
                m28204xm();
                this.f25433ixm.m28605zyhKqkFVOX();
            }
        } finally {
            this.f25421EcrQTnpuWeUzy.unlock();
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m28206hKqkFVOX() {
        this.f25433ixm.m28601EcrQTnpuWeUzy();
        ((zaca) Preconditions.m28484qkFVOXoB(this.f25423RSAaYb)).mo28128zyhKqkFVOX();
    }
}
