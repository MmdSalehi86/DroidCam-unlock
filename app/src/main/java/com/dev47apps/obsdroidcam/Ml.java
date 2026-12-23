package com.dev47apps.obsdroidcam;

import androidx.coordinatorlayout.vvWU.tyUi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class Ml {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final Logger f17323fZsNJMl;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f17326EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f17327RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f17328ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zyhKqkFVOX f17329zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List f17330jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Runnable f17331qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f17332oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f17325puWeUzyhK = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Ml f17324lCixm = new Ml(new ixm(Jp.m17806OXoBRS(N.m18266DjtfZs(Jp.f17127lCixm, tyUi.jsdxPFCmFP), true)));

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ml$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Logger m18221zyhKqkFVOX() {
            return Ml.f17323fZsNJMl;
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ml$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static final class RSAaYb implements Runnable {
        public RSAaYb() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Gl glM18213RSAaYb;
            long jNanoTime;
            while (true) {
                Ml ml = Ml.this;
                synchronized (ml) {
                    glM18213RSAaYb = ml.m18213RSAaYb();
                }
                if (glM18213RSAaYb == null) {
                    return;
                }
                Ll llM17590RSAaYb = glM18213RSAaYb.m17590RSAaYb();
                N.m18273ixm(llM17590RSAaYb);
                Ml ml2 = Ml.this;
                boolean zIsLoggable = Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = llM17590RSAaYb.m18055puWeUzyhK().m18219qkFVOXoBRSAaY().nanoTime();
                    Jl.m17793ixm(glM18213RSAaYb, llM17590RSAaYb, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    ml2.m18214fZsNJMl(glM18213RSAaYb);
                    try {
                        Ho ho = Ho.f16996zyhKqkFVOX;
                        if (zIsLoggable) {
                            Jl.m17793ixm(glM18213RSAaYb, llM17590RSAaYb, N.m18266DjtfZs("finished run in ", Jl.m17792EcrQTnpuWeUzy(llM17590RSAaYb.m18055puWeUzyhK().m18219qkFVOXoBRSAaY().nanoTime() - jNanoTime)));
                        }
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            Jl.m17793ixm(glM18213RSAaYb, llM17590RSAaYb, N.m18266DjtfZs("failed a run in ", Jl.m17792EcrQTnpuWeUzy(llM17590RSAaYb.m18055puWeUzyhK().m18219qkFVOXoBRSAaY().nanoTime() - jNanoTime)));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    ml2.m18219qkFVOXoBRSAaY().execute(this);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ml$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm implements zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ThreadPoolExecutor f17334zyhKqkFVOX;

        public ixm(ThreadFactory threadFactory) {
            N.m18278jtfZsNJMlC(threadFactory, "threadFactory");
            this.f17334zyhKqkFVOX = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // com.dev47apps.obsdroidcam.Ml.zyhKqkFVOX
        public void execute(Runnable runnable) {
            N.m18278jtfZsNJMlC(runnable, "runnable");
            this.f17334zyhKqkFVOX.execute(runnable);
        }

        @Override // com.dev47apps.obsdroidcam.Ml.zyhKqkFVOX
        public long nanoTime() {
            return System.nanoTime();
        }

        @Override // com.dev47apps.obsdroidcam.Ml.zyhKqkFVOX
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo18222EcrQTnpuWeUzy(Ml ml, long j) throws InterruptedException {
            N.m18278jtfZsNJMlC(ml, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                ml.wait(j2, (int) j3);
            }
        }

        @Override // com.dev47apps.obsdroidcam.Ml.zyhKqkFVOX
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo18223zyhKqkFVOX(Ml ml) {
            N.m18278jtfZsNJMlC(ml, "taskRunner");
            ml.notify();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ml$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public interface zyhKqkFVOX {
        void execute(Runnable runnable);

        long nanoTime();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo18222EcrQTnpuWeUzy(Ml ml, long j);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo18223zyhKqkFVOX(Ml ml);
    }

    public Ml(zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(zyhkqkfvox, "backend");
        this.f17329zyhKqkFVOX = zyhkqkfvox;
        this.f17326EcrQTnpuWeUzy = 10000;
        this.f17332oBRSAaY = new ArrayList();
        this.f17330jtfZsNJMlC = new ArrayList();
        this.f17331qkFVOXoBRSAaY = new RSAaYb();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Gl m18213RSAaYb() {
        boolean z;
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        while (!this.f17330jtfZsNJMlC.isEmpty()) {
            long jNanoTime = this.f17329zyhKqkFVOX.nanoTime();
            Iterator it = this.f17330jtfZsNJMlC.iterator();
            long jMin = Long.MAX_VALUE;
            Gl gl = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Gl gl2 = (Gl) ((Ll) it.next()).m18061oBRSAaY().get(0);
                long jMax = Math.max(0L, gl2.m17591ixm() - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (gl != null) {
                        z = true;
                        break;
                    }
                    gl = gl2;
                }
            }
            if (gl != null) {
                m18220oBRSAaY(gl);
                if (z || (!this.f17328ixm && !this.f17330jtfZsNJMlC.isEmpty())) {
                    this.f17329zyhKqkFVOX.execute(this.f17331qkFVOXoBRSAaY);
                }
                return gl;
            }
            if (this.f17328ixm) {
                if (jMin < this.f17327RSAaYb - jNanoTime) {
                    this.f17329zyhKqkFVOX.mo18223zyhKqkFVOX(this);
                }
                return null;
            }
            this.f17328ixm = true;
            this.f17327RSAaYb = jNanoTime + jMin;
            try {
                try {
                    this.f17329zyhKqkFVOX.mo18222EcrQTnpuWeUzy(this, jMin);
                } catch (InterruptedException unused) {
                    m18218jtfZsNJMlC();
                }
                this.f17328ixm = false;
            } catch (Throwable th) {
                this.f17328ixm = false;
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m18214fZsNJMl(Gl gl) {
        if (Jp.f17129puWeUzyhK && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(gl.m17589EcrQTnpuWeUzy());
        try {
            long jMo17593jtfZsNJMlC = gl.mo17593jtfZsNJMlC();
            synchronized (this) {
                m18216ixm(gl, jMo17593jtfZsNJMlC);
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
        } finally {
            synchronized (this) {
                m18216ixm(gl, -1L);
                Ho ho2 = Ho.f16996zyhKqkFVOX;
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Ll m18215lCixm() {
        int i;
        synchronized (this) {
            i = this.f17326EcrQTnpuWeUzy;
            this.f17326EcrQTnpuWeUzy = i + 1;
        }
        return new Ll(this, N.m18266DjtfZs("Q", Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m18216ixm(Gl gl, long j) {
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        Ll llM17590RSAaYb = gl.m17590RSAaYb();
        N.m18273ixm(llM17590RSAaYb);
        if (llM17590RSAaYb.m18054ixm() != gl) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zM18050RSAaYb = llM17590RSAaYb.m18050RSAaYb();
        llM17590RSAaYb.m18053qkFVOXoB(false);
        llM17590RSAaYb.m18049DjtfZs(null);
        this.f17332oBRSAaY.remove(llM17590RSAaYb);
        if (j != -1 && !zM18050RSAaYb && !llM17590RSAaYb.m18060qkFVOXoBRSAaY()) {
            llM17590RSAaYb.m18057YbLdHgwGPDjtfZsN(gl, j, true);
        }
        if (llM17590RSAaYb.m18061oBRSAaY().isEmpty()) {
            return;
        }
        this.f17330jtfZsNJMlC.add(llM17590RSAaYb);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m18217puWeUzyhK(Ll ll) {
        N.m18278jtfZsNJMlC(ll, "taskQueue");
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        if (ll.m18054ixm() == null) {
            if (ll.m18061oBRSAaY().isEmpty()) {
                this.f17330jtfZsNJMlC.remove(ll);
            } else {
                Jp.m17828ixm(this.f17330jtfZsNJMlC, ll);
            }
        }
        if (this.f17328ixm) {
            this.f17329zyhKqkFVOX.mo18223zyhKqkFVOX(this);
        } else {
            this.f17329zyhKqkFVOX.execute(this.f17331qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m18218jtfZsNJMlC() {
        int size = this.f17332oBRSAaY.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ((Ll) this.f17332oBRSAaY.get(size)).m18048EcrQTnpuWeUzy();
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        int size2 = this.f17330jtfZsNJMlC.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            Ll ll = (Ll) this.f17330jtfZsNJMlC.get(size2);
            ll.m18048EcrQTnpuWeUzy();
            if (ll.m18061oBRSAaY().isEmpty()) {
                this.f17330jtfZsNJMlC.remove(size2);
            }
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zyhKqkFVOX m18219qkFVOXoBRSAaY() {
        return this.f17329zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m18220oBRSAaY(Gl gl) {
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        gl.m17594qkFVOXoBRSAaY(-1L);
        Ll llM17590RSAaYb = gl.m17590RSAaYb();
        N.m18273ixm(llM17590RSAaYb);
        llM17590RSAaYb.m18061oBRSAaY().remove(gl);
        this.f17330jtfZsNJMlC.remove(llM17590RSAaYb);
        llM17590RSAaYb.m18049DjtfZs(gl);
        this.f17332oBRSAaY.add(llM17590RSAaYb);
    }

    static {
        Logger logger = Logger.getLogger(Ml.class.getName());
        N.m18281oBRSAaY(logger, "getLogger(TaskRunner::class.java.name)");
        f17323fZsNJMl = logger;
    }
}
