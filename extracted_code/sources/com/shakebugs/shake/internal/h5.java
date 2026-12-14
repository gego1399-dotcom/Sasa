package com.shakebugs.shake.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import java.util.Comparator;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h5 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final l6 f40588b;

    /* renamed from: c, reason: collision with root package name */
    private final m6 f40589c;

    /* renamed from: d, reason: collision with root package name */
    private final n6 f40590d;

    public static final class a implements InterfaceC3447i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3447i f40591a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h5 f40592b;

        /* renamed from: com.shakebugs.shake.internal.h5$a$a, reason: collision with other inner class name */
        public static final class C0014a implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3448j f40593a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h5 f40594b;

            /* renamed from: com.shakebugs.shake.internal.h5$a$a$a, reason: collision with other inner class name */
            public static final class C0015a extends Cj.c {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f40595a;

                /* renamed from: b, reason: collision with root package name */
                int f40596b;

                public C0015a(Continuation continuation) {
                    super(continuation);
                }

                @Override // Cj.a
                public final Object invokeSuspend(Object obj) {
                    this.f40595a = obj;
                    this.f40596b |= LinearLayoutManager.INVALID_OFFSET;
                    return C0014a.this.emit(null, this);
                }
            }

            public C0014a(InterfaceC3448j interfaceC3448j, h5 h5Var) {
                this.f40593a = interfaceC3448j;
                this.f40594b = h5Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // gl.InterfaceC3448j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.shakebugs.shake.internal.h5.a.C0014a.C0015a
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.shakebugs.shake.internal.h5$a$a$a r0 = (com.shakebugs.shake.internal.h5.a.C0014a.C0015a) r0
                    int r1 = r0.f40596b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40596b = r1
                    goto L18
                L13:
                    com.shakebugs.shake.internal.h5$a$a$a r0 = new com.shakebugs.shake.internal.h5$a$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f40595a
                    java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f40596b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.a(r8)
                    goto L86
                L29:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L31:
                    kotlin.ResultKt.a(r8)
                    gl.j r8 = r6.f40593a
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    r7.getClass()
                    com.shakebugs.shake.internal.h5 r7 = r6.f40594b
                    com.shakebugs.shake.internal.l6 r7 = com.shakebugs.shake.internal.h5.a(r7)
                    java.util.List r7 = r7.e()
                    java.lang.String r2 = "reportManager.pendingReports"
                    kotlin.jvm.internal.Intrinsics.c(r7, r2)
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Iterator r7 = r7.iterator()
                L53:
                    boolean r4 = r7.hasNext()
                    if (r4 == 0) goto L6a
                    java.lang.Object r4 = r7.next()
                    r5 = r4
                    com.shakebugs.shake.internal.domain.models.ShakeReport r5 = (com.shakebugs.shake.internal.domain.models.ShakeReport) r5
                    boolean r5 = r5.getUserReported()
                    if (r5 == 0) goto L53
                    r2.add(r4)
                    goto L53
                L6a:
                    com.shakebugs.shake.internal.h5$b r7 = new com.shakebugs.shake.internal.h5$b
                    r7.<init>()
                    java.util.List r7 = kotlin.collections.CollectionsKt.w0(r2, r7)
                    com.shakebugs.shake.internal.h5 r2 = r6.f40594b
                    com.shakebugs.shake.internal.m6 r2 = com.shakebugs.shake.internal.h5.b(r2)
                    java.util.List r7 = r2.a(r7)
                    r0.f40596b = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L86
                    return r1
                L86:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.h5.a.C0014a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC3447i interfaceC3447i, h5 h5Var) {
            this.f40591a = interfaceC3447i;
            this.f40592b = h5Var;
        }

        @Override // gl.InterfaceC3447i
        public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
            Object collect = this.f40591a.collect(new C0014a(interfaceC3448j, this.f40592b), continuation);
            return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return P4.y.D(((ShakeReport) obj2).getIssueReportedTime(), ((ShakeReport) obj).getIssueReportedTime());
        }
    }

    public h5(l6 reportManager, m6 reportMapper, n6 reportObservables) {
        Intrinsics.d(reportManager, "reportManager");
        Intrinsics.d(reportMapper, "reportMapper");
        Intrinsics.d(reportObservables, "reportObservables");
        this.f40588b = reportManager;
        this.f40589c = reportMapper;
        this.f40590d = reportObservables;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public InterfaceC3447i a(Unit unit) {
        a aVar = new a(this.f40590d.a(), this);
        C4061e c4061e = dl.W.f42970a;
        return gl.a0.p(aVar, ExecutorC4060d.f50774b);
    }
}
