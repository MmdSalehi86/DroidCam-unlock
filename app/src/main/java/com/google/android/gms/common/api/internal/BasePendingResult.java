package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final ThreadLocal f25261EcrQTnpuWeU = new zaq();
    private zas resultGuardian;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CallbackHandler f25262EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f25263DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CountDownLatch f25264RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public volatile boolean f25265fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Status f25266lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f25267RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ICancelToken f25268qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final WeakReference f25269ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Result f25270puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f25271zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f25272YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public volatile zada f25273zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ResultCallback f25274jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AtomicReference f25275qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ArrayList f25276oBRSAaY;

    @Deprecated
    public BasePendingResult() {
        this.f25271zyhKqkFVOX = new Object();
        this.f25264RSAaYb = new CountDownLatch(1);
        this.f25276oBRSAaY = new ArrayList();
        this.f25275qkFVOXoBRSAaY = new AtomicReference();
        this.f25267RSAaYbLdHgwGP = false;
        this.f25262EcrQTnpuWeUzy = new CallbackHandler(Looper.getMainLooper());
        this.f25269ixm = new WeakReference(null);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m28009RSAaYbLdHgwGP(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).mo27935ixm();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(result)), e);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27971EcrQTnpuWeUzy(PendingResult.StatusListener statusListener) {
        Preconditions.m28476EcrQTnpuWeUzy(statusListener != null, "Callback cannot be null.");
        synchronized (this.f25271zyhKqkFVOX) {
            try {
                if (m28014lCixm()) {
                    statusListener.mo27974zyhKqkFVOX(this.f25266lCixm);
                } else {
                    this.f25276oBRSAaY.add(statusListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m28011DjtfZs(Result result) {
        this.f25270puWeUzyhK = result;
        this.f25266lCixm = result.mo27927Cixm();
        zar zarVar = null;
        this.f25268qkFVOXoB = null;
        this.f25264RSAaYb.countDown();
        if (this.f25272YbLdHgwGPDjtfZsN) {
            this.f25274jtfZsNJMlC = null;
        } else {
            ResultCallback resultCallback = this.f25274jtfZsNJMlC;
            if (resultCallback != null) {
                this.f25262EcrQTnpuWeUzy.removeMessages(2);
                this.f25262EcrQTnpuWeUzy.m28020zyhKqkFVOX(resultCallback, m28016YbLdHgwGPDjtfZsN());
            } else if (this.f25270puWeUzyhK instanceof Releasable) {
                this.resultGuardian = new zas(this, zarVar);
            }
        }
        ArrayList arrayList = this.f25276oBRSAaY;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((PendingResult.StatusListener) arrayList.get(i)).mo27974zyhKqkFVOX(this.f25266lCixm);
        }
        this.f25276oBRSAaY.clear();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo27924RSAaYb() {
        synchronized (this.f25271zyhKqkFVOX) {
            if (!this.f25272YbLdHgwGPDjtfZsN && !this.f25265fZsNJMl) {
                ICancelToken iCancelToken = this.f25268qkFVOXoB;
                if (iCancelToken != null) {
                    try {
                        iCancelToken.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                m28009RSAaYbLdHgwGP(this.f25270puWeUzyhK);
                this.f25272YbLdHgwGPDjtfZsN = true;
                m28011DjtfZs(mo27925jtfZsNJMlC(Status.f25238EcrQTnpuWeU));
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28012fZsNJMl(Result result) {
        synchronized (this.f25271zyhKqkFVOX) {
            try {
                if (this.f25263DjtfZs || this.f25272YbLdHgwGPDjtfZsN) {
                    m28009RSAaYbLdHgwGP(result);
                    return;
                }
                m28014lCixm();
                Preconditions.m28492OXoBRSAaYbL(!m28014lCixm(), "Results have already been set");
                Preconditions.m28492OXoBRSAaYbL(!this.f25265fZsNJMl, "Result has already been consumed");
                m28011DjtfZs(result);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m28013EcrQTnpuWeU() {
        boolean zM28015puWeUzyhK;
        synchronized (this.f25271zyhKqkFVOX) {
            try {
                if (((GoogleApiClient) this.f25269ixm.get()) == null || !this.f25267RSAaYbLdHgwGP) {
                    mo27924RSAaYb();
                }
                zM28015puWeUzyhK = m28015puWeUzyhK();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM28015puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m28014lCixm() {
        return this.f25264RSAaYb.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Result mo27972ixm(long j, TimeUnit timeUnit) {
        if (j > 0) {
            Preconditions.m28477DjtfZs("await must not be called on the UI thread when time is greater than zero.");
        }
        Preconditions.m28492OXoBRSAaYbL(!this.f25265fZsNJMl, "Result has already been consumed.");
        Preconditions.m28492OXoBRSAaYbL(this.f25273zyhKq == null, "Cannot await if then() has been called.");
        try {
            if (!this.f25264RSAaYb.await(j, timeUnit)) {
                m28018qkFVOXoBRSAaY(Status.f25241ZsNJMlCixm);
            }
        } catch (InterruptedException unused) {
            m28018qkFVOXoBRSAaY(Status.f25240zyhKqkFVO);
        }
        Preconditions.m28492OXoBRSAaYbL(m28014lCixm(), "Result is not ready.");
        return m28016YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m28015puWeUzyhK() {
        boolean z;
        synchronized (this.f25271zyhKqkFVOX) {
            z = this.f25272YbLdHgwGPDjtfZsN;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Result m28016YbLdHgwGPDjtfZsN() {
        Result result;
        synchronized (this.f25271zyhKqkFVOX) {
            Preconditions.m28492OXoBRSAaYbL(!this.f25265fZsNJMl, "Result has already been consumed.");
            Preconditions.m28492OXoBRSAaYbL(m28014lCixm(), "Result is not ready.");
            result = this.f25270puWeUzyhK;
            this.f25270puWeUzyhK = null;
            this.f25274jtfZsNJMlC = null;
            this.f25265fZsNJMl = true;
        }
        zadb zadbVar = (zadb) this.f25275qkFVOXoBRSAaY.getAndSet(null);
        if (zadbVar != null) {
            zadbVar.f25548zyhKqkFVOX.f25551zyhKqkFVOX.remove(this);
        }
        return (Result) Preconditions.m28484qkFVOXoB(result);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m28017zyhKq() {
        boolean z = true;
        if (!this.f25267RSAaYbLdHgwGP && !((Boolean) f25261EcrQTnpuWeU.get()).booleanValue()) {
            z = false;
        }
        this.f25267RSAaYbLdHgwGP = z;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract Result mo27925jtfZsNJMlC(Status status);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m28018qkFVOXoBRSAaY(Status status) {
        synchronized (this.f25271zyhKqkFVOX) {
            try {
                if (!m28014lCixm()) {
                    m28012fZsNJMl(mo27925jtfZsNJMlC(status));
                    this.f25263DjtfZs = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m28019zyhKqkFVOX(zadb zadbVar) {
        this.f25275qkFVOXoBRSAaY.set(zadbVar);
    }

    @Override // com.google.android.gms.common.api.PendingResult
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27973oBRSAaY(ResultCallback resultCallback) {
        synchronized (this.f25271zyhKqkFVOX) {
            try {
                if (resultCallback == null) {
                    this.f25274jtfZsNJMlC = null;
                    return;
                }
                boolean z = true;
                Preconditions.m28492OXoBRSAaYbL(!this.f25265fZsNJMl, "Result has already been consumed.");
                if (this.f25273zyhKq != null) {
                    z = false;
                }
                Preconditions.m28492OXoBRSAaYbL(z, "Cannot set callbacks if then() has been called.");
                if (m28015puWeUzyhK()) {
                    return;
                }
                if (m28014lCixm()) {
                    this.f25262EcrQTnpuWeUzy.m28020zyhKqkFVOX(resultCallback, m28016YbLdHgwGPDjtfZsN());
                } else {
                    this.f25274jtfZsNJMlC = resultCallback;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class CallbackHandler<R extends Result> extends com.google.android.gms.internal.base.zau {
        public CallbackHandler() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    ((BasePendingResult) message.obj).m28018qkFVOXoBRSAaY(Status.f25241ZsNJMlCixm);
                    return;
                }
                Log.wtf("BasePendingResult", "Don't know how to handle message: " + i, new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            ResultCallback resultCallback = (ResultCallback) pair.first;
            Result result = (Result) pair.second;
            try {
                resultCallback.mo27979zyhKqkFVOX(result);
            } catch (RuntimeException e) {
                BasePendingResult.m28009RSAaYbLdHgwGP(result);
                throw e;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m28020zyhKqkFVOX(ResultCallback resultCallback, Result result) {
            ThreadLocal threadLocal = BasePendingResult.f25261EcrQTnpuWeU;
            sendMessage(obtainMessage(1, new Pair((ResultCallback) Preconditions.m28484qkFVOXoB(resultCallback), result)));
        }

        public CallbackHandler(Looper looper) {
            super(looper);
        }
    }

    public BasePendingResult(GoogleApiClient googleApiClient) {
        this.f25271zyhKqkFVOX = new Object();
        this.f25264RSAaYb = new CountDownLatch(1);
        this.f25276oBRSAaY = new ArrayList();
        this.f25275qkFVOXoBRSAaY = new AtomicReference();
        this.f25267RSAaYbLdHgwGP = false;
        this.f25262EcrQTnpuWeUzy = new CallbackHandler(googleApiClient != null ? googleApiClient.mo27961puWeUzyhK() : Looper.getMainLooper());
        this.f25269ixm = new WeakReference(googleApiClient);
    }
}
