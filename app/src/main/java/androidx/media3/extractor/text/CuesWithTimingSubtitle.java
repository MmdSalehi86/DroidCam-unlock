package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.CuesWithTimingSubtitle;
import com.dev47apps.obsdroidcam.AbstractC0753ib;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.X;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CuesWithTimingSubtitle implements Subtitle {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final AbstractC0753ib f12645VOXoBRSAa = AbstractC0753ib.m20467ixm().m20468RSAaYb(new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.ᅁk㭍F㝸VⳣçẳO㥍ÕㇾØᶏXဦÞᚭö㶝Ò㹶ä㚤o㺡B㰥íᝃü㶔Î㓆ÔጘýⰡRဒSᑕAቷÑᱪaᚣê㟮ã㼣æᄎYፙÐ㼸bᴝÓⱴLᒽd
        @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
        public final Object apply(Object obj) {
            return Long.valueOf(CuesWithTimingSubtitle.m12763ixm(((CuesWithTiming) obj).f12641EcrQTnpuWeUzy));
        }
    });

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long[] f12646EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TnpuWeUzyhK f12647hKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public CuesWithTimingSubtitle(List list) {
        if (list.size() == 1) {
            CuesWithTiming cuesWithTiming = (CuesWithTiming) X.m19305qkFVOXoBRSAaY(list);
            long jM12763ixm = m12763ixm(cuesWithTiming.f12641EcrQTnpuWeUzy);
            if (cuesWithTiming.f12643ixm == -9223372036854775807L) {
                this.f12647hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(cuesWithTiming.f12644zyhKqkFVOX);
                this.f12646EcrQTnpuWeUz = new long[]{jM12763ixm};
                return;
            } else {
                this.f12647hKqkFVOX = TnpuWeUzyhK.m22161VOXoBRSAa(cuesWithTiming.f12644zyhKqkFVOX, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ());
                this.f12646EcrQTnpuWeUz = new long[]{jM12763ixm, cuesWithTiming.f12643ixm + jM12763ixm};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f12646EcrQTnpuWeUz = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        TnpuWeUzyhK tnpuWeUzyhKM22159lCixm = TnpuWeUzyhK.m22159lCixm(f12645VOXoBRSAa, list);
        int i = 0;
        for (int i2 = 0; i2 < tnpuWeUzyhKM22159lCixm.size(); i2++) {
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) tnpuWeUzyhKM22159lCixm.get(i2);
            long jM12763ixm2 = m12763ixm(cuesWithTiming2.f12641EcrQTnpuWeUzy);
            long j = cuesWithTiming2.f12643ixm + jM12763ixm2;
            if (i != 0) {
                int i3 = i - 1;
                long j2 = this.f12646EcrQTnpuWeUz[i3];
                if (j2 < jM12763ixm2) {
                    this.f12646EcrQTnpuWeUz[i] = jM12763ixm2;
                    arrayList.add(cuesWithTiming2.f12644zyhKqkFVOX);
                    i++;
                } else if (j2 == jM12763ixm2 && ((TnpuWeUzyhK) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, cuesWithTiming2.f12644zyhKqkFVOX);
                } else {
                    Log.m8166puWeUzyhK("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f12646EcrQTnpuWeUz[i3] = jM12763ixm2;
                    arrayList.set(i3, cuesWithTiming2.f12644zyhKqkFVOX);
                }
            } else {
                this.f12646EcrQTnpuWeUz[i] = jM12763ixm2;
                arrayList.add(cuesWithTiming2.f12644zyhKqkFVOX);
                i++;
            }
            if (cuesWithTiming2.f12643ixm != -9223372036854775807L) {
                this.f12646EcrQTnpuWeUz[i] = j;
                arrayList.add(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ());
                i++;
            }
        }
        this.f12647hKqkFVOX = TnpuWeUzyhK.m22163DjtfZsNJMl(arrayList);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m12763ixm(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TnpuWeUzyhK mo12768puWeUzyhK(long j) {
        int iM8388puWeUzyhK = Util.m8388puWeUzyhK(this.f12646EcrQTnpuWeUz, j, true, false);
        return iM8388puWeUzyhK == -1 ? TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ() : (TnpuWeUzyhK) this.f12647hKqkFVOX.get(iM8388puWeUzyhK);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo12766RSAaYb(long j) {
        int iM8326RSAaYb = Util.m8326RSAaYb(this.f12646EcrQTnpuWeUz, j, false, false);
        if (iM8326RSAaYb < this.f12647hKqkFVOX.size()) {
            return iM8326RSAaYb;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo12767lCixm() {
        return this.f12647hKqkFVOX.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long mo12769oBRSAaY(int i) {
        Assertions.m8063zyhKqkFVOX(i < this.f12647hKqkFVOX.size());
        return this.f12646EcrQTnpuWeUz[i];
    }
}
