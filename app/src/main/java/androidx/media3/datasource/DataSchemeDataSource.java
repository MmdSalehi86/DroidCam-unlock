package androidx.media3.datasource;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class DataSchemeDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f8342puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte[] f8343jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f8344qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DataSpec f8345oBRSAaY;

    public DataSchemeDataSource() {
        super(false);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f8343jtfZsNJMlC != null) {
            this.f8343jtfZsNJMlC = null;
            m8491EcrQTnpuWeU();
        }
        this.f8345oBRSAaY = null;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f8342puWeUzyhK;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(Util.m8338lCixm(this.f8343jtfZsNJMlC), this.f8344qkFVOXoBRSAaY, bArr, i, iMin);
        this.f8344qkFVOXoBRSAaY += iMin;
        this.f8342puWeUzyhK -= iMin;
        m8492RSAaYbLdHgwGP(iMin);
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws ParserException, DataSourceException {
        m8494zyhKqkFVOX(dataSpec);
        this.f8345oBRSAaY = dataSpec;
        Uri uriNormalizeScheme = dataSpec.f8360zyhKqkFVOX.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        Assertions.m8057EcrQTnpuWeUzy("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM8412DjtfZsNJ = Util.m8412DjtfZsNJ(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrM8412DjtfZsNJ.length != 2) {
            throw ParserException.m7660EcrQTnpuWeUzy("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM8412DjtfZsNJ[1];
        if (strArrM8412DjtfZsNJ[0].contains(";base64")) {
            try {
                this.f8343jtfZsNJMlC = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.m7660EcrQTnpuWeUzy("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f8343jtfZsNJMlC = Util.m8377xm(URLDecoder.decode(str, AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX.name()));
        }
        long j = dataSpec.f8363qkFVOXoBRSAaY;
        byte[] bArr = this.f8343jtfZsNJMlC;
        if (j > bArr.length) {
            this.f8343jtfZsNJMlC = null;
            throw new DataSourceException(2008);
        }
        int i = (int) j;
        this.f8344qkFVOXoBRSAaY = i;
        int length = bArr.length - i;
        this.f8342puWeUzyhK = length;
        long j2 = dataSpec.f8359puWeUzyhK;
        if (j2 != -1) {
            this.f8342puWeUzyhK = (int) Math.min(length, j2);
        }
        m8493OXoBRSAaYbL(dataSpec);
        long j3 = dataSpec.f8359puWeUzyhK;
        return j3 != -1 ? j3 : this.f8342puWeUzyhK;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        DataSpec dataSpec = this.f8345oBRSAaY;
        if (dataSpec != null) {
            return dataSpec.f8360zyhKqkFVOX;
        }
        return null;
    }
}
