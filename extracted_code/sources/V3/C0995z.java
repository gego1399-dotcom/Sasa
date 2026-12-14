package V3;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0995z extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16742c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f16743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0995z(Bundle bundle, int i10) {
        super(1);
        this.f16742c = i10;
        this.f16743d = bundle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16742c) {
            case 0:
                String argName = (String) obj;
                Intrinsics.d(argName, "argName");
                return Boolean.valueOf(!this.f16743d.containsKey(argName));
            default:
                String key = (String) obj;
                Intrinsics.d(key, "key");
                return Boolean.valueOf(!this.f16743d.containsKey(key));
        }
    }
}
