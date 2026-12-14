package D;

import F.D0;
import F.F0;
import a0.C1088q;
import android.view.textclassifier.TextClassifier;
import com.google.android.recaptcha.internal.B2;
import com.google.android.recaptcha.internal.C2378a4;
import com.google.android.recaptcha.internal.C2387b4;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.C2448i2;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.D2;
import com.google.android.recaptcha.internal.D3;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.M1;
import com.shakebugs.shake.internal.o9;
import dl.C3067t;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: D.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0231d extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2884j;

    /* renamed from: k, reason: collision with root package name */
    public int f2885k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f2886l;
    public final /* synthetic */ Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f2887o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0231d(long j10, C1088q c1088q, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.f2884j = 4;
        this.f2887o = c1088q;
        this.m = charSequence;
        this.f2886l = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2884j) {
            case 0:
                return new C0231d((AbstractC0236i) this.f2887o, this.f2886l, (G.j) this.m, continuation, 0);
            case 1:
                return new C0231d((C0250x) this.f2887o, this.f2886l, (G.j) this.m, continuation, 1);
            case 2:
                C0231d c0231d = new C0231d((F0) this.f2887o, this.f2886l, (kotlin.jvm.internal.t) this.m, continuation, 2);
                c0231d.n = obj;
                return c0231d;
            case 3:
                return new C0231d((InterfaceC3475b0) this.f2887o, this.f2886l, (G.j) this.m, continuation, 3);
            case 4:
                C0231d c0231d2 = new C0231d(this.f2886l, (C1088q) this.f2887o, (CharSequence) this.m, continuation);
                c0231d2.n = obj;
                return c0231d2;
            case 5:
                C0231d c0231d3 = new C0231d((B2) this.f2887o, this.f2886l, (C2554u1) this.m, continuation, 5);
                c0231d3.n = obj;
                return c0231d3;
            case 6:
                C0231d c0231d4 = new C0231d((D2) this.f2887o, this.f2886l, (C2554u1) this.m, continuation, 6);
                c0231d4.n = obj;
                return c0231d4;
            case 7:
                C0231d c0231d5 = new C0231d((C2446i0) this.f2887o, this.f2886l, (C2554u1) this.m, continuation, 7);
                c0231d5.n = obj;
                return c0231d5;
            case 8:
                C0231d c0231d6 = new C0231d((L6) this.f2887o, this.f2886l, (C2554u1) this.m, continuation, 8);
                c0231d6.n = obj;
                return c0231d6;
            case 9:
                C2378a4 c2378a4 = (C2378a4) this.n;
                C3067t c3067t = (C3067t) this.f2887o;
                return new C0231d(this.f2886l, c2378a4, (C2584x4) this.m, c3067t, continuation);
            case 10:
                C0231d c0231d7 = new C0231d((C2387b4) this.m, this.f2886l, continuation);
                c0231d7.f2887o = obj;
                return c0231d7;
            case 11:
                C0231d c0231d8 = new C0231d((D3) this.f2887o, this.f2886l, (M1) this.m, continuation, 11);
                c0231d8.n = obj;
                return c0231d8;
            case 12:
                C0231d c0231d9 = new C0231d(this.f2886l, (L6) this.f2887o, (C2448i2) this.m, continuation, 12);
                c0231d9.n = obj;
                return c0231d9;
            default:
                return new C0231d(this.f2886l, (o9) this.f2887o, (String) this.m, continuation, 13);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2884j) {
            case 0:
                return ((C0231d) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C0231d) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C0231d) create((D0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((C0231d) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((C0231d) create((TextClassifier) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((C0231d) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((C0231d) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((C0231d) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((C0231d) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((C0231d) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((C0231d) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((C0231d) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((C0231d) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C0231d) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v31, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r6v23, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.C0231d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0231d(long j10, C2378a4 c2378a4, C2584x4 c2584x4, C3067t c3067t, Continuation continuation) {
        super(2, continuation);
        this.f2884j = 9;
        this.n = c2378a4;
        this.f2887o = c3067t;
        this.m = c2584x4;
        this.f2886l = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0231d(long j10, Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2884j = i10;
        this.f2886l = j10;
        this.f2887o = obj;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0231d(C2387b4 c2387b4, long j10, Continuation continuation) {
        super(2, continuation);
        this.f2884j = 10;
        this.m = c2387b4;
        this.f2886l = j10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0231d(Object obj, long j10, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2884j = i10;
        this.f2887o = obj;
        this.f2886l = j10;
        this.m = obj2;
    }
}
