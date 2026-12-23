package androidx.media3.extractor;

/* JADX INFO: loaded from: classes.dex */
public class ForwardingExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ExtractorInput f11835zyhKqkFVOX;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.f11835zyhKqkFVOX = extractorInput;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.f11835zyhKqkFVOX.getLength();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.f11835zyhKqkFVOX.getPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        return this.f11835zyhKqkFVOX.read(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) {
        this.f11835zyhKqkFVOX.readFully(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo12081DjtfZs(int i, boolean z) {
        return this.f11835zyhKqkFVOX.mo12081DjtfZs(i, z);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo12082fZsNJMl() {
        this.f11835zyhKqkFVOX.mo12082fZsNJMl();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo12088ixm(byte[] bArr, int i, int i2, boolean z) {
        return this.f11835zyhKqkFVOX.mo12088ixm(bArr, i, i2, z);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public int mo12089puWeUzyhK(byte[] bArr, int i, int i2) {
        return this.f11835zyhKqkFVOX.mo12089puWeUzyhK(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo12090zyhKqkFVOX(int i) {
        return this.f11835zyhKqkFVOX.mo12090zyhKqkFVOX(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo12091YbLdHgwGPDjtfZsN(int i) {
        this.f11835zyhKqkFVOX.mo12091YbLdHgwGPDjtfZsN(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo12092zyhKq(byte[] bArr, int i, int i2) {
        this.f11835zyhKqkFVOX.mo12092zyhKq(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12093jtfZsNJMlC() {
        return this.f11835zyhKqkFVOX.mo12093jtfZsNJMlC();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo12094qkFVOXoBRSAaY(int i) {
        this.f11835zyhKqkFVOX.mo12094qkFVOXoBRSAaY(i);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo12097oBRSAaY(byte[] bArr, int i, int i2, boolean z) {
        return this.f11835zyhKqkFVOX.mo12097oBRSAaY(bArr, i, i2, z);
    }
}
