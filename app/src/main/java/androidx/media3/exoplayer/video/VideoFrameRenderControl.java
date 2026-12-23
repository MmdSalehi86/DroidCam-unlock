package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimedValueQueue;

/* JADX INFO: loaded from: classes.dex */
final class VideoFrameRenderControl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VideoFrameReleaseControl f11504EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f11507lCixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FrameRenderer f11510zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public VideoSize f11512qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final VideoFrameReleaseControl.FrameReleaseInfo f11508ixm = new VideoFrameReleaseControl.FrameReleaseInfo();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final TimedValueQueue f11505RSAaYb = new TimedValueQueue();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final TimedValueQueue f11513oBRSAaY = new TimedValueQueue();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final LongArrayQueue f11511jtfZsNJMlC = new LongArrayQueue();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public VideoSize f11509puWeUzyhK = VideoSize.f7964oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f11506fZsNJMl = -9223372036854775807L;

    public interface FrameRenderer {
        void onVideoSizeChanged(VideoSize videoSize);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo11721EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo11722zyhKqkFVOX(long j, long j2, long j3, boolean z);
    }

    public VideoFrameRenderControl(FrameRenderer frameRenderer, VideoFrameReleaseControl videoFrameReleaseControl) {
        this.f11510zyhKqkFVOX = frameRenderer;
        this.f11504EcrQTnpuWeUzy = videoFrameReleaseControl;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Object m11931ixm(TimedValueQueue timedValueQueue) {
        Assertions.m8063zyhKqkFVOX(timedValueQueue.m8290DjtfZs() > 0);
        while (timedValueQueue.m8290DjtfZs() > 1) {
            timedValueQueue.m8293lCixm();
        }
        return Assertions.m8066oBRSAaY(timedValueQueue.m8293lCixm());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m11932EcrQTnpuWeUzy() {
        this.f11511jtfZsNJMlC.m8181zyhKqkFVOX();
        this.f11506fZsNJMl = -9223372036854775807L;
        if (this.f11513oBRSAaY.m8290DjtfZs() > 0) {
            Long l = (Long) m11931ixm(this.f11513oBRSAaY);
            l.longValue();
            this.f11513oBRSAaY.m8296zyhKqkFVOX(0L, l);
        }
        if (this.f11512qkFVOXoBRSAaY != null) {
            this.f11505RSAaYb.m8294ixm();
        } else if (this.f11505RSAaYb.m8290DjtfZs() > 0) {
            this.f11512qkFVOXoBRSAaY = (VideoSize) m11931ixm(this.f11505RSAaYb);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m11933RSAaYb(long j) {
        long j2 = this.f11506fZsNJMl;
        return j2 != -9223372036854775807L && j2 >= j;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m11934fZsNJMl(boolean z) {
        long jLongValue = ((Long) Assertions.m8060lCixm(Long.valueOf(this.f11511jtfZsNJMlC.m8179RSAaYb()))).longValue();
        if (m11940qkFVOXoBRSAaY(jLongValue)) {
            this.f11510zyhKqkFVOX.onVideoSizeChanged(this.f11509puWeUzyhK);
        }
        this.f11510zyhKqkFVOX.mo11722zyhKqkFVOX(z ? -1L : this.f11508ixm.m11902qkFVOXoBRSAaY(), jLongValue, this.f11507lCixm, this.f11504EcrQTnpuWeUzy.m11881lCixm());
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m11935lCixm(long j, long j2) {
        while (!this.f11511jtfZsNJMlC.m8180ixm()) {
            long jM8178EcrQTnpuWeUzy = this.f11511jtfZsNJMlC.m8178EcrQTnpuWeUzy();
            if (m11939jtfZsNJMlC(jM8178EcrQTnpuWeUzy)) {
                this.f11504EcrQTnpuWeUzy.m11879fZsNJMl();
            }
            int iM11885ixm = this.f11504EcrQTnpuWeUzy.m11885ixm(jM8178EcrQTnpuWeUzy, j, j2, this.f11507lCixm, false, this.f11508ixm);
            if (iM11885ixm == 0 || iM11885ixm == 1) {
                this.f11506fZsNJMl = jM8178EcrQTnpuWeUzy;
                m11934fZsNJMl(iM11885ixm == 0);
            } else if (iM11885ixm != 2 && iM11885ixm != 3 && iM11885ixm != 4) {
                if (iM11885ixm != 5) {
                    throw new IllegalStateException(String.valueOf(iM11885ixm));
                }
                return;
            } else {
                this.f11506fZsNJMl = jM8178EcrQTnpuWeUzy;
                m11937zyhKqkFVOX();
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m11936puWeUzyhK(long j, long j2) {
        this.f11513oBRSAaY.m8296zyhKqkFVOX(j, Long.valueOf(j2));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m11937zyhKqkFVOX() {
        Assertions.m8060lCixm(Long.valueOf(this.f11511jtfZsNJMlC.m8179RSAaYb()));
        this.f11510zyhKqkFVOX.mo11721EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m11938YbLdHgwGPDjtfZsN(float f) {
        Assertions.m8063zyhKqkFVOX(f > 0.0f);
        this.f11504EcrQTnpuWeUzy.m11892OXoBRSAaYbL(f);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m11939jtfZsNJMlC(long j) {
        Long l = (Long) this.f11513oBRSAaY.m8292fZsNJMl(j);
        if (l == null || l.longValue() == this.f11507lCixm) {
            return false;
        }
        this.f11507lCixm = l.longValue();
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m11940qkFVOXoBRSAaY(long j) {
        VideoSize videoSize = (VideoSize) this.f11505RSAaYb.m8292fZsNJMl(j);
        if (videoSize == null || videoSize.equals(VideoSize.f7964oBRSAaY) || videoSize.equals(this.f11509puWeUzyhK)) {
            return false;
        }
        this.f11509puWeUzyhK = videoSize;
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m11941oBRSAaY() {
        return this.f11504EcrQTnpuWeUzy.m11878RSAaYb(true);
    }
}
