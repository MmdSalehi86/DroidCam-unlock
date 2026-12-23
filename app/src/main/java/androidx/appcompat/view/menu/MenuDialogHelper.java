package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes.dex */
class MenuDialogHelper implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, MenuPresenter.Callback {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ListMenuPresenter f830VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public MenuPresenter.Callback f831RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AlertDialog f832EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public MenuBuilder f833hKqkFVOX;

    public MenuDialogHelper(MenuBuilder menuBuilder) {
        this.f833hKqkFVOX = menuBuilder;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f833hKqkFVOX.m791YbLdHgw((MenuItemImpl) this.f830VOXoBRSAa.m747zyhKqkFVOX().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f830VOXoBRSAa.mo695EcrQTnpuWeUzy(this.f833hKqkFVOX, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f832EcrQTnpuWeUz.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f832EcrQTnpuWeUz.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f833hKqkFVOX.m804oBRSAaY(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f833hKqkFVOX.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo430EcrQTnpuWeUzy(MenuBuilder menuBuilder, boolean z) {
        if (z || menuBuilder == this.f833hKqkFVOX) {
            m812zyhKqkFVOX();
        }
        MenuPresenter.Callback callback = this.f831RSAaY;
        if (callback != null) {
            callback.mo430EcrQTnpuWeUzy(menuBuilder, z);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m811RSAaYb(IBinder iBinder) {
        MenuBuilder menuBuilder = this.f833hKqkFVOX;
        AlertDialog.Builder builder = new AlertDialog.Builder(menuBuilder.m773lCixm());
        ListMenuPresenter listMenuPresenter = new ListMenuPresenter(builder.m284EcrQTnpuWeUzy(), R.layout.abc_list_menu_item_layout);
        this.f830VOXoBRSAa = listMenuPresenter;
        listMenuPresenter.mo708qkFVOXoBRSAaY(this);
        this.f833hKqkFVOX.m756EcrQTnpuWeUzy(this.f830VOXoBRSAa);
        builder.m286ixm(this.f830VOXoBRSAa.m747zyhKqkFVOX(), this);
        View viewM810hKqkFVOX = menuBuilder.m810hKqkFVOX();
        if (viewM810hKqkFVOX != null) {
            builder.m285RSAaYb(viewM810hKqkFVOX);
        } else {
            builder.m291oBRSAaY(menuBuilder.m777sNJMlCixm()).m287puWeUzyhK(menuBuilder.m798AaYbLdHgwGPDjtfZ());
        }
        builder.m289jtfZsNJMlC(this);
        AlertDialog alertDialogM288zyhKqkFVOX = builder.m288zyhKqkFVOX();
        this.f832EcrQTnpuWeUz = alertDialogM288zyhKqkFVOX;
        alertDialogM288zyhKqkFVOX.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f832EcrQTnpuWeUz.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f832EcrQTnpuWeUz.show();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo431ixm(MenuBuilder menuBuilder) {
        MenuPresenter.Callback callback = this.f831RSAaY;
        if (callback != null) {
            return callback.mo431ixm(menuBuilder);
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m812zyhKqkFVOX() {
        AlertDialog alertDialog = this.f832EcrQTnpuWeUz;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
