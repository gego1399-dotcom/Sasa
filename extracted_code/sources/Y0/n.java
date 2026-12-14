package y0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class n extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final n f58002d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f58003e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f58004f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58005c;

    static {
        int i10 = 1;
        f58002d = new n(i10, 0);
        f58003e = new n(i10, 1);
        f58004f = new n(i10, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i10, int i11) {
        super(i10);
        this.f58005c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f58005c) {
            case 0:
                break;
            case 1:
                break;
        }
        return Boolean.valueOf(((x) obj).O0(7));
    }
}
