package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.content.res.ResourcesCompat;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class BrowserActionsFallbackMenuAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f1852EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f1853hKqkFVOX;

    public static class ViewHolderItem {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TextView f1859EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ImageView f1860zyhKqkFVOX;

        public ViewHolderItem(ImageView imageView, TextView textView) {
            this.f1860zyhKqkFVOX = imageView;
            this.f1859EcrQTnpuWeUzy = textView;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1853hKqkFVOX.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f1853hKqkFVOX.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        final ViewHolderItem viewHolderItem;
        BrowserActionItem browserActionItem = (BrowserActionItem) this.f1853hKqkFVOX.get(i);
        if (view == null) {
            view = LayoutInflater.from(this.f1852EcrQTnpuWeUz).inflate(R.layout.browser_actions_context_menu_row, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.browser_actions_menu_item_icon);
            TextView textView = (TextView) view.findViewById(R.id.browser_actions_menu_item_text);
            if (imageView == null || textView == null) {
                throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
            }
            viewHolderItem = new ViewHolderItem(imageView, textView);
            view.setTag(viewHolderItem);
        } else {
            viewHolderItem = (ViewHolderItem) view.getTag();
        }
        final String strM1663oBRSAaY = browserActionItem.m1663oBRSAaY();
        viewHolderItem.f1859EcrQTnpuWeUzy.setText(strM1663oBRSAaY);
        if (browserActionItem.m1659EcrQTnpuWeUzy() != 0) {
            viewHolderItem.f1860zyhKqkFVOX.setImageDrawable(ResourcesCompat.m4179oBRSAaY(this.f1852EcrQTnpuWeUz.getResources(), browserActionItem.m1659EcrQTnpuWeUzy(), null));
            return view;
        }
        if (browserActionItem.m1661ixm() != null) {
            final InterfaceFutureC0647g3 interfaceFutureC0647g3M1667YbLdHgwGPDjtfZsN = BrowserServiceFileProvider.m1667YbLdHgwGPDjtfZsN(this.f1852EcrQTnpuWeUz.getContentResolver(), browserActionItem.m1661ixm());
            interfaceFutureC0647g3M1667YbLdHgwGPDjtfZsN.mo2251qkFVOXoB(new Runnable() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmap;
                    if (TextUtils.equals(strM1663oBRSAaY, viewHolderItem.f1859EcrQTnpuWeUzy.getText())) {
                        try {
                            bitmap = (Bitmap) interfaceFutureC0647g3M1667YbLdHgwGPDjtfZsN.get();
                        } catch (InterruptedException | ExecutionException unused) {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            viewHolderItem.f1860zyhKqkFVOX.setVisibility(0);
                            viewHolderItem.f1860zyhKqkFVOX.setImageBitmap(bitmap);
                        } else {
                            viewHolderItem.f1860zyhKqkFVOX.setVisibility(4);
                            viewHolderItem.f1860zyhKqkFVOX.setImageBitmap(null);
                        }
                    }
                }
            }, new Executor() { // from class: androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter.2
                @Override // java.util.concurrent.Executor
                public void execute(Runnable runnable) {
                    runnable.run();
                }
            });
            return view;
        }
        viewHolderItem.f1860zyhKqkFVOX.setImageBitmap(null);
        viewHolderItem.f1860zyhKqkFVOX.setVisibility(4);
        return view;
    }
}
