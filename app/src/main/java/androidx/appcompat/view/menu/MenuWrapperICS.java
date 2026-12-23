package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes.dex */
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SupportMenu f890RSAaYb;

    public MenuWrapperICS(Context context, SupportMenu supportMenu) {
        super(context);
        if (supportMenu == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f890RSAaYb = supportMenu;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m713ixm(this.f890RSAaYb.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f890RSAaYb.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m713ixm(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m712RSAaYb(this.f890RSAaYb.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m716oBRSAaY();
        this.f890RSAaYb.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f890RSAaYb.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return m713ixm(this.f890RSAaYb.findItem(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return m713ixm(this.f890RSAaYb.getItem(i));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f890RSAaYb.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f890RSAaYb.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.f890RSAaYb.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f890RSAaYb.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        m714jtfZsNJMlC(i);
        this.f890RSAaYb.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        m715qkFVOXoBRSAaY(i);
        this.f890RSAaYb.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f890RSAaYb.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.f890RSAaYb.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.f890RSAaYb.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f890RSAaYb.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f890RSAaYb.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return m713ixm(this.f890RSAaYb.add(i));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return m712RSAaYb(this.f890RSAaYb.addSubMenu(i));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m713ixm(this.f890RSAaYb.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return m712RSAaYb(this.f890RSAaYb.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return m713ixm(this.f890RSAaYb.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return m712RSAaYb(this.f890RSAaYb.addSubMenu(i, i2, i3, i4));
    }
}
