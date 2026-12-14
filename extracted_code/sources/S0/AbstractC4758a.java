package s0;

import h0.C3472a;
import h0.N;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import sk.l;
import sk.m;
import zk.C5431b;
import zk.C5435f;

/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4758a implements m {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f54716a;

    public AbstractC4758a(int i10) {
        switch (i10) {
            case 1:
                this.f54716a = new ArrayList();
                break;
            default:
                this.f54716a = new ArrayList();
                break;
        }
    }

    public boolean a(N n, Object obj) {
        ArrayList arrayList = n.f45748a;
        if (arrayList == null) {
            return true;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = arrayList.get(i10);
            if (obj2 instanceof C3472a) {
                if (Intrinsics.areEqual(obj2, obj)) {
                    return true;
                }
            } else {
                if (!(obj2 instanceof N)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (a((N) obj2, obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // sk.m
    public void b() {
        d((String[]) this.f54716a.toArray(new String[0]));
    }

    public void c(N n, Object obj) {
    }

    public abstract void d(String[] strArr);

    @Override // sk.m
    public void j(C5431b c5431b, C5435f c5435f) {
    }

    @Override // sk.m
    public l m(C5431b c5431b) {
        return null;
    }

    @Override // sk.m
    public void u(Object obj) {
        if (obj instanceof String) {
            this.f54716a.add((String) obj);
        }
    }

    @Override // sk.m
    public void w(Ek.f fVar) {
    }
}
