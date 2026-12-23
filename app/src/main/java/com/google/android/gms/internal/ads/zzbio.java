package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.common.wrappers.Wrappers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbio implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Context f29482zyhKqkFVO;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f29487hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ConditionVariable f29484EcrQTnpuWeUz = new ConditionVariable();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile boolean f29480VOXoBRSAa = false;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public volatile boolean f29481RSAaY = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public SharedPreferences f29485LdHgwGPDjtfZsNJM = null;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Bundle f29486jtfZsNJMlC = new Bundle();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public JSONObject f29478lCixm = new JSONObject();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f29483ZsNJMlCixm = false;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f29479EcrQTnpuWeU = false;

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            m31381qkFVOXoBRSAaY(sharedPreferences);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31376EcrQTnpuWeUzy() {
        return this.f29483ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object m31377RSAaYb(final zzbih zzbihVar) {
        if (!this.f29484EcrQTnpuWeUz.block(5000L)) {
            synchronized (this.f29487hKqkFVOX) {
                try {
                    if (!this.f29481RSAaY) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!this.f29480VOXoBRSAa || this.f29485LdHgwGPDjtfZsNJM == null || this.f29479EcrQTnpuWeU) {
            synchronized (this.f29487hKqkFVOX) {
                if (this.f29480VOXoBRSAa && this.f29485LdHgwGPDjtfZsNJM != null && !this.f29479EcrQTnpuWeU) {
                }
                return zzbihVar.m31361jtfZsNJMlC();
            }
        }
        if (zzbihVar.m31360qkFVOXoB() != 2) {
            return (zzbihVar.m31360qkFVOXoB() == 1 && this.f29478lCixm.has(zzbihVar.m31363oBRSAaY())) ? zzbihVar.mo31353ixm(this.f29478lCixm) : zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbin
                @Override // com.google.android.gms.internal.ads.zzgub
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                    return this.f29477hKqkFVOX.m31380jtfZsNJMlC(zzbihVar);
                }
            });
        }
        Bundle bundle = this.f29486jtfZsNJMlC;
        return bundle == null ? zzbihVar.m31361jtfZsNJMlC() : zzbihVar.mo31354zyhKqkFVOX(bundle);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m31378ixm() {
        return this.f29479EcrQTnpuWeU;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ae A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0123 A[Catch: all -> 0x000f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:13:0x0012, B:15:0x0017, B:16:0x0019, B:18:0x002b, B:19:0x002f, B:20:0x0031, B:47:0x00a4, B:48:0x00a8, B:49:0x00ab, B:58:0x00db, B:72:0x0123, B:85:0x0168, B:86:0x016f, B:88:0x0171, B:89:0x0178, B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:101:0x0009, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0128 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0135 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x015a A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31379zyhKqkFVOX(Context context) {
        Context applicationContext;
        final SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        ConditionVariable conditionVariable;
        zzbka zzbkaVar;
        if (this.f29480VOXoBRSAa) {
            return;
        }
        synchronized (this.f29487hKqkFVOX) {
            try {
                if (this.f29480VOXoBRSAa) {
                    return;
                }
                if (!this.f29481RSAaY) {
                    this.f29481RSAaY = true;
                }
                this.f29483ZsNJMlCixm = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f29482zyhKqkFVO = context;
                try {
                    this.f29486jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28791ixm(this.f29482zyhKqkFVO.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                }
                try {
                    Context context2 = this.f29482zyhKqkFVO;
                    SharedPreferences sharedPreferencesM31370EcrQTnpuWeUzy = null;
                    if (context2 == null) {
                        context2 = null;
                    } else {
                        try {
                            applicationContext = context2.createPackageContext("com.google.android.gms", 0);
                        } catch (PackageManager.NameNotFoundException unused2) {
                            applicationContext = null;
                        }
                        if (applicationContext != null || (applicationContext = context2.getApplicationContext()) != null) {
                            context2 = applicationContext;
                        }
                    }
                    if (context2 != null) {
                        com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                        sharedPreferencesM31370EcrQTnpuWeUzy = zzbij.m31370EcrQTnpuWeUzy(context2);
                    }
                    if (sharedPreferencesM31370EcrQTnpuWeUzy != null) {
                        zzbli.m31486ixm(new zzbik(this, sharedPreferencesM31370EcrQTnpuWeUzy));
                    }
                    if (!this.f29483ZsNJMlCixm) {
                        zzbka zzbkaVar2 = zzbki.f30491RSAaYb;
                        if (((Long) zzbkaVar2.m31482oBRSAaY()).longValue() > 0 && zzbib.m31345RSAaYb(this.f29482zyhKqkFVO) >= ((Long) zzbkaVar2.m31482oBRSAaY()).longValue()) {
                            this.f29479EcrQTnpuWeU = true;
                            this.f29480VOXoBRSAa = true;
                            this.f29481RSAaY = false;
                            conditionVariable = this.f29484EcrQTnpuWeUz;
                        } else if (this.f29483ZsNJMlCixm) {
                            Context context3 = this.f29482zyhKqkFVO;
                            if (!((Boolean) zzbkq.f30563YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                                if (((Boolean) zzbkq.f30553DjtfZs.m31482oBRSAaY()).booleanValue()) {
                                    if (new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                        @Override // com.google.android.gms.internal.ads.zzgub
                                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                        public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                                            return sharedPreferences.getString("app_settings_json", JsonUtils.EMPTY_JSON);
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                    this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                    if (!this.f29483ZsNJMlCixm) {
                                        com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                    }
                                    if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                    this.f29480VOXoBRSAa = true;
                                    this.f29481RSAaY = false;
                                    this.f29484EcrQTnpuWeUz.open();
                                    return;
                                }
                                this.f29481RSAaY = false;
                                conditionVariable = this.f29484EcrQTnpuWeUz;
                            }
                            context2 = this.f29482zyhKqkFVO;
                            if (context2 == null) {
                                com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                if (!this.f29483ZsNJMlCixm) {
                                    com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                }
                                if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                this.f29480VOXoBRSAa = true;
                                this.f29481RSAaY = false;
                                this.f29484EcrQTnpuWeUz.open();
                                return;
                            }
                            this.f29481RSAaY = false;
                            conditionVariable = this.f29484EcrQTnpuWeUz;
                        } else {
                            zzbkaVar = zzbki.f30497jtfZsNJMlC;
                            if (((Long) zzbkaVar.m31482oBRSAaY()).longValue() > 0 || zzbib.m31346ixm(this.f29482zyhKqkFVO) < ((Long) zzbkaVar.m31482oBRSAaY()).longValue()) {
                                Context context4 = this.f29482zyhKqkFVO;
                                if (!((Boolean) zzbkq.f30563YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                                    if (((Boolean) zzbkq.f30553DjtfZs.m31482oBRSAaY()).booleanValue() && (sharedPreferences = context4.getSharedPreferences(AppLovinMediationProvider.ADMOB, 0)) != null) {
                                        try {
                                            if (new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                                @Override // com.google.android.gms.internal.ads.zzgub
                                                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                                public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                                                    return sharedPreferences.getString("app_settings_json", JsonUtils.EMPTY_JSON);
                                                }
                                            })).optBoolean("local_flags_enabled")) {
                                            }
                                        } catch (JSONException unused3) {
                                        }
                                    }
                                    if (context2 == null) {
                                        com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                        this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                        if (!this.f29483ZsNJMlCixm && ((Boolean) zzbkq.f30567oBRSAaY.m31482oBRSAaY()).booleanValue()) {
                                            com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                        }
                                        if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue() && (sharedPreferences2 = this.f29485LdHgwGPDjtfZsNJM) != null) {
                                            sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                        }
                                        m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                        this.f29480VOXoBRSAa = true;
                                        this.f29481RSAaY = false;
                                        this.f29484EcrQTnpuWeUz.open();
                                        return;
                                    }
                                    this.f29481RSAaY = false;
                                    conditionVariable = this.f29484EcrQTnpuWeUz;
                                }
                                context2 = this.f29482zyhKqkFVO;
                                if (context2 == null) {
                                    com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                    this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                    if (!this.f29483ZsNJMlCixm) {
                                        com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                    }
                                    if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                    this.f29480VOXoBRSAa = true;
                                    this.f29481RSAaY = false;
                                    this.f29484EcrQTnpuWeUz.open();
                                    return;
                                }
                                this.f29481RSAaY = false;
                                conditionVariable = this.f29484EcrQTnpuWeUz;
                            } else {
                                this.f29479EcrQTnpuWeU = true;
                                this.f29480VOXoBRSAa = true;
                                this.f29481RSAaY = false;
                                conditionVariable = this.f29484EcrQTnpuWeUz;
                            }
                        }
                    } else if (this.f29483ZsNJMlCixm) {
                        zzbkaVar = zzbki.f30497jtfZsNJMlC;
                        if (((Long) zzbkaVar.m31482oBRSAaY()).longValue() > 0) {
                            Context context5 = this.f29482zyhKqkFVO;
                            if (!((Boolean) zzbkq.f30563YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                                if (((Boolean) zzbkq.f30553DjtfZs.m31482oBRSAaY()).booleanValue()) {
                                    if (new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                        @Override // com.google.android.gms.internal.ads.zzgub
                                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                        public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                                            return sharedPreferences.getString("app_settings_json", JsonUtils.EMPTY_JSON);
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                    this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                    if (!this.f29483ZsNJMlCixm) {
                                        com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                    }
                                    if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                    this.f29480VOXoBRSAa = true;
                                    this.f29481RSAaY = false;
                                    this.f29484EcrQTnpuWeUz.open();
                                    return;
                                }
                                this.f29481RSAaY = false;
                                conditionVariable = this.f29484EcrQTnpuWeUz;
                            }
                            context2 = this.f29482zyhKqkFVO;
                            if (context2 == null) {
                                com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                if (!this.f29483ZsNJMlCixm) {
                                    com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                }
                                if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                this.f29480VOXoBRSAa = true;
                                this.f29481RSAaY = false;
                                this.f29484EcrQTnpuWeUz.open();
                                return;
                            }
                            this.f29481RSAaY = false;
                            conditionVariable = this.f29484EcrQTnpuWeUz;
                        } else {
                            Context context6 = this.f29482zyhKqkFVO;
                            if (!((Boolean) zzbkq.f30563YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                                if (((Boolean) zzbkq.f30553DjtfZs.m31482oBRSAaY()).booleanValue()) {
                                    if (new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                        @Override // com.google.android.gms.internal.ads.zzgub
                                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                        public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                                            return sharedPreferences.getString("app_settings_json", JsonUtils.EMPTY_JSON);
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                    this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                    if (!this.f29483ZsNJMlCixm) {
                                        com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                    }
                                    if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                    this.f29480VOXoBRSAa = true;
                                    this.f29481RSAaY = false;
                                    this.f29484EcrQTnpuWeUz.open();
                                    return;
                                }
                                this.f29481RSAaY = false;
                                conditionVariable = this.f29484EcrQTnpuWeUz;
                            }
                            context2 = this.f29482zyhKqkFVO;
                            if (context2 == null) {
                                com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                if (!this.f29483ZsNJMlCixm) {
                                    com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                }
                                if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                this.f29480VOXoBRSAa = true;
                                this.f29481RSAaY = false;
                                this.f29484EcrQTnpuWeUz.open();
                                return;
                            }
                            this.f29481RSAaY = false;
                            conditionVariable = this.f29484EcrQTnpuWeUz;
                        }
                    } else {
                        Context context7 = this.f29482zyhKqkFVO;
                        if (!((Boolean) zzbkq.f30563YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                            if (((Boolean) zzbkq.f30553DjtfZs.m31482oBRSAaY()).booleanValue()) {
                                if (new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                    @Override // com.google.android.gms.internal.ads.zzgub
                                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                                    public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                                        return sharedPreferences.getString("app_settings_json", JsonUtils.EMPTY_JSON);
                                    }
                                })).optBoolean("local_flags_enabled")) {
                                }
                            }
                            if (context2 == null) {
                                com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                                this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                                if (!this.f29483ZsNJMlCixm) {
                                    com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                                }
                                if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                                this.f29480VOXoBRSAa = true;
                                this.f29481RSAaY = false;
                                this.f29484EcrQTnpuWeUz.open();
                                return;
                            }
                            this.f29481RSAaY = false;
                            conditionVariable = this.f29484EcrQTnpuWeUz;
                        }
                        context2 = this.f29482zyhKqkFVO;
                        if (context2 == null) {
                            com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                            this.f29485LdHgwGPDjtfZsNJM = zzbij.m31370EcrQTnpuWeUzy(context2);
                            if (!this.f29483ZsNJMlCixm) {
                                com.google.android.gms.ads.internal.client.zzba.m26567RSAaYb().m31340zyhKqkFVOX(this.f29482zyhKqkFVO);
                            }
                            if (!((Boolean) zzbkq.f30560ixm.m31482oBRSAaY()).booleanValue()) {
                                sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                            }
                            m31381qkFVOXoBRSAaY(this.f29485LdHgwGPDjtfZsNJM);
                            this.f29480VOXoBRSAa = true;
                            this.f29481RSAaY = false;
                            this.f29484EcrQTnpuWeUz.open();
                            return;
                        }
                        this.f29481RSAaY = false;
                        conditionVariable = this.f29484EcrQTnpuWeUz;
                    }
                    conditionVariable.open();
                } catch (Throwable th) {
                    this.f29481RSAaY = false;
                    this.f29484EcrQTnpuWeUz.open();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ Object m31380jtfZsNJMlC(zzbih zzbihVar) {
        return zzbihVar.mo31352RSAaYb(this.f29485LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m31381qkFVOXoBRSAaY(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.f29478lCixm = new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbil
                    @Override // com.google.android.gms.internal.ads.zzgub
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                        return sharedPreferences.getString("flag_configuration", JsonUtils.EMPTY_JSON);
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m31382oBRSAaY(zzbih zzbihVar) {
        return (this.f29480VOXoBRSAa || this.f29481RSAaY) ? m31377RSAaYb(zzbihVar) : zzbihVar.m31361jtfZsNJMlC();
    }
}
