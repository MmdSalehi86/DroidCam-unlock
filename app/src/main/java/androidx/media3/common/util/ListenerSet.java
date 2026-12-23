package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.FlagSet;
import androidx.media3.common.util.ListenerSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class ListenerSet<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HandlerWrapper f8164EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CopyOnWriteArraySet f8165RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f8166lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final IterationFinishedEvent f8167ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f8168puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Clock f8169zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayDeque f8170jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Object f8171qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ArrayDeque f8172oBRSAaY;

    public interface Event<T> {
        void invoke(Object obj);
    }

    public interface IterationFinishedEvent<T> {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo8158zyhKqkFVOX(Object obj, FlagSet flagSet);
    }

    public static final class ListenerHolder<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public FlagSet.Builder f8173EcrQTnpuWeUzy = new FlagSet.Builder();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f8174RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f8175ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Object f8176zyhKqkFVOX;

        public ListenerHolder(Object obj) {
            this.f8176zyhKqkFVOX = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ListenerHolder.class != obj.getClass()) {
                return false;
            }
            return this.f8176zyhKqkFVOX.equals(((ListenerHolder) obj).f8176zyhKqkFVOX);
        }

        public int hashCode() {
            return this.f8176zyhKqkFVOX.hashCode();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m8159EcrQTnpuWeUzy(IterationFinishedEvent iterationFinishedEvent) {
            if (this.f8174RSAaYb || !this.f8175ixm) {
                return;
            }
            FlagSet flagSetM7395oBRSAaY = this.f8173EcrQTnpuWeUzy.m7395oBRSAaY();
            this.f8173EcrQTnpuWeUzy = new FlagSet.Builder();
            this.f8175ixm = false;
            iterationFinishedEvent.mo8158zyhKqkFVOX(this.f8176zyhKqkFVOX, flagSetM7395oBRSAaY);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m8160ixm(IterationFinishedEvent iterationFinishedEvent) {
            this.f8174RSAaYb = true;
            if (this.f8175ixm) {
                this.f8175ixm = false;
                iterationFinishedEvent.mo8158zyhKqkFVOX(this.f8176zyhKqkFVOX, this.f8173EcrQTnpuWeUzy.m7395oBRSAaY());
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m8161zyhKqkFVOX(int i, Event event) {
            if (this.f8174RSAaYb) {
                return;
            }
            if (i != -1) {
                this.f8173EcrQTnpuWeUzy.m7394zyhKqkFVOX(i);
            }
            this.f8175ixm = true;
            event.invoke(this.f8176zyhKqkFVOX);
        }
    }

    public ListenerSet(Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent, true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m8147zyhKqkFVOX(CopyOnWriteArraySet copyOnWriteArraySet, int i, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m8161zyhKqkFVOX(i, event);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m8148DjtfZs() {
        if (this.f8166lCixm) {
            Assertions.m8065qkFVOXoBRSAaY(Thread.currentThread() == this.f8164EcrQTnpuWeUzy.mo8137qkFVOXoB().getThread());
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ListenerSet m8149RSAaYb(Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent) {
        return new ListenerSet(this.f8165RSAaYb, looper, clock, iterationFinishedEvent, this.f8166lCixm);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m8150fZsNJMl(Object obj) {
        m8148DjtfZs();
        for (ListenerHolder listenerHolder : this.f8165RSAaYb) {
            if (listenerHolder.f8176zyhKqkFVOX.equals(obj)) {
                listenerHolder.m8160ixm(this.f8167ixm);
                this.f8165RSAaYb.remove(listenerHolder);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m8151lCixm() {
        m8148DjtfZs();
        synchronized (this.f8171qkFVOXoBRSAaY) {
            this.f8168puWeUzyhK = true;
        }
        Iterator it = this.f8165RSAaYb.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m8160ixm(this.f8167ixm);
        }
        this.f8165RSAaYb.clear();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m8152ixm(Object obj) {
        Assertions.m8066oBRSAaY(obj);
        synchronized (this.f8171qkFVOXoBRSAaY) {
            try {
                if (this.f8168puWeUzyhK) {
                    return;
                }
                this.f8165RSAaYb.add(new ListenerHolder(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m8153puWeUzyhK(final int i, final Event event) {
        m8148DjtfZs();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f8165RSAaYb);
        this.f8170jtfZsNJMlC.add(new Runnable() { // from class: com.dev47apps.obsdroidcam.j3
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.m8147zyhKqkFVOX(copyOnWriteArraySet, i, event);
            }
        });
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m8154YbLdHgwGPDjtfZsN(int i, Event event) {
        m8153puWeUzyhK(i, event);
        m8155jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m8155jtfZsNJMlC() {
        m8148DjtfZs();
        if (this.f8170jtfZsNJMlC.isEmpty()) {
            return;
        }
        if (!this.f8164EcrQTnpuWeUzy.mo8142jtfZsNJMlC(1)) {
            HandlerWrapper handlerWrapper = this.f8164EcrQTnpuWeUzy;
            handlerWrapper.mo8132EcrQTnpuWeUzy(handlerWrapper.mo8144oBRSAaY(1));
        }
        boolean zIsEmpty = this.f8172oBRSAaY.isEmpty();
        this.f8172oBRSAaY.addAll(this.f8170jtfZsNJMlC);
        this.f8170jtfZsNJMlC.clear();
        if (zIsEmpty) {
            while (!this.f8172oBRSAaY.isEmpty()) {
                ((Runnable) this.f8172oBRSAaY.peekFirst()).run();
                this.f8172oBRSAaY.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m8156qkFVOXoBRSAaY(Message message) {
        Iterator it = this.f8165RSAaYb.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m8159EcrQTnpuWeUzy(this.f8167ixm);
            if (this.f8164EcrQTnpuWeUzy.mo8142jtfZsNJMlC(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ListenerSet m8157oBRSAaY(Looper looper, IterationFinishedEvent iterationFinishedEvent) {
        return m8149RSAaYb(looper, this.f8169zyhKqkFVOX, iterationFinishedEvent);
    }

    public ListenerSet(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent, boolean z) {
        this.f8169zyhKqkFVOX = clock;
        this.f8165RSAaYb = copyOnWriteArraySet;
        this.f8167ixm = iterationFinishedEvent;
        this.f8171qkFVOXoBRSAaY = new Object();
        this.f8172oBRSAaY = new ArrayDeque();
        this.f8170jtfZsNJMlC = new ArrayDeque();
        this.f8164EcrQTnpuWeUzy = clock.mo8076RSAaYb(looper, new Handler.Callback() { // from class: com.dev47apps.obsdroidcam.i3
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f19174hKqkFVOX.m8156qkFVOXoBRSAaY(message);
            }
        });
        this.f8166lCixm = z;
    }
}
