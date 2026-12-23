package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.Q;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MediaItem.DrmConfiguration f9786EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public DataSource.Factory f9787RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public DrmSessionManager f9788ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f9789zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public LoadErrorHandlingPolicy f9790jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f9791oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DrmSessionManager m10199EcrQTnpuWeUzy(MediaItem.DrmConfiguration drmConfiguration) {
        DataSource.Factory factoryM8543ixm = this.f9787RSAaYb;
        if (factoryM8543ixm == null) {
            factoryM8543ixm = new DefaultHttpDataSource.Factory().m8543ixm(this.f9791oBRSAaY);
        }
        Uri uri = drmConfiguration.f7414ixm;
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(uri == null ? null : uri.toString(), drmConfiguration.f7415puWeUzyhK, factoryM8543ixm);
        Oo it = drmConfiguration.f7420oBRSAaY.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            httpMediaDrmCallback.m10264oBRSAaY((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager.Builder builderM10191oBRSAaY = new DefaultDrmSessionManager.Builder().m10190jtfZsNJMlC(drmConfiguration.f7416zyhKqkFVOX, FrameworkMediaDrm.f9811RSAaYb).m10188ixm(drmConfiguration.f7418jtfZsNJMlC).m10187RSAaYb(drmConfiguration.f7419qkFVOXoBRSAaY).m10191oBRSAaY(Q.m18596qkFVOXoB(drmConfiguration.f7412fZsNJMl));
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f9790jtfZsNJMlC;
        if (loadErrorHandlingPolicy != null) {
            builderM10191oBRSAaY.m10186EcrQTnpuWeUzy(loadErrorHandlingPolicy);
        }
        DefaultDrmSessionManager defaultDrmSessionManagerM10189zyhKqkFVOX = builderM10191oBRSAaY.m10189zyhKqkFVOX(httpMediaDrmCallback);
        defaultDrmSessionManagerM10189zyhKqkFVOX.m10175ZsNJMlCixm(0, drmConfiguration.m7521ixm());
        return defaultDrmSessionManagerM10189zyhKqkFVOX;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public DrmSessionManager mo10200zyhKqkFVOX(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.m8066oBRSAaY(mediaItem.f7356EcrQTnpuWeUzy);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.f7356EcrQTnpuWeUzy.f7457ixm;
        if (drmConfiguration == null) {
            return DrmSessionManager.f9798zyhKqkFVOX;
        }
        synchronized (this.f9789zyhKqkFVOX) {
            try {
                if (!Util.m8380ixm(drmConfiguration, this.f9786EcrQTnpuWeUzy)) {
                    this.f9786EcrQTnpuWeUzy = drmConfiguration;
                    this.f9788ixm = m10199EcrQTnpuWeUzy(drmConfiguration);
                }
                drmSessionManager = (DrmSessionManager) Assertions.m8066oBRSAaY(this.f9788ixm);
            } catch (Throwable th) {
                throw th;
            }
        }
        return drmSessionManager;
    }
}
