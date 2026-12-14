package D5;

import com.braze.communication.f;
import com.braze.managers.j;
import com.braze.managers.k0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3389b;

    public /* synthetic */ e(int i10, ArrayList arrayList) {
        this.f3388a = i10;
        this.f3389b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3388a) {
            case 0:
                return f.a(this.f3389b);
            case 1:
                return j.a(this.f3389b);
            case 2:
                return k0.a(this.f3389b);
            default:
                return com.braze.triggers.managers.f.d(this.f3389b);
        }
    }
}
