package Nl;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class j extends Jl.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10910g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i10, Object obj, Object obj2, String str) {
        super(str, true);
        this.f10908e = i10;
        this.f10909f = obj;
        this.f10910g = obj2;
    }

    @Override // Jl.a
    public final long a() {
        long a2;
        int i10;
        z[] zVarArr;
        switch (this.f10908e) {
            case 0:
                r rVar = (r) this.f10909f;
                rVar.f10932a.a(rVar, (D) ((Ref.ObjectRef) this.f10910g).f50892a);
                return -1L;
            default:
                m mVar = (m) this.f10909f;
                D d7 = (D) this.f10910g;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                r rVar2 = mVar.f10917b;
                synchronized (rVar2.f10951w) {
                    synchronized (rVar2) {
                        try {
                            D d8 = rVar2.f10946q;
                            D d10 = new D();
                            d10.b(d8);
                            d10.b(d7);
                            objectRef.f50892a = d10;
                            a2 = d10.a() - d8.a();
                            i10 = 0;
                            if (a2 != 0 && !rVar2.f10933b.isEmpty()) {
                                zVarArr = (z[]) rVar2.f10933b.values().toArray(new z[0]);
                                D d11 = (D) objectRef.f50892a;
                                Intrinsics.d(d11, "<set-?>");
                                rVar2.f10946q = d11;
                                rVar2.f10941j.c(new j(i10, rVar2, objectRef, rVar2.f10934c + " onSettings"), 0L);
                                Unit unit = Unit.INSTANCE;
                            }
                            zVarArr = null;
                            D d112 = (D) objectRef.f50892a;
                            Intrinsics.d(d112, "<set-?>");
                            rVar2.f10946q = d112;
                            rVar2.f10941j.c(new j(i10, rVar2, objectRef, rVar2.f10934c + " onSettings"), 0L);
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    try {
                        rVar2.f10951w.a((D) objectRef.f50892a);
                    } catch (IOException e10) {
                        rVar2.b(e10);
                    }
                    Unit unit3 = Unit.INSTANCE;
                }
                if (zVarArr != null) {
                    int length = zVarArr.length;
                    while (i10 < length) {
                        z zVar = zVarArr[i10];
                        synchronized (zVar) {
                            zVar.f10987f += a2;
                            if (a2 > 0) {
                                zVar.notifyAll();
                            }
                            Unit unit4 = Unit.INSTANCE;
                        }
                        i10++;
                    }
                }
                return -1L;
        }
    }
}
