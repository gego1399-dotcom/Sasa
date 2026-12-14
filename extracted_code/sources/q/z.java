package q;

import Fi.AbstractC0388m;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import y.U;

/* loaded from: classes3.dex */
public class z extends AbstractC0388m implements Menu {

    /* renamed from: d, reason: collision with root package name */
    public final k f54215d;

    public z(Context context, k kVar) {
        super(context);
        if (kVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f54215d = kVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return k(this.f54215d.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f54215d.addIntentOptions(i10, i11, i12, componentName, intentArr, intent, i13, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                menuItemArr[i14] = k(menuItemArr2[i14]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f54215d.addSubMenu(charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        U u = (U) this.f5236c;
        if (u != null) {
            u.clear();
        }
        this.f54215d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f54215d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        return k(this.f54215d.findItem(i10));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return k(this.f54215d.getItem(i10));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f54215d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return this.f54215d.isShortcutKey(i10, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return this.f54215d.performIdentifierAction(i10, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        return this.f54215d.performShortcut(i10, keyEvent, i11);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        if (((U) this.f5236c) != null) {
            int i11 = 0;
            while (true) {
                U u = (U) this.f5236c;
                if (i11 >= u.f57902c) {
                    break;
                }
                if (((K1.a) u.f(i11)).getGroupId() == i10) {
                    ((U) this.f5236c).h(i11);
                    i11--;
                }
                i11++;
            }
        }
        this.f54215d.removeGroup(i10);
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        if (((U) this.f5236c) != null) {
            int i11 = 0;
            while (true) {
                U u = (U) this.f5236c;
                if (i11 >= u.f57902c) {
                    break;
                }
                if (((K1.a) u.f(i11)).getItemId() == i10) {
                    ((U) this.f5236c).h(i11);
                    break;
                }
                i11++;
            }
        }
        this.f54215d.removeItem(i10);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z5, boolean z6) {
        this.f54215d.setGroupCheckable(i10, z5, z6);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z5) {
        this.f54215d.setGroupEnabled(i10, z5);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z5) {
        this.f54215d.setGroupVisible(i10, z5);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f54215d.setQwertyMode(z5);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f54215d.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return this.f54215d.addSubMenu(i10);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        return this.f54215d.addSubMenu(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return k(this.f54215d.add(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return this.f54215d.addSubMenu(i10, i11, i12, i13);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return k(this.f54215d.a(i10, i11, i12, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return k(this.f54215d.add(i10, i11, i12, i13));
    }
}
