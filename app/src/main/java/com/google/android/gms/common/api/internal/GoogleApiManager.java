package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class GoogleApiManager implements Handler.Callback {

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static GoogleApiManager f25282sNJMlCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public TelemetryData f25286VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TelemetryLoggingClient f25287RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final com.google.android.gms.common.internal.zal f25289zyhKqkFVO;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final Handler f25292OXoBRSAa;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public volatile boolean f25295YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Context f25296LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final GoogleApiAvailability f25297jtfZsNJMlC;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final Status f25281OXoBRS = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final Status f25280xb13f1487 = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final Object f25283VOXoBRSAaYb = new Object();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f25298hKqkFVOX = 10000;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f25294EcrQTnpuWeUz = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final AtomicInteger f25284lCixm = new AtomicInteger(1);

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final AtomicInteger f25291ZsNJMlCixm = new AtomicInteger(0);

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Map f25285EcrQTnpuWeU = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zaae f25293Cixm = null;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Set f25288XoBRSAaYbLdHgw = new ArraySet();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Set f25290eUzyhK = new ArraySet();

    public GoogleApiManager(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.f25295YbLdHgw = true;
        this.f25296LdHgwGPDjtfZsNJM = context;
        com.google.android.gms.internal.base.zau zauVar = new com.google.android.gms.internal.base.zau(looper, this);
        this.f25292OXoBRSAa = zauVar;
        this.f25297jtfZsNJMlC = googleApiAvailability;
        this.f25289zyhKqkFVO = new com.google.android.gms.common.internal.zal(googleApiAvailability);
        if (DeviceProperties.m28753zyhKqkFVOX(context)) {
            this.f25295YbLdHgw = false;
        }
        zauVar.sendMessage(zauVar.obtainMessage(6));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static GoogleApiManager m28030ixm(Context context) {
        GoogleApiManager googleApiManager;
        synchronized (f25283VOXoBRSAaYb) {
            try {
                if (f25282sNJMlCixm == null) {
                    f25282sNJMlCixm = new GoogleApiManager(context.getApplicationContext(), GmsClientSupervisor.m28460ixm().getLooper(), GoogleApiAvailability.m27830zyhKqkFVOX());
                }
                googleApiManager = f25282sNJMlCixm;
            } catch (Throwable th) {
                throw th;
            }
        }
        return googleApiManager;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Status m28035jtfZsNJMlC(ApiKey apiKey, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + apiKey.m27994EcrQTnpuWeUzy() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x022d, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        zabq zabqVar = null;
        switch (i) {
            case 1:
                this.f25298hKqkFVOX = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f25292OXoBRSAa.removeMessages(12);
                for (ApiKey apiKey : this.f25285EcrQTnpuWeU.keySet()) {
                    Handler handler = this.f25292OXoBRSAa;
                    handler.sendMessageDelayed(handler.obtainMessage(12, apiKey), this.f25298hKqkFVOX);
                }
                return true;
            case 2:
                zal zalVar = (zal) message.obj;
                for (ApiKey apiKey2 : zalVar.m28307zyhKqkFVOX()) {
                    zabq zabqVar2 = (zabq) this.f25285EcrQTnpuWeU.get(apiKey2);
                    if (zabqVar2 == null) {
                        zalVar.m28306EcrQTnpuWeUzy(apiKey2, new ConnectionResult(13), null);
                        return true;
                    }
                    if (zabqVar2.m28233OXoBRS()) {
                        zalVar.m28306EcrQTnpuWeUzy(apiKey2, ConnectionResult.f25123jtfZsNJMlC, zabqVar2.m28244ixm().mo27905qkFVOXoBRSAaY());
                    } else {
                        ConnectionResult connectionResultM28254OXoBRSAaYbL = zabqVar2.m28254OXoBRSAaYbL();
                        if (connectionResultM28254OXoBRSAaYbL != null) {
                            zalVar.m28306EcrQTnpuWeUzy(apiKey2, connectionResultM28254OXoBRSAaYbL, null);
                        } else {
                            zabqVar2.m28235EcrQTnpuWeU(zalVar);
                            zabqVar2.m28249LdHgwGPDjtfZsNJM();
                        }
                    }
                }
                return true;
            case 3:
                for (zabq zabqVar3 : this.f25285EcrQTnpuWeU.values()) {
                    zabqVar3.m28236RSAaY();
                    zabqVar3.m28249LdHgwGPDjtfZsNJM();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zach zachVar = (zach) message.obj;
                zabq zabqVarM28054qkFVOXoBRSAaY = (zabq) this.f25285EcrQTnpuWeU.get(zachVar.f25512ixm.m27939fZsNJMl());
                if (zabqVarM28054qkFVOXoBRSAaY == null) {
                    zabqVarM28054qkFVOXoBRSAaY = m28054qkFVOXoBRSAaY(zachVar.f25512ixm);
                }
                if (!zabqVarM28054qkFVOXoBRSAaY.m28247zyhKqkFVOX() || this.f25291ZsNJMlCixm.get() == zachVar.f25511EcrQTnpuWeUzy) {
                    zabqVarM28054qkFVOXoBRSAaY.m28257jtfZsNJMlC(zachVar.f25513zyhKqkFVOX);
                } else {
                    zachVar.f25513zyhKqkFVOX.mo28284zyhKqkFVOX(f25281OXoBRS);
                    zabqVarM28054qkFVOXoBRSAaY.m28237XoBRSAaYbLdHgw();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                for (zabq zabqVar4 : this.f25285EcrQTnpuWeU.values()) {
                    if (zabqVar4.m28232EcrQTnpuWeU() == i2) {
                        zabqVar = zabqVar4;
                        if (zabqVar != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                        } else if (connectionResult.m27821AaYbLdH() == 13) {
                            zabqVar.m28256oBRSAaY(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f25297jtfZsNJMlC.mo27845qkFVOXoBRSAaY(connectionResult.m27821AaYbLdH()) + ": " + connectionResult.m27825oBRSAaYb()));
                        } else {
                            zabqVar.m28256oBRSAaY(m28035jtfZsNJMlC(zabqVar.f25472VOXoBRSAa, connectionResult));
                        }
                        return true;
                    }
                }
                if (zabqVar != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.m27821AaYbLdH() == 13) {
                    zabqVar.m28256oBRSAaY(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f25297jtfZsNJMlC.mo27845qkFVOXoBRSAaY(connectionResult.m27821AaYbLdH()) + ": " + connectionResult.m27825oBRSAaYb()));
                } else {
                    zabqVar.m28256oBRSAaY(m28035jtfZsNJMlC(zabqVar.f25472VOXoBRSAa, connectionResult));
                }
                return true;
            case 6:
                if (this.f25296LdHgwGPDjtfZsNJM.getApplicationContext() instanceof Application) {
                    BackgroundDetector.m27996ixm((Application) this.f25296LdHgwGPDjtfZsNJM.getApplicationContext());
                    BackgroundDetector.m27995EcrQTnpuWeUzy().m27998zyhKqkFVOX(new zabl(this));
                    if (!BackgroundDetector.m27995EcrQTnpuWeUzy().m28000oBRSAaY(true)) {
                        this.f25298hKqkFVOX = 300000L;
                    }
                }
                return true;
            case 7:
                m28054qkFVOXoBRSAaY((GoogleApi) message.obj);
                return true;
            case 9:
                if (this.f25285EcrQTnpuWeU.containsKey(message.obj)) {
                    ((zabq) this.f25285EcrQTnpuWeU.get(message.obj)).m28243Cixm();
                }
                return true;
            case 10:
                Iterator it = this.f25290eUzyhK.iterator();
                while (it.hasNext()) {
                    zabq zabqVar5 = (zabq) this.f25285EcrQTnpuWeU.remove((ApiKey) it.next());
                    if (zabqVar5 != null) {
                        zabqVar5.m28237XoBRSAaYbLdHgw();
                    }
                }
                this.f25290eUzyhK.clear();
                return true;
            case 11:
                if (this.f25285EcrQTnpuWeU.containsKey(message.obj)) {
                    ((zabq) this.f25285EcrQTnpuWeU.get(message.obj)).m28239eUzyhK();
                }
                return true;
            case 12:
                if (this.f25285EcrQTnpuWeU.containsKey(message.obj)) {
                    ((zabq) this.f25285EcrQTnpuWeU.get(message.obj)).m28227EcrQTnpuWeUzy();
                }
                return true;
            case 14:
                zaaf zaafVar = (zaaf) message.obj;
                ApiKey apiKeyM28147zyhKqkFVOX = zaafVar.m28147zyhKqkFVOX();
                if (this.f25285EcrQTnpuWeU.containsKey(apiKeyM28147zyhKqkFVOX)) {
                    zaafVar.m28146EcrQTnpuWeUzy().setResult(Boolean.valueOf(((zabq) this.f25285EcrQTnpuWeU.get(apiKeyM28147zyhKqkFVOX)).m28241RSAaYbLdHgwGP(false)));
                } else {
                    zaafVar.m28146EcrQTnpuWeUzy().setResult(Boolean.FALSE);
                }
                return true;
            case 15:
                zabs zabsVar = (zabs) message.obj;
                if (this.f25285EcrQTnpuWeU.containsKey(zabsVar.f25484zyhKqkFVOX)) {
                    zabq.m28223EcrQTnpuWeUz((zabq) this.f25285EcrQTnpuWeU.get(zabsVar.f25484zyhKqkFVOX), zabsVar);
                }
                return true;
            case 16:
                zabs zabsVar2 = (zabs) message.obj;
                if (this.f25285EcrQTnpuWeU.containsKey(zabsVar2.f25484zyhKqkFVOX)) {
                    zabq.m28218VOXoBRSAa((zabq) this.f25285EcrQTnpuWeU.get(zabsVar2.f25484zyhKqkFVOX), zabsVar2);
                }
                return true;
            case 17:
                m28043lCixm();
                return true;
            case 18:
                zace zaceVar = (zace) message.obj;
                if (zaceVar.f25506ixm == 0) {
                    m28049puWeUzyhK().mo28509zyhKqkFVOX(new TelemetryData(zaceVar.f25504EcrQTnpuWeUzy, Arrays.asList(zaceVar.f25507zyhKqkFVOX)));
                } else {
                    TelemetryData telemetryData = this.f25286VOXoBRSAa;
                    if (telemetryData != null) {
                        List listM28505AaYbLdH = telemetryData.m28505AaYbLdH();
                        if (telemetryData.m28504x30d4d93a() != zaceVar.f25504EcrQTnpuWeUzy || (listM28505AaYbLdH != null && listM28505AaYbLdH.size() >= zaceVar.f25505RSAaYb)) {
                            this.f25292OXoBRSAa.removeMessages(17);
                            m28043lCixm();
                        } else {
                            this.f25286VOXoBRSAa.m28506oBRSAaYb(zaceVar.f25507zyhKqkFVOX);
                        }
                    }
                    if (this.f25286VOXoBRSAa == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(zaceVar.f25507zyhKqkFVOX);
                        this.f25286VOXoBRSAa = new TelemetryData(zaceVar.f25504EcrQTnpuWeUzy, arrayList);
                        Handler handler2 = this.f25292OXoBRSAa;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), zaceVar.f25506ixm);
                    }
                }
                return true;
            case 19:
                this.f25294EcrQTnpuWeUz = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m28039EcrQTnpuWeUzy(zaae zaaeVar) {
        synchronized (f25283VOXoBRSAaYb) {
            try {
                if (this.f25293Cixm == zaaeVar) {
                    this.f25293Cixm = null;
                    this.f25288XoBRSAaYbLdHgw.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m28040lCixm() {
        Handler handler = this.f25292OXoBRSAa;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m28041RSAaYb() {
        if (this.f25294EcrQTnpuWeUz) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM28497zyhKqkFVOX = RootTelemetryConfigManager.m28495EcrQTnpuWeUzy().m28497zyhKqkFVOX();
        if (rootTelemetryConfigurationM28497zyhKqkFVOX != null && !rootTelemetryConfigurationM28497zyhKqkFVOX.m28502oBRSAaYb()) {
            return false;
        }
        int iM28611zyhKqkFVOX = this.f25289zyhKqkFVO.m28611zyhKqkFVOX(this.f25296LdHgwGPDjtfZsNJM, 203400000);
        return iM28611zyhKqkFVOX == -1 || iM28611zyhKqkFVOX == 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28042fZsNJMl(TaskCompletionSource taskCompletionSource, int i, GoogleApi googleApi) {
        zacd zacdVarM28273zyhKqkFVOX;
        if (i == 0 || (zacdVarM28273zyhKqkFVOX = zacd.m28273zyhKqkFVOX(this, i, googleApi.m27939fZsNJMl())) == null) {
            return;
        }
        Task task = taskCompletionSource.getTask();
        final Handler handler = this.f25292OXoBRSAa;
        handler.getClass();
        task.addOnCompleteListener(new Executor() { // from class: com.google.android.gms.common.api.internal.zabk
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, zacdVarM28273zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28043lCixm() {
        TelemetryData telemetryData = this.f25286VOXoBRSAa;
        if (telemetryData != null) {
            if (telemetryData.m28504x30d4d93a() > 0 || m28041RSAaYb()) {
                m28049puWeUzyhK().mo28509zyhKqkFVOX(telemetryData);
            }
            this.f25286VOXoBRSAa = null;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m28044RSAaY(GoogleApi googleApi, int i, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        this.f25292OXoBRSAa.sendMessage(this.f25292OXoBRSAa.obtainMessage(4, new zach(new zae(i, apiMethodImpl), this.f25291ZsNJMlCixm.get(), googleApi)));
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m28045zyhKqkFVO(ConnectionResult connectionResult, int i) {
        if (m28055oBRSAaY(connectionResult, i)) {
            return;
        }
        Handler handler = this.f25292OXoBRSAa;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m28046ZsNJMlCixm(GoogleApi googleApi) {
        Handler handler = this.f25292OXoBRSAa;
        handler.sendMessage(handler.obtainMessage(7, googleApi));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Task m28047sNJMlCixm(GoogleApi googleApi, ListenerHolder.ListenerKey listenerKey, int i) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m28042fZsNJMl(taskCompletionSource, i, googleApi);
        this.f25292OXoBRSAa.sendMessage(this.f25292OXoBRSAa.obtainMessage(13, new zach(new zah(listenerKey, taskCompletionSource), this.f25291ZsNJMlCixm.get(), googleApi)));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zabq m28048DjtfZsNJMl(ApiKey apiKey) {
        return (zabq) this.f25285EcrQTnpuWeU.get(apiKey);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final TelemetryLoggingClient m28049puWeUzyhK() {
        if (this.f25287RSAaY == null) {
            this.f25287RSAaY = TelemetryLogging.m28508zyhKqkFVOX(this.f25296LdHgwGPDjtfZsNJM);
        }
        return this.f25287RSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28050zyhKqkFVOX(zaae zaaeVar) {
        synchronized (f25283VOXoBRSAaYb) {
            try {
                if (this.f25293Cixm != zaaeVar) {
                    this.f25293Cixm = zaaeVar;
                    this.f25288XoBRSAaYbLdHgw.clear();
                }
                this.f25288XoBRSAaYbLdHgw.addAll(zaaeVar.m28143lCixm());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m28051YbLdHgwGPDjtfZsN() {
        return this.f25284lCixm.getAndIncrement();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m28052LdHgwGPDjtfZsNJM(GoogleApi googleApi, int i, TaskApiCall taskApiCall, TaskCompletionSource taskCompletionSource, StatusExceptionMapper statusExceptionMapper) {
        m28042fZsNJMl(taskCompletionSource, taskApiCall.m28094RSAaYb(), googleApi);
        this.f25292OXoBRSAa.sendMessage(this.f25292OXoBRSAa.obtainMessage(4, new zach(new zag(i, taskApiCall, taskCompletionSource, statusExceptionMapper), this.f25291ZsNJMlCixm.get(), googleApi)));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Task m28053xm(GoogleApi googleApi, RegisterListenerMethod registerListenerMethod, UnregisterListenerMethod unregisterListenerMethod, Runnable runnable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m28042fZsNJMl(taskCompletionSource, registerListenerMethod.m28082oBRSAaY(), googleApi);
        this.f25292OXoBRSAa.sendMessage(this.f25292OXoBRSAa.obtainMessage(8, new zach(new zaf(new zaci(registerListenerMethod, unregisterListenerMethod, runnable), taskCompletionSource), this.f25291ZsNJMlCixm.get(), googleApi)));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zabq m28054qkFVOXoBRSAaY(GoogleApi googleApi) {
        Map map = this.f25285EcrQTnpuWeU;
        ApiKey apiKeyM27939fZsNJMl = googleApi.m27939fZsNJMl();
        zabq zabqVar = (zabq) map.get(apiKeyM27939fZsNJMl);
        if (zabqVar == null) {
            zabqVar = new zabq(this, googleApi);
            this.f25285EcrQTnpuWeU.put(apiKeyM27939fZsNJMl, zabqVar);
        }
        if (zabqVar.m28247zyhKqkFVOX()) {
            this.f25290eUzyhK.add(apiKeyM27939fZsNJMl);
        }
        zabqVar.m28249LdHgwGPDjtfZsNJM();
        return zabqVar;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m28055oBRSAaY(ConnectionResult connectionResult, int i) {
        return this.f25297jtfZsNJMlC.m27835VOXoBRSAa(this.f25296LdHgwGPDjtfZsNJM, connectionResult, i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m28056jtfZsNJMlC(MethodInvocation methodInvocation, int i, long j, int i2) {
        this.f25292OXoBRSAa.sendMessage(this.f25292OXoBRSAa.obtainMessage(18, new zace(methodInvocation, i, j, i2)));
    }
}
