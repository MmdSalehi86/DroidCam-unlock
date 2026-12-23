package com.dev47apps.obsdroidcam;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public final class Ll {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f17221EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Gl f17222RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f17223ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Ml f17224zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f17225jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f17226oBRSAaY;

    public Ll(Ml ml, String str) {
        N.m18278jtfZsNJMlC(ml, "taskRunner");
        N.m18278jtfZsNJMlC(str, "name");
        this.f17224zyhKqkFVOX = ml;
        this.f17221EcrQTnpuWeUzy = str;
        this.f17226oBRSAaY = new ArrayList();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static /* synthetic */ void m18047fZsNJMl(Ll ll, Gl gl, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ll.m18051lCixm(gl, j);
    }

    public String toString() {
        return this.f17221EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m18048EcrQTnpuWeUzy() {
        Gl gl = this.f17222RSAaYb;
        if (gl != null) {
            N.m18273ixm(gl);
            if (gl.m17592zyhKqkFVOX()) {
                this.f17225jtfZsNJMlC = true;
            }
        }
        int size = this.f17226oBRSAaY.size() - 1;
        boolean z = false;
        if (size < 0) {
            return false;
        }
        while (true) {
            int i = size - 1;
            if (((Gl) this.f17226oBRSAaY.get(size)).m17592zyhKqkFVOX()) {
                Gl gl2 = (Gl) this.f17226oBRSAaY.get(size);
                if (Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE)) {
                    Jl.m17793ixm(gl2, this, "canceled");
                }
                this.f17226oBRSAaY.remove(size);
                z = true;
            }
            if (i < 0) {
                return z;
            }
            size = i;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m18049DjtfZs(Gl gl) {
        this.f17222RSAaYb = gl;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m18050RSAaYb() {
        return this.f17225jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m18051lCixm(Gl gl, long j) {
        N.m18278jtfZsNJMlC(gl, "task");
        synchronized (this.f17224zyhKqkFVOX) {
            if (!m18060qkFVOXoBRSAaY()) {
                if (m18057YbLdHgwGPDjtfZsN(gl, j, false)) {
                    m18055puWeUzyhK().m18217puWeUzyhK(this);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } else if (gl.m17592zyhKqkFVOX()) {
                if (Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE)) {
                    Jl.m17793ixm(gl, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE)) {
                    Jl.m17793ixm(gl, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m18052RSAaYbLdHgwGP() {
        if (Jp.f17129puWeUzyhK && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f17224zyhKqkFVOX) {
            try {
                m18058zyhKq(true);
                if (m18048EcrQTnpuWeUzy()) {
                    m18055puWeUzyhK().m18217puWeUzyhK(this);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m18053qkFVOXoB(boolean z) {
        this.f17225jtfZsNJMlC = z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Gl m18054ixm() {
        return this.f17222RSAaYb;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Ml m18055puWeUzyhK() {
        return this.f17224zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m18056zyhKqkFVOX() {
        if (Jp.f17129puWeUzyhK && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f17224zyhKqkFVOX) {
            try {
                if (m18048EcrQTnpuWeUzy()) {
                    m18055puWeUzyhK().m18217puWeUzyhK(this);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m18057YbLdHgwGPDjtfZsN(Gl gl, long j, boolean z) {
        N.m18278jtfZsNJMlC(gl, "task");
        gl.m17595oBRSAaY(this);
        long jNanoTime = this.f17224zyhKqkFVOX.m18219qkFVOXoBRSAaY().nanoTime();
        long j2 = jNanoTime + j;
        int iIndexOf = this.f17226oBRSAaY.indexOf(gl);
        if (iIndexOf != -1) {
            if (gl.m17591ixm() <= j2) {
                if (Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE)) {
                    Jl.m17793ixm(gl, this, "already scheduled");
                }
                return false;
            }
            this.f17226oBRSAaY.remove(iIndexOf);
        }
        gl.m17594qkFVOXoBRSAaY(j2);
        if (Ml.f17325puWeUzyhK.m18221zyhKqkFVOX().isLoggable(Level.FINE)) {
            Jl.m17793ixm(gl, this, z ? N.m18266DjtfZs("run again after ", Jl.m17792EcrQTnpuWeUzy(j2 - jNanoTime)) : N.m18266DjtfZs("scheduled after ", Jl.m17792EcrQTnpuWeUzy(j2 - jNanoTime)));
        }
        Iterator it = this.f17226oBRSAaY.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((Gl) it.next()).m17591ixm() - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f17226oBRSAaY.size();
        }
        this.f17226oBRSAaY.add(size, gl);
        return size == 0;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m18058zyhKq(boolean z) {
        this.f17223ixm = z;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m18059jtfZsNJMlC() {
        return this.f17221EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m18060qkFVOXoBRSAaY() {
        return this.f17223ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List m18061oBRSAaY() {
        return this.f17226oBRSAaY;
    }
}
