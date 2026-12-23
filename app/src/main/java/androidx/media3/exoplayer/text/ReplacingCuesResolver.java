package androidx.media3.exoplayer.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.X;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class ReplacingCuesResolver implements CuesResolver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f10909zyhKqkFVOX = new ArrayList();

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void clear() {
        this.f10909zyhKqkFVOX.clear();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public TnpuWeUzyhK mo11377EcrQTnpuWeUzy(long j) {
        int iM11385jtfZsNJMlC = m11385jtfZsNJMlC(j);
        if (iM11385jtfZsNJMlC == 0) {
            return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        }
        CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f10909zyhKqkFVOX.get(iM11385jtfZsNJMlC - 1);
        long j2 = cuesWithTiming.f12642RSAaYb;
        return (j2 == -9223372036854775807L || j < j2) ? cuesWithTiming.f12644zyhKqkFVOX : TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo11378RSAaYb(long j) {
        if (this.f10909zyhKqkFVOX.isEmpty() || j < ((CuesWithTiming) this.f10909zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < this.f10909zyhKqkFVOX.size(); i++) {
            long j2 = ((CuesWithTiming) this.f10909zyhKqkFVOX.get(i)).f12641EcrQTnpuWeUzy;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f10909zyhKqkFVOX.get(i - 1);
                long j3 = cuesWithTiming.f12642RSAaYb;
                return (j3 == -9223372036854775807L || j3 > j) ? cuesWithTiming.f12641EcrQTnpuWeUzy : j3;
            }
        }
        CuesWithTiming cuesWithTiming2 = (CuesWithTiming) X.m19297RSAaYb(this.f10909zyhKqkFVOX);
        long j4 = cuesWithTiming2.f12642RSAaYb;
        return (j4 == -9223372036854775807L || j < j4) ? cuesWithTiming2.f12641EcrQTnpuWeUzy : j4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo11379ixm(CuesWithTiming cuesWithTiming, long j) {
        boolean z;
        Assertions.m8063zyhKqkFVOX(cuesWithTiming.f12641EcrQTnpuWeUzy != -9223372036854775807L);
        if (cuesWithTiming.f12641EcrQTnpuWeUzy <= j) {
            long j2 = cuesWithTiming.f12642RSAaYb;
            if (j2 == -9223372036854775807L || j < j2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = this.f10909zyhKqkFVOX.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.f12641EcrQTnpuWeUzy >= ((CuesWithTiming) this.f10909zyhKqkFVOX.get(size)).f12641EcrQTnpuWeUzy) {
                this.f10909zyhKqkFVOX.add(size + 1, cuesWithTiming);
                return z;
            }
            if (((CuesWithTiming) this.f10909zyhKqkFVOX.get(size)).f12641EcrQTnpuWeUzy <= j) {
                z = false;
            }
        }
        this.f10909zyhKqkFVOX.add(0, cuesWithTiming);
        return z;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public long mo11380zyhKqkFVOX(long j) {
        if (this.f10909zyhKqkFVOX.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((CuesWithTiming) this.f10909zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy) {
            return ((CuesWithTiming) this.f10909zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy;
        }
        for (int i = 1; i < this.f10909zyhKqkFVOX.size(); i++) {
            CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f10909zyhKqkFVOX.get(i);
            if (j < cuesWithTiming.f12641EcrQTnpuWeUzy) {
                long j2 = ((CuesWithTiming) this.f10909zyhKqkFVOX.get(i - 1)).f12642RSAaYb;
                return (j2 == -9223372036854775807L || j2 <= j || j2 >= cuesWithTiming.f12641EcrQTnpuWeUzy) ? cuesWithTiming.f12641EcrQTnpuWeUzy : j2;
            }
        }
        long j3 = ((CuesWithTiming) X.m19297RSAaYb(this.f10909zyhKqkFVOX)).f12642RSAaYb;
        if (j3 == -9223372036854775807L || j >= j3) {
            return Long.MIN_VALUE;
        }
        return j3;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m11385jtfZsNJMlC(long j) {
        for (int i = 0; i < this.f10909zyhKqkFVOX.size(); i++) {
            if (j < ((CuesWithTiming) this.f10909zyhKqkFVOX.get(i)).f12641EcrQTnpuWeUzy) {
                return i;
            }
        }
        return this.f10909zyhKqkFVOX.size();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo11381oBRSAaY(long j) {
        int iM11385jtfZsNJMlC = m11385jtfZsNJMlC(j);
        if (iM11385jtfZsNJMlC > 0) {
            this.f10909zyhKqkFVOX.subList(0, iM11385jtfZsNJMlC).clear();
        }
    }
}
