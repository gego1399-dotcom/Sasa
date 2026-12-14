package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4080b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final C4080b f50893a = new C4080b();

    private Object readResolve() throws ObjectStreamException {
        return f50893a;
    }
}
