package Ad;

/* loaded from: classes.dex */
public enum Z implements com.google.crypto.tink.shaded.protobuf.C {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* renamed from: a, reason: collision with root package name */
    public final int f774a;

    Z(int i10) {
        this.f774a = i10;
    }

    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f774a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
