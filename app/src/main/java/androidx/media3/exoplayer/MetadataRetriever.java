package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.dev47apps.obsdroidcam.AbstractC0759ii;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataRetriever {

    public static final class MetadataRetrieverInternal {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final HandlerThread f9107EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final HandlerWrapper f9108ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MediaSource.Factory f9109zyhKqkFVOX;

        public final class MediaSourceHandlerCallback implements Handler.Callback {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public MediaPeriod f9110VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public final /* synthetic */ MetadataRetrieverInternal f9111RSAaY;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public MediaSource f9112EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final MediaSourceCaller f9113hKqkFVOX;

            public final class MediaSourceCaller implements MediaSource.MediaSourceCaller {

                /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
                public boolean f9114VOXoBRSAa;

                /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
                public final /* synthetic */ MediaSourceHandlerCallback f9115RSAaY;

                /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
                public final Allocator f9116EcrQTnpuWeUz;

                /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
                public final MediaPeriodCallback f9117hKqkFVOX;

                public final class MediaPeriodCallback implements MediaPeriod.Callback {

                    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
                    public final /* synthetic */ MediaSourceCaller f9118hKqkFVOX;

                    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public void mo9139RSAaYb(MediaPeriod mediaPeriod) {
                        MetadataRetrieverInternal.m9412ixm(this.f9118hKqkFVOX.f9115RSAaY.f9111RSAaY);
                        mediaPeriod.mo10782OXoBRSAaYbL();
                        throw null;
                    }

                    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                    public void mo9214qkFVOXoBRSAaY(MediaPeriod mediaPeriod) {
                        this.f9118hKqkFVOX.f9115RSAaY.f9111RSAaY.f9108ixm.mo8144oBRSAaY(3).mo8145zyhKqkFVOX();
                    }
                }

                @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
                /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
                public void mo9416LdHgwGPDjtfZ(MediaSource mediaSource, Timeline timeline) {
                    if (this.f9114VOXoBRSAa) {
                        return;
                    }
                    this.f9114VOXoBRSAa = true;
                    this.f9115RSAaY.f9110VOXoBRSAa = mediaSource.mo10791XoBRSAaYbLdHgw(new MediaSource.MediaPeriodId(timeline.mo7777qkFVOXoB(0)), this.f9116EcrQTnpuWeUz, 0L);
                    this.f9115RSAaY.f9110VOXoBRSAa.mo10783zyhKqkFVOX(this.f9117hKqkFVOX, 0L);
                }
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    MediaSource mediaSourceMo10861EcrQTnpuWeUzy = this.f9111RSAaY.f9109zyhKqkFVOX.mo10861EcrQTnpuWeUzy((MediaItem) message.obj);
                    this.f9112EcrQTnpuWeUz = mediaSourceMo10861EcrQTnpuWeUzy;
                    mediaSourceMo10861EcrQTnpuWeUzy.mo10738(this.f9113hKqkFVOX, null, PlayerId.f9388RSAaYb);
                    this.f9111RSAaY.f9108ixm.mo8143qkFVOXoBRSAaY(2);
                    return true;
                }
                if (i == 2) {
                    try {
                        MediaPeriod mediaPeriod = this.f9110VOXoBRSAa;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.m8066oBRSAaY(this.f9112EcrQTnpuWeUz)).mo10789OXoBRS();
                        } else {
                            mediaPeriod.mo10779YbLdHgwGPDjtfZsN();
                        }
                        this.f9111RSAaY.f9108ixm.mo8138ixm(2, 100);
                        return true;
                    } catch (Exception unused) {
                        MetadataRetrieverInternal.m9412ixm(this.f9111RSAaY);
                        throw null;
                    }
                }
                if (i == 3) {
                    ((MediaPeriod) Assertions.m8066oBRSAaY(this.f9110VOXoBRSAa)).mo10778zyhKqkFVOX(new LoadingInfo.Builder().m9257jtfZsNJMlC(0L).m9256RSAaYb());
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                if (this.f9110VOXoBRSAa != null) {
                    ((MediaSource) Assertions.m8066oBRSAaY(this.f9112EcrQTnpuWeUz)).mo10793tfZsNJMlCixm(this.f9110VOXoBRSAa);
                }
                ((MediaSource) Assertions.m8066oBRSAaY(this.f9112EcrQTnpuWeUz)).mo10746ZsNJMlCixm(this.f9113hKqkFVOX);
                this.f9111RSAaY.f9108ixm.mo8133DjtfZs(null);
                this.f9111RSAaY.f9107EcrQTnpuWeUzy.quit();
                return true;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static /* synthetic */ AbstractC0759ii m9412ixm(MetadataRetrieverInternal metadataRetrieverInternal) {
            metadataRetrieverInternal.getClass();
            return null;
        }
    }

    private MetadataRetriever() {
    }
}
