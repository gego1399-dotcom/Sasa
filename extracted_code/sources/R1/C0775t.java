package R1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: R1.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0775t {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f13202a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f13203b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f13204c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13205d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f13206e;

    public C0775t(ViewGroup viewGroup) {
        this.f13204c = viewGroup;
    }

    public final boolean a(float f6, float f10, boolean z5) {
        ViewParent e10;
        if (this.f13205d && (e10 = e(0)) != null) {
            try {
                return e10.onNestedFling(this.f13204c, f6, f10, z5);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + e10 + " does not implement interface method onNestedFling", e11);
            }
        }
        return false;
    }

    public final boolean b(float f6, float f10) {
        ViewParent e10;
        if (this.f13205d && (e10 = e(0)) != null) {
            try {
                return e10.onNestedPreFling(this.f13204c, f6, f10);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + e10 + " does not implement interface method onNestedPreFling", e11);
            }
        }
        return false;
    }

    public final boolean c(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent e10;
        int i13;
        int i14;
        if (!this.f13205d || (e10 = e(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f13204c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f13206e == null) {
                this.f13206e = new int[2];
            }
            iArr = this.f13206e;
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (e10 instanceof InterfaceC0776u) {
            ((InterfaceC0776u) e10).onNestedPreScroll(viewGroup, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                e10.onNestedPreScroll(viewGroup, i10, i11, iArr3);
            } catch (AbstractMethodError e11) {
                Log.e("ViewParentCompat", "ViewParent " + e10 + " does not implement interface method onNestedPreScroll", e11);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final boolean d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent e10;
        int i15;
        int i16;
        int[] iArr3;
        if (this.f13205d && (e10 = e(i14)) != null) {
            if (i10 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                ViewGroup viewGroup = this.f13204c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    if (this.f13206e == null) {
                        this.f13206e = new int[2];
                    }
                    int[] iArr4 = this.f13206e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (e10 instanceof InterfaceC0777v) {
                    ((InterfaceC0777v) e10).onNestedScroll(viewGroup, i10, i11, i12, i13, i14, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i12;
                    iArr3[1] = iArr3[1] + i13;
                    if (e10 instanceof InterfaceC0776u) {
                        ((InterfaceC0776u) e10).onNestedScroll(viewGroup, i10, i11, i12, i13, i14);
                    } else if (i14 == 0) {
                        try {
                            e10.onNestedScroll(viewGroup, i10, i11, i12, i13);
                        } catch (AbstractMethodError e11) {
                            Log.e("ViewParentCompat", "ViewParent " + e10 + " does not implement interface method onNestedScroll", e11);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i15;
                    iArr[1] = iArr[1] - i16;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i10) {
        if (i10 == 0) {
            return this.f13202a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f13203b;
    }

    public final boolean f(int i10) {
        return e(i10) != null;
    }

    public final boolean g(int i10, int i11) {
        boolean onStartNestedScroll;
        if (!f(i11)) {
            if (this.f13205d) {
                View view = this.f13204c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z5 = parent instanceof InterfaceC0776u;
                    if (z5) {
                        onStartNestedScroll = ((InterfaceC0776u) parent).onStartNestedScroll(view2, view, i10, i11);
                    } else {
                        if (i11 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i10);
                            } catch (AbstractMethodError e10) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e10);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i11 == 0) {
                            this.f13202a = parent;
                        } else if (i11 == 1) {
                            this.f13203b = parent;
                        }
                        if (z5) {
                            ((InterfaceC0776u) parent).onNestedScrollAccepted(view2, view, i10, i11);
                        } else if (i11 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i10);
                            } catch (AbstractMethodError e11) {
                                Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e11);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i10) {
        ViewParent e10 = e(i10);
        if (e10 != null) {
            boolean z5 = e10 instanceof InterfaceC0776u;
            ViewGroup viewGroup = this.f13204c;
            if (z5) {
                ((InterfaceC0776u) e10).onStopNestedScroll(viewGroup, i10);
            } else if (i10 == 0) {
                try {
                    e10.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e11) {
                    Log.e("ViewParentCompat", "ViewParent " + e10 + " does not implement interface method onStopNestedScroll", e11);
                }
            }
            if (i10 == 0) {
                this.f13202a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f13203b = null;
            }
        }
    }
}
