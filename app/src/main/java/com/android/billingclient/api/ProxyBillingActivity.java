package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.dev47apps.obsdroidcam.AbstractC0838kG;
import com.dev47apps.obsdroidcam.C0928mG;
import com.dev47apps.obsdroidcam.PF;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final C0928mG f16199zyhKqkFVO = AbstractC0838kG.f19343zyhKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f16200VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f16201RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f16202EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f16203LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f16204jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ResultReceiver f16205hKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[PHI: r10
  0x005a: PHI (r10v1 int) = (r10v0 int), (r10v15 int) binds: [B:20:0x0055, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x005a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0079, please report this as an issue */
    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        int iM16222ixm;
        int i3;
        String string;
        Intent intentM16155oBRSAaY;
        boolean z2;
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            if (intent == null) {
                z = false;
            } else {
                z = true;
            }
            iM16222ixm = zzc.m43997puWeUzyhK(intent, "ProxyBillingActivity").m16222ixm();
            i3 = -1;
            if (i2 != -1) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + iM16222ixm);
                i3 = i2;
            } else if (iM16222ixm != 0) {
                i2 = -1;
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + iM16222ixm);
                i3 = i2;
            }
            if (true != z) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Got null data with resultCode " + i3 + "!");
            } else if (intent.getExtras() == null) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Got null bundle!");
            }
            if (m16151EcrQTnpuWeUzy(i3, intent)) {
                zzic zzicVarM16154zyhKqkFVOX = m16154zyhKqkFVOX(i3, intent);
                long j = this.f16203LdHgwGPDjtfZsNJM;
                if (intent == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                intentM16155oBRSAaY = m16152RSAaYb(zzicVarM16154zyhKqkFVOX, j, z2);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentM16155oBRSAaY = m16153ixm(string);
                    intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentM16155oBRSAaY = m16155oBRSAaY();
                    intentM16155oBRSAaY.putExtras(intent.getExtras());
                    intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM16155oBRSAaY.putExtra("billingClientTransactionId", this.f16203LdHgwGPDjtfZsNJM);
                intentM16155oBRSAaY.putExtra("wasServiceAutoReconnected", this.f16204jtfZsNJMlC);
            }
            if (i == 110) {
                intentM16155oBRSAaY.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM16155oBRSAaY);
        } else if (i == 110) {
            if (intent == null) {
                z = false;
            } else {
                z = true;
            }
            iM16222ixm = zzc.m43997puWeUzyhK(intent, "ProxyBillingActivity").m16222ixm();
            i3 = -1;
            if (i2 != -1) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + iM16222ixm);
                i3 = i2;
            } else if (iM16222ixm != 0) {
                i2 = -1;
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + iM16222ixm);
                i3 = i2;
            }
            if (true != z) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Got null data with resultCode " + i3 + "!");
            } else if (intent.getExtras() == null) {
                zzc.m43995qkFVOXoB("ProxyBillingActivity", "Got null bundle!");
            }
            if (m16151EcrQTnpuWeUzy(i3, intent)) {
                zzic zzicVarM16154zyhKqkFVOX2 = m16154zyhKqkFVOX(i3, intent);
                long j2 = this.f16203LdHgwGPDjtfZsNJM;
                if (intent == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                intentM16155oBRSAaY = m16152RSAaYb(zzicVarM16154zyhKqkFVOX2, j2, z2);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentM16155oBRSAaY = m16153ixm(string);
                    intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentM16155oBRSAaY = m16155oBRSAaY();
                    intentM16155oBRSAaY.putExtras(intent.getExtras());
                    intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM16155oBRSAaY.putExtra("billingClientTransactionId", this.f16203LdHgwGPDjtfZsNJM);
                intentM16155oBRSAaY.putExtra("wasServiceAutoReconnected", this.f16204jtfZsNJMlC);
            }
            if (i == 110) {
                intentM16155oBRSAaY.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM16155oBRSAaY);
        } else if (i == 101) {
            int iM43998zyhKqkFVOX = zzc.m43998zyhKqkFVOX(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver = this.f16205hKqkFVOX;
            if (resultReceiver != null) {
                resultReceiver.send(iM43998zyhKqkFVOX, intent == null ? null : intent.getExtras());
            }
        } else {
            zzc.m43995qkFVOXoB("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i + "; skipping...");
        }
        this.f16202EcrQTnpuWeUz = false;
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            zzc.m43989DjtfZs("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f16202EcrQTnpuWeUz = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f16205hKqkFVOX = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f16200VOXoBRSAa = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f16201RSAaY = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f16203LdHgwGPDjtfZsNJM = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f16204jtfZsNJMlC = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        zzc.m43989DjtfZs("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f16201RSAaY = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f16200VOXoBRSAa = true;
                this.f16201RSAaY = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f16205hKqkFVOX = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f16201RSAaY = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f16203LdHgwGPDjtfZsNJM = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f16204jtfZsNJMlC = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f16202EcrQTnpuWeUz = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f16201RSAaY, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e) {
            zzc.m44000zyhKq("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e);
            ResultReceiver resultReceiver = this.f16205hKqkFVOX;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentM16152RSAaYb = m16152RSAaYb(zzic.INTENT_SENDER_EXCEPTION, this.f16203LdHgwGPDjtfZsNJM, false);
                if (this.f16200VOXoBRSAa) {
                    intentM16152RSAaYb.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentM16152RSAaYb);
            }
            this.f16202EcrQTnpuWeUz = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f16202EcrQTnpuWeUz) {
            Intent intentM16155oBRSAaY = m16155oBRSAaY();
            intentM16155oBRSAaY.putExtra("RESPONSE_CODE", 1);
            intentM16155oBRSAaY.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f16200VOXoBRSAa) {
                intentM16155oBRSAaY.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i = this.f16201RSAaY;
            if (i == 110 || i == 100) {
                intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentM16155oBRSAaY.putExtra("billingClientTransactionId", this.f16203LdHgwGPDjtfZsNJM);
            }
            sendBroadcast(intentM16155oBRSAaY);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f16205hKqkFVOX;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f16202EcrQTnpuWeUz);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f16200VOXoBRSAa);
        bundle.putInt("activity_code", this.f16201RSAaY);
        bundle.putLong("billingClientTransactionId", this.f16203LdHgwGPDjtfZsNJM);
        bundle.putBoolean("wasServiceAutoReconnected", this.f16204jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m16151EcrQTnpuWeUzy(int i, Intent intent) {
        return !m16154zyhKqkFVOX(i, intent).equals(zzic.REASON_UNSPECIFIED);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Intent m16152RSAaYb(zzic zzicVar, long j, boolean z) {
        Intent intentM16155oBRSAaY = m16155oBRSAaY();
        intentM16155oBRSAaY.putExtra("RESPONSE_CODE", 6);
        intentM16155oBRSAaY.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        ixm.zyhKqkFVOX zyhkqkfvoxM16217RSAaYb = ixm.m16217RSAaYb();
        zyhkqkfvoxM16217RSAaYb.m16225RSAaYb(6);
        zyhkqkfvoxM16217RSAaYb.m16224EcrQTnpuWeUzy("An internal error occurred.");
        ixm ixmVarM16227zyhKqkFVOX = zyhkqkfvoxM16217RSAaYb.m16227zyhKqkFVOX();
        int i = PF.f17491zyhKqkFVOX;
        intentM16155oBRSAaY.putExtra("FAILURE_LOGGING_PAYLOAD", PF.m18429EcrQTnpuWeUzy(zzicVar, 2, ixmVarM16227zyhKqkFVOX, null, zzij.BROADCAST_ACTION_UNSPECIFIED).m44066EcrQTnpuWeUzy());
        intentM16155oBRSAaY.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentM16155oBRSAaY.putExtra("billingClientTransactionId", j);
        intentM16155oBRSAaY.putExtra("wasServiceAutoReconnected", this.f16204jtfZsNJMlC);
        return intentM16155oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Intent m16153ixm(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzic m16154zyhKqkFVOX(int i, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return zzic.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i == 5 ? zzic.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : zzic.REASON_UNSPECIFIED;
        }
        if (i == -1) {
            return zzic.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i == 0) {
            return zzic.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i != 3) {
            return i != 4 ? zzic.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : zzic.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return zzic.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Intent m16155oBRSAaY() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }
}
