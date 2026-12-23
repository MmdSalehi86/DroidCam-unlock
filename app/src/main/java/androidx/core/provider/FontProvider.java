package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.uWeUzyhKqkFVO;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class FontProvider {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Comparator f5133zyhKqkFVOX = new Comparator() { // from class: androidx.core.provider.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return FontProvider.m4613zyhKqkFVOX((byte[]) obj, (byte[]) obj2);
        }
    };

    public interface ContentQueryWrapper {
        void close();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        Cursor mo4617zyhKqkFVOX(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);
    }

    public static class ContentQueryWrapperApi16Impl implements ContentQueryWrapper {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ContentProviderClient f5134zyhKqkFVOX;

        public ContentQueryWrapperApi16Impl(Context context, Uri uri) {
            this.f5134zyhKqkFVOX = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() {
            ContentProviderClient contentProviderClient = this.f5134zyhKqkFVOX;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Cursor mo4617zyhKqkFVOX(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f5134zyhKqkFVOX;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e) {
                Log.w("FontsProvider", "Unable to query the content provider", e);
                return null;
            }
        }
    }

    public static class ContentQueryWrapperApi24Impl implements ContentQueryWrapper {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ContentProviderClient f5135zyhKqkFVOX;

        public ContentQueryWrapperApi24Impl(Context context, Uri uri) {
            this.f5135zyhKqkFVOX = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() throws Exception {
            ContentProviderClient contentProviderClient = this.f5135zyhKqkFVOX;
            if (contentProviderClient != null) {
                uWeUzyhKqkFVO.m22796zyhKqkFVOX(contentProviderClient);
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Cursor mo4617zyhKqkFVOX(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f5135zyhKqkFVOX;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e) {
                Log.w("FontsProvider", "Unable to query the content provider", e);
                return null;
            }
        }
    }

    private FontProvider() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static List m4610EcrQTnpuWeUzy(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static List m4611RSAaYb(FontRequest fontRequest, Resources resources) {
        return fontRequest.m4618EcrQTnpuWeUzy() != null ? fontRequest.m4618EcrQTnpuWeUzy() : FontResourcesParserCompat.m4141ixm(resources, fontRequest.m4620ixm());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m4612ixm(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ int m4613zyhKqkFVOX(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static ProviderInfo m4614jtfZsNJMlC(PackageManager packageManager, FontRequest fontRequest, Resources resources) throws PackageManager.NameNotFoundException {
        String strM4624oBRSAaY = fontRequest.m4624oBRSAaY();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM4624oBRSAaY, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + strM4624oBRSAaY);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(fontRequest.m4622jtfZsNJMlC())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + strM4624oBRSAaY + ", but package was not " + fontRequest.m4622jtfZsNJMlC());
        }
        List listM4610EcrQTnpuWeUzy = m4610EcrQTnpuWeUzy(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listM4610EcrQTnpuWeUzy, f5133zyhKqkFVOX);
        List listM4611RSAaYb = m4611RSAaYb(fontRequest, resources);
        for (int i = 0; i < listM4611RSAaYb.size(); i++) {
            ArrayList arrayList = new ArrayList((Collection) listM4611RSAaYb.get(i));
            Collections.sort(arrayList, f5133zyhKqkFVOX);
            if (m4612ixm(listM4610EcrQTnpuWeUzy, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static FontsContractCompat.FontInfo[] m4615qkFVOXoBRSAaY(Context context, FontRequest fontRequest, String str, CancellationSignal cancellationSignal) throws Throwable {
        ContentQueryWrapper contentQueryWrapper;
        ContentQueryWrapper contentQueryWrapper2;
        Uri uriWithAppendedId;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme(AppLovinEventTypes.USER_VIEWED_CONTENT).authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme(AppLovinEventTypes.USER_VIEWED_CONTENT).authority(str).appendPath("file").build();
        ContentQueryWrapper contentQueryWrapperM4653zyhKqkFVOX = EcrQTnpuWeUzy.m4653zyhKqkFVOX(context, uriBuild);
        Cursor cursorMo4617zyhKqkFVOX = null;
        try {
            cursorMo4617zyhKqkFVOX = contentQueryWrapperM4653zyhKqkFVOX.mo4617zyhKqkFVOX(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{fontRequest.m4623qkFVOXoBRSAaY()}, null, cancellationSignal);
            if (cursorMo4617zyhKqkFVOX == null || cursorMo4617zyhKqkFVOX.getCount() <= 0) {
                contentQueryWrapper2 = contentQueryWrapperM4653zyhKqkFVOX;
            } else {
                int columnIndex = cursorMo4617zyhKqkFVOX.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorMo4617zyhKqkFVOX.getColumnIndex("_id");
                int columnIndex3 = cursorMo4617zyhKqkFVOX.getColumnIndex("file_id");
                int columnIndex4 = cursorMo4617zyhKqkFVOX.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorMo4617zyhKqkFVOX.getColumnIndex("font_weight");
                int columnIndex6 = cursorMo4617zyhKqkFVOX.getColumnIndex("font_italic");
                while (cursorMo4617zyhKqkFVOX.moveToNext()) {
                    int i = columnIndex != -1 ? cursorMo4617zyhKqkFVOX.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursorMo4617zyhKqkFVOX.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        contentQueryWrapper = contentQueryWrapperM4653zyhKqkFVOX;
                        try {
                            uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorMo4617zyhKqkFVOX.getLong(columnIndex2));
                        } catch (Throwable th) {
                            th = th;
                            if (cursorMo4617zyhKqkFVOX != null) {
                                cursorMo4617zyhKqkFVOX.close();
                            }
                            contentQueryWrapper.close();
                            throw th;
                        }
                    } else {
                        contentQueryWrapper = contentQueryWrapperM4653zyhKqkFVOX;
                        uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorMo4617zyhKqkFVOX.getLong(columnIndex3));
                    }
                    int i3 = columnIndex5 != -1 ? cursorMo4617zyhKqkFVOX.getInt(columnIndex5) : Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE;
                    if (columnIndex6 != -1) {
                        z = true;
                        if (cursorMo4617zyhKqkFVOX.getInt(columnIndex6) != 1) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    arrayList2.add(FontsContractCompat.FontInfo.m4641zyhKqkFVOX(uriWithAppendedId, i2, i3, z, i));
                    contentQueryWrapperM4653zyhKqkFVOX = contentQueryWrapper;
                }
                contentQueryWrapper2 = contentQueryWrapperM4653zyhKqkFVOX;
                arrayList = arrayList2;
            }
            if (cursorMo4617zyhKqkFVOX != null) {
                cursorMo4617zyhKqkFVOX.close();
            }
            contentQueryWrapper2.close();
            return (FontsContractCompat.FontInfo[]) arrayList.toArray(new FontsContractCompat.FontInfo[0]);
        } catch (Throwable th2) {
            th = th2;
            contentQueryWrapper = contentQueryWrapperM4653zyhKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static FontsContractCompat.FontFamilyResult m4616oBRSAaY(Context context, FontRequest fontRequest, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoM4614jtfZsNJMlC = m4614jtfZsNJMlC(context.getPackageManager(), fontRequest, context.getResources());
        return providerInfoM4614jtfZsNJMlC == null ? FontsContractCompat.FontFamilyResult.m4638zyhKqkFVOX(1, null) : FontsContractCompat.FontFamilyResult.m4638zyhKqkFVOX(0, m4615qkFVOXoBRSAaY(context, fontRequest, providerInfoM4614jtfZsNJMlC.authority, cancellationSignal));
    }
}
