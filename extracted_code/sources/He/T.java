package He;

import com.google.firebase.FirebaseApp;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class T extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C0443y f6353j;

    /* renamed from: k, reason: collision with root package name */
    public V f6354k;

    /* renamed from: l, reason: collision with root package name */
    public Q f6355l;
    public FirebaseApp m;
    public O n;

    /* renamed from: o, reason: collision with root package name */
    public Ke.l f6356o;

    /* renamed from: p, reason: collision with root package name */
    public int f6357p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ V f6358q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ O f6359r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(V v10, O o3, Continuation continuation) {
        super(2, continuation);
        this.f6358q = v10;
        this.f6359r = o3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new T(this.f6358q, this.f6359r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((T) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x005d, code lost:
    
        if (r2 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0048, code lost:
    
        if (r2 == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c4  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: He.T.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
