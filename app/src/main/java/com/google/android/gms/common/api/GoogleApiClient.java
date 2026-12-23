package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.api.internal.zak;
import com.google.android.gms.common.api.internal.zat;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class GoogleApiClient {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Set f25213zyhKqkFVOX = Collections.newSetFromMap(new WeakHashMap());

    @Deprecated
    public static final class Builder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f25216RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final Context f25219lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public OnConnectionFailedListener f25221qkFVOXoB;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Account f25224zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public LifecycleActivity f25225YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Looper f25226zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public String f25227jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String f25228qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public View f25231oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Set f25214EcrQTnpuWeUzy = new HashSet();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Set f25222ixm = new HashSet();

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Map f25223puWeUzyhK = new ArrayMap();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final Map f25217fZsNJMl = new ArrayMap();

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f25215DjtfZs = -1;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public GoogleApiAvailability f25220RSAaYbLdHgwGP = GoogleApiAvailability.m27830zyhKqkFVOX();

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Api.AbstractClientBuilder f25218EcrQTnpuWeU = com.google.android.gms.signin.zad.f48942ixm;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final ArrayList f25230zyhKqkFVOX = new ArrayList();

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final ArrayList f25229OXoBRSAaYbL = new ArrayList();

        public Builder(Context context) {
            this.f25219lCixm = context;
            this.f25226zyhKq = context.getMainLooper();
            this.f25227jtfZsNJMlC = context.getPackageName();
            this.f25228qkFVOXoBRSAaY = context.getClass().getName();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m27966EcrQTnpuWeUzy(ConnectionCallbacks connectionCallbacks) {
            Preconditions.m28489zyhKq(connectionCallbacks, "Listener must not be null");
            this.f25230zyhKqkFVOX.add(connectionCallbacks);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public GoogleApiClient m27967RSAaYb() {
            Preconditions.m28476EcrQTnpuWeUzy(!this.f25217fZsNJMl.isEmpty(), "must call addApi() to add at least one API");
            ClientSettings clientSettingsM27970oBRSAaY = m27970oBRSAaY();
            Map mapM28437fZsNJMl = clientSettingsM27970oBRSAaY.m28437fZsNJMl();
            ArrayMap arrayMap = new ArrayMap();
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayList arrayList = new ArrayList();
            Api api = null;
            boolean z = false;
            for (Api api2 : this.f25217fZsNJMl.keySet()) {
                Object obj = this.f25217fZsNJMl.get(api2);
                boolean z2 = mapM28437fZsNJMl.get(api2) != null;
                arrayMap.put(api2, Boolean.valueOf(z2));
                zat zatVar = new zat(api2, z2);
                arrayList.add(zatVar);
                Api.AbstractClientBuilder abstractClientBuilder = (Api.AbstractClientBuilder) Preconditions.m28484qkFVOXoB(api2.m27884zyhKqkFVOX());
                Api.Client clientMo27886ixm = abstractClientBuilder.mo27886ixm(this.f25219lCixm, this.f25226zyhKq, clientSettingsM27970oBRSAaY, obj, zatVar, zatVar);
                arrayMap2.put(api2.m27881EcrQTnpuWeUzy(), clientMo27886ixm);
                if (abstractClientBuilder.m27889EcrQTnpuWeUzy() == 1) {
                    z = obj != null;
                }
                if (clientMo27886ixm.mo27891EcrQTnpuWeUzy()) {
                    if (api != null) {
                        throw new IllegalStateException(api2.m27882RSAaYb() + " cannot be used with " + api.m27882RSAaYb());
                    }
                    api = api2;
                }
            }
            if (api != null) {
                if (z) {
                    throw new IllegalStateException("With using " + api.m27882RSAaYb() + ", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                }
                Preconditions.m28482DjtfZsNJMl(this.f25224zyhKqkFVOX == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", api.m27882RSAaYb());
                Preconditions.m28482DjtfZsNJMl(this.f25214EcrQTnpuWeUzy.equals(this.f25222ixm), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", api.m27882RSAaYb());
            }
            zabe zabeVar = new zabe(this.f25219lCixm, new ReentrantLock(), this.f25226zyhKq, clientSettingsM27970oBRSAaY, this.f25220RSAaYbLdHgwGP, this.f25218EcrQTnpuWeU, arrayMap, this.f25230zyhKqkFVOX, this.f25229OXoBRSAaYbL, arrayMap2, this.f25215DjtfZs, zabe.m28195RSAaYbLdHgwGP(arrayMap2.values(), true), arrayList);
            synchronized (GoogleApiClient.f25213zyhKqkFVOX) {
                GoogleApiClient.f25213zyhKqkFVOX.add(zabeVar);
            }
            if (this.f25215DjtfZs >= 0) {
                zak.m28302lCixm(this.f25225YbLdHgwGPDjtfZsN).m28304fZsNJMl(this.f25215DjtfZs, zabeVar, this.f25221qkFVOXoB);
            }
            return zabeVar;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m27968ixm(OnConnectionFailedListener onConnectionFailedListener) {
            Preconditions.m28489zyhKq(onConnectionFailedListener, "Listener must not be null");
            this.f25229OXoBRSAaYbL.add(onConnectionFailedListener);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m27969zyhKqkFVOX(Api api) {
            Preconditions.m28489zyhKq(api, "Api must not be null");
            this.f25217fZsNJMl.put(api, null);
            List listM27890zyhKqkFVOX = ((Api.BaseClientBuilder) Preconditions.m28489zyhKq(api.m27883ixm(), "Base client builder must not be null")).m27890zyhKqkFVOX(null);
            this.f25222ixm.addAll(listM27890zyhKqkFVOX);
            this.f25214EcrQTnpuWeUzy.addAll(listM27890zyhKqkFVOX);
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ClientSettings m27970oBRSAaY() {
            SignInOptions signInOptions = SignInOptions.f48915EcrQTnpuWeU;
            Map map = this.f25217fZsNJMl;
            Api api = com.google.android.gms.signin.zad.f48946qkFVOXoBRSAaY;
            if (map.containsKey(api)) {
                signInOptions = (SignInOptions) this.f25217fZsNJMl.get(api);
            }
            return new ClientSettings(this.f25224zyhKqkFVOX, this.f25214EcrQTnpuWeUzy, this.f25223puWeUzyhK, this.f25216RSAaYb, this.f25231oBRSAaY, this.f25227jtfZsNJMlC, this.f25228qkFVOXoBRSAaY, signInOptions, false);
        }
    }

    @Deprecated
    public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
    }

    @Deprecated
    public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo27957DjtfZs(zada zadaVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void mo27958RSAaYb();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public abstract void mo27959fZsNJMl(OnConnectionFailedListener onConnectionFailedListener);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract void mo27960lCixm(OnConnectionFailedListener onConnectionFailedListener);

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Looper mo27961puWeUzyhK() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo27962YbLdHgwGPDjtfZsN(zada zadaVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract void mo27963jtfZsNJMlC(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public BaseImplementation.ApiMethodImpl mo27964qkFVOXoBRSAaY(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract void mo27965oBRSAaY();
}
