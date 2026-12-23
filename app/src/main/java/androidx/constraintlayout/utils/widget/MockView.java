package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f4058lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Paint f4059VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f4060RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Rect f4061zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Paint f4062EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f4063LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f4064jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Paint f4065hKqkFVOX;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f4060RSAaY) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f, f2, this.f4065hKqkFVOX);
            canvas2.drawLine(0.0f, f2, f, 0.0f, this.f4065hKqkFVOX);
            canvas2.drawLine(0.0f, 0.0f, f, 0.0f, this.f4065hKqkFVOX);
            canvas2.drawLine(f, 0.0f, f, f2, this.f4065hKqkFVOX);
            canvas2.drawLine(f, f2, 0.0f, f2, this.f4065hKqkFVOX);
            canvas2.drawLine(0.0f, f2, 0.0f, 0.0f, this.f4065hKqkFVOX);
        } else {
            canvas2 = canvas;
        }
        String str = this.f4064jtfZsNJMlC;
        if (str == null || !this.f4063LdHgwGPDjtfZsNJM) {
            return;
        }
        this.f4062EcrQTnpuWeUz.getTextBounds(str, 0, str.length(), this.f4061zyhKqkFVO);
        float fWidth = (width - this.f4061zyhKqkFVO.width()) / 2.0f;
        float fHeight = ((height - this.f4061zyhKqkFVO.height()) / 2.0f) + this.f4061zyhKqkFVO.height();
        this.f4061zyhKqkFVO.offset((int) fWidth, (int) fHeight);
        Rect rect = this.f4061zyhKqkFVO;
        int i = rect.left;
        int i2 = this.f4058lCixm;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas2.drawRect(this.f4061zyhKqkFVO, this.f4059VOXoBRSAa);
        canvas2.drawText(this.f4064jtfZsNJMlC, fWidth, fHeight, this.f4062EcrQTnpuWeUz);
    }
}
