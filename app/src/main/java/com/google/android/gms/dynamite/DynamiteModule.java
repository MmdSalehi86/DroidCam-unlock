package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.AbstractC2477kFVOXoBRSA;
import com.dev47apps.obsdroidcam.XoBRSA;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Boolean f26138DjtfZs = null;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean f26140fZsNJMl = false;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String f26142lCixm = null;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static zzq f26143DjtfZsNJMl = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Boolean f26147puWeUzyhK = null;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int f26148YbLdHgwGPDjtfZsN = -1;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static zzp f26152OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f26155zyhKqkFVOX;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final ThreadLocal f26145qkFVOXoB = new ThreadLocal();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final ThreadLocal f26149zyhKq = new zze();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final VersionPolicy.IVersions f26144RSAaYbLdHgwGP = new zzf();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final VersionPolicy f26137EcrQTnpuWeUzy = new zzg();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final VersionPolicy f26146ixm = new zzh();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final VersionPolicy f26139RSAaYb = new zzi();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final VersionPolicy f26154oBRSAaY = new zzj();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final VersionPolicy f26150jtfZsNJMlC = new zzk();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final VersionPolicy f26151qkFVOXoBRSAaY = new zzl();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final VersionPolicy f26141EcrQTnpuWeU = new zzm();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final VersionPolicy f26153zyhKqkFVOX = new zzc();

    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        public /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    public interface VersionPolicy {

        public interface IVersions {
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            int mo28875EcrQTnpuWeUzy(Context context, String str);

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            int mo28876zyhKqkFVOX(Context context, String str, boolean z);
        }

        public static class SelectionResult {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f26158zyhKqkFVOX = 0;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int f26156EcrQTnpuWeUzy = 0;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f26157ixm = 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        SelectionResult mo28874zyhKqkFVOX(Context context, String str, IVersions iVersions);
    }

    public DynamiteModule(Context context) {
        Preconditions.m28484qkFVOXoB(context);
        this.f26155zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static zzp m28862DjtfZs(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = f26152OXoBRSAaYbL;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
                }
                if (zzpVar != null) {
                    f26152OXoBRSAaYbL = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static DynamiteModule m28863fZsNJMl(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m28864lCixm(Cursor cursor) {
        zzn zznVar = (zzn) f26145qkFVOXoB.get();
        if (zznVar == null || zznVar.f26161zyhKqkFVOX != null) {
            return false;
        }
        zznVar.f26161zyhKqkFVOX = cursor;
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m28865ixm(Context context, String str) {
        return m28869jtfZsNJMlC(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0163 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:78:0x012a, B:82:0x0133, B:86:0x0139, B:87:0x0140, B:96:0x014f, B:97:0x015d, B:99:0x015f, B:101:0x0163, B:102:0x0185, B:103:0x0186), top: B:108:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0186 A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:59:0x00ef, B:61:0x00f5, B:64:0x00fd, B:78:0x012a, B:82:0x0133, B:86:0x0139, B:87:0x0140, B:96:0x014f, B:97:0x015d, B:99:0x015f, B:101:0x0163, B:102:0x0185, B:103:0x0186), top: B:108:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0189  */
    /* JADX WARN: Code duplicated, block: B:126:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0147: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:328), block:B:92:0x0147 */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m28866puWeUzyhK(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                boolean z3 = true;
                Uri uriBuild = new Uri.Builder().scheme(AppLovinEventTypes.USER_VIEWED_CONTENT).authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f26149zyhKq.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z4 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr4 = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr4[i2] = null;
                                        } else if (type == 1) {
                                            objArr4[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr4[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr4[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr4[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr4);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f26142lCixm = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f26148YbLdHgwGPDjtfZsN = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z3 = false;
                                            }
                                            f26140fZsNJMl = z3;
                                            z4 = z3;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                if (m28864lCixm(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        exc = e;
                        if (!(exc instanceof LoadingException)) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new LoadingException(sb.toString(), exc, objArr == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
            } catch (Throwable th6) {
                th = th6;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
            if (!(exc instanceof LoadingException)) {
                throw exc;
            }
            String message2 = exc.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 25);
            sb2.append("V2 version check failed: ");
            sb2.append(message2);
            throw new LoadingException(sb2.toString(), exc, objArr == true ? 1 : 0);
        } catch (Throwable th7) {
            th = th7;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m28867zyhKqkFVOX(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.m28473zyhKqkFVOX(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m28868YbLdHgwGPDjtfZsN(ClassLoader classLoader) throws LoadingException {
        zzq zzqVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
            }
            f26143DjtfZsNJMl = zzqVar;
        } catch (ClassNotFoundException e) {
            e = e;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InstantiationException e3) {
            e = e3;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (NoSuchMethodException e4) {
            e = e4;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InvocationTargetException e5) {
            e = e5;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x018f A[Catch: all -> 0x00f4, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x00f4, blocks: (B:4:0x0006, B:65:0x00e9, B:67:0x00ef, B:75:0x011d, B:103:0x0181, B:107:0x018f, B:125:0x01ec, B:126:0x01ef, B:120:0x01e3, B:73:0x00fa, B:128:0x01f1, B:5:0x0007, B:8:0x000d, B:9:0x0029, B:63:0x00e6, B:22:0x004d, B:46:0x00a5, B:49:0x00a8, B:56:0x00c0, B:64:0x00e8, B:62:0x00c6), top: B:141:0x0006, inners: #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4 A[Catch: all -> 0x003a, TryCatch #11 {all -> 0x003a, blocks: (B:10:0x002a, B:12:0x0036, B:53:0x00bd, B:17:0x003f, B:19:0x0046, B:21:0x004c, B:26:0x0053, B:28:0x0057, B:32:0x0061, B:34:0x0069, B:37:0x0070, B:44:0x009c, B:45:0x00a4, B:40:0x0077, B:42:0x007d, B:43:0x008e, B:48:0x00a7, B:51:0x00aa, B:52:0x00b4, B:18:0x0042), top: B:142:0x002a, inners: #12 }] */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m28869jtfZsNJMlC(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f26147puWeUzyhK;
                Cursor cursor2 = null;
                int iM28884ZsNJMlCi = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        m28868YbLdHgwGPDjtfZsN(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!m28870qkFVOXoBRSAaY(context)) {
                                        return 0;
                                    }
                                    if (f26140fZsNJMl) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iM28866puWeUzyhK = m28866puWeUzyhK(context, str, z, true);
                                                String str2 = f26142lCixm;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderM28877zyhKqkFVOX = zzb.m28877zyhKqkFVOX();
                                                    if (classLoaderM28877zyhKqkFVOX == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            XoBRSA.m23108zyhKqkFVOX();
                                                            String str3 = f26142lCixm;
                                                            Preconditions.m28484qkFVOXoB(str3);
                                                            classLoaderM28877zyhKqkFVOX = AbstractC2477kFVOXoBRSA.m25867zyhKqkFVOX(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f26142lCixm;
                                                            Preconditions.m28484qkFVOXoB(str4);
                                                            classLoaderM28877zyhKqkFVOX = new zzd(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    m28868YbLdHgwGPDjtfZsN(classLoaderM28877zyhKqkFVOX);
                                                    declaredField.set(null, classLoaderM28877zyhKqkFVOX);
                                                    f26147puWeUzyhK = bool2;
                                                    return iM28866puWeUzyhK;
                                                }
                                                return iM28866puWeUzyhK;
                                            } catch (LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f26147puWeUzyhK = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String string = e.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return m28866puWeUzyhK(context, str, z, false);
                    } catch (LoadingException e2) {
                        String message = e2.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                zzp zzpVarM28862DjtfZs = m28862DjtfZs(context);
                if (zzpVarM28862DjtfZs != null) {
                    try {
                        try {
                            int iM28881YbLdHgwGPDjtfZsN = zzpVarM28862DjtfZs.m28881YbLdHgwGPDjtfZsN();
                            if (iM28881YbLdHgwGPDjtfZsN >= 3) {
                                zzn zznVar = (zzn) f26145qkFVOXoB.get();
                                if (zznVar == null || (cursor = zznVar.f26161zyhKqkFVOX) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.m28859DjtfZsNJ(zzpVarM28862DjtfZs.m28878VOXoBRSAa(ObjectWrapper.m28858xa7fb02d5(context), str, z, ((Long) f26149zyhKq.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                cursor2 = (i <= 0 || !m28864lCixm(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iM28884ZsNJMlCi = i;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e3) {
                                            remoteException = e3;
                                            cursor2 = cursor3;
                                            String message2 = remoteException.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iM28884ZsNJMlCi = cursor.getInt(0);
                                }
                            } else if (iM28881YbLdHgwGPDjtfZsN == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iM28884ZsNJMlCi = zzpVarM28862DjtfZs.m28883XoB(ObjectWrapper.m28858xa7fb02d5(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iM28884ZsNJMlCi = zzpVarM28862DjtfZs.m28884ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(context), str, z);
                            }
                        } catch (RemoteException e4) {
                            remoteException = e4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return iM28884ZsNJMlCi;
            }
        } catch (Throwable th5) {
            CrashUtils.m28745zyhKqkFVOX(context, th5);
            throw th5;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Context m28872EcrQTnpuWeUzy() {
        return this.f26155zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public IBinder m28873RSAaYb(String str) throws LoadingException {
        try {
            return (IBinder) this.f26155zyhKqkFVOX.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m28870qkFVOXoBRSAaY(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f26138DjtfZs)) {
            return true;
        }
        boolean z = false;
        if (f26138DjtfZs == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.m28774jtfZsNJMlC() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.m27849puWeUzyhK().mo27832fZsNJMl(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            f26138DjtfZs = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE) == 0) {
                Log.i("DynamiteModule", xBrkh.eIDVInEEXcLBKBg);
                f26140fZsNJMl = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0269 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0274 A[Catch: all -> 0x0272, TRY_ENTER, TryCatch #3 {, blocks: (B:35:0x00f2, B:37:0x00f8, B:38:0x00fa, B:105:0x0274, B:106:0x027c), top: B:152:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:126:0x02df  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fa A[Catch: all -> 0x00c4, TryCatch #5 {all -> 0x00c4, blocks: (B:5:0x0045, B:9:0x00bd, B:16:0x00c9, B:19:0x00cf, B:32:0x00ed, B:109:0x027f, B:110:0x028a, B:118:0x029a, B:120:0x02c2, B:122:0x02d1, B:132:0x02f1, B:133:0x02f9, B:113:0x028d, B:114:0x028e, B:115:0x0296, B:134:0x02fa, B:135:0x031b, B:136:0x031c, B:137:0x036e), top: B:153:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cf A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #5 {all -> 0x00c4, blocks: (B:5:0x0045, B:9:0x00bd, B:16:0x00c9, B:19:0x00cf, B:32:0x00ed, B:109:0x027f, B:110:0x028a, B:118:0x029a, B:120:0x02c2, B:122:0x02d1, B:132:0x02f1, B:133:0x02f9, B:113:0x028d, B:114:0x028e, B:115:0x0296, B:134:0x02fa, B:135:0x031b, B:136:0x031c, B:137:0x036e), top: B:153:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[Catch: all -> 0x0272, TryCatch #3 {, blocks: (B:35:0x00f2, B:37:0x00f8, B:38:0x00fa, B:105:0x0274, B:106:0x027c), top: B:152:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013e A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bd A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0200 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0207 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x020f A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x021e A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0229 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0239 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x024e A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0257 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0260 A[Catch: all -> 0x0176, LoadingException -> 0x017b, RemoteException -> 0x0180, TryCatch #8 {RemoteException -> 0x0180, LoadingException -> 0x017b, all -> 0x0176, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0138, B:47:0x013e, B:49:0x0146, B:51:0x014a, B:52:0x0155, B:59:0x0162, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01b0, B:66:0x0185, B:74:0x01b3, B:75:0x01b4, B:76:0x01bc, B:77:0x01bd, B:78:0x01c5, B:81:0x01c8, B:82:0x01c9, B:84:0x0200, B:86:0x0207, B:88:0x020f, B:94:0x0248, B:96:0x024e, B:97:0x0257, B:98:0x025f, B:89:0x021e, B:90:0x0226, B:92:0x0229, B:93:0x0239, B:99:0x0260, B:100:0x0268, B:101:0x0269, B:102:0x0271, B:108:0x027e), top: B:157:0x00f1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static DynamiteModule m28871oBRSAaY(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        ?? r4;
        int i;
        DynamiteModule dynamiteModuleM28863fZsNJMl;
        Cursor cursor;
        int i2;
        Boolean bool;
        zzp zzpVarM28862DjtfZs;
        int iM28881YbLdHgwGPDjtfZsN;
        IObjectWrapper iObjectWrapperM28879xa7fb02d5;
        Object objM28859DjtfZsNJ;
        zzn zznVar;
        zzq zzqVar;
        zzn zznVar2;
        boolean z;
        IObjectWrapper iObjectWrapperM28885xa7fb02d5;
        Cursor cursor2;
        String str2 = ":";
        Context applicationContext = context.getApplicationContext();
        byte[] bArr = null;
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = f26145qkFVOXoB;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = f26149zyhKq;
        Long l = (Long) threadLocal2.get();
        long jLongValue = l.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            VersionPolicy.SelectionResult selectionResultMo28874zyhKqkFVOX = versionPolicy.mo28874zyhKqkFVOX(context, str, f26144RSAaYbLdHgwGP);
            String str3 = tyUi.YupC;
            int i3 = selectionResultMo28874zyhKqkFVOX.f26158zyhKqkFVOX;
            int i4 = selectionResultMo28874zyhKqkFVOX.f26156EcrQTnpuWeUzy;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i3).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i4).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i3);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            Log.i(str3, sb.toString());
            int i5 = selectionResultMo28874zyhKqkFVOX.f26157ixm;
            if (i5 != 0) {
                if (i5 != -1) {
                    if (i5 == 1 || selectionResultMo28874zyhKqkFVOX.f26156EcrQTnpuWeUzy != 0) {
                        if (i5 == -1) {
                            DynamiteModule dynamiteModuleM28863fZsNJMl2 = m28863fZsNJMl(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l);
                            }
                            cursor2 = zznVar4.f26161zyhKqkFVOX;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleM28863fZsNJMl2;
                        }
                        if (i5 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i5);
                            throw new LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i2 = selectionResultMo28874zyhKqkFVOX.f26156EcrQTnpuWeUzy;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (m28870qkFVOXoBRSAaY(context)) {
                                            throw new LoadingException("Remote loading disabled", null);
                                        }
                                        bool = f26147puWeUzyhK;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        String str4 = GTuSOo.dmNyfckd;
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb3.append(str4);
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i2);
                                        Log.i("DynamiteModule", sb3.toString());
                                        synchronized (DynamiteModule.class) {
                                            zzqVar = f26143DjtfZsNJMl;
                                        }
                                        if (zzqVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null || zznVar2.f26161zyhKqkFVOX == null) {
                                            throw new LoadingException("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = zznVar2.f26161zyhKqkFVOX;
                                        ObjectWrapper.m28858xa7fb02d5(null);
                                        synchronized (DynamiteModule.class) {
                                            z = f26148YbLdHgwGPDjtfZsN >= 2;
                                        }
                                        if (z) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            iObjectWrapperM28885xa7fb02d5 = zzqVar.m28886ZsNJMlCi(ObjectWrapper.m28858xa7fb02d5(applicationContext2), str, i2, ObjectWrapper.m28858xa7fb02d5(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperM28885xa7fb02d5 = zzqVar.m28885xa7fb02d5(ObjectWrapper.m28858xa7fb02d5(applicationContext2), str, i2, ObjectWrapper.m28858xa7fb02d5(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperM28885xa7fb02d5);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context", bArr);
                                        }
                                        dynamiteModuleM28863fZsNJMl = new DynamiteModule(context2);
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb4.append("Selected remote version of ");
                                        sb4.append(str);
                                        sb4.append(", version >= ");
                                        sb4.append(i2);
                                        Log.i("DynamiteModule", sb4.toString());
                                        zzpVarM28862DjtfZs = m28862DjtfZs(context);
                                        if (zzpVarM28862DjtfZs != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                        }
                                        iM28881YbLdHgwGPDjtfZsN = zzpVarM28862DjtfZs.m28881YbLdHgwGPDjtfZsN();
                                        if (iM28881YbLdHgwGPDjtfZsN >= 3) {
                                            zznVar = (zzn) threadLocal.get();
                                            if (zznVar != null) {
                                                throw new LoadingException("No cached result cursor holder", null);
                                            }
                                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28880zyhKqkFV(ObjectWrapper.m28858xa7fb02d5(context), str, i2, ObjectWrapper.m28858xa7fb02d5(zznVar.f26161zyhKqkFVOX));
                                        } else if (iM28881YbLdHgwGPDjtfZsN == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28882Cixm(ObjectWrapper.m28858xa7fb02d5(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28879xa7fb02d5(ObjectWrapper.m28858xa7fb02d5(context), str, i2);
                                        }
                                        objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperM28879xa7fb02d5);
                                        if (objM28859DjtfZsNJ != null) {
                                            throw new LoadingException("Failed to load remote module.", null);
                                        }
                                        dynamiteModuleM28863fZsNJMl = new DynamiteModule((Context) objM28859DjtfZsNJ);
                                    }
                                    if (jLongValue == 0) {
                                        f26149zyhKq.remove();
                                    } else {
                                        f26149zyhKq.set(l);
                                    }
                                    cursor = zznVar4.f26161zyhKqkFVOX;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    f26145qkFVOXoB.set(zznVar3);
                                    return dynamiteModuleM28863fZsNJMl;
                                } catch (RemoteException e) {
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e2) {
                                    throw e2;
                                } catch (Throwable th) {
                                    CrashUtils.m28745zyhKqkFVOX(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e3) {
                                e = e3;
                                r4 = str2;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i = selectionResultMo28874zyhKqkFVOX.f26158zyhKqkFVOX;
                                if (i != 0 || versionPolicy.mo28874zyhKqkFVOX(r4, str, new zzo(i, 0)).f26157ixm != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                dynamiteModuleM28863fZsNJMl = m28863fZsNJMl(applicationContext, str);
                            }
                        } catch (LoadingException e4) {
                            e = e4;
                            r4 = context;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i = selectionResultMo28874zyhKqkFVOX.f26158zyhKqkFVOX;
                            if (i != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                    }
                } else if (selectionResultMo28874zyhKqkFVOX.f26158zyhKqkFVOX != 0) {
                    i5 = -1;
                    if (i5 == 1) {
                    }
                    if (i5 == -1) {
                        DynamiteModule dynamiteModuleM28863fZsNJMl3 = m28863fZsNJMl(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l);
                        }
                        cursor2 = zznVar4.f26161zyhKqkFVOX;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleM28863fZsNJMl3;
                    }
                    if (i5 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i5).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i5);
                        throw new LoadingException(sb7.toString(), null);
                    }
                    i2 = selectionResultMo28874zyhKqkFVOX.f26156EcrQTnpuWeUzy;
                    synchronized (DynamiteModule.class) {
                        if (m28870qkFVOXoBRSAaY(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = f26147puWeUzyhK;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            String str5 = GTuSOo.dmNyfckd;
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                            sb8.append(str5);
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i2);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (DynamiteModule.class) {
                                zzqVar = f26143DjtfZsNJMl;
                                if (zzqVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i2);
                        Log.i("DynamiteModule", sb9.toString());
                        zzpVarM28862DjtfZs = m28862DjtfZs(context);
                        if (zzpVarM28862DjtfZs != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iM28881YbLdHgwGPDjtfZsN = zzpVarM28862DjtfZs.m28881YbLdHgwGPDjtfZsN();
                        if (iM28881YbLdHgwGPDjtfZsN >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28880zyhKqkFV(ObjectWrapper.m28858xa7fb02d5(context), str, i2, ObjectWrapper.m28858xa7fb02d5(zznVar.f26161zyhKqkFVOX));
                        } else if (iM28881YbLdHgwGPDjtfZsN == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28882Cixm(ObjectWrapper.m28858xa7fb02d5(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperM28879xa7fb02d5 = zzpVarM28862DjtfZs.m28879xa7fb02d5(ObjectWrapper.m28858xa7fb02d5(context), str, i2);
                        }
                        objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperM28879xa7fb02d5);
                        if (objM28859DjtfZsNJ != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModuleM28863fZsNJMl = new DynamiteModule((Context) objM28859DjtfZsNJ);
                        if (jLongValue == 0) {
                            f26149zyhKq.remove();
                        } else {
                            f26149zyhKq.set(l);
                        }
                        cursor = zznVar4.f26161zyhKqkFVOX;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f26145qkFVOXoB.set(zznVar3);
                        return dynamiteModuleM28863fZsNJMl;
                    }
                }
            }
            int i6 = selectionResultMo28874zyhKqkFVOX.f26158zyhKqkFVOX;
            int i7 = selectionResultMo28874zyhKqkFVOX.f26156EcrQTnpuWeUzy;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i6).length() + 23 + String.valueOf(i7).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i6);
            sb10.append(" and remote version is ");
            sb10.append(i7);
            sb10.append(".");
            throw new LoadingException(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                f26149zyhKq.remove();
            } else {
                f26149zyhKq.set(l);
            }
            Cursor cursor4 = zznVar4.f26161zyhKqkFVOX;
            if (cursor4 != null) {
                cursor4.close();
            }
            f26145qkFVOXoB.set(zznVar3);
            throw th2;
        }
    }
}
