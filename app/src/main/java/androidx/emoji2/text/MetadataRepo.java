package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.flatbuffer.MetadataList;
import com.applovin.shadow.okio.Segment;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataRepo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final char[] f6109EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Typeface f6110RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Node f6111ixm = new Node(Segment.SHARE_MINIMUM);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MetadataList f6112zyhKqkFVOX;

    public static class Node {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public TypefaceEmojiRasterizer f6113EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SparseArray f6114zyhKqkFVOX;

        private Node() {
            this(1);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TypefaceEmojiRasterizer m6167EcrQTnpuWeUzy() {
            return this.f6113EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m6168ixm(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i, int i2) {
            Node nodeM6169zyhKqkFVOX = m6169zyhKqkFVOX(typefaceEmojiRasterizer.m6182EcrQTnpuWeUzy(i));
            if (nodeM6169zyhKqkFVOX == null) {
                nodeM6169zyhKqkFVOX = new Node();
                this.f6114zyhKqkFVOX.put(typefaceEmojiRasterizer.m6182EcrQTnpuWeUzy(i), nodeM6169zyhKqkFVOX);
            }
            if (i2 > i) {
                nodeM6169zyhKqkFVOX.m6168ixm(typefaceEmojiRasterizer, i + 1, i2);
            } else {
                nodeM6169zyhKqkFVOX.f6113EcrQTnpuWeUzy = typefaceEmojiRasterizer;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Node m6169zyhKqkFVOX(int i) {
            SparseArray sparseArray = this.f6114zyhKqkFVOX;
            if (sparseArray == null) {
                return null;
            }
            return (Node) sparseArray.get(i);
        }

        public Node(int i) {
            this.f6114zyhKqkFVOX = new SparseArray(i);
        }
    }

    public MetadataRepo(Typeface typeface, MetadataList metadataList) {
        this.f6110RSAaYb = typeface;
        this.f6112zyhKqkFVOX = metadataList;
        this.f6109EcrQTnpuWeUzy = new char[metadataList.m6264DjtfZs() * 2];
        m6163zyhKqkFVOX(metadataList);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static MetadataRepo m6159EcrQTnpuWeUzy(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            TraceCompat.m4590zyhKqkFVOX("EmojiCompat.MetadataRepo.create");
            return new MetadataRepo(typeface, MetadataListReader.m6150EcrQTnpuWeUzy(byteBuffer));
        } finally {
            TraceCompat.m4589EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public MetadataList m6160RSAaYb() {
        return this.f6112zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public char[] m6161ixm() {
        return this.f6109EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6162puWeUzyhK(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        Preconditions.m4745lCixm(typefaceEmojiRasterizer, "emoji metadata cannot be null");
        Preconditions.m4742EcrQTnpuWeUzy(typefaceEmojiRasterizer.m6188ixm() > 0, "invalid metadata codepoint length");
        this.f6111ixm.m6168ixm(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.m6188ixm() - 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m6163zyhKqkFVOX(MetadataList metadataList) {
        int iM6264DjtfZs = metadataList.m6264DjtfZs();
        for (int i = 0; i < iM6264DjtfZs; i++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i);
            Character.toChars(typefaceEmojiRasterizer.m6192jtfZsNJMlC(), this.f6109EcrQTnpuWeUzy, i * 2);
            m6162puWeUzyhK(typefaceEmojiRasterizer);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Node m6164jtfZsNJMlC() {
        return this.f6111ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Typeface m6165qkFVOXoBRSAaY() {
        return this.f6110RSAaYb;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m6166oBRSAaY() {
        return this.f6112zyhKqkFVOX.m6265qkFVOXoB();
    }
}
