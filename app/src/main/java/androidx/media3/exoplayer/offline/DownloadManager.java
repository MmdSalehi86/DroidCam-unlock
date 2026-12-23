package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadManager {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final Requirements f10067qkFVOXoB = new Requirements(1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InternalHandler f10068EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public RequirementsWatcher f10069DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CopyOnWriteArraySet f10070RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f10071fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f10072lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final RequirementsWatcher.Listener f10073ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f10074puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f10075zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public List f10076YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f10077jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f10078qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f10079oBRSAaY;

    public static final class DownloadUpdate {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f10080EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Exception f10081RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f10082ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Download f10083zyhKqkFVOX;

        public DownloadUpdate(Download download, boolean z, List list, Exception exc) {
            this.f10083zyhKqkFVOX = download;
            this.f10080EcrQTnpuWeUzy = z;
            this.f10082ixm = list;
            this.f10081RSAaYb = exc;
        }
    }

    public static final class InternalHandler extends Handler {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final HandlerThread f10084EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f10085DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final DownloaderFactory f10086RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f10087fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f10088lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean f10089qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WritableDownloadIndex f10090ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f10091puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f10092zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f10093YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final ArrayList f10094jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final HashMap f10095qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Handler f10096oBRSAaY;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static int m10604RSAaYb(Download download, Download download2) {
            return Util.m8399zyhKq(download.f10052ixm, download2.f10052ixm);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Download m10606oBRSAaY(Download download, int i, int i2) {
            return new Download(download.f10054zyhKqkFVOX, i, download.f10052ixm, System.currentTimeMillis(), download.f10057oBRSAaY, i2, 0, download.f10053puWeUzyhK);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = 0;
            switch (message.what) {
                case 1:
                    m10622puWeUzyhK(message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 2:
                    m10630OXoBRSAaYbL(message.arg1 != 0);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 3:
                    m10614lCixm(message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 4:
                    m10615sNJMlCixm((String) message.obj, message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 5:
                    m10616DjtfZsNJMl(message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 6:
                    m10619ixm(message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 7:
                    m10607EcrQTnpuWeUzy((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 8:
                    m10631zyhKqkFVOX((String) message.obj);
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 9:
                    m10610EcrQTnpuWeU();
                    i = 1;
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 10:
                    m10608DjtfZs((Task) message.obj);
                    this.f10096oBRSAaY.obtainMessage(2, i, this.f10095qkFVOXoBRSAaY.size()).sendToTarget();
                    return;
                case 11:
                    m10611lCixm((Task) message.obj, Util.m8382hKqkFVOXoB(message.arg1, message.arg2));
                    return;
                case 12:
                    m10624LdHgwGPDjtfZsNJM();
                    return;
                case 13:
                    m10617RSAaYbLdHgwGP();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m10607EcrQTnpuWeUzy(DownloadRequest downloadRequest, int i) {
            Download downloadM10627jtfZsNJMlC = m10627jtfZsNJMlC(downloadRequest.f10114hKqkFVOX, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (downloadM10627jtfZsNJMlC != null) {
                m10618qkFVOXoB(DownloadManager.m10584fZsNJMl(downloadM10627jtfZsNJMlC, downloadRequest, i, jCurrentTimeMillis));
            } else {
                m10618qkFVOXoB(new Download(downloadRequest, i == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i, 0));
            }
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m10608DjtfZs(Task task) {
            String str = task.f10105hKqkFVOX.f10114hKqkFVOX;
            this.f10095qkFVOXoBRSAaY.remove(str);
            boolean z = task.f10099RSAaY;
            if (z) {
                this.f10089qkFVOXoB = false;
            } else {
                int i = this.f10085DjtfZs - 1;
                this.f10085DjtfZs = i;
                if (i == 0) {
                    removeMessages(12);
                }
            }
            if (task.f10100zyhKqkFVO) {
                m10613RSAaY();
                return;
            }
            Exception exc = task.f10097lCixm;
            if (exc != null) {
                Log.m8163RSAaYb("DownloadManager", "Task failed: " + task.f10105hKqkFVOX + ", " + z, exc);
            }
            Download download = (Download) Assertions.m8066oBRSAaY(m10627jtfZsNJMlC(str, false));
            int i2 = download.f10050EcrQTnpuWeUzy;
            if (i2 == 2) {
                Assertions.m8065qkFVOXoBRSAaY(!z);
                m10609fZsNJMl(download, exc);
            } else {
                if (i2 != 5 && i2 != 7) {
                    throw new IllegalStateException();
                }
                Assertions.m8065qkFVOXoBRSAaY(z);
                m10623YbLdHgwGPDjtfZsN(download);
            }
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m10609fZsNJMl(Download download, Exception exc) {
            Download download2 = new Download(download.f10054zyhKqkFVOX, exc == null ? 3 : 4, download.f10052ixm, System.currentTimeMillis(), download.f10057oBRSAaY, download.f10055jtfZsNJMlC, exc == null ? 0 : 1, download.f10053puWeUzyhK);
            this.f10094jtfZsNJMlC.remove(m10629qkFVOXoBRSAaY(download2.f10054zyhKqkFVOX.f10114hKqkFVOX));
            try {
                this.f10090ixm.mo10560RSAaYb(download2);
            } catch (IOException e) {
                Log.m8163RSAaYb("DownloadManager", "Failed to update index.", e);
            }
            this.f10096oBRSAaY.obtainMessage(3, new DownloadUpdate(download2, false, new ArrayList(this.f10094jtfZsNJMlC), exc)).sendToTarget();
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final void m10610EcrQTnpuWeU() {
            ArrayList arrayList = new ArrayList();
            try {
                DownloadCursor downloadCursorMo10565zyhKqkFVOX = this.f10090ixm.mo10565zyhKqkFVOX(3, 4);
                while (downloadCursorMo10565zyhKqkFVOX.moveToNext()) {
                    try {
                        arrayList.add(downloadCursorMo10565zyhKqkFVOX.mo10570YbLdHgwG());
                    } catch (Throwable th) {
                        if (downloadCursorMo10565zyhKqkFVOX != null) {
                            try {
                                downloadCursorMo10565zyhKqkFVOX.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                downloadCursorMo10565zyhKqkFVOX.close();
            } catch (IOException unused) {
                Log.m8165ixm("DownloadManager", "Failed to load downloads.");
            }
            for (int i = 0; i < this.f10094jtfZsNJMlC.size(); i++) {
                ArrayList arrayList2 = this.f10094jtfZsNJMlC;
                arrayList2.set(i, m10606oBRSAaY((Download) arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f10094jtfZsNJMlC.add(m10606oBRSAaY((Download) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f10094jtfZsNJMlC, new zyhKqkFVOX());
            try {
                this.f10090ixm.mo10558EcrQTnpuWeUzy();
            } catch (IOException e) {
                Log.m8163RSAaYb("DownloadManager", "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f10094jtfZsNJMlC);
            for (int i3 = 0; i3 < this.f10094jtfZsNJMlC.size(); i3++) {
                this.f10096oBRSAaY.obtainMessage(3, new DownloadUpdate((Download) this.f10094jtfZsNJMlC.get(i3), false, arrayList3, null)).sendToTarget();
            }
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m10611lCixm(Task task, long j) {
            Download download = (Download) Assertions.m8066oBRSAaY(m10627jtfZsNJMlC(task.f10105hKqkFVOX.f10114hKqkFVOX, false));
            if (j == download.f10057oBRSAaY || j == -1) {
                return;
            }
            m10618qkFVOXoB(new Download(download.f10054zyhKqkFVOX, download.f10050EcrQTnpuWeUzy, download.f10052ixm, System.currentTimeMillis(), j, download.f10055jtfZsNJMlC, download.f10056qkFVOXoBRSAaY, download.f10053puWeUzyhK));
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final void m10612VOXoBRSAa(Task task) {
            if (task != null) {
                Assertions.m8065qkFVOXoBRSAaY(!task.f10099RSAaY);
                task.m10642jtfZsNJMlC(false);
            }
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final void m10613RSAaY() {
            int i = 0;
            for (int i2 = 0; i2 < this.f10094jtfZsNJMlC.size(); i2++) {
                Download download = (Download) this.f10094jtfZsNJMlC.get(i2);
                Task taskM10632hKqkFVOX = (Task) this.f10095qkFVOXoBRSAaY.get(download.f10054zyhKqkFVOX.f10114hKqkFVOX);
                int i3 = download.f10050EcrQTnpuWeUzy;
                if (i3 == 0) {
                    taskM10632hKqkFVOX = m10632hKqkFVOX(taskM10632hKqkFVOX, download);
                } else if (i3 == 1) {
                    m10612VOXoBRSAa(taskM10632hKqkFVOX);
                } else if (i3 == 2) {
                    Assertions.m8066oBRSAaY(taskM10632hKqkFVOX);
                    m10626AaYbLdHgwGPDjtfZ(taskM10632hKqkFVOX, download, i);
                } else {
                    if (i3 != 5 && i3 != 7) {
                        throw new IllegalStateException();
                    }
                    m10621EcrQTnpuWeUz(taskM10632hKqkFVOX, download);
                }
                if (taskM10632hKqkFVOX != null && !taskM10632hKqkFVOX.f10099RSAaY) {
                    i++;
                }
            }
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final void m10614lCixm(int i) {
            this.f10091puWeUzyhK = i;
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public final void m10615sNJMlCixm(String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f10094jtfZsNJMlC.size(); i2++) {
                    m10628xm((Download) this.f10094jtfZsNJMlC.get(i2), i);
                }
                try {
                    this.f10090ixm.mo10564puWeUzyhK(i);
                } catch (IOException e) {
                    Log.m8163RSAaYb("DownloadManager", "Failed to set manual stop reason", e);
                }
            } else {
                Download downloadM10627jtfZsNJMlC = m10627jtfZsNJMlC(str, false);
                if (downloadM10627jtfZsNJMlC != null) {
                    m10628xm(downloadM10627jtfZsNJMlC, i);
                } else {
                    try {
                        this.f10090ixm.mo10563ixm(str, i);
                    } catch (IOException e2) {
                        Log.m8163RSAaYb("DownloadManager", "Failed to set manual stop reason: " + str, e2);
                    }
                }
            }
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final void m10616DjtfZsNJMl(int i) {
            this.f10087fZsNJMl = i;
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m10617RSAaYbLdHgwGP() {
            Iterator it = this.f10095qkFVOXoBRSAaY.values().iterator();
            while (it.hasNext()) {
                ((Task) it.next()).m10642jtfZsNJMlC(true);
            }
            try {
                this.f10090ixm.mo10569oBRSAaY();
            } catch (IOException e) {
                Log.m8163RSAaYb("DownloadManager", "Failed to update index.", e);
            }
            this.f10094jtfZsNJMlC.clear();
            this.f10084EcrQTnpuWeUzy.quit();
            synchronized (this) {
                this.f10092zyhKqkFVOX = true;
                notifyAll();
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final Download m10618qkFVOXoB(Download download) {
            int i = download.f10050EcrQTnpuWeUzy;
            Assertions.m8065qkFVOXoBRSAaY((i == 3 || i == 4) ? false : true);
            int iM10629qkFVOXoBRSAaY = m10629qkFVOXoBRSAaY(download.f10054zyhKqkFVOX.f10114hKqkFVOX);
            if (iM10629qkFVOXoBRSAaY == -1) {
                this.f10094jtfZsNJMlC.add(download);
                Collections.sort(this.f10094jtfZsNJMlC, new zyhKqkFVOX());
            } else {
                boolean z = download.f10052ixm != ((Download) this.f10094jtfZsNJMlC.get(iM10629qkFVOXoBRSAaY)).f10052ixm;
                this.f10094jtfZsNJMlC.set(iM10629qkFVOXoBRSAaY, download);
                if (z) {
                    Collections.sort(this.f10094jtfZsNJMlC, new zyhKqkFVOX());
                }
            }
            try {
                this.f10090ixm.mo10560RSAaYb(download);
            } catch (IOException e) {
                Log.m8163RSAaYb("DownloadManager", "Failed to update index.", e);
            }
            this.f10096oBRSAaY.obtainMessage(3, new DownloadUpdate(download, false, new ArrayList(this.f10094jtfZsNJMlC), null)).sendToTarget();
            return download;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final void m10619ixm(int i) {
            this.f10093YbLdHgwGPDjtfZsN = i;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m10620ixm() {
            return !this.f10088lCixm && this.f10091puWeUzyhK == 0;
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final void m10621EcrQTnpuWeUz(Task task, Download download) {
            if (task != null) {
                if (task.f10099RSAaY) {
                    return;
                }
                task.m10642jtfZsNJMlC(false);
            } else {
                if (this.f10089qkFVOXoB) {
                    return;
                }
                Task task2 = new Task(download.f10054zyhKqkFVOX, this.f10086RSAaYb.mo10574zyhKqkFVOX(download.f10054zyhKqkFVOX), download.f10053puWeUzyhK, true, this.f10093YbLdHgwGPDjtfZsN, this);
                this.f10095qkFVOXoBRSAaY.put(download.f10054zyhKqkFVOX.f10114hKqkFVOX, task2);
                this.f10089qkFVOXoB = true;
                task2.start();
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m10623YbLdHgwGPDjtfZsN(Download download) {
            if (download.f10050EcrQTnpuWeUzy == 7) {
                int i = download.f10055jtfZsNJMlC;
                m10625zyhKq(download, i == 0 ? 0 : 1, i);
                m10613RSAaY();
            } else {
                this.f10094jtfZsNJMlC.remove(m10629qkFVOXoBRSAaY(download.f10054zyhKqkFVOX.f10114hKqkFVOX));
                try {
                    this.f10090ixm.mo10567qkFVOXoBRSAaY(download.f10054zyhKqkFVOX.f10114hKqkFVOX);
                } catch (IOException unused) {
                    Log.m8165ixm("DownloadManager", "Failed to remove from database");
                }
                this.f10096oBRSAaY.obtainMessage(3, new DownloadUpdate(download, true, new ArrayList(this.f10094jtfZsNJMlC), null)).sendToTarget();
            }
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final void m10624LdHgwGPDjtfZsNJM() {
            for (int i = 0; i < this.f10094jtfZsNJMlC.size(); i++) {
                Download download = (Download) this.f10094jtfZsNJMlC.get(i);
                if (download.f10050EcrQTnpuWeUzy == 2) {
                    try {
                        this.f10090ixm.mo10560RSAaYb(download);
                    } catch (IOException e) {
                        Log.m8163RSAaYb("DownloadManager", "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(12, 5000L);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final Download m10625zyhKq(Download download, int i, int i2) {
            Assertions.m8065qkFVOXoBRSAaY((i == 3 || i == 4) ? false : true);
            return m10618qkFVOXoB(m10606oBRSAaY(download, i, i2));
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final void m10626AaYbLdHgwGPDjtfZ(Task task, Download download, int i) {
            Assertions.m8065qkFVOXoBRSAaY(!task.f10099RSAaY);
            if (!m10620ixm() || i >= this.f10087fZsNJMl) {
                m10625zyhKq(download, 0, 0);
                task.m10642jtfZsNJMlC(false);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Download m10627jtfZsNJMlC(String str, boolean z) {
            int iM10629qkFVOXoBRSAaY = m10629qkFVOXoBRSAaY(str);
            if (iM10629qkFVOXoBRSAaY != -1) {
                return (Download) this.f10094jtfZsNJMlC.get(iM10629qkFVOXoBRSAaY);
            }
            if (!z) {
                return null;
            }
            try {
                return this.f10090ixm.mo10566jtfZsNJMlC(str);
            } catch (IOException e) {
                Log.m8163RSAaYb("DownloadManager", "Failed to load download: " + str, e);
                return null;
            }
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final void m10628xm(Download download, int i) {
            if (i == 0) {
                if (download.f10050EcrQTnpuWeUzy == 1) {
                    m10625zyhKq(download, 0, 0);
                }
            } else if (i != download.f10055jtfZsNJMlC) {
                int i2 = download.f10050EcrQTnpuWeUzy;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                m10618qkFVOXoB(new Download(download.f10054zyhKqkFVOX, i2, download.f10052ixm, System.currentTimeMillis(), download.f10057oBRSAaY, i, 0, download.f10053puWeUzyhK));
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int m10629qkFVOXoBRSAaY(String str) {
            for (int i = 0; i < this.f10094jtfZsNJMlC.size(); i++) {
                if (((Download) this.f10094jtfZsNJMlC.get(i)).f10054zyhKqkFVOX.f10114hKqkFVOX.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m10630OXoBRSAaYbL(boolean z) {
            this.f10088lCixm = z;
            m10613RSAaY();
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m10631zyhKqkFVOX(String str) {
            Download downloadM10627jtfZsNJMlC = m10627jtfZsNJMlC(str, true);
            if (downloadM10627jtfZsNJMlC != null) {
                m10625zyhKq(downloadM10627jtfZsNJMlC, 5, 0);
                m10613RSAaY();
            } else {
                Log.m8165ixm("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Task m10632hKqkFVOX(Task task, Download download) {
            if (task != null) {
                Assertions.m8065qkFVOXoBRSAaY(!task.f10099RSAaY);
                task.m10642jtfZsNJMlC(false);
                return task;
            }
            if (!m10620ixm() || this.f10085DjtfZs >= this.f10087fZsNJMl) {
                return null;
            }
            Download downloadM10625zyhKq = m10625zyhKq(download, 2, 0);
            Task task2 = new Task(downloadM10625zyhKq.f10054zyhKqkFVOX, this.f10086RSAaYb.mo10574zyhKqkFVOX(downloadM10625zyhKq.f10054zyhKqkFVOX), downloadM10625zyhKq.f10053puWeUzyhK, false, this.f10093YbLdHgwGPDjtfZsN, this);
            this.f10095qkFVOXoBRSAaY.put(downloadM10625zyhKq.f10054zyhKqkFVOX.f10114hKqkFVOX, task2);
            int i = this.f10085DjtfZs;
            this.f10085DjtfZs = i + 1;
            if (i == 0) {
                sendEmptyMessageDelayed(12, 5000L);
            }
            task2.start();
            return task2;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m10622puWeUzyhK(int i) {
            this.f10091puWeUzyhK = i;
            DownloadCursor downloadCursorMo10565zyhKqkFVOX = null;
            try {
                try {
                    this.f10090ixm.mo10569oBRSAaY();
                    downloadCursorMo10565zyhKqkFVOX = this.f10090ixm.mo10565zyhKqkFVOX(0, 1, 2, 5, 7);
                    while (downloadCursorMo10565zyhKqkFVOX.moveToNext()) {
                        this.f10094jtfZsNJMlC.add(downloadCursorMo10565zyhKqkFVOX.mo10570YbLdHgwG());
                    }
                } catch (IOException e) {
                    Log.m8163RSAaYb("DownloadManager", DkmxfR.TxAPKhfiiin, e);
                    this.f10094jtfZsNJMlC.clear();
                }
                Util.m8373qkFVOXoB(downloadCursorMo10565zyhKqkFVOX);
                this.f10096oBRSAaY.obtainMessage(1, new ArrayList(this.f10094jtfZsNJMlC)).sendToTarget();
                m10613RSAaY();
            } catch (Throwable th) {
                Util.m8373qkFVOXoB(downloadCursorMo10565zyhKqkFVOX);
                throw th;
            }
        }
    }

    public interface Listener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo10633EcrQTnpuWeUzy(DownloadManager downloadManager, Requirements requirements, int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        void mo10634ixm(DownloadManager downloadManager, boolean z);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo10635zyhKqkFVOX(DownloadManager downloadManager, boolean z);
    }

    public static class Task extends Thread implements Downloader.ProgressListener {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public Exception f10097lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final DownloadProgress f10098VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final boolean f10099RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public volatile boolean f10100zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public long f10101ZsNJMlCixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Downloader f10102EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f10103LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public volatile InternalHandler f10104jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final DownloadRequest f10105hKqkFVOX;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static int m10639qkFVOXoBRSAaY(int i) {
            return Math.min((i - 1) * 1000, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f10099RSAaY) {
                    this.f10102EcrQTnpuWeUz.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.f10100zyhKqkFVO) {
                        try {
                            this.f10102EcrQTnpuWeUz.mo10679zyhKqkFVOX(this);
                            break;
                        } catch (IOException e) {
                            if (!this.f10100zyhKqkFVO) {
                                long j2 = this.f10098VOXoBRSAa.f10107zyhKqkFVOX;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                i++;
                                if (i > this.f10103LdHgwGPDjtfZsNJM) {
                                    throw e;
                                }
                                Thread.sleep(m10639qkFVOXoBRSAaY(i));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.f10097lCixm = e2;
            }
            InternalHandler internalHandler = this.f10104jtfZsNJMlC;
            if (internalHandler != null) {
                internalHandler.obtainMessage(10, this).sendToTarget();
            }
        }

        @Override // androidx.media3.exoplayer.offline.Downloader.ProgressListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo10641zyhKqkFVOX(long j, long j2, float f) {
            this.f10098VOXoBRSAa.f10107zyhKqkFVOX = j2;
            this.f10098VOXoBRSAa.f10106EcrQTnpuWeUzy = f;
            if (j != this.f10101ZsNJMlCixm) {
                this.f10101ZsNJMlCixm = j;
                InternalHandler internalHandler = this.f10104jtfZsNJMlC;
                if (internalHandler != null) {
                    internalHandler.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m10642jtfZsNJMlC(boolean z) {
            if (z) {
                this.f10104jtfZsNJMlC = null;
            }
            if (this.f10100zyhKqkFVO) {
                return;
            }
            this.f10100zyhKqkFVO = true;
            this.f10102EcrQTnpuWeUz.cancel();
            interrupt();
        }

        public Task(DownloadRequest downloadRequest, Downloader downloader, DownloadProgress downloadProgress, boolean z, int i, InternalHandler internalHandler) {
            this.f10105hKqkFVOX = downloadRequest;
            this.f10102EcrQTnpuWeUz = downloader;
            this.f10098VOXoBRSAa = downloadProgress;
            this.f10099RSAaY = z;
            this.f10103LdHgwGPDjtfZsNJM = i;
            this.f10104jtfZsNJMlC = internalHandler;
            this.f10101ZsNJMlCixm = -1L;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Download m10584fZsNJMl(Download download, DownloadRequest downloadRequest, int i, long j) {
        int i2 = download.f10050EcrQTnpuWeUzy;
        long j2 = (i2 == 5 || download.m10576ixm()) ? j : download.f10052ixm;
        int i3 = 7;
        if (i2 != 5 && i2 != 7) {
            i3 = i != 0 ? 1 : 0;
        }
        return new Download(download.f10054zyhKqkFVOX.m10644zyhKqkFVOX(downloadRequest), i3, j2, j, -1L, i, 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m10585EcrQTnpuWeUzy(Listener listener) {
        Assertions.m8066oBRSAaY(listener);
        this.f10070RSAaYb.add(listener);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m10586DjtfZs(RequirementsWatcher requirementsWatcher, int i) {
        Requirements requirementsM10727jtfZsNJMlC = requirementsWatcher.m10727jtfZsNJMlC();
        if (this.f10072lCixm != i) {
            this.f10072lCixm = i;
            this.f10079oBRSAaY++;
            this.f10068EcrQTnpuWeUzy.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zM10593ixm = m10593ixm();
        Iterator it = this.f10070RSAaYb.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo10633EcrQTnpuWeUzy(this, requirementsM10727jtfZsNJMlC, i);
        }
        if (zM10593ixm) {
            m10597YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m10587RSAaYb() {
        return this.f10074puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m10588EcrQTnpuWeU() {
        m10602zyhKqkFVOX(false);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m10589lCixm() {
        return this.f10071fZsNJMl;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m10590DjtfZsNJMl(String str, int i) {
        this.f10079oBRSAaY++;
        this.f10068EcrQTnpuWeUzy.obtainMessage(4, i, 0, str).sendToTarget();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m10591RSAaYbLdHgwGP(String str) {
        this.f10079oBRSAaY++;
        this.f10068EcrQTnpuWeUzy.obtainMessage(8, str).sendToTarget();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m10592qkFVOXoB() {
        m10602zyhKqkFVOX(true);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m10593ixm() {
        boolean z;
        if (!this.f10074puWeUzyhK && this.f10072lCixm != 0) {
            int i = 0;
            while (true) {
                if (i >= this.f10076YbLdHgwGPDjtfZsN.size()) {
                    z = false;
                    break;
                }
                if (((Download) this.f10076YbLdHgwGPDjtfZsN.get(i)).f10050EcrQTnpuWeUzy == 0) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = this.f10071fZsNJMl != z;
        this.f10071fZsNJMl = z;
        return z2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public List m10594ixm() {
        return this.f10076YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m10595puWeUzyhK() {
        return this.f10078qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m10596zyhKqkFVOX(DownloadRequest downloadRequest, int i) {
        this.f10079oBRSAaY++;
        this.f10068EcrQTnpuWeUzy.obtainMessage(7, i, 0, downloadRequest).sendToTarget();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m10597YbLdHgwGPDjtfZsN() {
        Iterator it = this.f10070RSAaYb.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo10635zyhKqkFVOX(this, this.f10071fZsNJMl);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m10598zyhKq() {
        this.f10079oBRSAaY++;
        this.f10068EcrQTnpuWeUzy.obtainMessage(9).sendToTarget();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Requirements m10599jtfZsNJMlC() {
        return this.f10069DjtfZs.m10727jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m10600qkFVOXoBRSAaY() {
        return this.f10077jtfZsNJMlC == 0 && this.f10079oBRSAaY == 0;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m10601OXoBRSAaYbL(Requirements requirements) {
        if (requirements.equals(this.f10069DjtfZs.m10727jtfZsNJMlC())) {
            return;
        }
        this.f10069DjtfZs.m10723fZsNJMl();
        RequirementsWatcher requirementsWatcher = new RequirementsWatcher(this.f10075zyhKqkFVOX, this.f10073ixm, requirements);
        this.f10069DjtfZs = requirementsWatcher;
        m10586DjtfZs(this.f10069DjtfZs, requirementsWatcher.m10724lCixm());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m10602zyhKqkFVOX(boolean z) {
        if (this.f10074puWeUzyhK == z) {
            return;
        }
        this.f10074puWeUzyhK = z;
        this.f10079oBRSAaY++;
        this.f10068EcrQTnpuWeUzy.obtainMessage(2, z ? 1 : 0, 0).sendToTarget();
        boolean zM10593ixm = m10593ixm();
        Iterator it = this.f10070RSAaYb.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).mo10634ixm(this, z);
        }
        if (zM10593ixm) {
            m10597YbLdHgwGPDjtfZsN();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m10603oBRSAaY() {
        return this.f10072lCixm;
    }
}
