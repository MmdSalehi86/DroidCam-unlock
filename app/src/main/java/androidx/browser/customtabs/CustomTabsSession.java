package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm;
import com.dev47apps.obsdroidcam.InterfaceC2399m;
import com.dev47apps.obsdroidcam.InterfaceC2508NJMlC;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class CustomTabsSession {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC2508NJMlC f1952EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ComponentName f1953RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC1661sNJMlCixm f1954ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f1955zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PendingIntent f1956oBRSAaY;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$1, reason: invalid class name */
    public class AnonymousClass1 extends InterfaceC2399m.zyhKqkFVOX {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ EngagementSignalsCallback f1958EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Handler f1959hKqkFVOX = new Handler(Looper.getMainLooper());

        public AnonymousClass1(EngagementSignalsCallback engagementSignalsCallback) {
            this.f1958EcrQTnpuWeUz = engagementSignalsCallback;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onGreatestScrollPercentageIncreased(final int i, final Bundle bundle) {
            Handler handler = this.f1959hKqkFVOX;
            final EngagementSignalsCallback engagementSignalsCallback = this.f1958EcrQTnpuWeUz;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onGreatestScrollPercentageIncreased(i, bundle);
                }
            });
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onSessionEnded(final boolean z, final Bundle bundle) {
            Handler handler = this.f1959hKqkFVOX;
            final EngagementSignalsCallback engagementSignalsCallback = this.f1958EcrQTnpuWeUz;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onSessionEnded(z, bundle);
                }
            });
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onVerticalScrollEvent(final boolean z, final Bundle bundle) {
            Handler handler = this.f1959hKqkFVOX;
            final EngagementSignalsCallback engagementSignalsCallback = this.f1958EcrQTnpuWeUz;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onVerticalScrollEvent(z, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$2, reason: invalid class name */
    class AnonymousClass2 extends InterfaceC2399m.zyhKqkFVOX {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ EngagementSignalsCallback f1960EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Executor f1961hKqkFVOX;

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onGreatestScrollPercentageIncreased(final int i, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f1961hKqkFVOX;
                final EngagementSignalsCallback engagementSignalsCallback = this.f1960EcrQTnpuWeUz;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onGreatestScrollPercentageIncreased(i, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onSessionEnded(final boolean z, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f1961hKqkFVOX;
                final EngagementSignalsCallback engagementSignalsCallback = this.f1960EcrQTnpuWeUz;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onSessionEnded(z, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2399m
        public void onVerticalScrollEvent(final boolean z, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f1961hKqkFVOX;
                final EngagementSignalsCallback engagementSignalsCallback = this.f1960EcrQTnpuWeUz;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onVerticalScrollEvent(z, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static class MockSession extends InterfaceC2508NJMlC.zyhKqkFVOX {
        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮TⴝnᩔÌ㔃p㝟u㭉WឨõᩈeフU㽧ÈべÉᎪÚⲬz㖤ûὝy */
        public boolean mo1738vIEcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᑯî㣧QᔼøᝂTᾩn㔟Ìᰍp㑈uဎWᐮõ㺀e㶋U㣶È㱑É㐄ÚάzᶊûᎱy㢶Å㪋Ã㘔ÄὺïⳔÝጞhၡô㱴KὢÏ */
        public boolean mo1739QTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y */
        public boolean mo1741EcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᣣZ㤼è㘪Ù㴪sᅑN㸒J㽟ÀጲðⅪM㕌éᒢúᣅlᛋþ㐺ùᐎò㙋ÿᔴC㓳µ㽴ñᩑåⴳi㩌x */
        public boolean mo1742ZsNJMlCix(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, int i, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᵗªᇪºṕEῡc㖧r㲸îⴘQ㩹ø㫹T㡓nᒋÌếpᦾuỷWὼõ㹐e㺻U㐨ÈẢÉဏÚ㯖zἨûᏫy㿧ÅㇲÃ㾄Ä㫴ïᜟÝⷔh㤹ôၵK */
        public boolean mo1743EcrQTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, int i, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ */
        public boolean mo1744MlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, IBinder iBinder, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ⷖu㙠W㶐õᵻeᦢUⴂÈᘏÉ〣Ú㥾zᨤû㙰yṌÅ㒖ÃㆇÄ㲁ïㄼÝὐh㖞ôᎻKⶈÏ㔩ÂዚqၸÍ㵕k㟫F */
        public boolean mo1745uWeUzyhKqkF(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ㅸÍ㬟kₙFቘVḸçᅉOከÕⴽØ㣕X㠠Þ㵆öሁÒᖣäᲱoᥢBᚗí㡋üⷓÎ㥫Ô㕬ý㻻R㺗SくAᇮÑとa㣤ê㞄ã㟵æⱀYᮉÐ㑩b㞍Ó */
        public int mo1746kFVOXoBRSAaYb(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle) {
            return 0;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㡴hᄙô㘝KⳝÏ㼷Â㿂q㱖ÍヺkᙧF㫞V㽤çⁱO㠮ÕⴝØᩔX㔃Þ㝟ö㭉ÒឨäᩈoフB㽧íべüᎪÎⲬÔ㖤ýὝRᾍSⴣA㶑Ñ */
        public boolean mo1747hKqkFVOXoBRSA(long j) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㧛µᢠñㆌå㱡iᄤxሶm㶄ËỐë㒫ᎆᦅῚᐠㆸἠἥᤜሮ㐓ᝎⴸ㴠ⷒᲽᮐ㶆ឆẬ */
        public boolean mo1748ixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ */
        public Bundle mo1749EcrQTnpuWeU(String str, Bundle bundle) {
            return null;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅 */
        public boolean mo1751NJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㻷Z㡝èዖÙ㔖sᚠNၾJ㺟À㔴ð㵣M㘧éㄴú㸖lⷕþჱù㨽ò */
        public boolean mo1752ZsNJMl(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle, List list) {
            return false;
        }
    }

    public static class PendingSession {
    }

    public CustomTabsSession(InterfaceC2508NJMlC interfaceC2508NJMlC, InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, ComponentName componentName, PendingIntent pendingIntent) {
        this.f1952EcrQTnpuWeUzy = interfaceC2508NJMlC;
        this.f1954ixm = interfaceC1661sNJMlCixm;
        this.f1953RSAaYb = componentName;
        this.f1956oBRSAaY = pendingIntent;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bundle m1754EcrQTnpuWeUzy(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m1762zyhKqkFVOX(bundle2);
        return bundle2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m1755DjtfZs(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundleM1756RSAaYb = m1756RSAaYb(uri2);
            if (bundleM1756RSAaYb == null) {
                return this.f1952EcrQTnpuWeUzy.mo1741EcrQTnpuWeUzy(this.f1954ixm, uri);
            }
            bundle.putAll(bundleM1756RSAaYb);
            return this.f1952EcrQTnpuWeUzy.mo1738vIEcrQTnpuWeUzy(this.f1954ixm, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Bundle m1756RSAaYb(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f1956oBRSAaY != null) {
            m1762zyhKqkFVOX(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m1757fZsNJMl(String str, Bundle bundle) {
        int iMo1746kFVOXoBRSAaYb;
        Bundle bundleM1754EcrQTnpuWeUzy = m1754EcrQTnpuWeUzy(bundle);
        synchronized (this.f1955zyhKqkFVOX) {
            try {
                try {
                    iMo1746kFVOXoBRSAaYb = this.f1952EcrQTnpuWeUzy.mo1746kFVOXoBRSAaYb(this.f1954ixm, str, bundleM1754EcrQTnpuWeUzy);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iMo1746kFVOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m1758lCixm(Uri uri, Bundle bundle, List list) {
        try {
            return this.f1952EcrQTnpuWeUzy.mo1752ZsNJMl(this.f1954ixm, uri, m1754EcrQTnpuWeUzy(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m1759qkFVOXoB(EngagementSignalsCallback engagementSignalsCallback, Bundle bundle) {
        try {
            return this.f1952EcrQTnpuWeUzy.mo1744MlCixm(this.f1954ixm, m1760ixm(engagementSignalsCallback).asBinder(), m1754EcrQTnpuWeUzy(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC2399m.zyhKqkFVOX m1760ixm(EngagementSignalsCallback engagementSignalsCallback) {
        return new AnonymousClass1(engagementSignalsCallback);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m1761puWeUzyhK(Bundle bundle) {
        try {
            return this.f1952EcrQTnpuWeUzy.mo1751NJMlCixm(this.f1954ixm, m1754EcrQTnpuWeUzy(bundle));
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1762zyhKqkFVOX(Bundle bundle) {
        PendingIntent pendingIntent = this.f1956oBRSAaY;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m1763YbLdHgwGPDjtfZsN(Uri uri) {
        return m1755DjtfZs(uri, null, new Bundle());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m1764zyhKq(int i, Uri uri, Bundle bundle) {
        if (i >= 1 && i <= 2) {
            try {
                return this.f1952EcrQTnpuWeUzy.mo1742ZsNJMlCix(this.f1954ixm, i, uri, m1754EcrQTnpuWeUzy(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ComponentName m1765jtfZsNJMlC() {
        return this.f1953RSAaYb;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public PendingIntent m1766qkFVOXoBRSAaY() {
        return this.f1956oBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public IBinder m1767oBRSAaY() {
        return this.f1954ixm.asBinder();
    }
}
