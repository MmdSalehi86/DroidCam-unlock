package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface MediaSourceEventListener {

    public static class EventDispatcher {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final MediaSource.MediaPeriodId f10410EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final CopyOnWriteArrayList f10411ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10412zyhKqkFVOX;

        public static final class ListenerAndHandler {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public MediaSourceEventListener f10413EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Handler f10414zyhKqkFVOX;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.f10414zyhKqkFVOX = handler;
                this.f10413EcrQTnpuWeUzy = mediaSourceEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m10944DjtfZs(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            m10951qkFVOXoB(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.m8357npuWeUzy(j), Util.m8357npuWeUzy(j2)));
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m10945fZsNJMl(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            m10954YbLdHgwGPDjtfZsN(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.m8357npuWeUzy(j), Util.m8357npuWeUzy(j2)));
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m10946EcrQTnpuWeU(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.U7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f17854hKqkFVOX;
                        mediaSourceEventListener.mo9398x6428a58a(eventDispatcher.f10412zyhKqkFVOX, eventDispatcher.f10410EcrQTnpuWeUzy, loadEventInfo, mediaLoadData, iOException, z);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m10947lCixm(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.R7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f17651hKqkFVOX;
                        mediaSourceEventListener.mo9408jtfZsNJMlC(eventDispatcher.f10412zyhKqkFVOX, eventDispatcher.f10410EcrQTnpuWeUzy, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m10948lCixm(final MediaLoadData mediaLoadData) {
            final MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) Assertions.m8066oBRSAaY(this.f10410EcrQTnpuWeUzy);
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.W7
                    @Override // java.lang.Runnable
                    public final void run() {
                        mediaSourceEventListener.mo9402EcrQTnpuWeUz(this.f18091hKqkFVOX.f10412zyhKqkFVOX, mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m10949DjtfZsNJMl(MediaSourceEventListener mediaSourceEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                if (listenerAndHandler.f10413EcrQTnpuWeUzy == mediaSourceEventListener) {
                    this.f10411ixm.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m10950RSAaYbLdHgwGP(LoadEventInfo loadEventInfo, int i, IOException iOException, boolean z) {
            m10955zyhKq(loadEventInfo, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m10951qkFVOXoB(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.T7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f17806hKqkFVOX;
                        mediaSourceEventListener.mo9405LdHgwGPDjtfZsNJM(eventDispatcher.f10412zyhKqkFVOX, eventDispatcher.f10410EcrQTnpuWeUzy, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void m10952ixm(int i, long j, long j2) {
            m10948lCixm(new MediaLoadData(1, i, null, 3, null, Util.m8357npuWeUzy(j), Util.m8357npuWeUzy(j2)));
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m10953puWeUzyhK(int i, Format format, int i2, Object obj, long j) {
            m10947lCixm(new MediaLoadData(1, i, format, i2, obj, Util.m8357npuWeUzy(j), -9223372036854775807L));
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m10954YbLdHgwGPDjtfZsN(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.V7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f18032hKqkFVOX;
                        mediaSourceEventListener.mo9400Cixm(eventDispatcher.f10412zyhKqkFVOX, eventDispatcher.f10410EcrQTnpuWeUzy, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m10955zyhKq(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            m10946EcrQTnpuWeU(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.m8357npuWeUzy(j), Util.m8357npuWeUzy(j2)), iOException, z);
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public EventDispatcher m10956xm(int i, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f10411ixm, i, mediaPeriodId);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m10957qkFVOXoBRSAaY(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            Assertions.m8066oBRSAaY(handler);
            Assertions.m8066oBRSAaY(mediaSourceEventListener);
            this.f10411ixm.add(new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m10958OXoBRSAaYbL(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f10411ixm) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f10413EcrQTnpuWeUzy;
                Util.m8391EcrQTnpuWeUzy(listenerAndHandler.f10414zyhKqkFVOX, new Runnable() { // from class: com.dev47apps.obsdroidcam.S7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f17696hKqkFVOX;
                        mediaSourceEventListener.mo9396EcrQTnpuWeU(eventDispatcher.f10412zyhKqkFVOX, eventDispatcher.f10410EcrQTnpuWeUzy, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m10959zyhKqkFVOX(LoadEventInfo loadEventInfo, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            m10958OXoBRSAaYbL(loadEventInfo, new MediaLoadData(i, i2, format, i3, obj, Util.m8357npuWeUzy(j), Util.m8357npuWeUzy(j2)));
        }

        public EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f10411ixm = copyOnWriteArrayList;
            this.f10412zyhKqkFVOX = i;
            this.f10410EcrQTnpuWeUzy = mediaPeriodId;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    void mo9396EcrQTnpuWeU(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    void mo9398x6428a58a(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z);

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    void mo9400Cixm(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    void mo9402EcrQTnpuWeUz(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    void mo9405LdHgwGPDjtfZsNJM(int i, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    void mo9408jtfZsNJMlC(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);
}
