package com.dev47apps.obsdroidcam;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㫈ï㬰Ýⱨh㼓ô㒦KဗÏ㘕Â㝡qỴÍ㦅kᴸFⵤVḖç㐖O㠶Õ㧛ØᢠXㆌÞ㱡öᄤÒሶä㶄oỐB㒫íᎆüᦅÎῚÔᐠýㆸRἠSἥA, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2351hKqkFVOXoBRSA extends BaseAdapter {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int f23139RSAaY;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f23140VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f23141EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Calendar f23142hKqkFVOX;

    static {
        f23139RSAaY = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C2351hKqkFVOXoBRSA() {
        Calendar calendarM21682YbLdHgwGPDjtfZsN = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();
        this.f23142hKqkFVOX = calendarM21682YbLdHgwGPDjtfZsN;
        this.f23141EcrQTnpuWeUz = calendarM21682YbLdHgwGPDjtfZsN.getMaximum(7);
        this.f23140VOXoBRSAa = calendarM21682YbLdHgwGPDjtfZsN.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f23141EcrQTnpuWeUz;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC1114qe.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f23142hKqkFVOX.set(7, m25592EcrQTnpuWeUzy(i));
        textView.setText(this.f23142hKqkFVOX.getDisplayName(7, f23139RSAaY, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(AbstractC1159re.mtrl_picker_day_of_week_column_header), this.f23142hKqkFVOX.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m25592EcrQTnpuWeUzy(int i) {
        int i2 = i + this.f23140VOXoBRSAa;
        int i3 = this.f23141EcrQTnpuWeUz;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Integer getItem(int i) {
        if (i >= this.f23141EcrQTnpuWeUz) {
            return null;
        }
        return Integer.valueOf(m25592EcrQTnpuWeUzy(i));
    }

    public C2351hKqkFVOXoBRSA(int i) {
        Calendar calendarM21682YbLdHgwGPDjtfZsN = AbstractC1350vp.m21682YbLdHgwGPDjtfZsN();
        this.f23142hKqkFVOX = calendarM21682YbLdHgwGPDjtfZsN;
        this.f23141EcrQTnpuWeUz = calendarM21682YbLdHgwGPDjtfZsN.getMaximum(7);
        this.f23140VOXoBRSAa = i;
    }
}
