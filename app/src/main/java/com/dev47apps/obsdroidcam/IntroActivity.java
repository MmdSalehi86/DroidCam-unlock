package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.zb.TmKfQlOa;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class IntroActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public TextView f17041VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TextView f17042RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public TextView f17043EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public View f17044LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f17046hKqkFVOX = false;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public BitmapFactory.Options f17045jtfZsNJMlC = new BitmapFactory.Options();

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == 1) {
            setResult(1);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m17728EcrQTnpuWeUzy(view.getId());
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
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (iArr.length != 0 && iArr[0] == 0 && this.f17046hKqkFVOX) {
            if (i == 1) {
                this.f17043EcrQTnpuWeUz.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_mark, 0, 0, 0);
            } else if (i == 2) {
                this.f17041VOXoBRSAa.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_mark, 0, 0, 0);
            } else {
                if (i != 3) {
                    return;
                }
                this.f17042RSAaY.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check_mark, 0, 0, 0);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m17728EcrQTnpuWeUzy(int i) {
        if (i == R.id.btn_restore_pro) {
            setResult(C2584Cixm.f23593RSAaYbLdHgwGP);
            finish();
            return;
        }
        if (i == R.id.perm_camera_title) {
            if (this.f17046hKqkFVOX) {
                requestPermissions(F4.f16834XoBRSAaYbLdHgw, 1);
                return;
            } else {
                m17728EcrQTnpuWeUzy(R.id.btn_open_settings);
                return;
            }
        }
        switch (i) {
            case R.id.btn_get_pro_iap /* 2131296406 */:
                setResult(C2584Cixm.f23599zyhKqkFVOX);
                finish();
                break;
            case R.id.btn_get_pro_sub /* 2131296407 */:
                setResult(C2584Cixm.f23590EcrQTnpuWeU);
                finish();
                break;
            case R.id.btn_intro_next_1 /* 2131296408 */:
                startActivityForResult(new Intent(this, (Class<?>) IntroActivity.class), 1);
                break;
            case R.id.btn_intro_next_2 /* 2131296409 */:
                Intent intent = new Intent(this, (Class<?>) IntroActivity.class);
                intent.putExtra("perms:page", 1);
                intent.putExtra("perms:page:init", 1);
                startActivityForResult(intent, 1);
                break;
            case R.id.btn_intro_ok /* 2131296410 */:
                setResult(1);
                finish();
                break;
            case R.id.btn_load_reward_ad /* 2131296411 */:
                setResult(i);
                finish();
                break;
            case R.id.btn_open_settings /* 2131296412 */:
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.addFlags(268435456);
                intent2.setData(Uri.fromParts("package", getPackageName(), null));
                startActivity(intent2);
                finish();
                break;
            default:
                switch (i) {
                    case R.id.init_client_setup /* 2131296571 */:
                    case R.id.init_link_droidcam_app /* 2131296572 */:
                    case R.id.init_share_app_link /* 2131296575 */:
                        InfoActivity.m17721jtfZsNJMlC(this, "DroidCam Client: https://droidcam.app");
                        break;
                    case R.id.init_link_droidcam_obs /* 2131296573 */:
                    case R.id.init_plugin_setup /* 2131296574 */:
                    case R.id.init_share_obs_link /* 2131296576 */:
                        InfoActivity.m17721jtfZsNJMlC(this, "DroidCam OBS: https://droidcam.app/obs");
                        break;
                    default:
                        switch (i) {
                            case R.id.perm_mic_title /* 2131296738 */:
                                if (!this.f17046hKqkFVOX) {
                                    m17728EcrQTnpuWeUzy(R.id.btn_open_settings);
                                } else {
                                    requestPermissions(F4.f16835eUzyhK, 2);
                                }
                                break;
                            case R.id.perm_notif_title /* 2131296739 */:
                                if (Build.VERSION.SDK_INT > 32 && this.f17046hKqkFVOX) {
                                    requestPermissions(F4.f16836OXoBRSAa, 3);
                                } else {
                                    m17728EcrQTnpuWeUzy(R.id.btn_open_settings);
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m17729zyhKqkFVOX(ImageView imageView, String str) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        try {
            imageView.setImageBitmap(BitmapFactory.decodeStream(getAssets().open(str), null, this.f17045jtfZsNJMlC));
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f17045jtfZsNJMlC.inPreferredConfig = Bitmap.Config.RGB_565;
        if (getIntent().hasExtra("getpro:page")) {
            setContentView(R.layout.pro_upgrade);
            findViewById(R.id.btn_restore_pro).setOnClickListener(this);
            findViewById(R.id.btn_get_pro_iap).setOnClickListener(this);
            findViewById(R.id.btn_get_pro_sub).setOnClickListener(this);
            View viewFindViewById = findViewById(R.id.btn_load_reward_ad);
            this.f17044LdHgwGPDjtfZsNJM = viewFindViewById;
            viewFindViewById.setOnClickListener(this);
            ((TextView) findViewById(R.id.pro_features)).setText(getString(R.string.pro_headline) + "\n\n✔ " + getString(R.string.pro_feature_0) + "\n✔ " + getString(R.string.pro_feature_1) + "\n✔ " + getString(R.string.pro_feature_2) + "\n✔ " + getString(R.string.pro_feature_3) + "\n✔ " + getString(R.string.pro_feature_4) + "\n✔ " + getString(R.string.pro_feature_5) + "\n✔ " + getString(R.string.pro_feature_6) + "\n✔ " + getString(R.string.pro_feature_7) + "\n\n" + getString(R.string.pro_payments));
            long jM25796puWeUzyhK = C2461bLdHgwGPDj.m25796puWeUzyhK(this);
            if (jM25796puWeUzyhK > 0) {
                int i = (int) jM25796puWeUzyhK;
                int i2 = i / 3600000;
                int i3 = i / 60000;
                if (i3 > 60) {
                    this.f17044LdHgwGPDjtfZsNJM.setVisibility(4);
                }
                TextView textView = (TextView) findViewById(R.id.txt_hd_is_unlocked);
                textView.setText(String.format(Locale.US, "%s × %dh%dm", getString(R.string.hd_unlocked), Integer.valueOf(i2), Integer.valueOf(i3 % 60)));
                textView.setVisibility(0);
            }
            StringBuilder sb = new StringBuilder();
            String str = TmKfQlOa.phbIVl;
            sb.append(str);
            String[] strArr = C2584Cixm.f23598OXoBRSAaYbL;
            sb.append(strArr[C2584Cixm.f23599zyhKqkFVOX].hashCode());
            String string = sb.toString();
            String str2 = FVRkcAUBdBL.KUEJsXlVfgyf;
            String strM18817qkFVOXoB = Settings.m18817qkFVOXoB(this, string, str2);
            if (strM18817qkFVOXoB.length() > 0) {
                ((Button) findViewById(R.id.btn_get_pro_iap)).setText(getString(R.string.one_time) + "\n" + strM18817qkFVOXoB);
            }
            String strM18817qkFVOXoB2 = Settings.m18817qkFVOXoB(this, str + strArr[C2584Cixm.f23590EcrQTnpuWeU].hashCode(), str2);
            if (strM18817qkFVOXoB2.length() > 0) {
                ((Button) findViewById(R.id.btn_get_pro_sub)).setText(getString(R.string.annual) + "\n" + strM18817qkFVOXoB2);
            }
            if (getActionBar() != null) {
                getActionBar().hide();
                return;
            }
            return;
        }
        if (getIntent().hasExtra("launch:page")) {
            setContentView(R.layout.intro_page);
            findViewById(R.id.btn_intro_next_1).setOnClickListener(this);
            m17729zyhKqkFVOX((ImageView) findViewById(R.id.intro_bg), "intro.jpg");
            return;
        }
        if (getIntent().hasExtra("perms:page")) {
            setContentView(R.layout.perms_info);
            findViewById(R.id.btn_intro_ok).setOnClickListener(this);
            TextView textView2 = (TextView) findViewById(R.id.perm_camera_title);
            this.f17043EcrQTnpuWeUz = textView2;
            textView2.setOnClickListener(this);
            TextView textView3 = (TextView) findViewById(R.id.perm_mic_title);
            this.f17041VOXoBRSAa = textView3;
            textView3.setOnClickListener(this);
            TextView textView4 = (TextView) findViewById(R.id.perm_notif_title);
            this.f17042RSAaY = textView4;
            textView4.setOnClickListener(this);
            if (Build.VERSION.SDK_INT > 32) {
                findViewById(R.id.perm_info_notifs).setVisibility(0);
            }
            if (getIntent().hasExtra("perms:page:init")) {
                this.f17046hKqkFVOX = true;
                if (getActionBar() != null) {
                    getActionBar().setDisplayHomeAsUpEnabled(true);
                    return;
                }
                return;
            }
            findViewById(R.id.btn_open_settings).setVisibility(0);
            findViewById(R.id.btn_open_settings).setOnClickListener(this);
            if (getActionBar() != null) {
                getActionBar().hide();
                return;
            }
            return;
        }
        setContentView(R.layout.initial_info);
        findViewById(R.id.init_link_droidcam_app).setOnClickListener(this);
        findViewById(R.id.init_client_setup).setOnClickListener(this);
        findViewById(R.id.init_link_droidcam_obs).setOnClickListener(this);
        findViewById(R.id.init_plugin_setup).setOnClickListener(this);
        findViewById(R.id.init_share_app_link).setOnClickListener(this);
        findViewById(R.id.init_share_obs_link).setOnClickListener(this);
        findViewById(R.id.btn_intro_next_2).setOnClickListener(this);
        if (getActionBar() != null) {
            getActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }
}
