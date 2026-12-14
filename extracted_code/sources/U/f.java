package U;

import b2.C1432E;
import com.checkout.components.card.CardComponent;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2574w3;
import f0.C3245m;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class f extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f15915j;

    /* renamed from: k, reason: collision with root package name */
    public int f15916k;

    /* renamed from: l, reason: collision with root package name */
    public Object f15917l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(C1432E c1432e, Continuation continuation) {
        super(1, continuation);
        this.f15915j = 5;
        this.m = c1432e;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f15915j) {
            case 0:
                return new f((g) this.f15917l, (W.e) this.m, continuation, 0);
            case 1:
                return new f((W7.k) this.f15917l, (G8.o) this.m, continuation, 1);
            case 2:
                return new f((W7.k) this.f15917l, (Function2) this.m, continuation, 2);
            case 3:
                return new f((W.c) this.f15917l, (W.b) this.m, continuation, 3);
            case 4:
                return new f((am.t) this.f15917l, (am.r) this.m, continuation, 4);
            case 5:
                return new f((C1432E) this.m, continuation);
            case 6:
                return new f((C2504o4) this.f15917l, (C2574w3) this.m, continuation, 6);
            case 7:
                return new f((C3245m) this.f15917l, (Kj.n) this.m, continuation, 7);
            case 8:
                return new f((k9.j) this.f15917l, (String) this.m, continuation, 8);
            case 9:
                return new f((Function2) this.f15917l, (CardComponent) this.m, continuation, 9);
            case 10:
                return new f((I7.a) this.f15917l, (String) this.m, continuation, 10);
            case 11:
                return new f((yl.k) this.f15917l, (G9.f) this.m, continuation, 11);
            default:
                return new f((yl.k) this.f15917l, (String) this.m, continuation, 12);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f15915j) {
            case 0:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new f((W7.k) this.f15917l, (G8.o) this.m, continuation, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new f((W7.k) this.f15917l, (Function2) this.m, continuation, 2).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return new f((k9.j) this.f15917l, (String) this.m, continuation, 8).invokeSuspend(Unit.INSTANCE);
            case 9:
                return new f((Function2) this.f15917l, (CardComponent) this.m, continuation, 9).invokeSuspend(Unit.INSTANCE);
            case 10:
                return new f((I7.a) this.f15917l, (String) this.m, continuation, 10).invokeSuspend(Unit.INSTANCE);
            case 11:
                return new f((yl.k) this.f15917l, (G9.f) this.m, continuation, 11).invokeSuspend(Unit.INSTANCE);
            default:
                return new f((yl.k) this.f15917l, (String) this.m, continuation, 12).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b0 A[Catch: all -> 0x02a9, TryCatch #3 {all -> 0x02a9, blocks: (B:185:0x029f, B:187:0x02a7, B:191:0x02b0, B:193:0x02b8, B:195:0x02ba), top: B:184:0x029f }] */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.checkout.components.card.CardComponent] */
    /* JADX WARN: Type inference failed for: r7v11, types: [byte[]] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Continuation continuation, int i10) {
        super(1, continuation);
        this.f15915j = i10;
        this.f15917l = obj;
        this.m = obj2;
    }
}
