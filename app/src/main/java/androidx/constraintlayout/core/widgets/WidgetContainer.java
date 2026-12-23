package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public ArrayList f3362qkFVOXoBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2790EcrQTnpuWeUzy(ConstraintWidget constraintWidget) {
        this.f3362qkFVOXoBRSAaY.add(constraintWidget);
        if (constraintWidget.m2608OXoBRSAa() != null) {
            ((WidgetContainer) constraintWidget.m2608OXoBRSAa()).m2792oBRSAaYbLdHgwGPDj(constraintWidget);
        }
        constraintWidget.m2561sNJMl(this);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public void m2791xa7fb02d5() {
        this.f3362qkFVOXoBRSAaY.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public void mo2613HgwGPDjtf(Cache cache) {
        super.mo2613HgwGPDjtf(cache);
        int size = this.f3362qkFVOXoBRSAaY.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i)).mo2613HgwGPDjtf(cache);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public void mo2623qkFVOXoB() {
        this.f3362qkFVOXoBRSAaY.clear();
        super.mo2623qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public void m2792oBRSAaYbLdHgwGPDj(ConstraintWidget constraintWidget) {
        this.f3362qkFVOXoBRSAaY.remove(constraintWidget);
        constraintWidget.mo2623qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public ArrayList m2793VOXoBRSAa() {
        return this.f3362qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚 */
    public void mo2695ixm() {
        ArrayList arrayList = this.f3362qkFVOXoBRSAaY;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i);
            if (constraintWidget instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget).mo2695ixm();
            }
        }
    }
}
