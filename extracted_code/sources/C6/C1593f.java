package c6;

import com.braze.support.ReflectionUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* renamed from: c6.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1593f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23579a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f23580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23581c;

    public /* synthetic */ C1593f(String str, Ref.ObjectRef objectRef) {
        this.f23581c = str;
        this.f23580b = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String declaredMethodQuietly$lambda$2;
        switch (this.f23579a) {
            case 0:
                declaredMethodQuietly$lambda$2 = ReflectionUtils.getDeclaredMethodQuietly$lambda$2(this.f23581c, this.f23580b);
                return declaredMethodQuietly$lambda$2;
            default:
                return com.braze.triggers.managers.a.a(this.f23580b, this.f23581c);
        }
    }

    public /* synthetic */ C1593f(Ref.ObjectRef objectRef, String str) {
        this.f23580b = objectRef;
        this.f23581c = str;
    }
}
