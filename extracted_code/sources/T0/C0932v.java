package T0;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: T0.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0932v extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0932v(int i10, int i11) {
        super(1);
        this.f15482c = i11;
        this.f15483d = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15482c) {
            case 0:
                return Boolean.valueOf(((y0.x) obj).O0(this.f15483d));
            case 1:
                return Boolean.valueOf(((View) obj).getId() == this.f15483d);
            default:
                return Boolean.valueOf(((y0.x) obj).O0(this.f15483d));
        }
    }
}
