package com.dev47apps.obsdroidcam;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㪨ì㑭g㔌w㦩áᜢGᯔP㽇D㺝j㴞ÇỳtᜧâⱦÛⰐfℛÁ㶞àᒌZᇲè㻊ÙᖹsᏟN㯩JᥱÀẻð㸲M㣥éᑵú㘹lᲧþ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryC2345gwGPDjtfZsNJMl implements ThreadFactory {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final ThreadFactory f23123oBRSAaY = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f23124EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final StrictMode.ThreadPolicy f23125RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f23126ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicLong f23127zyhKqkFVOX = new AtomicLong();

    public ThreadFactoryC2345gwGPDjtfZsNJMl(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        this.f23124EcrQTnpuWeUzy = str;
        this.f23126ixm = i;
        this.f23125RSAaYb = threadPolicy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m25575zyhKqkFVOX(ThreadFactoryC2345gwGPDjtfZsNJMl threadFactoryC2345gwGPDjtfZsNJMl, Runnable runnable) {
        Process.setThreadPriority(threadFactoryC2345gwGPDjtfZsNJMl.f23126ixm);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC2345gwGPDjtfZsNJMl.f23125RSAaYb;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f23123oBRSAaY.newThread(new Runnable() { // from class: com.dev47apps.obsdroidcam.ចc㑑rⅫîርQゅøᣌT㦉n㜧Ìពpᭇu㢊W㴅õẝeⵛUᗵÈ㴺É㔇Ú䀀zᆍû㦠yᵕÅ㠑ÃᩋÄ㓬ïアÝკh㺹ô㨑KᇖÏ
            @Override // java.lang.Runnable
            public final void run() {
                ThreadFactoryC2345gwGPDjtfZsNJMl.m25575zyhKqkFVOX(this.f21315hKqkFVOX, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f23124EcrQTnpuWeUzy, Long.valueOf(this.f23127zyhKqkFVOX.getAndIncrement())));
        return threadNewThread;
    }
}
