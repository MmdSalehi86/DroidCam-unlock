package com.google.android.gms.measurement.internal;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zznm extends zzor {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f48678RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzhd f48679fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzhd f48680lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzhd f48681puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhd f48682jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzhd f48683qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhd f48684oBRSAaY;

    public zznm(zzpf zzpfVar) {
        super(zzpfVar);
        this.f48678RSAaYb = new HashMap();
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ);
        this.f48684oBRSAaY = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ, "last_delete_stale", 0L);
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ2 = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ2);
        this.f48682jtfZsNJMlC = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ2, "last_delete_stale_batch", 0L);
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ3 = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ3);
        this.f48683qkFVOXoBRSAaY = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ3, "backoff", 0L);
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ4 = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ4);
        this.f48681puWeUzyhK = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ4, "last_upload", 0L);
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ5 = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ5);
        this.f48680lCixm = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ5, "last_upload_attempt", 0L);
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ6 = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        Objects.requireNonNull(zzhgVarM45154AaYbLdHgwGPDjtfZ6);
        this.f48679fZsNJMl = new zzhd(zzhgVarM45154AaYbLdHgwGPDjtfZ6, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final String m45362RSAaYbLdHgwGP(String str, boolean z) {
        mo44836puWeUzyhK();
        String str2 = z ? (String) m45364zyhKq(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestM45597LdHgwGPDjtfZsNJM = zzpo.m45597LdHgwGPDjtfZsNJM();
        if (messageDigestM45597LdHgwGPDjtfZsNJM == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestM45597LdHgwGPDjtfZsNJM.digest(str2.getBytes())));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Pair m45363qkFVOXoB(String str, zzjk zzjkVar) {
        return zzjkVar.m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE) ? m45364zyhKq(str) : new Pair("", Boolean.FALSE);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Pair m45364zyhKq(String str) {
        zznl zznlVar;
        AdvertisingIdClient.Info advertisingIdInfo;
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28735EcrQTnpuWeUzy = zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
        zznl zznlVar2 = (zznl) this.f48678RSAaYb.get(str);
        if (zznlVar2 != null && jMo28735EcrQTnpuWeUzy < zznlVar2.f48676ixm) {
            return new Pair(zznlVar2.f48677zyhKqkFVOX, Boolean.valueOf(zznlVar2.f48675EcrQTnpuWeUzy));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long jM44695jtfZsNJMlC = zzibVar.m45141sNJMlCixm().m44695jtfZsNJMlC(str, zzfx.f47892EcrQTnpuWeUzy) + jMo28735EcrQTnpuWeUzy;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(zzibVar.mo45158oBRSAaY());
            } catch (PackageManager.NameNotFoundException unused) {
                advertisingIdInfo = null;
                if (zznlVar2 != null && jMo28735EcrQTnpuWeUzy < zznlVar2.f48676ixm + this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44695jtfZsNJMlC(str, zzfx.f47958ixm)) {
                    return new Pair(zznlVar2.f48677zyhKqkFVOX, Boolean.valueOf(zznlVar2.f48675EcrQTnpuWeUzy));
                }
            }
            if (advertisingIdInfo == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String id = advertisingIdInfo.getId();
            zznlVar = id != null ? new zznl(id, advertisingIdInfo.isLimitAdTrackingEnabled(), jM44695jtfZsNJMlC) : new zznl("", advertisingIdInfo.isLimitAdTrackingEnabled(), jM44695jtfZsNJMlC);
            this.f48678RSAaYb.put(str, zznlVar);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(zznlVar.f48677zyhKqkFVOX, Boolean.valueOf(zznlVar.f48675EcrQTnpuWeUzy));
        } catch (Exception e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Unable to get advertising id", e);
            zznlVar = new zznl("", false, jM44695jtfZsNJMlC);
        }
    }
}
