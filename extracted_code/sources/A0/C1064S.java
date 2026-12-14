package a0;

import com.google.android.recaptcha.internal.B2;
import com.google.android.recaptcha.internal.C2378a4;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2566v4;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.D2;
import com.google.android.recaptcha.internal.D3;
import com.google.android.recaptcha.internal.I1;
import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: a0.S, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1064S extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19468j;

    /* renamed from: k, reason: collision with root package name */
    public int f19469k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f19470l;
    public final /* synthetic */ long m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f19471o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f19472p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f19473q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064S(long j10, com.google.android.recaptcha.internal.P p10, D3 d32, C2566v4 c2566v4, String str, Continuation continuation) {
        super(2, continuation);
        this.f19468j = 4;
        this.f19471o = d32;
        this.f19470l = str;
        this.m = j10;
        this.f19472p = p10;
        this.f19473q = c2566v4;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19468j) {
            case 0:
                return new C1064S((InterfaceC1084m) this.n, this.f19470l, this.m, (d1.L) this.f19471o, (C1067V) this.f19472p, (i1.q) this.f19473q, continuation);
            case 1:
                return new C1064S((C2584x4) this.f19471o, (B2) this.f19472p, this.f19470l, (C2501o1) this.f19473q, this.m, continuation);
            case 2:
                C1064S c1064s = new C1064S((D2) this.f19471o, this.f19470l, (C2584x4) this.f19472p, (C2501o1) this.f19473q, this.m, continuation, 2);
                c1064s.n = obj;
                return c1064s;
            case 3:
                C1064S c1064s2 = new C1064S((B9.q) this.f19471o, this.f19470l, (C2554u1) this.f19472p, (C2501o1) this.f19473q, this.m, continuation, 3);
                c1064s2.n = obj;
                return c1064s2;
            case 4:
                D3 d32 = (D3) this.f19471o;
                C1064S c1064s3 = new C1064S(this.m, (com.google.android.recaptcha.internal.P) this.f19472p, d32, (C2566v4) this.f19473q, this.f19470l, continuation);
                c1064s3.n = obj;
                return c1064s3;
            case 5:
                C1064S c1064s4 = new C1064S((C2378a4) this.f19472p, this.m, this.f19470l, (C3301c) this.f19473q, continuation);
                c1064s4.f19471o = obj;
                return c1064s4;
            default:
                D3 d33 = (D3) this.f19473q;
                C1064S c1064s5 = new C1064S(this.f19470l, (I1) this.f19471o, (C2554u1) this.f19472p, d33, this.m, continuation);
                c1064s5.n = obj;
                return c1064s5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19468j) {
        }
        return ((C1064S) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0136  */
    /* JADX WARN: Type inference failed for: r0v39, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v12, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r5v30, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1064S.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064S(InterfaceC1084m interfaceC1084m, String str, long j10, d1.L l10, C1067V c1067v, i1.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f19468j = 0;
        this.n = interfaceC1084m;
        this.f19470l = str;
        this.m = j10;
        this.f19471o = l10;
        this.f19472p = c1067v;
        this.f19473q = qVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064S(C2378a4 c2378a4, long j10, String str, C3301c c3301c, Continuation continuation) {
        super(2, continuation);
        this.f19468j = 5;
        this.f19472p = c2378a4;
        this.m = j10;
        this.f19470l = str;
        this.f19473q = c3301c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064S(C2584x4 c2584x4, B2 b22, String str, C2501o1 c2501o1, long j10, Continuation continuation) {
        super(2, continuation);
        this.f19468j = 1;
        this.f19471o = c2584x4;
        this.f19472p = b22;
        this.f19470l = str;
        this.f19473q = c2501o1;
        this.m = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1064S(Object obj, String str, Object obj2, C2501o1 c2501o1, long j10, Continuation continuation, int i10) {
        super(2, continuation);
        this.f19468j = i10;
        this.f19471o = obj;
        this.f19470l = str;
        this.f19472p = obj2;
        this.f19473q = c2501o1;
        this.m = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064S(String str, I1 i12, C2554u1 c2554u1, D3 d32, long j10, Continuation continuation) {
        super(2, continuation);
        this.f19468j = 6;
        this.f19470l = str;
        this.f19471o = i12;
        this.f19472p = c2554u1;
        this.f19473q = d32;
        this.m = j10;
    }
}
