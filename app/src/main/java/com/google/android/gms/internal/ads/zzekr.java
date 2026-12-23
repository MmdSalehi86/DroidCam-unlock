package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzekr extends zzbyt {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdzl f37514VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzu f37515RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String f37516zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f37517EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzekg f37518LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f37519jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f37520hKqkFVOX = new HashMap();

    public zzekr(Context context, zzekg zzekgVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzdzl zzdzlVar) {
        this.f37517EcrQTnpuWeUz = context;
        this.f37514VOXoBRSAa = zzdzlVar;
        this.f37515RSAaY = zzuVar;
        this.f37518LdHgwGPDjtfZsNJM = zzekgVar;
    }

    /* JADX INFO: renamed from: ᇬa㑀êᾐãᎺæ㦳YⶖÐ㔓bᇭÓᾱLᤅdᴕHよìỽgႽwᝌáᰒGⳲP㤗DヴjቇÇᅗtငâ㤢Û㭠fᗷÁዶàတZ, reason: contains not printable characters */
    public static final PendingIntent m34876aYbLdHgwGPDjtfZ(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return zzgqj.m37259EcrQTnpuWeUzy(context, 0, intent, 1140850688, 0);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return zzgqj.m37262zyhKqkFVOX(context, 0, intent, 201326592);
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public static void m34877RSAaY(Context context, zzdzl zzdzlVar, zzekg zzekgVar, String str, String str2) {
        m34878XoBRSAaYbLdHgw(context, zzdzlVar, zzekgVar, str, str2, new HashMap());
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public static void m34878XoBRSAaYbLdHgw(Context context, zzdzl zzdzlVar, zzekg zzekgVar, String str, String str2, Map map) {
        String strM34434qkFVOXoBRSAaY;
        String str3 = true != com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32285xm(context) ? "offline" : CustomTabsCallback.ONLINE_EXTRAS_KEY;
        if (zzdzlVar != null) {
            zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", str);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", str2);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("device_connectivity", str3);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()));
            for (Map.Entry entry : map.entrySet()) {
                zzdzkVarM34439zyhKqkFVOX.m34430ixm((String) entry.getKey(), (String) entry.getValue());
            }
            strM34434qkFVOXoBRSAaY = zzdzkVarM34439zyhKqkFVOX.m34434qkFVOXoBRSAaY();
        } else {
            strM34434qkFVOXoBRSAaY = "";
        }
        zzekgVar.m34870lCixm(new zzeki(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX(), str, strM34434qkFVOXoBRSAaY, 2));
    }

    /* JADX INFO: renamed from: 㤽ùổò㰴ÿᐖC㺵µᚂñるåሺiቅxᙀmㅮËやë㰪㝪ჼ㓞㕹ᚼᚱΌᙢ㡃㚧㧷ᠺ㕲ᡓᙏᡈ㰉ℿἋⳒ, reason: contains not printable characters */
    public static String m34879Cixm(int i, String str) {
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        if (resourcesM32267lCixm == null) {
            return str;
        }
        try {
            return resourcesM32267lCixm.getString(i);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: 㸗k㮎F㛷V㳮çၥO㔤Õ㛚ØᣁX㠨Þ㱘ö㟌ÒἿäḿoῃBㇿíᦌü㢪ÎᏛÔΰýጕRᕡS㴥AᱴÑᢊaṸê, reason: contains not printable characters */
    public static XmlResourceParser m34881kFVOXoBRSAa(int i) {
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        if (resourcesM32267lCixm == null) {
            return null;
        }
        try {
            return resourcesM32267lCixm.getLayout(i);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public final void mo32003sNJMl(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                Context context = this.f37517EcrQTnpuWeUz;
                boolean zM32285xm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32285xm(context);
                HashMap map = new HashMap();
                char c = 2;
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c = true == zM32285xm ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                m34890RSAaY(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = this.f37518LdHgwGPDjtfZsNJM.getWritableDatabase();
                    if (c == 1) {
                        this.f37518LdHgwGPDjtfZsNJM.m34871ixm(writableDatabase, this.f37515RSAaY, stringExtra2);
                    } else {
                        zzekg.m34866VOXoBRSAa(writableDatabase, stringExtra2);
                    }
                } catch (SQLiteException e) {
                    String strConcat = "Failed to get writable offline buffering database: ".concat(e.toString());
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(strConcat);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᛏmጷËảëႎ㧺ⲧᔞ㦈㗘㚦Ꮚ㬄ừ㦃ᠱᾑᾦᯐᢐሃ㹙㓫㬓㲨ᆟ, reason: contains not printable characters */
    public final AlertDialog m34883m(Activity activity, final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        AlertDialog.Builder onCancelListener = com.google.android.gms.ads.internal.util.zzs.m27305zyhKq(activity).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzekp
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                com.google.android.gms.ads.internal.overlay.zzm zzmVar2 = zzmVar;
                if (zzmVar2 != null) {
                    zzmVar2.m26931EcrQTnpuWeUzy();
                }
            }
        });
        XmlResourceParser xmlResourceParserM34881kFVOXoBRSAa = m34881kFVOXoBRSAa(R.layout.offline_ads_dialog);
        if (xmlResourceParserM34881kFVOXoBRSAa == null) {
            onCancelListener.setMessage(m34879Cixm(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
        try {
            View viewInflate = activity.getLayoutInflater().inflate(xmlResourceParserM34881kFVOXoBRSAa, (ViewGroup) null);
            onCancelListener.setView(viewInflate);
            String strM34887kFVOXoB = m34887kFVOXoB();
            if (!TextUtils.isEmpty(strM34887kFVOXoB)) {
                TextView textView = (TextView) viewInflate.findViewById(R.id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(strM34887kFVOXoB);
            }
            zzejy zzejyVar = (zzejy) this.f37520hKqkFVOX.get(this.f37519jtfZsNJMlC);
            Drawable drawableMo34854ixm = zzejyVar != null ? zzejyVar.mo34854ixm() : null;
            if (drawableMo34854ixm != null) {
                ((ImageView) viewInflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawableMo34854ixm);
            }
            AlertDialog alertDialogCreate = onCancelListener.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            return alertDialogCreate;
        } catch (Resources.NotFoundException unused) {
            onCancelListener.setMessage(m34879Cixm(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final /* synthetic */ void m34884EcrQTnpuWeUzy(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i) {
        this.f37518LdHgwGPDjtfZsNJM.m34874oBRSAaY(this.f37519jtfZsNJMlC);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m34890RSAaY(this.f37519jtfZsNJMlC, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᾬÚ㶳z㢅ûᵴy㽱Å㥀ÃⳘÄ㥕ïᴣÝ㹕hᾮôḷKℍÏ㭰Â㨔q㝅Íℹk㰬F㰕V㰿çᱭO㐌Õ㝚ØᵤXቯÞᛡöₕÒ㹖äṱoヨB㢍íኺüᆧÎ, reason: contains not printable characters */
    public final /* synthetic */ void m34885xd324ba0f(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.f37518LdHgwGPDjtfZsNJM.m34874oBRSAaY(this.f37519jtfZsNJMlC);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m34890RSAaY(this.f37519jtfZsNJMlC, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: contains not printable characters */
    public final /* synthetic */ void m34886xdf894851(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i) {
        this.f37518LdHgwGPDjtfZsNJM.m34874oBRSAaY(this.f37519jtfZsNJMlC);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m34890RSAaY(this.f37519jtfZsNJMlC, "rtsdc", map);
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㑼kᙌFᇤV㿰ç㕗OὌÕᖨØᨓXニÞᾕö㓷Òᙬäᙽo㣦B㚋íỼüᲬÎ, reason: contains not printable characters */
    public final String m34887kFVOXoB() {
        zzejy zzejyVar = (zzejy) this.f37520hKqkFVOX.get(this.f37519jtfZsNJMlC);
        return zzejyVar == null ? "" : zzejyVar.mo34855zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: 㕲zᡓûᙏyᡈÅ㰉ÃℿÄἋïⳒÝ㥨hᙓôᗀK㐜Ï㻹Â㙥qᘺÍ㣀k㒆F㻶VᱰçⲼO */
    public final void mo32005zyhKqkFVO(String[] strArr, int[] iArr, IObjectWrapper iObjectWrapper) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals("android.permission.POST_NOTIFICATIONS")) {
                zzekt zzektVar = (zzekt) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
                Activity activityMo34864zyhKqkFVOX = zzektVar.mo34864zyhKqkFVOX();
                com.google.android.gms.ads.internal.overlay.zzm zzmVarMo34861EcrQTnpuWeUzy = zzektVar.mo34861EcrQTnpuWeUzy();
                HashMap map = new HashMap();
                if (iArr[i] == 0) {
                    map.put("dialog_action", "confirm");
                    m34880zyhKqkFVOX();
                    m34891ixm(activityMo34864zyhKqkFVOX, zzmVarMo34861EcrQTnpuWeUzy);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (zzmVarMo34861EcrQTnpuWeUzy != null) {
                        zzmVarMo34861EcrQTnpuWeUzy.m26931EcrQTnpuWeUzy();
                    }
                }
                m34890RSAaY(this.f37519jtfZsNJMlC, "asnpdc", map);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final /* synthetic */ void m34888QTnpuWeUzyhK(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        m34890RSAaY(this.f37519jtfZsNJMlC, "dialog_click", map);
        m34882BRSAaYbL(activity, zzmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public final void mo32009sNJMlCixm(IObjectWrapper iObjectWrapper, String str, String str2) {
        mo32006(iObjectWrapper, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, ""));
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public final /* synthetic */ void m34889wGPDjtfZ(com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface) {
        this.f37518LdHgwGPDjtfZsNJM.m34874oBRSAaY(this.f37519jtfZsNJMlC);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m34890RSAaY(this.f37519jtfZsNJMlC, "dialog_click", map);
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo32007oBRSAaY() {
        final com.google.android.gms.ads.internal.util.client.zzu zzuVar = this.f37515RSAaY;
        this.f37518LdHgwGPDjtfZsNJM.m34873zyhKqkFVOX(new zzfok() { // from class: com.google.android.gms.internal.ads.zzeke
            @Override // com.google.android.gms.internal.ads.zzfok
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ Object mo33448RSAaYb(Object obj) throws Throwable {
                zzekg.m34865fZsNJMl(zzuVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: 㱳üᢘÎናÔ㬅ý㡍RᣄSᡰA㦬Ñᘶa㮷êẞãᛷæ㯼YᵿÐ, reason: contains not printable characters */
    public final void m34890RSAaY(String str, String str2, Map map) {
        m34878XoBRSAaYbLdHgw(this.f37517EcrQTnpuWeUz, this.f37514VOXoBRSAa, this.f37518LdHgwGPDjtfZsNJM, str, str2, map);
    }

    /* JADX INFO: renamed from: 㶳i㢅xᵴm㽱Ë㥀ëⳘ㥕ᴣ㹕ᾮḷℍ㭰㨔㝅ℹ㰬㰕㰿ᱭ㐌㝚ᵤቯᛡₕ㹖, reason: contains not printable characters */
    public final void m34891ixm(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        AlertDialog alertDialogM34883m = m34883m(activity, zzmVar);
        alertDialogM34883m.show();
        Timer timer = new Timer();
        timer.schedule(new zzekj(this, alertDialogM34883m, timer, zzmVar), 3000L);
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m34892WeUzyhKqkFVO(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, DialogInterface dialogInterface, int i) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        m34890RSAaY(this.f37519jtfZsNJMlC, "rtsdc", map);
        activity.startActivity(com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27332puWeUzyhK(activity));
        m34880zyhKqkFVOX();
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final void m34893gwGPDjtfZsNJMl(String str, zzdpt zzdptVar) {
        String strM34053zyhKqkFVOX = zzdptVar.m34053zyhKqkFVOX();
        String strM34005EcrQTnpuWeUzy = zzdptVar.m34005EcrQTnpuWeUzy();
        String string = "";
        if (TextUtils.isEmpty(strM34053zyhKqkFVOX)) {
            strM34053zyhKqkFVOX = strM34005EcrQTnpuWeUzy != null ? strM34005EcrQTnpuWeUzy : "";
        }
        zzbme zzbmeVarM34012RSAaYb = zzdptVar.m34012RSAaYb();
        if (zzbmeVarM34012RSAaYb != null) {
            try {
                string = zzbmeVarM34012RSAaYb.zzc().toString();
            } catch (RemoteException unused) {
            }
        }
        zzbme zzbmeVarM34016EcrQTnpuWeU = zzdptVar.m34016EcrQTnpuWeU();
        Drawable drawable = null;
        if (zzbmeVarM34016EcrQTnpuWeU != null) {
            try {
                IObjectWrapper iObjectWrapperMo31498EcrQTnpuWeUzy = zzbmeVarM34016EcrQTnpuWeU.mo31498EcrQTnpuWeUzy();
                if (iObjectWrapperMo31498EcrQTnpuWeUzy != null) {
                    drawable = (Drawable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31498EcrQTnpuWeUzy);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.f37520hKqkFVOX.put(str, new zzejv(strM34053zyhKqkFVOX, string, drawable));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private final void m34880zyhKqkFVOX() {
        boolean zZzg;
        boolean zZze;
        String strMo34853EcrQTnpuWeUzy;
        try {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            Context context = this.f37517EcrQTnpuWeUz;
            com.google.android.gms.ads.internal.util.zzbo zzboVarM27295ixm = com.google.android.gms.ads.internal.util.zzs.m27295ixm(context);
            IObjectWrapper iObjectWrapperM28858xa7fb02d5 = ObjectWrapper.m28858xa7fb02d5(context);
            String str = this.f37516zyhKqkFVO;
            String str2 = this.f37519jtfZsNJMlC;
            zzejy zzejyVar = (zzejy) this.f37520hKqkFVOX.get(str2);
            if (zzejyVar == null) {
                strMo34853EcrQTnpuWeUzy = "";
            } else {
                strMo34853EcrQTnpuWeUzy = zzejyVar.mo34853EcrQTnpuWeUzy();
            }
            zZzg = zzboVarM27295ixm.zzg(iObjectWrapperM28858xa7fb02d5, new com.google.android.gms.ads.internal.offline.buffering.zza(str, str2, strMo34853EcrQTnpuWeUzy));
            if (!zZzg) {
                try {
                    zZze = zzboVarM27295ixm.zze(ObjectWrapper.m28858xa7fb02d5(context), this.f37516zyhKqkFVO, this.f37519jtfZsNJMlC);
                } catch (RemoteException e) {
                    e = e;
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to schedule offline notification poster.", e);
                    zZze = zZzg;
                }
            } else {
                zZze = true;
            }
        } catch (RemoteException e2) {
            e = e2;
            zZzg = false;
        }
        if (!zZze) {
            this.f37518LdHgwGPDjtfZsNJM.m34874oBRSAaY(this.f37519jtfZsNJMlC);
            m34890RSAaY(this.f37519jtfZsNJMlC, NSeizlmZ.PnVIFhIKE, zzgwp.m37575zyhKqkFVOX());
        }
    }

    /* JADX INFO: renamed from: ႫBᙷíⴙü〧Î㱪Ô㷡ýᧃRᏦSᨖA㿘Ñ㖺a㪝êゃãᐙæℋY㚣Ðⶹb㷉ÓḹL, reason: contains not printable characters */
    public final void m34882BRSAaYbL(final Activity activity, final com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (!NotificationManagerCompat.m3912EcrQTnpuWeUzy(activity).m3914zyhKqkFVOX()) {
            if (Build.VERSION.SDK_INT < 33) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                AlertDialog.Builder builderM27305zyhKq = com.google.android.gms.ads.internal.util.zzs.m27305zyhKq(activity);
                builderM27305zyhKq.setTitle(m34879Cixm(R.string.notifications_permission_title, bSkeQy.mwd)).setPositiveButton(m34879Cixm(R.string.notifications_permission_confirm, "Allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzekm
                    @Override // android.content.DialogInterface.OnClickListener
                    public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                        this.f37505hKqkFVOX.m34892WeUzyhKqkFVO(activity, zzmVar, dialogInterface, i);
                    }
                }).setNegativeButton(m34879Cixm(R.string.notifications_permission_decline, "Don't allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzekn
                    @Override // android.content.DialogInterface.OnClickListener
                    public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                        this.f37507hKqkFVOX.m34886xdf894851(zzmVar, dialogInterface, i);
                    }
                }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzeko
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                        this.f37509hKqkFVOX.m34885xd324ba0f(zzmVar, dialogInterface);
                    }
                });
                builderM27305zyhKq.create().show();
                m34890RSAaY(this.f37519jtfZsNJMlC, "rtsdi", zzgwp.m37575zyhKqkFVOX());
                return;
            }
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            m34890RSAaY(this.f37519jtfZsNJMlC, "asnpdi", zzgwp.m37575zyhKqkFVOX());
            return;
        }
        m34880zyhKqkFVOX();
        m34891ixm(activity, zzmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public final void mo32004fZsNJMlCix(IObjectWrapper iObjectWrapper) {
        zzekt zzektVar = (zzekt) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        final Activity activityMo34864zyhKqkFVOX = zzektVar.mo34864zyhKqkFVOX();
        final com.google.android.gms.ads.internal.overlay.zzm zzmVarMo34861EcrQTnpuWeUzy = zzektVar.mo34861EcrQTnpuWeUzy();
        this.f37519jtfZsNJMlC = zzektVar.mo34863ixm();
        this.f37516zyhKqkFVO = zzektVar.mo34862RSAaYb();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30275KqkFVOX)).booleanValue()) {
            m34890RSAaY(this.f37519jtfZsNJMlC, Rmgpdv.JHVYIPS, zzgwp.m37575zyhKqkFVOX());
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            AlertDialog.Builder builderM27305zyhKq = com.google.android.gms.ads.internal.util.zzs.m27305zyhKq(activityMo34864zyhKqkFVOX);
            builderM27305zyhKq.setTitle(m34879Cixm(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(m34879Cixm(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(m34879Cixm(R.string.offline_opt_in_confirm, OinyKsWeRKQE.QAVOXY), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzekq
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                    this.f37513hKqkFVOX.m34888QTnpuWeUzyhK(activityMo34864zyhKqkFVOX, zzmVarMo34861EcrQTnpuWeUzy, dialogInterface, i);
                }
            }).setNegativeButton(m34879Cixm(R.string.offline_opt_in_decline, "No thanks"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzekk
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                    this.f37500hKqkFVOX.m34884EcrQTnpuWeUzy(zzmVarMo34861EcrQTnpuWeUzy, dialogInterface, i);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.zzekl
                @Override // android.content.DialogInterface.OnCancelListener
                public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                    this.f37502hKqkFVOX.m34889wGPDjtfZ(zzmVarMo34861EcrQTnpuWeUzy, dialogInterface);
                }
            });
            builderM27305zyhKq.create().show();
            return;
        }
        m34882BRSAaYbL(activityMo34864zyhKqkFVOX, zzmVarMo34861EcrQTnpuWeUzy);
    }

    @Override // com.google.android.gms.internal.ads.zzbyu
    /* JADX INFO: renamed from: 㛦ëプᙔᩌ㻑㹂㹤ᣆ㝫㝃㭏ℒ㚉 */
    public final void mo32006(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.offline.buffering.zza zzaVar) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        String str2 = zzaVar.f24225hKqkFVOX;
        String str3 = zzaVar.f24224EcrQTnpuWeUz;
        String str4 = zzaVar.f24223VOXoBRSAa;
        String strM34887kFVOXoB = m34887kFVOXoB();
        com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27333jtfZsNJMlC(context, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent pendingIntentM34876aYbLdHgwGPDjtfZ = m34876aYbLdHgwGPDjtfZ(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentM34876aYbLdHgwGPDjtfZ2 = m34876aYbLdHgwGPDjtfZ(context, RUOsaeAVubb.XQt, str3, str2);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "offline_notification_channel");
        if (!TextUtils.isEmpty(strM34887kFVOXoB)) {
            builder.m3738RSAaYbLdHgwGP(String.format(m34879Cixm(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), strM34887kFVOXoB));
        } else {
            builder.m3738RSAaYbLdHgwGP(m34879Cixm(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        }
        builder.m3744YbLdHgwGPDjtfZsN(true).m3733EcrQTnpuWeU(pendingIntentM34876aYbLdHgwGPDjtfZ2).m3739qkFVOXoB(pendingIntentM34876aYbLdHgwGPDjtfZ).m3748xm(context.getApplicationInfo().icon).m3735lCixm(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29512Cixm)).intValue());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30209GPDjtfZsNJMlC)).booleanValue() && !str4.isEmpty()) {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        } else {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            try {
                builder.m3737DjtfZsNJMl(bitmapDecodeStream).m3736sNJMlCixm(new NotificationCompat.BigPictureStyle().m3710OXoBRSAaYbL(bitmapDecodeStream).m3711zyhKqkFVOX(null));
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, builder.m3730EcrQTnpuWeUzy());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e) {
            map.put("notification_not_shown_reason", e.getMessage());
            str = "offline_notification_failed";
        }
        m34890RSAaY(str3, str, map);
    }
}
