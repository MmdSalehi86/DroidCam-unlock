package androidx.media3.datasource;

import android.net.Uri;
import android.net.http.HttpEngine;
import android.net.http.HttpException;
import android.net.http.UrlRequest;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlRequest$StatusListener;
import android.net.http.UrlResponseInfo;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1670lCixm;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2353MlCixm;
import com.dev47apps.obsdroidcam.GPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC0363Yc;
import com.dev47apps.obsdroidcam.V3;
import com.dev47apps.obsdroidcam.ZsNJMlCi;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class HttpEngineDataSource extends BaseDataSource implements HttpDataSource {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String f8433DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean f8434fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Clock f8435EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f8436lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile long f8437VOXoBRSAa;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public DataSpec f8438lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public ByteBuffer f8439sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f8440DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ConditionVariable f8441RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final HttpDataSource.RequestProperties f8442qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f8443ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f8444EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f8445puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f8446YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final HttpDataSource.RequestProperties f8447zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public UrlResponseInfo f8448AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Executor f8449jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public UrlRequestWrapper f8450xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f8451qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean f8452OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public InterfaceC0363Yc f8453zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final HttpEngine f8454oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public IOException f8455hKqkFVOX;

    public static final class Factory implements HttpDataSource.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f8456EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f8457DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public InterfaceC0363Yc f8458RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f8459fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f8460lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final HttpDataSource.RequestProperties f8461ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f8462puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final HttpEngine f8463zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f8464YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public String f8465jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f8466qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public TransferListener f8467oBRSAaY;

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public HttpDataSource mo8498zyhKqkFVOX() {
            HttpEngineDataSource httpEngineDataSource = new HttpEngineDataSource(this.f8463zyhKqkFVOX, this.f8456EcrQTnpuWeUzy, this.f8466qkFVOXoBRSAaY, this.f8462puWeUzyhK, this.f8460lCixm, this.f8459fZsNJMl, this.f8464YbLdHgwGPDjtfZsN, this.f8465jtfZsNJMlC, this.f8461ixm, this.f8458RSAaYb, this.f8457DjtfZs);
            TransferListener transferListener = this.f8467oBRSAaY;
            if (transferListener != null) {
                httpEngineDataSource.mo8483RSAaYb(transferListener);
            }
            return httpEngineDataSource;
        }
    }

    public final class UrlRequestCallback implements UrlRequest$Callback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public volatile boolean f8470zyhKqkFVOX;

        public UrlRequestCallback() {
            this.f8470zyhKqkFVOX = false;
        }

        public synchronized void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        }

        public synchronized void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, HttpException httpException) {
            try {
                if (this.f8470zyhKqkFVOX) {
                    return;
                }
                if (ZsNJMlCi.m25342zyhKqkFVOX(httpException) && AbstractC1670lCixm.m22806zyhKqkFVOX(httpException).getErrorCode() == 1) {
                    HttpEngineDataSource.this.f8455hKqkFVOX = new UnknownHostException();
                } else {
                    HttpEngineDataSource.this.f8455hKqkFVOX = httpException;
                }
                HttpEngineDataSource.this.f8441RSAaYbLdHgwGP.m8093jtfZsNJMlC();
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            if (this.f8470zyhKqkFVOX) {
                return;
            }
            HttpEngineDataSource.this.f8441RSAaYbLdHgwGP.m8093jtfZsNJMlC();
        }

        public synchronized void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            if (this.f8470zyhKqkFVOX) {
                return;
            }
            DataSpec dataSpec = (DataSpec) Assertions.m8066oBRSAaY(HttpEngineDataSource.this.f8438lCixm);
            int httpStatusCode = urlResponseInfo.getHttpStatusCode();
            if (dataSpec.f8358ixm == 2 && (httpStatusCode == 307 || httpStatusCode == 308)) {
                HttpEngineDataSource.this.f8455hKqkFVOX = new HttpDataSource.InvalidResponseCodeException(httpStatusCode, urlResponseInfo.getHttpStatusText(), null, urlResponseInfo.getHeaders().getAsMap(), dataSpec, Util.f8242jtfZsNJMlC);
                HttpEngineDataSource.this.f8441RSAaYbLdHgwGP.m8093jtfZsNJMlC();
                return;
            }
            if (HttpEngineDataSource.this.f8434fZsNJMl) {
                HttpEngineDataSource.this.m8576xb13f1487();
            }
            boolean z = HttpEngineDataSource.this.f8452OXoBRSAaYbL && dataSpec.f8358ixm == 2 && httpStatusCode == 302;
            if (!z && !HttpEngineDataSource.this.f8446YbLdHgwGPDjtfZsN) {
                urlRequest.followRedirect();
                return;
            }
            String strM8565OXoBRSAa = HttpEngineDataSource.m8565OXoBRSAa((List) urlResponseInfo.getHeaders().getAsMap().get("Set-Cookie"));
            if (!z && TextUtils.isEmpty(strM8565OXoBRSAa)) {
                urlRequest.followRedirect();
                return;
            }
            urlRequest.cancel();
            DataSpec dataSpecM8509qkFVOXoBRSAaY = (z || dataSpec.f8358ixm != 2) ? dataSpec.m8509qkFVOXoBRSAaY(Uri.parse(str)) : dataSpec.m8507zyhKqkFVOX().m8513fZsNJMl(str).m8512RSAaYb(1).m8515ixm(null).m8517zyhKqkFVOX();
            if (!TextUtils.isEmpty(strM8565OXoBRSAa)) {
                HashMap map = new HashMap();
                map.putAll(dataSpec.f8364oBRSAaY);
                map.put("Cookie", strM8565OXoBRSAa);
                dataSpecM8509qkFVOXoBRSAaY = dataSpecM8509qkFVOXoBRSAaY.m8507zyhKqkFVOX().m8521oBRSAaY(map).m8517zyhKqkFVOX();
            }
            try {
                UrlRequestWrapper urlRequestWrapperM8578EcrQTnpuWeU = HttpEngineDataSource.this.m8578EcrQTnpuWeU(dataSpecM8509qkFVOXoBRSAaY);
                if (HttpEngineDataSource.this.f8450xm != null) {
                    HttpEngineDataSource.this.f8450xm.m8587zyhKqkFVOX();
                }
                HttpEngineDataSource.this.f8450xm = urlRequestWrapperM8578EcrQTnpuWeU;
                HttpEngineDataSource.this.f8450xm.m8585RSAaYb();
            } catch (IOException e) {
                HttpEngineDataSource.this.f8455hKqkFVOX = e;
            }
        }

        public synchronized void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.f8470zyhKqkFVOX) {
                return;
            }
            HttpEngineDataSource.this.f8448AaYbLdHgwGPDjtfZ = urlResponseInfo;
            HttpEngineDataSource.this.f8441RSAaYbLdHgwGP.m8093jtfZsNJMlC();
        }

        public synchronized void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.f8470zyhKqkFVOX) {
                return;
            }
            HttpEngineDataSource.this.f8444EcrQTnpuWeUz = true;
            HttpEngineDataSource.this.f8441RSAaYbLdHgwGP.m8093jtfZsNJMlC();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m8583zyhKqkFVOX() {
            this.f8470zyhKqkFVOX = true;
        }
    }

    public static final class UrlRequestWrapper {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final UrlRequestCallback f8471EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final UrlRequest f8472zyhKqkFVOX;

        public UrlRequestWrapper(UrlRequest urlRequest, UrlRequestCallback urlRequestCallback) {
            this.f8472zyhKqkFVOX = urlRequest;
            this.f8471EcrQTnpuWeUzy = urlRequestCallback;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m8584EcrQTnpuWeUzy() {
            final ConditionVariable conditionVariable = new ConditionVariable();
            final int[] iArr = new int[1];
            this.f8472zyhKqkFVOX.getStatus(new UrlRequest$StatusListener() { // from class: androidx.media3.datasource.HttpEngineDataSource.UrlRequestWrapper.1
                public void onStatus(int i) {
                    iArr[0] = i;
                    conditionVariable.m8093jtfZsNJMlC();
                }
            });
            conditionVariable.m8092zyhKqkFVOX();
            return iArr[0];
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m8585RSAaYb() {
            this.f8472zyhKqkFVOX.start();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m8586ixm(ByteBuffer byteBuffer) {
            this.f8472zyhKqkFVOX.read(byteBuffer);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m8587zyhKqkFVOX() {
            this.f8471EcrQTnpuWeUzy.m8583zyhKqkFVOX();
            this.f8472zyhKqkFVOX.cancel();
        }
    }

    public HttpEngineDataSource(HttpEngine httpEngine, Executor executor, int i, int i2, int i3, boolean z, boolean z2, String str, HttpDataSource.RequestProperties requestProperties, InterfaceC0363Yc interfaceC0363Yc, boolean z3) {
        super(true);
        this.f8454oBRSAaY = GPDjtfZsNJM.m24887zyhKqkFVOX(Assertions.m8066oBRSAaY(httpEngine));
        this.f8449jtfZsNJMlC = (Executor) Assertions.m8066oBRSAaY(executor);
        this.f8451qkFVOXoBRSAaY = i;
        this.f8445puWeUzyhK = i2;
        this.f8436lCixm = i3;
        this.f8434fZsNJMl = z;
        this.f8446YbLdHgwGPDjtfZsN = z2;
        this.f8433DjtfZs = str;
        this.f8442qkFVOXoB = requestProperties;
        this.f8453zyhKqkFVOX = interfaceC0363Yc;
        this.f8452OXoBRSAaYbL = z3;
        this.f8435EcrQTnpuWeU = Clock.f8126zyhKqkFVOX;
        this.f8447zyhKq = new HttpDataSource.RequestProperties();
        this.f8441RSAaYbLdHgwGP = new ConditionVariable();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static boolean m8562eUzyhK(UrlResponseInfo urlResponseInfo) {
        for (Map.Entry entry : urlResponseInfo.getHeaders().getAsList()) {
            if (((String) entry.getKey()).equalsIgnoreCase("Content-Encoding")) {
                return !((String) entry.getValue()).equalsIgnoreCase("identity");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static String m8565OXoBRSAa(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return TextUtils.join(";", list);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static String m8566Cixm(Map map, String str) {
        List list = (List) map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    private void m8572VOXoBRSAaYb(long j, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (j == 0) {
            return;
        }
        ByteBuffer byteBufferM8579XoBRSAaYbLdHgw = m8579XoBRSAaYbLdHgw();
        while (j > 0) {
            try {
                this.f8441RSAaYbLdHgwGP.m8090RSAaYb();
                byteBufferM8579XoBRSAaYbLdHgw.clear();
                m8581YbLdHgw(byteBufferM8579XoBRSAaYbLdHgw, dataSpec);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (this.f8444EcrQTnpuWeUz) {
                    throw new OpenException(dataSpec, 2008, 14);
                }
                byteBufferM8579XoBRSAaYbLdHgw.flip();
                Assertions.m8065qkFVOXoBRSAaY(byteBufferM8579XoBRSAaYbLdHgw.hasRemaining());
                int iMin = (int) Math.min(byteBufferM8579XoBRSAaYbLdHgw.remaining(), j);
                byteBufferM8579XoBRSAaYbLdHgw.position(byteBufferM8579XoBRSAaYbLdHgw.position() + iMin);
                j -= (long) iMin;
            } catch (IOException e) {
                if (e instanceof HttpDataSource.HttpDataSourceException) {
                    throw ((HttpDataSource.HttpDataSourceException) e);
                }
                throw new OpenException(e, dataSpec, e instanceof SocketTimeoutException ? 2002 : 2001, 14);
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public synchronized void close() {
        try {
            UrlRequestWrapper urlRequestWrapper = this.f8450xm;
            if (urlRequestWrapper != null) {
                urlRequestWrapper.m8587zyhKqkFVOX();
                this.f8450xm = null;
            }
            ByteBuffer byteBuffer = this.f8439sNJMlCixm;
            if (byteBuffer != null) {
                byteBuffer.limit(0);
            }
            this.f8438lCixm = null;
            this.f8448AaYbLdHgwGPDjtfZ = null;
            this.f8455hKqkFVOX = null;
            this.f8444EcrQTnpuWeUz = false;
            if (this.f8440DjtfZsNJMl) {
                this.f8440DjtfZsNJMl = false;
                m8491EcrQTnpuWeU();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        Assertions.m8065qkFVOXoBRSAaY(this.f8440DjtfZsNJMl);
        if (i2 == 0) {
            return 0;
        }
        if (this.f8443ixm == 0) {
            return -1;
        }
        ByteBuffer byteBufferM8579XoBRSAaYbLdHgw = m8579XoBRSAaYbLdHgw();
        if (!byteBufferM8579XoBRSAaYbLdHgw.hasRemaining()) {
            this.f8441RSAaYbLdHgwGP.m8090RSAaYb();
            byteBufferM8579XoBRSAaYbLdHgw.clear();
            m8581YbLdHgw(byteBufferM8579XoBRSAaYbLdHgw, (DataSpec) Util.m8338lCixm(this.f8438lCixm));
            if (this.f8444EcrQTnpuWeUz) {
                this.f8443ixm = 0L;
                return -1;
            }
            byteBufferM8579XoBRSAaYbLdHgw.flip();
            Assertions.m8065qkFVOXoBRSAaY(byteBufferM8579XoBRSAaYbLdHgw.hasRemaining());
        }
        long j = this.f8443ixm;
        if (j == -1) {
            j = Long.MAX_VALUE;
        }
        int iM19170RSAaYb = (int) V3.m19170RSAaYb(j, byteBufferM8579XoBRSAaYbLdHgw.remaining(), i2);
        byteBufferM8579XoBRSAaYbLdHgw.get(bArr, i, iM19170RSAaYb);
        long j2 = this.f8443ixm;
        if (j2 != -1) {
            this.f8443ixm = j2 - ((long) iM19170RSAaYb);
        }
        m8492RSAaYbLdHgwGP(iM19170RSAaYb);
        return iM19170RSAaYb;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrM8577OXoBRS;
        String strM8566Cixm;
        Assertions.m8066oBRSAaY(dataSpec);
        Assertions.m8065qkFVOXoBRSAaY(!this.f8440DjtfZsNJMl);
        this.f8441RSAaYbLdHgwGP.m8090RSAaYb();
        m8576xb13f1487();
        this.f8438lCixm = dataSpec;
        try {
            UrlRequestWrapper urlRequestWrapperM8578EcrQTnpuWeU = m8578EcrQTnpuWeU(dataSpec);
            this.f8450xm = urlRequestWrapperM8578EcrQTnpuWeU;
            urlRequestWrapperM8578EcrQTnpuWeU.m8585RSAaYb();
            m8494zyhKqkFVOX(dataSpec);
            try {
                boolean zM8575lCixm = m8575lCixm();
                IOException iOException = this.f8455hKqkFVOX;
                if (iOException != null) {
                    String message = iOException.getMessage();
                    if (message == null || !AbstractC2286hKqkFVOXoB.m25456oBRSAaY(message).contains("err_cleartext_not_permitted")) {
                        throw new OpenException(iOException, dataSpec, 2001, urlRequestWrapperM8578EcrQTnpuWeU.m8584EcrQTnpuWeUzy());
                    }
                    throw new HttpDataSource.CleartextNotPermittedException(iOException, dataSpec);
                }
                if (!zM8575lCixm) {
                    throw new OpenException(new SocketTimeoutException(), dataSpec, 2002, urlRequestWrapperM8578EcrQTnpuWeU.m8584EcrQTnpuWeUzy());
                }
                UrlResponseInfo urlResponseInfoM25594zyhKqkFVOX = AbstractC2353MlCixm.m25594zyhKqkFVOX(Assertions.m8066oBRSAaY(this.f8448AaYbLdHgwGPDjtfZ));
                int httpStatusCode = urlResponseInfoM25594zyhKqkFVOX.getHttpStatusCode();
                Map asMap = urlResponseInfoM25594zyhKqkFVOX.getHeaders().getAsMap();
                long j = 0;
                if (httpStatusCode < 200 || httpStatusCode > 299) {
                    if (httpStatusCode == 416) {
                        if (dataSpec.f8363qkFVOXoBRSAaY == HttpUtil.m8589ixm(m8566Cixm(asMap, "Content-Range"))) {
                            this.f8440DjtfZsNJMl = true;
                            m8493OXoBRSAaYbL(dataSpec);
                            long j2 = dataSpec.f8359puWeUzyhK;
                            if (j2 != -1) {
                                return j2;
                            }
                            return 0L;
                        }
                    }
                    try {
                        bArrM8577OXoBRS = m8577OXoBRS();
                    } catch (IOException unused) {
                        bArrM8577OXoBRS = Util.f8242jtfZsNJMlC;
                    }
                    throw new HttpDataSource.InvalidResponseCodeException(httpStatusCode, urlResponseInfoM25594zyhKqkFVOX.getHttpStatusText(), httpStatusCode == 416 ? new DataSourceException(2008) : null, asMap, dataSpec, bArrM8577OXoBRS);
                }
                InterfaceC0363Yc interfaceC0363Yc = this.f8453zyhKqkFVOX;
                if (interfaceC0363Yc != null && (strM8566Cixm = m8566Cixm(asMap, "Content-Type")) != null && !interfaceC0363Yc.apply(strM8566Cixm)) {
                    throw new HttpDataSource.InvalidContentTypeException(strM8566Cixm, dataSpec);
                }
                if (httpStatusCode == 200) {
                    long j3 = dataSpec.f8363qkFVOXoBRSAaY;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
                if (m8562eUzyhK(urlResponseInfoM25594zyhKqkFVOX)) {
                    this.f8443ixm = dataSpec.f8359puWeUzyhK;
                } else {
                    long j4 = dataSpec.f8359puWeUzyhK;
                    if (j4 != -1) {
                        this.f8443ixm = j4;
                    } else {
                        long jM8588EcrQTnpuWeUzy = HttpUtil.m8588EcrQTnpuWeUzy(m8566Cixm(asMap, "Content-Length"), m8566Cixm(asMap, "Content-Range"));
                        this.f8443ixm = jM8588EcrQTnpuWeUzy != -1 ? jM8588EcrQTnpuWeUzy - j : -1L;
                    }
                }
                this.f8440DjtfZsNJMl = true;
                m8493OXoBRSAaYbL(dataSpec);
                m8572VOXoBRSAaYb(j, dataSpec);
                return this.f8443ixm;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                throw new OpenException(new InterruptedIOException(), dataSpec, 1004, -1);
            }
        } catch (IOException e) {
            if (e instanceof HttpDataSource.HttpDataSourceException) {
                throw ((HttpDataSource.HttpDataSourceException) e);
            }
            throw new OpenException(e, dataSpec, 2000, 0);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m8575lCixm() {
        long jMo8075EcrQTnpuWeUzy = this.f8435EcrQTnpuWeU.mo8075EcrQTnpuWeUzy();
        boolean zM8089EcrQTnpuWeUzy = false;
        while (!zM8089EcrQTnpuWeUzy && jMo8075EcrQTnpuWeUzy < this.f8437VOXoBRSAa) {
            zM8089EcrQTnpuWeUzy = this.f8441RSAaYbLdHgwGP.m8089EcrQTnpuWeUzy((this.f8437VOXoBRSAa - jMo8075EcrQTnpuWeUzy) + 5);
            jMo8075EcrQTnpuWeUzy = this.f8435EcrQTnpuWeU.mo8075EcrQTnpuWeUzy();
        }
        return zM8089EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m8576xb13f1487() {
        this.f8437VOXoBRSAa = this.f8435EcrQTnpuWeU.mo8075EcrQTnpuWeUzy() + ((long) this.f8445puWeUzyhK);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final byte[] m8577OXoBRS() throws HttpDataSource.HttpDataSourceException {
        byte[] bArrCopyOf = Util.f8242jtfZsNJMlC;
        ByteBuffer byteBufferM8579XoBRSAaYbLdHgw = m8579XoBRSAaYbLdHgw();
        while (!this.f8444EcrQTnpuWeUz) {
            this.f8441RSAaYbLdHgwGP.m8090RSAaYb();
            byteBufferM8579XoBRSAaYbLdHgw.clear();
            m8581YbLdHgw(byteBufferM8579XoBRSAaYbLdHgw, (DataSpec) Util.m8338lCixm(this.f8438lCixm));
            byteBufferM8579XoBRSAaYbLdHgw.flip();
            if (byteBufferM8579XoBRSAaYbLdHgw.remaining() > 0) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + byteBufferM8579XoBRSAaYbLdHgw.remaining());
                byteBufferM8579XoBRSAaYbLdHgw.get(bArrCopyOf, length, byteBufferM8579XoBRSAaYbLdHgw.remaining());
            }
        }
        return bArrCopyOf;
    }

    @Override // androidx.media3.datasource.BaseDataSource, androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public Map mo8484lCixm() {
        UrlResponseInfo urlResponseInfo = this.f8448AaYbLdHgwGPDjtfZ;
        return urlResponseInfo == null ? Collections.EMPTY_MAP : urlResponseInfo.getHeaders().getAsMap();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final UrlRequestWrapper m8578EcrQTnpuWeU(DataSpec dataSpec) {
        UrlRequestCallback urlRequestCallback = new UrlRequestCallback();
        return new UrlRequestWrapper(m8580ZsNJMlCixm(dataSpec, urlRequestCallback).build(), urlRequestCallback);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final ByteBuffer m8579XoBRSAaYbLdHgw() {
        if (this.f8439sNJMlCixm == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32768);
            this.f8439sNJMlCixm = byteBufferAllocateDirect;
            byteBufferAllocateDirect.limit(0);
        }
        return this.f8439sNJMlCixm;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final UrlRequest.Builder m8580ZsNJMlCixm(DataSpec dataSpec, UrlRequest$Callback urlRequest$Callback) throws OpenException {
        UrlRequest.Builder directExecutorAllowed = this.f8454oBRSAaY.newUrlRequestBuilder(dataSpec.f8360zyhKqkFVOX.toString(), this.f8449jtfZsNJMlC, urlRequest$Callback).setPriority(this.f8451qkFVOXoBRSAaY).setDirectExecutorAllowed(true);
        HashMap map = new HashMap();
        HttpDataSource.RequestProperties requestProperties = this.f8442qkFVOXoB;
        if (requestProperties != null) {
            map.putAll(requestProperties.m8557zyhKqkFVOX());
        }
        map.putAll(this.f8447zyhKq.m8557zyhKqkFVOX());
        map.putAll(dataSpec.f8364oBRSAaY);
        for (Map.Entry entry : map.entrySet()) {
            directExecutorAllowed.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        if (dataSpec.f8355RSAaYb != null && !map.containsKey("Content-Type")) {
            throw new OpenException("HTTP request with non-empty body must set Content-Type", dataSpec, 1004, 0);
        }
        String strM8590zyhKqkFVOX = HttpUtil.m8590zyhKqkFVOX(dataSpec.f8363qkFVOXoBRSAaY, dataSpec.f8359puWeUzyhK);
        if (strM8590zyhKqkFVOX != null) {
            directExecutorAllowed.addHeader("Range", strM8590zyhKqkFVOX);
        }
        String str = this.f8433DjtfZs;
        if (str != null) {
            directExecutorAllowed.addHeader("User-Agent", str);
        }
        directExecutorAllowed.setHttpMethod(dataSpec.m8505EcrQTnpuWeUzy());
        if (dataSpec.f8355RSAaYb != null) {
            directExecutorAllowed.setUploadDataProvider(new ByteArrayUploadDataProvider(dataSpec.f8355RSAaYb), this.f8449jtfZsNJMlC);
        }
        return directExecutorAllowed;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        UrlResponseInfo urlResponseInfo = this.f8448AaYbLdHgwGPDjtfZ;
        if (urlResponseInfo == null) {
            return null;
        }
        return Uri.parse(urlResponseInfo.getUrl());
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m8581YbLdHgw(ByteBuffer byteBuffer, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        ((UrlRequestWrapper) Util.m8338lCixm(this.f8450xm)).m8586ixm(byteBuffer);
        try {
            if (!this.f8441RSAaYbLdHgwGP.m8089EcrQTnpuWeUzy(this.f8436lCixm)) {
                throw new SocketTimeoutException();
            }
        } catch (InterruptedException unused) {
            if (byteBuffer == this.f8439sNJMlCixm) {
                this.f8439sNJMlCixm = null;
            }
            Thread.currentThread().interrupt();
            this.f8455hKqkFVOX = new InterruptedIOException();
        } catch (SocketTimeoutException e) {
            if (byteBuffer == this.f8439sNJMlCixm) {
                this.f8439sNJMlCixm = null;
            }
            this.f8455hKqkFVOX = new HttpDataSource.HttpDataSourceException(e, dataSpec, 2002, 2);
        }
        IOException iOException = this.f8455hKqkFVOX;
        if (iOException != null) {
            if (!(iOException instanceof HttpDataSource.HttpDataSourceException)) {
                throw HttpDataSource.HttpDataSourceException.m8556ixm(iOException, dataSpec, 2);
            }
            throw ((HttpDataSource.HttpDataSourceException) iOException);
        }
    }

    public static final class OpenException extends HttpDataSource.HttpDataSourceException {

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final int f8468RSAaY;

        public OpenException(IOException iOException, DataSpec dataSpec, int i, int i2) {
            super(iOException, dataSpec, i, 1);
            this.f8468RSAaY = i2;
        }

        public OpenException(String str, DataSpec dataSpec, int i, int i2) {
            super(str, dataSpec, i, 1);
            this.f8468RSAaY = i2;
        }

        public OpenException(DataSpec dataSpec, int i, int i2) {
            super(dataSpec, i, 1);
            this.f8468RSAaY = i2;
        }
    }
}
