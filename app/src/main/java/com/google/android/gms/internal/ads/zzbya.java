package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbya extends zzbyg {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzcku f31062DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f31063RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f31064fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public LinearLayout f31065EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f31066lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public RelativeLayout f31067DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ImageView f31068RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Activity f31069qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public ViewGroup f31070ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f31071ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f31072puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Object f31073YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zzcne f31074zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f31075jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f31076qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public PopupWindow f31077OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzbyh f31078zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f31079oBRSAaY;

    static {
        CollectionUtils.m28742jtfZsNJMlC("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
    }

    public zzbya(zzcku zzckuVar, zzbyh zzbyhVar) {
        super(zzckuVar, "resize");
        this.f31071ixm = "top-right";
        this.f31063RSAaYb = true;
        this.f31079oBRSAaY = 0;
        this.f31075jtfZsNJMlC = 0;
        this.f31076qkFVOXoBRSAaY = -1;
        this.f31072puWeUzyhK = 0;
        this.f31066lCixm = 0;
        this.f31064fZsNJMl = -1;
        this.f31073YbLdHgwGPDjtfZsN = new Object();
        this.f31062DjtfZs = zzckuVar;
        this.f31069qkFVOXoB = zzckuVar.mo32494puWeUzyhK();
        this.f31078zyhKqkFVOX = zzbyhVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m31971DjtfZs(int i, int i2) {
        this.f31079oBRSAaY = i;
        this.f31075jtfZsNJMlC = i2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m31972fZsNJMl(int i, int i2, boolean z) {
        synchronized (this.f31073YbLdHgwGPDjtfZsN) {
            this.f31079oBRSAaY = i;
            this.f31075jtfZsNJMlC = i2;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m31973lCixm(final boolean z) {
        synchronized (this.f31073YbLdHgwGPDjtfZsN) {
            try {
                if (this.f31077OXoBRSAaYbL != null) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29844aYbLdHgwGPDjtf)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        m31974qkFVOXoB(z);
                    } else {
                        zzcfr.f31542jtfZsNJMlC.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxz
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.f31061hKqkFVOX.m31974qkFVOXoB(z);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m31976YbLdHgwGPDjtfZsN() {
        boolean z;
        synchronized (this.f31073YbLdHgwGPDjtfZsN) {
            z = this.f31077OXoBRSAaYbL != null;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0246 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x024e A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x026b A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0277 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02ab A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0318  */
    /* JADX WARN: Code duplicated, block: B:138:0x0320 A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0327  */
    /* JADX WARN: Code duplicated, block: B:142:0x032f A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0336  */
    /* JADX WARN: Code duplicated, block: B:146:0x033e A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0345  */
    /* JADX WARN: Code duplicated, block: B:150:0x034d A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0354  */
    /* JADX WARN: Code duplicated, block: B:154:0x035c A[Catch: all -> 0x0014, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0363  */
    /* JADX WARN: Code duplicated, block: B:158:0x036b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0371 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03b4 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0427 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0120, B:63:0x012c, B:123:0x0246, B:124:0x024c, B:126:0x024e, B:128:0x026b, B:130:0x0277, B:132:0x02ae, B:138:0x0320, B:161:0x0377, B:162:0x038f, B:163:0x03ac, B:165:0x03b4, B:166:0x03bb, B:167:0x03e2, B:170:0x03e5, B:172:0x0413, B:173:0x0425, B:142:0x032f, B:146:0x033e, B:150:0x034d, B:154:0x035c, B:159:0x036d, B:160:0x0371, B:131:0x02ab, B:175:0x0427, B:176:0x042c, B:65:0x0136, B:67:0x013a, B:72:0x014d, B:98:0x01d8, B:100:0x01db, B:102:0x01df, B:76:0x0165, B:77:0x0170, B:82:0x0181, B:86:0x0194, B:90:0x01a4, B:91:0x01ac, B:95:0x01b8, B:96:0x01cb, B:106:0x01e8, B:107:0x01f7, B:113:0x021d, B:119:0x022d, B:116:0x0223, B:118:0x022b, B:110:0x0215, B:112:0x021b, B:120:0x0232, B:121:0x023b, B:178:0x042e, B:179:0x0433, B:181:0x0435, B:182:0x043a), top: B:186:0x0009, inners: #1 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m31975puWeUzyhK(Map map) {
        int[] iArr;
        int iM27012oBRSAaY;
        int iM27012oBRSAaY2;
        ViewParent parent;
        ViewGroup viewGroup;
        PopupWindow popupWindow;
        RelativeLayout.LayoutParams layoutParams;
        String str;
        int i;
        int i2;
        zzbyh zzbyhVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        synchronized (this.f31073YbLdHgwGPDjtfZsN) {
            try {
                Activity activity = this.f31069qkFVOXoB;
                if (activity == null) {
                    m31991EcrQTnpuWeUzy("Not an activity context. Cannot resize.");
                    return;
                }
                zzcku zzckuVar = this.f31062DjtfZs;
                if (zzckuVar.mo32708YbLdHgw() == null) {
                    m31991EcrQTnpuWeUzy("Webview is not yet available, size is not set.");
                    return;
                }
                if (zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY()) {
                    m31991EcrQTnpuWeUzy("Is interstitial. Cannot resize an interstitial.");
                    return;
                }
                if (zzckuVar.mo32694ZsNJMlCixm()) {
                    m31991EcrQTnpuWeUzy("Cannot resize an expanded banner.");
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    this.f31064fZsNJMl = com.google.android.gms.ads.internal.util.zzs.m27287DjtfZsNJMl((String) map.get("width"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    this.f31076qkFVOXoBRSAaY = com.google.android.gms.ads.internal.util.zzs.m27287DjtfZsNJMl((String) map.get("height"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    this.f31072puWeUzyhK = com.google.android.gms.ads.internal.util.zzs.m27287DjtfZsNJMl((String) map.get("offsetX"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    this.f31066lCixm = com.google.android.gms.ads.internal.util.zzs.m27287DjtfZsNJMl((String) map.get("offsetY"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                    this.f31063RSAaYb = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                }
                String str2 = (String) map.get("customClosePosition");
                if (!TextUtils.isEmpty(str2)) {
                    this.f31071ixm = str2;
                }
                if (this.f31064fZsNJMl < 0 || this.f31076qkFVOXoBRSAaY < 0) {
                    m31991EcrQTnpuWeUzy("Invalid width and height options. Cannot resize.");
                    return;
                }
                Window window = activity.getWindow();
                if (window != null && window.getDecorView() != null) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    int[] iArrM27278RSAaY = com.google.android.gms.ads.internal.util.zzs.m27278RSAaY(activity);
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    int[] iArrM27286sNJMlCixm = com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm(activity);
                    int i9 = iArrM27278RSAaY[0];
                    int i10 = iArrM27278RSAaY[1];
                    int i11 = this.f31064fZsNJMl;
                    if (i11 < 50 || i11 > i9) {
                        int i12 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Width is too small or too large.");
                    } else {
                        int i13 = this.f31076qkFVOXoBRSAaY;
                        if (i13 < 50 || i13 > i10) {
                            int i14 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Height is too small or too large.");
                        } else {
                            if (i13 != i10 || i11 != i9) {
                                boolean z = this.f31063RSAaYb;
                                if (z) {
                                    String str3 = this.f31071ixm;
                                    switch (str3) {
                                        case "center":
                                            i5 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + (i11 >> 1)) - 25;
                                            i6 = ((this.f31075jtfZsNJMlC + this.f31066lCixm) + (i13 >> 1)) - 25;
                                            i3 = i5;
                                            i7 = i6;
                                            break;
                                        case "top-left":
                                            i3 = this.f31079oBRSAaY + this.f31072puWeUzyhK;
                                            i4 = this.f31075jtfZsNJMlC;
                                        case "bottom-left":
                                            i5 = this.f31079oBRSAaY + this.f31072puWeUzyhK;
                                            i8 = this.f31075jtfZsNJMlC;
                                            i6 = ((i8 + this.f31066lCixm) + i13) - 50;
                                            i3 = i5;
                                            i7 = i6;
                                            break;
                                        case "bottom-right":
                                            i5 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + i11) - 50;
                                            i8 = this.f31075jtfZsNJMlC;
                                            i6 = ((i8 + this.f31066lCixm) + i13) - 50;
                                            i3 = i5;
                                            i7 = i6;
                                            break;
                                        case "bottom-center":
                                            i5 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + (i11 >> 1)) - 25;
                                            i8 = this.f31075jtfZsNJMlC;
                                            i6 = ((i8 + this.f31066lCixm) + i13) - 50;
                                            i3 = i5;
                                            i7 = i6;
                                            break;
                                        case "top-center":
                                            i3 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + (i11 >> 1)) - 25;
                                            i7 = this.f31075jtfZsNJMlC + this.f31066lCixm;
                                            break;
                                        default:
                                            if (str3.equals("center")) {
                                                i5 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + (i11 >> 1)) - 25;
                                                i6 = ((this.f31075jtfZsNJMlC + this.f31066lCixm) + (i13 >> 1)) - 25;
                                                i3 = i5;
                                                i7 = i6;
                                                break;
                                            }
                                            i3 = ((this.f31079oBRSAaY + this.f31072puWeUzyhK) + i11) - 50;
                                            i4 = this.f31075jtfZsNJMlC;
                                            i7 = i4 + this.f31066lCixm;
                                            break;
                                    }
                                    if (i3 < 0 || i3 + 50 > i9 || i7 < iArrM27286sNJMlCixm[0] || i7 + 50 > iArrM27286sNJMlCixm[1]) {
                                    }
                                    if (iArr == null) {
                                        m31991EcrQTnpuWeUzy(bSkeQy.DpH);
                                        return;
                                    }
                                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                    iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31064fZsNJMl);
                                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                    iM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31076qkFVOXoBRSAaY);
                                    parent = ((View) zzckuVar).getParent();
                                    if (!(parent instanceof ViewGroup)) {
                                        m31991EcrQTnpuWeUzy("Webview is detached, probably in the middle of a resize or expand.");
                                        return;
                                    }
                                    viewGroup = (ViewGroup) parent;
                                    viewGroup.removeView((View) zzckuVar);
                                    popupWindow = this.f31077OXoBRSAaYbL;
                                    if (popupWindow == null) {
                                        this.f31070ixm = viewGroup;
                                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                        ((View) zzckuVar).setDrawingCacheEnabled(true);
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) zzckuVar).getDrawingCache());
                                        ((View) zzckuVar).setDrawingCacheEnabled(false);
                                        ImageView imageView = new ImageView(activity);
                                        this.f31068RSAaYbLdHgwGP = imageView;
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                        this.f31074zyhKq = zzckuVar.mo32708YbLdHgw();
                                        this.f31070ixm.addView(this.f31068RSAaYbLdHgwGP);
                                    } else {
                                        popupWindow.dismiss();
                                    }
                                    RelativeLayout relativeLayout = new RelativeLayout(activity);
                                    this.f31067DjtfZsNJMl = relativeLayout;
                                    relativeLayout.setBackgroundColor(0);
                                    this.f31067DjtfZsNJMl.setLayoutParams(new ViewGroup.LayoutParams(iM27012oBRSAaY, iM27012oBRSAaY2));
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    PopupWindow popupWindow2 = new PopupWindow((View) this.f31067DjtfZsNJMl, iM27012oBRSAaY, iM27012oBRSAaY2, false);
                                    this.f31077OXoBRSAaYbL = popupWindow2;
                                    popupWindow2.setOutsideTouchable(false);
                                    this.f31077OXoBRSAaYbL.setTouchable(true);
                                    this.f31077OXoBRSAaYbL.setClippingEnabled(!this.f31063RSAaYb);
                                    this.f31067DjtfZsNJMl.addView((View) zzckuVar, -1, -1);
                                    this.f31065EcrQTnpuWeU = new LinearLayout(activity);
                                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                    int iM27012oBRSAaY3 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50);
                                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                    layoutParams = new RelativeLayout.LayoutParams(iM27012oBRSAaY3, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50));
                                    str = this.f31071ixm;
                                    switch (str.hashCode()) {
                                        case -1364013995:
                                            if (!str.equals("center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(13);
                                            }
                                            break;
                                        case -1012429441:
                                            if (!str.equals("top-left")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(9);
                                            }
                                            break;
                                        case -655373719:
                                            if (!str.equals("bottom-left")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(9);
                                            }
                                            break;
                                        case 1163912186:
                                            if (!str.equals("bottom-right")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(11);
                                            }
                                            break;
                                        case 1288627767:
                                            if (!str.equals("bottom-center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(12);
                                                layoutParams.addRule(14);
                                            }
                                            break;
                                        case 1755462605:
                                            if (!str.equals("top-center")) {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(11);
                                            } else {
                                                layoutParams.addRule(10);
                                                layoutParams.addRule(14);
                                            }
                                            break;
                                        default:
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                            break;
                                    }
                                    this.f31065EcrQTnpuWeU.setOnClickListener(new zzbxy(this));
                                    this.f31065EcrQTnpuWeU.setContentDescription("Close button");
                                    this.f31067DjtfZsNJMl.addView(this.f31065EcrQTnpuWeU, layoutParams);
                                    try {
                                        PopupWindow popupWindow3 = this.f31077OXoBRSAaYbL;
                                        View decorView = window.getDecorView();
                                        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                        int iM27012oBRSAaY4 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[0]);
                                        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                        popupWindow3.showAtLocation(decorView, 0, iM27012oBRSAaY4, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[1]));
                                        i = iArr[0];
                                        i2 = iArr[1];
                                        zzbyhVar = this.f31078zyhKqkFVOX;
                                        if (zzbyhVar != null) {
                                            zzbyhVar.mo31998zyhKqkFVOX(i, i2, this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                                        }
                                        this.f31062DjtfZs.mo32682LdHgwGPDj(zzcne.m32850ixm(iM27012oBRSAaY, iM27012oBRSAaY2));
                                        int i15 = iArr[0];
                                        int i16 = iArr[1];
                                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                        m31992RSAaYb(i15, i16 - com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm(this.f31069qkFVOXoB)[0], this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                                        m31994jtfZsNJMlC("resized");
                                        return;
                                    } catch (RuntimeException e) {
                                        String message = e.getMessage();
                                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 26);
                                        sb.append("Cannot show popup window: ");
                                        sb.append(message);
                                        m31991EcrQTnpuWeUzy(sb.toString());
                                        RelativeLayout relativeLayout2 = this.f31067DjtfZsNJMl;
                                        zzcku zzckuVar2 = this.f31062DjtfZs;
                                        relativeLayout2.removeView((View) zzckuVar2);
                                        ViewGroup viewGroup2 = this.f31070ixm;
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(this.f31068RSAaYbLdHgwGP);
                                            this.f31070ixm.addView((View) zzckuVar2);
                                            zzckuVar2.mo32682LdHgwGPDj(this.f31074zyhKq);
                                        }
                                        return;
                                    }
                                }
                                if (z) {
                                    iArr = new int[]{this.f31079oBRSAaY + this.f31072puWeUzyhK, this.f31075jtfZsNJMlC + this.f31066lCixm};
                                } else {
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    int[] iArrM27278RSAaY2 = com.google.android.gms.ads.internal.util.zzs.m27278RSAaY(activity);
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    int[] iArrM27286sNJMlCixm2 = com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm(activity);
                                    int i17 = iArrM27278RSAaY2[0];
                                    int i18 = this.f31079oBRSAaY + this.f31072puWeUzyhK;
                                    int i19 = this.f31075jtfZsNJMlC + this.f31066lCixm;
                                    if (i18 < 0) {
                                        i18 = 0;
                                    } else {
                                        int i20 = this.f31064fZsNJMl;
                                        if (i18 + i20 > i17) {
                                            i18 = i17 - i20;
                                        }
                                    }
                                    int i21 = iArrM27286sNJMlCixm2[0];
                                    if (i19 < i21) {
                                        i19 = i21;
                                    } else {
                                        int i22 = this.f31076qkFVOXoBRSAaY;
                                        int i23 = i19 + i22;
                                        int i24 = iArrM27286sNJMlCixm2[1];
                                        if (i23 > i24) {
                                            i19 = i24 - i22;
                                        }
                                    }
                                    iArr = new int[]{i18, i19};
                                }
                                if (iArr == null) {
                                    m31991EcrQTnpuWeUzy(bSkeQy.DpH);
                                    return;
                                }
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31064fZsNJMl);
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                iM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31076qkFVOXoBRSAaY);
                                parent = ((View) zzckuVar).getParent();
                                if (!(parent instanceof ViewGroup)) {
                                    m31991EcrQTnpuWeUzy("Webview is detached, probably in the middle of a resize or expand.");
                                    return;
                                }
                                viewGroup = (ViewGroup) parent;
                                viewGroup.removeView((View) zzckuVar);
                                popupWindow = this.f31077OXoBRSAaYbL;
                                if (popupWindow == null) {
                                    this.f31070ixm = viewGroup;
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    ((View) zzckuVar).setDrawingCacheEnabled(true);
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((View) zzckuVar).getDrawingCache());
                                    ((View) zzckuVar).setDrawingCacheEnabled(false);
                                    ImageView imageView2 = new ImageView(activity);
                                    this.f31068RSAaYbLdHgwGP = imageView2;
                                    imageView2.setImageBitmap(bitmapCreateBitmap2);
                                    this.f31074zyhKq = zzckuVar.mo32708YbLdHgw();
                                    this.f31070ixm.addView(this.f31068RSAaYbLdHgwGP);
                                } else {
                                    popupWindow.dismiss();
                                }
                                RelativeLayout relativeLayout3 = new RelativeLayout(activity);
                                this.f31067DjtfZsNJMl = relativeLayout3;
                                relativeLayout3.setBackgroundColor(0);
                                this.f31067DjtfZsNJMl.setLayoutParams(new ViewGroup.LayoutParams(iM27012oBRSAaY, iM27012oBRSAaY2));
                                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                PopupWindow popupWindow4 = new PopupWindow((View) this.f31067DjtfZsNJMl, iM27012oBRSAaY, iM27012oBRSAaY2, false);
                                this.f31077OXoBRSAaYbL = popupWindow4;
                                popupWindow4.setOutsideTouchable(false);
                                this.f31077OXoBRSAaYbL.setTouchable(true);
                                this.f31077OXoBRSAaYbL.setClippingEnabled(!this.f31063RSAaYb);
                                this.f31067DjtfZsNJMl.addView((View) zzckuVar, -1, -1);
                                this.f31065EcrQTnpuWeU = new LinearLayout(activity);
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                int iM27012oBRSAaY5 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50);
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                layoutParams = new RelativeLayout.LayoutParams(iM27012oBRSAaY5, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50));
                                str = this.f31071ixm;
                                switch (str.hashCode()) {
                                    case -1364013995:
                                        if (!str.equals("center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(13);
                                        }
                                        break;
                                    case -1012429441:
                                        if (!str.equals("top-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case -655373719:
                                        if (!str.equals("bottom-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case 1163912186:
                                        if (!str.equals("bottom-right")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(11);
                                        }
                                        break;
                                    case 1288627767:
                                        if (!str.equals("bottom-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    case 1755462605:
                                        if (!str.equals("top-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    default:
                                        layoutParams.addRule(10);
                                        layoutParams.addRule(11);
                                        break;
                                }
                                this.f31065EcrQTnpuWeU.setOnClickListener(new zzbxy(this));
                                this.f31065EcrQTnpuWeU.setContentDescription("Close button");
                                this.f31067DjtfZsNJMl.addView(this.f31065EcrQTnpuWeU, layoutParams);
                                PopupWindow popupWindow5 = this.f31077OXoBRSAaYbL;
                                View decorView2 = window.getDecorView();
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                int iM27012oBRSAaY6 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[0]);
                                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                                popupWindow5.showAtLocation(decorView2, 0, iM27012oBRSAaY6, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[1]));
                                i = iArr[0];
                                i2 = iArr[1];
                                zzbyhVar = this.f31078zyhKqkFVOX;
                                if (zzbyhVar != null) {
                                    zzbyhVar.mo31998zyhKqkFVOX(i, i2, this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                                }
                                this.f31062DjtfZs.mo32682LdHgwGPDj(zzcne.m32850ixm(iM27012oBRSAaY, iM27012oBRSAaY2));
                                int i110 = iArr[0];
                                int i111 = iArr[1];
                                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                m31992RSAaYb(i110, i111 - com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm(this.f31069qkFVOXoB)[0], this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                                m31994jtfZsNJMlC("resized");
                                return;
                            }
                            int i25 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Cannot resize to a full-screen ad.");
                        }
                    }
                    iArr = null;
                    if (iArr == null) {
                        m31991EcrQTnpuWeUzy(bSkeQy.DpH);
                        return;
                    }
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31064fZsNJMl);
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    iM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, this.f31076qkFVOXoBRSAaY);
                    parent = ((View) zzckuVar).getParent();
                    if (!(parent instanceof ViewGroup)) {
                        m31991EcrQTnpuWeUzy("Webview is detached, probably in the middle of a resize or expand.");
                        return;
                    }
                    viewGroup = (ViewGroup) parent;
                    viewGroup.removeView((View) zzckuVar);
                    popupWindow = this.f31077OXoBRSAaYbL;
                    if (popupWindow == null) {
                        this.f31070ixm = viewGroup;
                        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                        ((View) zzckuVar).setDrawingCacheEnabled(true);
                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(((View) zzckuVar).getDrawingCache());
                        ((View) zzckuVar).setDrawingCacheEnabled(false);
                        ImageView imageView3 = new ImageView(activity);
                        this.f31068RSAaYbLdHgwGP = imageView3;
                        imageView3.setImageBitmap(bitmapCreateBitmap3);
                        this.f31074zyhKq = zzckuVar.mo32708YbLdHgw();
                        this.f31070ixm.addView(this.f31068RSAaYbLdHgwGP);
                    } else {
                        popupWindow.dismiss();
                    }
                    RelativeLayout relativeLayout4 = new RelativeLayout(activity);
                    this.f31067DjtfZsNJMl = relativeLayout4;
                    relativeLayout4.setBackgroundColor(0);
                    this.f31067DjtfZsNJMl.setLayoutParams(new ViewGroup.LayoutParams(iM27012oBRSAaY, iM27012oBRSAaY2));
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    PopupWindow popupWindow6 = new PopupWindow((View) this.f31067DjtfZsNJMl, iM27012oBRSAaY, iM27012oBRSAaY2, false);
                    this.f31077OXoBRSAaYbL = popupWindow6;
                    popupWindow6.setOutsideTouchable(false);
                    this.f31077OXoBRSAaYbL.setTouchable(true);
                    this.f31077OXoBRSAaYbL.setClippingEnabled(!this.f31063RSAaYb);
                    this.f31067DjtfZsNJMl.addView((View) zzckuVar, -1, -1);
                    this.f31065EcrQTnpuWeU = new LinearLayout(activity);
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    int iM27012oBRSAaY7 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50);
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    layoutParams = new RelativeLayout.LayoutParams(iM27012oBRSAaY7, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, 50));
                    str = this.f31071ixm;
                    switch (str.hashCode()) {
                        case -1364013995:
                            if (!str.equals("center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(13);
                            }
                            break;
                        case -1012429441:
                            if (!str.equals("top-left")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(10);
                                layoutParams.addRule(9);
                            }
                            break;
                        case -655373719:
                            if (!str.equals("bottom-left")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(9);
                            }
                            break;
                        case 1163912186:
                            if (!str.equals("bottom-right")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(11);
                            }
                            break;
                        case 1288627767:
                            if (!str.equals("bottom-center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(12);
                                layoutParams.addRule(14);
                            }
                            break;
                        case 1755462605:
                            if (!str.equals("top-center")) {
                                layoutParams.addRule(10);
                                layoutParams.addRule(11);
                            } else {
                                layoutParams.addRule(10);
                                layoutParams.addRule(14);
                            }
                            break;
                        default:
                            layoutParams.addRule(10);
                            layoutParams.addRule(11);
                            break;
                    }
                    this.f31065EcrQTnpuWeU.setOnClickListener(new zzbxy(this));
                    this.f31065EcrQTnpuWeU.setContentDescription("Close button");
                    this.f31067DjtfZsNJMl.addView(this.f31065EcrQTnpuWeU, layoutParams);
                    PopupWindow popupWindow7 = this.f31077OXoBRSAaYbL;
                    View decorView3 = window.getDecorView();
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    int iM27012oBRSAaY8 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[0]);
                    com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                    popupWindow7.showAtLocation(decorView3, 0, iM27012oBRSAaY8, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(activity, iArr[1]));
                    i = iArr[0];
                    i2 = iArr[1];
                    zzbyhVar = this.f31078zyhKqkFVOX;
                    if (zzbyhVar != null) {
                        zzbyhVar.mo31998zyhKqkFVOX(i, i2, this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                    }
                    this.f31062DjtfZs.mo32682LdHgwGPDj(zzcne.m32850ixm(iM27012oBRSAaY, iM27012oBRSAaY2));
                    int i112 = iArr[0];
                    int i113 = iArr[1];
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    m31992RSAaYb(i112, i113 - com.google.android.gms.ads.internal.util.zzs.m27286sNJMlCixm(this.f31069qkFVOXoB)[0], this.f31064fZsNJMl, this.f31076qkFVOXoBRSAaY);
                    m31994jtfZsNJMlC("resized");
                    return;
                }
                m31991EcrQTnpuWeUzy("Activity context is not ready, cannot get window or decor view.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m31974qkFVOXoB(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29871xf4ee2c8c)).booleanValue()) {
            this.f31067DjtfZsNJMl.removeView((View) this.f31062DjtfZs);
            this.f31077OXoBRSAaYbL.dismiss();
        } else {
            this.f31077OXoBRSAaYbL.dismiss();
            this.f31067DjtfZsNJMl.removeView((View) this.f31062DjtfZs);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29688YbLdHgwGPDjtfZ)).booleanValue()) {
            View view = (View) this.f31062DjtfZs;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.f31070ixm;
        if (viewGroup != null) {
            viewGroup.removeView(this.f31068RSAaYbLdHgwGP);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30060aYbLdHg)).booleanValue()) {
                try {
                    ViewGroup viewGroup2 = this.f31070ixm;
                    zzcku zzckuVar = this.f31062DjtfZs;
                    viewGroup2.addView((View) zzckuVar);
                    zzckuVar.mo32682LdHgwGPDj(this.f31074zyhKq);
                } catch (IllegalStateException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb(Rmgpdv.gFEVrwGa, e);
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "MraidCallResizeHandler.collapseInternal");
                }
            } else {
                ViewGroup viewGroup3 = this.f31070ixm;
                zzcku zzckuVar2 = this.f31062DjtfZs;
                viewGroup3.addView((View) zzckuVar2);
                zzckuVar2.mo32682LdHgwGPDj(this.f31074zyhKq);
            }
        }
        if (z) {
            m31994jtfZsNJMlC("default");
            zzbyh zzbyhVar = this.f31078zyhKqkFVOX;
            if (zzbyhVar != null) {
                zzbyhVar.mo31997EcrQTnpuWeUzy();
            }
        }
        this.f31077OXoBRSAaYbL = null;
        this.f31067DjtfZsNJMl = null;
        this.f31070ixm = null;
        this.f31065EcrQTnpuWeU = null;
    }
}
