package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.AbstractC0610fB;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.sqlite.CursorWrapper;
import com.google.android.gms.internal.measurement.zzql;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzav extends zzor {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzau f47718RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzof f47719oBRSAaY;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String[] f47716jtfZsNJMlC = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final String[] f47717qkFVOXoBRSAaY = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String[] f47713puWeUzyhK = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String[] f47710lCixm = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", bSkeQy.LpiTsRF, "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", FVRkcAUBdBL.cHKonkeuiBCiY, "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", wOsbJFEvz.biSvhIP, "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", SqRlGGiSd.KVdLLjzT, "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String[] f47708fZsNJMl = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final String[] f47714YbLdHgwGPDjtfZsN = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final String[] f47707DjtfZs = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final String[] f47712qkFVOXoB = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final String[] f47715zyhKq = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final String[] f47711RSAaYbLdHgwGP = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final String[] f47709EcrQTnpuWeU = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    public zzav(zzpf zzpfVar) {
        super(zzpfVar);
        this.f47719oBRSAaY = new zzof(this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC());
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        this.f47718RSAaYb = new zzau(this, this.f48345zyhKqkFVOX.mo45158oBRSAaY(), "google_app_measurement.db");
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final void m44706fZsNJMlCixm(ContentValues contentValues, String str, Object obj) {
        Preconditions.m28491qkFVOXoBRSAaY("value");
        Preconditions.m28484qkFVOXoB(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final String m44712ixm(List list) {
        return list.isEmpty() ? "" : String.format(" AND (upload_type IN (%s))", TextUtils.join(", ", list));
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m44716vIEcrQTnpuWeU(String str, zzjk zzjkVar) {
        Preconditions.m28484qkFVOXoB(str);
        Preconditions.m28484qkFVOXoB(zzjkVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        m44732LdHgwGPDjtfZ(str, m44748OXoBRSAa(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zzjkVar.m45195DjtfZs());
        m44778VOXoBRSAaYb("consent_settings", "app_id", contentValues);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m44717yhKqkFVOX(zzbc zzbcVar) {
        m44727zyhKq("events", zzbcVar);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final SQLiteDatabase m44718yhKqkFVOXoB() {
        mo44836puWeUzyhK();
        try {
            return this.f47718RSAaYb.getWritableDatabase();
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Error opening database", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m44719lCixm(String str) {
        try {
            m44718yhKqkFVOXoB().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to remove unused event metadata. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final zzjk m44720(String str) {
        Preconditions.m28484qkFVOXoB(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        return zzjk.m45191jtfZsNJMlC(m44722xb13f1487("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""), 100);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final String m44722xb13f1487(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m44718yhKqkFVOXoB().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m44723EcrQTnpuWeU(String str) {
        zzlr[] zzlrVarArr = {zzlr.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(zzlrVarArr[0].m45285zyhKqkFVOX()));
        String strM44712ixm = m44712ixm(arrayList);
        String strM44747x6428a58a = m44747x6428a58a();
        StringBuilder sb = new StringBuilder(String.valueOf(strM44712ixm).length() + 61 + strM44747x6428a58a.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(strM44712ixm);
        sb.append(" AND NOT ");
        sb.append(strM44747x6428a58a);
        return m44761YbLdHgw(sb.toString(), new String[]{str}) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m44724LdHgwGPDj(String str) throws Throwable {
        boolean z;
        zzbc zzbcVarM44754sNJMlCixm;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        zzbc zzbcVarM44754sNJMlCixm2 = m44754sNJMlCixm("events", str, "_f");
        zzbc zzbcVarM44754sNJMlCixm3 = m44754sNJMlCixm("events", str, "_v");
        m44749YbLdHgwGPDjtfZsN("events", str);
        Cursor cursorQuery = null;
        boolean z2 = false;
        try {
            cursorQuery = m44718yhKqkFVOXoB().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z3 = false;
                z = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z3 = true;
                            } else if ("_v".equals(string)) {
                                z = true;
                            }
                        }
                        if (string != null && (zzbcVarM44754sNJMlCixm = m44754sNJMlCixm("events_snapshot", str, string)) != null) {
                            m44727zyhKq("events", zzbcVarM44754sNJMlCixm);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        z2 = z3;
                        try {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error querying snapshot. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                            z3 = z2;
                        } catch (Throwable th) {
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z2 && zzbcVarM44754sNJMlCixm2 != null) {
                                m44727zyhKq("events", zzbcVarM44754sNJMlCixm2);
                            } else if (!z && zzbcVarM44754sNJMlCixm3 != null) {
                                m44727zyhKq("events", zzbcVarM44754sNJMlCixm3);
                            }
                            m44749YbLdHgwGPDjtfZsN("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = z3;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z2) {
                            if (!z) {
                                m44727zyhKq("events", zzbcVarM44754sNJMlCixm3);
                            }
                        } else if (!z) {
                            m44727zyhKq("events", zzbcVarM44754sNJMlCixm3);
                        }
                        m44749YbLdHgwGPDjtfZsN("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z3 && zzbcVarM44754sNJMlCixm2 != null) {
                    m44727zyhKq("events", zzbcVarM44754sNJMlCixm2);
                } else if (!z && zzbcVarM44754sNJMlCixm3 != null) {
                    m44727zyhKq("events", zzbcVarM44754sNJMlCixm3);
                }
            } else {
                cursorQuery.close();
                if (zzbcVarM44754sNJMlCixm2 != null) {
                    m44727zyhKq("events", zzbcVarM44754sNJMlCixm2);
                } else if (zzbcVarM44754sNJMlCixm3 != null) {
                    m44727zyhKq("events", zzbcVarM44754sNJMlCixm3);
                }
            }
        } catch (SQLiteException e2) {
            e = e2;
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
        m44749YbLdHgwGPDjtfZsN("events_snapshot", str);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final long m44725OXoBRS(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m44718yhKqkFVOXoB().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final zzaq m44726kFVOXoB(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor = null;
        try {
            cursorQuery = m44718yhKqkFVOXoB().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Got multiple records for app config, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                        }
                        if (blob != null) {
                            zzaq zzaqVar = new zzaq(blob, string, string2);
                            cursorQuery.close();
                            return zzaqVar;
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error querying remote config. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final void m44727zyhKq(String str, zzbc zzbcVar) {
        Preconditions.m28484qkFVOXoB(zzbcVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        ContentValues contentValues = new ContentValues();
        String str2 = zzbcVar.f47749zyhKqkFVOX;
        contentValues.put("app_id", str2);
        contentValues.put("name", zzbcVar.f47743EcrQTnpuWeUzy);
        contentValues.put("lifetime_count", Long.valueOf(zzbcVar.f47747ixm));
        contentValues.put("current_bundle_count", Long.valueOf(zzbcVar.f47744RSAaYb));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzbcVar.f47751jtfZsNJMlC));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzbcVar.f47752qkFVOXoBRSAaY));
        contentValues.put("last_bundled_day", zzbcVar.f47748puWeUzyhK);
        contentValues.put("last_sampled_complex_event_id", zzbcVar.f47746lCixm);
        contentValues.put("last_sampling_rate", zzbcVar.f47745fZsNJMl);
        contentValues.put("current_session_count", Long.valueOf(zzbcVar.f47753oBRSAaY));
        Boolean bool = zzbcVar.f47750YbLdHgwGPDjtfZsN;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m44718yhKqkFVOXoB().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert/update event aggregates (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2));
            }
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing event aggregates. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzbcVar.f47749zyhKqkFVOX), e);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean m44728EcrQTnpuWeU(String str, Long l, long j, com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzhsVar);
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28484qkFVOXoB(l);
        zzib zzibVar = this.f48345zyhKqkFVOX;
        byte[] bArrM43228oBRSAaY = zzhsVar.m43228oBRSAaY();
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Saving complex main event, appId, data size", zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str), Integer.valueOf(bArrM43228oBRSAaY.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrM43228oBRSAaY);
        try {
            if (m44718yhKqkFVOXoB().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert complex main event (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            return false;
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing complex main event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long m44729VOXoBRSAa() {
        return m44725OXoBRS("select max(timestamp) from raw_events", null, 0L);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final List m44730fZsNJMlCix(String str) {
        String str2;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                zzib zzibVar = this.f48345zyhKqkFVOX;
                zzibVar.m45141sNJMlCixm();
                cursorQuery = m44718yhKqkFVOXoB().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (cursorQuery.moveToFirst()) {
                        while (true) {
                            String string = cursorQuery.getString(0);
                            String string2 = cursorQuery.getString(1);
                            if (string2 == null) {
                                string2 = "";
                            }
                            String str3 = string2;
                            long j = cursorQuery.getLong(2);
                            Object objM44771AaYbLdHgwGPDjtfZ = m44771AaYbLdHgwGPDjtfZ(cursorQuery, 3);
                            if (objM44771AaYbLdHgwGPDjtfZ == null) {
                                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Read invalid user property value, ignoring it. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                                str2 = str;
                            } else {
                                str2 = str;
                                arrayList.add(new zzpm(str2, str3, string, j, objM44771AaYbLdHgwGPDjtfZ));
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                str = str2;
                            } catch (SQLiteException e) {
                                e = e;
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error querying user properties. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), e);
                                arrayList = Collections.EMPTY_LIST;
                            }
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str2 = str;
                }
            } catch (SQLiteException e3) {
                e = e3;
                str2 = str;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final List m44731JMlC(String str, String str2, String str3) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return m44765qkFVOXoBRSAaY(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m44732LdHgwGPDjtfZ(String str, zzjk zzjkVar) {
        Preconditions.m28484qkFVOXoB(str);
        Preconditions.m28484qkFVOXoB(zzjkVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzjkVar.m45195DjtfZs());
        contentValues.put("consent_source", Integer.valueOf(zzjkVar.m45194EcrQTnpuWeUzy()));
        m44778VOXoBRSAaYb("consent_settings", "app_id", contentValues);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final zzpm m44733puWeUzyh(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor = null;
        try {
            cursorQuery = m44718yhKqkFVOXoB().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        Object objM44771AaYbLdHgwGPDjtfZ = m44771AaYbLdHgwGPDjtfZ(cursorQuery, 1);
                        if (objM44771AaYbLdHgwGPDjtfZ != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                zzpm zzpmVar = new zzpm(str3, cursorQuery.getString(2), str4, j, objM44771AaYbLdHgwGPDjtfZ);
                                if (cursorQuery.moveToNext()) {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Got multiple records for user property, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str3));
                                }
                                cursorQuery.close();
                                return zzpmVar;
                            } catch (SQLiteException e) {
                                e = e;
                            }
                        }
                        sQLiteException = e;
                        zzib zzibVar = this.f48345zyhKqkFVOX;
                        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error querying user property. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str3), zzibVar.m45160jtfZsNJMlC().m44901ixm(str4), sQLiteException);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m44734RSAaY() {
        return m44761YbLdHgw("select count(1) > 0 from raw_events", null) != 0;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m44735XoBRSAaYbLdHgw(String str, long j) {
        try {
            return m44725OXoBRS("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j)}, 0L) <= 0 && m44725OXoBRS("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j)}, 0L) > 0;
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error checking backfill conditions", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m44736zyhKqkFVO(List list) {
        Preconditions.m28484qkFVOXoB(list);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append(((Long) list.get(i)).longValue());
        }
        sb.append(")");
        int iDelete = m44718yhKqkFVOXoB().delete("raw_events", sb.toString(), null);
        if (iDelete != list.size()) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list.size()));
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m44738lCixm() {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        if (m44740SAaYbLdH()) {
            zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
            long jM45036zyhKqkFVOX = zzpfVar.m45475tfZsNJ().f48684oBRSAaY.m45036zyhKqkFVOX();
            zzib zzibVar = this.f48345zyhKqkFVOX;
            long jMo28735EcrQTnpuWeUzy = zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
            long jAbs = Math.abs(jMo28735EcrQTnpuWeUzy - jM45036zyhKqkFVOX);
            zzibVar.m45141sNJMlCixm();
            if (jAbs > zzal.m44664OXoBRSAaYbL()) {
                zzpfVar.m45475tfZsNJ().f48684oBRSAaY.m45035EcrQTnpuWeUzy(jMo28735EcrQTnpuWeUzy);
                mo44836puWeUzyhK();
                m45418fZsNJMl();
                if (m44740SAaYbLdH()) {
                    SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
                    String strValueOf = String.valueOf(zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                    zzibVar.m45141sNJMlCixm();
                    int iDelete = sQLiteDatabaseM44718yhKqkFVOXoB.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(zzal.m44665zyhKqkFVOX())});
                    if (iDelete > 0) {
                        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean m44740SAaYbLdH() {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        Context contextMo45158oBRSAaY = zzibVar.mo45158oBRSAaY();
        zzibVar.m45141sNJMlCixm();
        return contextMo45158oBRSAaY.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0045  */
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final boolean m44741TnpuWeUzyhK(com.google.android.gms.internal.measurement.zzid zzidVar, boolean z) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzidVar);
        Preconditions.m28491qkFVOXoBRSAaY(zzidVar.m42933lCixm());
        Preconditions.m28493zyhKqkFVOX(zzidVar.m43022xd714511d());
        m44738lCixm();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        long jM43011XoB = zzidVar.m43011XoB();
        zzibVar.m45141sNJMlCixm();
        if (jM43011XoB >= jMo28736zyhKqkFVOX - zzal.m44665zyhKqkFVOX()) {
            long jM43011XoB2 = zzidVar.m43011XoB();
            zzibVar.m45141sNJMlCixm();
            if (jM43011XoB2 > zzal.m44665zyhKqkFVOX() + jMo28736zyhKqkFVOX) {
                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzgt.m44916AaYbLdHgwGPDjtfZ(zzidVar.m42933lCixm()), Long.valueOf(jMo28736zyhKqkFVOX), Long.valueOf(zzidVar.m43011XoB()));
            }
        } else {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzgt.m44916AaYbLdHgwGPDjtfZ(zzidVar.m42933lCixm()), Long.valueOf(jMo28736zyhKqkFVOX), Long.valueOf(zzidVar.m43011XoB()));
        }
        try {
            byte[] bArrM45583ixm = this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45583ixm(zzidVar.m43228oBRSAaY());
            zzib zzibVar2 = this.f48345zyhKqkFVOX;
            zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Saving bundle, size", Integer.valueOf(bArrM45583ixm.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzidVar.m42933lCixm());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzidVar.m43011XoB()));
            contentValues.put("data", bArrM45583ixm);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzidVar.m42982zyhKq()) {
                contentValues.put("retry_count", Integer.valueOf(zzidVar.m42957JMlC()));
            }
            try {
                if (m44718yhKqkFVOXoB().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzibVar2.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert bundle (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzidVar.m42933lCixm()));
                return false;
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing bundle. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzidVar.m42933lCixm()), e);
                return false;
            }
        } catch (IOException e2) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Failed to serialize bundle. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzidVar.m42933lCixm()), e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long m44742ZsNJMlCixm(String str) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        return m44725OXoBRS("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final List m44743hKqkFVO(String str, String str2, String str3) throws Throwable {
        String str4;
        Cursor cursor;
        Cursor cursorQuery;
        String str5;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        List arrayList = new ArrayList();
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str6 = str;
                arrayList2.add(str6);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        cursor = null;
                        try {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(2)Error querying user properties", zzgt.m44916AaYbLdHgwGPDjtfZ(str), str4, e);
                            arrayList = Collections.EMPTY_LIST;
                            cursorQuery = cursor;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1);
                    sb2.append(str3);
                    sb2.append("*");
                    arrayList2.add(sb2.toString());
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String string = sb.toString();
                zzib zzibVar = this.f48345zyhKqkFVOX;
                zzibVar.m45141sNJMlCixm();
                cursorQuery = m44718yhKqkFVOXoB().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            while (true) {
                                int size = arrayList.size();
                                zzibVar.m45141sNJMlCixm();
                                if (size >= 1000) {
                                    zzgr zzgrVarM44924RSAaYbLdHgwGP = zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP();
                                    zzibVar.m45141sNJMlCixm();
                                    zzgrVarM44924RSAaYbLdHgwGP.m44908EcrQTnpuWeUzy("Read more than the max allowed user properties, ignoring excess", 1000);
                                    break;
                                }
                                String string2 = cursorQuery.getString(0);
                                long j = cursorQuery.getLong(1);
                                Object objM44771AaYbLdHgwGPDjtfZ = m44771AaYbLdHgwGPDjtfZ(cursorQuery, 2);
                                String string3 = cursorQuery.getString(3);
                                if (objM44771AaYbLdHgwGPDjtfZ == null) {
                                    try {
                                        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(2)Read invalid user property value, ignoring it", zzgt.m44916AaYbLdHgwGPDjtfZ(str6), string3, str3);
                                        str5 = string3;
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        str5 = string3;
                                        cursor = cursorQuery;
                                        str4 = str5;
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(2)Error querying user properties", zzgt.m44916AaYbLdHgwGPDjtfZ(str), str4, e);
                                        arrayList = Collections.EMPTY_LIST;
                                        cursorQuery = cursor;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        return arrayList;
                                    }
                                } else {
                                    str5 = string3;
                                    arrayList.add(new zzpm(str6, str5, string2, j, objM44771AaYbLdHgwGPDjtfZ));
                                }
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str6 = str;
                                    str4 = str5;
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    cursor = cursorQuery;
                                    str4 = str5;
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("(2)Error querying user properties", zzgt.m44916AaYbLdHgwGPDjtfZ(str), str4, e);
                                    arrayList = Collections.EMPTY_LIST;
                                    cursorQuery = cursor;
                                }
                            }
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        cursor = cursorQuery;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (SQLiteException e5) {
            e = e5;
            str4 = str2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m44744sNJMlCixm(Long l) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(l);
        if (m44740SAaYbLdH()) {
            StringBuilder sb = new StringBuilder(l.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m44761YbLdHgw(sb.toString(), null) > 0) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
                long jMo28736zyhKqkFVOX = this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jMo28736zyhKqkFVOX).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(jMo28736zyhKqkFVOX);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(string.length() + 34 + l.toString().length() + 29);
                sb3.append("UPDATE upload_queue");
                sb3.append(string);
                sb3.append(" WHERE rowid = ");
                sb3.append(l);
                sb3.append(" AND retry_count < 2147483647");
                sQLiteDatabaseM44718yhKqkFVOXoB.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error incrementing retry count. error", e);
            }
        }
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final int m44745zyhKq(String str, String str2) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        try {
            return m44718yhKqkFVOXoB().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error deleting conditional property", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzibVar.m45160jtfZsNJMlC().m44901ixm(str2), e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m44746DjtfZsNJMl() {
        return m44761YbLdHgw("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final String m44747x6428a58a() {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        Locale locale = Locale.US;
        zzlr zzlrVar = zzlr.GOOGLE_SIGNAL;
        Integer numValueOf = Integer.valueOf(zzlrVar.m45285zyhKqkFVOX());
        Long lValueOf = Long.valueOf(jMo28736zyhKqkFVOX);
        zzibVar.m45141sNJMlCixm();
        Long l = (Long) zzfx.f47995Cixm.m44837EcrQTnpuWeUzy(null);
        l.longValue();
        String str = String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", numValueOf, lValueOf, l);
        Integer numValueOf2 = Integer.valueOf(zzlrVar.m45285zyhKqkFVOX());
        zzibVar.m45141sNJMlCixm();
        String str2 = String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", numValueOf2, lValueOf, Long.valueOf(zzal.m44665zyhKqkFVOX()));
        StringBuilder sb = new StringBuilder(str.length() + 5 + str2.length() + 1);
        sb.append("(");
        sb.append(str);
        sb.append(" OR ");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzjk m44748OXoBRSAa(String str) {
        Throwable th;
        SQLiteException e;
        Preconditions.m28484qkFVOXoB(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        ?? RawQuery = {str};
        ?? r1 = 0;
        zzjkVarM45191jtfZsNJMlC = null;
        zzjkVarM45191jtfZsNJMlC = null;
        zzjk zzjkVarM45191jtfZsNJMlC = null;
        try {
            try {
                RawQuery = m44718yhKqkFVOXoB().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", RawQuery);
                try {
                    if (RawQuery.moveToFirst()) {
                        zzjkVarM45191jtfZsNJMlC = zzjk.m45191jtfZsNJMlC(RawQuery.getString(0), RawQuery.getInt(1));
                    } else {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("No data found");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error querying database.", e);
                    if (RawQuery != 0) {
                    }
                    if (zzjkVarM45191jtfZsNJMlC == null) {
                        return zzjk.f48363ixm;
                    }
                    return zzjkVarM45191jtfZsNJMlC;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = RawQuery;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            RawQuery = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
        RawQuery.close();
        if (zzjkVarM45191jtfZsNJMlC == null) {
            return zzjk.f48363ixm;
        }
        return zzjkVarM45191jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m44749YbLdHgwGPDjtfZsN(String str, String str2) {
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        try {
            m44718yhKqkFVOXoB().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error deleting snapshot. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final List m44750RSAaYbLdHgwGP(String str, zzon zzonVar, int i) {
        List arrayList;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
            String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
            String strM44712ixm = m44712ixm(zzonVar.f48744hKqkFVOX);
            String strM44747x6428a58a = m44747x6428a58a();
            StringBuilder sb = new StringBuilder(String.valueOf(strM44712ixm).length() + 17 + strM44747x6428a58a.length());
            sb.append("app_id=?");
            sb.append(strM44712ixm);
            sb.append(" AND NOT ");
            sb.append(strM44747x6428a58a);
            cursorQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("upload_queue", strArr, sb.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i > 0 ? String.valueOf(i) : null);
            arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                zzpi zzpiVarM44779Cixm = m44779Cixm(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (zzpiVarM44779Cixm != null) {
                    arrayList.add(zzpiVarM44779Cixm);
                }
            }
        } catch (SQLiteException e) {
            try {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                arrayList = Collections.EMPTY_LIST;
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m44751Cixm(String str, List list) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        Preconditions.m28484qkFVOXoB(list);
        for (int i = 0; i < list.size(); i++) {
            com.google.android.gms.internal.measurement.zzfc zzfcVar = (com.google.android.gms.internal.measurement.zzfc) ((com.google.android.gms.internal.measurement.zzfd) list.get(i)).m43420zyhKqkFVOX();
            if (zzfcVar.m42392VOXoBRSAa() != 0) {
                for (int i2 = 0; i2 < zzfcVar.m42392VOXoBRSAa(); i2++) {
                    com.google.android.gms.internal.measurement.zzfe zzfeVar = (com.google.android.gms.internal.measurement.zzfe) zzfcVar.m42394LdHgwGPDjtfZsNJM(i2).m43420zyhKqkFVOX();
                    com.google.android.gms.internal.measurement.zzfe zzfeVar2 = (com.google.android.gms.internal.measurement.zzfe) zzfeVar.clone();
                    String strM45205EcrQTnpuWeUzy = zzjl.m45205EcrQTnpuWeUzy(zzfeVar.m42411sNJMlCixm());
                    if (strM45205EcrQTnpuWeUzy != null) {
                        zzfeVar2.m42413AaYbLdHgwGPDjtfZ(strM45205EcrQTnpuWeUzy);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i3 = 0;
                    while (i3 < zzfeVar.m42414hKqkFVOX()) {
                        com.google.android.gms.internal.measurement.zzfh zzfhVarM42410VOXoBRSAa = zzfeVar.m42410VOXoBRSAa(i3);
                        com.google.android.gms.internal.measurement.zzfe zzfeVar3 = zzfeVar;
                        boolean z2 = z;
                        String strM45286EcrQTnpuWeUzy = zzls.m45286EcrQTnpuWeUzy(zzfhVarM42410VOXoBRSAa.m42435xb13f1487(), zzjm.f48373zyhKqkFVOX, zzjm.f48370EcrQTnpuWeUzy);
                        if (strM45286EcrQTnpuWeUzy != null) {
                            com.google.android.gms.internal.measurement.zzfg zzfgVar = (com.google.android.gms.internal.measurement.zzfg) zzfhVarM42410VOXoBRSAa.m43420zyhKqkFVOX();
                            zzfgVar.m42431sNJMlCixm(strM45286EcrQTnpuWeUzy);
                            zzfeVar2.m42412LdHgwGPDjtfZsNJM(i3, (com.google.android.gms.internal.measurement.zzfh) zzfgVar.m43395ixm());
                            z = true;
                        } else {
                            z = z2;
                        }
                        i3++;
                        zzfeVar = zzfeVar3;
                    }
                    if (z) {
                        zzfcVar.m42396jtfZsNJMlC(i2, zzfeVar2);
                        list.set(i, (com.google.android.gms.internal.measurement.zzfd) zzfcVar.m43395ixm());
                    }
                }
            }
            if (zzfcVar.m42393sNJMlCixm() != 0) {
                for (int i4 = 0; i4 < zzfcVar.m42393sNJMlCixm(); i4++) {
                    com.google.android.gms.internal.measurement.zzfn zzfnVarM42395AaYbLdHgwGPDjtfZ = zzfcVar.m42395AaYbLdHgwGPDjtfZ(i4);
                    String strM45286EcrQTnpuWeUzy2 = zzls.m45286EcrQTnpuWeUzy(zzfnVarM42395AaYbLdHgwGPDjtfZ.m42467Cixm(), zzjn.f48375zyhKqkFVOX, zzjn.f48374EcrQTnpuWeUzy);
                    if (strM45286EcrQTnpuWeUzy2 != null) {
                        com.google.android.gms.internal.measurement.zzfm zzfmVar = (com.google.android.gms.internal.measurement.zzfm) zzfnVarM42395AaYbLdHgwGPDjtfZ.m43420zyhKqkFVOX();
                        zzfmVar.m42457sNJMlCixm(strM45286EcrQTnpuWeUzy2);
                        zzfcVar.m42397hKqkFVOX(i4, zzfmVar);
                        list.set(i, (com.google.android.gms.internal.measurement.zzfd) zzfcVar.m43395ixm());
                    }
                }
            }
        }
        m45418fZsNJMl();
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28484qkFVOXoB(list);
        SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
        sQLiteDatabaseM44718yhKqkFVOXoB.beginTransaction();
        try {
            m45418fZsNJMl();
            mo44836puWeUzyhK();
            Preconditions.m28491qkFVOXoBRSAaY(str);
            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB2 = m44718yhKqkFVOXoB();
            sQLiteDatabaseM44718yhKqkFVOXoB2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseM44718yhKqkFVOXoB2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.zzfd zzfdVar = (com.google.android.gms.internal.measurement.zzfd) it.next();
                m45418fZsNJMl();
                mo44836puWeUzyhK();
                Preconditions.m28491qkFVOXoBRSAaY(str);
                Preconditions.m28484qkFVOXoB(zzfdVar);
                if (zzfdVar.m42399lCixm()) {
                    int iM42402EcrQTnpuWeU = zzfdVar.m42402EcrQTnpuWeU();
                    Iterator it2 = zzfdVar.m42408YbLdHgw().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.zzff) it2.next()).m42417lCixm()) {
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Event filter with no ID. Audience definition ignored. appId, audienceId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), Integer.valueOf(iM42402EcrQTnpuWeU));
                                break;
                            }
                        } else {
                            Iterator it3 = zzfdVar.m42407Cixm().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = zzfdVar.m42408YbLdHgw().iterator();
                                    while (true) {
                                        com.google.android.gms.internal.measurement.zzfd zzfdVar2 = zzfdVar;
                                        String str2 = "app_id";
                                        try {
                                            if (!it4.hasNext()) {
                                                sQLiteDatabase = sQLiteDatabaseM44718yhKqkFVOXoB;
                                                Iterator it5 = zzfdVar2.m42407Cixm().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        com.google.android.gms.internal.measurement.zzfn zzfnVar = (com.google.android.gms.internal.measurement.zzfn) it5.next();
                                                        m45418fZsNJMl();
                                                        mo44836puWeUzyhK();
                                                        Preconditions.m28491qkFVOXoBRSAaY(str);
                                                        Preconditions.m28484qkFVOXoB(zzfnVar);
                                                        if (zzfnVar.m42467Cixm().isEmpty()) {
                                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), Integer.valueOf(iM42402EcrQTnpuWeU), String.valueOf(zzfnVar.m42460lCixm() ? Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU()) : null));
                                                        } else {
                                                            byte[] bArrM43228oBRSAaY = zzfnVar.m43228oBRSAaY();
                                                            ContentValues contentValues = new ContentValues();
                                                            contentValues.put(str2, str);
                                                            String str3 = str2;
                                                            contentValues.put("audience_id", Integer.valueOf(iM42402EcrQTnpuWeU));
                                                            contentValues.put("filter_id", zzfnVar.m42460lCixm() ? Integer.valueOf(zzfnVar.m42463EcrQTnpuWeU()) : null);
                                                            Iterator it6 = it5;
                                                            contentValues.put("property_name", zzfnVar.m42467Cixm());
                                                            contentValues.put("session_scoped", zzfnVar.m42462OXoBRS() ? Boolean.valueOf(zzfnVar.m42461xb13f1487()) : null);
                                                            contentValues.put("data", bArrM43228oBRSAaY);
                                                            try {
                                                                if (m44718yhKqkFVOXoB().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert property filter (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                                                                } else {
                                                                    str2 = str3;
                                                                    it5 = it6;
                                                                }
                                                            } catch (SQLiteException e) {
                                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing property filter. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                                                            }
                                                        }
                                                    }
                                                    sQLiteDatabaseM44718yhKqkFVOXoB = sQLiteDatabase;
                                                    break;
                                                }
                                            }
                                            com.google.android.gms.internal.measurement.zzff zzffVar = (com.google.android.gms.internal.measurement.zzff) it4.next();
                                            m45418fZsNJMl();
                                            mo44836puWeUzyhK();
                                            Preconditions.m28491qkFVOXoBRSAaY(str);
                                            Preconditions.m28484qkFVOXoB(zzffVar);
                                            if (!zzffVar.m42427Cixm().isEmpty()) {
                                                byte[] bArrM43228oBRSAaY2 = zzffVar.m43228oBRSAaY();
                                                sQLiteDatabase = sQLiteDatabaseM44718yhKqkFVOXoB;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iM42402EcrQTnpuWeU));
                                                contentValues2.put("filter_id", zzffVar.m42417lCixm() ? Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()) : null);
                                                contentValues2.put("event_name", zzffVar.m42427Cixm());
                                                contentValues2.put("session_scoped", zzffVar.m42420zyhKq() ? Boolean.valueOf(zzffVar.m42425YbLdHgwGPDjtfZsN()) : null);
                                                contentValues2.put("data", bArrM43228oBRSAaY2);
                                                try {
                                                    if (m44718yhKqkFVOXoB().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert event filter (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                                                    }
                                                    zzfdVar = zzfdVar2;
                                                    sQLiteDatabaseM44718yhKqkFVOXoB = sQLiteDatabase;
                                                } catch (SQLiteException e2) {
                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing event filter. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e2);
                                                    m45418fZsNJMl();
                                                    mo44836puWeUzyhK();
                                                    Preconditions.m28491qkFVOXoBRSAaY(str);
                                                    SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB3 = m44718yhKqkFVOXoB();
                                                    sQLiteDatabaseM44718yhKqkFVOXoB3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM42402EcrQTnpuWeU)});
                                                    sQLiteDatabaseM44718yhKqkFVOXoB3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM42402EcrQTnpuWeU)});
                                                    sQLiteDatabaseM44718yhKqkFVOXoB = sQLiteDatabase;
                                                    break;
                                                }
                                            } else {
                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), Integer.valueOf(iM42402EcrQTnpuWeU), String.valueOf(zzffVar.m42417lCixm() ? Integer.valueOf(zzffVar.m42421EcrQTnpuWeU()) : null));
                                                sQLiteDatabase = sQLiteDatabaseM44718yhKqkFVOXoB;
                                            }
                                            m45418fZsNJMl();
                                            mo44836puWeUzyhK();
                                            Preconditions.m28491qkFVOXoBRSAaY(str);
                                            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB4 = m44718yhKqkFVOXoB();
                                            sQLiteDatabaseM44718yhKqkFVOXoB4.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM42402EcrQTnpuWeU)});
                                            sQLiteDatabaseM44718yhKqkFVOXoB4.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM42402EcrQTnpuWeU)});
                                            sQLiteDatabaseM44718yhKqkFVOXoB = sQLiteDatabase;
                                            break;
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    }
                                }
                                if (!((com.google.android.gms.internal.measurement.zzfn) it3.next()).m42460lCixm()) {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Property filter with no ID. Audience definition ignored. appId, audienceId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), Integer.valueOf(iM42402EcrQTnpuWeU));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Audience with no ID. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                }
            }
            sQLiteDatabase = sQLiteDatabaseM44718yhKqkFVOXoB;
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.zzfd zzfdVar3 = (com.google.android.gms.internal.measurement.zzfd) it7.next();
                arrayList.add(zzfdVar3.m42399lCixm() ? Integer.valueOf(zzfdVar3.m42402EcrQTnpuWeU()) : null);
            }
            Preconditions.m28491qkFVOXoBRSAaY(str);
            m45418fZsNJMl();
            mo44836puWeUzyhK();
            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB5 = m44718yhKqkFVOXoB();
            try {
                long jM44761YbLdHgw = m44761YbLdHgw("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int i5 = 0;
                int iMax = Math.max(0, Math.min(2000, this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44677zyhKqkFVO(str, zzfx.f47975ixm)));
                if (jM44761YbLdHgw > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        if (i5 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb.append("(");
                            sb.append(strJoin);
                            sb.append(")");
                            String string = sb.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 140);
                            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb2.append(string);
                            sb2.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseM44718yhKqkFVOXoB5.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i5);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i5++;
                    }
                }
            } catch (SQLiteException e3) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error querying filters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e3);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseM44718yhKqkFVOXoB;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m44752qkFVOXoB(String str, com.google.android.gms.internal.measurement.zzib zzibVar, String str2, Map map, zzlr zzlrVar, Long l) {
        int iDelete;
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzibVar);
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        if (m44740SAaYbLdH()) {
            zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
            long jM45036zyhKqkFVOX = zzpfVar.m45475tfZsNJ().f48682jtfZsNJMlC.m45036zyhKqkFVOX();
            zzib zzibVar2 = this.f48345zyhKqkFVOX;
            long jMo28735EcrQTnpuWeUzy = zzibVar2.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
            long jAbs = Math.abs(jMo28735EcrQTnpuWeUzy - jM45036zyhKqkFVOX);
            zzibVar2.m45141sNJMlCixm();
            if (jAbs > zzal.m44664OXoBRSAaYbL()) {
                zzpfVar.m45475tfZsNJ().f48682jtfZsNJMlC.m45035EcrQTnpuWeUzy(jMo28735EcrQTnpuWeUzy);
                mo44836puWeUzyhK();
                m45418fZsNJMl();
                if (m44740SAaYbLdH() && (iDelete = m44718yhKqkFVOXoB().delete("upload_queue", m44747x6428a58a(), new String[0])) > 0) {
                    zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                }
                Preconditions.m28491qkFVOXoBRSAaY(str);
                mo44836puWeUzyhK();
                m45418fZsNJMl();
                try {
                    int iM44677zyhKqkFVO = zzibVar2.m45141sNJMlCixm().m44677zyhKqkFVO(str, zzfx.f47920VOXoBRSAa);
                    if (iM44677zyhKqkFVO > 0) {
                        m44718yhKqkFVOXoB().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM44677zyhKqkFVO)});
                    }
                } catch (SQLiteException e) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error deleting over the limit queued batches. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] bArrM43228oBRSAaY = zzibVar.m43228oBRSAaY();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrM43228oBRSAaY);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", AbstractC0610fB.m20293zyhKqkFVOX("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(zzlrVar.m45285zyhKqkFVOX()));
        zzib zzibVar3 = this.f48345zyhKqkFVOX;
        contentValues.put("creation_timestamp", Long.valueOf(zzibVar3.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX()));
        contentValues.put("retry_count", (Integer) 0);
        if (l != null) {
            contentValues.put("associated_row_id", l);
        }
        try {
            long jInsert = m44718yhKqkFVOXoB().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            zzibVar3.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return -1L;
        } catch (SQLiteException e2) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing MeasurementBatch to upload_queue. appId", str, e2);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m44753HgwGPDjtf() {
        m45418fZsNJMl();
        m44718yhKqkFVOXoB().setTransactionSuccessful();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x006a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:107), block:B:19:0x006a */
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Bundle m44755Cixm(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = m44718yhKqkFVOXoB().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            com.google.android.gms.internal.measurement.zzhs zzhsVar = (com.google.android.gms.internal.measurement.zzhs) ((com.google.android.gms.internal.measurement.zzhr) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzhs.m42723zyhKq(), cursorRawQuery.getBlob(0))).m43395ixm();
                            this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY();
                            Bundle bundleM45563zyhKqkFVOX = zzpj.m45563zyhKqkFVOX(zzhsVar.m42724lCixm());
                            cursorRawQuery.close();
                            return bundleM45563zyhKqkFVOX;
                        } catch (IOException e) {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to retrieve default event parameters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                        }
                    } else {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Default event parameters not found");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error selecting default event parameters", e);
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final /* synthetic */ zzof m44756xm() {
        return this.f47719oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m44757ixm(long j) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        try {
            if (m44718yhKqkFVOXoB().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to delete a bundle in a queue table", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009a A[Catch: all -> 0x0074, SQLiteException -> 0x00ae, TryCatch #0 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x0079, B:17:0x009a, B:20:0x00b0, B:23:0x00b8), top: B:29:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b0 A[Catch: all -> 0x0074, SQLiteException -> 0x00ae, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x0079, B:17:0x009a, B:20:0x00b0, B:23:0x00b8), top: B:29:0x001b }] */
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long m44758EcrQTnpuWeUz(String str, String str2) {
        SQLiteException e;
        long jM44725OXoBRS;
        long j;
        ContentValues contentValues;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY("first_open_count");
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
        sQLiteDatabaseM44718yhKqkFVOXoB.beginTransaction();
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select ");
                sb.append("first_open_count");
                sb.append(" from app2 where app_id=?");
                j = -1;
                jM44725OXoBRS = m44725OXoBRS(sb.toString(), new String[]{str}, -1L);
                if (jM44725OXoBRS == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseM44718yhKqkFVOXoB.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to insert column (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), "first_open_count");
                    } else {
                        jM44725OXoBRS = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jM44725OXoBRS));
                            if (sQLiteDatabaseM44718yhKqkFVOXoB.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to update column (got 0). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), "first_open_count");
                            } else {
                                sQLiteDatabaseM44718yhKqkFVOXoB.setTransactionSuccessful();
                                j = jM44725OXoBRS;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error inserting column. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), "first_open_count", e);
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jM44725OXoBRS));
                    if (sQLiteDatabaseM44718yhKqkFVOXoB.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to update column (got 0). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), "first_open_count");
                    } else {
                        sQLiteDatabaseM44718yhKqkFVOXoB.setTransactionSuccessful();
                        j = jM44725OXoBRS;
                    }
                }
            } finally {
                sQLiteDatabaseM44718yhKqkFVOXoB.endTransaction();
            }
        } catch (SQLiteException e3) {
            e = e3;
            jM44725OXoBRS = 0;
        }
        return j;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m44759YbLdHgwG(String str, zzaz zzazVar) {
        Preconditions.m28484qkFVOXoB(str);
        Preconditions.m28484qkFVOXoB(zzazVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        zzjk zzjkVarM44748OXoBRSAa = m44748OXoBRSAa(str);
        zzjk zzjkVar = zzjk.f48363ixm;
        if (zzjkVarM44748OXoBRSAa == zzjkVar) {
            m44732LdHgwGPDjtfZ(str, zzjkVar);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", zzazVar.m44806oBRSAaY());
        m44778VOXoBRSAaYb("consent_settings", "app_id", contentValues);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ec A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0101 A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x013a A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0147 A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x016b A[Catch: all -> 0x0078, SQLiteException -> 0x007b, LOOP:0: B:55:0x016b->B:91:?, LOOP_START, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01ae A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5 A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00ec, B:43:0x0101, B:44:0x0105, B:45:0x0115, B:47:0x011b, B:48:0x012e, B:50:0x013a, B:53:0x014e, B:55:0x016b, B:56:0x0174, B:57:0x017e, B:62:0x01ae, B:61:0x019b, B:65:0x01b5, B:52:0x0147, B:67:0x01ca, B:71:0x01e0, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m44760qkFVOXoB(String str, long j, long j2, zzpb zzpbVar) {
        ?? IsEmpty;
        ?? string;
        String[] strArr;
        String str2;
        String string2;
        ?? r3;
        String str3;
        String[] strArr2;
        long j3;
        com.google.android.gms.internal.measurement.zzhr zzhrVar;
        Preconditions.m28484qkFVOXoB(zzpbVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
                IsEmpty = TextUtils.isEmpty(str);
                if (IsEmpty != 0) {
                    String[] strArr3 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                    str2 = j2 != -1 ? "rowid <= ? and " : "";
                    StringBuilder sb = new StringBuilder(str2.length() + 148);
                    sb.append("select app_id, metadata_fingerprint from raw_events where ");
                    sb.append(str2);
                    sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                    cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery(sb.toString(), strArr3);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            string = cursorRawQuery.getString(0);
                            try {
                                string2 = cursorRawQuery.getString(1);
                                cursorRawQuery.close();
                                r3 = string;
                                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        com.google.android.gms.internal.measurement.zzid zzidVar = (com.google.android.gms.internal.measurement.zzid) ((com.google.android.gms.internal.measurement.zzic) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzid.m42913jtfZsNJMl(), cursorRawQuery.getBlob(0))).m43395ixm();
                                        if (cursorRawQuery.moveToNext()) {
                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Get multiple raw event metadata records, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                                        }
                                        cursorRawQuery.close();
                                        Preconditions.m28484qkFVOXoB(zzidVar);
                                        zzpbVar.f48772zyhKqkFVOX = zzidVar;
                                        if (j2 != -1) {
                                            str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                            strArr2 = new String[]{r3, string2, String.valueOf(j2)};
                                        } else {
                                            str3 = "app_id = ? and metadata_fingerprint = ?";
                                            strArr2 = new String[]{r3, string2};
                                        }
                                        cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr2, null, null, "rowid", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                j3 = cursorRawQuery.getLong(0);
                                                try {
                                                    zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzhs.m42723zyhKq(), cursorRawQuery.getBlob(3));
                                                    zzhrVar.m42711eUzyhK(cursorRawQuery.getString(1));
                                                    zzhrVar.m42705xb13f1487(cursorRawQuery.getLong(2));
                                                    if (!zzpbVar.m45430zyhKqkFVOX(j3, (com.google.android.gms.internal.measurement.zzhs) zzhrVar.m43395ixm())) {
                                                        break;
                                                    }
                                                } catch (IOException e) {
                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Failed to merge raw event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3), e);
                                                }
                                            } while (cursorRawQuery.moveToNext());
                                        } else {
                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Raw event data disappeared while in transaction. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                                        }
                                    } catch (IOException e2) {
                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Failed to merge raw event metadata. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3), e2);
                                    }
                                } else {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Raw event metadata record is missing. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Error selecting raw event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(string), e);
                            }
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        string = str;
                    }
                } else {
                    try {
                        if (j2 != -1) {
                            String str4 = str;
                            strArr = new String[]{str4, String.valueOf(j2)};
                            IsEmpty = str4;
                        } else {
                            String str5 = str;
                            strArr = new String[]{str5};
                            IsEmpty = str5;
                        }
                        str2 = j2 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb2 = new StringBuilder(str2.length() + 84);
                        sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb2.append(str2);
                        sb2.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery(sb2.toString(), strArr);
                        if (cursorRawQuery.moveToFirst()) {
                            string2 = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                            r3 = IsEmpty;
                            cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                            if (cursorRawQuery.moveToFirst()) {
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Raw event metadata record is missing. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                            } else {
                                com.google.android.gms.internal.measurement.zzid zzidVar2 = (com.google.android.gms.internal.measurement.zzid) ((com.google.android.gms.internal.measurement.zzic) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzid.m42913jtfZsNJMl(), cursorRawQuery.getBlob(0))).m43395ixm();
                                if (cursorRawQuery.moveToNext()) {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Get multiple raw event metadata records, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                                }
                                cursorRawQuery.close();
                                Preconditions.m28484qkFVOXoB(zzidVar2);
                                zzpbVar.f48772zyhKqkFVOX = zzidVar2;
                                if (j2 != -1) {
                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    strArr2 = new String[]{r3, string2, String.valueOf(j2)};
                                } else {
                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr2 = new String[]{r3, string2};
                                }
                                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr2, null, null, "rowid", null);
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        j3 = cursorRawQuery.getLong(0);
                                        zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzhs.m42723zyhKq(), cursorRawQuery.getBlob(3));
                                        zzhrVar.m42711eUzyhK(cursorRawQuery.getString(1));
                                        zzhrVar.m42705xb13f1487(cursorRawQuery.getLong(2));
                                        if (!zzpbVar.m45430zyhKqkFVOX(j3, (com.google.android.gms.internal.measurement.zzhs) zzhrVar.m43395ixm())) {
                                            break;
                                            break;
                                        }
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Raw event data disappeared while in transaction. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(r3));
                                }
                            }
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        string = IsEmpty;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Error selecting raw event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(string), e);
                    }
                }
            } catch (SQLiteException e6) {
                e = e6;
                IsEmpty = str;
            }
        } finally {
            if (0 != 0) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final long m44761YbLdHgw(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m44718yhKqkFVOXoB().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final boolean m44762EcrQTnpuWeUzyhK(zzah zzahVar) {
        Preconditions.m28484qkFVOXoB(zzahVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        String str = zzahVar.f47669hKqkFVOX;
        Preconditions.m28484qkFVOXoB(str);
        if (m44733puWeUzyh(str, zzahVar.f47661VOXoBRSAa.f48839EcrQTnpuWeUz) == null) {
            long jM44761YbLdHgw = m44761YbLdHgw("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f48345zyhKqkFVOX.m45141sNJMlCixm();
            if (jM44761YbLdHgw >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzahVar.f47666EcrQTnpuWeUz);
        contentValues.put("name", zzahVar.f47661VOXoBRSAa.f48839EcrQTnpuWeUz);
        m44706fZsNJMlCixm(contentValues, "value", Preconditions.m28484qkFVOXoB(zzahVar.f47661VOXoBRSAa.m45587zyhKqkFVOX()));
        contentValues.put("active", Boolean.valueOf(zzahVar.f47667LdHgwGPDjtfZsNJM));
        contentValues.put("trigger_event_name", zzahVar.f47668jtfZsNJMlC);
        contentValues.put("trigger_timeout", Long.valueOf(zzahVar.f47659lCixm));
        zzib zzibVar = this.f48345zyhKqkFVOX;
        contentValues.put("timed_out_event", zzibVar.m45152LdHgwGPDjtfZsNJM().m45651Cixm(zzahVar.f47663zyhKqkFVO));
        contentValues.put("creation_timestamp", Long.valueOf(zzahVar.f47662RSAaY));
        contentValues.put("triggered_event", zzibVar.m45152LdHgwGPDjtfZsNJM().m45651Cixm(zzahVar.f47664ZsNJMlCixm));
        contentValues.put("triggered_timestamp", Long.valueOf(zzahVar.f47661VOXoBRSAa.f48836VOXoBRSAa));
        contentValues.put("time_to_live", Long.valueOf(zzahVar.f47660EcrQTnpuWeU));
        contentValues.put("expired_event", zzibVar.m45152LdHgwGPDjtfZsNJM().m45651Cixm(zzahVar.f47665Cixm));
        try {
            if (m44718yhKqkFVOXoB().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert/update conditional user property (got -1)", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            return true;
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing conditional user property", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return true;
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ long m44763zyhK(String str, String[] strArr, long j) {
        return m44725OXoBRS("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", strArr, -1L);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final zzar m44764EcrQTnpuWeUzy(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        String[] strArr = {str};
        zzar zzarVar = new zzar();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
                cursorQuery = sQLiteDatabaseM44718yhKqkFVOXoB.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j) {
                        zzarVar.f47692EcrQTnpuWeUzy = cursorQuery.getLong(1);
                        zzarVar.f47695zyhKqkFVOX = cursorQuery.getLong(2);
                        zzarVar.f47694ixm = cursorQuery.getLong(3);
                        zzarVar.f47693RSAaYb = cursorQuery.getLong(4);
                        zzarVar.f47698oBRSAaY = cursorQuery.getLong(5);
                        zzarVar.f47696jtfZsNJMlC = cursorQuery.getLong(6);
                        zzarVar.f47697qkFVOXoBRSAaY = cursorQuery.getLong(7);
                    }
                    if (z) {
                        zzarVar.f47692EcrQTnpuWeUzy += j2;
                    }
                    if (z2) {
                        zzarVar.f47695zyhKqkFVOX += j2;
                    }
                    if (z3) {
                        zzarVar.f47694ixm += j2;
                    }
                    if (z4) {
                        zzarVar.f47693RSAaYb += j2;
                    }
                    if (z5) {
                        zzarVar.f47698oBRSAaY += j2;
                    }
                    if (z6) {
                        zzarVar.f47696jtfZsNJMlC += j2;
                    }
                    if (z7) {
                        zzarVar.f47697qkFVOXoBRSAaY += j2;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(zzarVar.f47695zyhKqkFVOX));
                    contentValues.put("daily_events_count", Long.valueOf(zzarVar.f47692EcrQTnpuWeUzy));
                    contentValues.put("daily_conversions_count", Long.valueOf(zzarVar.f47694ixm));
                    contentValues.put("daily_error_events_count", Long.valueOf(zzarVar.f47693RSAaYb));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(zzarVar.f47698oBRSAaY));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(zzarVar.f47696jtfZsNJMlC));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(zzarVar.f47697qkFVOXoBRSAaY));
                    sQLiteDatabaseM44718yhKqkFVOXoB.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Not updating daily counts, app is not known. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                }
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error updating daily counts. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            }
            return zzarVar;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final List m44765qkFVOXoBRSAaY(String str, String[] strArr) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                zzib zzibVar = this.f48345zyhKqkFVOX;
                zzibVar.m45141sNJMlCixm();
                cursorQuery = m44718yhKqkFVOXoB().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        int size = arrayList.size();
                        zzibVar.m45141sNJMlCixm();
                        if (size >= 1000) {
                            zzgr zzgrVarM44924RSAaYbLdHgwGP = zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP();
                            zzibVar.m45141sNJMlCixm();
                            zzgrVarM44924RSAaYbLdHgwGP.m44908EcrQTnpuWeUzy("Read more than the max allowed conditional properties, ignoring extra", 1000);
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objM44771AaYbLdHgwGPDjtfZ = m44771AaYbLdHgwGPDjtfZ(cursorQuery, 3);
                        boolean z = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j = cursorQuery.getLong(6);
                        zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
                        zzpj zzpjVarM45507qkFVOXoBRSAaY = zzpfVar.m45507qkFVOXoBRSAaY();
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<zzbg> creator = zzbg.CREATOR;
                        zzbg zzbgVar = (zzbg) zzpjVarM45507qkFVOXoBRSAaY.m45569OXoBRS(blob, creator);
                        arrayList.add(new zzah(string, string2, new zzpk(string3, cursorQuery.getLong(10), objM44771AaYbLdHgwGPDjtfZ, string2), cursorQuery.getLong(8), z, string4, zzbgVar, j, (zzbg) zzpfVar.m45507qkFVOXoBRSAaY().m45569OXoBRS(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbg) zzpfVar.m45507qkFVOXoBRSAaY().m45569OXoBRS(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error querying conditional user property value", e);
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m44766sNJMlC() {
        m45418fZsNJMl();
        m44718yhKqkFVOXoB().beginTransaction();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m44767LdHgwGPDjtfZsNJM(String str, String str2) {
        return m44761YbLdHgw("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final zzbc m44768MlCixm(String str, com.google.android.gms.internal.measurement.zzhs zzhsVar, String str2) throws Throwable {
        zzbc zzbcVarM44754sNJMlCixm = m44754sNJMlCixm("events", str, zzhsVar.m42729XoBRSAaYbLdHgw());
        if (zzbcVarM44754sNJMlCixm == null) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Event aggregate wasn't created during raw event logging. appId, event", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2));
            return new zzbc(str, zzhsVar.m42729XoBRSAaYbLdHgw(), 1L, 1L, 1L, zzhsVar.m42736YbLdHgw(), 0L, null, null, null, null);
        }
        long j = zzbcVarM44754sNJMlCixm.f47753oBRSAaY + 1;
        long j2 = zzbcVarM44754sNJMlCixm.f47744RSAaYb + 1;
        return new zzbc(zzbcVarM44754sNJMlCixm.f47749zyhKqkFVOX, zzbcVarM44754sNJMlCixm.f47743EcrQTnpuWeUzy, zzbcVarM44754sNJMlCixm.f47747ixm + 1, j2, j, zzbcVarM44754sNJMlCixm.f47751jtfZsNJMlC, zzbcVarM44754sNJMlCixm.f47752qkFVOXoBRSAaY, zzbcVarM44754sNJMlCixm.f47748puWeUzyhK, zzbcVarM44754sNJMlCixm.f47746lCixm, zzbcVarM44754sNJMlCixm.f47745fZsNJMl, zzbcVarM44754sNJMlCixm.f47750YbLdHgwGPDjtfZsN);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzpi m44769zyhKq(long j) throws Throwable {
        Cursor cursorQuery;
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor = null;
        try {
            cursorQuery = m44718yhKqkFVOXoB().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j)}, null, null, null, "1");
            try {
                if (cursorQuery.moveToFirst()) {
                    zzpi zzpiVarM44779Cixm = m44779Cixm((String) Preconditions.m28484qkFVOXoB(cursorQuery.getString(1)), j, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                    cursorQuery.close();
                    return zzpiVarM44779Cixm;
                }
            } catch (SQLiteException e) {
                e = e;
                try {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j), e);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final boolean m44770Cixm(zzpm zzpmVar) {
        Preconditions.m28484qkFVOXoB(zzpmVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        String str = zzpmVar.f48846zyhKqkFVOX;
        String str2 = zzpmVar.f48845ixm;
        if (m44733puWeUzyh(str, str2) == null) {
            if (zzpo.m45596qkFVOXoB(str2)) {
                if (m44761YbLdHgw("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44667lCixm(str, zzfx.f47997Cixm, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jM44761YbLdHgw = m44761YbLdHgw("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, zzpmVar.f48843EcrQTnpuWeUzy});
                this.f48345zyhKqkFVOX.m45141sNJMlCixm();
                if (jM44761YbLdHgw >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzpmVar.f48843EcrQTnpuWeUzy);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(zzpmVar.f48844RSAaYb));
        m44706fZsNJMlCixm(contentValues, "value", zzpmVar.f48847oBRSAaY);
        try {
            if (m44718yhKqkFVOXoB().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert/update user property (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            return true;
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing user property. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzpmVar.f48846zyhKqkFVOX), e);
            return true;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Object m44771AaYbLdHgwGPDjtfZ(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m44772HgwGPDjtfZsNJMl(String str, String str2) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        try {
            m44718yhKqkFVOXoB().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error deleting user property. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzibVar.m45160jtfZsNJMlC().m44901ixm(str2), e);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m44773xm(List list) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(list);
        Preconditions.m28483RSAaYbLdHgwGP(list.size());
        if (m44740SAaYbLdH()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 80);
            sb2.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb2.append(string);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m44761YbLdHgw(sb2.toString(), null) > 0) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
                StringBuilder sb3 = new StringBuilder(string.length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseM44718yhKqkFVOXoB.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error incrementing retry count. error", e);
            }
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final zzbc m44775Cixm(String str, String str2) {
        return m44754sNJMlCixm("events", str, str2);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m44776bLdHgwGPDjtfZs(String str) {
        zzbc zzbcVarM44754sNJMlCixm;
        m44749YbLdHgwGPDjtfZsN("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m44718yhKqkFVOXoB().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (zzbcVarM44754sNJMlCixm = m44754sNJMlCixm("events", str, string)) != null) {
                            m44727zyhKq("events_snapshot", zzbcVarM44754sNJMlCixm);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error creating snapshot. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m44777zyhKqkFVOX(Long l) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(l);
        try {
            if (m44718yhKqkFVOXoB().delete("upload_queue", "rowid=?", new String[]{l.toString()}) != 1) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to delete a MeasurementBatch in a upload_queue table", e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m44778VOXoBRSAaYb(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Value of the primary key is not set.", zzgt.m44916AaYbLdHgwGPDjtfZ("app_id"));
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id");
            sb.append(" = ?");
            if (sQLiteDatabaseM44718yhKqkFVOXoB.update("consent_settings", contentValues, sb.toString(), new String[]{asString}) == 0 && sQLiteDatabaseM44718yhKqkFVOXoB.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to insert/update table (got -1). key", zzgt.m44916AaYbLdHgwGPDjtfZ("consent_settings"), zzgt.m44916AaYbLdHgwGPDjtfZ("app_id"));
            }
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error storing into table. key", zzgt.m44916AaYbLdHgwGPDjtfZ("consent_settings"), zzgt.m44916AaYbLdHgwGPDjtfZ("app_id"), e);
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final zzpi m44779Cixm(String str, long j, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        if (TextUtils.isEmpty(str2)) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            com.google.android.gms.internal.measurement.zzhz zzhzVar = (com.google.android.gms.internal.measurement.zzhz) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzib.m42799xb13f1487(), bArr);
            zzlr zzlrVarM45284RSAaYb = zzlr.m45284RSAaYb(i);
            if (zzlrVarM45284RSAaYb != zzlr.GOOGLE_SIGNAL && zzlrVarM45284RSAaYb != zzlr.GOOGLE_SIGNAL_PENDING && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = zzhzVar.m42791sNJMlCixm().iterator();
                while (it.hasNext()) {
                    com.google.android.gms.internal.measurement.zzic zzicVar = (com.google.android.gms.internal.measurement.zzic) ((com.google.android.gms.internal.measurement.zzid) it.next()).m43420zyhKqkFVOX();
                    zzicVar.m42876EcrQTnpuWeUzyhK(i2);
                    arrayList.add((com.google.android.gms.internal.measurement.zzid) zzicVar.m43395ixm());
                }
                zzhzVar.m42790zyhKqkFVO();
                zzhzVar.m42795jtfZsNJMlC(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            zzph zzphVar = new zzph();
            zzphVar.m45528EcrQTnpuWeUzy(j);
            zzphVar.m45532ixm((com.google.android.gms.internal.measurement.zzib) zzhzVar.m43395ixm());
            zzphVar.m45529RSAaYb(str2);
            zzphVar.m45537oBRSAaY(map);
            zzphVar.m45535jtfZsNJMlC(zzlrVarM45284RSAaYb);
            zzphVar.m45536qkFVOXoBRSAaY(j2);
            zzphVar.m45533puWeUzyhK(j3);
            zzphVar.m45531lCixm(j4);
            zzphVar.m45530fZsNJMl(i2);
            return zzphVar.m45534zyhKqkFVOX();
        } catch (IOException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to queued MeasurementBatch from upload_queue. appId", str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m44780jtfZsNJMlC() {
        return m44761YbLdHgw("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m44781Cixm(String str, zzog zzogVar) {
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzogVar);
        Preconditions.m28491qkFVOXoBRSAaY(str);
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        zzfw zzfwVar = zzfx.f47896yhKqkFVOXoB;
        long jLongValue = jMo28736zyhKqkFVOX - ((Long) zzfwVar.m44837EcrQTnpuWeUzy(null)).longValue();
        long j = zzogVar.f48730EcrQTnpuWeUz;
        if (j < jLongValue || j > ((Long) zzfwVar.m44837EcrQTnpuWeUzy(null)).longValue() + jMo28736zyhKqkFVOX) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("Storing trigger URI outside of the max retention time span. appId, now, timestamp", zzgt.m44916AaYbLdHgwGPDjtfZ(str), Long.valueOf(jMo28736zyhKqkFVOX), Long.valueOf(j));
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zzogVar.f48731hKqkFVOX);
        contentValues.put("source", Integer.valueOf(zzogVar.f48729VOXoBRSAa));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (m44718yhKqkFVOXoB().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert trigger URI (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            return false;
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing trigger URI. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final zzaz m44782tfZsNJMlCixm(String str) {
        Preconditions.m28484qkFVOXoB(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        return zzaz.m44798qkFVOXoBRSAaY(m44722xb13f1487("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final zzar m44783fZsNJMl(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        return m44764EcrQTnpuWeUzy(j, str, 1L, false, false, z3, false, z5, z6, z7);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m44784oBRSAaYbLdHgwGPD() {
        m45418fZsNJMl();
        m44718yhKqkFVOXoB().endTransaction();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long m44786hKqkFVOX() {
        return m44725OXoBRS("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m44721lCixm(zzh zzhVar, boolean z, boolean z2) {
        Preconditions.m28484qkFVOXoB(zzhVar);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        String strM44958AaYbLdH = zzhVar.m44958AaYbLdH();
        Preconditions.m28484qkFVOXoB(strM44958AaYbLdH);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strM44958AaYbLdH);
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.f48736EcrQTnpuWeUzy.m45516qkFVOXoBRSAaY(strM44958AaYbLdH).m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", zzhVar.m45024oBRSAaYb());
        }
        contentValues.put("gmp_app_id", zzhVar.m44993qkFVOXoB());
        zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
        if (zzpfVar.m45516qkFVOXoBRSAaY(strM44958AaYbLdH).m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", zzhVar.m45023oBRSAaYbLdHgwGPD());
        }
        contentValues.put("last_bundle_index", Long.valueOf(zzhVar.m45011qkFVOXoBRSAaY()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzhVar.m45015bLdHgwGPDjtfZs()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzhVar.m45008HgwGPDjtfZsNJMl()));
        contentValues.put("app_version", zzhVar.m44965puWeUzyh());
        contentValues.put("app_store", zzhVar.m45026x9b5a29ab());
        contentValues.put("gmp_version", Long.valueOf(zzhVar.m44963JMlC()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzhVar.m44969tfZsNJ()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzhVar.m44948RSAaYb()));
        contentValues.put("day", Long.valueOf(zzhVar.m45005zyhKq()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzhVar.m44953EcrQTnpuWeU()));
        contentValues.put("daily_events_count", Long.valueOf(zzhVar.m45012OXoBRSAaYbL()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzhVar.m44989ixm()));
        contentValues.put("config_fetched_time", Long.valueOf(zzhVar.m44996puWeUzyhK()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzhVar.m44951fZsNJMl()));
        contentValues.put(UnvuQm.Aditni, Long.valueOf(zzhVar.m44975hKqkFVO()));
        contentValues.put("firebase_instance_id", zzhVar.m45014Cixm());
        contentValues.put("daily_error_events_count", Long.valueOf(zzhVar.m45007AaYbLdHgwGPDjtfZ()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzhVar.m45010xm()));
        contentValues.put("health_monitor_sample", zzhVar.m44991EcrQTnpuWeUz());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzhVar.m45018VOXoBRSAaYb()));
        contentValues.put("dynamite_version", Long.valueOf(zzhVar.m44938EcrQTnpuWeUzy()));
        if (zzpfVar.m45516qkFVOXoBRSAaY(strM44958AaYbLdH).m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", zzhVar.m45001sNJMlC());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(zzhVar.m45004ixm()));
        contentValues.put("target_os_version", Long.valueOf(zzhVar.m44964LdHgwGPDjtfZ()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(zzhVar.m44992YbLdHgwG()));
        zzql.m43856zyhKqkFVOX();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(strM44958AaYbLdH, zzfx.f47936TnpuWeUzyhK)) {
            contentValues.put("ad_services_version", Integer.valueOf(zzhVar.m44949()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(zzhVar.m45013JMlC()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(zzhVar.m45003MlCixm()));
        contentValues.put("npa_metadata_value", zzhVar.m44959zyhKq());
        contentValues.put("bundle_delivery_index", Long.valueOf(zzhVar.m44974ZsNJMlCixm()));
        contentValues.put("sgtm_preview_key", zzhVar.m44944hKqkFVOXoB());
        contentValues.put("dma_consent_state", Integer.valueOf(zzhVar.m44966RSAaY()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(zzhVar.m45020jtfZsNJMlC()));
        contentValues.put("serialized_npa_metadata", zzhVar.m44987Cixm());
        contentValues.put("client_upload_eligibility", Integer.valueOf(zzhVar.m44994YbLdHgw()));
        List listM45019Cixm = zzhVar.m45019Cixm();
        if (listM45019Cixm != null) {
            if (listM45019Cixm.isEmpty()) {
                zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Safelisted events should not be an empty list. appId", strM44958AaYbLdH);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listM45019Cixm));
            }
        }
        com.google.android.gms.internal.measurement.zzpn.m43812zyhKqkFVOX();
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47929tfZsNJ) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", zzhVar.m44998zyhK());
        contentValues.put("unmatched_uwa", zzhVar.m44941RSAaYbLdHg());
        contentValues.put("ad_campaign_info", zzhVar.m44972eUzyhK());
        try {
            SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
            if (sQLiteDatabaseM44718yhKqkFVOXoB.update("apps", contentValues, "app_id = ?", new String[]{strM44958AaYbLdH}) == 0 && sQLiteDatabaseM44718yhKqkFVOXoB.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert/update app (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(strM44958AaYbLdH));
            }
        } catch (SQLiteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing app. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(strM44958AaYbLdH), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x030a  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x02e9: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:742), block:B:83:0x02e9 */
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final zzh m44737tfZsNJ(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = m44718yhKqkFVOXoB().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", UnvuQm.iMUJ, "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", KLiisXuGtUW.YySUwCv, "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
                        zzh zzhVar = new zzh(zzpfVar.m45503zyhK(), str);
                        zzjk zzjkVarM45516qkFVOXoBRSAaY = zzpfVar.m45516qkFVOXoBRSAaY(str);
                        zzjj zzjjVar = zzjj.ANALYTICS_STORAGE;
                        if (zzjkVarM45516qkFVOXoBRSAaY.m45198RSAaYbLdHgwGP(zzjjVar)) {
                            zzhVar.m44988xm(cursorQuery.getString(0));
                        }
                        zzhVar.m44945fZsNJMlCixm(cursorQuery.getString(1));
                        if (zzpfVar.m45516qkFVOXoBRSAaY(str).m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE)) {
                            zzhVar.m44942yhKqkFVOXoB(cursorQuery.getString(2));
                        }
                        zzhVar.m45009jtfZsNJMlC(cursorQuery.getLong(3));
                        zzhVar.m44954LdHgwGPDj(cursorQuery.getLong(4));
                        zzhVar.m45006Cixm(cursorQuery.getLong(5));
                        zzhVar.m44962fZsNJMlCix(cursorQuery.getString(6));
                        zzhVar.m44977zyhKq(cursorQuery.getString(7));
                        zzhVar.m45000qkFVOXoBRSAaY(cursorQuery.getLong(8));
                        zzhVar.m44997zyhKqkFVOX(cursorQuery.getLong(9));
                        zzhVar.m45017oBRSAaY(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        zzhVar.m44982RSAaYbLdHgwGP(cursorQuery.getLong(11));
                        zzhVar.m45016zyhKqkFVOX(cursorQuery.getLong(12));
                        zzhVar.m44978DjtfZsNJMl(cursorQuery.getLong(13));
                        zzhVar.m44971lCixm(cursorQuery.getLong(14));
                        zzhVar.m44957lCixm(cursorQuery.getLong(15));
                        zzhVar.m44999YbLdHgwGPDjtfZsN(cursorQuery.getLong(16));
                        zzhVar.m44995EcrQTnpuWeUzyhK(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        zzhVar.m44940yhKqkFVOX(cursorQuery.getString(18));
                        zzhVar.m45027hKqkFVOX(cursorQuery.getLong(19));
                        zzhVar.m44976sNJMlCixm(cursorQuery.getLong(20));
                        zzhVar.m44952xb13f1487(cursorQuery.getString(21));
                        zzhVar.m44986sNJMlCixm(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                        zzhVar.m44990ixm(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            zzhVar.m44979x6428a58a(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (zzpfVar.m45516qkFVOXoBRSAaY(str).m45198RSAaYbLdHgwGP(zzjjVar)) {
                            zzhVar.m44985HgwGPDjtf(cursorQuery.getString(28));
                        }
                        zzhVar.m45021Cixm((cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true);
                        zzhVar.m44946lCixm(cursorQuery.getLong(39));
                        zzhVar.m45025jtfZsNJMl(cursorQuery.getString(36));
                        zzhVar.m45022tfZsNJMlCixm(cursorQuery.getLong(30));
                        zzhVar.m44939vIEcrQTnpuWeU(cursorQuery.getLong(31));
                        zzql.m43856zyhKqkFVOX();
                        zzib zzibVar = this.f48345zyhKqkFVOX;
                        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(str, zzfx.f47936TnpuWeUzyhK)) {
                            zzhVar.m44983Cixm(cursorQuery.getInt(32));
                            zzhVar.m44947EcrQTnpuW(cursorQuery.getLong(35));
                        }
                        zzhVar.m44973SAaYbLdH((cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true);
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        zzhVar.m44981YbLdHgwGPDjtfZsN(boolValueOf);
                        zzhVar.m45002LdHgwGPDjtfZsNJM(cursorQuery.getInt(37));
                        zzhVar.m44968zyhKqkFVO(cursorQuery.getInt(38));
                        zzhVar.m44960EcrQTnpuWeU(cursorQuery.isNull(40) ? "" : (String) Preconditions.m28484qkFVOXoB(cursorQuery.getString(40)));
                        if (!cursorQuery.isNull(41)) {
                            zzhVar.m44955Cixm(Long.valueOf(cursorQuery.getLong(41)));
                        }
                        if (!cursorQuery.isNull(42)) {
                            zzhVar.m44970kFVOXoBRSAaY(Long.valueOf(cursorQuery.getLong(42)));
                        }
                        zzhVar.m44967XoBRSAaYbLdHgw(cursorQuery.getBlob(43));
                        if (!cursorQuery.isNull(44)) {
                            zzhVar.m44980OXoBRSAa(cursorQuery.getInt(44));
                        }
                        zzhVar.m44950x30d4d93a();
                        if (cursorQuery.moveToNext()) {
                            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Got multiple records for app, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                        }
                        cursorQuery.close();
                        return zzhVar;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error querying app. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:2: B:51:0x0104->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m44739eUzyhK(String str, Long l, String str2, Bundle bundle) {
        zzib zzibVar;
        Bundle bundle2;
        zzbb zzbbVar;
        long j;
        String str3;
        ContentValues contentValues;
        com.google.android.gms.internal.measurement.zzid zzidVar;
        Iterator it;
        String str4 = str;
        Preconditions.m28484qkFVOXoB(bundle);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        zzat zzatVar = l != null ? new zzat(this, str4, l.longValue()) : new zzat(this, str4);
        List<zzas> listM44703zyhKqkFVOX = zzatVar.m44703zyhKqkFVOX();
        while (!listM44703zyhKqkFVOX.isEmpty()) {
            for (zzas zzasVar : listM44703zyhKqkFVOX) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        com.google.android.gms.internal.measurement.zzid zzidVar2 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = m44718yhKqkFVOXoB().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(zzasVar.f47699EcrQTnpuWeUzy)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                zzidVar = (com.google.android.gms.internal.measurement.zzid) ((com.google.android.gms.internal.measurement.zzic) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzid.m42913jtfZsNJMl(), cursorQuery.getBlob(0))).m43395ixm();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Get multiple raw event metadata records, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str4));
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e) {
                                                    e = e;
                                                    cursor2 = cursorQuery;
                                                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Error selecting raw event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str4), e);
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                }
                                                zzidVar2 = zzidVar;
                                            } catch (IOException e2) {
                                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Data loss. Failed to merge raw event metadata. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str4), e2);
                                                cursorQuery.close();
                                            }
                                            if (zzidVar2 != null) {
                                                it = zzidVar2.m43017ixm().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((com.google.android.gms.internal.measurement.zziu) it.next()).m43148Cixm().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Raw event metadata record is missing. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str4));
                                        }
                                        cursorQuery.close();
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    zzidVar = null;
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                zzidVar = null;
                            }
                            if (zzidVar2 != null) {
                                it = zzidVar2.m43017ixm().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((com.google.android.gms.internal.measurement.zziu) it.next()).m43148Cixm().equals(str2)) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    long jUpdate = m44718yhKqkFVOXoB().update(MQgzfL.nRTlarcbXVK, contentValues, "rowid = ?", new String[]{String.valueOf(j)});
                    if (jUpdate != 1) {
                        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to update raw event. appId, updatedRows", zzgt.m44916AaYbLdHgwGPDjtfZ(str3), Long.valueOf(jUpdate));
                    }
                } catch (SQLiteException e5) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error updating raw event. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzbbVar.f47740zyhKqkFVOX), e5);
                }
                zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
                zzpj zzpjVarM45507qkFVOXoBRSAaY = zzpfVar.m45507qkFVOXoBRSAaY();
                com.google.android.gms.internal.measurement.zzhs zzhsVar = zzasVar.f47700RSAaYb;
                Bundle bundle3 = new Bundle();
                for (com.google.android.gms.internal.measurement.zzhw zzhwVar : zzhsVar.m42724lCixm()) {
                    if (zzhwVar.m42783VOXoBRSAaYb()) {
                        bundle3.putDouble(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42776sNJMlCixm());
                    } else if (zzhwVar.m42767OXoBRS()) {
                        bundle3.putFloat(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42766xb13f1487());
                    } else if (zzhwVar.m42772eUzyhK()) {
                        bundle3.putLong(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42779YbLdHgw());
                    } else if (zzhwVar.m42777Cixm()) {
                        bundle3.putString(zzhwVar.m42769EcrQTnpuWeU(), zzhwVar.m42771XoBRSAaYbLdHgw());
                    } else if (zzhwVar.m42768zyhKq().isEmpty()) {
                        zzpjVarM45507qkFVOXoBRSAaY.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unexpected parameter type for parameter", zzhwVar);
                    } else {
                        bundle3.putParcelableArray(zzhwVar.m42769EcrQTnpuWeU(), zzpj.m45567tfZsNJMlCixm(zzhwVar.m42768zyhKq()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strM42729XoBRSAaYbLdHgw = zzhsVar.m42729XoBRSAaYbLdHgw();
                if (string == null) {
                    string = "";
                }
                zzgu zzguVar = new zzgu(strM42729XoBRSAaYbLdHgw, string, bundle3, zzhsVar.m42736YbLdHgw());
                zzibVar = this.f48345zyhKqkFVOX;
                Bundle bundle4 = zzguVar.f48063RSAaYb;
                String str5 = zzguVar.f48065zyhKqkFVOX;
                zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar.m45152LdHgwGPDjtfZsNJM();
                if (str5.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str6 : bundle.keySet()) {
                        zzpf zzpfVar2 = zzpfVar;
                        if (str6.startsWith("gad_")) {
                            bundle2.remove(str6);
                        }
                        zzpfVar = zzpfVar2;
                    }
                } else {
                    bundle2 = bundle;
                }
                zzpf zzpfVar3 = zzpfVar;
                zzpoVarM45152LdHgwGPDjtfZsNJM.m45624sNJMlCixm(bundle4, bundle2);
                zzbbVar = new zzbb(this.f48345zyhKqkFVOX, zzguVar.f48062EcrQTnpuWeUzy, str4, zzhsVar.m42729XoBRSAaYbLdHgw(), zzhsVar.m42736YbLdHgw(), zzhsVar.m42725xb13f1487(), bundle4);
                j = zzasVar.f47702zyhKqkFVOX;
                long j2 = zzasVar.f47699EcrQTnpuWeUzy;
                boolean z = zzasVar.f47701ixm;
                mo44836puWeUzyhK();
                m45418fZsNJMl();
                Preconditions.m28484qkFVOXoB(zzbbVar);
                str3 = zzbbVar.f47740zyhKqkFVOX;
                Preconditions.m28491qkFVOXoBRSAaY(str3);
                byte[] bArrM43228oBRSAaY = zzpfVar3.m45507qkFVOXoBRSAaY().m45572XoBRSAaYbLdHgw(zzbbVar).m43228oBRSAaY();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", zzbbVar.f47737EcrQTnpuWeUzy);
                contentValues.put("timestamp", Long.valueOf(zzbbVar.f47738RSAaYb));
                contentValues.put("metadata_fingerprint", Long.valueOf(j2));
                contentValues.put("data", bArrM43228oBRSAaY);
                contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
                str4 = str;
            }
            listM44703zyhKqkFVOX = zzatVar.m44703zyhKqkFVOX();
            str4 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final zzbc m44754sNJMlCixm(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        Preconditions.m28491qkFVOXoBRSAaY(str3);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        CursorWrapper cursorWrapper = 0;
        try {
            try {
                cursorQuery = m44718yhKqkFVOXoB().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", SpZuYIVeht.xKDRmNgWRdl, "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(1);
                        long j3 = cursorQuery.getLong(2);
                        long j4 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        zzbc zzbcVar = new zzbc(str2, str3, j, j2, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j3, j4, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Got multiple records for event aggregates, expected one. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2));
                        }
                        cursorQuery.close();
                        return zzbcVar;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzib zzibVar = this.f48345zyhKqkFVOX;
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error querying events. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), zzibVar.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str3), e);
                }
            } catch (Throwable th) {
                th = th;
                cursorWrapper = "current_bundle_count";
                if (cursorWrapper != 0) {
                    cursorWrapper.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursorWrapper != 0) {
                cursorWrapper.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f7: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:247), block:B:29:0x00f7 */
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public final zzah m44785x9b5a29ab(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        Cursor cursor;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = m44718yhKqkFVOXoB().query(bSkeQy.jxN, new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objM44771AaYbLdHgwGPDjtfZ = m44771AaYbLdHgwGPDjtfZ(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j = cursorQuery.getLong(4);
                    zzpf zzpfVar = this.f48736EcrQTnpuWeUzy;
                    zzpj zzpjVarM45507qkFVOXoBRSAaY = zzpfVar.m45507qkFVOXoBRSAaY();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbg> creator = zzbg.CREATOR;
                    zzbg zzbgVar = (zzbg) zzpjVarM45507qkFVOXoBRSAaY.m45569OXoBRS(blob, creator);
                    str3 = str2;
                    try {
                        zzah zzahVar = new zzah(str, str4, new zzpk(str3, cursorQuery.getLong(8), objM44771AaYbLdHgwGPDjtfZ, str4), cursorQuery.getLong(6), z, string2, zzbgVar, j, (zzbg) zzpfVar.m45507qkFVOXoBRSAaY().m45569OXoBRS(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbg) zzpfVar.m45507qkFVOXoBRSAaY().m45569OXoBRS(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            zzib zzibVar = this.f48345zyhKqkFVOX;
                            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Got multiple records for conditional property, expected one", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzibVar.m45160jtfZsNJMlC().m44901ixm(str3));
                        }
                        cursorQuery.close();
                        return zzahVar;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        zzibVar2.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Error querying conditional property", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzibVar2.m45160jtfZsNJMlC().m44901ixm(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final String m44774OXoBRSAaYbL() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM44718yhKqkFVOXoB = m44718yhKqkFVOXoB();
        ?? r1 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseM44718yhKqkFVOXoB.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy(SnuEYR.PNjJjepCDB, e);
                }
            } catch (Throwable th) {
                r1 = sQLiteDatabaseM44718yhKqkFVOXoB;
                th = th;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }
}
