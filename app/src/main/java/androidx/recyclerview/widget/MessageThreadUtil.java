package androidx.recyclerview.widget;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class MessageThreadUtil<T> implements ThreadUtil<T> {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadUtil.MainThreadCallback<Object> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Handler f14189EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ ThreadUtil.MainThreadCallback f14190RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Runnable f14191ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MessageQueue f14192zyhKqkFVOX;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$1$1, reason: invalid class name and collision with other inner class name */
        public class RunnableC00051 implements Runnable {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ AnonymousClass1 f14193hKqkFVOX;

            @Override // java.lang.Runnable
            public void run() {
                SyncQueueItem syncQueueItemM14176zyhKqkFVOX = this.f14193hKqkFVOX.f14192zyhKqkFVOX.m14176zyhKqkFVOX();
                while (syncQueueItemM14176zyhKqkFVOX != null) {
                    int i = syncQueueItemM14176zyhKqkFVOX.f14203EcrQTnpuWeUzy;
                    if (i == 1) {
                        this.f14193hKqkFVOX.f14190RSAaYb.mo13764ixm(syncQueueItemM14176zyhKqkFVOX.f14205ixm, syncQueueItemM14176zyhKqkFVOX.f14204RSAaYb);
                    } else if (i == 2) {
                        this.f14193hKqkFVOX.f14190RSAaYb.mo13765zyhKqkFVOX(syncQueueItemM14176zyhKqkFVOX.f14205ixm, (TileList.Tile) syncQueueItemM14176zyhKqkFVOX.f14206puWeUzyhK);
                    } else if (i != 3) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + syncQueueItemM14176zyhKqkFVOX.f14203EcrQTnpuWeUzy);
                    } else {
                        this.f14193hKqkFVOX.f14190RSAaYb.mo13762EcrQTnpuWeUzy(syncQueueItemM14176zyhKqkFVOX.f14205ixm, syncQueueItemM14176zyhKqkFVOX.f14204RSAaYb);
                    }
                    syncQueueItemM14176zyhKqkFVOX = this.f14193hKqkFVOX.f14192zyhKqkFVOX.m14176zyhKqkFVOX();
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13762EcrQTnpuWeUzy(int i, int i2) {
            m14169RSAaYb(SyncQueueItem.m14179zyhKqkFVOX(3, i, i2));
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m14169RSAaYb(SyncQueueItem syncQueueItem) {
            this.f14192zyhKqkFVOX.m14175ixm(syncQueueItem);
            this.f14189EcrQTnpuWeUzy.post(this.f14191ixm);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13764ixm(int i, int i2) {
            m14169RSAaYb(SyncQueueItem.m14179zyhKqkFVOX(1, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13765zyhKqkFVOX(int i, TileList.Tile tile) {
            m14169RSAaYb(SyncQueueItem.m14178ixm(2, i, tile));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2, reason: invalid class name */
    class AnonymousClass2 implements ThreadUtil.BackgroundCallback<Object> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Executor f14194EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Runnable f14195RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public AtomicBoolean f14196ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MessageQueue f14197zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final /* synthetic */ ThreadUtil.BackgroundCallback f14198oBRSAaY;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.MessageThreadUtil$2$1, reason: invalid class name */
        public class AnonymousClass1 implements Runnable {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final /* synthetic */ AnonymousClass2 f14199hKqkFVOX;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    SyncQueueItem syncQueueItemM14176zyhKqkFVOX = this.f14199hKqkFVOX.f14197zyhKqkFVOX.m14176zyhKqkFVOX();
                    if (syncQueueItemM14176zyhKqkFVOX == null) {
                        this.f14199hKqkFVOX.f14196ixm.set(false);
                        return;
                    }
                    int i = syncQueueItemM14176zyhKqkFVOX.f14203EcrQTnpuWeUzy;
                    if (i == 1) {
                        this.f14199hKqkFVOX.f14197zyhKqkFVOX.m14173EcrQTnpuWeUzy(1);
                        this.f14199hKqkFVOX.f14198oBRSAaY.mo13768RSAaYb(syncQueueItemM14176zyhKqkFVOX.f14205ixm);
                    } else if (i == 2) {
                        this.f14199hKqkFVOX.f14197zyhKqkFVOX.m14173EcrQTnpuWeUzy(2);
                        this.f14199hKqkFVOX.f14197zyhKqkFVOX.m14173EcrQTnpuWeUzy(3);
                        this.f14199hKqkFVOX.f14198oBRSAaY.mo13773zyhKqkFVOX(syncQueueItemM14176zyhKqkFVOX.f14205ixm, syncQueueItemM14176zyhKqkFVOX.f14204RSAaYb, syncQueueItemM14176zyhKqkFVOX.f14210oBRSAaY, syncQueueItemM14176zyhKqkFVOX.f14208jtfZsNJMlC, syncQueueItemM14176zyhKqkFVOX.f14209qkFVOXoBRSAaY);
                    } else if (i == 3) {
                        this.f14199hKqkFVOX.f14198oBRSAaY.mo13771ixm(syncQueueItemM14176zyhKqkFVOX.f14205ixm, syncQueueItemM14176zyhKqkFVOX.f14204RSAaYb);
                    } else if (i != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + syncQueueItemM14176zyhKqkFVOX.f14203EcrQTnpuWeUzy);
                    } else {
                        this.f14199hKqkFVOX.f14198oBRSAaY.mo13767EcrQTnpuWeUzy((TileList.Tile) syncQueueItemM14176zyhKqkFVOX.f14206puWeUzyhK);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13767EcrQTnpuWeUzy(TileList.Tile tile) {
            m14170jtfZsNJMlC(SyncQueueItem.m14178ixm(4, 0, tile));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo13768RSAaYb(int i) {
            m14171qkFVOXoBRSAaY(SyncQueueItem.m14178ixm(1, i, null));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13771ixm(int i, int i2) {
            m14170jtfZsNJMlC(SyncQueueItem.m14179zyhKqkFVOX(3, i, i2));
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13773zyhKqkFVOX(int i, int i2, int i3, int i4, int i5) {
            m14171qkFVOXoBRSAaY(SyncQueueItem.m14177EcrQTnpuWeUzy(2, i, i2, i3, i4, i5, null));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m14170jtfZsNJMlC(SyncQueueItem syncQueueItem) {
            this.f14197zyhKqkFVOX.m14175ixm(syncQueueItem);
            m14172oBRSAaY();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m14171qkFVOXoBRSAaY(SyncQueueItem syncQueueItem) {
            this.f14197zyhKqkFVOX.m14174RSAaYb(syncQueueItem);
            m14172oBRSAaY();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m14172oBRSAaY() {
            if (this.f14196ixm.compareAndSet(false, true)) {
                this.f14194EcrQTnpuWeUzy.execute(this.f14195RSAaYb);
            }
        }
    }

    public static class MessageQueue {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SyncQueueItem f14200zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public synchronized void m14173EcrQTnpuWeUzy(int i) {
            SyncQueueItem syncQueueItem;
            while (true) {
                try {
                    syncQueueItem = this.f14200zyhKqkFVOX;
                    if (syncQueueItem == null || syncQueueItem.f14203EcrQTnpuWeUzy != i) {
                        break;
                    }
                    this.f14200zyhKqkFVOX = syncQueueItem.f14207zyhKqkFVOX;
                    syncQueueItem.m14180RSAaYb();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (syncQueueItem != null) {
                SyncQueueItem syncQueueItem2 = syncQueueItem.f14207zyhKqkFVOX;
                while (syncQueueItem2 != null) {
                    SyncQueueItem syncQueueItem3 = syncQueueItem2.f14207zyhKqkFVOX;
                    if (syncQueueItem2.f14203EcrQTnpuWeUzy == i) {
                        syncQueueItem.f14207zyhKqkFVOX = syncQueueItem3;
                        syncQueueItem2.m14180RSAaYb();
                    } else {
                        syncQueueItem = syncQueueItem2;
                    }
                    syncQueueItem2 = syncQueueItem3;
                }
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public synchronized void m14174RSAaYb(SyncQueueItem syncQueueItem) {
            syncQueueItem.f14207zyhKqkFVOX = this.f14200zyhKqkFVOX;
            this.f14200zyhKqkFVOX = syncQueueItem;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public synchronized void m14175ixm(SyncQueueItem syncQueueItem) {
            SyncQueueItem syncQueueItem2 = this.f14200zyhKqkFVOX;
            if (syncQueueItem2 == null) {
                this.f14200zyhKqkFVOX = syncQueueItem;
                return;
            }
            while (true) {
                SyncQueueItem syncQueueItem3 = syncQueueItem2.f14207zyhKqkFVOX;
                if (syncQueueItem3 == null) {
                    syncQueueItem2.f14207zyhKqkFVOX = syncQueueItem;
                    return;
                }
                syncQueueItem2 = syncQueueItem3;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public synchronized SyncQueueItem m14176zyhKqkFVOX() {
            SyncQueueItem syncQueueItem = this.f14200zyhKqkFVOX;
            if (syncQueueItem == null) {
                return null;
            }
            this.f14200zyhKqkFVOX = syncQueueItem.f14207zyhKqkFVOX;
            return syncQueueItem;
        }
    }

    public static class SyncQueueItem {

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static final Object f14201fZsNJMl = new Object();

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static SyncQueueItem f14202lCixm;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14203EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14204RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14205ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Object f14206puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SyncQueueItem f14207zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f14208jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f14209qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14210oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static SyncQueueItem m14177EcrQTnpuWeUzy(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            SyncQueueItem syncQueueItem;
            synchronized (f14201fZsNJMl) {
                try {
                    syncQueueItem = f14202lCixm;
                    if (syncQueueItem == null) {
                        syncQueueItem = new SyncQueueItem();
                    } else {
                        f14202lCixm = syncQueueItem.f14207zyhKqkFVOX;
                        syncQueueItem.f14207zyhKqkFVOX = null;
                    }
                    syncQueueItem.f14203EcrQTnpuWeUzy = i;
                    syncQueueItem.f14205ixm = i2;
                    syncQueueItem.f14204RSAaYb = i3;
                    syncQueueItem.f14210oBRSAaY = i4;
                    syncQueueItem.f14208jtfZsNJMlC = i5;
                    syncQueueItem.f14209qkFVOXoBRSAaY = i6;
                    syncQueueItem.f14206puWeUzyhK = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return syncQueueItem;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static SyncQueueItem m14178ixm(int i, int i2, Object obj) {
            return m14177EcrQTnpuWeUzy(i, i2, 0, 0, 0, 0, obj);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static SyncQueueItem m14179zyhKqkFVOX(int i, int i2, int i3) {
            return m14177EcrQTnpuWeUzy(i, i2, i3, 0, 0, 0, null);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14180RSAaYb() {
            this.f14207zyhKqkFVOX = null;
            this.f14209qkFVOXoBRSAaY = 0;
            this.f14208jtfZsNJMlC = 0;
            this.f14210oBRSAaY = 0;
            this.f14204RSAaYb = 0;
            this.f14205ixm = 0;
            this.f14203EcrQTnpuWeUzy = 0;
            this.f14206puWeUzyhK = null;
            synchronized (f14201fZsNJMl) {
                try {
                    SyncQueueItem syncQueueItem = f14202lCixm;
                    if (syncQueueItem != null) {
                        this.f14207zyhKqkFVOX = syncQueueItem;
                    }
                    f14202lCixm = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
