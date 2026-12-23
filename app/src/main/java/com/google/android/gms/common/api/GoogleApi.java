package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f25197EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Api.ApiOptions f25198RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final GoogleApiManager f25199fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final StatusExceptionMapper f25200lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Api f25201ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final GoogleApiClient f25202puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f25203zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Looper f25204jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f25205qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ApiKey f25206oBRSAaY;

    public static class Settings {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Settings f25207ixm = new Builder().m27953zyhKqkFVOX();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Looper f25208EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final StatusExceptionMapper f25209zyhKqkFVOX;

        public static class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public Looper f25210EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public StatusExceptionMapper f25211zyhKqkFVOX;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public Builder m27952EcrQTnpuWeUzy(StatusExceptionMapper statusExceptionMapper) {
                Preconditions.m28489zyhKq(statusExceptionMapper, "StatusExceptionMapper must not be null.");
                this.f25211zyhKqkFVOX = statusExceptionMapper;
                return this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Settings m27953zyhKqkFVOX() {
                if (this.f25211zyhKqkFVOX == null) {
                    this.f25211zyhKqkFVOX = new ApiExceptionMapper();
                }
                if (this.f25210EcrQTnpuWeUzy == null) {
                    this.f25210EcrQTnpuWeUzy = Looper.getMainLooper();
                }
                return new Settings(this.f25211zyhKqkFVOX, this.f25210EcrQTnpuWeUzy);
            }
        }

        public Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.f25209zyhKqkFVOX = statusExceptionMapper;
            this.f25208EcrQTnpuWeUzy = looper;
        }
    }

    public GoogleApi(Context context, Activity activity, Api api, Api.ApiOptions apiOptions, Settings settings) {
        Preconditions.m28489zyhKq(context, "Null context is not permitted.");
        Preconditions.m28489zyhKq(api, "Api must not be null.");
        Preconditions.m28489zyhKq(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) Preconditions.m28489zyhKq(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f25203zyhKqkFVOX = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : m27941lCixm(context);
        this.f25197EcrQTnpuWeUzy = attributionTag;
        this.f25201ixm = api;
        this.f25198RSAaYb = apiOptions;
        this.f25204jtfZsNJMlC = settings.f25208EcrQTnpuWeUzy;
        ApiKey apiKeyM27993zyhKqkFVOX = ApiKey.m27993zyhKqkFVOX(api, apiOptions, attributionTag);
        this.f25206oBRSAaY = apiKeyM27993zyhKqkFVOX;
        this.f25202puWeUzyhK = new zabv(this);
        GoogleApiManager googleApiManagerM28030ixm = GoogleApiManager.m28030ixm(context2);
        this.f25199fZsNJMl = googleApiManagerM28030ixm;
        this.f25205qkFVOXoBRSAaY = googleApiManagerM28030ixm.m28051YbLdHgwGPDjtfZsN();
        this.f25200lCixm = settings.f25209zyhKqkFVOX;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            zaae.m28141fZsNJMl(activity, googleApiManagerM28030ixm, apiKeyM27993zyhKqkFVOX);
        }
        googleApiManagerM28030ixm.m28046ZsNJMlCixm(this);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ClientSettings.Builder m27936EcrQTnpuWeUzy() {
        Account accountM27887OXoBRSAa;
        GoogleSignInAccount googleSignInAccountM27888ZsNJMlCixm;
        GoogleSignInAccount googleSignInAccountM27888ZsNJMlCixm2;
        ClientSettings.Builder builder = new ClientSettings.Builder();
        Api.ApiOptions apiOptions = this.f25198RSAaYb;
        if (!(apiOptions instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountM27888ZsNJMlCixm2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions).m27888ZsNJMlCixm()) == null) {
            Api.ApiOptions apiOptions2 = this.f25198RSAaYb;
            accountM27887OXoBRSAa = apiOptions2 instanceof Api.ApiOptions.HasAccountOptions ? ((Api.ApiOptions.HasAccountOptions) apiOptions2).m27887OXoBRSAa() : null;
        } else {
            accountM27887OXoBRSAa = googleSignInAccountM27888ZsNJMlCixm2.m27788OXoBRSAa();
        }
        builder.m28446RSAaYb(accountM27887OXoBRSAa);
        Api.ApiOptions apiOptions3 = this.f25198RSAaYb;
        Set setM27793oBRSAaYbLdHgwGPD = (!(apiOptions3 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccountM27888ZsNJMlCixm = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions3).m27888ZsNJMlCixm()) == null) ? Collections.EMPTY_SET : googleSignInAccountM27888ZsNJMlCixm.m27793oBRSAaYbLdHgwGPD();
        builder.m28447ixm(setM27793oBRSAaYbLdHgwGPD);
        builder.m28449oBRSAaY(this.f25203zyhKqkFVOX.getClass().getName());
        builder.m28445EcrQTnpuWeUzy(this.f25203zyhKqkFVOX.getPackageName());
        return builder;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Looper m27937DjtfZs() {
        return this.f25204jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Task m27938RSAaYb(TaskApiCall taskApiCall) {
        return m27950zyhKqkFVOX(0, taskApiCall);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ApiKey m27939fZsNJMl() {
        return this.f25206oBRSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final BaseImplementation.ApiMethodImpl m27940EcrQTnpuWeU(int i, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        apiMethodImpl.m28017zyhKq();
        this.f25199fZsNJMl.m28044RSAaY(this, i, apiMethodImpl);
        return apiMethodImpl;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String m27941lCixm(Context context) {
        return null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zact m27942RSAaYbLdHgwGP(Context context, Handler handler) {
        return new zact(context, handler, m27936EcrQTnpuWeUzy().m28448zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m27943qkFVOXoB() {
        return this.f25205qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Task m27944ixm(TaskApiCall taskApiCall) {
        return m27950zyhKqkFVOX(2, taskApiCall);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public BaseImplementation.ApiMethodImpl m27945puWeUzyhK(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        m27940EcrQTnpuWeU(1, apiMethodImpl);
        return apiMethodImpl;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public String m27946YbLdHgwGPDjtfZsN() {
        return this.f25197EcrQTnpuWeUzy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Api.Client m27947zyhKq(Looper looper, zabq zabqVar) {
        ClientSettings clientSettingsM28448zyhKqkFVOX = m27936EcrQTnpuWeUzy().m28448zyhKqkFVOX();
        Api.Client clientMo27886ixm = ((Api.AbstractClientBuilder) Preconditions.m28484qkFVOXoB(this.f25201ixm.m27884zyhKqkFVOX())).mo27886ixm(this.f25203zyhKqkFVOX, looper, clientSettingsM28448zyhKqkFVOX, this.f25198RSAaYb, zabqVar, zabqVar);
        String strM27946YbLdHgwGPDjtfZsN = m27946YbLdHgwGPDjtfZsN();
        if (strM27946YbLdHgwGPDjtfZsN != null && (clientMo27886ixm instanceof BaseGmsClient)) {
            ((BaseGmsClient) clientMo27886ixm).m28402x6428a58a(strM27946YbLdHgwGPDjtfZsN);
        }
        if (strM27946YbLdHgwGPDjtfZsN != null && (clientMo27886ixm instanceof NonGmsServiceBrokerClient)) {
            ((NonGmsServiceBrokerClient) clientMo27886ixm).m28074sNJMlCixm(strM27946YbLdHgwGPDjtfZsN);
        }
        return clientMo27886ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Task m27948jtfZsNJMlC(ListenerHolder.ListenerKey listenerKey) {
        return m27949qkFVOXoBRSAaY(listenerKey, 0);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Task m27949qkFVOXoBRSAaY(ListenerHolder.ListenerKey listenerKey, int i) {
        Preconditions.m28489zyhKq(listenerKey, "Listener key cannot be null.");
        return this.f25199fZsNJMl.m28047sNJMlCixm(this, listenerKey, i);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Task m27950zyhKqkFVOX(int i, TaskApiCall taskApiCall) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f25199fZsNJMl.m28052LdHgwGPDjtfZsNJM(this, i, taskApiCall, taskCompletionSource, this.f25200lCixm);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Task m27951oBRSAaY(RegistrationMethods registrationMethods) {
        Preconditions.m28484qkFVOXoB(registrationMethods);
        Preconditions.m28489zyhKq(registrationMethods.f25325zyhKqkFVOX.m28077EcrQTnpuWeUzy(), "Listener has already been released.");
        Preconditions.m28489zyhKq(registrationMethods.f25323EcrQTnpuWeUzy.m28108zyhKqkFVOX(), "Listener has already been released.");
        return this.f25199fZsNJMl.m28053xm(this, registrationMethods.f25325zyhKqkFVOX, registrationMethods.f25323EcrQTnpuWeUzy, registrationMethods.f25324ixm);
    }

    public GoogleApi(Context context, Api api, Api.ApiOptions apiOptions, Settings settings) {
        this(context, null, api, apiOptions, settings);
    }

    public GoogleApi(Context context, Api api, Api.ApiOptions apiOptions, StatusExceptionMapper statusExceptionMapper) {
        Settings.Builder builder = new Settings.Builder();
        builder.m27952EcrQTnpuWeUzy(statusExceptionMapper);
        this(context, api, apiOptions, builder.m27953zyhKqkFVOX());
    }
}
