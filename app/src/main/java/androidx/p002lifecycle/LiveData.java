package androidx.p002lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.SafeIterableMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Object f6903YbLdHgwGPDjtfZsN = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f6905RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Runnable f6906fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f6907lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f6909puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile Object f6911jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f6912qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile Object f6913oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f6910zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SafeIterableMap f6904EcrQTnpuWeUzy = new SafeIterableMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f6908ixm = 0;

    public class AlwaysActiveObserver extends LiveData<T>.ObserverWrapper {
        public AlwaysActiveObserver(Observer observer) {
            super(observer);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean mo7132YbLdHgwGPDjtfZsN() {
            return true;
        }
    }

    public class LifecycleBoundObserver extends LiveData<T>.ObserverWrapper implements LifecycleEventObserver {

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final LifecycleOwner f6916LdHgwGPDjtfZsNJM;

        public LifecycleBoundObserver(LifecycleOwner lifecycleOwner, Observer observer) {
            super(observer);
            this.f6916LdHgwGPDjtfZsNJM = lifecycleOwner;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean mo7133fZsNJMl(LifecycleOwner lifecycleOwner) {
            return this.f6916LdHgwGPDjtfZsNJM == lifecycleOwner;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void mo7134lCixm() {
            this.f6916LdHgwGPDjtfZsNJM.mo30zyhKqkFVOX().mo7080ixm(this);
        }

        @Override // androidx.p002lifecycle.LifecycleEventObserver
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo37ixm(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State stateMo7079EcrQTnpuWeUzy = this.f6916LdHgwGPDjtfZsNJM.mo30zyhKqkFVOX().getState();
            if (stateMo7079EcrQTnpuWeUzy == Lifecycle.State.DESTROYED) {
                LiveData.this.mo7128zyhKq(this.f6921hKqkFVOX);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateMo7079EcrQTnpuWeUzy) {
                m7135puWeUzyhK(mo7132YbLdHgwGPDjtfZsN());
                state = stateMo7079EcrQTnpuWeUzy;
                stateMo7079EcrQTnpuWeUzy = this.f6916LdHgwGPDjtfZsNJM.mo30zyhKqkFVOX().getState();
            }
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public boolean mo7132YbLdHgwGPDjtfZsN() {
            return this.f6916LdHgwGPDjtfZsNJM.mo30zyhKqkFVOX().getState().m7087oBRSAaY(Lifecycle.State.STARTED);
        }
    }

    public abstract class ObserverWrapper {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f6918VOXoBRSAa = -1;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f6920EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Observer f6921hKqkFVOX;

        public ObserverWrapper(Observer observer) {
            this.f6921hKqkFVOX = observer;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo7133fZsNJMl(LifecycleOwner lifecycleOwner) {
            return false;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo7134lCixm() {
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m7135puWeUzyhK(boolean z) {
            if (z == this.f6920EcrQTnpuWeUz) {
                return;
            }
            this.f6920EcrQTnpuWeUz = z;
            LiveData.this.m7126ixm(z ? 1 : -1);
            if (this.f6920EcrQTnpuWeUz) {
                LiveData.this.m7131oBRSAaY(this);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public abstract boolean mo7132YbLdHgwGPDjtfZsN();
    }

    public LiveData() {
        Object obj = f6903YbLdHgwGPDjtfZsN;
        this.f6911jtfZsNJMlC = obj;
        this.f6906fZsNJMl = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            @Override // java.lang.Runnable
            public void run() {
                Object obj2;
                synchronized (LiveData.this.f6910zyhKqkFVOX) {
                    obj2 = LiveData.this.f6911jtfZsNJMlC;
                    LiveData.this.f6911jtfZsNJMlC = LiveData.f6903YbLdHgwGPDjtfZsN;
                }
                LiveData.this.mo7124RSAaYbLdHgwGP(obj2);
            }
        };
        this.f6913oBRSAaY = obj;
        this.f6912qkFVOXoBRSAaY = -1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m7119EcrQTnpuWeUzy(String str) {
        if (ArchTaskExecutor.m1635puWeUzyhK().mo1640ixm()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo7120DjtfZs() {
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m7121RSAaYb(ObserverWrapper observerWrapper) {
        if (observerWrapper.f6920EcrQTnpuWeUz) {
            if (!observerWrapper.mo7132YbLdHgwGPDjtfZsN()) {
                observerWrapper.m7135puWeUzyhK(false);
                return;
            }
            int i = observerWrapper.f6918VOXoBRSAa;
            int i2 = this.f6912qkFVOXoBRSAaY;
            if (i >= i2) {
                return;
            }
            observerWrapper.f6918VOXoBRSAa = i2;
            observerWrapper.f6921hKqkFVOX.mo6468EcrQTnpuWeUzy(this.f6913oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m7122fZsNJMl(Observer observer) {
        m7119EcrQTnpuWeUzy("observeForever");
        AlwaysActiveObserver alwaysActiveObserver = new AlwaysActiveObserver(observer);
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f6904EcrQTnpuWeUzy.mo1647qkFVOXoB(observer, alwaysActiveObserver);
        if (observerWrapper instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (observerWrapper != null) {
            return;
        }
        alwaysActiveObserver.m7135puWeUzyhK(true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m7123lCixm(LifecycleOwner lifecycleOwner, Observer observer) {
        m7119EcrQTnpuWeUzy("observe");
        if (lifecycleOwner.mo30zyhKqkFVOX().getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lifecycleOwner, observer);
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f6904EcrQTnpuWeUzy.mo1647qkFVOXoB(observer, lifecycleBoundObserver);
        if (observerWrapper != null && !observerWrapper.mo7133fZsNJMl(lifecycleOwner)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (observerWrapper != null) {
            return;
        }
        lifecycleOwner.mo30zyhKqkFVOX().mo7081zyhKqkFVOX(lifecycleBoundObserver);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo7124RSAaYbLdHgwGP(Object obj) {
        m7119EcrQTnpuWeUzy("setValue");
        this.f6912qkFVOXoBRSAaY++;
        this.f6913oBRSAaY = obj;
        m7131oBRSAaY(null);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo7125qkFVOXoB(Object obj) {
        boolean z;
        synchronized (this.f6910zyhKqkFVOX) {
            z = this.f6911jtfZsNJMlC == f6903YbLdHgwGPDjtfZsN;
            this.f6911jtfZsNJMlC = obj;
        }
        if (z) {
            ArchTaskExecutor.m1635puWeUzyhK().mo1639RSAaYb(this.f6906fZsNJMl);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m7126ixm(int i) {
        int i2 = this.f6908ixm;
        this.f6908ixm = i + i2;
        if (this.f6905RSAaYb) {
            return;
        }
        this.f6905RSAaYb = true;
        while (true) {
            try {
                int i3 = this.f6908ixm;
                if (i2 == i3) {
                    this.f6905RSAaYb = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    mo7064YbLdHgwGPDjtfZsN();
                } else if (z2) {
                    mo7120DjtfZs();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.f6905RSAaYb = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m7127puWeUzyhK() {
        return this.f6908ixm > 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7064YbLdHgwGPDjtfZsN() {
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo7128zyhKq(Observer observer) {
        m7119EcrQTnpuWeUzy("removeObserver");
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f6904EcrQTnpuWeUzy.mo1648zyhKq(observer);
        if (observerWrapper == null) {
            return;
        }
        observerWrapper.mo7134lCixm();
        observerWrapper.m7135puWeUzyhK(false);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object m7129jtfZsNJMlC() {
        Object obj = this.f6913oBRSAaY;
        if (obj != f6903YbLdHgwGPDjtfZsN) {
            return obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m7130qkFVOXoBRSAaY() {
        return this.f6912qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m7131oBRSAaY(ObserverWrapper observerWrapper) {
        if (this.f6909puWeUzyhK) {
            this.f6907lCixm = true;
            return;
        }
        this.f6909puWeUzyhK = true;
        do {
            this.f6907lCixm = false;
            if (observerWrapper != null) {
                m7121RSAaYb(observerWrapper);
                observerWrapper = null;
            } else {
                SafeIterableMap.IteratorWithAdditions iteratorWithAdditionsM1651jtfZsNJMlC = this.f6904EcrQTnpuWeUzy.m1651jtfZsNJMlC();
                while (iteratorWithAdditionsM1651jtfZsNJMlC.hasNext()) {
                    m7121RSAaYb((ObserverWrapper) iteratorWithAdditionsM1651jtfZsNJMlC.next().getValue());
                    if (this.f6907lCixm) {
                        break;
                    }
                }
            }
        } while (this.f6907lCixm);
        this.f6909puWeUzyhK = false;
    }
}
