package Yg;

import B.F;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements BiFunction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f18885b;

    public /* synthetic */ l(int i10, Function2 function2) {
        this.f18884a = i10;
        this.f18885b = function2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f18884a) {
        }
        return (m) ((F) this.f18885b).invoke(obj, obj2);
    }
}
