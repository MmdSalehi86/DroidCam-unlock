package androidx.emoji2.text;

import android.content.Context;
import androidx.core.os.TraceCompat;
import androidx.p002lifecycle.DefaultLifecycleObserver;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LifecycleOwner;
import androidx.p002lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import com.dev47apps.obsdroidcam.AbstractC1754RSAaYbLdHgwGPDjtf;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements Initializer<Boolean> {

    public static class BackgroundDefaultConfig extends EmojiCompat.Config {
        public BackgroundDefaultConfig(Context context) {
            super(new BackgroundDefaultLoader(context));
            m6093EcrQTnpuWeUzy(1);
        }
    }

    public static class BackgroundDefaultLoader implements EmojiCompat.MetadataRepoLoader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f6059zyhKqkFVOX;

        public BackgroundDefaultLoader(Context context) {
            this.f6059zyhKqkFVOX = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m6109ixm(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback, final ThreadPoolExecutor threadPoolExecutor) {
            try {
                FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigM6051zyhKqkFVOX = DefaultEmojiCompatConfig.m6051zyhKqkFVOX(this.f6059zyhKqkFVOX);
                if (fontRequestEmojiCompatConfigM6051zyhKqkFVOX == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                fontRequestEmojiCompatConfigM6051zyhKqkFVOX.m6138ixm(threadPoolExecutor);
                fontRequestEmojiCompatConfigM6051zyhKqkFVOX.m6094zyhKqkFVOX().mo6096zyhKqkFVOX(new EmojiCompat.MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                    public void mo6091EcrQTnpuWeUzy(MetadataRepo metadataRepo) {
                        try {
                            metadataRepoLoaderCallback.mo6091EcrQTnpuWeUzy(metadataRepo);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public void mo6092zyhKqkFVOX(Throwable th) {
                        try {
                            metadataRepoLoaderCallback.mo6092zyhKqkFVOX(th);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }
                });
            } catch (Throwable th) {
                metadataRepoLoaderCallback.mo6092zyhKqkFVOX(th);
                threadPoolExecutor.shutdown();
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo6096zyhKqkFVOX(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            final ThreadPoolExecutor threadPoolExecutorM6047EcrQTnpuWeUzy = ConcurrencyHelpers.m6047EcrQTnpuWeUzy("EmojiCompatInitializer");
            threadPoolExecutorM6047EcrQTnpuWeUzy.execute(new Runnable() { // from class: androidx.emoji2.text.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6188hKqkFVOX.m6109ixm(metadataRepoLoaderCallback, threadPoolExecutorM6047EcrQTnpuWeUzy);
                }
            });
        }
    }

    public static class LoadEmojiCompatRunnable implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                TraceCompat.m4590zyhKqkFVOX("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.m6066lCixm()) {
                    EmojiCompat.m6067ixm().m6072DjtfZs();
                }
            } finally {
                TraceCompat.m4589EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6098RSAaYb(Context context) {
        final Lifecycle lifecycleMo30zyhKqkFVOX = ((LifecycleOwner) AppInitializer.m14952oBRSAaY(context).m14957jtfZsNJMlC(ProcessLifecycleInitializer.class)).mo30zyhKqkFVOX();
        lifecycleMo30zyhKqkFVOX.mo7081zyhKqkFVOX(new DefaultLifecycleObserver() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public /* synthetic */ void mo6102EcrQTnpuWeUzy(LifecycleOwner lifecycleOwner) {
                AbstractC1754RSAaYbLdHgwGPDjtf.m23355zyhKqkFVOX(this, lifecycleOwner);
            }

            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public /* synthetic */ void mo6103RSAaYb(LifecycleOwner lifecycleOwner) {
                AbstractC1754RSAaYbLdHgwGPDjtf.m23354ixm(this, lifecycleOwner);
            }

            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void mo6104zyhKqkFVOX(LifecycleOwner lifecycleOwner) {
                EmojiCompatInitializer.this.m6101oBRSAaY();
                lifecycleMo30zyhKqkFVOX.mo7080ixm(this);
            }

            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public /* synthetic */ void mo6105jtfZsNJMlC(LifecycleOwner lifecycleOwner) {
                AbstractC1754RSAaYbLdHgwGPDjtf.m23352EcrQTnpuWeUzy(this, lifecycleOwner);
            }

            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public /* synthetic */ void mo6106qkFVOXoBRSAaY(LifecycleOwner lifecycleOwner) {
                AbstractC1754RSAaYbLdHgwGPDjtf.m23353RSAaYb(this, lifecycleOwner);
            }

            @Override // androidx.p002lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public /* synthetic */ void mo6107oBRSAaY(LifecycleOwner lifecycleOwner) {
                AbstractC1754RSAaYbLdHgwGPDjtf.m23356oBRSAaY(this, lifecycleOwner);
            }
        });
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Boolean mo6097EcrQTnpuWeUzy(Context context) {
        EmojiCompat.m6068puWeUzyhK(new BackgroundDefaultConfig(context));
        m6098RSAaYb(context);
        return Boolean.TRUE;
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public List mo6100zyhKqkFVOX() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6101oBRSAaY() {
        ConcurrencyHelpers.m6048ixm().postDelayed(new LoadEmojiCompatRunnable(), 500L);
    }
}
