package com.google.android.gms.internal.measurement;

import A0.C0065i;
import com.google.common.util.concurrent.ListenableFuture;
import io.sentry.android.core.CallableC3831v;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import md.C4224B;
import md.InterfaceC4223A;

/* loaded from: classes3.dex */
public final /* synthetic */ class J7 implements InterfaceC4223A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29762a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P6 f29763b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29764c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29765d;

    public /* synthetic */ J7(P6 p62, int i10, ArrayList arrayList) {
        this.f29763b = p62;
        this.f29765d = i10;
        this.f29764c = arrayList;
    }

    @Override // md.InterfaceC4223A
    public final ListenableFuture apply(Object obj) {
        switch (this.f29762a) {
            case 0:
                int i10 = this.f29765d;
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    if (((Boolean) md.M.a((Future) this.f29764c.get(i11))).booleanValue()) {
                        ((List) this.f29763b.f29924b).get(i11).getClass();
                        throw new ClassCastException();
                    }
                }
                hd.J B10 = hd.J.B(arrayList);
                CallableC3831v callableC3831v = new CallableC3831v(1);
                md.C c2 = new md.C(B10, true);
                c2.n = new C4224B(c2, callableC3831v);
                c2.r();
                return c2;
            default:
                ArrayList arrayList2 = this.f29764c;
                hd.J B11 = hd.J.B(arrayList2);
                C0065i c0065i = new C0065i();
                P6 p62 = this.f29763b;
                c0065i.f304b = p62;
                c0065i.f305c = (M) obj;
                c0065i.f303a = this.f29765d;
                c0065i.f306d = arrayList2;
                M2 a2 = AbstractC2332v8.a(c0065i);
                Executor executor = (Executor) p62.f29925c;
                md.C c4 = new md.C(B11, false);
                c4.n = new C4224B(c4, a2, executor);
                c4.r();
                return c4;
        }
    }

    public /* synthetic */ J7(P6 p62, ArrayList arrayList, int i10) {
        this.f29763b = p62;
        this.f29764c = arrayList;
        this.f29765d = i10;
    }
}
