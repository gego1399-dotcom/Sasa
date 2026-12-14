package A;

import B.AbstractC0130d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0047p extends Lambda implements Function2 {

    /* renamed from: d, reason: collision with root package name */
    public static final C0047p f180d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0047p f181e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f182c;

    static {
        int i10 = 2;
        f180d = new C0047p(i10, 0);
        f181e = new C0047p(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0047p(int i10, int i11) {
        super(i10);
        this.f182c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f182c) {
            case 0:
                long j10 = ((q1.r) obj).f54258a;
                long j11 = ((q1.r) obj2).f54258a;
                long j12 = 1;
                return AbstractC0130d.i(400.0f, new q1.r((j12 & 4294967295L) | (j12 << 32)), 1);
            default:
                T t9 = (T) obj2;
                return Boolean.valueOf(((T) obj) == t9 && t9 == T.f72c);
        }
    }
}
