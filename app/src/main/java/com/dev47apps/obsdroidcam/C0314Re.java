package com.dev47apps.obsdroidcam;

import java.lang.ref.Reference;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0314Re {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zyhKqkFVOX f17659jtfZsNJMlC = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f17660EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final EcrQTnpuWeUzy f17661RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Ll f17662ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f17663zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ConcurrentLinkedQueue f17664oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Re$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends Gl {
        public EcrQTnpuWeUzy(String str) {
            super(str, false, 2, null);
        }

        @Override // com.dev47apps.obsdroidcam.Gl
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public long mo17593jtfZsNJMlC() {
            return C0314Re.this.m18709EcrQTnpuWeUzy(System.nanoTime());
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Re$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public C0314Re(Ml ml, int i, long j, TimeUnit timeUnit) {
        N.m18278jtfZsNJMlC(ml, "taskRunner");
        N.m18278jtfZsNJMlC(timeUnit, "timeUnit");
        this.f17663zyhKqkFVOX = i;
        this.f17660EcrQTnpuWeUzy = timeUnit.toNanos(j);
        this.f17662ixm = ml.m18215lCixm();
        this.f17661RSAaYb = new EcrQTnpuWeUzy(N.m18266DjtfZs(Jp.f17127lCixm, " ConnectionPool"));
        this.f17664oBRSAaY = new ConcurrentLinkedQueue();
        if (j <= 0) {
            throw new IllegalArgumentException(N.m18266DjtfZs("keepAliveDuration <= 0: ", Long.valueOf(j)).toString());
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m18709EcrQTnpuWeUzy(long j) {
        int i = 0;
        long j2 = Long.MIN_VALUE;
        C0306Qe c0306Qe = null;
        int i2 = 0;
        for (C0306Qe c0306Qe2 : this.f17664oBRSAaY) {
            N.m18281oBRSAaY(c0306Qe2, "connection");
            synchronized (c0306Qe2) {
                if (m18710RSAaYb(c0306Qe2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long jM18663RSAaYbLdHgwGP = j - c0306Qe2.m18663RSAaYbLdHgwGP();
                    if (jM18663RSAaYbLdHgwGP > j2) {
                        c0306Qe = c0306Qe2;
                        j2 = jM18663RSAaYbLdHgwGP;
                    }
                    Ho ho = Ho.f16996zyhKqkFVOX;
                }
            }
        }
        long j3 = this.f17660EcrQTnpuWeUzy;
        if (j2 < j3 && i <= this.f17663zyhKqkFVOX) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        N.m18273ixm(c0306Qe);
        synchronized (c0306Qe) {
            if (!c0306Qe.m18671zyhKq().isEmpty()) {
                return 0L;
            }
            if (c0306Qe.m18663RSAaYbLdHgwGP() + j2 != j) {
                return 0L;
            }
            c0306Qe.m18670LdHgwGPDjtfZsNJM(true);
            this.f17664oBRSAaY.remove(c0306Qe);
            Jp.m17837zyhKq(c0306Qe.m18679jtfZsNJMlC());
            if (this.f17664oBRSAaY.isEmpty()) {
                this.f17662ixm.m18056zyhKqkFVOX();
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m18710RSAaYb(C0306Qe c0306Qe, long j) {
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(c0306Qe)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + c0306Qe);
        }
        List listM18671zyhKq = c0306Qe.m18671zyhKq();
        int i = 0;
        while (i < listM18671zyhKq.size()) {
            Reference reference = (Reference) listM18671zyhKq.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().mo20768qkFVOXoB("A connection to " + c0306Qe.m18666EcrQTnpuWeUz().m19055zyhKqkFVOX().m22309DjtfZs() + " was leaked. Did you forget to close a response body?", ((C0298Pe.EcrQTnpuWeUzy) reference).m18479zyhKqkFVOX());
                listM18671zyhKq.remove(i);
                c0306Qe.m18670LdHgwGPDjtfZsNJM(true);
                if (listM18671zyhKq.isEmpty()) {
                    c0306Qe.m18657RSAaY(j - this.f17660EcrQTnpuWeUzy);
                    return 0;
                }
            }
        }
        return listM18671zyhKq.size();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m18711ixm(C0306Qe c0306Qe) {
        N.m18278jtfZsNJMlC(c0306Qe, "connection");
        if (Jp.f17129puWeUzyhK && !Thread.holdsLock(c0306Qe)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + c0306Qe);
        }
        if (!c0306Qe.m18654EcrQTnpuWeU() && this.f17663zyhKqkFVOX != 0) {
            Ll.m18047fZsNJMl(this.f17662ixm, this.f17661RSAaYb, 0L, 2, null);
            return false;
        }
        c0306Qe.m18670LdHgwGPDjtfZsNJM(true);
        this.f17664oBRSAaY.remove(c0306Qe);
        if (this.f17664oBRSAaY.isEmpty()) {
            this.f17662ixm.m18056zyhKqkFVOX();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0024, B:15:0x0033, B:13:0x002d, B:18:0x0037), top: B:26:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0037 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m18712zyhKqkFVOX(C1569RSAaYbLdHg c1569RSAaYbLdHg, C0298Pe c0298Pe, List list, boolean z) {
        N.m18278jtfZsNJMlC(c1569RSAaYbLdHg, "address");
        N.m18278jtfZsNJMlC(c0298Pe, "call");
        for (C0306Qe c0306Qe : this.f17664oBRSAaY) {
            N.m18281oBRSAaY(c0306Qe, "connection");
            synchronized (c0306Qe) {
                if (z) {
                    try {
                        if (c0306Qe.m18674xm()) {
                            if (c0306Qe.m18665ixm(c1569RSAaYbLdHg, list)) {
                                c0298Pe.m18466ixm(c0306Qe);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (c0306Qe.m18665ixm(c1569RSAaYbLdHg, list)) {
                    c0298Pe.m18466ixm(c0306Qe);
                    return true;
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m18713oBRSAaY(C0306Qe c0306Qe) {
        N.m18278jtfZsNJMlC(c0306Qe, "connection");
        if (!Jp.f17129puWeUzyhK || Thread.holdsLock(c0306Qe)) {
            this.f17664oBRSAaY.add(c0306Qe);
            Ll.m18047fZsNJMl(this.f17662ixm, this.f17661RSAaYb, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + c0306Qe);
    }
}
