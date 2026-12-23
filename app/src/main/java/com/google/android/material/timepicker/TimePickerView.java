package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes2.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final ClockFaceView f49696vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final MaterialButtonToggleGroup f49697;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final Chip f49698LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final View.OnClickListener f49699Cixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final ClockHandView f49700YbLdHgwG;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final Chip f49701tfZsNJMlCixm;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends GestureDetector.SimpleOnGestureListener {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m46591jtfZsNJMlC(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public interface RSAaYb {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements View.OnTouchListener {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ GestureDetector f49704hKqkFVOX;

        public ixm(GestureDetector gestureDetector) {
            this.f49704hKqkFVOX = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f49704hKqkFVOX.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements View.OnClickListener {
        public zyhKqkFVOX() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m46590LdHgwGPDjtfZsNJM(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public interface oBRSAaY {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static /* synthetic */ oBRSAaY m46590LdHgwGPDjtfZsNJM(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static /* synthetic */ RSAaYb m46591jtfZsNJMlC(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.f49701tfZsNJMlCixm.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m46592lCixm() {
        ixm ixmVar = new ixm(new GestureDetector(getContext(), new EcrQTnpuWeUzy()));
        this.f49698LdHgwGPDjtfZ.setOnTouchListener(ixmVar);
        this.f49701tfZsNJMlCixm.setOnTouchListener(ixmVar);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m46593zyhKqkFVO() {
        Chip chip = this.f49698LdHgwGPDjtfZ;
        int i = AbstractC1024oe.selection_type;
        chip.setTag(i, 12);
        this.f49701tfZsNJMlCixm.setTag(i, 10);
        this.f49698LdHgwGPDjtfZ.setOnClickListener(this.f49699Cixm);
        this.f49701tfZsNJMlCixm.setOnClickListener(this.f49699Cixm);
        this.f49698LdHgwGPDjtfZ.setAccessibilityClassName("android.view.View");
        this.f49701tfZsNJMlCixm.setAccessibilityClassName("android.view.View");
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f49699Cixm = new zyhKqkFVOX();
        LayoutInflater.from(context).inflate(AbstractC1114qe.material_timepicker, this);
        this.f49696vIEcrQTnpuWeU = (ClockFaceView) findViewById(AbstractC1024oe.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(AbstractC1024oe.material_clock_period_toggle);
        this.f49697 = materialButtonToggleGroup;
        materialButtonToggleGroup.m45889zyhKqkFVOX(new MaterialButtonToggleGroup.EcrQTnpuWeUzy() { // from class: com.google.android.material.timepicker.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.EcrQTnpuWeUzy
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final void mo45891zyhKqkFVOX(MaterialButtonToggleGroup materialButtonToggleGroup2, int i2, boolean z) {
                this.f49706zyhKqkFVOX.getClass();
            }
        });
        this.f49698LdHgwGPDjtfZ = (Chip) findViewById(AbstractC1024oe.material_minute_tv);
        this.f49701tfZsNJMlCixm = (Chip) findViewById(AbstractC1024oe.material_hour_tv);
        this.f49700YbLdHgwG = (ClockHandView) findViewById(AbstractC1024oe.material_clock_hand);
        m46592lCixm();
        m46593zyhKqkFVO();
    }
}
