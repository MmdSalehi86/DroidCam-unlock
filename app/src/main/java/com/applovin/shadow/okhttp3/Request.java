package com.applovin.shadow.okhttp3;

import com.applovin.shadow.okhttp3.internal.Util;
import com.applovin.shadow.okhttp3.internal.http.HttpMethod;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.V4;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00019BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00162\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0014\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010'\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b\u0003\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b\u0005\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b\u0007\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b\t\u0010/R*\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0011\u00106\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010'\u001a\u00020$8G¢\u0006\u0006\u001a\u0004\b'\u00108¨\u0006:"}, d2 = {"Lcom/applovin/shadow/okhttp3/Request;", "", "Lcom/applovin/shadow/okhttp3/HttpUrl;", "url", "", "method", "Lcom/applovin/shadow/okhttp3/Headers;", "headers", "Lcom/applovin/shadow/okhttp3/RequestBody;", "body", "", "Ljava/lang/Class;", "tags", "<init>", "(Lcom/dev47apps/obsdroidcam/㓑zጩûᓠyሬÅᣗÃᆊÄᗞï㪱ÝⱯhᑀôኑK㢸Ï㬮ÂᒱqㄈÍሾk㫖F㵲V㕍çᱎO㟾ÕᑱØ㳢XᵨÞ㰡ö㦪Òᠳä㫐o㑴Bᶟíℱü;Ljava/lang/String;Lcom/dev47apps/obsdroidcam/㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ;Lcom/dev47apps/obsdroidcam/uf;Ljava/util/Map;)V", "name", "header", "(Ljava/lang/String;)Ljava/lang/String;", "", "(Ljava/lang/String;)Ljava/util/List;", "tag", "()Ljava/lang/Object;", "T", "type", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/applovin/shadow/okhttp3/Request$Builder;", "newBuilder", "()Lcom/applovin/shadow/okhttp3/Request$Builder;", "-deprecated_url", "()Lcom/applovin/shadow/okhttp3/HttpUrl;", "-deprecated_method", "()Ljava/lang/String;", "-deprecated_headers", "()Lcom/applovin/shadow/okhttp3/Headers;", "-deprecated_body", "()Lcom/applovin/shadow/okhttp3/RequestBody;", "Lcom/applovin/shadow/okhttp3/CacheControl;", "-deprecated_cacheControl", "()Lcom/applovin/shadow/okhttp3/CacheControl;", "cacheControl", "toString", "Lcom/applovin/shadow/okhttp3/HttpUrl;", "()Lcom/dev47apps/obsdroidcam/㓑zጩûᓠyሬÅᣗÃᆊÄᗞï㪱ÝⱯhᑀôኑK㢸Ï㬮ÂᒱqㄈÍሾk㫖F㵲V㕍çᱎO㟾ÕᑱØ㳢XᵨÞ㰡ö㦪Òᠳä㫐o㑴Bᶟíℱü;", "Ljava/lang/String;", "Lcom/applovin/shadow/okhttp3/Headers;", "()Lcom/dev47apps/obsdroidcam/㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ;", "Lcom/applovin/shadow/okhttp3/RequestBody;", "()Lcom/dev47apps/obsdroidcam/uf;", "Ljava/util/Map;", "getTags$okhttp", "()Ljava/util/Map;", "lazyCacheControl", "Lcom/applovin/shadow/okhttp3/CacheControl;", "", "isHttps", "()Z", "()Lcom/dev47apps/obsdroidcam/㔦UᔙÈ㙂ÉᚕÚọzⅩûᘢyẐÅ㞹Ã㸊Ä㳎ïፁÝ㶸hḒôሏK㩮ÏᣖÂ㥖qⱺÍ㵎k㫑FჰV㳲çᣓOቊÕ㓁Ø㫓XᖦÞᕎö㢉Ò㥥ä㻸o;", "Builder", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Request {
    private final RequestBody body;
    private final Headers headers;
    private CacheControl lazyCacheControl;
    private final String method;
    private final Map<Class<?>, Object> tags;
    private final HttpUrl url;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\b\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010 J!\u0010$\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010)J/\u0010&\u001a\u00020\u0000\"\u0004\b\u0000\u0010*2\u000e\u0010,\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000+2\b\u0010&\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b&\u0010-R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010$\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u0015\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR2\u0010D\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030+\u0012\u0004\u0012\u00020\u00010C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/applovin/shadow/okhttp3/Request$Builder;", "", "Lcom/applovin/shadow/okhttp3/Request;", "request", "<init>", "(Lcom/dev47apps/obsdroidcam/tf;)V", "()V", "Lcom/applovin/shadow/okhttp3/HttpUrl;", "url", "(Lcom/applovin/shadow/okhttp3/HttpUrl;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "", "(Ljava/lang/String;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "Ljava/net/URL;", "(Ljava/net/URL;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "addHeader", "removeHeader", "Lcom/applovin/shadow/okhttp3/Headers;", "headers", "(Lcom/applovin/shadow/okhttp3/Headers;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "Lcom/applovin/shadow/okhttp3/CacheControl;", "cacheControl", "(Lcom/applovin/shadow/okhttp3/CacheControl;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "get", "()Lcom/applovin/shadow/okhttp3/Request$Builder;", "head", "Lcom/applovin/shadow/okhttp3/RequestBody;", "body", "post", "(Lcom/applovin/shadow/okhttp3/RequestBody;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "delete", "put", "patch", "method", "(Ljava/lang/String;Lcom/applovin/shadow/okhttp3/RequestBody;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "tag", "(Ljava/lang/Object;)Lcom/applovin/shadow/okhttp3/Request$Builder;", "build", "()Lcom/applovin/shadow/okhttp3/Request;", "T", "Ljava/lang/Class;", "type", "(Ljava/lang/Class;Ljava/lang/Object;)Lcom/dev47apps/obsdroidcam/tf$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò;", "Lcom/applovin/shadow/okhttp3/HttpUrl;", "getUrl$okhttp", "()Lcom/dev47apps/obsdroidcam/㓑zጩûᓠyሬÅᣗÃᆊÄᗞï㪱ÝⱯhᑀôኑK㢸Ï㬮ÂᒱqㄈÍሾk㫖F㵲V㕍çᱎO㟾ÕᑱØ㳢XᵨÞ㰡ö㦪Òᠳä㫐o㑴Bᶟíℱü;", "setUrl$okhttp", "(Lcom/dev47apps/obsdroidcam/㓑zጩûᓠyሬÅᣗÃᆊÄᗞï㪱ÝⱯhᑀôኑK㢸Ï㬮ÂᒱqㄈÍሾk㫖F㵲V㕍çᱎO㟾ÕᑱØ㳢XᵨÞ㰡ö㦪Òᠳä㫐o㑴Bᶟíℱü;)V", "Ljava/lang/String;", "getMethod$okhttp", "()Ljava/lang/String;", "setMethod$okhttp", "(Ljava/lang/String;)V", "Lcom/applovin/shadow/okhttp3/Headers$Builder;", "Lcom/applovin/shadow/okhttp3/Headers$Builder;", "getHeaders$okhttp", "()Lcom/dev47apps/obsdroidcam/㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò;", "setHeaders$okhttp", "(Lcom/dev47apps/obsdroidcam/㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò;)V", "Lcom/applovin/shadow/okhttp3/RequestBody;", "getBody$okhttp", "()Lcom/dev47apps/obsdroidcam/uf;", "setBody$okhttp", "(Lcom/dev47apps/obsdroidcam/uf;)V", "", "tags", "Ljava/util/Map;", "getTags$okhttp", "()Ljava/util/Map;", "setTags$okhttp", "(Ljava/util/Map;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Builder {
        private RequestBody body;
        private Headers.Builder headers;
        private String method;
        private Map<Class<?>, Object> tags;
        private HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder();
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i & 1) != 0) {
                requestBody = Util.EMPTY_REQUEST;
            }
            return builder.delete(requestBody);
        }

        public Builder addHeader(String name, String value) {
            N.m18278jtfZsNJMlC(name, "name");
            N.m18278jtfZsNJMlC(value, "value");
            this.headers.add(name, value);
            return this;
        }

        public Request build() {
            HttpUrl httpUrl = this.url;
            if (httpUrl != null) {
                return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
            }
            throw new IllegalStateException("url == null");
        }

        public Builder cacheControl(CacheControl cacheControl) {
            N.m18278jtfZsNJMlC(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", string);
        }

        public final Builder delete() {
            return delete$default(this, null, 1, null);
        }

        public Builder get() {
            return method("GET", null);
        }

        /* JADX INFO: renamed from: getBody$okhttp, reason: from getter */
        public final RequestBody getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: getHeaders$okhttp, reason: from getter */
        public final Headers.Builder getHeaders() {
            return this.headers;
        }

        /* JADX INFO: renamed from: getMethod$okhttp, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }

        /* JADX INFO: renamed from: getUrl$okhttp, reason: from getter */
        public final HttpUrl getUrl() {
            return this.url;
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder header(String name, String value) {
            N.m18278jtfZsNJMlC(name, "name");
            N.m18278jtfZsNJMlC(value, "value");
            this.headers.set(name, value);
            return this;
        }

        public Builder headers(Headers headers) {
            N.m18278jtfZsNJMlC(headers, "headers");
            this.headers = headers.newBuilder();
            return this;
        }

        public Builder method(String method, RequestBody body) {
            N.m18278jtfZsNJMlC(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (body == null) {
                if (HttpMethod.requiresRequestBody(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!HttpMethod.permitsRequestBody(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.method = method;
            this.body = body;
            return this;
        }

        public Builder patch(RequestBody body) {
            N.m18278jtfZsNJMlC(body, "body");
            return method("PATCH", body);
        }

        public Builder post(RequestBody body) {
            N.m18278jtfZsNJMlC(body, "body");
            return method("POST", body);
        }

        public Builder put(RequestBody body) {
            N.m18278jtfZsNJMlC(body, "body");
            return method("PUT", body);
        }

        public Builder removeHeader(String name) {
            N.m18278jtfZsNJMlC(name, "name");
            this.headers.removeAll(name);
            return this;
        }

        public final void setBody$okhttp(RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setHeaders$okhttp(Headers.Builder builder) {
            N.m18278jtfZsNJMlC(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMethod$okhttp(String str) {
            N.m18278jtfZsNJMlC(str, "<set-?>");
            this.method = str;
        }

        public final void setTags$okhttp(Map<Class<?>, Object> map) {
            N.m18278jtfZsNJMlC(map, "<set-?>");
            this.tags = map;
        }

        public final void setUrl$okhttp(HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        public Builder tag(Object tag) {
            return tag(Object.class, tag);
        }

        public Builder url(HttpUrl url) {
            N.m18278jtfZsNJMlC(url, "url");
            this.url = url;
            return this;
        }

        public Builder delete(RequestBody body) {
            return method("DELETE", body);
        }

        public <T> Builder tag(Class<? super T> cls, T t) {
            N.m18278jtfZsNJMlC(cls, "type");
            if (t == null) {
                this.tags.remove(cls);
                return this;
            }
            if (this.tags.isEmpty()) {
                this.tags = new LinkedHashMap();
            }
            Map<Class<?>, Object> map = this.tags;
            T tCast = cls.cast(t);
            N.m18273ixm(tCast);
            map.put(cls, tCast);
            return this;
        }

        public Builder url(String url) {
            N.m18278jtfZsNJMlC(url, "url");
            if (Mk.m18197XoBRSAaYbLdHgw(url, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = url.substring(3);
                N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                url = sb.toString();
            } else if (Mk.m18197XoBRSAaYbLdHgw(url, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String strSubstring2 = url.substring(4);
                N.m18281oBRSAaY(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring2);
                url = sb2.toString();
            }
            return url(HttpUrl.INSTANCE.get(url));
        }

        public Builder(Request request) {
            Map<Class<?>, Object> mapM19186OXoBRSAaYbL;
            N.m18278jtfZsNJMlC(request, "request");
            this.tags = new LinkedHashMap();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            if (request.getTags$okhttp().isEmpty()) {
                mapM19186OXoBRSAaYbL = new LinkedHashMap<>();
            } else {
                mapM19186OXoBRSAaYbL = V4.m19186OXoBRSAaYbL(request.getTags$okhttp());
            }
            this.tags = mapM19186OXoBRSAaYbL;
            this.headers = request.headers().newBuilder();
        }

        public Builder url(URL url) {
            N.m18278jtfZsNJMlC(url, "url");
            HttpUrl.Companion companion = HttpUrl.INSTANCE;
            String string = url.toString();
            N.m18281oBRSAaY(string, "url.toString()");
            return url(companion.get(string));
        }
    }

    public Request(HttpUrl httpUrl, String str, Headers headers, RequestBody requestBody, Map<Class<?>, ? extends Object> map) {
        N.m18278jtfZsNJMlC(httpUrl, "url");
        N.m18278jtfZsNJMlC(str, "method");
        N.m18278jtfZsNJMlC(headers, "headers");
        N.m18278jtfZsNJMlC(map, "tags");
        this.url = httpUrl;
        this.method = str;
        this.headers = headers;
        this.body = requestBody;
        this.tags = map;
    }

    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name and from getter */
    public final RequestBody getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: -deprecated_cacheControl, reason: not valid java name */
    public final CacheControl m16864deprecated_cacheControl() {
        return cacheControl();
    }

    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name and from getter */
    public final Headers getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: -deprecated_method, reason: not valid java name and from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name and from getter */
    public final HttpUrl getUrl() {
        return this.url;
    }

    public final RequestBody body() {
        return this.body;
    }

    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.INSTANCE.parse(this.headers);
        this.lazyCacheControl = cacheControl2;
        return cacheControl2;
    }

    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    public final String header(String name) {
        N.m18278jtfZsNJMlC(name, "name");
        return this.headers.get(name);
    }

    public final Headers headers() {
        return this.headers;
    }

    public final boolean isHttps() {
        return this.url.getIsHttps();
    }

    public final String method() {
        return this.method;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final Object tag() {
        return tag(Object.class);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.method);
        sb.append(", url=");
        sb.append(this.url);
        if (this.headers.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (C0239Ib c0239Ib : this.headers) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                }
                C0239Ib c0239Ib2 = c0239Ib;
                String str = (String) c0239Ib2.m17687zyhKqkFVOX();
                String str2 = (String) c0239Ib2.m17684EcrQTnpuWeUzy();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.tags.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.tags);
        }
        sb.append('}');
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final HttpUrl url() {
        return this.url;
    }

    public final List<String> headers(String name) {
        N.m18278jtfZsNJMlC(name, "name");
        return this.headers.values(name);
    }

    public final <T> T tag(Class<? extends T> type) {
        N.m18278jtfZsNJMlC(type, "type");
        return type.cast(this.tags.get(type));
    }
}
