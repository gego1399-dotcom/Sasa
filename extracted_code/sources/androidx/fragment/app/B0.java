package androidx.fragment.app;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1356c;
import androidx.recyclerview.widget.C1358d;
import androidx.recyclerview.widget.C1364g;
import androidx.recyclerview.widget.RunnableC1370j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import nc.Q0;

/* loaded from: classes3.dex */
public final class B0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21351a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21352b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21353c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21356f;

    public /* synthetic */ B0(nc.V v10, int i10, Exception exc, byte[] bArr, Map map) {
        this.f21353c = v10;
        this.f21352b = i10;
        this.f21354d = exc;
        this.f21355e = bArr;
        this.f21356f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f21351a;
        Object obj = this.f21355e;
        Object obj2 = this.f21354d;
        Object obj3 = this.f21353c;
        Object obj4 = this.f21356f;
        switch (i10) {
            case 0:
                for (int i11 = 0; i11 < this.f21352b; i11++) {
                    View view = (View) ((ArrayList) obj3).get(i11);
                    String str = (String) ((ArrayList) obj2).get(i11);
                    WeakHashMap weakHashMap = R1.W.f13115a;
                    view.setTransitionName(str);
                    ((View) ((ArrayList) obj).get(i11)).setTransitionName((String) ((ArrayList) obj4).get(i11));
                }
                break;
            case 1:
                ((C1364g) obj4).f22228c.execute(new RunnableC1370j(3, this, AbstractC1356c.a(new C1358d(this))));
                break;
            default:
                nc.V v10 = (nc.V) obj3;
                ((Q0) v10.f52460f).b(v10.f52458d, this.f21352b, (Exception) obj2, (byte[]) obj, (Map) obj4);
                break;
        }
    }

    public B0(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f21352b = i10;
        this.f21353c = arrayList;
        this.f21354d = arrayList2;
        this.f21355e = arrayList3;
        this.f21356f = arrayList4;
    }

    public B0(C1364g c1364g, List list, List list2, int i10, Runnable runnable) {
        this.f21356f = c1364g;
        this.f21353c = list;
        this.f21354d = list2;
        this.f21352b = i10;
        this.f21355e = runnable;
    }
}
