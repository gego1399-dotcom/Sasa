package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class F8 extends P8 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F8(String str, Class cls, boolean z5, boolean z6, int i10) {
        super(str, cls, z5, z6);
        this.f29669f = i10;
    }

    @Override // com.google.android.gms.internal.measurement.P8
    public void a(Iterator it, c9 c9Var) {
        switch (this.f29669f) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean hasNext = it.hasNext();
                    String str = this.f29930a;
                    if (!hasNext) {
                        c9Var.a(next, str);
                        break;
                    } else {
                        StringBuilder sb2 = new StringBuilder("[");
                        sb2.append(next);
                        do {
                            sb2.append(',');
                            sb2.append(it.next());
                        } while (it.hasNext());
                        sb2.append(']');
                        c9Var.a(sb2.toString(), str);
                        break;
                    }
                }
                break;
            default:
                super.a(it, c9Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.P8
    public void b(Object obj, c9 c9Var) {
        switch (this.f29669f) {
            case 1:
                C2333w c2333w = (C2333w) obj;
                if (c2333w != null) {
                    C2313u c2313u = c2333w.f30475a.f30461c;
                    c2313u.getClass();
                    ae.j jVar = new ae.j(1, c2313u);
                    while (jVar.hasNext()) {
                        Map.Entry entry = (Map.Entry) jVar.next();
                        if (((Set) entry.getValue()).isEmpty()) {
                            c9Var.a(null, (String) entry.getKey());
                        } else {
                            Iterator it = ((Set) entry.getValue()).iterator();
                            while (it.hasNext()) {
                                c9Var.a(it.next(), (String) entry.getKey());
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                super.b(obj, c9Var);
                break;
        }
    }
}
