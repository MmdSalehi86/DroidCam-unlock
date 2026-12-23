package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AssetDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f8318lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f8319puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f8320jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public InputStream f8321qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AssetManager f8322oBRSAaY;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f8322oBRSAaY = context.getAssets();
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8320jtfZsNJMlC = null;
        try {
            try {
                InputStream inputStream = this.f8321qkFVOXoBRSAaY;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f8321qkFVOXoBRSAaY = null;
                if (this.f8318lCixm) {
                    this.f8318lCixm = false;
                    m8491EcrQTnpuWeU();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        } catch (Throwable th) {
            this.f8321qkFVOXoBRSAaY = null;
            if (this.f8318lCixm) {
                this.f8318lCixm = false;
                m8491EcrQTnpuWeU();
            }
            throw th;
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws AssetDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f8319puWeUzyhK;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        }
        int i3 = ((InputStream) Util.m8338lCixm(this.f8321qkFVOXoBRSAaY)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.f8319puWeUzyhK;
        if (j2 != -1) {
            this.f8319puWeUzyhK = j2 - ((long) i3);
        }
        m8492RSAaYbLdHgwGP(i3);
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws AssetDataSourceException {
        try {
            Uri uri = dataSpec.f8360zyhKqkFVOX;
            this.f8320jtfZsNJMlC = uri;
            String strSubstring = (String) Assertions.m8066oBRSAaY(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            m8494zyhKqkFVOX(dataSpec);
            InputStream inputStreamOpen = this.f8322oBRSAaY.open(strSubstring, 1);
            this.f8321qkFVOXoBRSAaY = inputStreamOpen;
            if (inputStreamOpen.skip(dataSpec.f8363qkFVOXoBRSAaY) < dataSpec.f8363qkFVOXoBRSAaY) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j = dataSpec.f8359puWeUzyhK;
            if (j != -1) {
                this.f8319puWeUzyhK = j;
            } else {
                long jAvailable = this.f8321qkFVOXoBRSAaY.available();
                this.f8319puWeUzyhK = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f8319puWeUzyhK = -1L;
                }
            }
            this.f8318lCixm = true;
            m8493OXoBRSAaYbL(dataSpec);
            return this.f8319puWeUzyhK;
        } catch (AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8320jtfZsNJMlC;
    }
}
