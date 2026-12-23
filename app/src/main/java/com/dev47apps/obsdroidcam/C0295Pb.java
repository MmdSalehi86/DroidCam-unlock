package com.dev47apps.obsdroidcam;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.zyhKqkFVOX;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0295Pb extends AbstractC2309tfZsNJMl {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public EditText f17492jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final View.OnClickListener f17493qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f17494oBRSAaY;

    public C0295Pb(zyhKqkFVOX zyhkqkfvox, int i) {
        super(zyhkqkfvox);
        this.f17494oBRSAaY = AbstractC0979ne.design_password_eye;
        this.f17493qkFVOXoBRSAaY = new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.Ob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0295Pb.m18436xm(this.f17441hKqkFVOX, view);
            }
        };
        if (i != 0) {
            this.f17494oBRSAaY = i;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m18435AaYbLdHgwGPDjtfZ(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static /* synthetic */ void m18436xm(C0295Pb c0295Pb, View view) {
        EditText editText = c0295Pb.f17492jtfZsNJMlC;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c0295Pb.m18441sNJMlCixm()) {
            c0295Pb.f17492jtfZsNJMlC.setTransformationMethod(null);
        } else {
            c0295Pb.f17492jtfZsNJMlC.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c0295Pb.f17492jtfZsNJMlC.setSelection(selectionEnd);
        }
        c0295Pb.m25499OXoBRSAaYbL();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo18437EcrQTnpuWeUzy(CharSequence charSequence, int i, int i2, int i3) {
        m25499OXoBRSAaYbL();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean mo18438DjtfZs() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo18439RSAaYb() {
        return this.f17494oBRSAaY;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void mo18440lCixm() {
        EditText editText = this.f17492jtfZsNJMlC;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m18441sNJMlCixm() {
        EditText editText = this.f17492jtfZsNJMlC;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void mo18442DjtfZsNJMl() {
        if (m18435AaYbLdHgwGPDjtfZ(this.f17492jtfZsNJMlC)) {
            this.f17492jtfZsNJMlC.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean mo18443qkFVOXoB() {
        return !m18441sNJMlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int mo18444ixm() {
        return AbstractC1159re.password_toggle_content_description;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo18445zyhKq(EditText editText) {
        this.f17492jtfZsNJMlC = editText;
        m25499OXoBRSAaYbL();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public View.OnClickListener mo18446jtfZsNJMlC() {
        return this.f17493qkFVOXoBRSAaY;
    }
}
