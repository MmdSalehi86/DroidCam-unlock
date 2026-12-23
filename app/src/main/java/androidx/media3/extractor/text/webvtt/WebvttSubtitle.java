package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class WebvttSubtitle implements Subtitle {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long[] f13024VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long[] f13025EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f13026hKqkFVOX;

    public WebvttSubtitle(List list) {
        this.f13026hKqkFVOX = Collections.unmodifiableList(new ArrayList(list));
        this.f13025EcrQTnpuWeUz = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            WebvttCueInfo webvttCueInfo = (WebvttCueInfo) list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f13025EcrQTnpuWeUz;
            jArr[i2] = webvttCueInfo.f12994EcrQTnpuWeUzy;
            jArr[i2 + 1] = webvttCueInfo.f12995ixm;
        }
        long[] jArr2 = this.f13025EcrQTnpuWeUz;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f13024VOXoBRSAa = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo12766RSAaYb(long j) {
        int iM8326RSAaYb = Util.m8326RSAaYb(this.f13024VOXoBRSAa, j, false, false);
        if (iM8326RSAaYb < this.f13024VOXoBRSAa.length) {
            return iM8326RSAaYb;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo12767lCixm() {
        return this.f13024VOXoBRSAa.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public List mo12768puWeUzyhK(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f13026hKqkFVOX.size(); i++) {
            long[] jArr = this.f13025EcrQTnpuWeUz;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCueInfo webvttCueInfo = (WebvttCueInfo) this.f13026hKqkFVOX.get(i);
                Cue cue = webvttCueInfo.f12996zyhKqkFVOX;
                if (cue.f8084oBRSAaY == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(cue);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: androidx.media3.extractor.text.webvtt.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((WebvttCueInfo) obj).f12994EcrQTnpuWeUzy, ((WebvttCueInfo) obj2).f12994EcrQTnpuWeUzy);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((WebvttCueInfo) arrayList2.get(i3)).f12996zyhKqkFVOX.m8027zyhKqkFVOX().m8038puWeUzyhK((-1) - i3, 1).m8039zyhKqkFVOX());
        }
        return arrayList;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo12769oBRSAaY(int i) {
        Assertions.m8063zyhKqkFVOX(i >= 0);
        Assertions.m8063zyhKqkFVOX(i < this.f13024VOXoBRSAa.length);
        return this.f13024VOXoBRSAa[i];
    }
}
