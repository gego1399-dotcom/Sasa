package A;

import com.google.android.recaptcha.internal.C2378a4;
import com.google.android.recaptcha.internal.C2584x4;
import gi.C3380C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class o0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f177j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f178k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f179l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j10, C2378a4 c2378a4, Continuation continuation) {
        super(2, continuation);
        this.n = c2378a4;
        this.f179l = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f177j) {
            case 0:
                return new o0((n0) this.m, this.f179l, (q0) this.n, continuation);
            case 1:
                o0 o0Var = new o0(this.f179l, (C2378a4) this.n, continuation);
                o0Var.m = obj;
                return o0Var;
            default:
                return new o0((String) this.m, (C3380C) this.n, this.f179l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f177j) {
            case 0:
                return ((o0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((o0) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((o0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4 A[Catch: Exception -> 0x006b, TRY_ENTER, TryCatch #0 {Exception -> 0x006b, blocks: (B:24:0x0067, B:25:0x00b1, B:30:0x00c4, B:31:0x00c9, B:34:0x00a2), top: B:20:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARN: Type inference failed for: r14v19, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(n0 n0Var, long j10, q0 q0Var, Continuation continuation) {
        super(2, continuation);
        this.m = n0Var;
        this.f179l = j10;
        this.n = q0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(String str, C3380C c3380c, long j10, Continuation continuation) {
        super(2, continuation);
        this.m = str;
        this.n = c3380c;
        this.f179l = j10;
    }
}
