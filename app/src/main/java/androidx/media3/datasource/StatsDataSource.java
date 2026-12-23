package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class StatsDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f8500EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataSource f8503zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Uri f8502ixm = Uri.EMPTY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Map f8501RSAaYb = Collections.EMPTY_MAP;

    public StatsDataSource(DataSource dataSource) {
        this.f8503zyhKqkFVOX = (DataSource) Assertions.m8066oBRSAaY(dataSource);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8503zyhKqkFVOX.close();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.f8503zyhKqkFVOX.read(bArr, i, i2);
        if (i3 != -1) {
            this.f8500EcrQTnpuWeUzy += (long) i3;
        }
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) {
        this.f8502ixm = dataSpec.f8360zyhKqkFVOX;
        this.f8501RSAaYb = Collections.EMPTY_MAP;
        long jMo8482EcrQTnpuWeUzy = this.f8503zyhKqkFVOX.mo8482EcrQTnpuWeUzy(dataSpec);
        this.f8502ixm = (Uri) Assertions.m8066oBRSAaY(mo8485qkFVOXoB());
        this.f8501RSAaYb = mo8484lCixm();
        return jMo8482EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        this.f8503zyhKqkFVOX.mo8483RSAaYb(transferListener);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Uri m8599EcrQTnpuWeU() {
        return this.f8502ixm;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        return this.f8503zyhKqkFVOX.mo8484lCixm();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long m8600RSAaYbLdHgwGP() {
        return this.f8500EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8503zyhKqkFVOX.mo8485qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m8601OXoBRSAaYbL() {
        this.f8500EcrQTnpuWeUzy = 0L;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Map m8602zyhKqkFVOX() {
        return this.f8501RSAaYb;
    }
}
