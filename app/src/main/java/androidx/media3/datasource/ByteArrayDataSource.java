package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
public final class ByteArrayDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f8328fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f8329lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f8330puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f8331jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public byte[] f8332qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final UriResolver f8333oBRSAaY;

    public interface UriResolver {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        byte[] m8496zyhKqkFVOX(Uri uri);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f8328fZsNJMl) {
            this.f8328fZsNJMl = false;
            m8491EcrQTnpuWeU();
        }
        this.f8331jtfZsNJMlC = null;
        this.f8332qkFVOXoBRSAaY = null;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f8329lCixm;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(Assertions.m8060lCixm(this.f8332qkFVOXoBRSAaY), this.f8330puWeUzyhK, bArr, i, iMin);
        this.f8330puWeUzyhK += iMin;
        this.f8329lCixm -= iMin;
        m8492RSAaYbLdHgwGP(iMin);
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws DataSourceException {
        m8494zyhKqkFVOX(dataSpec);
        Uri uri = dataSpec.f8360zyhKqkFVOX;
        this.f8331jtfZsNJMlC = uri;
        byte[] bArrM8496zyhKqkFVOX = this.f8333oBRSAaY.m8496zyhKqkFVOX(uri);
        this.f8332qkFVOXoBRSAaY = bArrM8496zyhKqkFVOX;
        long j = dataSpec.f8363qkFVOXoBRSAaY;
        if (j > bArrM8496zyhKqkFVOX.length) {
            throw new DataSourceException(2008);
        }
        this.f8330puWeUzyhK = (int) j;
        int length = bArrM8496zyhKqkFVOX.length - ((int) j);
        this.f8329lCixm = length;
        long j2 = dataSpec.f8359puWeUzyhK;
        if (j2 != -1) {
            this.f8329lCixm = (int) Math.min(length, j2);
        }
        this.f8328fZsNJMl = true;
        m8493OXoBRSAaYbL(dataSpec);
        long j3 = dataSpec.f8359puWeUzyhK;
        return j3 != -1 ? j3 : this.f8329lCixm;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8331jtfZsNJMlC;
    }
}
