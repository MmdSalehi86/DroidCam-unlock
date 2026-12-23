package com.dev47apps.obsdroidcam;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ɱs㥦NᴡJ㳭ÀᨷðဉM㢫éᮼúᆓlᚇþឞù㝈òኄÿᶝCᘷµ㿝ñ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1966sNJMlC {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Context f22077RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f22079zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AlertDialog f22076EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ProgressDialog f22078ixm = null;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ɱs㥦NᴡJ㳭ÀᨷðဉM㢫éᮼúᆓlᚇþឞù㝈òኄÿᶝCᘷµ㿝ñ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public interface zyhKqkFVOX {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo19696zyhKqkFVOX(int i);
    }

    public C1966sNJMlC(Context context) {
        this.f22077RSAaYb = context;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ void m24262puWeUzyhK(zyhKqkFVOX zyhkqkfvox, DialogInterface dialogInterface, int i) {
        if (zyhkqkfvox != null) {
            zyhkqkfvox.mo19696zyhKqkFVOX(1);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m24267DjtfZs(int i, int i2) {
        m24272qkFVOXoB(i, i2, null);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m24268EcrQTnpuWeU() {
        AlertDialog alertDialog = this.f22076EcrQTnpuWeUzy;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        ProgressDialog progressDialog = this.f22078ixm;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m24269lCixm(final zyhKqkFVOX zyhkqkfvox) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f22077RSAaYb);
        builder.setTitle(R.string.restore_fail_title);
        builder.setMessage(R.string.restore_fail_text);
        builder.setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null);
        builder.setNeutralButton(R.string.get_pro, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.ṤæᆫY㝼Ð㤞bᨎÓᖧL㢆dᝮHὃì㳾gℳw㦷á㶇GቲPፚD㖸j㝇Çሄtᄿâ㪥Û㑷f㽽Áㅼà㦫Z㗶èᢀÙ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zyhkqkfvox.mo19696zyhKqkFVOX(1);
            }
        });
        AlertDialog alertDialogCreate = builder.setCancelable(true).create();
        this.f22076EcrQTnpuWeUzy = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m24270DjtfZsNJMl() {
        this.f22079zyhKqkFVOX = true;
        m24268EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m24271RSAaYbLdHgwGP() {
        this.f22079zyhKqkFVOX = false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m24272qkFVOXoB(int i, int i2, zyhKqkFVOX zyhkqkfvox) {
        m24275zyhKq(i, i2, null, zyhkqkfvox);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m24273ixm(Context context) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        if (this.f22078ixm == null) {
            ProgressDialog progressDialog = new ProgressDialog(context);
            this.f22078ixm = progressDialog;
            progressDialog.setCancelable(true);
        }
        this.f22078ixm.show();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m24274YbLdHgwGPDjtfZsN(int i) {
        m24267DjtfZs(R.string.app_name, i);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m24275zyhKq(int i, int i2, String str, final zyhKqkFVOX zyhkqkfvox) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f22077RSAaYb);
        builder.setIcon(R.drawable.ic_info);
        builder.setTitle(i);
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.リq㻠ÍᓤkႥF㬜VᘸçኳO㻯ÕᇷØ㽜XᡵÞⳁöㇶÒᏉä㟘o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                C1966sNJMlC.m24262puWeUzyhK(zyhkqkfvox, dialogInterface, i3);
            }
        });
        if (i2 != 0) {
            builder.setMessage(i2);
        } else {
            builder.setMessage(str);
        }
        AlertDialog alertDialogCreate = builder.setCancelable(true).create();
        this.f22076EcrQTnpuWeUzy = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m24276xm(int i, int i2, String[] strArr, final zyhKqkFVOX zyhkqkfvox) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f22077RSAaYb);
        builder.setTitle(i);
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.dev47apps.obsdroidcam.㷜âኾÛᰘfᇔÁởàቪZᆶèᬥÙ㪞sㆍNያJჯÀ㔎ðᔤMᥤé㬑úᮋl㼍þ㯱ùᚿòḠÿ㲬Cⅹµ㟕ñᛑåᾷiᛰx㵨m㖃Ëᘯë㤩ᇛᜂ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zyhkqkfvox.mo19696zyhKqkFVOX(-1);
            }
        });
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.㩞RቝSὊA㺨Ñ㮑aጊê㨭ãᦈæ㼙YḓÐ㸚b㗗Ó㴩Lᇋd㣑Hᠵì㯅g㿌w㴊á㠌GᓉPᗚD
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                zyhkqkfvox.mo19696zyhKqkFVOX(i3);
            }
        };
        if (strArr != null) {
            builder.setItems(strArr, onClickListener);
        } else {
            builder.setItems(i2, onClickListener);
        }
        AlertDialog alertDialogCreate = builder.setCancelable(true).create();
        this.f22076EcrQTnpuWeUzy = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m24277OXoBRSAaYbL(final zyhKqkFVOX zyhkqkfvox) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f22077RSAaYb);
        builder.setTitle(R.string.thanks_for_using);
        builder.setMessage(R.string.ad_consent_msg);
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.dev47apps.obsdroidcam.ᗅrㆼîᗫQⵯøᾰTゾnᖋÌㄥp㸛u㕮Wᮝõ㫲eᲈU㨂ÈᏽÉ㒌Úዳzᐬûᆦy㶌Å
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zyhkqkfvox.mo19696zyhKqkFVOX(0);
            }
        });
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.ⅯÃ㪏ÄⲲï㤴Ý㲍h㨛ô㯵KᄩÏ㗮Â㟭qᓛÍ㧻kὓF㫋VᣦçẾO㵢Õ㥪Ø㖬XᦜÞệöㅁÒዮäᎲoẩB㳦í㞔ü㠲ÎẦÔ㶫ýᮊRṲSᯛA
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zyhkqkfvox.mo19696zyhKqkFVOX(1);
            }
        });
        builder.setNeutralButton(R.string.get_pro, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.ᶌÃᆤÄᘬïᙲÝᢷh㻓ô㭗K㞽Ï㔅ÂጎqᲹÍ㕶k㐢FᶥVゝçⶂO㟧Õ㐑ØᎂX㘯Þ㒡ö㑾Ò㻜äᒈoⲻBᔭí〼üㆅÎㄜÔⳄýሉRḎSᘩA㶤Ñ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zyhkqkfvox.mo19696zyhKqkFVOX(2);
            }
        });
        AlertDialog alertDialogCreate = builder.setCancelable(false).create();
        this.f22076EcrQTnpuWeUzy = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m24278zyhKqkFVOX(int i, int i2, final zyhKqkFVOX zyhkqkfvox) {
        m24268EcrQTnpuWeU();
        if (this.f22079zyhKqkFVOX) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f22077RSAaYb);
        builder.setTitle(i);
        builder.setMessage(i2);
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.dev47apps.obsdroidcam.㙧Òᛎä㾥oⷉBᕺí㡹üㄢÎ㱍Ôⶁý㲄RⳡS㻃A㨘Ñᦗaこêᕻãᛂæ㚞Y㨷Ðṇb㕚Ó㯝L㭬dᧆH㦑ì
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                zyhkqkfvox.mo19696zyhKqkFVOX(0);
            }
        });
        builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.ἕDṔj㱁Çᬡt㿞â㾮Û㨩f㳙Á㔮à㔧Z㶡èᚅÙᲩs㞺NᇩJⶩÀ㨌ð㾚M㝎é㵋úᾛlⰊþ㕎ù㣌òᏬÿᆃCṵµⴶñ㶯å
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                zyhkqkfvox.mo19696zyhKqkFVOX(0);
            }
        });
        builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.dev47apps.obsdroidcam.㪞IㆍóያÊჯÜ㔎Æᔤªᥤº㬑Eᮋc㼍r㯱îᚿQḠø㲬Tⅹn㟕Ìᛑpᾷu
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                zyhkqkfvox.mo19696zyhKqkFVOX(1);
            }
        });
        AlertDialog alertDialogCreate = builder.setCancelable(true).create();
        this.f22076EcrQTnpuWeUzy = alertDialogCreate;
        alertDialogCreate.show();
    }
}
