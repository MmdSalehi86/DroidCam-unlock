package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm;
import com.dev47apps.obsdroidcam.InterfaceC2508NJMlC;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsClient {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ComponentName f1896EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f1897ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC2508NJMlC f1898zyhKqkFVOX;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsClient$1, reason: invalid class name */
    class AnonymousClass1 extends CustomTabsServiceConnection {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ Context f1899hKqkFVOX;

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            customTabsClient.m1684qkFVOXoBRSAaY(0L);
            this.f1899hKqkFVOX.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public CustomTabsClient(InterfaceC2508NJMlC interfaceC2508NJMlC, ComponentName componentName, Context context) {
        this.f1898zyhKqkFVOX = interfaceC2508NJMlC;
        this.f1896EcrQTnpuWeUzy = componentName;
        this.f1897ixm = context;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m1679RSAaYb(Context context, List list, boolean z) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m1680ixm(Context context, List list) {
        return m1679RSAaYb(context, list, false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m1681zyhKqkFVOX(Context context, String str, CustomTabsServiceConnection customTabsServiceConnection) {
        customTabsServiceConnection.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, customTabsServiceConnection, 33);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1661sNJMlCixm.zyhKqkFVOX m1682EcrQTnpuWeUzy(final CustomTabsCallback customTabsCallback) {
        return new InterfaceC1661sNJMlCixm.zyhKqkFVOX() { // from class: androidx.browser.customtabs.CustomTabsClient.2

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public Handler f1902hKqkFVOX = new Handler(Looper.getMainLooper());

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᆭÑスaᒘêῧãℏæㄠYⳂÐⰷbሢÓドLᗱdᔫH㧘ì㢩gጦw㥩áᵔG㲧PⲺDⱧjₐÇⷛt㥊â㚌ÛᤐfⶣÁ, reason: contains not printable characters */
            public void mo1686aYbLdHgwGPDjtf(final int i, final int i2, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.6
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onActivityResized(i, i2, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᓦÃႻÄ㳖ï㘇Ýᝬhᄂô㠐KᵺÏ㑟Âᄛq㧗ÍᢔkⵆFらV㱄çႮOᔆÕᚬØ㴣XᝢÞ㱩ö㾭ÒᒦäᭌoᘴB㣐íⶵüቺÎႫÔᙷýⴙR〧S㱪A㷡Ñᧃa, reason: contains not printable characters */
            public void mo1687x4e5c2aa8(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.10
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onUnminimized(bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
            public void mo1688xe272e21e(final int i, final int i2, final int i3, final int i4, final int i5, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.8
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onActivityLayout(i, i2, i3, i4, i5, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᠦA㕅Ñᆅaㇼê㦯ãᦃæὉY㢂Ð㗊bቃÓ㸎LᘐdᇃHキìⅰg㢃wⰜá㣇G㔷P㴶D㘚jᢝÇ㢰t㞗âᲞÛ㡉fᒉÁᚃàᲥZḣè㰄Ù㼀s㢽N, reason: contains not printable characters */
            public Bundle mo1689x1ca0eae6(String str, Bundle bundle) {
                CustomTabsCallback customTabsCallback2 = customTabsCallback;
                if (customTabsCallback2 == null) {
                    return null;
                }
                return customTabsCallback2.extraCallbackWithResult(str, bundle);
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ᩎKᔱÏ㡲Â㦛qₒÍᯅkዠFጟV㺖ç㧅OᡅÕạØ㬲X㼩ÞⱄöⲊÒᓆä㒷oⶭBᚔíᒣüጂÎ㣓Ô㠗ý, reason: contains not printable characters */
            public void mo1690KqkFVOXoB(final String str, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.4
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onPostMessage(str, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ΌÎᙢÔ㡃ý㚧R㧷SᠺA㕲Ñᡓaᙏêᡈã㰉æℿYἋÐⳒb㥨ÓᙓLᗀd㐜H㻹ì㙥gᘺw㣀á㒆G㻶PᱰDⲼj㹀Ç㜡t㨍â, reason: contains not printable characters */
            public void mo1691RSAaYbLdHgwGPDjt(final int i, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onNavigationEvent(i, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: ⶄæᔂYᬆÐうbゕÓᵃL㘒d㾈H㘋ì㷷g㚮w㗞á㼯G㗱PကDⴄj㾘Ç㙄t㩃â㨚ÛᥣfሽÁᚯà㙓ZᇡèᚦÙჹsፋN㐧J㹾À㓽ð㺏M, reason: contains not printable characters */
            public void mo1692YbLdHgwGPDjtfZsNJM(final String str, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.extraCallback(str, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: んqῴÍᏻkᶤFᯈVℯçↄO㳄ÕᕟØᒸXᜨÞ㮛öᢁÒ㤾äⵏo㐛Bᖅí㷴ü, reason: contains not printable characters */
            public void mo1693qkFVOXoB(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.7
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onWarmupCompleted(bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㒻ÈげÉᔃÚ㳛z㛺ûἉy㦇ÅᖴÃኲÄ㦣ï㶊Ýᑐhᒞô, reason: contains not printable characters */
            public void mo1694zyh(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.9
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onMinimized(bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㜚âⰗÛ㙢f㾡Áᝥà㛭Z㦘è㬸Ù㮺s㧸N㛾JᐓÀዩð㥿M㳂é㥐ú㡞lᛕþ㔣ù㸢òṒÿ㚀Cჲµ㸁ñ㸥å, reason: contains not printable characters */
            public void mo1695fZsNJMlC(final int i, final Uri uri, final boolean z, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.5
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onRelationshipValidationResult(i, uri, z, bundle);
                    }
                });
            }

            @Override // com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm
            /* JADX INFO: renamed from: 㹄âᕿÛᅃfᝇÁኂà㠿ZℰèᙻÙ㷲s㤓NΏJ㓇ÀគðᣃMỨéⲒú㿥l㚘þベùႱò㸷ÿ㴿Cᬮµ, reason: contains not printable characters */
            public void mo1696fZsNJMlC(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f1902hKqkFVOX.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.3
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onMessageChannelReady(bundle);
                    }
                });
            }
        };
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final CustomTabsSession m1683jtfZsNJMlC(CustomTabsCallback customTabsCallback, PendingIntent pendingIntent) {
        boolean zMo1748ixm;
        InterfaceC1661sNJMlCixm.zyhKqkFVOX zyhkqkfvoxM1682EcrQTnpuWeUzy = m1682EcrQTnpuWeUzy(customTabsCallback);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo1748ixm = this.f1898zyhKqkFVOX.mo1745uWeUzyhKqkF(zyhkqkfvoxM1682EcrQTnpuWeUzy, bundle);
            } else {
                zMo1748ixm = this.f1898zyhKqkFVOX.mo1748ixm(zyhkqkfvoxM1682EcrQTnpuWeUzy);
            }
            if (zMo1748ixm) {
                return new CustomTabsSession(this.f1898zyhKqkFVOX, zyhkqkfvoxM1682EcrQTnpuWeUzy, this.f1896EcrQTnpuWeUzy, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m1684qkFVOXoBRSAaY(long j) {
        try {
            return this.f1898zyhKqkFVOX.mo1747hKqkFVOXoBRSA(j);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public CustomTabsSession m1685oBRSAaY(CustomTabsCallback customTabsCallback) {
        return m1683jtfZsNJMlC(customTabsCallback, null);
    }
}
