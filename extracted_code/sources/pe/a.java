package Pe;

import P4.y;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class a extends y {
    public a() {
        super(10);
    }

    @Override // P4.y
    public final Method W(Class cls, Field field) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // P4.y
    public final Constructor Z(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // P4.y
    public final String[] e0(Class cls) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override // P4.y
    public final boolean m0(Class cls) {
        return false;
    }
}
