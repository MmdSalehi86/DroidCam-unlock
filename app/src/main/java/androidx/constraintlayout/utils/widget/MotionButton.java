package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;

/* JADX INFO: loaded from: classes.dex */
public class MotionButton extends AppCompatButton {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public RectF f4066lCixm;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public float f4067RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ViewOutlineProvider f4068zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f4069LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Path f4070jtfZsNJMlC;

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f4069LdHgwGPDjtfZsNJM;
    }

    public float getRoundPercent() {
        return this.f4067RSAaY;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f4069LdHgwGPDjtfZsNJM = f;
            float f2 = this.f4067RSAaY;
            this.f4067RSAaY = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f4069LdHgwGPDjtfZsNJM != f;
        this.f4069LdHgwGPDjtfZsNJM = f;
        if (f != 0.0f) {
            if (this.f4070jtfZsNJMlC == null) {
                this.f4070jtfZsNJMlC = new Path();
            }
            if (this.f4066lCixm == null) {
                this.f4066lCixm = new RectF();
            }
            if (this.f4068zyhKqkFVO == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionButton.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f4069LdHgwGPDjtfZsNJM);
                    }
                };
                this.f4068zyhKqkFVO = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f4066lCixm.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f4070jtfZsNJMlC.reset();
            Path path = this.f4070jtfZsNJMlC;
            RectF rectF = this.f4066lCixm;
            float f3 = this.f4069LdHgwGPDjtfZsNJM;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f4067RSAaY != f;
        this.f4067RSAaY = f;
        if (f != 0.0f) {
            if (this.f4070jtfZsNJMlC == null) {
                this.f4070jtfZsNJMlC = new Path();
            }
            if (this.f4066lCixm == null) {
                this.f4066lCixm = new RectF();
            }
            if (this.f4068zyhKqkFVO == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionButton.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = MotionButton.this.getWidth();
                        int height = MotionButton.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionButton.this.f4067RSAaY) / 2.0f);
                    }
                };
                this.f4068zyhKqkFVO = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f4067RSAaY) / 2.0f;
            this.f4066lCixm.set(0.0f, 0.0f, width, height);
            this.f4070jtfZsNJMlC.reset();
            this.f4070jtfZsNJMlC.addRoundRect(this.f4066lCixm, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }
}
