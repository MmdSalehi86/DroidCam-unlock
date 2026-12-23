package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.StatsDataSource;
import com.dev47apps.obsdroidcam.AbstractC1777KqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f9815EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f9816RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f9817ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSource.Factory f9818zyhKqkFVOX;

    public HttpMediaDrmCallback(String str, boolean z, DataSource.Factory factory) {
        Assertions.m8063zyhKqkFVOX((z && TextUtils.isEmpty(str)) ? false : true);
        this.f9818zyhKqkFVOX = factory;
        this.f9815EcrQTnpuWeUzy = str;
        this.f9817ixm = z;
        this.f9816RSAaYb = new HashMap();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m10260RSAaYb(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i) {
        Map map;
        List list;
        int i2 = invalidResponseCodeException.f8427RSAaY;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = invalidResponseCodeException.f8430jtfZsNJMlC) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static byte[] m10261ixm(DataSource.Factory factory, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        StatsDataSource statsDataSource = new StatsDataSource(factory.mo8498zyhKqkFVOX());
        DataSpec dataSpecM8517zyhKqkFVOX = new DataSpec.Builder().m8513fZsNJMl(str).m8521oBRSAaY(map).m8512RSAaYb(2).m8515ixm(bArr).m8511EcrQTnpuWeUzy(1).m8517zyhKqkFVOX();
        int i = 0;
        DataSpec dataSpecM8517zyhKqkFVOX2 = dataSpecM8517zyhKqkFVOX;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpecM8517zyhKqkFVOX2);
                try {
                    byte[] bArrM23448EcrQTnpuWeUzy = AbstractC1777KqkFVOXoB.m23448EcrQTnpuWeUzy(dataSourceInputStream);
                    Util.m8373qkFVOXoB(dataSourceInputStream);
                    return bArrM23448EcrQTnpuWeUzy;
                } catch (HttpDataSource.InvalidResponseCodeException e) {
                    try {
                        String strM10260RSAaYb = m10260RSAaYb(e, i);
                        if (strM10260RSAaYb == null) {
                            throw e;
                        }
                        i++;
                        dataSpecM8517zyhKqkFVOX2 = dataSpecM8517zyhKqkFVOX2.m8507zyhKqkFVOX().m8513fZsNJMl(strM10260RSAaYb).m8517zyhKqkFVOX();
                        Util.m8373qkFVOXoB(dataSourceInputStream);
                    } catch (Throwable th) {
                        Util.m8373qkFVOXoB(dataSourceInputStream);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                throw new MediaDrmCallbackException(dataSpecM8517zyhKqkFVOX, (Uri) Assertions.m8066oBRSAaY(statsDataSource.m8599EcrQTnpuWeU()), statsDataSource.mo8484lCixm(), statsDataSource.m8600RSAaYbLdHgwGP(), e2);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public byte[] mo10262EcrQTnpuWeUzy(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException {
        String str;
        String strM10238EcrQTnpuWeUzy = keyRequest.m10238EcrQTnpuWeUzy();
        if (this.f9817ixm || TextUtils.isEmpty(strM10238EcrQTnpuWeUzy)) {
            strM10238EcrQTnpuWeUzy = this.f9815EcrQTnpuWeUzy;
        }
        if (TextUtils.isEmpty(strM10238EcrQTnpuWeUzy)) {
            DataSpec.Builder builder = new DataSpec.Builder();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(builder.m8514lCixm(uri).m8517zyhKqkFVOX(), uri, AbstractC1985TnpuWeUzyhK.m24367fZsNJMl(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C.f7163oBRSAaY;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C.f7161ixm.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f9816RSAaYb) {
            map.putAll(this.f9816RSAaYb);
        }
        return m10261ixm(this.f9818zyhKqkFVOX, strM10238EcrQTnpuWeUzy, keyRequest.m10239zyhKqkFVOX(), map);
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] mo10263zyhKqkFVOX(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        return m10261ixm(this.f9818zyhKqkFVOX, provisionRequest.m10240EcrQTnpuWeUzy() + "&signedRequest=" + Util.m8376Cixm(provisionRequest.m10241zyhKqkFVOX()), null, Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m10264oBRSAaY(String str, String str2) {
        Assertions.m8066oBRSAaY(str);
        Assertions.m8066oBRSAaY(str2);
        synchronized (this.f9816RSAaYb) {
            this.f9816RSAaYb.put(str, str2);
        }
    }
}
