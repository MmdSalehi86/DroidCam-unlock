package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class HelperWidget extends ConstraintWidget implements Helper {

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public ConstraintWidget[] f3347qkFVOXoBRSAaY = new ConstraintWidget[4];

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public int f3346RSAaYbLdHgwGPDjt = 0;

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo2762EcrQTnpuWeUzy(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i = this.f3346RSAaYbLdHgwGPDjt + 1;
        ConstraintWidget[] constraintWidgetArr = this.f3347qkFVOXoBRSAaY;
        if (i > constraintWidgetArr.length) {
            this.f3347qkFVOXoBRSAaY = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f3347qkFVOXoBRSAaY;
        int i2 = this.f3346RSAaYbLdHgwGPDjt;
        constraintWidgetArr2[i2] = constraintWidget;
        this.f3346RSAaYbLdHgwGPDjt = i2 + 1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2520qkFVOXoB(ConstraintWidget constraintWidget, HashMap map) {
        super.mo2520qkFVOXoB(constraintWidget, map);
        HelperWidget helperWidget = (HelperWidget) constraintWidget;
        this.f3346RSAaYbLdHgwGPDjt = 0;
        int i = helperWidget.f3346RSAaYbLdHgwGPDjt;
        for (int i2 = 0; i2 < i; i2++) {
            mo2762EcrQTnpuWeUzy((ConstraintWidget) map.get(helperWidget.f3347qkFVOXoBRSAaY[i2]));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo2763ixm(ConstraintWidgetContainer constraintWidgetContainer) {
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2764zyhKqkFVOX() {
        this.f3346RSAaYbLdHgwGPDjt = 0;
        Arrays.fill(this.f3347qkFVOXoBRSAaY, (Object) null);
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public void m2765VOXoBRSAa(ArrayList arrayList, int i, WidgetGroup widgetGroup) {
        for (int i2 = 0; i2 < this.f3346RSAaYbLdHgwGPDjt; i2++) {
            widgetGroup.m2855zyhKqkFVOX(this.f3347qkFVOXoBRSAaY[i2]);
        }
        for (int i3 = 0; i3 < this.f3346RSAaYbLdHgwGPDjt; i3++) {
            Grouping.m2839zyhKqkFVOX(this.f3347qkFVOXoBRSAaY[i3], i, arrayList, widgetGroup);
        }
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public int m2766ixm(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.f3346RSAaYbLdHgwGPDjt; i4++) {
            ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i4];
            if (i == 0 && (i3 = constraintWidget.f3199TnpuWeUzyhK) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = constraintWidget.f3226npuWeUzy) != -1) {
                return i2;
            }
        }
        return -1;
    }
}
