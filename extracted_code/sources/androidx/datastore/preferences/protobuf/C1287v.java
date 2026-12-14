package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1287v implements O {

    /* renamed from: b, reason: collision with root package name */
    public static final C1287v f21329b = new C1287v(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21330a;

    public /* synthetic */ C1287v(int i10) {
        this.f21330a = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Z a(Class cls) {
        switch (this.f21330a) {
            case 0:
                if (!AbstractC1290y.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (Z) AbstractC1290y.d(cls.asSubclass(AbstractC1290y.class)).c(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean b(Class cls) {
        switch (this.f21330a) {
            case 0:
                return AbstractC1290y.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
