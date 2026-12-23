package androidx.arch.core.executor;

import androidx.arch.core.executor.ArchTaskExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static volatile ArchTaskExecutor f1824ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TaskExecutor f1826EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public TaskExecutor f1827zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Executor f1823RSAaYb = new Executor() { // from class: com.dev47apps.obsdroidcam.ទEュc㵺r㿸îㆀQ㝢øⴱT㢹n㻙Ìᐏp㶖u㳈W㖐õ㫜eῩUᖿÈᖔÉᬪÚ
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.m1635puWeUzyhK().mo1639RSAaYb(runnable);
        }
    };

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Executor f1825oBRSAaY = new Executor() { // from class: com.dev47apps.obsdroidcam.ᶺÂἄq㹗Í㚟kㆻFᘅVᘍçᶄO㳷ÕᶚØ㻖X㡖ÞᳫöᇢÒ㪊äㆤo㕒B㧖í㫨üቤÎẁÔⱬýᶍR㕙S㹡A㴕ÑẎa
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.m1635puWeUzyhK().mo1641zyhKqkFVOX(runnable);
        }
    };

    private ArchTaskExecutor() {
        DefaultTaskExecutor defaultTaskExecutor = new DefaultTaskExecutor();
        this.f1826EcrQTnpuWeUzy = defaultTaskExecutor;
        this.f1827zyhKqkFVOX = defaultTaskExecutor;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ArchTaskExecutor m1635puWeUzyhK() {
        if (f1824ixm != null) {
            return f1824ixm;
        }
        synchronized (ArchTaskExecutor.class) {
            try {
                if (f1824ixm == null) {
                    f1824ixm = new ArchTaskExecutor();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1824ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Executor m1637qkFVOXoBRSAaY() {
        return f1825oBRSAaY;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo1639RSAaYb(Runnable runnable) {
        this.f1827zyhKqkFVOX.mo1639RSAaYb(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo1640ixm() {
        return this.f1827zyhKqkFVOX.mo1640ixm();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo1641zyhKqkFVOX(Runnable runnable) {
        this.f1827zyhKqkFVOX.mo1641zyhKqkFVOX(runnable);
    }
}
