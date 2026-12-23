package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes.dex */
public interface AudioRendererEventListener {

    public static final class EventDispatcher {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AudioRendererEventListener f9426EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Handler f9427zyhKqkFVOX;

        public EventDispatcher(Handler handler, AudioRendererEventListener audioRendererEventListener) {
            this.f9427zyhKqkFVOX = audioRendererEventListener != null ? (Handler) Assertions.m8066oBRSAaY(handler) : null;
            this.f9426EcrQTnpuWeUzy = audioRendererEventListener;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static /* synthetic */ void m9808RSAaYb(EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
            eventDispatcher.getClass();
            decoderCounters.m8902ixm();
            ((AudioRendererEventListener) Util.m8338lCixm(eventDispatcher.f9426EcrQTnpuWeUzy)).mo8957ixm(decoderCounters);
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m9818EcrQTnpuWeU(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㯷i㭅x㥙mḮËᖀëᆬㅒᎷ㾂Ⰹ㩯㸴ᴽⶎჍᗲᇸⲳភቛ㭛ᤊ㰣Ᏽ㺰㐚ᥪ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f23293hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8951EcrQTnpuWeUzy(audioTrackConfig);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m9819lCixm(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㧯h㯋ô㩣KᥞÏ㜠Â㣒qᇑÍ㖌k㼐FᔑVᣑçᆚOᰉÕỖØ㓠X㫤ÞỹöẋÒᠬäጚoᐁBᗤí㠯üᝏÎ㐐Ôዷý㘱RᛟS㥽AㅏÑ㷳aᄻêⴥãኤæ㓗Y
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f23079hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8954EcrQTnpuWeU(format, decoderReuseEvaluation);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void m9820sNJMlCixm(final boolean z) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᆲb㷽ÓᴌL㛅d㙴Hᢋìⶑgᇠw㮈áᔓGᯆP㞧Dጅj㠉Ç㰵tㄒâ㩄Û㱯f㠁ÁᠶàᘠZᒕèጋÙ㵾sቦNᗅJㆼÀᗫðⵯMᾰéゾú
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f20587hKqkFVOX.f9426EcrQTnpuWeUzy)).onSkipSilenceEnabledChanged(z);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m9821DjtfZsNJMl(final DecoderCounters decoderCounters) {
            decoderCounters.m8902ixm();
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᔴf㓳Á㽴àᩑZⴳè㩌Ùⳅs㷕NᾝJ㘌ÀἃðᢅMᜌéⲦúᗣlᄷþ㣘ù㿯ò㵜ÿῄCጄµứñ㛐åᥙi㺌x㺽m㓍ËᐘëᰚᑪᕑḴᲃᆔⲌ
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRendererEventListener.EventDispatcher.m9808RSAaYb(this.f20893hKqkFVOX, decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m9822RSAaYbLdHgwGP(final AudioSink.AudioTrackConfig audioTrackConfig) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㲟ÊᙩÜ㳶ÆṊªㆰºᴷEむcⲭr㗛î㰾Qᲆø㝵TἓnἚÌ㽝pᣢu㭓W㮃õᑛe㝷U㛜È㲎É㼚Ú㠃z㫧û㚛yၹÅ㹹ÃⰖÄᲄï㬺Ý
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f23329hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8959zyhKqkFVOX(audioTrackConfig);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m9823qkFVOXoB(final Exception exc) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㽩Ð㯲bⴠÓ㷠Lᡂd㞒Hᗯìᶳg㑒w㭿á㜼G㿻PᨴD
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f23573hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8961zyhKqkFVOX(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void m9824ixm(final DecoderCounters decoderCounters) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㙧Òᛎä㾥oⷉBᕺí㡹üㄢÎ㱍Ôⶁý㲄RⳡS㻃A㨘Ñᦗaこêᕻãᛂæ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f22783hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8953fZsNJMl(decoderCounters);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m9825zyhKq(final Exception exc) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ẾÓ㵢L㥪d㖬HᦜìệgㅁwዮáᎲGẩP㳦D㞔j㠲ÇẦt㶫âᮊÛṲfᯛÁㆃà㧟ZᑭèᄑÙᗢsᘽNₖJⲇÀ㔗ð
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f21762hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8952RSAaYb(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public void m9826AaYbLdHgwGPDjtfZ(final int i, final long j, final long j2) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᗤL㠯dᝏH㐐ìዷg㘱wᛟá㥽GㅏP㷳DᄻjⴥÇኤt㓗â㰓ÛᔔfᘟÁᙄà㼪Z㢚è㙘Ù
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f20953hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8955DjtfZsNJMl(i, j, j2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m9827xm(final long j) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ㆆS㩙AᑃÑ㞴a㐂êⳋãᲑæ㴤Y㐻Ð㪂bㅠÓᄮLぼdⱅHᛏìጷgảwႎá㧺GⲧPᔞD㦈j㗘Ç㚦tᏊâ㬄Ûừf㦃ÁᠱàᾑZ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f22428hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8956RSAaYbLdHgwGP(j);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m9828OXoBRSAaYbL(final String str) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Ⅶé㨤úᶴl㖿þἱùὟò㪸ÿⅱCⱪµクñ㯯åẵi㐬x㤯mᖕËᅱë㜓ᚑ㽒ᢍブᑻᝣⰩᦑⰋᓴᨠ㚡㵐㡘ᑣ㪕ㆺㄝ
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f21990hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8960qkFVOXoBRSAaY(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m9829zyhKqkFVOX(final String str, final long j, final long j2) {
            Handler handler = this.f9427zyhKqkFVOX;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㵻O㮂ÕᚵØᎅXᳯÞ㭈öⱆÒ㽙ä㣻o㵑Bᗺí㖔üⴎÎᒙÔ㾽ý㦟RᮄSსAὭÑቆa㼫ê㚻ã㷢æᒡYᨵÐ㰚bᅁÓ㭍L㝸dⳣHẳì㥍gㇾw
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((AudioRendererEventListener) Util.m8338lCixm(this.f23442hKqkFVOX.f9426EcrQTnpuWeUzy)).mo8958puWeUzyhK(str, j, j2);
                    }
                });
            }
        }
    }

    void onSkipSilenceEnabledChanged(boolean z);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    void mo8951EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    void mo8952RSAaYb(Exception exc);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    void mo8953fZsNJMl(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    void mo8954EcrQTnpuWeU(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    void mo8955DjtfZsNJMl(int i, long j, long j2);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    void mo8956RSAaYbLdHgwGP(long j);

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    void mo8957ixm(DecoderCounters decoderCounters);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    void mo8958puWeUzyhK(String str, long j, long j2);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    void mo8959zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    void mo8960qkFVOXoBRSAaY(String str);

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    void mo8961zyhKqkFVOX(Exception exc);
}
