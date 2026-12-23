package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.core.app.NotificationManagerCompat;
import com.dev47apps.obsdroidcam.ZsNJM;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public NotificationManager f2006hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f2005EcrQTnpuWeUz = -1;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ZsNJM.zyhKqkFVOX f2004VOXoBRSAa = new ZsNJM.zyhKqkFVOX() { // from class: androidx.browser.trusted.TrustedWebActivityService.1
        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: ᓷÛ㵵f㝤Áቶà㟋Z㯢èᬳÙ㷑s〹N㴽J㨢Àᦖð㩜MᲶéცúᙙlㇰþ㬱ùℐò㕋ÿ㝒Cㄅµ㝁ñᐗåぜiᣂxⅎm㫂Ë㽘ë㿚ᣰᲨᒬᣳ, reason: contains not printable characters */
        public Bundle mo1814fZsNJMlCixm(Bundle bundle) {
            m1815AaYbLdH();
            TrustedWebActivityServiceConnection.NotifyNotificationArgs notifyNotificationArgsM1827zyhKqkFVOX = TrustedWebActivityServiceConnection.NotifyNotificationArgs.m1827zyhKqkFVOX(bundle);
            return new TrustedWebActivityServiceConnection.ResultArgs(TrustedWebActivityService.this.m1807fZsNJMl(notifyNotificationArgsM1827zyhKqkFVOX.f2018zyhKqkFVOX, notifyNotificationArgsM1827zyhKqkFVOX.f2015EcrQTnpuWeUzy, notifyNotificationArgsM1827zyhKqkFVOX.f2017ixm, notifyNotificationArgsM1827zyhKqkFVOX.f2016RSAaYb)).m1828zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public final void m1815AaYbLdH() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            if (trustedWebActivityService.f2005EcrQTnpuWeUz == -1) {
                String[] packagesForUid = trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                Token tokenLoad = TrustedWebActivityService.this.m1809ixm().load();
                PackageManager packageManager = TrustedWebActivityService.this.getPackageManager();
                if (tokenLoad != null) {
                    for (String str : packagesForUid) {
                        if (tokenLoad.m1794zyhKqkFVOX(str, packageManager)) {
                            TrustedWebActivityService.this.f2005EcrQTnpuWeUz = Binder.getCallingUid();
                            break;
                        }
                    }
                }
            }
            if (TrustedWebActivityService.this.f2005EcrQTnpuWeUz != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: អgጿw㥂áᅲG㴵P㳫D㝕jᱷÇ㩏tሖâᕓÛሹfᢇÁ㣈à, reason: contains not printable characters */
        public void mo1816gwGPDjtf(Bundle bundle) {
            m1815AaYbLdH();
            TrustedWebActivityServiceConnection.CancelNotificationArgs cancelNotificationArgsM1825zyhKqkFVOX = TrustedWebActivityServiceConnection.CancelNotificationArgs.m1825zyhKqkFVOX(bundle);
            TrustedWebActivityService.this.m1813oBRSAaY(cancelNotificationArgsM1825zyhKqkFVOX.f2013zyhKqkFVOX, cancelNotificationArgsM1825zyhKqkFVOX.f2012EcrQTnpuWeUzy);
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
        public Bundle mo1817xm() {
            m1815AaYbLdH();
            return new TrustedWebActivityServiceConnection.ActiveNotificationsArgs(TrustedWebActivityService.this.m1812qkFVOXoBRSAaY()).m1824zyhKqkFVOX();
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: ᨌkἳF㥆V㘷ç㳓OᶇÕᒧØ㮮XᲕÞᳺöធÒᡉä㶎oᶐBᡩí㟳üᦡÎᠣÔチý㸄R㡵S㕨A, reason: contains not printable characters */
        public Bundle mo1818kFVOXoBRSA(Bundle bundle) {
            m1815AaYbLdH();
            return new TrustedWebActivityServiceConnection.ResultArgs(TrustedWebActivityService.this.m1806RSAaYb(TrustedWebActivityServiceConnection.NotificationsEnabledArgs.m1826zyhKqkFVOX(bundle).f2014zyhKqkFVOX)).m1828zyhKqkFVOX();
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: Ⅶé㨤úᶴl㖿þἱùὟò㪸ÿⅱCⱪµクñ㯯åẵi㐬x㤯mᖕËᅱë㜓ᚑ㽒ᢍブᑻᝣⰩᦑⰋᓴᨠ㚡㵐㡘ᑣ㪕ㆺㄝ, reason: contains not printable characters */
        public Bundle mo1819lCixm() {
            m1815AaYbLdH();
            return TrustedWebActivityService.this.m1810puWeUzyhK();
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: 㘳ãⴕæᚘYᓘÐ㙆b㨪Ó㖫L㳳dᣚHᓧì㖥g㸕wᐺá, reason: contains not printable characters */
        public Bundle mo1820YbLdHgw(String str, Bundle bundle, IBinder iBinder) {
            m1815AaYbLdH();
            return TrustedWebActivityService.this.m1811jtfZsNJMlC(str, bundle, TrustedWebActivityCallbackRemote.m1803zyhKqkFVOX(iBinder));
        }

        @Override // com.dev47apps.obsdroidcam.ZsNJM
        /* JADX INFO: renamed from: 㙧Òᛎä㾥oⷉBᕺí㡹üㄢÎ㱍Ôⶁý㲄RⳡS㻃A㨘Ñᦗaこêᕻãᛂæ, reason: contains not printable characters */
        public int mo1821oBRSAa() {
            m1815AaYbLdH();
            return TrustedWebActivityService.this.m1808lCixm();
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m1804zyhKqkFVOX(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f2004VOXoBRSAa;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f2006hKqkFVOX = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f2005EcrQTnpuWeUz = -1;
        return super.onUnbind(intent);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m1805EcrQTnpuWeUzy() {
        if (this.f2006hKqkFVOX == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m1806RSAaYb(String str) {
        m1805EcrQTnpuWeUzy();
        if (!NotificationManagerCompat.m3912EcrQTnpuWeUzy(this).m3914zyhKqkFVOX()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return NotificationApiHelperForO.m1786EcrQTnpuWeUzy(this.f2006hKqkFVOX, m1804zyhKqkFVOX(str));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m1807fZsNJMl(String str, int i, Notification notification, String str2) {
        m1805EcrQTnpuWeUzy();
        if (!NotificationManagerCompat.m3912EcrQTnpuWeUzy(this).m3914zyhKqkFVOX()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strM1804zyhKqkFVOX = m1804zyhKqkFVOX(str2);
            notification = NotificationApiHelperForO.m1787zyhKqkFVOX(this, this.f2006hKqkFVOX, notification, strM1804zyhKqkFVOX, str2);
            if (!NotificationApiHelperForO.m1786EcrQTnpuWeUzy(this.f2006hKqkFVOX, strM1804zyhKqkFVOX)) {
                return false;
            }
        }
        this.f2006hKqkFVOX.notify(str, i, notification);
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m1808lCixm() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract TokenStore m1809ixm();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Bundle m1810puWeUzyhK() {
        int iM1808lCixm = m1808lCixm();
        Bundle bundle = new Bundle();
        if (iM1808lCixm == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), iM1808lCixm));
        return bundle;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Bundle m1811jtfZsNJMlC(String str, Bundle bundle, TrustedWebActivityCallbackRemote trustedWebActivityCallbackRemote) {
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Parcelable[] m1812qkFVOXoBRSAaY() {
        m1805EcrQTnpuWeUzy();
        return NotificationApiHelperForM.m1785zyhKqkFVOX(this.f2006hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m1813oBRSAaY(String str, int i) {
        m1805EcrQTnpuWeUzy();
        this.f2006hKqkFVOX.cancel(str, i);
    }
}
