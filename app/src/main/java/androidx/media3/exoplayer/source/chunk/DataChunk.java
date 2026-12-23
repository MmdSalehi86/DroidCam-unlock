package androidx.media3.exoplayer.source.chunk;

import androidx.media3.datasource.DataSourceUtil;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public byte[] f10788fZsNJMl;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public volatile boolean f10789YbLdHgwGPDjtfZsN;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() {
        try {
            this.f10748lCixm.mo8482EcrQTnpuWeUzy(this.f10746EcrQTnpuWeUzy);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f10789YbLdHgwGPDjtfZsN) {
                m11289jtfZsNJMlC(i2);
                i = this.f10748lCixm.read(this.f10788fZsNJMl, i2, Http2.INITIAL_MAX_FRAME_SIZE);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f10789YbLdHgwGPDjtfZsN) {
                m11290oBRSAaY(this.f10788fZsNJMl, i2);
            }
        } finally {
            DataSourceUtil.m8503zyhKqkFVOX(this.f10748lCixm);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo11032EcrQTnpuWeUzy() {
        this.f10789YbLdHgwGPDjtfZsN = true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m11289jtfZsNJMlC(int i) {
        byte[] bArr = this.f10788fZsNJMl;
        if (bArr.length < i + Http2.INITIAL_MAX_FRAME_SIZE) {
            this.f10788fZsNJMl = Arrays.copyOf(bArr, bArr.length + Http2.INITIAL_MAX_FRAME_SIZE);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract void m11290oBRSAaY(byte[] bArr, int i);
}
