package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.dev47apps.obsdroidcam.AbstractC1110qa;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabw;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zag;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.internal.base.zae;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.base.zap;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: loaded from: classes2.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {com.google.android.gms.internal.base.zad.class, zae.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public class GoogleApiAvailability extends GoogleApiAvailabilityLight {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f25142ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Object f25141oBRSAaY = new Object();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final GoogleApiAvailability f25140jtfZsNJMlC = new GoogleApiAvailability();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int f25139RSAaYb = GoogleApiAvailabilityLight.f25144zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static GoogleApiAvailability m27830zyhKqkFVOX() {
        return f25140jtfZsNJMlC;
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Intent mo27831RSAaYb(Context context, int i, String str) {
        return super.mo27831RSAaYb(context, i, str);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int mo27832fZsNJMl(Context context, int i) {
        return super.mo27832fZsNJMl(context, i);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public PendingIntent m27833EcrQTnpuWeU(Context context, ConnectionResult connectionResult) {
        return connectionResult.m27823qkFVOXoB() ? connectionResult.m27822xm() : mo27847oBRSAaY(context, connectionResult.m27821AaYbLdH(), 0);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo27834lCixm(Context context) {
        return super.mo27834lCixm(context);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m27835VOXoBRSAa(Context context, ConnectionResult connectionResult, int i) {
        PendingIntent pendingIntentM27833EcrQTnpuWeU;
        if (InstantApps.m28788zyhKqkFVOX(context) || (pendingIntentM27833EcrQTnpuWeU = m27833EcrQTnpuWeU(context, connectionResult)) == null) {
            return false;
        }
        m27843AaYbLdHgwGPDjtfZ(context, connectionResult.m27821AaYbLdH(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.m27954zyhKqkFVOX(context, pendingIntentM27833EcrQTnpuWeU, i, true), zap.f45373zyhKqkFVOX | 134217728));
        return true;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Dialog m27836lCixm(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, android.R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(com.google.android.gms.common.internal.zac.m28592ixm(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        m27837sNJMlCixm(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m27837sNJMlCixm(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                SupportErrorDialogFragment.m27880Cixm(dialog, onCancelListener).mo6463oBRS(((FragmentActivity) activity).m6619YbLdHgwGPDjtfZsN(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        ErrorDialogFragment.m27826zyhKqkFVOX(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m27838DjtfZsNJMl(Context context, int i) {
        m27843AaYbLdHgwGPDjtfZ(context, i, null, m27856jtfZsNJMlC(context, i, 0, "n"));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Dialog m27839RSAaYbLdHgwGP(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return m27841ixm(activity, i, zag.m28599EcrQTnpuWeUzy(activity, mo27831RSAaYb(activity, i, "d"), i2), onCancelListener, null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean mo27840qkFVOXoB(int i) {
        return super.mo27840qkFVOXoB(i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Dialog m27841ixm(Context context, int i, zag zagVar, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.zac.m28592ixm(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strM28590EcrQTnpuWeUzy = com.google.android.gms.common.internal.zac.m28590EcrQTnpuWeUzy(context, i);
        DialogInterface.OnClickListener onClickListener2 = zagVar;
        if (strM28590EcrQTnpuWeUzy != null) {
            if (zagVar == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strM28590EcrQTnpuWeUzy, onClickListener2);
        }
        String strM28595jtfZsNJMlC = com.google.android.gms.common.internal.zac.m28595jtfZsNJMlC(context, i);
        if (strM28595jtfZsNJMlC != null) {
            builder.setTitle(strM28595jtfZsNJMlC);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m27842EcrQTnpuWeUz(Activity activity, LifecycleFragment lifecycleFragment, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM27841ixm = m27841ixm(activity, i, zag.m28600ixm(lifecycleFragment, mo27831RSAaYb(activity, i, "d"), 2), onCancelListener, null);
        if (dialogM27841ixm == null) {
            return false;
        }
        m27837sNJMlCixm(activity, dialogM27841ixm, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m27843AaYbLdHgwGPDjtfZ(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            m27848hKqkFVOX(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM28597oBRSAaY = com.google.android.gms.common.internal.zac.m28597oBRSAaY(context, i);
        String strM28591RSAaYb = com.google.android.gms.common.internal.zac.m28591RSAaYb(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) Preconditions.m28484qkFVOXoB(context.getSystemService("notification"));
        NotificationCompat.Builder builderM3736sNJMlCixm = new NotificationCompat.Builder(context).m3740ixm(true).m3744YbLdHgwGPDjtfZsN(true).m3738RSAaYbLdHgwGP(strM28597oBRSAaY).m3736sNJMlCixm(new NotificationCompat.BigTextStyle().m3717zyhKqkFVOX(strM28591RSAaYb));
        if (DeviceProperties.m28755jtfZsNJMlC(context)) {
            Preconditions.m28493zyhKqkFVOX(PlatformVersion.m28768EcrQTnpuWeUzy());
            builderM3736sNJMlCixm.m3748xm(context.getApplicationInfo().icon).m3735lCixm(2);
            if (DeviceProperties.m28756qkFVOXoBRSAaY(context)) {
                builderM3736sNJMlCixm.m3743zyhKqkFVOX(com.google.android.gms.base.R.drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R.string.common_open_on_phone), pendingIntent);
            } else {
                builderM3736sNJMlCixm.m3739qkFVOXoB(pendingIntent);
            }
        } else {
            builderM3736sNJMlCixm.m3748xm(android.R.drawable.stat_sys_warning).m3746AaYbLdHgwGPDjtfZ(resources.getString(com.google.android.gms.base.R.string.common_google_play_services_notification_ticker)).m3753hKqkFVOX(System.currentTimeMillis()).m3739qkFVOXoB(pendingIntent).m3745zyhKq(strM28591RSAaYb);
        }
        if (PlatformVersion.m28769RSAaYb()) {
            Preconditions.m28493zyhKqkFVOX(PlatformVersion.m28769RSAaYb());
            synchronized (f25141oBRSAaY) {
                str2 = this.f25142ixm;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(com.google.android.gms.base.R.string.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC1110qa.m21204zyhKqkFVOX("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            builderM3736sNJMlCixm.m3731DjtfZs(str2);
        }
        Notification notificationM3730EcrQTnpuWeUzy = builderM3736sNJMlCixm.m3730EcrQTnpuWeUzy();
        if (i == 1 || i == 2 || i == 3) {
            GooglePlayServicesUtilLight.f25149EcrQTnpuWeUzy.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationM3730EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zabx m27844xm(Context context, zabw zabwVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabx zabxVar = new zabx(zabwVar);
        zao.m41431RSAaYbLdHgwGP(context, zabxVar, intentFilter);
        zabxVar.m28269zyhKqkFVOX(context);
        if (m27851DjtfZs(context, "com.google.android.gms")) {
            return zabxVar;
        }
        zabwVar.mo28191zyhKqkFVOX();
        zabxVar.m28268EcrQTnpuWeUzy();
        return null;
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String mo27845qkFVOXoBRSAaY(int i) {
        return super.mo27845qkFVOXoBRSAaY(i);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m27846OXoBRSAaYbL(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM27839RSAaYbLdHgwGP = m27839RSAaYbLdHgwGP(activity, i, i2, onCancelListener);
        if (dialogM27839RSAaYbLdHgwGP == null) {
            return false;
        }
        m27837sNJMlCixm(activity, dialogM27839RSAaYbLdHgwGP, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public PendingIntent mo27847oBRSAaY(Context context, int i, int i2) {
        return super.mo27847oBRSAaY(context, i, i2);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m27848hKqkFVOX(Context context) {
        new zad(this, context).sendEmptyMessageDelayed(1, 120000L);
    }
}
