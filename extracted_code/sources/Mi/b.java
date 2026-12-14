package Mi;

import dl.G;
import io.ktor.utils.io.C3790m;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10323j;

    /* renamed from: k, reason: collision with root package name */
    public int f10324k;

    /* renamed from: l, reason: collision with root package name */
    public Object f10325l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, Continuation continuation) {
        super(i10, continuation);
        this.f10323j = 2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f10323j) {
            case 0:
                return new b((C3790m) this.f10325l, (byte[]) this.m, this.n, continuation, 0);
            case 1:
                return new b((C3790m) this.f10325l, (byte[]) this.m, this.n, continuation, 1);
            default:
                b bVar = new b(2, continuation);
                bVar.m = obj;
                return bVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10323j) {
            case 0:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((b) create((Ci.c) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:3|(1:(1:(8:7|8|9|10|11|(2:18|(1:(1:26)(1:25))(1:21))(1:14)|15|16)(2:30|31))(1:32))(2:41|(2:43|44)(2:45|(2:53|54)(2:49|(1:52)(1:51))))|33|34|35|(1:38)(10:37|10|11|(0)|18|(0)|(1:23)|26|15|16)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        r0 = r1;
        r3 = r4;
        r1 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ec  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Mi.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(C3790m c3790m, byte[] bArr, int i10, Continuation continuation, int i11) {
        super(2, continuation);
        this.f10323j = i11;
        this.f10325l = c3790m;
        this.m = bArr;
        this.n = i10;
    }
}
