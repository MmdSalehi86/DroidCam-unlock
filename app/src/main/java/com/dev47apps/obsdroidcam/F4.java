package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.DecelerateInterpolator;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.core.lCixm;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class F4 extends Activity {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public View f16840VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public View f16841RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public View f16845LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final int[] f16833EcrQTnpuWeU = {R.drawable.ic_tally_idle, R.drawable.ic_tally_idle, R.drawable.ic_tally_preview, R.drawable.ic_tally_program};

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String[] f16837Cixm = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final String[] f16834XoBRSAaYbLdHgw = {"android.permission.CAMERA"};

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final String[] f16835eUzyhK = {"android.permission.RECORD_AUDIO"};

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final String[] f16836OXoBRSAa = {"android.permission.POST_NOTIFICATIONS"};

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final String[] f16838YbLdHgw = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Context f16847hKqkFVOX = null;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public PackageInfo f16844EcrQTnpuWeUz = null;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f16846jtfZsNJMlC = 1609488300900L;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public long f16842zyhKqkFVO = 1655588999000L;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f16839lCixm = 9999999999000L;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Handler f16843ZsNJMlCixm = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.dev47apps.obsdroidcam.D4
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return this.f16664hKqkFVOX.mo17424DjtfZs(message);
        }
    });

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static String m17420lCixm() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.toLowerCase().startsWith(str.toLowerCase())) {
            return str2;
        }
        return str + " " + str2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean m17421DjtfZsNJMl(Context context, String[] strArr) {
        for (String str : strArr) {
            if (context.checkSelfPermission(str) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m17422zyhKqkFVOX(final F4 f4, String str, int i, String str2, String str3) {
        f4.m17429ixm(i, str2, str3);
        lCixm.m19845oBRSAaY(str + ".e.txt", null, new lCixm.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.E4
            @Override // com.dev47apps.obsdroidcam.core.lCixm.zyhKqkFVOX
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo17162zyhKqkFVOX(int i2, String str4, String str5) {
                this.f16749zyhKqkFVOX.m17434qkFVOXoBRSAaY(i2, str4);
            }
        });
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m17423zyhKqkFVOX(Context context) {
        return Build.VERSION.SDK_INT > 32 && m17421DjtfZsNJMl(context, f16836OXoBRSAa);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public abstract boolean mo17424DjtfZs(Message message);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m17425RSAaYb() {
        WindowInsetsController insetsController;
        if (Build.VERSION.SDK_INT < 35 || (insetsController = getWindow().getInsetsController()) == null) {
            getWindow().getDecorView().setSystemUiVisibility(0);
            return;
        }
        getActionBar().show();
        getWindow().setDecorFitsSystemWindows(false);
        insetsController.show(WindowInsets.Type.systemBars());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m17426lCixm() {
        View view = this.f16845LdHgwGPDjtfZsNJM;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        this.f16841RSAaY.setVisibility(8);
        this.f16845LdHgwGPDjtfZsNJM = null;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m17427sNJMlCixm() {
        this.f16840VOXoBRSAa.setAlpha(0.0f);
        this.f16840VOXoBRSAa.setTranslationY(10.0f);
        this.f16840VOXoBRSAa.setVisibility(0);
        this.f16840VOXoBRSAa.animate().alpha(1.0f).translationY(0.0f).setStartDelay(500L).setDuration(600L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int m17428RSAaYbLdHgwGP(String str) {
        if (str == null) {
            return -1;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 4 && strArrSplit[0].equals("ok")) {
            try {
                int i = Integer.parseInt(strArrSplit[1]);
                if (strArrSplit[3].equals(UB.m18948YbLdHgwGPDjtfZsN((strArrSplit[2] + UB.m18946puWeUzyhK()).getBytes(), false))) {
                    return i;
                }
            } catch (Exception unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m17429ixm(int i, String str, String str2) {
        long j;
        String strSubstring = str;
        if (i != 200 || strSubstring == null) {
            return;
        }
        String str3 = Build.VERSION.RELEASE;
        String lowerCase = (str2 == null || str2.length() == 0) ? "xx" : str2.toLowerCase();
        int i2 = 10;
        int iIndexOf = strSubstring.indexOf(10);
        String strSubstring2 = "";
        String strSubstring3 = strSubstring2;
        String strSubstring4 = strSubstring3;
        String strSubstring5 = strSubstring4;
        while (iIndexOf > 0) {
            String strSubstring6 = strSubstring.substring(0, iIndexOf);
            UB.m18949jtfZsNJMlC(strSubstring6);
            strSubstring = strSubstring.substring(iIndexOf + 1);
            iIndexOf = strSubstring.indexOf(i2);
            if (!strSubstring6.startsWith("#") && !strSubstring6.startsWith(" ") && !strSubstring6.isEmpty()) {
                if (strSubstring6.startsWith("os=")) {
                    strSubstring4 = strSubstring6.substring(3);
                } else if (strSubstring6.startsWith("locale=")) {
                    strSubstring3 = strSubstring6.substring(7);
                } else if (strSubstring6.startsWith("platform=")) {
                    strSubstring2 = strSubstring6.substring(9);
                } else if (strSubstring6.startsWith("obs=")) {
                    strSubstring5 = strSubstring6.substring(4);
                } else {
                    if ((strSubstring2.isEmpty() || strSubstring2.contains("android")) && ((strSubstring3.isEmpty() || strSubstring3.contains(lowerCase)) && (strSubstring4.isEmpty() || strSubstring4.contains(str3)))) {
                        if (strSubstring6.startsWith("client:")) {
                            try {
                                Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, "LC70X3", Integer.parseInt(strSubstring6.substring(7)));
                            } catch (Exception unused) {
                            }
                        }
                        if (strSubstring6.startsWith("plugin:") && strSubstring5.length() > 0) {
                            try {
                                int i3 = Integer.parseInt(strSubstring6.substring(7));
                                String str4 = "LPV230_" + strSubstring5;
                                Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, str4, i3);
                                UB.m18949jtfZsNJMlC(str4 + " => " + i3);
                            } catch (Exception unused2) {
                            }
                        }
                        if (strSubstring6.startsWith("ao:")) {
                            try {
                                Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, "a0ao", Integer.parseInt(strSubstring6.substring(3)));
                            } catch (Exception unused3) {
                            }
                        }
                        if (strSubstring6.startsWith("ac:")) {
                            try {
                                Settings.m18825OXoBRSAaYbL(this.f16847hKqkFVOX, "a1ac", Integer.parseInt(strSubstring6.substring(3)));
                            } catch (Exception unused4) {
                            }
                        }
                        if (strSubstring6.startsWith("up:")) {
                            try {
                                j = 1000;
                                try {
                                    Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "uuIIt", ((long) Integer.parseInt(strSubstring6.substring(3))) * 1000);
                                } catch (Exception unused5) {
                                }
                            } catch (Exception unused6) {
                                j = 1000;
                            }
                        } else {
                            j = 1000;
                        }
                        if (strSubstring6.startsWith("cp:")) {
                            try {
                                Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "dcxSCP", ((long) Integer.parseInt(strSubstring6.substring(3))) * j);
                            } catch (Exception unused7) {
                            }
                        }
                        if (strSubstring6.startsWith("sc:")) {
                            try {
                                Settings.m18826zyhKqkFVOX(this.f16847hKqkFVOX, "a2af", Integer.parseInt(strSubstring6.substring(3)) == 1);
                            } catch (Exception unused8) {
                            }
                        }
                    }
                    strSubstring2 = "";
                    strSubstring3 = strSubstring2;
                    strSubstring4 = strSubstring3;
                    strSubstring5 = strSubstring4;
                }
            }
            i2 = 10;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m17430ixm(boolean z) {
        ArrayList arrayList = new ArrayList(4);
        if (z) {
            arrayList.addAll(Arrays.asList(f16834XoBRSAaYbLdHgw));
            arrayList.addAll(Arrays.asList(f16835eUzyhK));
            if (Build.VERSION.SDK_INT > 32) {
                arrayList.addAll(Arrays.asList(f16836OXoBRSAa));
            }
        } else {
            arrayList.addAll(Arrays.asList(f16837Cixm));
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (!m17421DjtfZsNJMl(this, strArr)) {
            return false;
        }
        requestPermissions(strArr, 0);
        return true;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m17431AaYbLdHgwGPDjtfZ(int i) {
        if (i == 0) {
            m17432jtfZsNJMlC();
        } else {
            m17425RSAaYb();
        }
        setRequestedOrientation(i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m17432jtfZsNJMlC() {
        WindowInsetsController insetsController;
        if (Build.VERSION.SDK_INT < 35 || (insetsController = getWindow().getInsetsController()) == null) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        closeOptionsMenu();
        getActionBar().hide();
        insetsController.setSystemBarsBehavior(2);
        insetsController.hide(WindowInsets.Type.systemBars());
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m17433xm() {
        if (this.f16845LdHgwGPDjtfZsNJM == null) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            if (this.f16845LdHgwGPDjtfZsNJM.getVisibility() == 0) {
                this.f16845LdHgwGPDjtfZsNJM.setVisibility(8);
                this.f16841RSAaY.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f16845LdHgwGPDjtfZsNJM.getVisibility() == 8) {
            this.f16845LdHgwGPDjtfZsNJM.setVisibility(0);
            this.f16841RSAaY.setVisibility(0);
            return;
        }
        if (this.f16841RSAaY.getVisibility() != 0) {
            View viewFindViewById = findViewById(R.id.connect_hint_txt);
            this.f16845LdHgwGPDjtfZsNJM = viewFindViewById;
            viewFindViewById.setAlpha(0.0f);
            this.f16845LdHgwGPDjtfZsNJM.setTranslationY(10.0f);
            this.f16845LdHgwGPDjtfZsNJM.setVisibility(0);
            this.f16845LdHgwGPDjtfZsNJM.animate().alpha(1.0f).translationY(0.0f).setStartDelay(1200L).setDuration(600L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
            this.f16841RSAaY.setAlpha(0.0f);
            this.f16841RSAaY.setTranslationY(20.0f);
            this.f16841RSAaY.setVisibility(0);
            this.f16841RSAaY.animate().alpha(1.0f).translationY(0.0f).setStartDelay(2000L).setDuration(800L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m17434qkFVOXoBRSAaY(int i, String str) {
        long j;
        if (i != 200 || str == null) {
            return;
        }
        String str2 = this.f16844EcrQTnpuWeUz.versionCode + ":";
        int iIndexOf = str.indexOf(10);
        while (true) {
            if (iIndexOf > 0) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.startsWith(str2) && strSubstring.length() > str2.length()) {
                    try {
                        j = Long.parseLong(strSubstring.substring(str2.length()));
                        break;
                    } catch (Exception e) {
                        UB.m18950qkFVOXoBRSAaY(e.toString());
                        j = 0;
                        break;
                    }
                }
                str = str.substring(iIndexOf + 1);
                iIndexOf = str.indexOf(10);
            }
            j = 0;
            break;
        }
        if (j > 0) {
            Settings.m18815DjtfZsNJMl(this.f16847hKqkFVOX, "llugz", j);
            this.f16839lCixm = j;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!AbstractC0664gc.m20354ixm()) {
            this.f16847hKqkFVOX = this;
            setContentView(R.layout.activity_main);
            String packageName = getPackageName();
            if (!packageName.equals("com.dev47apps.obsdroidcam")) {
                finish();
            }
            try {
                this.f16844EcrQTnpuWeUz = getPackageManager().getPackageInfo(packageName, 64);
            } catch (Exception unused) {
                finish();
            }
            final String str = new String(UB.f17859DjtfZs) + this.f16844EcrQTnpuWeUz.packageName;
            lCixm.m19845oBRSAaY(str + DkmxfR.kttszIE, null, new lCixm.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.C4
                @Override // com.dev47apps.obsdroidcam.core.lCixm.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final void mo17162zyhKqkFVOX(int i, String str2, String str3) {
                    F4.m17422zyhKqkFVOX(this.f16600zyhKqkFVOX, str, i, str2, str3);
                }
            });
            return;
        }
        finish();
    }
}
