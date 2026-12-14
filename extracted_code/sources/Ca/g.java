package Ca;

import Na.C0626w;
import Na.z;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import ya.o;

/* loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f2661a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f2662b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f2663c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2664d;

    public g(View view, Handler handler, HashSet listenerSet, String str) {
        Intrinsics.d(handler, "handler");
        Intrinsics.d(listenerSet, "listenerSet");
        this.f2661a = new WeakReference(view);
        this.f2663c = listenerSet;
        this.f2664d = str;
        handler.postDelayed(this, 200L);
    }

    public final void a() {
        int size;
        AdapterView adapterView;
        ArrayList arrayList = this.f2662b;
        if (arrayList == null) {
            return;
        }
        WeakReference weakReference = this.f2661a;
        if (weakReference.get() == null || arrayList.size() - 1 < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            Da.c cVar = (Da.c) arrayList.get(i10);
            View view = (View) weakReference.get();
            if (cVar != null && view != null) {
                String a2 = cVar.a();
                String str = this.f2664d;
                if (a2 == null || a2.length() == 0 || Intrinsics.areEqual(cVar.a(), str)) {
                    List b7 = cVar.b();
                    if (b7.size() <= 25) {
                        Iterator it = za.f.P(view, b7, 0, -1, str).iterator();
                        while (it.hasNext()) {
                            f fVar = (f) it.next();
                            try {
                                View a10 = fVar.a();
                                if (a10 != null) {
                                    View a11 = Da.g.a(a10);
                                    boolean z5 = true;
                                    HashSet hashSet = this.f2663c;
                                    if (a11 != null && Da.g.j(a10, a11)) {
                                        View a12 = fVar.a();
                                        if (a12 != null) {
                                            String b8 = fVar.b();
                                            View.OnTouchListener g8 = Da.g.g(a12);
                                            if (!(g8 instanceof i) || !((i) g8).a()) {
                                                z5 = false;
                                            }
                                            if (!hashSet.contains(b8) && !z5) {
                                                a12.setOnTouchListener(kc.d.A(cVar, view, a12));
                                                hashSet.add(b8);
                                            }
                                        }
                                    } else if (!p.m1(a10.getClass().getName(), "com.facebook.react", false)) {
                                        if (!(a10 instanceof AdapterView)) {
                                            View a13 = fVar.a();
                                            if (a13 != null) {
                                                String b10 = fVar.b();
                                                View.OnClickListener f6 = Da.g.f(a13);
                                                if (!(f6 instanceof a) || !((a) f6).a()) {
                                                    z5 = false;
                                                }
                                                if (!hashSet.contains(b10) && !z5) {
                                                    a13.setOnClickListener(jc.g.z(cVar, view, a13));
                                                    hashSet.add(b10);
                                                }
                                            }
                                        } else if ((a10 instanceof ListView) && (adapterView = (AdapterView) fVar.a()) != null) {
                                            String b11 = fVar.b();
                                            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
                                            if (!(onItemClickListener instanceof b) || !((b) onItemClickListener).a()) {
                                                z5 = false;
                                            }
                                            if (!hashSet.contains(b11) && !z5) {
                                                adapterView.setOnItemClickListener(jc.g.A(cVar, view, adapterView));
                                                hashSet.add(b11);
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                HashSet hashSet2 = o.f58431a;
                            }
                        }
                    }
                }
            }
            if (i11 > size) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0626w b7 = z.b(o.b());
        if (b7 == null || !b7.f10726g) {
            return;
        }
        this.f2662b = android.support.v4.media.session.a.B(b7.f10727h);
        View view = (View) this.f2661a.get();
        if (view == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            viewTreeObserver.addOnScrollChangedListener(this);
        }
        a();
    }
}
