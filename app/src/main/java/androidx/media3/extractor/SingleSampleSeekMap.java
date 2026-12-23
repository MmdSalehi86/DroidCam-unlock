package androidx.media3.extractor;

/* JADX INFO: loaded from: classes.dex */
public final class SingleSampleSeekMap implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f11886EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f11887zyhKqkFVOX;

    public SingleSampleSeekMap(long j) {
        this(j, 0L);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f11887zyhKqkFVOX;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        return new SeekMap.SeekPoints(new SeekPoint(j, this.f11886EcrQTnpuWeUzy));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }

    public SingleSampleSeekMap(long j, long j2) {
        this.f11887zyhKqkFVOX = j;
        this.f11886EcrQTnpuWeUzy = j2;
    }
}
