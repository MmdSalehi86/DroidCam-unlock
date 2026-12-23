package androidx.media3.exoplayer.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NotificationUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.Scheduler;
import com.applovin.sdk.AppLovinEventParameters;
import com.dev47apps.obsdroidcam.AbstractC2369XoBRSAaYbLdHgw;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final HashMap f10122Cixm = new HashMap();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f10123lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f10124EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f10125VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f10126RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f10127zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f10128ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f10129EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public DownloadManagerHelper f10130LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f10131jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ForegroundNotificationUpdater f10132hKqkFVOX;

    public static final class DownloadManagerHelper implements DownloadManager.Listener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final DownloadManager f10133EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Scheduler f10134RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f10135ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f10136zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public DownloadService f10137jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Requirements f10138qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Class f10139oBRSAaY;

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10633EcrQTnpuWeUzy(DownloadManager downloadManager, Requirements requirements, int i) {
            m10667DjtfZs();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean m10667DjtfZs() {
            boolean zM10589lCixm = this.f10133EcrQTnpuWeUzy.m10589lCixm();
            if (this.f10134RSAaYb == null) {
                return !zM10589lCixm;
            }
            if (!zM10589lCixm) {
                m10673qkFVOXoBRSAaY();
                return true;
            }
            Requirements requirementsM10599jtfZsNJMlC = this.f10133EcrQTnpuWeUzy.m10599jtfZsNJMlC();
            if (!this.f10134RSAaYb.mo10703zyhKqkFVOX(requirementsM10599jtfZsNJMlC).equals(requirementsM10599jtfZsNJMlC)) {
                m10673qkFVOXoBRSAaY();
                return false;
            }
            if (!m10668fZsNJMl(requirementsM10599jtfZsNJMlC)) {
                return true;
            }
            if (this.f10134RSAaYb.mo10702EcrQTnpuWeUzy(requirementsM10599jtfZsNJMlC, this.f10136zyhKqkFVOX.getPackageName(), "androidx.media3.exoplayer.downloadService.action.RESTART")) {
                this.f10138qkFVOXoBRSAaY = requirementsM10599jtfZsNJMlC;
                return true;
            }
            Log.m8166puWeUzyhK("DownloadService", "Failed to schedule restart");
            m10673qkFVOXoBRSAaY();
            return false;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final boolean m10668fZsNJMl(Requirements requirements) {
            return !Util.m8380ixm(this.f10138qkFVOXoBRSAaY, requirements);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m10669lCixm() {
            if (this.f10135ixm) {
                try {
                    Util.m8322lCixm(this.f10136zyhKqkFVOX, DownloadService.m10658qkFVOXoBRSAaY(this.f10136zyhKqkFVOX, this.f10139oBRSAaY, "androidx.media3.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.m8166puWeUzyhK("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f10136zyhKqkFVOX.startService(DownloadService.m10658qkFVOXoBRSAaY(this.f10136zyhKqkFVOX, this.f10139oBRSAaY, "androidx.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                Log.m8166puWeUzyhK("DownloadService", "Failed to restart (process is idle)");
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ void mo10634ixm(DownloadManager downloadManager, boolean z) {
            AbstractC2369XoBRSAaYbLdHgw.m25668zyhKqkFVOX(this, downloadManager, z);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m10670puWeUzyhK(DownloadService downloadService) {
            Assertions.m8065qkFVOXoBRSAaY(this.f10137jtfZsNJMlC == downloadService);
            this.f10137jtfZsNJMlC = null;
        }

        @Override // androidx.media3.exoplayer.offline.DownloadManager.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10635zyhKqkFVOX(DownloadManager downloadManager, boolean z) {
            if (z || downloadManager.m10587RSAaYb() || !m10671YbLdHgwGPDjtfZsN()) {
                return;
            }
            List listM10594ixm = downloadManager.m10594ixm();
            for (int i = 0; i < listM10594ixm.size(); i++) {
                if (((Download) listM10594ixm.get(i)).f10050EcrQTnpuWeUzy == 0) {
                    m10669lCixm();
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean m10671YbLdHgwGPDjtfZsN() {
            DownloadService downloadService = this.f10137jtfZsNJMlC;
            return downloadService == null || downloadService.m10660lCixm();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m10672jtfZsNJMlC(final DownloadService downloadService) {
            Assertions.m8065qkFVOXoBRSAaY(this.f10137jtfZsNJMlC == null);
            this.f10137jtfZsNJMlC = downloadService;
            if (this.f10133EcrQTnpuWeUzy.m10595puWeUzyhK()) {
                Util.m8396LdHgwGPDjtfZsNJM().postAtFrontOfQueue(new Runnable() { // from class: androidx.media3.exoplayer.offline.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                    @Override // java.lang.Runnable
                    public final void run() {
                        downloadService.m10662YbLdHgwGPDjtfZsN(this.f10184hKqkFVOX.f10133EcrQTnpuWeUzy.m10594ixm());
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m10673qkFVOXoBRSAaY() {
            Requirements requirements = new Requirements(0);
            if (m10668fZsNJMl(requirements)) {
                this.f10134RSAaYb.cancel();
                this.f10138qkFVOXoBRSAaY = requirements;
            }
        }

        public DownloadManagerHelper(Context context, DownloadManager downloadManager, boolean z, Scheduler scheduler, Class cls) {
            this.f10136zyhKqkFVOX = context;
            this.f10133EcrQTnpuWeUzy = downloadManager;
            this.f10135ixm = z;
            this.f10134RSAaYb = scheduler;
            this.f10139oBRSAaY = cls;
            downloadManager.m10585EcrQTnpuWeUzy(this);
            m10667DjtfZs();
        }
    }

    public final class ForegroundNotificationUpdater {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f10140EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f10141RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Handler f10142ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10143zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final /* synthetic */ DownloadService f10144jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f10145oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m10675EcrQTnpuWeUzy() {
            if (this.f10145oBRSAaY) {
                return;
            }
            m10678oBRSAaY();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m10676RSAaYb() {
            this.f10141RSAaYb = false;
            this.f10142ixm.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m10677ixm() {
            this.f10141RSAaYb = true;
            m10678oBRSAaY();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m10678oBRSAaY() {
            DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m8066oBRSAaY(this.f10144jtfZsNJMlC.f10130LdHgwGPDjtfZsNJM)).f10133EcrQTnpuWeUzy;
            Notification notificationM10663jtfZsNJMlC = this.f10144jtfZsNJMlC.m10663jtfZsNJMlC(downloadManager.m10594ixm(), downloadManager.m10603oBRSAaY());
            if (this.f10145oBRSAaY) {
                ((NotificationManager) this.f10144jtfZsNJMlC.getSystemService("notification")).notify(this.f10143zyhKqkFVOX, notificationM10663jtfZsNJMlC);
            } else {
                Util.m8320sNJMl(this.f10144jtfZsNJMlC, this.f10143zyhKqkFVOX, notificationM10663jtfZsNJMlC, 1, "dataSync");
                this.f10145oBRSAaY = true;
            }
            if (this.f10141RSAaYb) {
                this.f10142ixm.removeCallbacksAndMessages(null);
                this.f10142ixm.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.offline.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f10185hKqkFVOX.m10678oBRSAaY();
                    }
                }, this.f10140EcrQTnpuWeUzy);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m10655fZsNJMl(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Intent m10658qkFVOXoBRSAaY(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f10129EcrQTnpuWeUz;
        if (str != null) {
            NotificationUtil.m8206zyhKqkFVOX(this, str, this.f10125VOXoBRSAa, this.f10126RSAaY, 2);
        }
        Class<?> cls = getClass();
        HashMap map = f10122Cixm;
        DownloadManagerHelper downloadManagerHelper = (DownloadManagerHelper) map.get(cls);
        if (downloadManagerHelper == null) {
            boolean z = this.f10132hKqkFVOX != null;
            Scheduler schedulerM10661puWeUzyhK = (z && (Util.f8239zyhKqkFVOX < 31)) ? m10661puWeUzyhK() : null;
            DownloadManager downloadManagerM10664oBRSAaY = m10664oBRSAaY();
            downloadManagerM10664oBRSAaY.m10588EcrQTnpuWeU();
            DownloadManagerHelper downloadManagerHelper2 = new DownloadManagerHelper(getApplicationContext(), downloadManagerM10664oBRSAaY, z, schedulerM10661puWeUzyhK, cls);
            map.put(cls, downloadManagerHelper2);
            downloadManagerHelper = downloadManagerHelper2;
        }
        this.f10130LdHgwGPDjtfZsNJM = downloadManagerHelper;
        downloadManagerHelper.m10672jtfZsNJMlC(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f10124EcrQTnpuWeU = true;
        ((DownloadManagerHelper) Assertions.m8066oBRSAaY(this.f10130LdHgwGPDjtfZsNJM)).m10670puWeUzyhK(this);
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f10132hKqkFVOX;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m10676RSAaYb();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String action;
        String stringExtra;
        ForegroundNotificationUpdater foregroundNotificationUpdater;
        this.f10131jtfZsNJMlC = i2;
        this.f10123lCixm = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra(AppLovinEventParameters.CONTENT_IDENTIFIER);
            this.f10127zyhKqkFVO |= intent.getBooleanExtra("foreground", false) || "androidx.media3.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        DownloadManager downloadManager = ((DownloadManagerHelper) Assertions.m8066oBRSAaY(this.f10130LdHgwGPDjtfZsNJM)).f10133EcrQTnpuWeUzy;
        switch (action) {
            case "androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.m8066oBRSAaY(intent)).hasExtra("stop_reason")) {
                    Log.m8165ixm("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    downloadManager.m10590DjtfZsNJMl(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    downloadManager.m10591RSAaYbLdHgwGP(stringExtra);
                    break;
                } else {
                    Log.m8165ixm("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESTART":
            case "androidx.media3.exoplayer.downloadService.action.INIT":
                break;
            case "androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                downloadManager.m10588EcrQTnpuWeU();
                break;
            case "androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                downloadManager.m10598zyhKq();
                break;
            case "androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.m8066oBRSAaY(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    downloadManager.m10596zyhKqkFVOX(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.m8165ixm("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.m8066oBRSAaY(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    downloadManager.m10601OXoBRSAaYbL(requirements);
                    break;
                } else {
                    Log.m8165ixm("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                downloadManager.m10592qkFVOXoB();
                break;
            default:
                Log.m8165ixm("DownloadService", "Ignored unrecognized action: " + action);
                break;
        }
        if (Util.f8239zyhKqkFVOX >= 26 && this.f10127zyhKqkFVO && (foregroundNotificationUpdater = this.f10132hKqkFVOX) != null) {
            foregroundNotificationUpdater.m10675EcrQTnpuWeUzy();
        }
        this.f10128ZsNJMlCixm = false;
        if (downloadManager.m10600qkFVOXoBRSAaY()) {
            m10659DjtfZs();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f10123lCixm = true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m10659DjtfZs() {
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f10132hKqkFVOX;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m10676RSAaYb();
        }
        if (((DownloadManagerHelper) Assertions.m8066oBRSAaY(this.f10130LdHgwGPDjtfZsNJM)).m10667DjtfZs()) {
            if (Util.f8239zyhKqkFVOX >= 28 || !this.f10123lCixm) {
                this.f10128ZsNJMlCixm |= stopSelfResult(this.f10131jtfZsNJMlC);
            } else {
                stopSelf();
                this.f10128ZsNJMlCixm = true;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m10660lCixm() {
        return this.f10128ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract Scheduler m10661puWeUzyhK();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m10662YbLdHgwGPDjtfZsN(List list) {
        if (this.f10132hKqkFVOX != null) {
            for (int i = 0; i < list.size(); i++) {
                if (m10655fZsNJMl(((Download) list.get(i)).f10050EcrQTnpuWeUzy)) {
                    this.f10132hKqkFVOX.m10677ixm();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract Notification m10663jtfZsNJMlC(List list, int i);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract DownloadManager m10664oBRSAaY();
}
