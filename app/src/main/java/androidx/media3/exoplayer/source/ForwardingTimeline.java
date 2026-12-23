package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;

/* JADX INFO: loaded from: classes.dex */
public abstract class ForwardingTimeline extends Timeline {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Timeline f10350oBRSAaY;

    public ForwardingTimeline(Timeline timeline) {
        this.f10350oBRSAaY = timeline;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public int mo7772EcrQTnpuWeUzy(Object obj) {
        return this.f10350oBRSAaY.mo7772EcrQTnpuWeUzy(obj);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo7773DjtfZs(int i, int i2, boolean z) {
        return this.f10350oBRSAaY.mo7773DjtfZs(i, i2, z);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public int mo7774EcrQTnpuWeU() {
        return this.f10350oBRSAaY.mo7774EcrQTnpuWeU();
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo7775lCixm() {
        return this.f10350oBRSAaY.mo7775lCixm();
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
        return this.f10350oBRSAaY.mo7776RSAaYbLdHgwGP(i, window, j);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Object mo7777qkFVOXoB(int i) {
        return this.f10350oBRSAaY.mo7777qkFVOXoB(i);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo7778ixm(boolean z) {
        return this.f10350oBRSAaY.mo7778ixm(z);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo7780zyhKqkFVOX(boolean z) {
        return this.f10350oBRSAaY.mo7780zyhKqkFVOX(z);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
        return this.f10350oBRSAaY.mo7781qkFVOXoBRSAaY(i, period, z);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public int mo7782oBRSAaY(int i, int i2, boolean z) {
        return this.f10350oBRSAaY.mo7782oBRSAaY(i, i2, z);
    }
}
