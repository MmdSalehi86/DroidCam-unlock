package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
final class SpannedData<V> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SparseArray f10637EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Consumer f10638ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f10639zyhKqkFVOX;

    public SpannedData() {
        this(new Consumer() { // from class: androidx.media3.exoplayer.source.ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                SpannedData.m11142zyhKqkFVOX(obj);
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m11142zyhKqkFVOX(Object obj) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m11143EcrQTnpuWeUzy(int i, Object obj) {
        if (this.f10639zyhKqkFVOX == -1) {
            Assertions.m8065qkFVOXoBRSAaY(this.f10637EcrQTnpuWeUzy.size() == 0);
            this.f10639zyhKqkFVOX = 0;
        }
        if (this.f10637EcrQTnpuWeUzy.size() > 0) {
            SparseArray sparseArray = this.f10637EcrQTnpuWeUzy;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.m8063zyhKqkFVOX(i >= iKeyAt);
            if (iKeyAt == i) {
                Consumer consumer = this.f10638ixm;
                SparseArray sparseArray2 = this.f10637EcrQTnpuWeUzy;
                consumer.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f10637EcrQTnpuWeUzy.append(i, obj);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m11144RSAaYb(int i) {
        for (int size = this.f10637EcrQTnpuWeUzy.size() - 1; size >= 0 && i < this.f10637EcrQTnpuWeUzy.keyAt(size); size--) {
            this.f10638ixm.accept(this.f10637EcrQTnpuWeUzy.valueAt(size));
            this.f10637EcrQTnpuWeUzy.removeAt(size);
        }
        this.f10639zyhKqkFVOX = this.f10637EcrQTnpuWeUzy.size() > 0 ? Math.min(this.f10639zyhKqkFVOX, this.f10637EcrQTnpuWeUzy.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m11145ixm() {
        for (int i = 0; i < this.f10637EcrQTnpuWeUzy.size(); i++) {
            this.f10638ixm.accept(this.f10637EcrQTnpuWeUzy.valueAt(i));
        }
        this.f10639zyhKqkFVOX = -1;
        this.f10637EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m11146puWeUzyhK() {
        return this.f10637EcrQTnpuWeUzy.size() == 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object m11147jtfZsNJMlC(int i) {
        if (this.f10639zyhKqkFVOX == -1) {
            this.f10639zyhKqkFVOX = 0;
        }
        while (true) {
            int i2 = this.f10639zyhKqkFVOX;
            if (i2 <= 0 || i >= this.f10637EcrQTnpuWeUzy.keyAt(i2)) {
                break;
            }
            this.f10639zyhKqkFVOX--;
        }
        while (this.f10639zyhKqkFVOX < this.f10637EcrQTnpuWeUzy.size() - 1 && i >= this.f10637EcrQTnpuWeUzy.keyAt(this.f10639zyhKqkFVOX + 1)) {
            this.f10639zyhKqkFVOX++;
        }
        return this.f10637EcrQTnpuWeUzy.valueAt(this.f10639zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Object m11148qkFVOXoBRSAaY() {
        SparseArray sparseArray = this.f10637EcrQTnpuWeUzy;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m11149oBRSAaY(int i) {
        int i2 = 0;
        while (i2 < this.f10637EcrQTnpuWeUzy.size() - 1) {
            int i3 = i2 + 1;
            if (i < this.f10637EcrQTnpuWeUzy.keyAt(i3)) {
                return;
            }
            this.f10638ixm.accept(this.f10637EcrQTnpuWeUzy.valueAt(i2));
            this.f10637EcrQTnpuWeUzy.removeAt(i2);
            int i4 = this.f10639zyhKqkFVOX;
            if (i4 > 0) {
                this.f10639zyhKqkFVOX = i4 - 1;
            }
            i2 = i3;
        }
    }

    public SpannedData(Consumer consumer) {
        this.f10637EcrQTnpuWeUzy = new SparseArray();
        this.f10638ixm = consumer;
        this.f10639zyhKqkFVOX = -1;
    }
}
