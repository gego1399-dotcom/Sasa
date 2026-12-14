package q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import com.checkout.components.wallet.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class k implements Menu {

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f54141z = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    public final Context f54142a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f54143b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f54144c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f54145d;

    /* renamed from: e, reason: collision with root package name */
    public i f54146e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f54147f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f54148g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f54149h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f54150i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f54151j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f54152k;
    public CharSequence m;
    public Drawable n;

    /* renamed from: o, reason: collision with root package name */
    public View f54154o;

    /* renamed from: w, reason: collision with root package name */
    public m f54161w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f54163y;

    /* renamed from: l, reason: collision with root package name */
    public int f54153l = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f54155p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f54156q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f54157r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f54158s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f54159t = false;
    public final ArrayList u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArrayList f54160v = new CopyOnWriteArrayList();

    /* renamed from: x, reason: collision with root package name */
    public boolean f54162x = false;

    public k(Context context) {
        boolean z5;
        boolean z6 = false;
        this.f54142a = context;
        Resources resources = context.getResources();
        this.f54143b = resources;
        this.f54147f = new ArrayList();
        this.f54148g = new ArrayList();
        this.f54149h = true;
        this.f54150i = new ArrayList();
        this.f54151j = new ArrayList();
        this.f54152k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                z5 = D0.o.G(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", BuildConfig.PLATFORM_TYPE);
                z5 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z5) {
                z6 = true;
            }
        }
        this.f54145d = z6;
    }

    public final m a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 < 0 || i14 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i15 = (f54141z[i14] << 16) | (65535 & i12);
        m mVar = new m(this, i10, i11, i12, i15, charSequence, this.f54153l);
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i13 = 0;
                break;
            }
            if (((m) arrayList.get(size)).f54173d <= i15) {
                i13 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i13, mVar);
        p(true);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f54142a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            m a2 = a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            a2.setIcon(resolveInfo.loadIcon(packageManager));
            a2.f54176g = intent2;
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = a2;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(w wVar, Context context) {
        this.f54160v.add(new WeakReference(wVar));
        wVar.g(context, this);
        this.f54152k = true;
    }

    public final void c(boolean z5) {
        if (this.f54159t) {
            return;
        }
        this.f54159t = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                wVar.c(this, z5);
            }
        }
        this.f54159t = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        m mVar = this.f54161w;
        if (mVar != null) {
            d(mVar);
        }
        this.f54147f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.f54154o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
        boolean z5 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f54161w == mVar) {
            w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z5 = wVar.h(mVar);
                    if (z5) {
                        break;
                    }
                }
            }
            v();
            if (z5) {
                this.f54161w = null;
            }
        }
        return z5;
    }

    public boolean e(k kVar, MenuItem menuItem) {
        i iVar = this.f54146e;
        return iVar != null && iVar.a(kVar, menuItem);
    }

    public boolean f(m mVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
        boolean z5 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z5 = wVar.f(mVar);
                if (z5) {
                    break;
                }
            }
        }
        v();
        if (z5) {
            this.f54161w = mVar;
        }
        return z5;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem findItem;
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList.get(i11);
            if (mVar.f54170a == i10) {
                return mVar;
            }
            if (mVar.hasSubMenu() && (findItem = mVar.f54182o.findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final m g(int i10, KeyEvent keyEvent) {
        ArrayList arrayList = this.u;
        arrayList.clear();
        h(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (m) arrayList.get(0);
        }
        boolean n = n();
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList.get(i11);
            char c2 = n ? mVar.f54179j : mVar.f54177h;
            char[] cArr = keyData.meta;
            if ((c2 == cArr[0] && (metaState & 2) == 0) || ((c2 == cArr[2] && (metaState & 2) != 0) || (n && c2 == '\b' && i10 == 67))) {
                return mVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return (MenuItem) this.f54147f.get(i10);
    }

    public final void h(List list, int i10, KeyEvent keyEvent) {
        boolean n = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList arrayList = this.f54147f;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                m mVar = (m) arrayList.get(i11);
                if (mVar.hasSubMenu()) {
                    mVar.f54182o.h(list, i10, keyEvent);
                }
                char c2 = n ? mVar.f54179j : mVar.f54177h;
                if ((modifiers & 69647) == ((n ? mVar.f54180k : mVar.f54178i) & 69647) && c2 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c2 == cArr[0] || c2 == cArr[2] || (n && c2 == '\b' && i10 == 67)) && mVar.isEnabled()) {
                        list.add(mVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f54163y) {
            return true;
        }
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((m) arrayList.get(i10)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList l10 = l();
        if (this.f54152k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z5 |= wVar.i();
                }
            }
            ArrayList arrayList = this.f54150i;
            ArrayList arrayList2 = this.f54151j;
            if (z5) {
                arrayList.clear();
                arrayList2.clear();
                int size = l10.size();
                for (int i10 = 0; i10 < size; i10++) {
                    m mVar = (m) l10.get(i10);
                    if ((mVar.f54190x & 32) == 32) {
                        arrayList.add(mVar);
                    } else {
                        arrayList2.add(mVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f54152k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return g(i10, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public k k() {
        return this;
    }

    public final ArrayList l() {
        boolean z5 = this.f54149h;
        ArrayList arrayList = this.f54148g;
        if (!z5) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f54147f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = (m) arrayList2.get(i10);
            if (mVar.isVisible()) {
                arrayList.add(mVar);
            }
        }
        this.f54149h = false;
        this.f54152k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f54162x;
    }

    public boolean n() {
        return this.f54144c;
    }

    public boolean o() {
        return this.f54145d;
    }

    public final void p(boolean z5) {
        if (this.f54155p) {
            this.f54156q = true;
            if (z5) {
                this.f54157r = true;
                return;
            }
            return;
        }
        if (z5) {
            this.f54149h = true;
            this.f54152k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                wVar.e();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return q(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        m g8 = g(i10, keyEvent);
        boolean q5 = g8 != null ? q(g8, null, i11) : false;
        if ((i11 & 2) != 0) {
            c(true);
        }
        return q5;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q(android.view.MenuItem r7, q.w r8, int r9) {
        /*
            r6 = this;
            q.m r7 = (q.m) r7
            r0 = 0
            if (r7 == 0) goto Ld2
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Ld2
        Ld:
            q.k r1 = r7.n
            android.view.MenuItem$OnMenuItemClickListener r2 = r7.f54183p
            r3 = 1
            if (r2 == 0) goto L1c
            boolean r2 = r2.onMenuItemClick(r7)
            if (r2 == 0) goto L1c
        L1a:
            r1 = r3
            goto L43
        L1c:
            boolean r2 = r1.e(r1, r7)
            if (r2 == 0) goto L23
            goto L1a
        L23:
            android.content.Intent r2 = r7.f54176g
            if (r2 == 0) goto L35
            android.content.Context r1 = r1.f54142a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L1a
        L2d:
            r1 = move-exception
            java.lang.String r2 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r2, r4, r1)
        L35:
            q.n r1 = r7.f54167A
            if (r1 == 0) goto L42
            android.view.ActionProvider r1 = r1.f54194b
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L42
            goto L1a
        L42:
            r1 = r0
        L43:
            q.n r2 = r7.f54167A
            if (r2 == 0) goto L51
            android.view.ActionProvider r4 = r2.f54194b
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L51
            r4 = r3
            goto L52
        L51:
            r4 = r0
        L52:
            boolean r5 = r7.e()
            if (r5 == 0) goto L64
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Ld1
            r6.c(r3)
            goto Ld1
        L64:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L75
            if (r4 == 0) goto L6d
            goto L75
        L6d:
            r7 = r9 & 1
            if (r7 != 0) goto Ld1
            r6.c(r3)
            goto Ld1
        L75:
            r9 = r9 & 4
            if (r9 != 0) goto L7c
            r6.c(r0)
        L7c:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L90
            q.C r9 = new q.C
            android.content.Context r5 = r6.f54142a
            r9.<init>(r5, r6, r7)
            r7.f54182o = r9
            java.lang.CharSequence r5 = r7.f54174e
            r9.setHeaderTitle(r5)
        L90:
            q.C r7 = r7.f54182o
            if (r4 == 0) goto L99
            android.view.ActionProvider r9 = r2.f54194b
            r9.onPrepareSubMenu(r7)
        L99:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f54160v
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto La2
            goto Lcb
        La2:
            if (r8 == 0) goto La8
            boolean r0 = r8.d(r7)
        La8:
            java.util.Iterator r8 = r9.iterator()
        Lac:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lcb
            java.lang.Object r2 = r8.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r4 = r2.get()
            q.w r4 = (q.w) r4
            if (r4 != 0) goto Lc4
            r9.remove(r2)
            goto Lac
        Lc4:
            if (r0 != 0) goto Lac
            boolean r0 = r4.d(r7)
            goto Lac
        Lcb:
            r1 = r1 | r0
            if (r1 != 0) goto Ld1
            r6.c(r3)
        Ld1:
            return r1
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q.k.q(android.view.MenuItem, q.w, int):boolean");
    }

    public final void r(w wVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54160v;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            w wVar2 = (w) weakReference.get();
            if (wVar2 == null || wVar2 == wVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (((m) arrayList.get(i12)).f54171b == i10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || ((m) arrayList.get(i12)).f54171b != i10) {
                    break;
                }
                if (i12 >= 0 && i12 < arrayList.size()) {
                    arrayList.remove(i12);
                }
                i11 = i13;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (((m) arrayList.get(i11)).f54170a == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 < 0 || i11 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i11);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f54147f.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC4614C) item.getSubMenu()).s(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (findItem = findItem(i11)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z5, boolean z6) {
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList.get(i11);
            if (mVar.f54171b == i10) {
                mVar.f54190x = (mVar.f54190x & (-5)) | (z6 ? 4 : 0);
                mVar.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f54162x = z5;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z5) {
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList.get(i11);
            if (mVar.f54171b == i10) {
                mVar.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z5) {
        ArrayList arrayList = this.f54147f;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList.get(i11);
            if (mVar.f54171b == i10) {
                int i12 = mVar.f54190x;
                int i13 = (i12 & (-9)) | (z5 ? 0 : 8);
                mVar.f54190x = i13;
                if (i12 != i13) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f54144c = z5;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f54147f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f54147f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC4614C) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f54154o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i10 > 0) {
                this.m = this.f54143b.getText(i10);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i11 > 0) {
                this.n = this.f54142a.getDrawable(i11);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.f54154o = null;
        }
        p(false);
    }

    public final void v() {
        this.f54155p = false;
        if (this.f54156q) {
            this.f54156q = false;
            p(this.f54157r);
        }
    }

    public final void w() {
        if (this.f54155p) {
            return;
        }
        this.f54155p = true;
        this.f54156q = false;
        this.f54157r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f54143b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f54143b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        m a2 = a(i10, i11, i12, charSequence);
        SubMenuC4614C subMenuC4614C = new SubMenuC4614C(this.f54142a, this, a2);
        a2.f54182o = subMenuC4614C;
        subMenuC4614C.setHeaderTitle(a2.f54174e);
        return subMenuC4614C;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f54143b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f54143b.getString(i13));
    }
}
