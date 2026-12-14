package F;

import com.google.android.recaptcha.internal.S3;
import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class C0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4495j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f4496k;

    /* renamed from: l, reason: collision with root package name */
    public int f4497l;
    public final /* synthetic */ long m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f4498o;

    /* renamed from: p, reason: collision with root package name */
    public Object f4499p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4500q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f4501r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(F0 f02, kotlin.jvm.internal.v vVar, long j10, Continuation continuation) {
        super(2, continuation);
        this.f4498o = f02;
        this.f4500q = vVar;
        this.m = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4495j) {
            case 0:
                C0 c0 = new C0((F0) this.f4498o, (kotlin.jvm.internal.v) this.f4500q, this.m, continuation);
                c0.f4501r = obj;
                return c0;
            default:
                return new C0((S3) this.f4500q, this.m, (C3301c) this.f4501r, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4495j) {
            case 0:
                return ((C0) create((D0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006f, code lost:
    
        if (r3 != r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v21, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(S3 s32, long j10, C3301c c3301c, Continuation continuation) {
        super(2, continuation);
        this.f4500q = s32;
        this.m = j10;
        this.f4501r = c3301c;
    }
}
