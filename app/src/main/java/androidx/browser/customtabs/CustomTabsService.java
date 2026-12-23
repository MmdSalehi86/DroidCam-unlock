package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.collection.SimpleArrayMap;
import com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm;
import com.dev47apps.obsdroidcam.InterfaceC2508NJMlC;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SimpleArrayMap f1949hKqkFVOX = new SimpleArrayMap();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public InterfaceC2508NJMlC.zyhKqkFVOX f1948EcrQTnpuWeUz = new AnonymousClass1();

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsService$1, reason: invalid class name */
    public class AnonymousClass1 extends InterfaceC2508NJMlC.zyhKqkFVOX {
        public AnonymousClass1() {
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮TⴝnᩔÌ㔃p㝟u㭉WឨõᩈeフU㽧ÈべÉᎪÚⲬz㖤ûὝy, reason: contains not printable characters */
        public boolean mo1738vIEcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle) {
            return CustomTabsService.this.m1728lCixm(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), uri, m1740xa7fb02d5(bundle), bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᑯî㣧QᔼøᝂTᾩn㔟Ìᰍp㑈uဎWᐮõ㺀e㶋U㣶È㱑É㐄ÚάzᶊûᎱy㢶Å㪋Ã㘔ÄὺïⳔÝጞhၡô㱴KὢÏ, reason: contains not printable characters */
        public boolean mo1739QTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return CustomTabsService.this.m1733YbLdHgwGPDjtfZsN(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), bundle);
        }

        /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
        public final Uri m1740xa7fb02d5(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) Api33Impl.m1675zyhKqkFVOX(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
        public boolean mo1741EcrQTnpuWeUzy(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri) {
            return CustomTabsService.this.m1728lCixm(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, null), uri, null, new Bundle());
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᣣZ㤼è㘪Ù㴪sᅑN㸒J㽟ÀጲðⅪM㕌éᒢúᣅlᛋþ㐺ùᐎò㙋ÿᔴC㓳µ㽴ñᩑåⴳi㩌x, reason: contains not printable characters */
        public boolean mo1742ZsNJMlCix(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, int i, Uri uri, Bundle bundle) {
            return CustomTabsService.this.m1725DjtfZs(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), i, uri, bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ᵗªᇪºṕEῡc㖧r㲸îⴘQ㩹ø㫹T㡓nᒋÌếpᦾuỷWὼõ㹐e㺻U㐨ÈẢÉဏÚ㯖zἨûᏫy㿧ÅㇲÃ㾄Ä㫴ïᜟÝⷔh㤹ôၵK, reason: contains not printable characters */
        public boolean mo1743EcrQTnpuWeUzyhK(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, int i, Bundle bundle) {
            return CustomTabsService.this.m1735qkFVOXoBRSAaY(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), uri, i, bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
        public boolean mo1744MlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, IBinder iBinder, Bundle bundle) {
            return CustomTabsService.this.m1727fZsNJMl(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), EngagementSignalsCallbackRemote.m1777zyhKqkFVOX(iBinder), bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ⷖu㙠W㶐õᵻeᦢUⴂÈᘏÉ〣Ú㥾zᨤû㙰yṌÅ㒖ÃㆇÄ㲁ïㄼÝὐh㖞ôᎻKⶈÏ㔩ÂዚqၸÍ㵕k㟫F, reason: contains not printable characters */
        public boolean mo1745uWeUzyhKqkF(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return m1753ZsNJMlCi(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle));
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: ㅸÍ㬟kₙFቘVḸçᅉOከÕⴽØ㣕X㠠Þ㵆öሁÒᖣäᲱoᥢBᚗí㡋üⷓÎ㥫Ô㕬ý㻻R㺗SくAᇮÑとa㣤ê㞄ã㟵æⱀYᮉÐ㑩b㞍Ó, reason: contains not printable characters */
        public int mo1746kFVOXoBRSAaYb(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle) {
            return CustomTabsService.this.m1734jtfZsNJMlC(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), str, bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㡴hᄙô㘝KⳝÏ㼷Â㿂q㱖ÍヺkᙧF㫞V㽤çⁱO㠮ÕⴝØᩔX㔃Þ㝟ö㭉ÒឨäᩈoフB㽧íべüᎪÎⲬÔ㖤ýὝRᾍSⴣA㶑Ñ, reason: contains not printable characters */
        public boolean mo1747hKqkFVOXoBRSA(long j) {
            return CustomTabsService.this.m1729qkFVOXoB(j);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㧛µᢠñㆌå㱡iᄤxሶm㶄ËỐë㒫ᎆᦅῚᐠㆸἠἥᤜሮ㐓ᝎⴸ㴠ⷒᲽᮐ㶆ឆẬ, reason: contains not printable characters */
        public boolean mo1748ixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm) {
            return m1753ZsNJMlCi(interfaceC1661sNJMlCixm, null);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㧻ÊὓÜ㫋ÆᣦªẾº㵢E㥪c㖬rᦜîệQㅁøዮTᎲnẩÌ㳦p㞔u㠲WẦõ㶫eᮊUṲÈ, reason: contains not printable characters */
        public Bundle mo1749EcrQTnpuWeU(String str, Bundle bundle) {
            return CustomTabsService.this.m1724EcrQTnpuWeUzy(str, bundle);
        }

        /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
        public final PendingIntent m1750DjtfZsNJ(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
        public boolean mo1751NJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            return CustomTabsService.this.m1730ixm(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), bundle);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2508NJMlC
        /* JADX INFO: renamed from: 㻷Z㡝èዖÙ㔖sᚠNၾJ㺟À㔴ð㵣M㘧éㄴú㸖lⷕþჱù㨽ò, reason: contains not printable characters */
        public boolean mo1752ZsNJMl(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.m1726RSAaYb(new CustomTabsSessionToken(interfaceC1661sNJMlCixm, m1750DjtfZsNJ(bundle)), uri, bundle, list);
        }

        /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
        public final boolean m1753ZsNJMlCi(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, PendingIntent pendingIntent) {
            final CustomTabsSessionToken customTabsSessionToken = new CustomTabsSessionToken(interfaceC1661sNJMlCixm, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.browser.customtabs.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.m1732zyhKqkFVOX(customTabsSessionToken);
                    }
                };
                synchronized (CustomTabsService.this.f1949hKqkFVOX) {
                    interfaceC1661sNJMlCixm.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.f1949hKqkFVOX.put(interfaceC1661sNJMlCixm.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.m1736oBRSAaY(customTabsSessionToken);
            } catch (RemoteException unused) {
                return false;
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f1948EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract Bundle m1724EcrQTnpuWeUzy(String str, Bundle bundle);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public abstract boolean m1725DjtfZs(CustomTabsSessionToken customTabsSessionToken, int i, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract boolean m1726RSAaYb(CustomTabsSessionToken customTabsSessionToken, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m1727fZsNJMl(CustomTabsSessionToken customTabsSessionToken, EngagementSignalsCallback engagementSignalsCallback, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m1728lCixm(CustomTabsSessionToken customTabsSessionToken, Uri uri, Uri uri2, Bundle bundle) {
        return m1731puWeUzyhK(customTabsSessionToken, uri);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public abstract boolean m1729qkFVOXoB(long j);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m1730ixm(CustomTabsSessionToken customTabsSessionToken, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public abstract boolean m1731puWeUzyhK(CustomTabsSessionToken customTabsSessionToken, Uri uri);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m1732zyhKqkFVOX(CustomTabsSessionToken customTabsSessionToken) {
        try {
            synchronized (this.f1949hKqkFVOX) {
                try {
                    IBinder iBinderM1776zyhKqkFVOX = customTabsSessionToken.m1776zyhKqkFVOX();
                    if (iBinderM1776zyhKqkFVOX == null) {
                        return false;
                    }
                    iBinderM1776zyhKqkFVOX.unlinkToDeath((IBinder.DeathRecipient) this.f1949hKqkFVOX.get(iBinderM1776zyhKqkFVOX), 0);
                    this.f1949hKqkFVOX.remove(iBinderM1776zyhKqkFVOX);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public abstract boolean m1733YbLdHgwGPDjtfZsN(CustomTabsSessionToken customTabsSessionToken, Bundle bundle);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract int m1734jtfZsNJMlC(CustomTabsSessionToken customTabsSessionToken, String str, Bundle bundle);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public abstract boolean m1735qkFVOXoBRSAaY(CustomTabsSessionToken customTabsSessionToken, Uri uri, int i, Bundle bundle);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract boolean m1736oBRSAaY(CustomTabsSessionToken customTabsSessionToken);
}
