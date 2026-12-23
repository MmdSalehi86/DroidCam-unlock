package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcaz extends zzcaw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f31231EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbty f31232RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SharedPreferences f31233ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f31234zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AtomicBoolean f31235jtfZsNJMlC = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Executor f31236qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final VersionInfoParcel f31237oBRSAaY;

    public zzcaz(Context context, zzbty zzbtyVar, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.f31231EcrQTnpuWeUzy = context.getApplicationContext();
        this.f31237oBRSAaY = versionInfoParcel;
        this.f31232RSAaYb = zzbtyVar;
        this.f31236qkFVOXoBRSAaY = executor;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static JSONObject m32057ixm(Context context, VersionInfoParcel versionInfoParcel) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) zzbkq.f30565jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
                jSONObject.put("package_name", context.getPackageName());
            }
            jSONObject.put("js", versionInfoParcel.f24340hKqkFVOX);
            jSONObject.put("mf", zzbkq.f30566qkFVOXoBRSAaY.m31482oBRSAaY());
            jSONObject.put("cl", "885195211");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", DynamiteModule.m28865ixm(context, ModuleDescriptor.MODULE_ID));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo32055EcrQTnpuWeUzy() {
        if (!((Boolean) zzbkq.f30562zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            return mo32056zyhKqkFVOX();
        }
        if (!this.f31235jtfZsNJMlC.compareAndSet(false, true)) {
            return zzhbw.m37795EcrQTnpuWeUzy();
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo32056zyhKqkFVOX = mo32056zyhKqkFVOX();
        interfaceFutureC0647g3Mo32056zyhKqkFVOX.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcay
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31230hKqkFVOX.m32058RSAaYb();
            }
        }, zzcfr.f31540puWeUzyhK);
        return interfaceFutureC0647g3Mo32056zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m32058RSAaYb() {
        this.f31235jtfZsNJMlC.set(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcaw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo32056zyhKqkFVOX() {
        synchronized (this.f31234zyhKqkFVOX) {
            try {
                if (this.f31233ixm == null) {
                    this.f31233ixm = this.f31231EcrQTnpuWeUzy.getSharedPreferences("google_ads_flags_meta", 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SharedPreferences sharedPreferences = this.f31233ixm;
        if (com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - (sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L) < ((Long) zzbkq.f30561puWeUzyhK.m31482oBRSAaY()).longValue()) {
            return zzhbw.m37807zyhKqkFVOX(null);
        }
        return zzhbw.m37808YbLdHgwGPDjtfZsN(this.f31232RSAaYb.mo31749EcrQTnpuWeUzy(m32057ixm(this.f31231EcrQTnpuWeUzy, this.f31237oBRSAaY)), new zzgta() { // from class: com.google.android.gms.internal.ads.zzcax
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                this.f31229zyhKqkFVOX.m32059oBRSAaY((JSONObject) obj);
                return null;
            }
        }, ((Boolean) zzbkq.f30559qkFVOXoB.m31482oBRSAaY()).booleanValue() ? this.f31236qkFVOXoBRSAaY : zzcfr.f31540puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Void m32059oBRSAaY(JSONObject jSONObject) {
        zzbih zzbihVar = zzbiq.f30016zyhKqkFVOX;
        com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
        Context context = this.f31231EcrQTnpuWeUzy;
        SharedPreferences sharedPreferencesM31370EcrQTnpuWeUzy = zzbij.m31370EcrQTnpuWeUzy(context);
        if (sharedPreferencesM31370EcrQTnpuWeUzy == null) {
            return null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesM31370EcrQTnpuWeUzy.edit();
        Objects.requireNonNull(com.google.android.gms.ads.internal.client.zzba.m26566EcrQTnpuWeUzy());
        int i = zzbkg.f30483zyhKqkFVOX;
        com.google.android.gms.ads.internal.client.zzba.m26566EcrQTnpuWeUzy().m31365RSAaYb(editorEdit, 1, jSONObject);
        if ((((Boolean) zzbkq.f30558RSAaYbLdHgwGP.m31482oBRSAaY()).booleanValue() || ((Boolean) zzbkq.f30556EcrQTnpuWeU.m31482oBRSAaY()).booleanValue()) && !ClientLibraryUtils.m28734zyhKqkFVOX()) {
            com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
            editorEdit.apply();
        } else {
            com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
            editorEdit.commit();
        }
        if (((Boolean) zzbkq.f30567oBRSAaY.m31482oBRSAaY()).booleanValue() && !TextUtils.equals(context.getPackageName(), "com.google.android.gms")) {
            com.google.android.gms.ads.internal.client.zzba.m26569zyhKqkFVOX();
            SharedPreferences sharedPreferencesM31371zyhKqkFVOX = zzbij.m31371zyhKqkFVOX(context);
            if (sharedPreferencesM31371zyhKqkFVOX != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferencesM31371zyhKqkFVOX.edit();
                com.google.android.gms.ads.internal.client.zzba.m26566EcrQTnpuWeUzy();
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith("adapter:")) {
                        try {
                            jSONObject2.put(next, jSONObject.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
                editorEdit2.putString("flag_configuration", jSONObject2.toString());
                editorEdit2.apply();
            }
        }
        SharedPreferences sharedPreferences = this.f31233ixm;
        if (sharedPreferences == null) {
            return null;
        }
        sharedPreferences.edit().putLong("js_last_update", com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()).apply();
        return null;
    }
}
