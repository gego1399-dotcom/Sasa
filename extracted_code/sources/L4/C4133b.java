package l4;

import androidx.room.H;
import androidx.room.Q;
import androidx.room.S;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: l4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4133b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f51239j;

    /* renamed from: k, reason: collision with root package name */
    public Q f51240k;

    /* renamed from: l, reason: collision with root package name */
    public int f51241l;
    public /* synthetic */ Object m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f51242o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ H f51243p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Function1 f51244q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4133b(boolean z5, boolean z6, H h6, Continuation continuation, Function1 function1, int i10) {
        super(2, continuation);
        this.f51239j = i10;
        this.n = z5;
        this.f51242o = z6;
        this.f51243p = h6;
        this.f51244q = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f51239j) {
            case 0:
                C4133b c4133b = new C4133b(this.n, this.f51242o, this.f51243p, continuation, this.f51244q, 0);
                c4133b.m = obj;
                return c4133b;
            default:
                C4133b c4133b2 = new C4133b(this.n, this.f51242o, this.f51243p, continuation, this.f51244q, 1);
                c4133b2.m = obj;
                return c4133b2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        S s6 = (S) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f51239j) {
        }
        return ((C4133b) create(s6, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.C4133b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
