package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.CheckBoxPreference;
import android.preference.EditTextPreference;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceGroup;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.view.View;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class SharedPreferencesOnSharedPreferenceChangeListenerC0893li extends PreferenceFragment implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public CheckBoxPreference f19460lCixm;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public CheckBoxPreference f19463zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public CheckBoxPreference f19464ZsNJMlCixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Settings f19466LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Preference f19467jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public String[] f19468hKqkFVOX = {"phone_name", "set_ringer", "mxcx0", "save_cam_params", "bg_restarts", "audio_sample_rate", "audio_rate", "chnnnnlz"};

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f19465EcrQTnpuWeUz = true;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f19461VOXoBRSAa = false;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f19462RSAaY = false;

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f19466LdHgwGPDjtfZsNJM = (Settings) activity;
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.settings_layout);
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) findPreference("other_prefs");
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) findPreference("adv_video");
        Preference preferenceFindPreference = findPreference("vq2");
        this.f19467jtfZsNJMlC = preferenceFindPreference;
        preferenceFindPreference.setEnabled(!checkBoxPreference.isChecked());
        CheckBoxPreference checkBoxPreference2 = (CheckBoxPreference) findPreference("bboo55");
        this.f19464ZsNJMlCixm = checkBoxPreference2;
        checkBoxPreference2.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        CheckBoxPreference checkBoxPreference3 = (CheckBoxPreference) findPreference("set_ringer");
        this.f19463zyhKqkFVO = checkBoxPreference3;
        checkBoxPreference3.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        CheckBoxPreference checkBoxPreference4 = (CheckBoxPreference) findPreference("bg_stream");
        this.f19460lCixm = checkBoxPreference4;
        checkBoxPreference4.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        Preference preferenceFindPreference2 = findPreference("get_pro");
        preferenceFindPreference2.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        Preference preferenceFindPreference3 = findPreference("manage_consent");
        preferenceFindPreference3.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        Preference preferenceFindPreference4 = findPreference("update_check");
        preferenceFindPreference4.setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        PreferenceManager.setDefaultValues(getActivity(), R.xml.settings_layout, false);
        m20703zyhKqkFVOX(preferenceScreen);
        boolean z = this.f19465EcrQTnpuWeUz;
        if (z) {
            preferenceScreen.removePreference(preferenceFindPreference2);
        }
        if (z || !this.f19461VOXoBRSAa) {
            preferenceScreen2.removePreference(preferenceFindPreference3);
        }
        preferenceScreen.removePreference(preferenceFindPreference4);
        for (String str : this.f19468hKqkFVOX) {
            Preference preferenceFindPreference5 = findPreference(str);
            preferenceFindPreference5.setEnabled(z);
            if (!z) {
                preferenceFindPreference5.setIcon(R.drawable.ic_lock_opt);
            }
        }
        findPreference("camera_probe_link").setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        findPreference("audio_test").setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
        findPreference("reset_app").setOnPreferenceClickListener(this.f19466LdHgwGPDjtfZsNJM.f17745ZsNJMlCixm);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        getPreferenceScreen().getSharedPreferences().unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.preference.PreferenceFragment
    public boolean onPreferenceTreeClick(PreferenceScreen preferenceScreen, Preference preference) {
        Dialog dialog;
        if ((preference instanceof PreferenceScreen) && (dialog = ((PreferenceScreen) preference).getDialog()) != null) {
            AbstractC1216sq.m21389EcrQTnpuWeUzy(dialog.findViewById(android.R.id.list));
        }
        return super.onPreferenceTreeClick(preferenceScreen, preference);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        getPreferenceScreen().getSharedPreferences().registerOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Preference preferenceFindPreference = findPreference(str);
        m20702EcrQTnpuWeUzy(preferenceFindPreference);
        if (str.equals("adv_video")) {
            this.f19467jtfZsNJMlC.setEnabled(!((CheckBoxPreference) preferenceFindPreference).isChecked());
        }
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AbstractC1216sq.m21389EcrQTnpuWeUzy(view);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m20702EcrQTnpuWeUzy(Preference preference) {
        if (preference == null) {
            return;
        }
        if (preference instanceof ListPreference) {
            preference.setSummary(((ListPreference) preference).getEntry().toString().replace("%", "%%"));
        } else if (preference instanceof EditTextPreference) {
            preference.setSummary(((EditTextPreference) preference).getText());
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m20703zyhKqkFVOX(Preference preference) {
        if (!(preference instanceof PreferenceGroup)) {
            if (preference.getSummary() == null || preference.getSummary().length() == 0) {
                m20702EcrQTnpuWeUzy(preference);
                return;
            }
            return;
        }
        PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
        for (int i = 0; i < preferenceGroup.getPreferenceCount(); i++) {
            m20703zyhKqkFVOX(preferenceGroup.getPreference(i));
        }
    }
}
