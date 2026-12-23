package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
public interface SeekMap {

    public static final class SeekPoints {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SeekPoint f11872EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SeekPoint f11873zyhKqkFVOX;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && SeekPoints.class == obj.getClass()) {
                SeekPoints seekPoints = (SeekPoints) obj;
                if (this.f11873zyhKqkFVOX.equals(seekPoints.f11873zyhKqkFVOX) && this.f11872EcrQTnpuWeUzy.equals(seekPoints.f11872EcrQTnpuWeUzy)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f11873zyhKqkFVOX.hashCode() * 31) + this.f11872EcrQTnpuWeUzy.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f11873zyhKqkFVOX);
            if (this.f11873zyhKqkFVOX.equals(this.f11872EcrQTnpuWeUzy)) {
                str = "";
            } else {
                str = ", " + this.f11872EcrQTnpuWeUzy;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            this.f11873zyhKqkFVOX = (SeekPoint) Assertions.m8066oBRSAaY(seekPoint);
            this.f11872EcrQTnpuWeUzy = (SeekPoint) Assertions.m8066oBRSAaY(seekPoint2);
        }
    }

    public static class Unseekable implements SeekMap {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SeekPoints f11874EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f11875zyhKqkFVOX;

        public Unseekable(long j) {
            this(j, 0L);
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo11026qkFVOXoB() {
            return this.f11875zyhKqkFVOX;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
            return this.f11874EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo11322oBRSAaY() {
            return false;
        }

        public Unseekable(long j, long j2) {
            this.f11875zyhKqkFVOX = j;
            this.f11874EcrQTnpuWeUzy = new SeekPoints(j2 == 0 ? SeekPoint.f11876ixm : new SeekPoint(0L, j2));
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    long mo11026qkFVOXoB();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    SeekPoints mo11321YbLdHgwGPDjtfZsN(long j);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    boolean mo11322oBRSAaY();
}
