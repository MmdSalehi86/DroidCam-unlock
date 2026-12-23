package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface DrmSessionEventListener {

    public static class EventDispatcher {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f9793EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final CopyOnWriteArrayList f9794ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f9795zyhKqkFVOX;

        public static final class ListenerAndHandler {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public DrmSessionEventListener f9796EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Handler f9797zyhKqkFVOX;

            public ListenerAndHandler(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.f9797zyhKqkFVOX = handler;
                this.f9796EcrQTnpuWeUzy = drmSessionEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static /* synthetic */ void m10203ixm(EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
            drmSessionEventListener.mo9406ixm(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy);
            drmSessionEventListener.mo9407Cixm(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy, i);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m10207DjtfZs(final Exception exc) {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.㒯Ç㓯tᙴâᙅÛᯞf㟹ÁᬯàᬚZ㰰èᘙÙწsᅚNᨁJⱈÀ㪿ðᎇM㡳éᘞú〇lひþᣉùᗮòᬣÿᑽCᅡµ
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f22495hKqkFVOX;
                        drmSessionEventListener.mo9395vIEcrQTnpuWeU(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m10208fZsNJMl() {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.㰧gᓻwẹáᚹGᔄP㲗Dㄓj㧮ÇㅎtㄖâミÛᐹfᏇÁㄎàắZ
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f23303hKqkFVOX;
                        drmSessionEventListener.mo9397zyhKqkFVO(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m10209lCixm() {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.㡭í㳗üᨳÎ㪆ÔႠýⰪR㮦S㟱AⳌÑㅅa㶱ê㕂ãဣæ㪌YᩐÐሌbᬠÓ㘡Lᑿd
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f23017hKqkFVOX;
                        drmSessionEventListener.mo9403YbLdHgwG(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public EventDispatcher m10210RSAaYbLdHgwGP(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f9794ixm, i, mediaPeriodId);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m10211qkFVOXoB() {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.㶍Hဿì㑺g㭞wᦀá㑜GᴀP㚼D㥡jዟÇᝦtጪâᚓÛឡfᜤÁⲢàᲀZㄧè㖱Ù㷦s㞳NᨦJ㭇ÀῒðᨢMⳞé
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f23444hKqkFVOX;
                        drmSessionEventListener.mo9401sNJMlCixm(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m10212puWeUzyhK() {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.Ჷiዀxቮm㿜Ëቖë㐫㠂㗟㯺ᦦᢞⰕ㭊㪚ᗙᰏ㭶㘫㡌ᾉ㢀ⵉ㮄㖕
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher eventDispatcher = this.f21568hKqkFVOX;
                        drmSessionEventListener.mo9404YbLdHgw(eventDispatcher.f9795zyhKqkFVOX, eventDispatcher.f9793EcrQTnpuWeUzy);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m10213YbLdHgwGPDjtfZsN(final int i) {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f9796EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f9797zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.㖧Ò㲸äⴘo㩹B㫹í㡓üᒋÎếÔᦾýỷRὼS㹐A㺻Ñ㐨aẢêဏã㯖æἨYᏫÐ㿧bㇲÓ㾄L㫴dᜟHⷔì㤹gၵw㩝á㓘GጾP
                    @Override // java.lang.Runnable
                    public final void run() {
                        DrmSessionEventListener.EventDispatcher.m10203ixm(this.f22604hKqkFVOX, drmSessionEventListener, i);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m10214zyhKq(DrmSessionEventListener drmSessionEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f9794ixm) {
                if (listenerAndHandler.f9796EcrQTnpuWeUzy == drmSessionEventListener) {
                    this.f9794ixm.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m10215qkFVOXoBRSAaY(Handler handler, DrmSessionEventListener drmSessionEventListener) {
            Assertions.m8066oBRSAaY(handler);
            Assertions.m8066oBRSAaY(drmSessionEventListener);
            this.f9794ixm.add(new ListenerAndHandler(handler, drmSessionEventListener));
        }

        public EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f9794ixm = copyOnWriteArrayList;
            this.f9795zyhKqkFVOX = i;
            this.f9793EcrQTnpuWeUzy = mediaPeriodId;
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú */
    void mo9395vIEcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    void mo9397zyhKqkFVO(int i, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    void mo9401sNJMlCixm(int i, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    void mo9403YbLdHgwG(int i, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    void mo9404YbLdHgw(int i, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    void mo9406ixm(int i, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    void mo9407Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, int i2);
}
