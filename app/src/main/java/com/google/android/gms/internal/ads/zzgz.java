package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgz {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgy f41953zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzgx f41954jtfZsNJMlC;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayDeque f41950EcrQTnpuWeUzy = new ArrayDeque();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayDeque f41952ixm = new ArrayDeque();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final PriorityQueue f41951RSAaYb = new PriorityQueue();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f41955oBRSAaY = -1;

    public zzgz(zzgy zzgyVar) {
        this.f41953zyhKqkFVOX = zzgyVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m37644EcrQTnpuWeUzy() {
        return this.f41955oBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m37645RSAaYb() {
        this.f41951RSAaYb.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r7 < r0.f41892EcrQTnpuWeUz) goto L33;
     */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m37646ixm(long j, zzet zzetVar) {
        if (j != -9223372036854775807L) {
            int i = this.f41955oBRSAaY;
            if (i != 0) {
                if (i != -1) {
                    PriorityQueue priorityQueue = this.f41951RSAaYb;
                    if (priorityQueue.size() >= this.f41955oBRSAaY) {
                        zzgx zzgxVar = (zzgx) priorityQueue.peek();
                        String str = zzfl.f39469zyhKqkFVOX;
                    }
                }
                ArrayDeque arrayDeque = this.f41950EcrQTnpuWeUzy;
                zzet zzetVar2 = arrayDeque.isEmpty() ? new zzet() : (zzet) arrayDeque.pop();
                zzetVar2.m35168EcrQTnpuWeUz(zzetVar.m35173LdHgwGPDjtfZsNJM());
                System.arraycopy(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35140lCixm(), zzetVar2.m35148EcrQTnpuWeU(), 0, zzetVar2.m35173LdHgwGPDjtfZsNJM());
                zzgx zzgxVar2 = this.f41954jtfZsNJMlC;
                if (zzgxVar2 != null && j == zzgxVar2.f41892EcrQTnpuWeUz) {
                    zzgxVar2.f41893hKqkFVOX.add(zzetVar2);
                    return;
                }
                ArrayDeque arrayDeque2 = this.f41952ixm;
                zzgx zzgxVar3 = arrayDeque2.isEmpty() ? new zzgx() : (zzgx) arrayDeque2.pop();
                List list = zzgxVar3.f41893hKqkFVOX;
                zzgtj.m37382lCixm(list.isEmpty());
                zzgxVar3.f41892EcrQTnpuWeUz = j;
                list.add(zzetVar2);
                this.f41951RSAaYb.add(zzgxVar3);
                this.f41954jtfZsNJMlC = zzgxVar3;
                int i2 = this.f41955oBRSAaY;
                if (i2 != -1) {
                    m37648jtfZsNJMlC(i2);
                    return;
                }
                return;
            }
        } else {
            j = -9223372036854775807L;
        }
        this.f41953zyhKqkFVOX.mo29637zyhKqkFVOX(j, zzetVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37647zyhKqkFVOX(int i) {
        zzgtj.m37382lCixm(i >= 0);
        this.f41955oBRSAaY = i;
        m37648jtfZsNJMlC(i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m37648jtfZsNJMlC(int i) {
        List list;
        while (true) {
            PriorityQueue priorityQueue = this.f41951RSAaYb;
            if (priorityQueue.size() <= i) {
                return;
            }
            zzgx zzgxVar = (zzgx) priorityQueue.poll();
            String str = zzfl.f39469zyhKqkFVOX;
            int i2 = 0;
            while (true) {
                list = zzgxVar.f41893hKqkFVOX;
                if (i2 >= list.size()) {
                    break;
                }
                this.f41953zyhKqkFVOX.mo29637zyhKqkFVOX(zzgxVar.f41892EcrQTnpuWeUz, (zzet) list.get(i2));
                this.f41950EcrQTnpuWeUzy.push((zzet) list.get(i2));
                i2++;
            }
            list.clear();
            zzgx zzgxVar2 = this.f41954jtfZsNJMlC;
            if (zzgxVar2 != null && zzgxVar2.f41892EcrQTnpuWeUz == zzgxVar.f41892EcrQTnpuWeUz) {
                this.f41954jtfZsNJMlC = null;
            }
            this.f41952ixm.push(zzgxVar);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m37649oBRSAaY() {
        m37648jtfZsNJMlC(0);
    }
}
