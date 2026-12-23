package androidx.media3.exoplayer.drm;

import android.os.ConditionVariable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC2215QTnpuWeUzyh;

/* JADX INFO: loaded from: classes.dex */
public final class OfflineLicenseHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Format f9824EcrQTnpuWeUzy = new Format.Builder().m7456x6428a58a(new DrmInitData(new DrmInitData.SchemeData[0])).m7454eUzyhK();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConditionVariable f9825zyhKqkFVOX;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.OfflineLicenseHelper$1, reason: invalid class name */
    class AnonymousClass1 implements DrmSessionEventListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ OfflineLicenseHelper f9826hKqkFVOX;

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
        public void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc) {
            this.f9826hKqkFVOX.f9825zyhKqkFVOX.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
        public void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f9826hKqkFVOX.f9825zyhKqkFVOX.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
        public /* synthetic */ void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2215QTnpuWeUzyh.m25311ixm(this, i, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
        public void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f9826hKqkFVOX.f9825zyhKqkFVOX.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
        public void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f9826hKqkFVOX.f9825zyhKqkFVOX.open();
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
        public /* synthetic */ void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            AbstractC2215QTnpuWeUzyh.m25312zyhKqkFVOX(this, i, mediaPeriodId);
        }

        @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
        public /* synthetic */ void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2) {
            AbstractC2215QTnpuWeUzyh.m25310EcrQTnpuWeUzy(this, i, mediaPeriodId, i2);
        }
    }
}
