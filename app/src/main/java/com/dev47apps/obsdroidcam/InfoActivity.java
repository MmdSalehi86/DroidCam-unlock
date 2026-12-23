package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.core.lCixm;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class InfoActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public TextView f17032lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public PackageManager f17033VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Context f17034RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public TextView f17035zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public View f17038LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public TextView f17039jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final C1966sNJMlC f17040hKqkFVOX = new C1966sNJMlC(this);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f17037EcrQTnpuWeUz = "";

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Handler f17036ZsNJMlCixm = new Handler(new Handler.Callback() { // from class: com.dev47apps.obsdroidcam.c
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return InfoActivity.m17720zyhKqkFVOX(message);
        }
    });

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.InfoActivity$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends ByteArrayOutputStream {
        public zyhKqkFVOX(int i) {
            super(i);
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public byte[] m17727zyhKqkFVOX() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m17716EcrQTnpuWeUzy(final InfoActivity infoActivity, final int i, final String str, String str2) {
        if (infoActivity.f17040hKqkFVOX.f22078ixm.isShowing()) {
            infoActivity.f17036ZsNJMlCixm.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.f
                @Override // java.lang.Runnable
                public final void run() {
                    InfoActivity.m17719ixm(this.f18973hKqkFVOX, i, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m17717DjtfZs(Context context, String str) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            Toast.makeText(context, "Error opening URL!", 0).show();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ void m17718RSAaYb(InfoActivity infoActivity, int i) throws Throwable {
        if (i != 1) {
            infoActivity.getClass();
        } else {
            infoActivity.f17040hKqkFVOX.m24273ixm(infoActivity.f17034RSAaY);
            infoActivity.m17726zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m17719ixm(InfoActivity infoActivity, int i, String str) {
        infoActivity.f17040hKqkFVOX.m24268EcrQTnpuWeU();
        if (i == 200 && str != null && str.startsWith("logcat")) {
            infoActivity.m17724RSAaYbLdHgwGP("DroidCamOBS: " + str, "Please describe the problem or steps to repeat:\n");
            return;
        }
        Toast.makeText(infoActivity.f17034RSAaY, "Error submitting logs", 0).show();
        StringBuilder sb = new StringBuilder();
        sb.append("error submitting logs: ");
        sb.append(i);
        sb.append("\n");
        if (str != null && str.length() > 0) {
            sb.append(str);
            sb.append("\n");
        }
        infoActivity.m17724RSAaYbLdHgwGP("DroidCamOBS", sb.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ boolean m17720zyhKqkFVOX(Message message) {
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m17721jtfZsNJMlC(Context context, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        try {
            context.startActivity(Intent.createChooser(intent, "Share"));
        } catch (Exception unused) {
            Toast.makeText(context, "Error opening share options!", 0).show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m17722lCixm(view.getId());
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UB.m18949jtfZsNJMlC("info page created");
        setContentView(R.layout.activity_info);
        if (getActionBar() != null) {
            getActionBar().setDisplayHomeAsUpEnabled(true);
        }
        findViewById(R.id.terms_link).setOnClickListener(this);
        findViewById(R.id.btn_pro).setOnClickListener(this);
        findViewById(R.id.btn_follow).setOnClickListener(this);
        findViewById(R.id.btn_rate_app).setOnClickListener(this);
        findViewById(R.id.btn_bug_report).setOnClickListener(this);
        findViewById(R.id.btn_faqs_client).setOnClickListener(this);
        findViewById(R.id.btn_faqs_plugin).setOnClickListener(this);
        findViewById(R.id.link_droidcam_app).setOnClickListener(this);
        findViewById(R.id.link_droidcam_obs).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.client_setup_info);
        this.f17039jtfZsNJMlC = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(R.id.plugin_setup_info);
        this.f17035zyhKqkFVO = textView2;
        textView2.setOnClickListener(this);
        View viewFindViewById = findViewById(R.id.open_settings);
        this.f17038LdHgwGPDjtfZsNJM = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f17032lCixm = (TextView) findViewById(R.id.usb_setup_info);
        this.f17034RSAaY = this;
        this.f17033VOXoBRSAa = getPackageManager();
        String packageName = getPackageName();
        this.f17037EcrQTnpuWeUz = "https://play.google.com/store/apps/details?id=" + packageName;
        StringBuilder sb = new StringBuilder();
        try {
            PackageInfo packageInfo = this.f17033VOXoBRSAa.getPackageInfo(packageName, 0);
            sb.append(getText(R.string.app_name));
            sb.append(' ');
            sb.append(packageInfo.versionName);
            sb.append(", ");
        } catch (Exception unused) {
        }
        sb.append("© ");
        sb.append(2026);
        sb.append(" DEV47APPS");
        ((TextView) findViewById(R.id.info_version)).setText(sb.toString());
        if (getIntent().hasExtra("dev47apps:obsdroidcam:ctl1")) {
            findViewById(R.id.btn_pro).setVisibility(8);
        }
        if (getIntent().hasExtra("usb:setup")) {
            this.f17032lCixm.setBackgroundColor(872094311);
        } else {
            if (!getIntent().hasExtra("app:setup")) {
                return;
            }
            this.f17039jtfZsNJMlC.setBackgroundColor(872094311);
            this.f17035zyhKqkFVO.setBackgroundColor(872094311);
            this.f17032lCixm.setVisibility(8);
            this.f17038LdHgwGPDjtfZsNJM.setVisibility(8);
            findViewById(R.id.usb_setup_title).setVisibility(8);
        }
        findViewById(R.id.btn_bug_report).setVisibility(8);
        findViewById(R.id.btn_rate_app).setVisibility(8);
        findViewById(R.id.btn_follow).setVisibility(8);
        findViewById(R.id.btn_pro).setVisibility(8);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getIntent().hasExtra("bug:report")) {
            m17722lCixm(R.id.btn_bug_report);
        } else {
            if (getIntent().hasExtra("app:setup")) {
                return;
            }
            m17723DjtfZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m17722lCixm(int i) {
        switch (i) {
            case R.id.btn_bug_report /* 2131296402 */:
                if (AbstractC0664gc.m20355zyhKqkFVOX(this.f17033VOXoBRSAa)) {
                    UB.m18950qkFVOXoBRSAaY("!!");
                }
                this.f17040hKqkFVOX.m24278zyhKqkFVOX(R.string.bug_report, R.string.bug_report_confirm, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.d
                    @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo19696zyhKqkFVOX(int i2) throws Throwable {
                        InfoActivity.m17718RSAaYb(this.f18788zyhKqkFVOX, i2);
                    }
                });
                break;
            case R.id.btn_faqs_client /* 2131296403 */:
                m17717DjtfZs(this, "https://droidcam.app/more-help");
                break;
            case R.id.btn_faqs_plugin /* 2131296404 */:
                m17717DjtfZs(this, "https://droidcam.app/more-help-obs");
                break;
            case R.id.btn_follow /* 2131296405 */:
                m17717DjtfZs(this, "https://twitter.com/dev47apps");
                break;
            case R.id.btn_pro /* 2131296414 */:
                setResult(8);
                finish();
                break;
            case R.id.btn_rate_app /* 2131296415 */:
                m17717DjtfZs(this, this.f17037EcrQTnpuWeUz);
                break;
            case R.id.client_setup_info /* 2131296443 */:
            case R.id.link_droidcam_app /* 2131296603 */:
                m17721jtfZsNJMlC(this, "droidcam.app");
                break;
            case R.id.link_droidcam_obs /* 2131296604 */:
            case R.id.plugin_setup_info /* 2131296741 */:
                m17721jtfZsNJMlC(this, "droidcam.app/obs");
                break;
            case R.id.open_settings /* 2131296721 */:
                try {
                    try {
                        if (!Settings.m18808EcrQTnpuWeUzy(this)) {
                            startActivity(new Intent("android.settings.DEVICE_INFO_SETTINGS"));
                        } else {
                            startActivity(new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"));
                        }
                    } catch (Exception unused) {
                        startActivity(new Intent("android.settings.SETTINGS"));
                        return;
                    }
                } catch (Exception unused2) {
                    Toast.makeText(this.f17034RSAaY, R.string.e_phone_settings, 0).show();
                    return;
                }
                break;
            case R.id.terms_link /* 2131296850 */:
                m17717DjtfZs(this, "https://www.dev47apps.com/droidcam-terms-privacy.html");
                break;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m17723DjtfZsNJMl() {
        if (!Settings.m18808EcrQTnpuWeUzy(this)) {
            this.f17032lCixm.setText(R.string.enable_dev_options);
        } else {
            if (Settings.m18819ixm(this)) {
                this.f17032lCixm.setText(R.string.usb_setup_ok);
                this.f17032lCixm.setBackgroundColor(0);
                this.f17038LdHgwGPDjtfZsNJM.setVisibility(8);
                return;
            }
            this.f17032lCixm.setText(R.string.enable_usb_debugging);
        }
        this.f17038LdHgwGPDjtfZsNJM.setVisibility(0);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m17724RSAaYbLdHgwGP(String str, String str2) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"dev47apps@gmail.com"});
        intent.putExtra("android.intent.extra.SUBJECT", str);
        if (str2 != null) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        startActivity(Intent.createChooser(intent, "Email"));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0041: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:66), block:B:18:0x0041 */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zyhKqkFVOX m17725qkFVOXoBRSAaY() throws Throwable {
        Process processExec;
        Process process;
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(32768);
        Process process2 = null;
        try {
            try {
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(zyhkqkfvox);
                    try {
                        processExec = Runtime.getRuntime().exec("logcat -t 9000");
                        try {
                            byte[] bArr = new byte[Buffer.SEGMENTING_THRESHOLD];
                            InputStream inputStream = processExec.getInputStream();
                            do {
                                int i = inputStream.read(bArr);
                                if (i < 0) {
                                    break;
                                }
                                gZIPOutputStream.write(bArr, 0, i);
                            } while (zyhkqkfvox.getCount() < 32768);
                            gZIPOutputStream.close();
                            inputStream.close();
                            gZIPOutputStream.close();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    process2 = process;
                    if (process2 != null) {
                        process2.destroy();
                    }
                    throw th;
                }
            } catch (Exception e) {
                e = e;
                zyhkqkfvox.reset();
                UB.m18950qkFVOXoBRSAaY(e.toString());
                if (0 != 0) {
                }
                if (zyhkqkfvox.getCount() != 0) {
                    return zyhkqkfvox;
                }
                this.f17040hKqkFVOX.m24275zyhKq(R.string.bug_report, 0, "Error: Got empty log capture", null);
                return null;
            }
        } catch (Exception e2) {
            e = e2;
            processExec = null;
            zyhkqkfvox.reset();
            UB.m18950qkFVOXoBRSAaY(e.toString());
            if (0 != 0) {
            }
            if (zyhkqkfvox.getCount() != 0) {
                return zyhkqkfvox;
            }
            this.f17040hKqkFVOX.m24275zyhKq(R.string.bug_report, 0, "Error: Got empty log capture", null);
            return null;
        } catch (Throwable th5) {
            th = th5;
            if (process2 != null) {
                process2.destroy();
            }
            throw th;
        }
        processExec.destroy();
        if (zyhkqkfvox.getCount() != 0) {
            return zyhkqkfvox;
        }
        this.f17040hKqkFVOX.m24275zyhKq(R.string.bug_report, 0, "Error: Got empty log capture", null);
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m17726zyhKqkFVOX() throws Throwable {
        zyhKqkFVOX zyhkqkfvoxM17725qkFVOXoBRSAaY = m17725qkFVOXoBRSAaY();
        if (zyhkqkfvoxM17725qkFVOXoBRSAaY != null) {
            lCixm.m19844qkFVOXoBRSAaY(new String(UB.f17863lCixm), null, "droidcam/logcat", zyhkqkfvoxM17725qkFVOXoBRSAaY.m17727zyhKqkFVOX(), zyhkqkfvoxM17725qkFVOXoBRSAaY.getCount(), new lCixm.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.e
                @Override // com.dev47apps.obsdroidcam.core.lCixm.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo17162zyhKqkFVOX(int i, String str, String str2) {
                    InfoActivity.m17716EcrQTnpuWeUzy(this.f18868zyhKqkFVOX, i, str, str2);
                }
            });
        }
    }
}
