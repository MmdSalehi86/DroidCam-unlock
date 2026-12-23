package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzef {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdz f37181EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CopyOnWriteArraySet f37182RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f37183lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzeb f37184ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f37185puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Thread f37186zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayDeque f37187jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Object f37188qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ArrayDeque f37189oBRSAaY;

    public zzef(Looper looper, zzdo zzdoVar, zzeb zzebVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), zzdoVar, zzebVar, true);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m34699EcrQTnpuWeUzy() {
        return Thread.currentThread() == this.f37186zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34700RSAaYb(Object obj) {
        m34701lCixm();
        CopyOnWriteArraySet<zzec> copyOnWriteArraySet = this.f37182RSAaYb;
        for (zzec zzecVar : copyOnWriteArraySet) {
            if (zzecVar.f36961zyhKqkFVOX.equals(obj)) {
                zzecVar.m34562ixm(this.f37184ixm);
                copyOnWriteArraySet.remove(zzecVar);
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m34701lCixm() {
        if (this.f37183lCixm) {
            zzgtj.m37382lCixm(m34699EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34702ixm(Object obj) {
        obj.getClass();
        synchronized (this.f37188qkFVOXoBRSAaY) {
            try {
                if (this.f37185puWeUzyhK) {
                    return;
                }
                this.f37182RSAaYb.add(new zzec(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ boolean m34703puWeUzyhK(Message message) {
        zzeb zzebVar = this.f37184ixm;
        zzebVar.getClass();
        Iterator it = this.f37182RSAaYb.iterator();
        while (it.hasNext()) {
            ((zzec) it.next()).m34561EcrQTnpuWeUzy(zzebVar);
            zzdz zzdzVar = this.f37181EcrQTnpuWeUzy;
            zzdzVar.getClass();
            if (zzdzVar.mo34398EcrQTnpuWeUzy(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzef m34704zyhKqkFVOX(Looper looper, zzdo zzdoVar, zzeb zzebVar) {
        return new zzef(this.f37182RSAaYb, looper, looper.getThread(), zzdoVar, zzebVar, this.f37183lCixm);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34705jtfZsNJMlC() {
        m34701lCixm();
        ArrayDeque arrayDeque = this.f37187jtfZsNJMlC;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f37184ixm != null) {
            zzdz zzdzVar = this.f37181EcrQTnpuWeUzy;
            zzdzVar.getClass();
            if (!zzdzVar.mo34398EcrQTnpuWeUzy(1)) {
                zzdzVar.mo34403lCixm(zzdzVar.mo34404x6428a58a(1));
            }
        }
        ArrayDeque arrayDeque2 = this.f37189oBRSAaY;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m34706qkFVOXoBRSAaY() {
        m34701lCixm();
        synchronized (this.f37188qkFVOXoBRSAaY) {
            this.f37185puWeUzyhK = true;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.f37182RSAaYb;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((zzec) it.next()).m34562ixm(this.f37184ixm);
        }
        copyOnWriteArraySet.clear();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m34707oBRSAaY(final int i, final zzea zzeaVar) {
        m34701lCixm();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f37182RSAaYb);
        this.f37187jtfZsNJMlC.add(new Runnable() { // from class: com.google.android.gms.internal.ads.zzed
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    zzea zzeaVar2 = zzeaVar;
                    ((zzec) it.next()).m34563zyhKqkFVOX(i, zzeaVar2);
                }
            }
        });
    }

    public zzef(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public zzef(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, zzdo zzdoVar, zzeb zzebVar, boolean z) {
        this.f37186zyhKqkFVOX = thread;
        this.f37182RSAaYb = copyOnWriteArraySet;
        this.f37184ixm = zzebVar;
        this.f37188qkFVOXoBRSAaY = new Object();
        this.f37189oBRSAaY = new ArrayDeque();
        this.f37187jtfZsNJMlC = new ArrayDeque();
        this.f37181EcrQTnpuWeUzy = (looper == null || zzdoVar == null || zzebVar == null) ? null : zzdoVar.mo33867ixm(looper, new Handler.Callback() { // from class: com.google.android.gms.internal.ads.zzee
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                this.f37134hKqkFVOX.m34703puWeUzyhK(message);
                return true;
            }
        });
        this.f37183lCixm = z;
    }
}
