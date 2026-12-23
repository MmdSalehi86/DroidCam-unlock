package androidx.media3.exoplayer.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.dev47apps.obsdroidcam.AbstractC0753ib;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MergingCuesResolver implements CuesResolver {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final AbstractC0753ib f10907EcrQTnpuWeUzy = AbstractC0753ib.m20467ixm().m20468RSAaYb(new InterfaceC1631oBRSAaYbLdHgw() { // from class: androidx.media3.exoplayer.text.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
        @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
        public final Object apply(Object obj) {
            return Long.valueOf(((CuesWithTiming) obj).f12641EcrQTnpuWeUzy);
        }
    }).m20469zyhKqkFVOX(AbstractC0753ib.m20467ixm().mo18359oBRSAaY().m20468RSAaYb(new InterfaceC1631oBRSAaYbLdHgw() { // from class: androidx.media3.exoplayer.text.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
        @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
        public final Object apply(Object obj) {
            return Long.valueOf(((CuesWithTiming) obj).f12643ixm);
        }
    }));

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f10908zyhKqkFVOX = new ArrayList();

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void clear() {
        this.f10908zyhKqkFVOX.clear();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public TnpuWeUzyhK mo11377EcrQTnpuWeUzy(long j) {
        if (!this.f10908zyhKqkFVOX.isEmpty()) {
            if (j >= ((CuesWithTiming) this.f10908zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.f10908zyhKqkFVOX.size(); i++) {
                    CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f10908zyhKqkFVOX.get(i);
                    if (j >= cuesWithTiming.f12641EcrQTnpuWeUzy && j < cuesWithTiming.f12642RSAaYb) {
                        arrayList.add(cuesWithTiming);
                    }
                    if (j < cuesWithTiming.f12641EcrQTnpuWeUzy) {
                        break;
                    }
                }
                TnpuWeUzyhK tnpuWeUzyhKM22159lCixm = TnpuWeUzyhK.m22159lCixm(f10907EcrQTnpuWeUzy, arrayList);
                TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
                for (int i2 = 0; i2 < tnpuWeUzyhKM22159lCixm.size(); i2++) {
                    zyhkqkfvoxM22160EcrQTnpuWeU.m22179fZsNJMl(((CuesWithTiming) tnpuWeUzyhKM22159lCixm.get(i2)).f12644zyhKqkFVOX);
                }
                return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
            }
        }
        return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo11378RSAaYb(long j) {
        if (this.f10908zyhKqkFVOX.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((CuesWithTiming) this.f10908zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy) {
            return -9223372036854775807L;
        }
        long jMax = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(0)).f12641EcrQTnpuWeUzy;
        for (int i = 0; i < this.f10908zyhKqkFVOX.size(); i++) {
            long j2 = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12641EcrQTnpuWeUzy;
            long j3 = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12642RSAaYb;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo11379ixm(CuesWithTiming cuesWithTiming, long j) {
        Assertions.m8063zyhKqkFVOX(cuesWithTiming.f12641EcrQTnpuWeUzy != -9223372036854775807L);
        Assertions.m8063zyhKqkFVOX(cuesWithTiming.f12643ixm != -9223372036854775807L);
        boolean z = cuesWithTiming.f12641EcrQTnpuWeUzy <= j && j < cuesWithTiming.f12642RSAaYb;
        for (int size = this.f10908zyhKqkFVOX.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.f12641EcrQTnpuWeUzy >= ((CuesWithTiming) this.f10908zyhKqkFVOX.get(size)).f12641EcrQTnpuWeUzy) {
                this.f10908zyhKqkFVOX.add(size + 1, cuesWithTiming);
                return z;
            }
        }
        this.f10908zyhKqkFVOX.add(0, cuesWithTiming);
        return z;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public long mo11380zyhKqkFVOX(long j) {
        long jMin = -9223372036854775807L;
        for (int i = 0; i < this.f10908zyhKqkFVOX.size(); i++) {
            long j2 = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12641EcrQTnpuWeUzy;
            long j3 = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12642RSAaYb;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo11381oBRSAaY(long j) {
        int i = 0;
        while (i < this.f10908zyhKqkFVOX.size()) {
            long j2 = ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12641EcrQTnpuWeUzy;
            if (j > j2 && j > ((CuesWithTiming) this.f10908zyhKqkFVOX.get(i)).f12642RSAaYb) {
                this.f10908zyhKqkFVOX.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
