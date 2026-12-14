package xa;

import android.content.pm.ResolveInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class a extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f57501d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f57502e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57503c;

    static {
        int i10 = 1;
        f57501d = new a(i10, 0);
        f57502e = new a(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i10, int i11) {
        super(i10);
        this.f57503c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f57503c) {
            case 0:
                ResolveInfo it = (ResolveInfo) obj;
                Intrinsics.d(it, "it");
                return it.activityInfo.packageName;
            default:
                return Boolean.valueOf(!b.f57504a.contains((String) obj));
        }
    }
}
