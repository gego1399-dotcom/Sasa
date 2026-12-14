package Em;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* renamed from: Em.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0298c implements InterfaceC0310o {

    /* renamed from: b, reason: collision with root package name */
    public static final C0298c f4437b = new C0298c(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0298c f4438c = new C0298c(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4439a;

    public /* synthetic */ C0298c(int i10) {
        this.f4439a = i10;
    }

    public List a(Executor executor) {
        return Collections.singletonList(new C0312q(executor));
    }

    public List b() {
        return Collections.EMPTY_LIST;
    }

    public String c(int i10, Method method) {
        return "parameter #" + (i10 + 1);
    }

    public Object d(Class cls, Object obj, Method method, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean e(Method method) {
        return false;
    }

    @Override // Em.InterfaceC0310o
    public Object h(Object obj) {
        switch (this.f4439a) {
            case 0:
                return obj.toString();
            default:
                ((Gl.L) obj).close();
                return Unit.INSTANCE;
        }
    }
}
