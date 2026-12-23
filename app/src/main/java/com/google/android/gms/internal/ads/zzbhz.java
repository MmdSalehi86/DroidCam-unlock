package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhz implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f29465hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public SharedPreferences f29464EcrQTnpuWeUz = null;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public JSONObject f29463VOXoBRSAa = new JSONObject();

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            m31342qkFVOXoBRSAaY(sharedPreferences);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m31337EcrQTnpuWeUzy(String str, String str2) {
        return !str.startsWith("adapter:") ? str2 : this.f29463VOXoBRSAa.optString(str, str2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m31338RSAaYb(String str, int i) {
        return !str.startsWith("adapter:") ? i : this.f29463VOXoBRSAa.optInt(str, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m31339ixm(String str, long j) {
        return !str.startsWith("adapter:") ? j : this.f29463VOXoBRSAa.optLong(str, j);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31340zyhKqkFVOX(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (this.f29465hKqkFVOX) {
            try {
                if (this.f29464EcrQTnpuWeUz != null) {
                    return;
                }
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
                SharedPreferences sharedPreferencesM31371zyhKqkFVOX = zzbij.m31371zyhKqkFVOX(context);
                this.f29464EcrQTnpuWeUz = sharedPreferencesM31371zyhKqkFVOX;
                m31342qkFVOXoBRSAaY(sharedPreferencesM31371zyhKqkFVOX);
                if (!((Boolean) zzbkq.f30552EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue() && (sharedPreferences = this.f29464EcrQTnpuWeUz) != null) {
                    sharedPreferences.registerOnSharedPreferenceChangeListener(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m31341jtfZsNJMlC(String str, boolean z) {
        return !str.startsWith("adapter:") ? z : this.f29463VOXoBRSAa.optBoolean(str, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m31342qkFVOXoBRSAaY(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.f29463VOXoBRSAa = new JSONObject((String) zzbis.m31387zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbhy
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
    public final float m31343oBRSAaY(String str, float f) {
        return !str.startsWith("adapter:") ? f : (float) this.f29463VOXoBRSAa.optDouble(str, f);
    }
}
