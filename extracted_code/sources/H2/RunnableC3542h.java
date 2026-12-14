package h2;

import Rd.A0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: h2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC3542h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f46082a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46083b;

    public RunnableC3542h(List list, int i10, Throwable th2) {
        A0.k(list, "initCallbacks cannot be null");
        this.f46082a = new ArrayList(list);
        this.f46083b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f46082a;
        int size = arrayList.size();
        int i10 = 0;
        if (this.f46083b != 1) {
            while (i10 < size) {
                ((AbstractC3541g) arrayList.get(i10)).a();
                i10++;
            }
        } else {
            while (i10 < size) {
                ((AbstractC3541g) arrayList.get(i10)).b();
                i10++;
            }
        }
    }
}
