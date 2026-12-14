package T0;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Comparator;
import y.AbstractC5256N;
import y.C5247E;
import y.C5252J;
import y.C5253K;

/* renamed from: T0.z0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0941z0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final C5252J f15497a;

    /* renamed from: b, reason: collision with root package name */
    public final C5253K f15498b;

    /* renamed from: c, reason: collision with root package name */
    public final C5252J f15499c;

    /* renamed from: d, reason: collision with root package name */
    public final C5247E f15500d;

    public C0941z0(Sd.a aVar) {
        long[] jArr = y.S.f57898a;
        this.f15497a = new C5252J();
        C5253K c5253k = y.T.f57899a;
        this.f15498b = new C5253K();
        this.f15499c = new C5252J();
        C5247E c5247e = AbstractC5256N.f57892a;
        this.f15500d = new C5247E();
    }

    public final void a(ArrayList arrayList, ViewGroup viewGroup) {
        C5247E c5247e;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            c5247e = this.f15500d;
            if (i10 >= size) {
                break;
            }
            c5247e.h(i10, (View) arrayList.get(i10));
            i10++;
        }
        int size2 = arrayList.size() - 1;
        C5253K c5253k = this.f15498b;
        C5252J c5252j = this.f15497a;
        if (size2 >= 0) {
            while (true) {
                int i11 = size2 - 1;
                View view = (View) arrayList.get(size2);
                int nextFocusForwardId = view.getNextFocusForwardId();
                View a2 = (nextFocusForwardId == 0 || nextFocusForwardId == -1) ? null : AbstractC0939y0.a(view, viewGroup, 2);
                if (a2 != null && c5247e.d(a2) >= 0) {
                    c5252j.m(view, a2);
                    c5253k.a(a2);
                }
                if (i11 < 0) {
                    break;
                } else {
                    size2 = i11;
                }
            }
        }
        int size3 = arrayList.size() - 1;
        if (size3 < 0) {
            return;
        }
        while (true) {
            int i12 = size3 - 1;
            View view2 = (View) arrayList.get(size3);
            if (((View) c5252j.g(view2)) != null && !c5253k.c(view2)) {
                View view3 = view2;
                while (view2 != null) {
                    C5252J c5252j2 = this.f15499c;
                    View view4 = (View) c5252j2.g(view2);
                    if (view4 != null) {
                        if (view4 == view3) {
                            break;
                        }
                        view2 = view3;
                        view3 = view4;
                    }
                    c5252j2.m(view2, view3);
                    view2 = (View) c5252j.g(view2);
                }
            }
            if (i12 < 0) {
                return;
            } else {
                size3 = i12;
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        View view = (View) obj;
        View view2 = (View) obj2;
        if (view == view2) {
            return 0;
        }
        if (view == null) {
            return -1;
        }
        if (view2 == null) {
            return 1;
        }
        C5252J c5252j = this.f15499c;
        View view3 = (View) c5252j.g(view);
        View view4 = (View) c5252j.g(view2);
        if (view3 == view4 && view3 != null) {
            if (view == view3) {
                return -1;
            }
            return (view2 == view3 || this.f15497a.g(view) == null) ? 1 : -1;
        }
        if (view3 != null) {
            view = view3;
        }
        if (view4 != null) {
            view2 = view4;
        }
        if (view3 == null && view4 == null) {
            return 0;
        }
        C5247E c5247e = this.f15500d;
        return c5247e.e(view) < c5247e.e(view2) ? -1 : 1;
    }
}
