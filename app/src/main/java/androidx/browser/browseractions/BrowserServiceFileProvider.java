package androidx.browser.browseractions;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static Object f1875lCixm = new Object();

    public static class FileCleanupTask extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final long f1879EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final long f1880RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final long f1881ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f1882zyhKqkFVOX;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f1879EcrQTnpuWeUzy = timeUnit.toMillis(7L);
            f1881ixm = timeUnit.toMillis(7L);
            f1880RSAaYb = timeUnit.toMillis(1L);
        }

        public FileCleanupTask(Context context) {
            this.f1882zyhKqkFVOX = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static boolean m1668EcrQTnpuWeUzy(File file) {
            return file.getName().endsWith("..png");
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static boolean m1669ixm(SharedPreferences sharedPreferences) {
            return System.currentTimeMillis() > sharedPreferences.getLong("last_cleanup_time", System.currentTimeMillis()) + f1881ixm;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            SharedPreferences sharedPreferences = this.f1882zyhKqkFVOX.getSharedPreferences(this.f1882zyhKqkFVOX.getPackageName() + ".image_provider", 0);
            if (!m1669ixm(sharedPreferences)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.f1875lCixm) {
                try {
                    File file = new File(this.f1882zyhKqkFVOX.getFilesDir(), "image_provider");
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - f1879EcrQTnpuWeUzy;
                    boolean z = true;
                    for (File file2 : fileArrListFiles) {
                        if (m1668EcrQTnpuWeUzy(file2) && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Log.e("BrowserServiceFP", "Fail to delete image: " + file2.getAbsoluteFile());
                            z = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z ? System.currentTimeMillis() : (System.currentTimeMillis() - f1881ixm) + f1880RSAaYb;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong("last_cleanup_time", jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class FileSaveTask extends AsyncTask<String, Void, Void> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f1883EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Uri f1884RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Bitmap f1885ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f1886zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ResolvableFuture f1887oBRSAaY;

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onPostExecute(Void r3) {
            new FileCleanupTask(this.f1886zyhKqkFVOX).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m1672RSAaYb() {
            File file = new File(this.f1886zyhKqkFVOX.getFilesDir(), "image_provider");
            synchronized (BrowserServiceFileProvider.f1875lCixm) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.f1887oBRSAaY.mo2256hKqkFVOX(new IOException("Could not create file directory."));
                        return;
                    }
                    File file2 = new File(file, this.f1883EcrQTnpuWeUzy + ".png");
                    if (file2.exists()) {
                        this.f1887oBRSAaY.mo2254AaYbLdHgwGPDjtfZ(this.f1884RSAaYb);
                    } else {
                        m1673ixm(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m1673ixm(File file) {
            FileOutputStream fileOutputStreamM4727RSAaYb;
            AtomicFile atomicFile = new AtomicFile(file);
            try {
                fileOutputStreamM4727RSAaYb = atomicFile.m4727RSAaYb();
                try {
                    this.f1885ixm.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamM4727RSAaYb);
                    fileOutputStreamM4727RSAaYb.close();
                    atomicFile.m4726EcrQTnpuWeUzy(fileOutputStreamM4727RSAaYb);
                    this.f1887oBRSAaY.mo2254AaYbLdHgwGPDjtfZ(this.f1884RSAaYb);
                } catch (IOException e) {
                    e = e;
                    atomicFile.m4728zyhKqkFVOX(fileOutputStreamM4727RSAaYb);
                    this.f1887oBRSAaY.mo2256hKqkFVOX(e);
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStreamM4727RSAaYb = null;
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void doInBackground(String... strArr) {
            m1672RSAaYb();
            return null;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m1667YbLdHgwGPDjtfZsN(final ContentResolver contentResolver, final Uri uri) {
        final ResolvableFuture resolvableFutureM2275RSAaY = ResolvableFuture.m2275RSAaY();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: androidx.browser.browseractions.BrowserServiceFileProvider.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        resolvableFutureM2275RSAaY.mo2256hKqkFVOX(new FileNotFoundException());
                        return;
                    }
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    if (bitmapDecodeFileDescriptor == null) {
                        resolvableFutureM2275RSAaY.mo2256hKqkFVOX(new IOException("File could not be decoded."));
                    } else {
                        resolvableFutureM2275RSAaY.mo2254AaYbLdHgwGPDjtfZ(bitmapDecodeFileDescriptor);
                    }
                } catch (IOException e) {
                    resolvableFutureM2275RSAaY.mo2256hKqkFVOX(e);
                }
            }
        });
        return resolvableFutureM2275RSAaY;
    }
}
