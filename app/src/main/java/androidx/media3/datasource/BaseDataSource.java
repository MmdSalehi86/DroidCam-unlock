package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1852oBRSAaYbL;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseDataSource implements DataSource {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f8323EcrQTnpuWeUzy = new ArrayList(1);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public DataSpec f8324RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f8325ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f8326zyhKqkFVOX;

    public BaseDataSource(boolean z) {
        this.f8326zyhKqkFVOX = z;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo8483RSAaYb(TransferListener transferListener) {
        Assertions.m8066oBRSAaY(transferListener);
        if (this.f8323EcrQTnpuWeUzy.contains(transferListener)) {
            return;
        }
        this.f8323EcrQTnpuWeUzy.add(transferListener);
        this.f8325ixm++;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m8491EcrQTnpuWeU() {
        DataSpec dataSpec = (DataSpec) Util.m8338lCixm(this.f8324RSAaYb);
        for (int i = 0; i < this.f8325ixm; i++) {
            ((TransferListener) this.f8323EcrQTnpuWeUzy.get(i)).mo8605jtfZsNJMlC(this, dataSpec, this.f8326zyhKqkFVOX);
        }
        this.f8324RSAaYb = null;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ Map mo8484lCixm() {
        return AbstractC1852oBRSAaYbL.m23798zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m8492RSAaYbLdHgwGP(int i) {
        DataSpec dataSpec = (DataSpec) Util.m8338lCixm(this.f8324RSAaYb);
        for (int i2 = 0; i2 < this.f8325ixm; i2++) {
            ((TransferListener) this.f8323EcrQTnpuWeUzy.get(i2)).mo8604ixm(this, dataSpec, this.f8326zyhKqkFVOX, i);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m8493OXoBRSAaYbL(DataSpec dataSpec) {
        this.f8324RSAaYb = dataSpec;
        for (int i = 0; i < this.f8325ixm; i++) {
            ((TransferListener) this.f8323EcrQTnpuWeUzy.get(i)).mo8603RSAaYb(this, dataSpec, this.f8326zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m8494zyhKqkFVOX(DataSpec dataSpec) {
        for (int i = 0; i < this.f8325ixm; i++) {
            ((TransferListener) this.f8323EcrQTnpuWeUzy.get(i)).mo8606qkFVOXoBRSAaY(this, dataSpec, this.f8326zyhKqkFVOX);
        }
    }
}
