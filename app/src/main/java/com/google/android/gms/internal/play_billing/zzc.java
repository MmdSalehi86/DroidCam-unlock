package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.android.billingclient.api.EcrQTnpuWeUzy;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.ixm;
import com.android.billingclient.api.jtfZsNJMlC;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int f46978zyhKqkFVOX = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m43988EcrQTnpuWeUzy(Bundle bundle, String str) {
        if (bundle == null) {
            m43995qkFVOXoB(str, "Unexpected null bundle received!");
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            m43989DjtfZs(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        m43995qkFVOXoB(str, "Unexpected type for bundle response code: ".concat(obj.getClass().getName()));
        return 6;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m43989DjtfZs(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            if (str2.isEmpty()) {
                Log.v(str, str2);
                return;
            }
            int i = 40000;
            while (!str2.isEmpty() && i > 0) {
                int iMin = Math.min(str2.length(), Math.min(Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, i));
                Log.v(str, str2.substring(0, iMin));
                str2 = str2.substring(iMin);
                i -= iMin;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Bundle m43990RSAaYb(ixm ixmVar, zzic zzicVar) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", ixmVar.m16222ixm());
        bundle.putString("DEBUG_MESSAGE", ixmVar.m16223zyhKqkFVOX());
        bundle.putInt("LOG_REASON", zzicVar.mo44257zyhKqkFVOX());
        return bundle;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static String m43991fZsNJMl(int i) {
        return zzb.m43936RSAaYb(i).toString();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Purchase m43992EcrQTnpuWeU(String str, String str2) {
        if (str == null || str2 == null) {
            m43989DjtfZs("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            return new Purchase(str, str2);
        } catch (JSONException e) {
            m43995qkFVOXoB("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
            return null;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m43993lCixm(Bundle bundle, String str) {
        if (bundle == null) {
            m43995qkFVOXoB(str, "Unexpected null bundle received!");
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            m43989DjtfZs(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        m43995qkFVOXoB(str, "Unexpected type for debug message: ".concat(obj.getClass().getName()));
        return "";
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m43994RSAaYbLdHgwGP(Bundle bundle, String str) {
        if (bundle != null) {
            return bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
        }
        m43995qkFVOXoB(str, "Unexpected null bundle received!");
        return 0;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m43995qkFVOXoB(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Bundle m43996ixm(Bundle bundle, String str, String str2, long j) {
        bundle.putString("playBillingLibraryVersion", str);
        if (str2 != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str2);
        }
        bundle.putLong("billingClientSessionId", j);
        return bundle;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ixm m43997puWeUzyhK(Intent intent, String str) {
        if (intent != null) {
            ixm.zyhKqkFVOX zyhkqkfvoxM16217RSAaYb = ixm.m16217RSAaYb();
            zyhkqkfvoxM16217RSAaYb.m16225RSAaYb(m43988EcrQTnpuWeUzy(intent.getExtras(), str));
            zyhkqkfvoxM16217RSAaYb.m16224EcrQTnpuWeUzy(m43993lCixm(intent.getExtras(), str));
            return zyhkqkfvoxM16217RSAaYb.m16227zyhKqkFVOX();
        }
        m43995qkFVOXoB("BillingHelper", "Got null intent!");
        ixm.zyhKqkFVOX zyhkqkfvoxM16217RSAaYb2 = ixm.m16217RSAaYb();
        zyhkqkfvoxM16217RSAaYb2.m16225RSAaYb(6);
        zyhkqkfvoxM16217RSAaYb2.m16224EcrQTnpuWeUzy("An internal error occurred.");
        return zyhkqkfvoxM16217RSAaYb2.m16227zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m43998zyhKqkFVOX(Intent intent, String str) {
        if (intent != null) {
            return m43994RSAaYbLdHgwGP(intent.getExtras(), "ProxyBillingActivity");
        }
        m43995qkFVOXoB("ProxyBillingActivity", "Got null intent!");
        return 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static List m43999YbLdHgwGPDjtfZsN(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            Purchase purchaseM43992EcrQTnpuWeU = m43992EcrQTnpuWeU(bundle.getString("INAPP_PURCHASE_DATA"), bundle.getString("INAPP_DATA_SIGNATURE"));
            if (purchaseM43992EcrQTnpuWeU == null) {
                m43989DjtfZs("BillingHelper", "Couldn't find single purchase data as well.");
                return null;
            }
            arrayList.add(purchaseM43992EcrQTnpuWeU);
            return arrayList;
        }
        m43989DjtfZs("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i = 0; i < stringArrayList.size() && i < stringArrayList2.size(); i++) {
            Purchase purchaseM43992EcrQTnpuWeU2 = m43992EcrQTnpuWeU(stringArrayList.get(i), stringArrayList2.get(i));
            if (purchaseM43992EcrQTnpuWeU2 != null) {
                arrayList.add(purchaseM43992EcrQTnpuWeU2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m44000zyhKq(String str, String str2, Throwable th) {
        try {
            if (Log.isLoggable(str, 5)) {
                if (th == null) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, th);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Bundle m44001jtfZsNJMlC(EcrQTnpuWeUzy ecrQTnpuWeUzy, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, long j, String str3, long j2) {
        Bundle bundle = new Bundle();
        m43996ixm(bundle, str, str2, j);
        bundle.putLong("billingClientTransactionId", j2);
        if (ecrQTnpuWeUzy.m16185ixm() != 0) {
            bundle.putInt("prorationMode", ecrQTnpuWeUzy.m16185ixm());
        }
        if (!TextUtils.isEmpty(ecrQTnpuWeUzy.m16188jtfZsNJMlC())) {
            bundle.putString("accountId", ecrQTnpuWeUzy.m16188jtfZsNJMlC());
        }
        if (!TextUtils.isEmpty(ecrQTnpuWeUzy.m16189qkFVOXoBRSAaY())) {
            bundle.putString("obfuscatedProfileId", ecrQTnpuWeUzy.m16189qkFVOXoBRSAaY());
        }
        if (ecrQTnpuWeUzy.m16184ixm()) {
            bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
        }
        if (!TextUtils.isEmpty(ecrQTnpuWeUzy.m16182lCixm())) {
            bundle.putString("oldSkuPurchaseToken", ecrQTnpuWeUzy.m16182lCixm());
        }
        ecrQTnpuWeUzy.m16186puWeUzyhK();
        if (!TextUtils.isEmpty(null)) {
            ecrQTnpuWeUzy.m16186puWeUzyhK();
            bundle.putString("oldSkuPurchaseId", null);
        }
        if (!TextUtils.isEmpty(ecrQTnpuWeUzy.m16181fZsNJMl())) {
            bundle.putString("originalExternalTransactionId", ecrQTnpuWeUzy.m16181fZsNJMl());
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("paymentsPurchaseParams", null);
        }
        if (z && z3) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        if (z2 && z4) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        if (z5) {
            bundle.putBoolean("enableAlternativeBilling", true);
        }
        ecrQTnpuWeUzy.m16180RSAaYb();
        ecrQTnpuWeUzy.m16178EcrQTnpuWeUzy();
        ArrayList arrayList = new ArrayList();
        Iterator it = ecrQTnpuWeUzy.m16179DjtfZs().iterator();
        while (it.hasNext()) {
            ((EcrQTnpuWeUzy.C0008EcrQTnpuWeUzy) it.next()).m16194zyhKqkFVOX();
        }
        if (!arrayList.isEmpty()) {
            zzdi zzdiVarM44059zyhKqkFVO = zzdj.m44059zyhKqkFVO();
            zzdiVarM44059zyhKqkFVO.m44057zyhKqkFVOX(arrayList);
            bundle.putByteArray("subscriptionProductReplacementParamsList", ((zzdj) zzdiVarM44059zyhKqkFVO.m44219DjtfZs()).m44066EcrQTnpuWeUzy());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Bundle m44003oBRSAaY(ixm ixmVar, zzic zzicVar, String str) {
        Bundle bundleM43990RSAaYb = m43990RSAaYb(ixmVar, zzicVar);
        if (str != null) {
            bundleM43990RSAaYb.putString("ADDITIONAL_LOG_DETAILS", str);
        }
        return bundleM43990RSAaYb;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Bundle m44002qkFVOXoBRSAaY(String str, String str2, ArrayList arrayList, String str3, String str4, zza zzaVar, long j) {
        Bundle bundle = new Bundle();
        m43996ixm(bundle, str, str2, j);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(zzbs.m43972ixm("subs", "inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList<>(zzbs.m43971DjtfZsNJMl("inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(zzbs.m43971DjtfZsNJMl("inapp")));
        bundle.putBoolean(OinyKsWeRKQE.TPwUkcDOSospL, true);
        if (zzaVar.f46923zyhKqkFVOX) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            jtfZsNJMlC.EcrQTnpuWeUzy ecrQTnpuWeUzy = (jtfZsNJMlC.EcrQTnpuWeUzy) arrayList.get(i);
            arrayList2.add(null);
            z |= !TextUtils.isEmpty(null);
            arrayList4.add(null);
            z2 |= !TextUtils.isEmpty(null);
            if (ecrQTnpuWeUzy.m16315ixm().equals("first_party")) {
                zzbf.m43942ixm(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                arrayList3.add(null);
            }
        }
        if (z) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        if (z2) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }
}
