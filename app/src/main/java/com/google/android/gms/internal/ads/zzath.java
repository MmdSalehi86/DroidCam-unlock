package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzath {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Set f28359EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final PriorityBlockingQueue f28360RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final List f28361fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final List f28362lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PriorityBlockingQueue f28363ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzasq f28364puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicInteger f28365zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzasv f28366YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzasx f28367jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzasy[] f28368qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzaso f28369oBRSAaY;

    public zzath(zzaso zzasoVar, zzasx zzasxVar, int i) {
        zzasv zzasvVar = new zzasv(new Handler(Looper.getMainLooper()));
        this.f28365zyhKqkFVOX = new AtomicInteger();
        this.f28359EcrQTnpuWeUzy = new HashSet();
        this.f28363ixm = new PriorityBlockingQueue();
        this.f28360RSAaYb = new PriorityBlockingQueue();
        this.f28362lCixm = new ArrayList();
        this.f28361fZsNJMl = new ArrayList();
        this.f28369oBRSAaY = zzasoVar;
        this.f28367jtfZsNJMlC = zzasxVar;
        this.f28368qkFVOXoBRSAaY = new zzasy[4];
        this.f28366YbLdHgwGPDjtfZsN = zzasvVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzate m30153EcrQTnpuWeUzy(zzate zzateVar) {
        zzateVar.m30132fZsNJMl(this);
        Set set = this.f28359EcrQTnpuWeUzy;
        synchronized (set) {
            set.add(zzateVar);
        }
        zzateVar.m30144YbLdHgwGPDjtfZsN(this.f28365zyhKqkFVOX.incrementAndGet());
        zzateVar.m30149oBRSAaY("add-to-queue");
        m30154RSAaYb(zzateVar, 0);
        this.f28363ixm.add(zzateVar);
        return zzateVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m30154RSAaYb(zzate zzateVar, int i) {
        List list = this.f28361fZsNJMl;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zzatf) it.next()).m30151zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30155ixm(zzate zzateVar) {
        Set set = this.f28359EcrQTnpuWeUzy;
        synchronized (set) {
            set.remove(zzateVar);
        }
        List list = this.f28362lCixm;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zzatg) it.next()).m30152zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m30154RSAaYb(zzateVar, 5);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30156zyhKqkFVOX() {
        zzasq zzasqVar = this.f28364puWeUzyhK;
        if (zzasqVar != null) {
            zzasqVar.m30114zyhKqkFVOX();
        }
        zzasy[] zzasyVarArr = this.f28368qkFVOXoBRSAaY;
        for (int i = 0; i < 4; i++) {
            zzasy zzasyVar = zzasyVarArr[i];
            if (zzasyVar != null) {
                zzasyVar.m30123zyhKqkFVOX();
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = this.f28363ixm;
        PriorityBlockingQueue priorityBlockingQueue2 = this.f28360RSAaYb;
        zzaso zzasoVar = this.f28369oBRSAaY;
        zzasv zzasvVar = this.f28366YbLdHgwGPDjtfZsN;
        zzasq zzasqVar2 = new zzasq(priorityBlockingQueue, priorityBlockingQueue2, zzasoVar, zzasvVar);
        this.f28364puWeUzyhK = zzasqVar2;
        zzasqVar2.start();
        for (int i2 = 0; i2 < 4; i2++) {
            zzasy zzasyVar2 = new zzasy(priorityBlockingQueue2, this.f28367jtfZsNJMlC, zzasoVar, zzasvVar);
            zzasyVarArr[i2] = zzasyVar2;
            zzasyVar2.start();
        }
    }
}
