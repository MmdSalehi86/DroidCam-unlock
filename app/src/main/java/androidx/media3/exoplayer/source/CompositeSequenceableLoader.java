package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.LoadingInfo;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CompositeSequenceableLoader implements SequenceableLoader {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f10250EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TnpuWeUzyhK f10251hKqkFVOX;

    public static final class SequenceableLoaderWithTrackTypes implements SequenceableLoader {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final TnpuWeUzyhK f10252EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final SequenceableLoader f10253hKqkFVOX;

        public SequenceableLoaderWithTrackTypes(SequenceableLoader sequenceableLoader, List list) {
            this.f10253hKqkFVOX = sequenceableLoader;
            this.f10252EcrQTnpuWeUz = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public long mo10767EcrQTnpuWeUzy() {
            return this.f10253hKqkFVOX.mo10767EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public TnpuWeUzyhK m10806RSAaYb() {
            return this.f10252EcrQTnpuWeUz;
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo10776ixm() {
            return this.f10253hKqkFVOX.mo10776ixm();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
            return this.f10253hKqkFVOX.mo10778zyhKqkFVOX(loadingInfo);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo10781jtfZsNJMlC(long j) {
            this.f10253hKqkFVOX.mo10781jtfZsNJMlC(j);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public long mo10784oBRSAaY() {
            return this.f10253hKqkFVOX.mo10784oBRSAaY();
        }
    }

    public CompositeSequenceableLoader(List list, List list2) {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        Assertions.m8063zyhKqkFVOX(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new SequenceableLoaderWithTrackTypes((SequenceableLoader) list.get(i), (List) list2.get(i)));
        }
        this.f10251hKqkFVOX = zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        this.f10250EcrQTnpuWeUz = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo10767EcrQTnpuWeUzy() {
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.f10251hKqkFVOX.size(); i++) {
            long jMo10767EcrQTnpuWeUzy = ((SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i)).mo10767EcrQTnpuWeUzy();
            if (jMo10767EcrQTnpuWeUzy != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo10767EcrQTnpuWeUzy);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo10776ixm() {
        for (int i = 0; i < this.f10251hKqkFVOX.size(); i++) {
            if (((SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i)).mo10776ixm()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo10778zyhKqkFVOX(LoadingInfo loadingInfo) {
        boolean zMo10778zyhKqkFVOX;
        boolean z = false;
        do {
            long jMo10767EcrQTnpuWeUzy = mo10767EcrQTnpuWeUzy();
            if (jMo10767EcrQTnpuWeUzy == Long.MIN_VALUE) {
                return z;
            }
            zMo10778zyhKqkFVOX = false;
            for (int i = 0; i < this.f10251hKqkFVOX.size(); i++) {
                long jMo10767EcrQTnpuWeUzy2 = ((SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i)).mo10767EcrQTnpuWeUzy();
                boolean z2 = jMo10767EcrQTnpuWeUzy2 != Long.MIN_VALUE && jMo10767EcrQTnpuWeUzy2 <= loadingInfo.f9026zyhKqkFVOX;
                if (jMo10767EcrQTnpuWeUzy2 == jMo10767EcrQTnpuWeUzy || z2) {
                    zMo10778zyhKqkFVOX |= ((SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i)).mo10778zyhKqkFVOX(loadingInfo);
                }
            }
            z |= zMo10778zyhKqkFVOX;
        } while (zMo10778zyhKqkFVOX);
        return z;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo10781jtfZsNJMlC(long j) {
        for (int i = 0; i < this.f10251hKqkFVOX.size(); i++) {
            ((SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i)).mo10781jtfZsNJMlC(j);
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo10784oBRSAaY() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i = 0; i < this.f10251hKqkFVOX.size(); i++) {
            SequenceableLoaderWithTrackTypes sequenceableLoaderWithTrackTypes = (SequenceableLoaderWithTrackTypes) this.f10251hKqkFVOX.get(i);
            long jMo10784oBRSAaY = sequenceableLoaderWithTrackTypes.mo10784oBRSAaY();
            if ((sequenceableLoaderWithTrackTypes.m10806RSAaYb().contains(1) || sequenceableLoaderWithTrackTypes.m10806RSAaYb().contains(2) || sequenceableLoaderWithTrackTypes.m10806RSAaYb().contains(4)) && jMo10784oBRSAaY != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo10784oBRSAaY);
            }
            if (jMo10784oBRSAaY != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo10784oBRSAaY);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f10250EcrQTnpuWeUz = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.f10250EcrQTnpuWeUz;
        return j != -9223372036854775807L ? j : jMin2;
    }
}
