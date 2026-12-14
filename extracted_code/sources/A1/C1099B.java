package a1;

import com.incognia.internal.lBB;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* renamed from: a1.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1099B implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f19611b;

    public /* synthetic */ C1099B(int i10, Function2 function2) {
        this.f19610a = i10;
        this.f19611b = function2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19610a) {
            case 0:
                return ((Number) this.f19611b.invoke(obj, obj2)).intValue();
            default:
                return lBB.b(this.f19611b, obj, obj2);
        }
    }
}
