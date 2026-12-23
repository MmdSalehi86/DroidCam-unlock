package com.dev47apps.obsdroidcam;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ጰH㚗ìᮺgㄭw㷞áᜡG㷋P㹲DᆕjᛸÇ㹛t㾓â㗕ÛᦸfቫÁ㖪à㗽ZᅽèⳇÙၜsᰙN, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class HgwGPDjtfZsN {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f20757EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ExecutorService f20758RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Runnable f20759ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f20760zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayDeque f20761jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ArrayDeque f20762qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ArrayDeque f20763oBRSAaY;

    public HgwGPDjtfZsN() {
        this.f20760zyhKqkFVOX = 64;
        this.f20757EcrQTnpuWeUzy = 5;
        this.f20763oBRSAaY = new ArrayDeque();
        this.f20761jtfZsNJMlC = new ArrayDeque();
        this.f20762qkFVOXoBRSAaY = new ArrayDeque();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m22548EcrQTnpuWeUzy(C0298Pe c0298Pe) {
        N.m18278jtfZsNJMlC(c0298Pe, "call");
        this.f20762qkFVOXoBRSAaY.add(c0298Pe);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized int m22549DjtfZs() {
        return this.f20761jtfZsNJMlC.size() + this.f20762qkFVOXoBRSAaY.size();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final C0298Pe.zyhKqkFVOX m22550RSAaYb(String str) {
        for (C0298Pe.zyhKqkFVOX zyhkqkfvox : this.f20761jtfZsNJMlC) {
            if (N.m18265EcrQTnpuWeUzy(zyhkqkfvox.m18481RSAaYb(), str)) {
                return zyhkqkfvox;
            }
        }
        for (C0298Pe.zyhKqkFVOX zyhkqkfvox2 : this.f20763oBRSAaY) {
            if (N.m18265EcrQTnpuWeUzy(zyhkqkfvox2.m18481RSAaYb(), str)) {
                return zyhkqkfvox2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized int m22551fZsNJMl() {
        return this.f20757EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized int m22552lCixm() {
        return this.f20760zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m22553qkFVOXoB(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(N.m18266DjtfZs("max < 1: ", Integer.valueOf(i)).toString());
        }
        synchronized (this) {
            this.f20760zyhKqkFVOX = i;
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        m22557YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized ExecutorService m22554ixm() {
        ExecutorService executorService;
        try {
            if (this.f20758RSAaYb == null) {
                this.f20758RSAaYb = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Jp.m17806OXoBRS(N.m18266DjtfZs(Jp.f17127lCixm, " Dispatcher"), false));
            }
            executorService = this.f20758RSAaYb;
            N.m18273ixm(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized Runnable m22555puWeUzyhK() {
        return this.f20759ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m22556zyhKqkFVOX(C0298Pe.zyhKqkFVOX zyhkqkfvox) {
        C0298Pe.zyhKqkFVOX zyhkqkfvoxM22550RSAaYb;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "call");
        synchronized (this) {
            try {
                this.f20763oBRSAaY.add(zyhkqkfvox);
                if (!zyhkqkfvox.m18480EcrQTnpuWeUzy().m18456EcrQTnpuWeU() && (zyhkqkfvoxM22550RSAaYb = m22550RSAaYb(zyhkqkfvox.m18481RSAaYb())) != null) {
                    zyhkqkfvox.m18484oBRSAaY(zyhkqkfvoxM22550RSAaYb);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        m22557YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m22557YbLdHgwGPDjtfZsN() {
        int i;
        boolean z;
        if (Jp.f17129puWeUzyhK && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f20763oBRSAaY.iterator();
                N.m18281oBRSAaY(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    C0298Pe.zyhKqkFVOX zyhkqkfvox = (C0298Pe.zyhKqkFVOX) it.next();
                    if (this.f20761jtfZsNJMlC.size() >= m22552lCixm()) {
                        break;
                    }
                    if (zyhkqkfvox.m18482ixm().get() < m22551fZsNJMl()) {
                        it.remove();
                        zyhkqkfvox.m18482ixm().incrementAndGet();
                        N.m18281oBRSAaY(zyhkqkfvox, "asyncCall");
                        arrayList.add(zyhkqkfvox);
                        this.f20761jtfZsNJMlC.add(zyhkqkfvox);
                    }
                }
                z = m22549DjtfZs() > 0;
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((C0298Pe.zyhKqkFVOX) arrayList.get(i)).m18483zyhKqkFVOX(m22554ixm());
        }
        return z;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m22558jtfZsNJMlC(C0298Pe.zyhKqkFVOX zyhkqkfvox) {
        N.m18278jtfZsNJMlC(zyhkqkfvox, "call");
        zyhkqkfvox.m18482ixm().decrementAndGet();
        m22560oBRSAaY(this.f20761jtfZsNJMlC, zyhkqkfvox);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m22559qkFVOXoBRSAaY(C0298Pe c0298Pe) {
        N.m18278jtfZsNJMlC(c0298Pe, "call");
        m22560oBRSAaY(this.f20762qkFVOXoBRSAaY, c0298Pe);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m22560oBRSAaY(Deque deque, Object obj) {
        Runnable runnableM22555puWeUzyhK;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnableM22555puWeUzyhK = m22555puWeUzyhK();
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        if (m22557YbLdHgwGPDjtfZsN() || runnableM22555puWeUzyhK == null) {
            return;
        }
        runnableM22555puWeUzyhK.run();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HgwGPDjtfZsN(ExecutorService executorService) {
        this();
        N.m18278jtfZsNJMlC(executorService, "executorService");
        this.f20758RSAaYb = executorService;
    }
}
