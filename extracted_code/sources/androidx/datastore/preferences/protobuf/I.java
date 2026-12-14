package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class I implements O {

    /* renamed from: a, reason: collision with root package name */
    public O[] f21216a;

    @Override // androidx.datastore.preferences.protobuf.O
    public final Z a(Class cls) {
        for (O o3 : this.f21216a) {
            if (o3.b(cls)) {
                return o3.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean b(Class cls) {
        for (O o3 : this.f21216a) {
            if (o3.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
