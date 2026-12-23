package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerz extends zzbxd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzcfw f38170VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final JSONObject f38171RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbxb f38172EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long f38173LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f38174jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f38175hKqkFVOX;

    public zzerz(String str, zzbxb zzbxbVar, zzcfw zzcfwVar, long j) {
        JSONObject jSONObject = new JSONObject();
        this.f38171RSAaY = jSONObject;
        this.f38174jtfZsNJMlC = false;
        this.f38170VOXoBRSAa = zzcfwVar;
        this.f38175hKqkFVOX = str;
        this.f38172EcrQTnpuWeUz = zzbxbVar;
        this.f38173LdHgwGPDjtfZsNJM = j;
        try {
            jSONObject.put("adapter_version", zzbxbVar.mo31936RSAaYb().toString());
            jSONObject.put("sdk_version", zzbxbVar.mo31946oBRSAaY().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static synchronized void m35106hKqkFVOXoBRS(String str, zzcfw zzcfwVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", str);
                jSONObject.put("signal_error", "Adapter failed to instantiate");
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30133npuWeUzy)).booleanValue()) {
                    jSONObject.put("signal_error_code", 1);
                }
                zzcfwVar.m32324EcrQTnpuWeUzy(jSONObject);
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzc() {
        m35108gwGPDjtfZsNJMl("Signal collection timeout.", 3);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m35107EcrQTnpuWeUzy() {
        if (this.f38174jtfZsNJMlC) {
            return;
        }
        try {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30133npuWeUzy)).booleanValue()) {
                this.f38171RSAaY.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f38170VOXoBRSAa.m32324EcrQTnpuWeUzy(this.f38171RSAaY);
        this.f38174jtfZsNJMlC = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbxe
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final synchronized void mo31953sNJMlCixm(String str) {
        if (this.f38174jtfZsNJMlC) {
            return;
        }
        if (str == null) {
            mo31955ixm("Adapter returned null signals");
            return;
        }
        try {
            JSONObject jSONObject = this.f38171RSAaY;
            jSONObject.put(xBrkh.PPkybeBu, str);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30192RSAaYbLdHgw)).booleanValue()) {
                jSONObject.put("latency", com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - this.f38173LdHgwGPDjtfZsNJM);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30133npuWeUzy)).booleanValue()) {
                jSONObject.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f38170VOXoBRSAa.m32324EcrQTnpuWeUzy(this.f38171RSAaY);
        this.f38174jtfZsNJMlC = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbxe
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final synchronized void mo31955ixm(String str) {
        m35108gwGPDjtfZsNJMl(str, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzbxe
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final synchronized void mo31954AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        m35108gwGPDjtfZsNJMl(zzeVar.f24037EcrQTnpuWeUz, 2);
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final synchronized void m35108gwGPDjtfZsNJMl(String str, int i) {
        try {
            if (this.f38174jtfZsNJMlC) {
                return;
            }
            try {
                JSONObject jSONObject = this.f38171RSAaY;
                jSONObject.put("signal_error", str);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30192RSAaYbLdHgw)).booleanValue()) {
                    jSONObject.put("latency", com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - this.f38173LdHgwGPDjtfZsNJM);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30133npuWeUzy)).booleanValue()) {
                    jSONObject.put("signal_error_code", i);
                }
            } catch (JSONException unused) {
            }
            this.f38170VOXoBRSAa.m32324EcrQTnpuWeUzy(this.f38171RSAaY);
            this.f38174jtfZsNJMlC = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
