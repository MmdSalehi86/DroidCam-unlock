package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhcg f31537EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final ScheduledExecutorService f31538RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhcg f31539ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final zzhcg f31540puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhcg f31541zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzhcg f31542jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final ExecutorService f31543qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzhch f31544oBRSAaY;

    /* JADX WARN: Code duplicated, block: B:14:0x0090  */
    static {
        ExecutorService threadPoolExecutor;
        ExecutorService executorServiceMo36649zyhKqkFVOX;
        ExecutorService executorServiceMo36648ixm;
        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
            zzgal.m36650zyhKqkFVOX();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzcfo("Default")));
        } else {
            zzbih zzbihVar = zzbiq.f30191gwGPDjtfZsNJMl;
            if (com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar) == null || !((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar)).booleanValue()) {
                threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcfo("Default"));
            } else {
                zzbih zzbihVar2 = zzbiq.f29709hKqkFVOXoBR;
                if (com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar2) != null) {
                    zzbih zzbihVar3 = zzbiq.f29495FVOXoBRSAaY;
                    if (com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar3) != null) {
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar2)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo("Default"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31382oBRSAaY(zzbihVar3)).booleanValue());
                        threadPoolExecutor = threadPoolExecutor2;
                    } else {
                        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcfo("Default"));
                    }
                } else {
                    threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcfo("Default"));
                }
            }
        }
        byte[] bArr = null;
        f31541zyhKqkFVOX = new zzcfq(threadPoolExecutor, bArr);
        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
            executorServiceMo36649zyhKqkFVOX = zzgal.m36650zyhKqkFVOX().mo36649zyhKqkFVOX(5, new zzcfo("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo("Loader"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorServiceMo36649zyhKqkFVOX = threadPoolExecutor3;
        }
        f31537EcrQTnpuWeUzy = new zzcfq(executorServiceMo36649zyhKqkFVOX, bArr);
        if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
            executorServiceMo36648ixm = zzgal.m36650zyhKqkFVOX().mo36648ixm(new zzcfo("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo("Activeview"));
            threadPoolExecutor4.allowCoreThreadTimeOut(true);
            executorServiceMo36648ixm = threadPoolExecutor4;
        }
        f31539ixm = new zzcfq(executorServiceMo36648ixm, bArr);
        zzcfn zzcfnVar = new zzcfn(3, new zzcfo("Schedule"));
        f31538RSAaYb = zzcfnVar;
        f31544oBRSAaY = zzhcn.m37825ixm(zzcfnVar);
        f31542jtfZsNJMlC = new zzcfq(new zzcfp(), bArr);
        f31543qkFVOXoBRSAaY = Executors.newSingleThreadExecutor(new zzcfo("AdQualityMetrics"));
        f31540puWeUzyhK = new zzcfq(zzhcn.m37826zyhKqkFVOX(), bArr);
    }
}
