package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
public final class ExperimentalBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final BandwidthEstimator f11239EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TimeToFirstByteEstimator f11240zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11234ixm = TnpuWeUzyhK.m22171jtfZsNJMlC(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11233RSAaYb = TnpuWeUzyhK.m22171jtfZsNJMlC(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11238oBRSAaY = TnpuWeUzyhK.m22171jtfZsNJMlC(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11236jtfZsNJMlC = TnpuWeUzyhK.m22171jtfZsNJMlC(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11237qkFVOXoBRSAaY = TnpuWeUzyhK.m22171jtfZsNJMlC(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final TnpuWeUzyhK f11235puWeUzyhK = TnpuWeUzyhK.m22171jtfZsNJMlC(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    public static final class Builder {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    private static boolean m11625puWeUzyhK(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.m8506RSAaYb(8);
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public synchronized void mo10580EcrQTnpuWeUzy(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.m8066oBRSAaY(handler);
        Assertions.m8066oBRSAaY(eventListener);
        this.f11239EcrQTnpuWeUzy.mo11616EcrQTnpuWeUzy(handler, eventListener);
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public synchronized void mo8603RSAaYb(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (m11625puWeUzyhK(dataSpec, z)) {
            this.f11240zyhKqkFVOX.mo11615zyhKqkFVOX(dataSpec);
            this.f11239EcrQTnpuWeUzy.mo11621oBRSAaY(dataSource);
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized void mo8604ixm(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (m11625puWeUzyhK(dataSpec, z)) {
            this.f11239EcrQTnpuWeUzy.mo11618ixm(dataSource, i);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public synchronized void mo10581zyhKqkFVOX(BandwidthMeter.EventListener eventListener) {
        this.f11239EcrQTnpuWeUzy.mo11619zyhKqkFVOX(eventListener);
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public synchronized void mo8605jtfZsNJMlC(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (m11625puWeUzyhK(dataSpec, z)) {
            this.f11239EcrQTnpuWeUzy.mo11620jtfZsNJMlC(dataSource);
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public synchronized void mo8606qkFVOXoBRSAaY(DataSource dataSource, DataSpec dataSpec, boolean z) {
        if (m11625puWeUzyhK(dataSpec, z)) {
            this.f11240zyhKqkFVOX.mo11614EcrQTnpuWeUzy(dataSpec);
            this.f11239EcrQTnpuWeUzy.mo11617RSAaYb(dataSource);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public TransferListener mo10582oBRSAaY() {
        return this;
    }
}
