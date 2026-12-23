package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.es, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0590es {
    public volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    public volatile /* synthetic */ int consumerIndex$volatile;
    public volatile /* synthetic */ Object lastScheduledTask$volatile;
    public volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicReferenceArray f18961zyhKqkFVOX = new AtomicReferenceArray(128);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18957EcrQTnpuWeUzy = AtomicReferenceFieldUpdater.newUpdater(C0590es.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f18959ixm = AtomicIntegerFieldUpdater.newUpdater(C0590es.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f18958RSAaYb = AtomicIntegerFieldUpdater.newUpdater(C0590es.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f18960oBRSAaY = AtomicIntegerFieldUpdater.newUpdater(C0590es.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Hl m20267EcrQTnpuWeUzy(Hl hl) {
        if (m20281oBRSAaY() == 127) {
            return hl;
        }
        if (hl.f16991EcrQTnpuWeUz) {
            f18960oBRSAaY.incrementAndGet(this);
        }
        int i = f18959ixm.get(this) & 127;
        while (this.f18961zyhKqkFVOX.get(i) != null) {
            Thread.yield();
        }
        this.f18961zyhKqkFVOX.lazySet(i, hl);
        f18959ixm.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Hl m20268DjtfZs() {
        return m20273RSAaYbLdHgwGP(true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m20269fZsNJMl(C2603lCixm c2603lCixm) {
        Hl hl = (Hl) f18957EcrQTnpuWeUzy.getAndSet(this, null);
        if (hl != null) {
            c2603lCixm.m17540zyhKqkFVOX(hl);
        }
        while (m20278zyhKq(c2603lCixm)) {
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Hl m20270EcrQTnpuWeU(int i) {
        int i2 = f18958RSAaYb.get(this);
        int i3 = f18959ixm.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && f18960oBRSAaY.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            Hl hlM20280zyhKqkFVOX = m20280zyhKqkFVOX(i2, z);
            if (hlM20280zyhKqkFVOX != null) {
                return hlM20280zyhKqkFVOX;
            }
            i2 = i4;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m20271lCixm() {
        return f18957EcrQTnpuWeUzy.get(this) != null ? m20281oBRSAaY() + 1 : m20281oBRSAaY();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final long m20272DjtfZsNJMl(int i, C0365Ye c0365Ye) {
        Hl hl;
        do {
            hl = (Hl) f18957EcrQTnpuWeUzy.get(this);
            if (hl == null) {
                return -2L;
            }
            if (((hl.f16991EcrQTnpuWeUz ? 1 : 2) & i) == 0) {
                return -2L;
            }
            long jMo18681zyhKqkFVOX = Nl.f17405jtfZsNJMlC.mo18681zyhKqkFVOX() - hl.f16992hKqkFVOX;
            long j = Nl.f17401EcrQTnpuWeUzy;
            if (jMo18681zyhKqkFVOX < j) {
                return j - jMo18681zyhKqkFVOX;
            }
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f18957EcrQTnpuWeUzy, this, hl, null));
        c0365Ye.f18220hKqkFVOX = hl;
        return -1L;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Hl m20273RSAaYbLdHgwGP(boolean z) {
        Hl hl;
        do {
            hl = (Hl) f18957EcrQTnpuWeUzy.get(this);
            if (hl == null || hl.f16991EcrQTnpuWeUz != z) {
                int i = f18958RSAaYb.get(this);
                int i2 = f18959ixm.get(this);
                while (i != i2) {
                    if (z && f18960oBRSAaY.get(this) == 0) {
                        return null;
                    }
                    i2--;
                    Hl hlM20280zyhKqkFVOX = m20280zyhKqkFVOX(i2, z);
                    if (hlM20280zyhKqkFVOX != null) {
                        return hlM20280zyhKqkFVOX;
                    }
                }
                return null;
            }
        } while (!AbstractC1691zyhKq.m22949zyhKqkFVOX(f18957EcrQTnpuWeUzy, this, hl, null));
        return hl;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Hl m20274qkFVOXoB() {
        Hl hl;
        while (true) {
            int i = f18958RSAaYb.get(this);
            if (i - f18959ixm.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (f18958RSAaYb.compareAndSet(this, i, i + 1) && (hl = (Hl) this.f18961zyhKqkFVOX.getAndSet(i2, null)) != null) {
                m20275ixm(hl);
                return hl;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m20275ixm(Hl hl) {
        if (hl == null || !hl.f16991EcrQTnpuWeUz) {
            return;
        }
        f18960oBRSAaY.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Hl m20276zyhKqkFVOX(Hl hl, boolean z) {
        if (z) {
            return m20267EcrQTnpuWeUzy(hl);
        }
        Hl hl2 = (Hl) f18957EcrQTnpuWeUzy.getAndSet(this, hl);
        if (hl2 == null) {
            return null;
        }
        return m20267EcrQTnpuWeUzy(hl2);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Hl m20277YbLdHgwGPDjtfZsN() {
        Hl hl = (Hl) f18957EcrQTnpuWeUzy.getAndSet(this, null);
        return hl == null ? m20274qkFVOXoB() : hl;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m20278zyhKq(C2603lCixm c2603lCixm) {
        Hl hlM20274qkFVOXoB = m20274qkFVOXoB();
        if (hlM20274qkFVOXoB == null) {
            return false;
        }
        c2603lCixm.m17540zyhKqkFVOX(hlM20274qkFVOXoB);
        return true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final long m20279OXoBRSAaYbL(int i, C0365Ye c0365Ye) {
        Hl hlM20274qkFVOXoB = i == 3 ? m20274qkFVOXoB() : m20270EcrQTnpuWeU(i);
        if (hlM20274qkFVOXoB == null) {
            return m20272DjtfZsNJMl(i, c0365Ye);
        }
        c0365Ye.f18220hKqkFVOX = hlM20274qkFVOXoB;
        return -1L;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Hl m20280zyhKqkFVOX(int i, boolean z) {
        int i2 = i & 127;
        Hl hl = (Hl) this.f18961zyhKqkFVOX.get(i2);
        if (hl == null || hl.f16991EcrQTnpuWeUz != z || !AbstractC2081kFVOXoB.m24705zyhKqkFVOX(this.f18961zyhKqkFVOX, i2, hl, null)) {
            return null;
        }
        if (z) {
            f18960oBRSAaY.decrementAndGet(this);
        }
        return hl;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m20281oBRSAaY() {
        return f18959ixm.get(this) - f18958RSAaYb.get(this);
    }
}
