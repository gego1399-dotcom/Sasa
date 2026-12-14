package y;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import n0.C4335c;

/* renamed from: y.H, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5250H extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public C4335c f57862k;

    /* renamed from: l, reason: collision with root package name */
    public C5251I f57863l;
    public long[] m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f57864o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f57865p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C5251I f57866q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C4335c f57867r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5250H(C5251I c5251i, C4335c c4335c, Continuation continuation) {
        super(2, continuation);
        this.f57866q = c5251i;
        this.f57867r = c4335c;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C5250H c5250h = new C5250H(this.f57866q, this.f57867r, continuation);
        c5250h.f57865p = obj;
        return c5250h;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5250H) create((al.l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C5251I c5251i;
        long[] jArr;
        int i10;
        C4335c c4335c;
        al.l lVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i11 = this.f57864o;
        if (i11 == 0) {
            ResultKt.a(obj);
            al.l lVar2 = (al.l) this.f57865p;
            c5251i = this.f57866q;
            C5249G c5249g = c5251i.f57869b;
            jArr = c5249g.f57856c;
            i10 = c5249g.f57858e;
            c4335c = this.f57867r;
            lVar = lVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i12 = this.n;
            long[] jArr2 = this.m;
            C5251I c5251i2 = this.f57863l;
            c4335c = this.f57862k;
            lVar = (al.l) this.f57865p;
            ResultKt.a(obj);
            i10 = i12;
            c5251i = c5251i2;
            jArr = jArr2;
        }
        while (i10 != Integer.MAX_VALUE) {
            int i13 = (int) ((jArr[i10] >> 31) & 2147483647L);
            c4335c.f52132b = i10;
            Object obj2 = c5251i.f57869b.f57855b[i10];
            this.f57865p = lVar;
            this.f57862k = c4335c;
            this.f57863l = c5251i;
            this.m = jArr;
            this.n = i13;
            this.f57864o = 1;
            if (lVar.d(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i10 = i13;
        }
        return Unit.INSTANCE;
    }
}
