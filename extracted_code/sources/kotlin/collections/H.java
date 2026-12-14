package kotlin.collections;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class H extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public Object f50826k;

    /* renamed from: l, reason: collision with root package name */
    public Iterator f50827l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f50828o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f50829p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f50830q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f50831r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Iterator f50832s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f50833t;
    public final /* synthetic */ boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(int i10, int i11, Iterator it, boolean z5, boolean z6, Continuation continuation) {
        super(2, continuation);
        this.f50830q = i10;
        this.f50831r = i11;
        this.f50832s = it;
        this.f50833t = z5;
        this.u = z6;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        H h6 = new H(this.f50830q, this.f50831r, this.f50832s, this.f50833t, this.u, continuation);
        h6.f50829p = obj;
        return h6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create((al.l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x018b -> B:16:0x018e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0113 -> B:31:0x013d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0159 -> B:30:0x015c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x00ab -> B:59:0x0069). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.H.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
