package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PriorityDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final PriorityTaskManager f8480EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f8481ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSource f8482zyhKqkFVOX;

    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final PriorityTaskManager f8483EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f8484ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final DataSource.Factory f8485zyhKqkFVOX;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PriorityDataSource mo8498zyhKqkFVOX() {
            return new PriorityDataSource(this.f8485zyhKqkFVOX.mo8498zyhKqkFVOX(), this.f8483EcrQTnpuWeUzy, this.f8484ixm);
        }
    }

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int i) {
        this.f8482zyhKqkFVOX = (DataSource) Assertions.m8066oBRSAaY(dataSource);
        this.f8480EcrQTnpuWeUzy = (PriorityTaskManager) Assertions.m8066oBRSAaY(priorityTaskManager);
        this.f8481ixm = i;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8482zyhKqkFVOX.close();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        this.f8480EcrQTnpuWeUzy.m7687ixm(this.f8481ixm);
        return this.f8482zyhKqkFVOX.read(bArr, i, i2);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        this.f8480EcrQTnpuWeUzy.m7687ixm(this.f8481ixm);
        return this.f8482zyhKqkFVOX.mo8482EcrQTnpuWeUzy(dataSpec);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8482zyhKqkFVOX.mo8483RSAaYb(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        return this.f8482zyhKqkFVOX.mo8484lCixm();
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8482zyhKqkFVOX.mo8485qkFVOXoB();
    }
}
